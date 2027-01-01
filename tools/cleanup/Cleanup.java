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
 * Residual deobfuscation of the decompiled sources (bytecode-neutral):
 * <ul>
 *   <li>fully qualified type names ({@code java.lang.String}, {@code android.view.ActionMode.Callback}) become
 *       simple names + imports wherever that cannot change name resolution;</li>
 *   <li>decompiler names of parameters and locals ({@code i14}, {@code str2}, {@code debugLib$aArr}, {@code z})
 *       are replaced: overrides of SDK methods get the SDK parameter names (from the SDK sources), other variables
 *       get names from their initializer, from the SDK parameter they are passed to, or from their type;</li>
 *   <li>decompiler noise comments ({@code JADX INFO}, {@code synthetic}, {@code @Override // ...}) are removed.</li>
 * </ul>
 * Compiling the result with {@code javac -g:none} must give byte-identical class files (see REMAP.md).
 *
 * usage: Cleanup <srcRoot> <android.jar> <R.jar> <sdkSourcesRoot> <reportDir>
 */
public class Cleanup {
    Path srcRoot, androidJar, rJar, sdkRoot, reportDir;
    JavacTask task;
    Trees trees;
    Elements elements;
    Types types;
    SourcePositions sp;
    List<CompilationUnitTree> units = new ArrayList<>();
    Set<TypeElement> srcTypes = Collections.newSetFromMap(new IdentityHashMap<>());
    int fqnReplaced, fqnKept, importsAdded, varsRenamed, varsSkipped, paramsFromSdk;
    PrintWriter renameLog;

    public static void main(String[] a) throws Exception {
        Cleanup c = new Cleanup();
        c.srcRoot = Paths.get(a[0]).toAbsolutePath().normalize();
        c.androidJar = Paths.get(a[1]);
        c.rJar = Paths.get(a[2]);
        c.sdkRoot = Paths.get(a[3]);
        c.reportDir = Paths.get(a[4]);
        Set<String> phases = new HashSet<>(Arrays.asList((a.length > 5 ? a[5] : "imports,vars,comments").split(",")));
        c.run(phases);
    }

    static void log(String s) { System.err.println("[cleanup] " + s); }

    void run(Set<String> phases) throws Exception {
        long t0 = System.currentTimeMillis();
        Files.createDirectories(reportDir);
        renameLog = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("locals.tsv"), StandardCharsets.UTF_8));
        renameLog.println("file\tmethod\told\tnew\tsource");
        parse();
        log("analyzed " + units.size() + " units in " + (System.currentTimeMillis() - t0) + " ms");
        for (CompilationUnitTree cu : units) {
            for (Tree d : cu.getTypeDecls()) {
                Element e = trees.getElement(new TreePath(new TreePath(cu), d));
                if (e instanceof TypeElement) collectTypes((TypeElement) e);
            }
        }
        int n = 0;
        for (CompilationUnitTree cu : units) {
            String text = cu.getSourceFile().getCharContent(true).toString();
            List<Edit> edits = new ArrayList<>();
            Set<String> newImports = new TreeSet<>();
            if (phases.contains("vars")) renameVars(cu, text, edits);
            if (phases.contains("imports")) qualifiedNames(cu, text, edits, newImports);
            String out = apply(text, edits);
            if (!newImports.isEmpty()) out = addImports(cu, out, newImports);
            if (phases.contains("comments")) out = cleanComments(out);
            if (!out.equals(text)) {
                Path p = Paths.get(cu.getSourceFile().toUri());
                Files.write(p, out.getBytes(StandardCharsets.UTF_8));
                n++;
            }
        }
        renameLog.close();
        log("files changed=" + n + " fqnReplaced=" + fqnReplaced + " fqnKept=" + fqnKept + " importsAdded=" + importsAdded
                + " varsRenamed=" + varsRenamed + " (fromSdk=" + paramsFromSdk + ") varsSkipped=" + varsSkipped
                + " in " + (System.currentTimeMillis() - t0) + " ms");
    }

    void collectTypes(TypeElement t) {
        srcTypes.add(t);
        for (Element e : t.getEnclosedElements()) if (e instanceof TypeElement) collectTypes((TypeElement) e);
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
        task = (JavacTask) jc.getTask(null, fm, d -> {
            if (d.getKind() == Diagnostic.Kind.ERROR) log("ERR " + d);
        }, opts, null, fm.getJavaFileObjectsFromPaths(files));
        for (CompilationUnitTree cu : task.parse()) units.add(cu);
        task.analyze();
        trees = Trees.instance(task);
        elements = task.getElements();
        types = task.getTypes();
        sp = trees.getSourcePositions();
    }

    // ------------------------------------------------------------------ edits
    static class Edit {
        final int start, end;
        final String text;
        Edit(int s, int e, String t) { start = s; end = e; text = t; }
    }

    static String apply(String text, List<Edit> edits) {
        edits.sort(Comparator.comparingInt((Edit e) -> e.start));
        StringBuilder sb = new StringBuilder();
        int pos = 0;
        for (Edit e : edits) {
            if (e.start < pos) continue; // overlapping (should not happen) - keep first
            sb.append(text, pos, e.start).append(e.text);
            pos = e.end;
        }
        sb.append(text.substring(pos));
        return sb.toString();
    }

    // ------------------------------------------------------------------ comments
    static final Pattern JADX_LINE = Pattern.compile("(?m)^[ \\t]*/\\* JADX INFO: [^\\n]*?\\*/[ \\t]*\\r?\\n");
    static final Pattern INLINE_NOISE = Pattern.compile("/\\* (?:synthetic|bridge|access modifiers changed from: [^*]*?|renamed from: [^*]*?) \\*/ ?");
    static final Pattern OVERRIDE_COMMENT = Pattern.compile("@Override // [^\\n]*");

    static String cleanComments(String t) {
        t = JADX_LINE.matcher(t).replaceAll("");
        t = INLINE_NOISE.matcher(t).replaceAll("");
        t = OVERRIDE_COMMENT.matcher(t).replaceAll("@Override");
        return t;
    }

    // ------------------------------------------------------------------ fully qualified names
    static class Fqn {
        int start, end;
        TypeElement type;
        String simple;
    }

    void qualifiedNames(CompilationUnitTree cu, String text, List<Edit> edits, Set<String> newImports) {
        List<Fqn> found = new ArrayList<>();
        Map<String, Set<String>> unqualifiedUses = new HashMap<>(); // simple name -> qualified names it already resolves to
        new TreePathScanner<Void, Void>() {
            @Override public Void visitImport(ImportTree t, Void v) { return null; }
            @Override public Void visitMemberSelect(MemberSelectTree t, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e instanceof TypeElement) {
                    Element q = trees.getElement(new TreePath(getCurrentPath(), t.getExpression()));
                    if (q instanceof PackageElement) {
                        Fqn f = new Fqn();
                        f.start = (int) sp.getStartPosition(cu, t);
                        f.end = (int) sp.getEndPosition(cu, t);
                        f.type = (TypeElement) e;
                        f.simple = e.getSimpleName().toString();
                        String expect = ((TypeElement) e).getQualifiedName().toString();
                        if (f.start >= 0 && f.end > f.start && squash(text.substring(f.start, f.end)).equals(expect)) found.add(f);
                        return null;
                    }
                }
                return super.visitMemberSelect(t, v);
            }
            @Override public Void visitIdentifier(IdentifierTree t, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e instanceof TypeElement)
                    unqualifiedUses.computeIfAbsent(t.getName().toString(), k -> new HashSet<>()).add(((TypeElement) e).getQualifiedName().toString());
                return null;
            }
        }.scan(cu, null);
        if (found.isEmpty()) return;

        // names that must not be shadowed/obscured in this file
        Set<String> declaredHere = new HashSet<>();      // types declared in the file, their members types (incl. inherited), type vars
        Set<String> varNames = new HashSet<>();          // fields visible in the file's classes
        Map<String, String> singleImports = new HashMap<>();
        List<String> starImports = new ArrayList<>();
        for (ImportTree it : cu.getImports()) {
            if (it.isStatic()) continue;
            String q = it.getQualifiedIdentifier().toString();
            if (q.endsWith(".*")) starImports.add(q.substring(0, q.length() - 2));
            else singleImports.put(q.substring(q.lastIndexOf('.') + 1), q);
        }
        new TreePathScanner<Void, Void>() {
            @Override public Void visitClass(ClassTree t, Void v) {
                Element e = trees.getElement(getCurrentPath());
                if (e instanceof TypeElement) {
                    TypeElement te = (TypeElement) e;
                    declaredHere.add(te.getSimpleName().toString());
                    for (TypeParameterElement tp : te.getTypeParameters()) declaredHere.add(tp.getSimpleName().toString());
                    for (Element m : elements.getAllMembers(te)) {
                        if (m instanceof TypeElement) declaredHere.add(m.getSimpleName().toString());
                        if (m.getKind() == ElementKind.FIELD || m.getKind() == ElementKind.ENUM_CONSTANT) varNames.add(m.getSimpleName().toString());
                    }
                }
                return super.visitClass(t, v);
            }
            @Override public Void visitMethod(MethodTree t, Void v) {
                for (TypeParameterTree tp : t.getTypeParameters()) declaredHere.add(tp.getName().toString());
                return super.visitMethod(t, v);
            }
            @Override public Void visitVariable(VariableTree t, Void v) {
                varNames.add(t.getName().toString());
                return super.visitVariable(t, v);
            }
        }.scan(cu, null);
        PackageElement pkg = cu.getPackageName() == null ? elements.getPackageElement("")
                : elements.getPackageElement(cu.getPackageName().toString());
        Set<String> samePackage = new HashSet<>();
        if (pkg != null) for (Element e : pkg.getEnclosedElements()) samePackage.add(e.getSimpleName().toString());

        Map<String, List<Fqn>> bySimple = new LinkedHashMap<>();
        for (Fqn f : found) bySimple.computeIfAbsent(f.simple, k -> new ArrayList<>()).add(f);
        for (Map.Entry<String, List<Fqn>> en : bySimple.entrySet()) {
            String s = en.getKey();
            // pick the most frequent target for this simple name
            Map<String, Integer> cnt = new HashMap<>();
            for (Fqn f : en.getValue()) cnt.merge(f.type.getQualifiedName().toString(), 1, Integer::sum);
            String target = cnt.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
            boolean ok = !declaredHere.contains(s) && !varNames.contains(s) && !samePackage.contains(s);
            Set<String> uses = unqualifiedUses.getOrDefault(s, Collections.emptySet());
            if (ok && !(uses.isEmpty() || (uses.size() == 1 && uses.contains(target)))) ok = false;
            String imp = singleImports.get(s);
            if (ok && imp != null && !imp.equals(target)) ok = false;
            boolean javaLang = target.equals("java.lang." + s);
            if (ok) for (String star : starImports) {
                TypeElement other = elements.getTypeElement(star + "." + s);
                if (other != null && !other.getQualifiedName().contentEquals(target)) { ok = false; break; }
            }
            if (ok && !javaLang) {
                // an explicit import must not hide java.lang.<s> used unqualified elsewhere (checked via uses) - done
                TypeElement top = outermostType(elements.getTypeElement(target));
                if (top == null) ok = false;
            }
            for (Fqn f : en.getValue()) {
                String q = f.type.getQualifiedName().toString();
                if (ok && q.equals(target)) {
                    edits.add(new Edit(f.start, f.end, s));
                    fqnReplaced++;
                } else fqnKept++;
            }
            if (ok && !javaLang && imp == null) {
                // nested types are imported directly (import android.view.ActionMode.Callback is legal for member types);
                // use the outer type when it is visible to keep imports conventional
                newImports.add(target);
                importsAdded++;
            }
        }
    }

    static String squash(String s) { return s.replaceAll("\\s+", ""); }

    TypeElement outermostType(TypeElement t) {
        if (t == null) return null;
        while (t.getEnclosingElement() instanceof TypeElement) t = (TypeElement) t.getEnclosingElement();
        return t;
    }

    String addImports(CompilationUnitTree cu, String text, Set<String> newImports) {
        // re-locate the import block in the edited text: imports are untouched by edits, so search textually
        Matcher m = Pattern.compile("(?m)^import [^;]+;[ \\t]*\\r?\\n").matcher(text);
        int first = -1, last = -1;
        Set<String> all = new TreeSet<>();
        Set<String> statics = new TreeSet<>();
        int searchLimit = text.indexOf("\nclass ") >= 0 ? text.length() : text.length();
        while (m.find()) {
            // stop at the first type declaration
            String l = m.group().trim();
            if (first < 0) first = m.start();
            else if (text.substring(last, m.start()).trim().length() > 0) break;
            last = m.end();
            String body = l.substring(7, l.length() - 1).trim();
            if (body.startsWith("static ")) statics.add(body);
            else all.add(body);
        }
        all.addAll(newImports);
        StringBuilder block = new StringBuilder();
        String prevGroup = null;
        for (String i : all) {
            String g = i.substring(0, i.indexOf('.') < 0 ? i.length() : i.indexOf('.'));
            if (prevGroup != null && !g.equals(prevGroup)) block.append('\n');
            prevGroup = g;
            block.append("import ").append(i).append(";\n");
        }
        if (!statics.isEmpty()) {
            block.append('\n');
            for (String i : statics) block.append("import ").append(i).append(";\n");
        }
        if (first >= 0) return text.substring(0, first) + block + text.substring(last);
        Matcher pk = Pattern.compile("(?m)^package [^;]+;[ \\t]*\\r?\\n").matcher(text);
        if (pk.find()) return text.substring(0, pk.end()) + "\n" + block + text.substring(pk.end());
        return block + "\n" + text;
    }

    // ------------------------------------------------------------------ variable names
    static final Set<String> KEYWORDS = new HashSet<>(Arrays.asList(("abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null var record yield _").split(" ")));

    static final Pattern BAD_NAME = Pattern.compile(
            "^(?:[a-z]{1,2}\\d*|(?:str|obj|bArr|iArr|jArr|zArr|cArr|sArr|fArr|dArr|objArr|strArr|th|sb|cls|hVar|e)(?:[A-Z0-9].*)?|.*\\$.*|.*\\d+|.*[a-z][A-Z]|[a-z]{1,3}Var\\d*|th_.*|.*_.*)$");

    static boolean isBad(String n) { return BAD_NAME.matcher(n).matches(); }

    /** All declared variables of one method (params + locals + lambda params), with scope ranges. */
    static class Var {
        VariableElement el;
        JCTree.JCVariableDecl decl;
        int scopeStart, scopeEnd;
        boolean param, loopCounter, catchParam, forEach;
        int loopDepth;
        ExpressionTree init;
        String oldName, newName, why;
        TreePath path;
    }

    Map<Element, String> finalNames = new IdentityHashMap<>();

    void renameVars(CompilationUnitTree cu, String text, List<Edit> edits) {
        String file = Paths.get(cu.getSourceFile().toUri()).getFileName().toString();
        new TreePathScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree mt, Void v) {
                renameInMethod(cu, text, edits, getCurrentPath(), mt, file);
                return super.visitMethod(mt, v);
            }
        }.scan(cu, null);
    }

    void renameInMethod(CompilationUnitTree cu, String text, List<Edit> edits, TreePath mpath, MethodTree mt, String file) {
        ExecutableElement me = (ExecutableElement) trees.getElement(mpath);
        if (me == null) return;
        int mStart = (int) sp.getStartPosition(cu, mt), mEnd = (int) sp.getEndPosition(cu, mt);
        List<Var> vars = new ArrayList<>();
        Map<Element, Var> byEl = new IdentityHashMap<>();
        // parameters
        for (VariableTree p : mt.getParameters()) {
            Var x = newVar(cu, new TreePath(mpath, p), p);
            if (x == null) continue;
            x.param = true; x.scopeStart = mStart; x.scopeEnd = mEnd;
            vars.add(x); byEl.put(x.el, x);
        }
        // identifiers referenced in the body that are not our own vars -> forbidden names
        Set<String> forbidden = new HashSet<>(KEYWORDS);
        List<TreePath> uses = new ArrayList<>();
        Map<Element, List<TreePath>> invocationsArgs = new IdentityHashMap<>();
        if (mt.getBody() != null) {
            new TreePathScanner<Void, Integer>() {
                int loopDepth = 0;
                @Override public Void visitClass(ClassTree t, Integer d) {
                    // nested class bodies: only collect forbidden names (their own methods are processed separately)
                    new TreePathScanner<Void, Void>() {
                        @Override public Void visitIdentifier(IdentifierTree it, Void v) {
                            forbidden.add(it.getName().toString());
                            return null;
                        }
                        @Override public Void visitVariable(VariableTree vt, Void v) {
                            forbidden.add(vt.getName().toString());
                            return super.visitVariable(vt, v);
                        }
                    }.scan(getCurrentPath(), null);
                    // references to our vars from inside the nested class must still be renamed
                    new TreePathScanner<Void, Void>() {
                        @Override public Void visitIdentifier(IdentifierTree it, Void v) {
                            uses.add(getCurrentPath());
                            return null;
                        }
                    }.scan(getCurrentPath(), null);
                    return null;
                }
                @Override public Void visitVariable(VariableTree t, Integer d) {
                    Var x = newVar(cu, getCurrentPath(), t);
                    if (x != null) {
                        Tree parent = getCurrentPath().getParentPath().getLeaf();
                        int[] sc = scopeOf(cu, getCurrentPath());
                        x.scopeStart = sc[0]; x.scopeEnd = sc[1];
                        if (parent instanceof ForLoopTree && ((ForLoopTree) parent).getInitializer().contains(t)) {
                            x.loopCounter = isCounter((ForLoopTree) parent, t);
                            x.loopDepth = countLoops(getCurrentPath());
                        }
                        if (parent instanceof EnhancedForLoopTree) x.forEach = true;
                        if (parent instanceof CatchTree) x.catchParam = true;
                        if (parent instanceof LambdaExpressionTree) x.param = true;
                        x.init = t.getInitializer();
                        vars.add(x); byEl.put(x.el, x);
                    }
                    return super.visitVariable(t, d);
                }
                @Override public Void visitIdentifier(IdentifierTree t, Integer d) {
                    uses.add(getCurrentPath());
                    return null;
                }
                @Override public Void visitMemberSelect(MemberSelectTree t, Integer d) {
                    // leftmost package segments of remaining qualified names must not be obscured
                    Element e = trees.getElement(getCurrentPath());
                    if (e instanceof PackageElement) {
                        String q = ((PackageElement) e).getQualifiedName().toString();
                        forbidden.add(q.contains(".") ? q.substring(0, q.indexOf('.')) : q);
                    }
                    return super.visitMemberSelect(t, d);
                }
            }.scan(new TreePath(mpath, mt.getBody()), 0);
        }
        for (TreePath u : uses) {
            Element e = trees.getElement(u);
            String nm = ((IdentifierTree) u.getLeaf()).getName().toString();
            if (e == null) { forbidden.add(nm); continue; }
            if (byEl.containsKey(e)) continue;
            if (e.getKind() == ElementKind.LOCAL_VARIABLE || e.getKind() == ElementKind.PARAMETER
                    || e.getKind() == ElementKind.EXCEPTION_PARAMETER || e.getKind() == ElementKind.RESOURCE_VARIABLE) {
                forbidden.add(finalNames.getOrDefault(e, nm)); // captured from an enclosing method
            } else if (e instanceof PackageElement) {
                String q = ((PackageElement) e).getQualifiedName().toString();
                forbidden.add(q.contains(".") ? q.substring(0, q.indexOf('.')) : q);
            } else forbidden.add(nm);
        }
        // parameter names of an overridden SDK method
        List<String> sdkNames = sdkOverrideNames(me);

        // choose names
        List<Var> fixed = new ArrayList<>();
        for (Var x : vars) if (!needsRename(x, sdkNames)) { x.newName = x.oldName; fixed.add(x); }
        for (Var x : vars) {
            if (x.newName != null) continue;
            String base = null;
            if (x.param && sdkNames != null && x.decl != null) {
                int idx = mt.getParameters().indexOf(x.decl);
                if (idx >= 0 && idx < sdkNames.size()) { base = sdkNames.get(idx); x.why = "sdk"; }
            }
            if (base == null && x.loopCounter) { base = "ijkmn".substring(Math.min(x.loopDepth, 4), Math.min(x.loopDepth, 4) + 1); x.why = "loop"; }
            if (base == null && x.catchParam) { base = "e"; x.why = "catch"; }
            if (base == null && x.init != null) { base = nameFromExpr(x.init, x); if (base != null) x.why = "init"; }
            if (base == null) { base = nameFromUsage(x, uses); if (base != null) x.why = "usage"; }
            // no meaningful name derivable: keep the decompiler name for the semantic (manual) pass
            if (base == null || !Character.isJavaIdentifierStart(base.charAt(0))) { x.newName = x.oldName; continue; }
            x.newName = unique(base, x, vars, forbidden);
        }
        for (Var x : vars) {
            if (x.newName.equals(x.oldName)) continue;
            // declaration
            int pos = x.decl.pos;
            if (pos < 0 || !text.startsWith(x.oldName, pos)) { varsSkipped++; x.newName = x.oldName; continue; }
        }
        for (Var x : vars) {
            if (x.newName.equals(x.oldName)) { finalNames.put(x.el, x.oldName); continue; }
            List<Edit> mine = new ArrayList<>();
            mine.add(new Edit(x.decl.pos, x.decl.pos + x.oldName.length(), x.newName));
            boolean bad = false;
            for (TreePath u : uses) {
                if (trees.getElement(u) != x.el) continue;
                int s = (int) sp.getStartPosition(cu, u.getLeaf());
                if (s < 0 || !text.startsWith(x.oldName, s)) { bad = true; break; }
                mine.add(new Edit(s, s + x.oldName.length(), x.newName));
            }
            if (bad) { varsSkipped++; finalNames.put(x.el, x.oldName); continue; }
            edits.addAll(mine);
            finalNames.put(x.el, x.newName);
            varsRenamed++;
            if ("sdk".equals(x.why)) paramsFromSdk++;
            renameLog.println(file + "\t" + me.getSimpleName() + "\t" + x.oldName + "\t" + x.newName + "\t" + x.why);
        }
    }

    boolean needsRename(Var x, List<String> sdkNames) {
        if (x.param && sdkNames != null) return true; // canonical SDK names for overrides
        if (x.loopCounter) return !x.oldName.matches("[ijkmn]");
        return isBad(x.oldName);
    }

    Var newVar(CompilationUnitTree cu, TreePath p, VariableTree t) {
        Element e = trees.getElement(p);
        if (!(e instanceof VariableElement)) return null;
        if (e.getKind() == ElementKind.FIELD || e.getKind() == ElementKind.ENUM_CONSTANT) return null;
        Var x = new Var();
        x.el = (VariableElement) e;
        x.decl = (JCTree.JCVariableDecl) t;
        x.oldName = t.getName().toString();
        x.path = p;
        return x;
    }

    int[] scopeOf(CompilationUnitTree cu, TreePath p) {
        TreePath q = p.getParentPath();
        while (q != null) {
            Tree l = q.getLeaf();
            if (l instanceof BlockTree || l instanceof ForLoopTree || l instanceof EnhancedForLoopTree || l instanceof CatchTree
                    || l instanceof LambdaExpressionTree || l instanceof TryTree || l instanceof CaseTree || l instanceof MethodTree) {
                int s = (int) sp.getStartPosition(cu, p.getLeaf());
                int e = (int) sp.getEndPosition(cu, l);
                if (l instanceof CaseTree) {
                    // a local declared in a case is visible in the rest of the switch block
                    TreePath sw = q.getParentPath();
                    e = (int) sp.getEndPosition(cu, sw.getLeaf());
                }
                if (l instanceof ForLoopTree || l instanceof EnhancedForLoopTree || l instanceof CatchTree || l instanceof LambdaExpressionTree)
                    s = (int) sp.getStartPosition(cu, l);
                return new int[]{s, e};
            }
            q = q.getParentPath();
        }
        return new int[]{0, Integer.MAX_VALUE};
    }

    static boolean isCounter(ForLoopTree f, VariableTree v) {
        if (!(v.getType() instanceof PrimitiveTypeTree)) return false;
        TypeKind k = ((PrimitiveTypeTree) v.getType()).getPrimitiveTypeKind();
        if (k != TypeKind.INT && k != TypeKind.LONG) return false;
        if (f.getInitializer().size() != 1) return false;
        String n = v.getName().toString();
        for (ExpressionStatementTree u : f.getUpdate()) {
            ExpressionTree e = u.getExpression();
            if (e instanceof UnaryTree && ((UnaryTree) e).getExpression() instanceof IdentifierTree
                    && ((IdentifierTree) ((UnaryTree) e).getExpression()).getName().contentEquals(n)) return true;
            if (e instanceof CompoundAssignmentTree && ((CompoundAssignmentTree) e).getVariable() instanceof IdentifierTree
                    && ((IdentifierTree) ((CompoundAssignmentTree) e).getVariable()).getName().contentEquals(n)) return true;
        }
        return false;
    }

    static int countLoops(TreePath p) {
        int n = -1; // the loop declaring the variable counts as depth 0
        for (TreePath q = p; q != null && !(q.getLeaf() instanceof MethodTree); q = q.getParentPath())
            if (q.getLeaf() instanceof ForLoopTree) n++;
        return Math.max(n, 0);
    }

    String unique(String base, Var x, List<Var> vars, Set<String> forbidden) {
        if (base == null || base.isEmpty()) base = "value";
        if (KEYWORDS.contains(base)) base = base + "Value";
        String n = base;
        int k = 2;
        while (clash(n, x, vars, forbidden)) n = base + (k++);
        return n;
    }

    static boolean clash(String n, Var x, List<Var> vars, Set<String> forbidden) {
        if (forbidden.contains(n)) return true;
        for (Var o : vars) {
            if (o == x) continue;
            String on = o.newName != null ? o.newName : (isBad(o.oldName) ? null : o.oldName);
            if (on == null || !on.equals(n)) continue;
            if (o.scopeStart < x.scopeEnd && x.scopeStart < o.scopeEnd) return true;
        }
        // also forbid any not-yet-named var keeping its old name
        for (Var o : vars) if (o != x && o.newName == null && o.oldName.equals(n)) return true;
        return false;
    }

    // name from an initializer expression
    static final Set<String> GENERIC = new HashSet<>(Arrays.asList(
            "intValue", "longValue", "shortValue", "floatValue", "doubleValue", "byteValue", "charValue", "booleanValue",
            "text", "flag", "value", "obj", "object", "result", "this", "data", "string", "str", "instance", "item", "next", "call",
            "invoke", "run", "apply", "get", "valueOf", "toString", "clone", "length"));

    String nameFromExpr(ExpressionTree e, Var x) {
        if (e instanceof ParenthesizedTree) return nameFromExpr(((ParenthesizedTree) e).getExpression(), x);
        if (e instanceof TypeCastTree) {
            String n = nameFromExpr(((TypeCastTree) e).getExpression(), x);
            return n != null ? n : null;
        }
        if (e instanceof MethodInvocationTree) {
            ExpressionTree sel = ((MethodInvocationTree) e).getMethodSelect();
            String m = sel instanceof MemberSelectTree ? ((MemberSelectTree) sel).getIdentifier().toString()
                    : sel instanceof IdentifierTree ? ((IdentifierTree) sel).getName().toString() : null;
            if (m == null) return null;
            if (m.equals("size")) return "size";
            if (m.equals("length")) return "length";
            if (m.equals("toString")) return "text";
            if (m.equals("iterator")) return "it";
            if (m.equals("findViewById")) return null;
            String n = stripVerb(m);
            if (n == null) return null;
            int by = n.indexOf("By");
            if (by > 0) n = n.substring(0, by);
            n = decap(n);
            return goodDerived(n) ? n : null;
        }
        if (e instanceof MemberSelectTree) {
            String n = ((MemberSelectTree) e).getIdentifier().toString();
            if (n.equals("length")) return "length";
            return goodDerived(n) && !n.equals(n.toUpperCase()) ? n : null;
        }
        if (e instanceof IdentifierTree) {
            String n = ((IdentifierTree) e).getName().toString();
            return goodDerived(n) && !n.equals(n.toUpperCase()) && !isBad(n) ? n : null;
        }
        if (e instanceof ConditionalExpressionTree) return nameFromExpr(((ConditionalExpressionTree) e).getTrueExpression(), x);
        return null;
    }

    static final String[] VERBS = {"get", "is", "has", "to", "create", "new", "build", "obtain", "find", "load", "read", "open", "parse", "make", "query", "compute", "calc"};

    static String stripVerb(String m) {
        for (String v : VERBS) {
            if (m.length() > v.length() && m.startsWith(v) && Character.isUpperCase(m.charAt(v.length()))) {
                if (v.equals("is") || v.equals("has")) return m; // isVisible -> keep as boolean name
                return m.substring(v.length());
            }
        }
        return null;
    }

    static boolean goodDerived(String n) {
        if (n == null || n.length() < 3 || n.length() > 30) return false;
        if (GENERIC.contains(n)) return false;
        if (isBad(n)) return false;
        if (!Character.isLowerCase(n.charAt(0))) return false;
        // reject remap junk like "xmH", "this", "arraycopy"-ish single tokens of 1-2 letters + caps
        if (n.matches("[a-z]{1,2}[A-Z].*")) return false;
        return true;
    }

    static String decap(String s) {
        if (s.isEmpty()) return s;
        if (s.length() > 1 && Character.isUpperCase(s.charAt(1))) {
            // URL -> url, IBinder -> binder
            int i = 0;
            while (i < s.length() && Character.isUpperCase(s.charAt(i))) i++;
            if (i == s.length()) return s.toLowerCase();
            if (i > 1) return s.substring(0, i - 1).toLowerCase() + s.substring(i - 1);
        }
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }

    // name from the SDK parameter a variable is passed to
    String nameFromUsage(Var x, List<TreePath> uses) {
        for (TreePath u : uses) {
            if (trees.getElement(u) != x.el) continue;
            TreePath parent = u.getParentPath();
            Tree pl = parent.getLeaf();
            List<? extends ExpressionTree> args = null;
            if (pl instanceof MethodInvocationTree) args = ((MethodInvocationTree) pl).getArguments();
            else if (pl instanceof NewClassTree) args = ((NewClassTree) pl).getArguments();
            if (args == null) {
                // this.field = var
                if (pl instanceof AssignmentTree && ((AssignmentTree) pl).getExpression() == u.getLeaf()) {
                    ExpressionTree v = ((AssignmentTree) pl).getVariable();
                    String n = v instanceof MemberSelectTree ? ((MemberSelectTree) v).getIdentifier().toString() : null;
                    if (n != null && goodDerived(n) && !n.equals(n.toUpperCase())) return n;
                }
                continue;
            }
            int idx = args.indexOf(u.getLeaf());
            if (idx < 0) continue;
            Element m = trees.getElement(parent);
            if (!(m instanceof ExecutableElement) || isSourceElement(m)) continue;
            List<String> names = sdkParamNames((ExecutableElement) m);
            if (names == null || names.isEmpty()) continue;
            if (idx >= names.size()) idx = names.size() - 1;
            String n = names.get(idx);
            if (n != null && n.length() >= 2 && !n.matches("(arg|p|param|var)\\d*") && !KEYWORDS.contains(n)) return n;
        }
        return null;
    }

    boolean isSourceElement(Element e) {
        Element t = e;
        while (t != null && !(t instanceof TypeElement)) t = t.getEnclosingElement();
        return t != null && srcTypes.contains(outermostType((TypeElement) t)) || srcTypes.contains(t);
    }

    String nameFromType(TypeMirror t) {
        switch (t.getKind()) {
            case BOOLEAN: return "flag";
            case INT: case LONG: case SHORT: case FLOAT: case DOUBLE: return "value";
            case BYTE: return "b";
            case CHAR: return "ch";
            case ARRAY: {
                TypeMirror c = ((ArrayType) t).getComponentType();
                switch (c.getKind()) {
                    case BYTE: return "bytes";
                    case CHAR: return "chars";
                    case INT: case LONG: case SHORT: case FLOAT: case DOUBLE: return "values";
                    case BOOLEAN: return "flags";
                    default: return plural(nameFromType(c));
                }
            }
            case DECLARED: {
                TypeElement te = (TypeElement) ((DeclaredType) t).asElement();
                String s = te.getSimpleName().toString();
                switch (te.getQualifiedName().toString()) {
                    case "java.lang.String": case "java.lang.CharSequence": return "text";
                    case "java.lang.Object": return "obj";
                    case "java.lang.StringBuilder": case "java.lang.StringBuffer": return "sb";
                    case "java.lang.Class": return "cls";
                    case "java.lang.Integer": case "java.lang.Long": case "java.lang.Number": case "java.lang.Double": case "java.lang.Float": return "number";
                    case "java.lang.Boolean": return "flag";
                    case "java.util.Iterator": return "it";
                    case "java.lang.Runnable": return "runnable";
                    case "java.lang.Thread": return "thread";
                }
                if (types.isAssignable(types.erasure(t), elements.getTypeElement("java.lang.Throwable").asType())) return "e";
                if (s.contains("$")) s = s.substring(s.lastIndexOf('$') + 1);
                List<String> words = camelWords(s);
                if (words.size() > 2) s = String.join("", words.subList(words.size() - 2, words.size()));
                String n = decap(s);
                n = n.replaceAll("\\d+$", "");
                return n.isEmpty() ? "value" : n;
            }
            case TYPEVAR: return decap(t.toString());
            default: return "value";
        }
    }

    static List<String> camelWords(String s) {
        List<String> w = new ArrayList<>();
        Matcher m = Pattern.compile("[A-Z]+(?![a-z])|[A-Z]?[a-z0-9]+").matcher(s);
        while (m.find()) w.add(m.group());
        return w.isEmpty() ? Collections.singletonList(s) : w;
    }

    static String plural(String n) {
        if (n.endsWith("s") || n.endsWith("x")) return n + "es";
        if (n.endsWith("y") && n.length() > 1 && "aeiou".indexOf(n.charAt(n.length() - 2)) < 0) return n.substring(0, n.length() - 1) + "ies";
        return n + "s";
    }

    // ------------------------------------------------------------------ SDK parameter names
    Map<String, CompilationUnitTree> sdkUnits = new HashMap<>();
    JavacTask sdkParser;

    List<String> sdkOverrideNames(ExecutableElement me) {
        if (me.getParameters().isEmpty() || me.getModifiers().contains(Modifier.STATIC) || me.getKind() != ElementKind.METHOD) return null;
        TypeElement owner = (TypeElement) me.getEnclosingElement();
        Deque<TypeMirror> work = new ArrayDeque<>(types.directSupertypes(owner.asType()));
        Set<String> seen = new HashSet<>();
        while (!work.isEmpty()) {
            TypeMirror st = work.pop();
            if (!(st instanceof DeclaredType)) continue;
            TypeElement te = (TypeElement) ((DeclaredType) st).asElement();
            if (!seen.add(te.getQualifiedName().toString())) continue;
            if (!srcTypes.contains(te)) {
                for (Element m : te.getEnclosedElements()) {
                    if (m.getKind() == ElementKind.METHOD && m.getSimpleName().equals(me.getSimpleName())
                            && elements.overrides(me, (ExecutableElement) m, owner)) {
                        List<String> n = sdkParamNames((ExecutableElement) m);
                        if (n != null && n.size() == me.getParameters().size()) return n;
                    }
                }
            }
            work.addAll(types.directSupertypes(st));
        }
        return null;
    }

    Map<String, List<String>> sdkCache = new HashMap<>();

    List<String> sdkParamNames(ExecutableElement m) {
        TypeElement owner = (TypeElement) m.getEnclosingElement();
        String key = owner.getQualifiedName() + "#" + m.getSimpleName() + m.getParameters().stream().map(p -> erasureSimple(p.asType())).collect(Collectors.joining(",", "(", ")"));
        if (sdkCache.containsKey(key)) return sdkCache.get(key);
        List<String> r = null;
        try { r = lookupSdk(owner, m); } catch (Exception ex) { /* missing source */ }
        sdkCache.put(key, r);
        return r;
    }

    String erasureSimple(TypeMirror t) {
        String s = types.erasure(t).toString();
        s = s.replaceAll("<.*>", "");
        int i = s.lastIndexOf('.');
        return i >= 0 ? s.substring(i + 1) : s;
    }

    List<String> lookupSdk(TypeElement owner, ExecutableElement m) throws IOException {
        TypeElement top = outermostType(owner);
        Path f = sdkRoot.resolve(top.getQualifiedName().toString().replace('.', '/') + ".java");
        if (!Files.exists(f)) return null;
        CompilationUnitTree cu = sdkUnits.get(f.toString());
        if (cu == null) {
            JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
            StandardJavaFileManager fm = jc.getStandardFileManager(null, null, StandardCharsets.UTF_8);
            JavacTask t = (JavacTask) jc.getTask(null, fm, d -> { }, Arrays.asList("-proc:none"), null, fm.getJavaFileObjects(f.toFile()));
            Iterator<? extends CompilationUnitTree> it = t.parse().iterator();
            if (!it.hasNext()) return null;
            cu = it.next();
            sdkUnits.put(f.toString(), cu);
        }
        // nested class chain
        List<String> chain = new ArrayList<>();
        for (Element e = owner; e instanceof TypeElement; e = e.getEnclosingElement()) chain.add(0, e.getSimpleName().toString());
        List<? extends Tree> members = cu.getTypeDecls();
        ClassTree cls = null;
        for (String c : chain) {
            cls = null;
            for (Tree t : members) if (t instanceof ClassTree && ((ClassTree) t).getSimpleName().contentEquals(c)) cls = (ClassTree) t;
            if (cls == null) return null;
            members = cls.getMembers();
        }
        List<String> want = m.getParameters().stream().map(p -> erasureSimple(p.asType())).collect(Collectors.toList());
        for (Tree t : cls.getMembers()) {
            if (!(t instanceof MethodTree)) continue;
            MethodTree mt = (MethodTree) t;
            if (!mt.getName().contentEquals(m.getSimpleName()) || mt.getParameters().size() != want.size()) continue;
            boolean ok = true;
            Set<String> tvars = new HashSet<>();
            for (TypeParameterTree tp : mt.getTypeParameters()) tvars.add(tp.getName().toString());
            for (TypeParameterTree tp : cls.getTypeParameters()) tvars.add(tp.getName().toString());
            for (int i = 0; i < want.size() && ok; i++) {
                String s = mt.getParameters().get(i).getType().toString().replaceAll("<.*>", "").replaceAll("@\\S+\\s+", "").trim();
                if (s.endsWith("...")) s = s.substring(0, s.length() - 3) + "[]";
                int dot = s.lastIndexOf('.', s.indexOf('[') < 0 ? s.length() : s.indexOf('['));
                if (dot >= 0) s = s.substring(dot + 1);
                String w = want.get(i);
                if (tvars.contains(s.replace("[]", ""))) continue; // generic parameter: erasure differs
                if (!s.equals(w)) ok = false;
            }
            if (!ok) continue;
            List<String> names = new ArrayList<>();
            for (VariableTree p : mt.getParameters()) names.add(p.getName().toString());
            return names;
        }
        return null;
    }
}
