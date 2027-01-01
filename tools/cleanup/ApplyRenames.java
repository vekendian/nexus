import com.sun.source.tree.*;
import com.sun.source.util.*;
import com.sun.tools.javac.tree.JCTree;

import javax.lang.model.element.*;
import javax.lang.model.type.*;
import javax.lang.model.util.*;
import javax.tools.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * Applies semantic renames of classes, methods and fields (tab-separated proposals
 * {@code kind class old params new reason}) to the sources, resolved through javac symbols:
 * declarations, every reference (including overriding families), constructors, top-level file names,
 * layout/manifest references and the remap tables in docs/remap used by the dex overlay.
 * <p>
 * Writes {@code applied.tsv}: the accepted renames in the same format, as resolved against the renamed sources
 * (so the file can be applied with {@code --inverse} to undo them; used for the round-trip bytecode check), and
 * {@code rejected.tsv} with the reason for every proposal that was not applied.
 * <p>
 * usage: ApplyRenames <srcRoot> <android.jar> <R.jar> <reportDir> <resRoot|-> <remapDir|-> [--inverse] proposals.tsv...
 */
public class ApplyRenames {
    Path srcRoot, androidJar, rJar, reportDir, resRoot, remapDir;
    boolean inverse;
    JavacTask task;
    Trees trees;
    Elements elements;
    Types types;
    SourcePositions sp;
    List<CompilationUnitTree> units = new ArrayList<>();
    Map<CompilationUnitTree, String> text = new HashMap<>();
    Set<TypeElement> srcTypes = Collections.newSetFromMap(new IdentityHashMap<>());
    Map<String, TypeElement> bySimple = new HashMap<>(); // project simple names (non-unique -> marker)
    Set<String> projectSimpleNames = new HashSet<>();
    PrintWriter rejected, applied;

    static class Row {
        String kind, cls, old, params, neu, reason, source;
        String key() { return kind + "|" + cls + "|" + old + "|" + params; }
    }

    // accepted renames
    Map<Element, String> newNames = new IdentityHashMap<>();
    Map<TypeElement, String> classRenames = new LinkedHashMap<>();
    Map<ExecutableElement, String> methodRenames = new LinkedHashMap<>();
    Map<VariableElement, String> fieldRenames = new LinkedHashMap<>();

    public static void main(String[] a) throws Exception {
        ApplyRenames r = new ApplyRenames();
        r.srcRoot = Paths.get(a[0]).toAbsolutePath().normalize();
        r.androidJar = Paths.get(a[1]);
        r.rJar = Paths.get(a[2]);
        r.reportDir = Paths.get(a[3]);
        r.resRoot = a[4].equals("-") ? null : Paths.get(a[4]);
        r.remapDir = a[5].equals("-") ? null : Paths.get(a[5]);
        List<Path> props = new ArrayList<>();
        for (int i = 6; i < a.length; i++) {
            if (a[i].equals("--inverse")) r.inverse = true;
            else props.add(Paths.get(a[i]));
        }
        r.run(props);
    }

    static void log(String s) { System.err.println("[apply] " + s); }

    void run(List<Path> props) throws Exception {
        Files.createDirectories(reportDir);
        rejected = new PrintWriter(Files.newBufferedWriter(reportDir.resolve(inverse ? "rejected-inverse.tsv" : "rejected.tsv"), StandardCharsets.UTF_8));
        rejected.println("kind\tclass\told\tparams\tnew\twhy\tsource");
        List<Row> rows = new ArrayList<>();
        for (Path p : props) rows.addAll(readRows(p));
        log("proposals: " + rows.size());
        parse();
        for (CompilationUnitTree cu : units)
            for (Tree d : cu.getTypeDecls()) {
                Element e = trees.getElement(new TreePath(new TreePath(cu), d));
                if (e instanceof TypeElement) collectTypes((TypeElement) e);
            }
        resolve(rows);
        log("accepted: classes=" + classRenames.size() + " methods=" + methodRenames.size() + " fields=" + fieldRenames.size());
        rejected.close();
        Map<String, String> classFqnMap = new LinkedHashMap<>(); // old binary -> new binary (top-level and nested prefix)
        for (Map.Entry<TypeElement, String> e : classRenames.entrySet()) {
            String oldB = elements.getBinaryName(e.getKey()).toString();
            int cut = Math.max(oldB.lastIndexOf('.'), oldB.lastIndexOf('$') >= 0 && e.getKey().getNestingKind().isNested() ? oldB.lastIndexOf('$') : -1);
            classFqnMap.put(oldB, oldB.substring(0, cut + 1) + e.getValue());
        }
        writeApplied(classFqnMap);
        Map<Path, Path> fileRenames = new LinkedHashMap<>();
        int files = 0, edits = 0;
        for (CompilationUnitTree cu : units) {
            List<int[]> spans = new ArrayList<>();
            List<String> repl = new ArrayList<>();
            collectEdits(cu, spans, repl);
            String t = text.get(cu);
            if (!spans.isEmpty()) {
                String out = applyEdits(t, spans, repl);
                Path p = Paths.get(cu.getSourceFile().toUri());
                Files.write(p, out.getBytes(StandardCharsets.UTF_8));
                files++;
                edits += spans.size();
            }
            for (Tree d : cu.getTypeDecls()) {
                Element e = trees.getElement(new TreePath(new TreePath(cu), d));
                if (e instanceof TypeElement && classRenames.containsKey(e)) {
                    Path p = Paths.get(cu.getSourceFile().toUri());
                    fileRenames.put(p, p.resolveSibling(classRenames.get(e) + ".java"));
                }
            }
        }
        for (Map.Entry<Path, Path> e : fileRenames.entrySet()) Files.move(e.getKey(), e.getValue());
        log("edited files=" + files + " edits=" + edits + " renamedFiles=" + fileRenames.size());
        if (resRoot != null) updateResources(classFqnMap);
        if (remapDir != null) updateRemap(classFqnMap);
    }

    void collectTypes(TypeElement t) {
        srcTypes.add(t);
        projectSimpleNames.add(t.getSimpleName().toString());
        for (Element e : t.getEnclosedElements()) if (e instanceof TypeElement) collectTypes((TypeElement) e);
    }

    List<Row> readRows(Path p) throws IOException {
        List<Row> out = new ArrayList<>();
        for (String l : Files.readAllLines(p, StandardCharsets.UTF_8)) {
            if (l.startsWith("kind\t") || l.trim().isEmpty() || l.startsWith("#")) continue;
            String[] c = l.split("\t", -1);
            if (c.length < 5) { log("bad row in " + p.getFileName() + ": " + l); continue; }
            Row r = new Row();
            r.kind = c[0].trim(); r.cls = c[1].trim(); r.old = c[2].trim(); r.params = c[3].trim().replace(" ", ""); r.neu = c[4].trim();
            r.reason = c.length > 5 ? c[5] : "";
            r.source = p.getFileName().toString();
            out.add(r);
        }
        return out;
    }

    void parse() throws Exception {
        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        StandardJavaFileManager fm = jc.getStandardFileManager(null, null, StandardCharsets.UTF_8);
        List<Path> files;
        try (Stream<Path> s = Files.walk(srcRoot)) {
            files = s.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
        }
        List<String> opts = Arrays.asList("-source", "8", "-target", "8", "-nowarn", "-proc:none", "-encoding", "UTF-8",
                "-bootclasspath", androidJar.toString(), "-cp", rJar.toString());
        boolean[] err = {false};
        task = (JavacTask) jc.getTask(null, fm, d -> {
            if (d.getKind() == Diagnostic.Kind.ERROR) { log("ERR " + d); err[0] = true; }
        }, opts, null, fm.getJavaFileObjectsFromPaths(files));
        for (CompilationUnitTree cu : task.parse()) units.add(cu);
        task.analyze();
        if (err[0]) throw new IllegalStateException("sources do not compile");
        trees = Trees.instance(task);
        elements = task.getElements();
        types = task.getTypes();
        sp = trees.getSourcePositions();
        for (CompilationUnitTree cu : units) text.put(cu, cu.getSourceFile().getCharContent(true).toString());
    }

    // ------------------------------------------------------------------ resolution & validation
    static final Set<String> KEYWORDS = new HashSet<>(Arrays.asList(("abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null var record yield _").split(" ")));
    static final Pattern MACHINE_MEMBER = Pattern.compile(".*_(run|c\\d+(_\\d+)?|handler|rethrow|handlers)$");

    void reject(Row r, String why) {
        rejected.println(r.kind + "\t" + r.cls + "\t" + r.old + "\t" + r.params + "\t" + r.neu + "\t" + why + "\t" + r.source);
    }

    boolean excludedClass(TypeElement t) {
        for (Element e = t; e instanceof TypeElement; e = e.getEnclosingElement()) {
            String s = e.getSimpleName().toString();
            if (s.contains("$") || s.equals("R") || s.endsWith("State") || s.startsWith("xm_")) return true;
        }
        String q = t.getQualifiedName().toString();
        if (q.startsWith("com.application.")) return true;
        for (Element m : t.getEnclosedElements())
            if (m.getModifiers().contains(Modifier.NATIVE)) return true;
        return false;
    }

    TypeElement findClass(String fqn) {
        TypeElement t = elements.getTypeElement(fqn);
        if (t == null && fqn.contains("$")) {
            // nested written as Outer$Inner
            t = elements.getTypeElement(fqn.replace('$', '.'));
        }
        return t != null && srcTypes.contains(t) ? t : null;
    }

    static boolean validIdent(String n) {
        if (n.isEmpty() || KEYWORDS.contains(n) || !Character.isJavaIdentifierStart(n.charAt(0))) return false;
        for (char c : n.toCharArray()) if (!Character.isJavaIdentifierPart(c) || c == '$') return false;
        return true;
    }

    String simpleParam(TypeMirror t) {
        String s = types.erasure(t).toString();
        int dims = 0;
        while (s.endsWith("[]")) { dims++; s = s.substring(0, s.length() - 2); }
        int i = s.lastIndexOf('.');
        if (i >= 0) s = s.substring(i + 1);
        StringBuilder b = new StringBuilder(s);
        for (int k = 0; k < dims; k++) b.append("[]");
        return b.toString();
    }

    static String normParam(String p) {
        p = p.replaceAll("<.*>", "").replace("...", "[]").trim();
        int dims = 0;
        while (p.endsWith("[]")) { dims++; p = p.substring(0, p.length() - 2); }
        int i = Math.max(p.lastIndexOf('.'), p.lastIndexOf('$'));
        if (i >= 0) p = p.substring(i + 1);
        StringBuilder b = new StringBuilder(p);
        for (int k = 0; k < dims; k++) b.append("[]");
        return b.toString();
    }

    String paramKey(ExecutableElement m) {
        return m.getParameters().stream().map(v -> normParam(simpleParam(v.asType()))).collect(Collectors.joining(","));
    }

    /** Identifiers that occur in string literals, also after the app's string obfuscations (reflection targets). */
    Set<String> literalTokens = new HashSet<>();

    void collectLiteralTokens() {
        for (CompilationUnitTree cu : units) {
            new TreeScanner<Void, Void>() {
                @Override public Void visitLiteral(LiteralTree lt, Void v) {
                    if (lt.getValue() instanceof String) {
                        String s = (String) lt.getValue();
                        List<String> variants = new ArrayList<>();
                        variants.add(s);
                        StringBuilder shifted = new StringBuilder();
                        for (char c : s.toCharArray()) shifted.append((char) (c - 3)); // Tools.removeNewLinesChars
                        variants.add(shifted.toString());
                        if (s.length() > 2) {
                            for (int off = 0; off < 2; off++) {
                                char c = s.charAt(off);
                                boolean ok = true;
                                StringBuilder rest = new StringBuilder();
                                for (int i = 0; i < s.length(); i++) {
                                    if (i % 2 == off) { if (s.charAt(i) != c) { ok = false; break; } }
                                    else rest.append(s.charAt(i));
                                }
                                if (ok) variants.add(rest.toString()); // "XaXbXc".replace("X", "")
                            }
                        }
                        for (String x : variants) for (String tok : x.split("[^A-Za-z0-9_$]+")) if (!tok.isEmpty()) literalTokens.add(tok);
                    }
                    return null;
                }
            }.scan(cu, null);
        }
    }

    void resolve(List<Row> rows) {
        collectLiteralTokens();
        Map<String, Row> seen = new HashMap<>();
        // Pass 1: classes (needed first so that later name clash checks see new class names)
        Set<String> newClassNames = new HashSet<>();
        for (Row r : rows) {
            if (!r.kind.equals("class")) continue;
            if (seen.containsKey(r.key())) { if (!seen.get(r.key()).neu.equals(r.neu)) reject(r, "duplicate with different name"); continue; }
            seen.put(r.key(), r);
            TypeElement t = findClass(r.cls);
            if (t == null) { reject(r, "class not found"); continue; }
            if (!t.getSimpleName().contentEquals(r.old)) { reject(r, "old name mismatch"); continue; }
            if (r.old.equals(r.neu)) continue;
            if (!inverse && excludedClass(t)) { reject(r, "excluded class (Lua name / manifest / native / machine)"); continue; }
            if (!validIdent(r.neu) || !Character.isUpperCase(r.neu.charAt(0))) { reject(r, "invalid class name"); continue; }
            if (inverse) { classRenames.put(t, r.neu); newClassNames.add(r.neu); newNames.put(t, r.neu); continue; }
            if (literalTokens.contains(r.old)) { reject(r, "old name occurs in a string literal (reflection?)"); continue; }
            if (projectSimpleNames.contains(r.neu) || newClassNames.contains(r.neu)) { reject(r, "class name already used in project"); continue; }
            if (elements.getTypeElement("java.lang." + r.neu) != null) { reject(r, "clashes with java.lang"); continue; }
            if (importedSimpleNames().contains(r.neu)) { reject(r, "simple name imported somewhere"); continue; }
            if (memberTypeNamesAnywhere().contains(r.neu)) { reject(r, "name of an inherited member type"); continue; }
            classRenames.put(t, r.neu);
            newClassNames.add(r.neu);
            newNames.put(t, r.neu);
        }
        // Pass 2: fields
        for (Row r : rows) {
            if (!r.kind.equals("field")) continue;
            if (seen.containsKey(r.key())) { if (!seen.get(r.key()).neu.equals(r.neu)) reject(r, "duplicate with different name"); continue; }
            seen.put(r.key(), r);
            TypeElement t = findClass(r.cls);
            if (t == null) { reject(r, "class not found"); continue; }
            VariableElement f = null;
            for (Element e : t.getEnclosedElements())
                if ((e.getKind() == ElementKind.FIELD || e.getKind() == ElementKind.ENUM_CONSTANT) && e.getSimpleName().contentEquals(r.old)) f = (VariableElement) e;
            if (f == null) { reject(r, "field not found"); continue; }
            if (r.old.equals(r.neu)) continue;
            if (!inverse && excludedClass(t)) { reject(r, "excluded class"); continue; }
            if (!inverse && literalTokens.contains(r.old)) { reject(r, "old name occurs in a string literal (reflection?)"); continue; }
            if (!validIdent(r.neu)) { reject(r, "invalid name"); continue; }
            if (fieldNameTaken(t, r.neu, f)) { reject(r, "field name taken in hierarchy"); continue; }
            fieldRenames.put(f, r.neu);
            newNames.put(f, r.neu);
        }
        // Pass 3: methods (with overriding families)
        for (Row r : rows) {
            if (!r.kind.equals("method")) continue;
            if (seen.containsKey(r.key())) { if (!seen.get(r.key()).neu.equals(r.neu)) reject(r, "duplicate with different name"); continue; }
            seen.put(r.key(), r);
            TypeElement t = findClass(r.cls);
            if (t == null) { reject(r, "class not found"); continue; }
            List<ExecutableElement> cands = new ArrayList<>();
            for (Element e : t.getEnclosedElements())
                if (e.getKind() == ElementKind.METHOD && e.getSimpleName().contentEquals(r.old)) cands.add((ExecutableElement) e);
            ExecutableElement m = null;
            for (ExecutableElement c : cands) if (paramKey(c).equals(normParamList(r.params))) m = c;
            if (m == null && cands.size() == 1) m = cands.get(0);
            if (m == null) { reject(r, cands.isEmpty() ? "method not found" : "overload not matched: " + cands.stream().map(this::paramKey).collect(Collectors.toList())); continue; }
            if (r.old.equals(r.neu)) continue;
            if (!inverse && (excludedClass(t) || MACHINE_MEMBER.matcher(r.old).matches())) { reject(r, "excluded (machine/Lua/native)"); continue; }
            if (!inverse && literalTokens.contains(r.old)) { reject(r, "old name occurs in a string literal (reflection?)"); continue; }
            if (!validIdent(r.neu)) { reject(r, "invalid name"); continue; }
            Set<ExecutableElement> family = family(m);
            if (family == null) { reject(r, "overrides an SDK/JDK method"); continue; }
            boolean conflict = false;
            for (ExecutableElement fm : family) {
                String prev = methodRenames.get(fm);
                if (prev != null && !prev.equals(r.neu)) conflict = true;
            }
            if (conflict) { reject(r, "family already renamed differently"); continue; }
            String clash = null;
            for (ExecutableElement fm : family) if (methodNameTaken((TypeElement) fm.getEnclosingElement(), r.neu, fm, family)) clash = fm.getEnclosingElement().toString();
            if (clash != null) { reject(r, "method name with same arity exists in hierarchy of " + clash); continue; }
            for (ExecutableElement fm : family) { methodRenames.put(fm, r.neu); newNames.put(fm, r.neu); }
        }
    }

    static String normParamList(String s) {
        if (s.isEmpty()) return "";
        return Arrays.stream(s.split(",")).map(ApplyRenames::normParam).collect(Collectors.joining(","));
    }

    Set<String> importedCache;
    Set<String> importedSimpleNames() {
        if (importedCache == null) {
            importedCache = new HashSet<>();
            for (CompilationUnitTree cu : units) for (ImportTree it : cu.getImports()) {
                String q = it.getQualifiedIdentifier().toString();
                importedCache.add(q.substring(q.lastIndexOf('.') + 1));
            }
        }
        return importedCache;
    }

    Set<String> memberTypesCache;
    Set<String> memberTypeNamesAnywhere() {
        if (memberTypesCache == null) {
            memberTypesCache = new HashSet<>();
            for (TypeElement t : srcTypes) for (Element m : elements.getAllMembers(t)) if (m instanceof TypeElement) memberTypesCache.add(m.getSimpleName().toString());
        }
        return memberTypesCache;
    }

    List<TypeElement> subtypesInSource(TypeElement t) {
        List<TypeElement> out = new ArrayList<>();
        for (TypeElement s : srcTypes) if (s != t && types.isSubtype(types.erasure(s.asType()), types.erasure(t.asType()))) out.add(s);
        return out;
    }

    boolean fieldNameTaken(TypeElement t, String n, VariableElement self) {
        for (Element m : elements.getAllMembers(t))
            if (m != self && (m.getKind() == ElementKind.FIELD || m.getKind() == ElementKind.ENUM_CONSTANT) && m.getSimpleName().contentEquals(n)) return true;
        for (TypeElement s : subtypesInSource(t))
            for (Element m : s.getEnclosedElements()) if (m.getKind() == ElementKind.FIELD && m.getSimpleName().contentEquals(n)) return true;
        for (Map.Entry<VariableElement, String> e : fieldRenames.entrySet())
            if (e.getValue().equals(n) && (e.getKey().getEnclosingElement() == t)) return true;
        return false;
    }

    boolean methodNameTaken(TypeElement t, String n, ExecutableElement self, Set<ExecutableElement> family) {
        int arity = self.getParameters().size();
        List<TypeElement> scope = new ArrayList<>(subtypesInSource(t));
        scope.add(t);
        for (TypeElement s : scope)
            for (Element m : elements.getAllMembers(s))
                if (m.getKind() == ElementKind.METHOD && !family.contains(m) && ((ExecutableElement) m).getParameters().size() == arity) {
                    String eff = methodRenames.getOrDefault(m, m.getSimpleName().toString());
                    if (eff.equals(n)) return true;
                }
        return false;
    }

    /** The method plus every source method it overrides or that overrides it; null if any member overrides a non-source method. */
    Set<ExecutableElement> family(ExecutableElement m) {
        Set<ExecutableElement> fam = new LinkedHashSet<>();
        Deque<ExecutableElement> work = new ArrayDeque<>();
        work.add(m);
        while (!work.isEmpty()) {
            ExecutableElement x = work.pop();
            if (!fam.add(x)) continue;
            TypeElement owner = (TypeElement) x.getEnclosingElement();
            if (x.getModifiers().contains(Modifier.STATIC) || x.getModifiers().contains(Modifier.PRIVATE)) continue;
            // supertypes
            Deque<TypeMirror> sts = new ArrayDeque<>(types.directSupertypes(owner.asType()));
            Set<Element> seenT = new HashSet<>();
            while (!sts.isEmpty()) {
                TypeMirror st = sts.pop();
                if (!(st instanceof DeclaredType)) continue;
                TypeElement te = (TypeElement) ((DeclaredType) st).asElement();
                if (!seenT.add(te)) continue;
                for (Element e : te.getEnclosedElements())
                    if (e.getKind() == ElementKind.METHOD && e.getSimpleName().equals(x.getSimpleName()) && elements.overrides(x, (ExecutableElement) e, owner)) {
                        if (!srcTypes.contains(te)) return null;
                        work.add((ExecutableElement) e);
                    }
                sts.addAll(types.directSupertypes(st));
            }
            // subtypes
            for (TypeElement s : subtypesInSource(owner))
                for (Element e : s.getEnclosedElements())
                    if (e.getKind() == ElementKind.METHOD && e.getSimpleName().equals(x.getSimpleName()) && elements.overrides((ExecutableElement) e, x, s))
                        work.add((ExecutableElement) e);
        }
        return fam;
    }

    // ------------------------------------------------------------------ edits
    void collectEdits(CompilationUnitTree cu, List<int[]> spans, List<String> repl) {
        String t = text.get(cu);
        new TreePathScanner<Void, Void>() {
            @Override public Void visitClass(ClassTree ct, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e != null && classRenames.containsKey(e)) {
                    int s = (int) sp.getStartPosition(cu, ct);
                    Matcher m = Pattern.compile("\\b(class|interface|enum)\\s+(" + Pattern.quote(e.getSimpleName().toString()) + ")\\b").matcher(t);
                    if (m.find(Math.max(s, 0))) add(spans, repl, m.start(2), m.end(2), classRenames.get(e));
                    else log("WARN class decl not found " + e);
                }
                return super.visitClass(ct, v);
            }
            @Override public Void visitMethod(MethodTree mt, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e instanceof ExecutableElement) {
                    int pos = ((JCTree.JCMethodDecl) mt).pos;
                    if (e.getKind() == ElementKind.CONSTRUCTOR) {
                        TypeElement owner = (TypeElement) e.getEnclosingElement();
                        if (classRenames.containsKey(owner) && t.startsWith(owner.getSimpleName().toString(), pos)
                                && sp.getEndPosition(cu, mt) > pos /* not a generated default constructor */)
                            add(spans, repl, pos, pos + owner.getSimpleName().length(), classRenames.get(owner));
                    } else if (methodRenames.containsKey(e)) {
                        if (t.startsWith(e.getSimpleName().toString(), pos)) add(spans, repl, pos, pos + e.getSimpleName().length(), methodRenames.get(e));
                        else log("WARN method decl not found " + e);
                    }
                }
                return super.visitMethod(mt, v);
            }
            @Override public Void visitVariable(VariableTree vt, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e != null && fieldRenames.containsKey(e)) {
                    int pos = ((JCTree.JCVariableDecl) vt).pos;
                    if (t.startsWith(e.getSimpleName().toString(), pos)) add(spans, repl, pos, pos + e.getSimpleName().length(), fieldRenames.get(e));
                    else log("WARN field decl not found " + e);
                }
                return super.visitVariable(vt, v);
            }
            @Override public Void visitIdentifier(IdentifierTree it, Void v) {
                Element e = trees.getElement(getCurrentPath());
                String nn = e == null ? null : newNames.get(e);
                if (nn == null && e != null && e.getKind() == ElementKind.CONSTRUCTOR) nn = classRenames.get(e.getEnclosingElement());
                if (nn != null) {
                    int s = (int) sp.getStartPosition(cu, it);
                    String old = it.getName().toString();
                    if (s >= 0 && t.startsWith(old, s)) add(spans, repl, s, s + old.length(), qualifyIfShadowed(getCurrentPath(), e, nn));
                }
                return null;
            }
            @Override public Void visitMemberSelect(MemberSelectTree ms, Void v) {
                Element e = trees.getElement(getCurrentPath());
                String nn = e == null ? null : newNames.get(e);
                if (nn != null) {
                    int end = (int) sp.getEndPosition(cu, ms);
                    String old = ms.getIdentifier().toString();
                    int s = end - old.length();
                    if (s >= 0 && t.startsWith(old, s)) add(spans, repl, s, end, nn);
                    else log("WARN member select " + ms);
                }
                return super.visitMemberSelect(ms, v);
            }
            @Override public Void visitMemberReference(MemberReferenceTree mr, Void v) {
                Element e = trees.getElement(getCurrentPath());
                String nn = e == null ? null : newNames.get(e);
                if (nn != null) {
                    int end = (int) sp.getEndPosition(cu, mr);
                    String old = mr.getName().toString();
                    if (t.startsWith(old, end - old.length())) add(spans, repl, end - old.length(), end, nn);
                }
                return super.visitMemberReference(mr, v);
            }
            @Override public Void visitNewClass(NewClassTree nc, Void v) {
                return super.visitNewClass(nc, v);
            }
        }.scan(cu, null);
    }

    static void add(List<int[]> spans, List<String> repl, int s, int e, String r) {
        for (int[] x : spans) if (x[0] == s) return; // same position seen twice
        spans.add(new int[]{s, e});
        repl.add(r);
    }

    /**
     * An unqualified field/method reference keeps its meaning after the rename unless a local/parameter
     * (fields) or a member of an inner class between the reference and the owner gets the new name.
     */
    String qualifyIfShadowed(TreePath path, Element e, String nn) {
        if (!(e instanceof VariableElement && e.getKind() == ElementKind.FIELD) && !(e instanceof ExecutableElement && e.getKind() == ElementKind.METHOD))
            return nn;
        boolean isField = e instanceof VariableElement;
        TypeElement owner = (TypeElement) e.getEnclosingElement();
        boolean shadow = false;
        // is the identifier the method name of an invocation (fine) or a plain expression?
        if (isField) {
            // locals/params with the new name in the enclosing method (approximation: anywhere in the method)
            TreePath q = path;
            while (q != null && !(q.getLeaf() instanceof MethodTree) && !(q.getLeaf() instanceof ClassTree)) q = q.getParentPath();
            if (q != null && q.getLeaf() instanceof MethodTree) {
                boolean[] found = {false};
                new TreeScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree vt, Void v) {
                        if (vt.getName().contentEquals(nn)) found[0] = true;
                        return super.visitVariable(vt, v);
                    }
                    @Override public Void visitClass(ClassTree ct, Void v) { return null; }
                }.scan(q.getLeaf(), null);
                if (found[0]) shadow = true;
            }
        }
        // inner classes between the reference and the owner declaring/inheriting a member with the new name
        List<TypeElement> enclosing = new ArrayList<>();
        for (TreePath q = path; q != null; q = q.getParentPath())
            if (q.getLeaf() instanceof ClassTree) enclosing.add((TypeElement) trees.getElement(q));
        TypeElement via = null;
        for (TypeElement c : enclosing) {
            if (c == owner || types.isSubtype(types.erasure(c.asType()), types.erasure(owner.asType()))) { via = c; break; }
            for (Element m : elements.getAllMembers(c)) {
                boolean kindOk = isField ? m.getKind() == ElementKind.FIELD : m.getKind() == ElementKind.METHOD;
                String eff = newNames.getOrDefault(m, m.getSimpleName().toString());
                if (kindOk && eff.equals(nn)) shadow = true;
            }
        }
        if (!shadow) return nn;
        if (e.getModifiers().contains(Modifier.STATIC)) return owner.getSimpleName() + "." + nn; // owner simple name is unambiguous enough here
        if (via == null) return nn;
        String viaName = classRenames.getOrDefault(via, via.getSimpleName().toString());
        if (via == enclosing.get(0)) return "this." + nn;
        return viaName + ".this." + nn;
    }

    static String applyEdits(String t, List<int[]> spans, List<String> repl) {
        Integer[] idx = new Integer[spans.size()];
        for (int i = 0; i < idx.length; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> spans.get(i)[0]));
        StringBuilder sb = new StringBuilder();
        int pos = 0;
        for (int i : idx) {
            int[] s = spans.get(i);
            if (s[0] < pos) continue;
            sb.append(t, pos, s[0]).append(repl.get(i));
            pos = s[1];
        }
        sb.append(t.substring(pos));
        return sb.toString();
    }

    // ------------------------------------------------------------------ reports, resources, remap tables
    String binary(TypeElement t) { return elements.getBinaryName(t).toString(); }

    String mapBinary(String b, Map<String, String> m) {
        String best = null;
        for (String k : m.keySet()) if ((b.equals(k) || b.startsWith(k + "$")) && (best == null || k.length() > best.length())) best = k;
        return best == null ? b : m.get(best) + b.substring(best.length());
    }

    void writeApplied(Map<String, String> classFqnMap) throws IOException {
        applied = new PrintWriter(Files.newBufferedWriter(reportDir.resolve(inverse ? "applied-inverse.tsv" : "applied.tsv"), StandardCharsets.UTF_8));
        applied.println("kind\tclass\told\tparams\tnew\treason");
        // rows describe the inverse operation against the renamed sources: class = new binary name, old = new name, new = old name
        for (Map.Entry<TypeElement, String> e : classRenames.entrySet()) {
            String nb = mapBinary(binary(e.getKey()), classFqnMap);
            applied.println("class\t" + nb.replace('$', '.') + "\t" + e.getValue() + "\t\t" + e.getKey().getSimpleName() + "\t");
        }
        for (Map.Entry<VariableElement, String> e : fieldRenames.entrySet()) {
            String nb = mapBinary(binary((TypeElement) e.getKey().getEnclosingElement()), classFqnMap);
            applied.println("field\t" + nb.replace('$', '.') + "\t" + e.getValue() + "\t\t" + e.getKey().getSimpleName() + "\t");
        }
        for (Map.Entry<ExecutableElement, String> e : methodRenames.entrySet()) {
            String nb = mapBinary(binary((TypeElement) e.getKey().getEnclosingElement()), classFqnMap);
            String ps = e.getKey().getParameters().stream().map(v -> {
                TypeMirror t = types.erasure(v.asType());
                String s = simpleParam(t);
                if (t.getKind() == TypeKind.DECLARED || t.getKind() == TypeKind.ARRAY) {
                    TypeMirror c = t;
                    while (c.getKind() == TypeKind.ARRAY) c = ((ArrayType) c).getComponentType();
                    if (c.getKind() == TypeKind.DECLARED && classRenames.containsKey(((DeclaredType) c).asElement()))
                        s = s.replaceFirst("^[^\\[]+", classRenames.get(((DeclaredType) c).asElement()));
                }
                return s;
            }).collect(Collectors.joining(","));
            applied.println("method\t" + nb.replace('$', '.') + "\t" + e.getValue() + "\t" + ps + "\t" + e.getKey().getSimpleName() + "\t");
        }
        applied.close();
    }

    void updateResources(Map<String, String> classFqnMap) throws IOException {
        if (classFqnMap.isEmpty()) return;
        List<Path> xmls;
        try (Stream<Path> s = Files.walk(resRoot)) { xmls = s.filter(p -> p.toString().endsWith(".xml")).collect(Collectors.toList()); }
        int n = 0;
        for (Path p : xmls) {
            String t = new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
            String o = t;
            for (Map.Entry<String, String> e : classFqnMap.entrySet())
                t = t.replaceAll("(?<![\\w.$])" + Pattern.quote(e.getKey()) + "(?![\\w$])", Matcher.quoteReplacement(e.getValue()));
            if (!t.equals(o)) { Files.write(p, t.getBytes(StandardCharsets.UTF_8)); n++; }
        }
        log("resource files updated: " + n);
    }

    /** docs/remap: class column -> new binary names; method/field rows get the new names (rows are added where missing). */
    void updateRemap(Map<String, String> classFqnMap) throws IOException {
        // classes.tsv: old -> new binary
        Path cp = remapDir.resolve("classes.tsv");
        List<String> cl = Files.readAllLines(cp, StandardCharsets.UTF_8);
        Map<String, String> newToOld = new HashMap<>();
        for (int i = 1; i < cl.size(); i++) {
            String[] c = cl.get(i).split("\t", -1);
            if (c.length < 2) continue;
            newToOld.put(c[1], c[0]);
            String m = mapBinary(c[1], classFqnMap);
            if (!m.equals(c[1])) { c[1] = m; cl.set(i, String.join("\t", c)); }
        }
        writeLines(cp, cl);
        Map<String, String> oldToCur = new HashMap<>();
        for (Map.Entry<String, String> e : newToOld.entrySet()) oldToCur.put(e.getValue(), e.getKey());

        // fields.tsv
        Path fp = remapDir.resolve("fields.tsv");
        List<String> fl = new ArrayList<>(Files.readAllLines(fp, StandardCharsets.UTF_8));
        Map<String, Integer> fIndex = new HashMap<>();
        for (int i = 1; i < fl.size(); i++) {
            String[] c = fl.get(i).split("\t", -1);
            if (c.length >= 3) fIndex.put(c[0] + "|" + c[2], i);
        }
        int fAdded = 0, fUpd = 0;
        for (Map.Entry<VariableElement, String> e : fieldRenames.entrySet()) {
            String cls = binary((TypeElement) e.getKey().getEnclosingElement());
            String old = e.getKey().getSimpleName().toString();
            Integer i = fIndex.get(cls + "|" + old);
            if (i != null) {
                String[] c = fl.get(i).split("\t", -1);
                c[2] = e.getValue();
                fl.set(i, String.join("\t", c));
                fUpd++;
            } else {
                fl.add(cls + "\t" + old + "\t" + e.getValue() + "\t" + types.erasure(e.getKey().asType()));
                fAdded++;
            }
        }
        for (int i = 1; i < fl.size(); i++) {
            String[] c = fl.get(i).split("\t", -1);
            String m = mapBinary(c[0], classFqnMap);
            if (!m.equals(c[0])) { c[0] = m; fl.set(i, String.join("\t", c)); }
        }
        writeLines(fp, fl);

        // methods.tsv: class  orig-name  new-name  orig-name(orig-param-types,)
        Path mp = remapDir.resolve("methods.tsv");
        List<String> ml = new ArrayList<>(Files.readAllLines(mp, StandardCharsets.UTF_8));
        int mAdded = 0, mUpd = 0;
        for (Map.Entry<ExecutableElement, String> e : methodRenames.entrySet()) {
            ExecutableElement m = e.getKey();
            String cls = binary((TypeElement) m.getEnclosingElement());
            String old = m.getSimpleName().toString();
            List<String> cur = new ArrayList<>();
            for (VariableElement v : m.getParameters()) cur.add(binaryTypeName(types.erasure(v.asType())));
            boolean done = false;
            for (int i = 1; i < ml.size(); i++) {
                String[] c = ml.get(i).split("\t", -1);
                if (c.length < 4 || !c[0].equals(cls) || !c[2].equals(old)) continue;
                String sig = c[3];
                String ps = sig.substring(sig.indexOf('(') + 1, sig.lastIndexOf(')'));
                List<String> origTypes = new ArrayList<>();
                for (String s : ps.split(",")) if (!s.trim().isEmpty()) origTypes.add(s.trim());
                if (origTypes.size() != cur.size()) continue;
                boolean same = true;
                for (int k = 0; k < cur.size() && same; k++) {
                    String o = origTypes.get(k), dims = "";
                    while (o.endsWith("[]")) { dims += "[]"; o = o.substring(0, o.length() - 2); }
                    String mapped = oldToCur.getOrDefault(o, o) + dims;
                    if (!mapped.equals(cur.get(k))) same = false;
                }
                if (!same) continue;
                c[2] = e.getValue();
                ml.set(i, String.join("\t", c));
                done = true;
                mUpd++;
            }
            if (!done) {
                StringBuilder sig = new StringBuilder(old).append('(');
                for (String s : cur) {
                    String base = s, dims = "";
                    while (base.endsWith("[]")) { dims += "[]"; base = base.substring(0, base.length() - 2); }
                    sig.append(newToOld.getOrDefault(base, base)).append(dims).append(',');
                }
                sig.append(')');
                ml.add(cls + "\t" + old + "\t" + e.getValue() + "\t" + sig);
                mAdded++;
            }
        }
        for (int i = 1; i < ml.size(); i++) {
            String[] c = ml.get(i).split("\t", -1);
            String m = mapBinary(c[0], classFqnMap);
            if (!m.equals(c[0])) { c[0] = m; ml.set(i, String.join("\t", c)); }
        }
        writeLines(mp, ml);
        log("remap tables: fields updated=" + fUpd + " added=" + fAdded + ", methods updated=" + mUpd + " added=" + mAdded);
    }

    static void writeLines(Path p, List<String> lines) throws IOException {
        String old = new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
        String nl = old.contains("\r\n") ? "\r\n" : "\n";
        Files.write(p, (String.join(nl, lines) + nl).getBytes(StandardCharsets.UTF_8));
    }

    String binaryTypeName(TypeMirror t) {
        if (t.getKind() == TypeKind.ARRAY) return binaryTypeName(((ArrayType) t).getComponentType()) + "[]";
        if (t.getKind() == TypeKind.DECLARED) return elements.getBinaryName((TypeElement) ((DeclaredType) t).asElement()).toString();
        return t.toString();
    }
}
