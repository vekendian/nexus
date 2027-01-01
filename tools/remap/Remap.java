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
 * Semantic refactoring tool for the GameGuardian reconstruction.
 * Uses the javac AST + symbol tables, so every rename/move is resolved precisely
 * (overrides, overloads, qualified names, class literals).
 */
public class Remap {
    static final String ROOT = "com.gameguardian";
    static final long GENERATEDCONSTR = 1L << 36;
    static final String OLD_APP_PKG = "catch_.me_.if_.you_.can_";

    // ---- inputs / outputs
    Path srcRoot, rJava, outRoot, reportDir, androidJar;
    JavacTask task;
    Trees trees;
    Elements elements;
    Types types;
    SourcePositions sp;
    List<CompilationUnitTree> units = new ArrayList<>();
    Map<CompilationUnitTree, String> text = new HashMap<>();

    // ---- class model
    static class CI {
        TypeElement el;
        CompilationUnitTree cu;
        ClassTree tree;
        CI outer;                    // for member classes
        String oldPkg, oldSimple, oldBin;
        String newPkg, newSimple;
        String role;                 // semantic role (Activity, Dialog, Task ...)
        boolean external;            // R class: remapped but not written
        boolean topLevel;
        boolean widen;               // must become public
        Map<String, Integer> res = new HashMap<>();
        Map<String, Integer> callees = new HashMap<>();
        Map<String, Integer> classRefs = new HashMap<>();
        int methodCount, staticMethodCount, fieldCount;
        String rule = "";
        String newFqn() { return newPkg + "." + newSimple; }
    }

    Map<TypeElement, CI> classes = new LinkedHashMap<>();
    List<CI> topLevel = new ArrayList<>();

    // ---- member model
    static class MI {
        ExecutableElement el;
        MethodTree tree;
        CompilationUnitTree cu;
        Map<String, Integer> res = new HashMap<>();
        Map<String, Integer> callees = new HashMap<>();
        VariableElement getterField, setterField;
        String newName;
        int group = -1;
    }

    static class FI {
        VariableElement el;
        VariableTree tree;
        CompilationUnitTree cu;
        Map<String, Integer> res = new HashMap<>();
        String paramHint;
        String newName;
    }

    Map<ExecutableElement, MI> methods = new LinkedHashMap<>();
    Map<VariableElement, FI> fields = new LinkedHashMap<>();

    Set<String> widenMembers = new HashSet<>(); // keys of Elements to widen: identity via IdentityHashMap
    Set<Element> widenSet = Collections.newSetFromMap(new IdentityHashMap<>());

    List<String> notes = new ArrayList<>();
    List<String> manualStrings = new ArrayList<>();

    // =====================================================================
    public static void main(String[] a) throws Exception {
        Remap r = new Remap();
        r.srcRoot = Paths.get(a[0]).toAbsolutePath().normalize();
        r.rJava = Paths.get(a[1]).toAbsolutePath().normalize();
        r.outRoot = Paths.get(a[2]).toAbsolutePath().normalize();
        r.androidJar = Paths.get(a[3]).toAbsolutePath().normalize();
        r.reportDir = Paths.get(a[4]).toAbsolutePath().normalize();
        for (int i = 5; i < a.length; i++)
            if (a[i].startsWith("--overrides=")) { r.overridesFile = Paths.get(a[i].substring(12)).toAbsolutePath().normalize(); r.overrideMode = true; }
        r.run();
    }

    void run() throws Exception {
        long t0 = System.currentTimeMillis();
        Files.createDirectories(reportDir);
        parseAndAnalyze();
        log("analyzed in " + (System.currentTimeMillis() - t0) + " ms, units=" + units.size());
        collect();
        log("collected classes=" + classes.size() + " methods=" + methods.size() + " fields=" + fields.size());
        if (overrideMode) {
            planOverrides();
        } else {
            planClasses();
            planFields();
            planMethods();
        }
        planWidening();
        log("planned");
        emit();
        writeReports();
        log("done in " + (System.currentTimeMillis() - t0) + " ms");
    }

    static void log(String s) { System.err.println("[remap] " + s); }

    // =====================================================================
    // parse
    void parseAndAnalyze() throws Exception {
        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        StandardJavaFileManager fm = jc.getStandardFileManager(null, null, StandardCharsets.UTF_8);
        List<Path> files = new ArrayList<>();
        try (Stream<Path> s = Files.walk(srcRoot)) {
            s.filter(p -> p.toString().endsWith(".java")).sorted().forEach(files::add);
        }
        if (!overrideMode) files.add(rJava);
        Iterable<? extends JavaFileObject> objs = fm.getJavaFileObjectsFromPaths(files);
        // override mode: sources already use com.gameguardian.R; android.jar + R.jar (rJava) go on the class path
        List<String> opts = overrideMode
                ? Arrays.asList("-source", "8", "-target", "8", "-nowarn", "-proc:none", "-Xmaxerrs", "100", "-encoding", "UTF-8",
                        "-cp", androidJar.toString() + File.pathSeparator + rJava.toString())
                : Arrays.asList("-source", "8", "-target", "8", "-nowarn", "-proc:none", "-Xmaxerrs", "100",
                        "-encoding", "UTF-8", "-bootclasspath", androidJar.toString());
        task = (JavacTask) jc.getTask(null, fm, d -> {
            if (d.getKind() == Diagnostic.Kind.ERROR) log("ERR " + d);
        }, opts, null, objs);
        for (CompilationUnitTree cu : task.parse()) {
            units.add(cu);
        }
        task.analyze();
        trees = Trees.instance(task);
        elements = task.getElements();
        types = task.getTypes();
        sp = trees.getSourcePositions();
        for (CompilationUnitTree cu : units) {
            text.put(cu, cu.getSourceFile().getCharContent(true).toString());
        }
    }

    Set<Element> srcTop = Collections.newSetFromMap(new IdentityHashMap<>());

    void indexSources() {
        for (CompilationUnitTree cu : units) {
            if (cu.getSourceFile().toUri().equals(rJava.toUri())) continue;
            TreePath cp = new TreePath(cu);
            for (Tree d : cu.getTypeDecls()) {
                Element e = trees.getElement(new TreePath(cp, d));
                if (e != null) srcTop.add(e);
            }
        }
    }

    boolean isSrc(Element e) {
        if (e == null) return false;
        TypeElement t = outermost(e);
        return t != null && srcTop.contains(t);
    }

    boolean isR(Element e) {
        Element x = e;
        while (x != null) {
            if (x instanceof TypeElement && ((TypeElement) x).getQualifiedName().contentEquals(OLD_APP_PKG + ".R")) return true;
            x = x.getEnclosingElement();
        }
        return false;
    }

    static String pkgOf(Element e) {
        while (e != null && !(e instanceof PackageElement)) e = e.getEnclosingElement();
        return e == null ? "" : ((PackageElement) e).getQualifiedName().toString();
    }

    static TypeElement outermost(Element e) {
        TypeElement last = null;
        while (e != null) {
            if (e instanceof TypeElement) last = (TypeElement) e;
            e = e.getEnclosingElement();
        }
        return last;
    }

    // =====================================================================
    // collection pass
    static void inc(Map<String, Integer> m, String k) { m.merge(k, 1, Integer::sum); }

    void collect() {
        indexSources();
        for (CompilationUnitTree cu : units) {
            if (cu.getSourceFile().toUri().equals(rJava.toUri())) continue;
            new Collector(cu).scan(cu, null);
        }
    }

    class Collector extends TreePathScanner<Void, Void> {
        final CompilationUnitTree cu;
        Deque<CI> classStack = new ArrayDeque<>();
        Deque<MI> methodStack = new ArrayDeque<>();
        Deque<FI> fieldStack = new ArrayDeque<>();

        Collector(CompilationUnitTree cu) { this.cu = cu; }

        @Override
        public Void visitClass(ClassTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            CI ci = null;
            if (e instanceof TypeElement) {
                for (Element m : elements.getAllMembers((TypeElement) e))
                    if (m.getKind() == ElementKind.METHOD && !isSrc(m)) libMethodNames.add(m.getSimpleName().toString());
            }
            if (e instanceof TypeElement && !t.getSimpleName().isEmpty()) {
                TypeElement te = (TypeElement) e;
                ci = new CI();
                ci.el = te; ci.cu = cu; ci.tree = t;
                ci.oldPkg = pkgOf(te);
                ci.oldSimple = te.getSimpleName().toString();
                ci.oldBin = elements.getBinaryName(te).toString();
                ci.topLevel = te.getNestingKind() == NestingKind.TOP_LEVEL;
                if (!ci.topLevel) {
                    Element enc = te.getEnclosingElement();
                    if (enc instanceof TypeElement) ci.outer = classes.get(enc);
                }
                classes.put(te, ci);
                if (ci.topLevel) topLevel.add(ci);
            }
            if (ci != null) classStack.push(ci);
            // member counts
            if (ci != null) {
                for (Tree m : t.getMembers()) {
                    if (m instanceof MethodTree) {
                        ci.methodCount++;
                        if (((MethodTree) m).getModifiers().getFlags().contains(Modifier.STATIC)) ci.staticMethodCount++;
                    } else if (m instanceof VariableTree) ci.fieldCount++;
                }
            }
            super.visitClass(t, v);
            if (ci != null) classStack.pop();
            return null;
        }

        @Override
        public Void visitMethod(MethodTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            MI mi = null;
            if (e instanceof ExecutableElement && sp.getStartPosition(cu, t) >= 0 && (((JCTree.JCMethodDecl) t).mods.flags & GENERATEDCONSTR) == 0) {
                mi = new MI();
                mi.el = (ExecutableElement) e; mi.tree = t; mi.cu = cu;
                methods.put(mi.el, mi);
                analyzeShape(mi);
            }
            if (mi != null) methodStack.push(mi);
            super.visitMethod(t, v);
            if (mi != null) methodStack.pop();
            return null;
        }

        void analyzeShape(MI mi) {
            BlockTree body = mi.tree.getBody();
            if (body == null || body.getStatements().size() != 1) return;
            StatementTree st = body.getStatements().get(0);
            Element self = mi.el.getEnclosingElement();
            TreePath pm = getCurrentPath();                    // method
            TreePath pb = new TreePath(pm, body);
            TreePath ps = new TreePath(pb, st);
            if (st instanceof ReturnTree && mi.tree.getParameters().isEmpty()) {
                ExpressionTree ex = ((ReturnTree) st).getExpression();
                if (ex == null) return;
                TreePath pe = new TreePath(ps, ex);
                while (ex instanceof ParenthesizedTree) { ex = ((ParenthesizedTree) ex).getExpression(); pe = new TreePath(pe, ex); }
                VariableElement f = fieldAt(pe);
                if (f != null && f.getEnclosingElement().equals(self)) mi.getterField = f;
            } else if (st instanceof ExpressionStatementTree && mi.tree.getParameters().size() == 1) {
                ExpressionTree ex = ((ExpressionStatementTree) st).getExpression();
                if (ex instanceof AssignmentTree) {
                    TreePath pa = new TreePath(new TreePath(ps, ex), ((AssignmentTree) ex).getVariable());
                    VariableElement f = fieldAt(pa);
                    ExpressionTree rhs = ((AssignmentTree) ex).getExpression();
                    if (f != null && f.getEnclosingElement().equals(self) && rhs instanceof IdentifierTree
                            && ((IdentifierTree) rhs).getName().contentEquals(mi.tree.getParameters().get(0).getName()))
                        mi.setterField = f;
                }
            }
        }

        VariableElement fieldAt(TreePath p) {
            Element e = trees.getElement(p);
            if (e instanceof VariableElement && e.getKind() == ElementKind.FIELD) return (VariableElement) e;
            return null;
        }

        @Override
        public Void visitVariable(VariableTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            FI fi = null;
            if (e instanceof VariableElement && e.getKind() == ElementKind.FIELD && sp.getStartPosition(cu, t) >= 0) {
                fi = new FI();
                fi.el = (VariableElement) e; fi.tree = t; fi.cu = cu;
                fields.put(fi.el, fi);
            }
            if (e != null && (e.getKind() == ElementKind.LOCAL_VARIABLE || e.getKind() == ElementKind.PARAMETER
                    || e.getKind() == ElementKind.EXCEPTION_PARAMETER || e.getKind() == ElementKind.RESOURCE_VARIABLE))
                localsByCU.computeIfAbsent(cu, k -> new HashSet<>()).add(e.getSimpleName().toString());
            if (fi != null) {
                fieldStack.push(fi);
                fieldRefCUs.computeIfAbsent(fi.el, k -> new HashSet<>()).add(cu);
            }
            super.visitVariable(t, v);
            if (fi != null) fieldStack.pop();
            return null;
        }

        @Override
        public Void visitAssignment(AssignmentTree t, Void v) {
            VariableElement f = fieldAt(new TreePath(getCurrentPath(), t.getVariable()));
            if (f != null && t.getExpression() instanceof IdentifierTree) {
                Element r = trees.getElement(new TreePath(getCurrentPath(), t.getExpression()));
                if (r != null && r.getKind() == ElementKind.PARAMETER) {
                    FI fi = fields.get(f);
                    String pn = r.getSimpleName().toString();
                    if (fi != null && fi.paramHint == null && goodHint(pn)) fi.paramHint = pn;
                    else if (fi == null) pendingHints.put(f, pn);
                }
            }
            return super.visitAssignment(t, v);
        }

        @Override
        public Void visitIdentifier(IdentifierTree t, Void v) {
            note(trees.getElement(getCurrentPath()));
            return super.visitIdentifier(t, v);
        }

        @Override
        public Void visitMemberSelect(MemberSelectTree t, Void v) {
            note(trees.getElement(getCurrentPath()));
            return super.visitMemberSelect(t, v);
        }

        @Override
        public Void visitLiteral(LiteralTree t, Void v) {
            if (t.getKind() == Tree.Kind.STRING_LITERAL) {
                String s = String.valueOf(t.getValue());
                if (s.contains("android.ext") || s.contains("android/ext") || s.contains("gg_") || s.contains("luaj") || s.contains("lasm")
                        || s.contains("android.fix") || s.contains("android.lang") || s.contains(OLD_APP_PKG))
                    literalCandidates.add(cu.getSourceFile().getName() + ": " + s);
            }
            return super.visitLiteral(t, v);
        }

        void note(Element e) {
            if (e == null) return;
            CI cur = classStack.peek();
            MI mi = methodStack.peek();
            FI fi = fieldStack.peek();
            if (e.getKind() == ElementKind.FIELD && e.getEnclosingElement() instanceof TypeElement && isR(e)) {
                String cat = e.getEnclosingElement().getSimpleName().toString();
                String key = cat + ":" + e.getSimpleName();
                if (cur != null) inc(cur.res, key);
                if (mi != null) inc(mi.res, key);
                if (fi != null) inc(fi.res, key);
            } else if (e.getKind() == ElementKind.FIELD && e.getEnclosingElement() instanceof TypeElement) {
                fieldRefCUs.computeIfAbsent(e, k -> new HashSet<>()).add(cu);
            } else if (e instanceof ExecutableElement && e.getKind() == ElementKind.METHOD) {
                String n = e.getSimpleName().toString();
                if (!obfMethod(n)) {
                    if (cur != null) inc(cur.callees, n);
                    if (mi != null) inc(mi.callees, n);
                }
            } else if (e instanceof TypeElement && cur != null && e != cur.el && isSrc(e)) {
                String n = outermost(e).getSimpleName().toString();
                if (!obfClassPart(n.split("\\$")[0])) inc(cur.classRefs, n);
            }
        }
    }

    Map<VariableElement, String> pendingHints = new HashMap<>();
    Map<CompilationUnitTree, Set<String>> localsByCU = new HashMap<>();
    Map<Element, Set<CompilationUnitTree>> fieldRefCUs = new HashMap<>();
    Set<String> libMethodNames = new HashSet<>();
    List<String> literalCandidates = new ArrayList<>();

    static boolean goodHint(String n) {
        if (n.length() < 4) return false;
        if (n.matches("(str|obj|arr|bArr|iArr|cls|map|list|bool|view\\d*|string|object|array)\\d*")) return false;
        return !n.matches(".*\\d$") || n.length() > 6;
    }

    // =====================================================================
    // obfuscation heuristics
    static boolean obfClassPart(String p) { return p.matches("[A-Za-z]{1,2}\\d{0,3}"); }
    static boolean obfMethod(String n) { return n.matches("[A-Za-z]{1,2}\\d{0,3}"); }
    static boolean obfField(String n) {
        return n.matches("[A-Za-z]{1,2}\\d{0,3}") || n.matches("f\\d+[a-z]{0,2}");
    }

    static String pascal(String s) {
        StringBuilder b = new StringBuilder();
        for (String part : s.split("[^A-Za-z0-9]+")) {
            if (part.isEmpty()) continue;
            b.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return b.toString();
    }

    static String lowerFirst(String s) {
        if (s.isEmpty()) return s;
        // keep acronyms like URL -> url
        int i = 0;
        while (i < s.length() && Character.isUpperCase(s.charAt(i)) && (i + 1 >= s.length() || Character.isUpperCase(s.charAt(i + 1)) || i == 0)) i++;
        if (i > 1 && i < s.length()) i--; // URLConnection -> urlConnection
        if (i == 0) i = 1;
        return s.substring(0, i).toLowerCase() + s.substring(i);
    }

    static List<String> words(String pascal) {
        List<String> w = new ArrayList<>();
        Matcher m = Pattern.compile("[A-Z]+(?![a-z])|[A-Z]?[a-z]+|\\d+").matcher(pascal);
        while (m.find()) w.add(m.group());
        return w;
    }

    static String limitWords(String pascal, int n) {
        List<String> w = words(pascal);
        if (w.size() <= n) return pascal;
        return String.join("", w.subList(0, n));
    }

    static String best(Map<String, Integer> m, Predicate2 p) {
        String bk = null; int bv = -1;
        for (Map.Entry<String, Integer> e : new TreeMap<>(m).entrySet()) {
            if (!p.ok(e.getKey())) continue;
            if (e.getValue() > bv) { bv = e.getValue(); bk = e.getKey(); }
        }
        return bk;
    }

    interface Predicate2 { boolean ok(String s); }

    // =====================================================================
    // class planning
    static final String[][] ROLE_RULES = {
            {"android.app.Activity", "Activity"},
            {"android.app.Service", "Service"},
            {"android.content.BroadcastReceiver", "Receiver"},
            {"android.content.ContentProvider", "Provider"},
            {"android.app.Dialog", "Dialog"},
            {"android.widget.BaseAdapter", "Adapter"},
            {"android.widget.ArrayAdapter", "Adapter"},
            {"android.widget.Adapter", "Adapter"},
            {"android.view.LayoutInflater", "Inflater"},
            {"android.view.ContextThemeWrapper", "ThemeContext"},
            {"android.content.ContextWrapper", "ContextWrapper"},
            {"android.inputmethodservice.KeyboardView", "KeyboardView"},
            {"android.view.View", "View"},
            {"android.view.Menu", "Menu"},
            {"android.view.MenuItem", "MenuItem"},
            {"java.lang.Thread", "Thread"},
            {"android.os.Handler", "Handler"},
            {"android.os.AsyncTask", "AsyncTask"},
            {"java.lang.Throwable", "Exception"},
            {"java.io.InputStream", "InputStream"},
            {"java.io.OutputStream", "OutputStream"},
            {"java.io.Reader", "Reader"},
            {"java.io.Writer", "Writer"},
            {"android.text.TextWatcher", "TextWatcher"},
            {"android.text.InputFilter", "InputFilter"},
            {"android.widget.Filter", "Filter"},
            {"java.util.Comparator", "Comparator"},
            {"java.util.concurrent.Callable", "Callable"},
            {"java.lang.Runnable", "Task"},
            {"android.os.Parcelable", "Parcel"},
            {"java.io.Serializable", "Data"},
            {"java.lang.CharSequence", "Text"},
            {"java.util.Map", "Map"},
            {"java.util.List", "List"},
    };

    Set<String> allSupertypeNames(TypeElement te) {
        Set<String> out = new LinkedHashSet<>();
        Deque<TypeMirror> q = new ArrayDeque<>();
        q.add(te.asType());
        Set<String> seen = new HashSet<>();
        while (!q.isEmpty()) {
            TypeMirror tm = q.poll();
            for (TypeMirror s : types.directSupertypes(tm)) {
                Element se = types.asElement(s);
                if (se instanceof TypeElement) {
                    String qn = ((TypeElement) se).getQualifiedName().toString();
                    if (seen.add(qn)) { out.add(qn); q.add(s); }
                }
            }
        }
        return out;
    }

    String computeRole(CI ci) {
        if (ci.role != null) return ci.role;
        ci.role = "";
        TypeElement te = ci.el;
        String role = null;
        if (te.getKind() == ElementKind.ENUM) role = "Type";
        else {
            Set<String> sup = allSupertypeNames(te);
            for (String[] r : ROLE_RULES) {
                if (sup.contains(r[0])) { role = r[1]; break; }
            }
            if (role == null) {
                // listener interfaces
                for (TypeMirror it : te.getInterfaces()) {
                    String n = types.asElement(it).getSimpleName().toString();
                    if (n.endsWith("Listener") || n.endsWith("Callback")) {
                        role = n.startsWith("On") ? n.substring(2) : n;
                        break;
                    }
                }
            }
            if (role == null && te.getSuperclass().getKind() != TypeKind.NONE) {
                Element se = types.asElement(te.getSuperclass());
                CI parent = se instanceof TypeElement ? classes.get(se) : null;
                if (parent != null) {
                    String pr = computeRole(parent);
                    if (!pr.isEmpty()) role = pr;
                }
            }
            if (role == null && te.getKind() == ElementKind.INTERFACE) {
                boolean listener = false;
                for (Element m : te.getEnclosedElements()) if (m.getKind() == ElementKind.METHOD) listener = true;
                role = listener ? "Callback" : "Constants";
            }
            if (role == null && ci.methodCount > 0 && ci.staticMethodCount == ci.methodCount) role = "Utils";
            if (role == null && ci.methodCount == 0) role = "Constants";
            if (role == null) {
                // class implementing a source interface: use the interface role
                for (TypeMirror it : te.getInterfaces()) {
                    Element ie = types.asElement(it);
                    CI ici = ie instanceof TypeElement ? classes.get(ie) : null;
                    if (ici != null) {
                        String pr = computeRole(ici);
                        if (!pr.isEmpty() && !pr.equals("Callback")) { role = pr; break; }
                    }
                }
            }
            if (role == null) role = "Helper";
        }
        ci.role = role;
        return role;
    }

    String subjectOf(CI ci) {
        String s = best(ci.res, k -> k.startsWith("layout:"));
        if (s != null) return limitWords(pascal(s.substring(7)), 3);
        // weighted: string/id/drawable
        Map<String, Integer> w = new HashMap<>();
        for (Map.Entry<String, Integer> e : ci.res.entrySet()) {
            String k = e.getKey();
            int mul = k.startsWith("id:") ? 3 : k.startsWith("string:") ? 2 : 1;
            if (k.startsWith("styleable:") || k.startsWith("attr:")) continue;
            w.merge(k, e.getValue() * mul, Integer::sum);
        }
        String r = best(w, k -> true);
        if (r != null) return limitWords(pascal(r.substring(r.indexOf(':') + 1)), 3);
        String c = best(ci.classRefs, k -> !k.contains("$"));
        if (c != null) return limitWords(pascal(c), 2);
        String m = best(ci.callees, k -> k.length() > 4 && !k.matches("(toString|equals|hashCode|append|valueOf|length|size|iterator|hasNext|next|getMessage|get|put)"));
        if (m != null) return limitWords(pascal(m.replaceFirst("^(get|set|is|has|on)(?=[A-Z])", "")), 2);
        return "";
    }

    final Set<String> usedNames = new HashSet<>();   // newPkg + "." + lowercase simple
    final Set<String> reservedSimple = new HashSet<>(Arrays.asList("String", "Object", "Class", "Thread", "Runnable",
            "Exception", "Error", "Integer", "Long", "Math", "System", "Process", "Void", "Boolean", "Byte", "Short",
            "Character", "Double", "Float", "Number", "Enum", "Override", "R"));

    void planClasses() {
        registerR();
        List<CI> order = new ArrayList<>(topLevel);
        order.sort(Comparator.comparing(c -> c.oldBin));
        // reserve readable names first so obfuscated classes never take them
        Map<String, CI> byBin = new HashMap<>();
        for (CI c : order) byBin.put(c.oldBin, c);
        // pass 1: package assignment depends on role; names depend on owners. Do names first (memoized).
        for (CI c : order) assignTopLevel(c, byBin);
        // nested member classes
        for (CI c : classes.values()) if (!c.topLevel && !c.external) assignNested(c);
    }

    void registerR() {
        // R maps to namespace package
        for (CompilationUnitTree cu : units) {
            if (!cu.getSourceFile().toUri().equals(rJava.toUri())) continue;
            for (Tree t : cu.getTypeDecls()) {
                if (t instanceof ClassTree) {
                    TypeElement te = (TypeElement) trees.getElement(trees.getPath(cu, t));
                    CI ci = new CI();
                    ci.el = te; ci.cu = cu; ci.tree = (ClassTree) t; ci.topLevel = true; ci.external = true;
                    ci.oldPkg = OLD_APP_PKG; ci.oldSimple = "R"; ci.oldBin = OLD_APP_PKG + ".R";
                    ci.newPkg = ROOT; ci.newSimple = "R"; ci.rule = "generated R (namespace)";
                    classes.put(te, ci);
                    usedNames.add(ci.newPkg + ".r");
                }
            }
        }
    }

    boolean allReadable(String[] parts) {
        for (String p : parts) if (obfClassPart(p)) return false;
        return true;
    }

    Set<CI> naming = new HashSet<>();

    void assignTopLevel(CI c, Map<String, CI> byBin) {
        if (c.newSimple != null) return;
        if (!naming.add(c)) { c.newSimple = "Cycle" + c.oldSimple; return; }
        String[] parts = c.oldSimple.split("\\$");
        String name;
        CI owner = null;
        if (parts.length > 1) {
            String ownerBin = c.oldPkg + "." + String.join("$", Arrays.copyOf(parts, parts.length - 1));
            owner = byBin.get(ownerBin);
            if (owner != null) assignTopLevel(owner, byBin);
        }
        String role = computeRole(c);
        if (allReadable(parts)) {
            StringBuilder sb = new StringBuilder();
            for (String p : parts) sb.append(Character.toUpperCase(p.charAt(0))).append(p.substring(1));
            name = sb.toString();
            c.rule = parts.length > 1 ? "flatten '$' of readable name" : "kept (readable)";
        } else if (owner != null) {
            String last = parts[parts.length - 1];
            String base = obfClassPart(last) ? limitWords(owner.newSimple, 2) : owner.newSimple;
            if (!obfClassPart(last)) {
                name = base + Character.toUpperCase(last.charAt(0)) + last.substring(1);
                c.rule = "owner + readable suffix";
            } else {
                String subj = limitWords(subjectOf(c), 2);
                String rs = roleSuffix(role);
                if (rs.equals("Helper") && !subj.isEmpty()) rs = "";
                name = base + (subj.isEmpty() || base.contains(subj) ? "" : subj) + (subj.endsWith(rs) || base.endsWith(rs) ? "" : rs);
                c.rule = "owner + subject/role";
            }
        } else {
            String subj = subjectOf(c);
            String suf = roleSuffix(role);
            if (subj.isEmpty()) {
                name = suf + pascal(c.oldSimple.replace("$", "_"));
                c.rule = "role + old name";
            } else {
                name = (subj.endsWith(suf) || suf.equals("Helper") && !subj.isEmpty() ? subj + (subj.endsWith(suf) ? "" : "Helper") : subj + suf);
                c.rule = "subject (resources/refs) + role";
            }
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) name = "C" + name;
        name = unique(c, name);
        c.newSimple = name;
        c.newPkg = pkgFor(c, owner);
        usedNames.add((c.newPkg + "." + name).toLowerCase());
        naming.remove(c);
    }

    String unique(CI c, String name) {
        // uniqueness is resolved after package known; here only guard reserved + global lowercase dupes
        String cand = name;
        if (reservedSimple.contains(cand)) cand = cand + "Impl";
        return cand;
    }

    static String roleSuffix(String role) {
        switch (role) {
            case "Type": return "Type";
            case "Constants": return "Constants";
            default: return role;
        }
    }

    // package layout
    String pkgFor(CI c, CI owner) {
        String op = c.oldPkg;
        if (op.equals(OLD_APP_PKG)) return ROOT + ".app";
        switch (op) {
            case "android.fix": return ROOT + ".widget";
            case "android.lang": return ROOT + ".system.process";
            case "android.app": return ROOT + ".system";
            case "gg_a": return ROOT + ".ui.base";
            case "gg_b": return ROOT + ".io";
            case "gg_c": return ROOT + ".ui.menu";
            case "gg_d": return ROOT + ".data";
            case "gg_e": return ROOT + ".lua.support";
            case "gg_f": return ROOT + ".lua.runtime";
            case "gg_g": return ROOT + ".lua.compiler";
            case "lasm": return ROOT + ".lua.asm";
            case "luaj": return ROOT + ".lua";
        }
        if (op.startsWith("luaj.")) return ROOT + ".lua" + op.substring(4);
        if (op.equals("android.ext")) {
            if (owner != null && owner.newPkg != null) return owner.newPkg;
            String n = c.newSimple;
            if (n.equals("Tools") || n.startsWith("Tools")) return ROOT + ".util";
            if (n.startsWith("Config")) return ROOT + ".config";
            if (n.startsWith("Script")) return ROOT + ".script";
            if (n.startsWith("MainService")) return ROOT + ".service";
            if (n.equals("Cat") || n.equals("GgNoop") || n.equals("InOut")) return ROOT + ".core";
            if (n.startsWith("Edit")) return ROOT + ".ui.edit";
            switch (c.role) {
                case "Activity": return ROOT + ".ui.activity";
                case "Dialog": return ROOT + ".ui.dialog";
                case "View": case "KeyboardView": return ROOT + ".ui.view";
                case "Adapter": return ROOT + ".ui.adapter";
                case "Inflater": case "ThemeContext": case "ContextWrapper": return ROOT + ".ui.base";
                case "Service": return ROOT + ".service";
                case "Receiver": return ROOT + ".receiver";
                case "Provider": return ROOT + ".provider";
                case "Thread": case "Handler": case "AsyncTask": case "Task": case "Callable": return ROOT + ".concurrent";
                case "Exception": return ROOT + ".exception";
                case "InputStream": case "OutputStream": case "Reader": case "Writer": return ROOT + ".io";
                case "TextWatcher": case "InputFilter": case "Filter": case "Menu": case "MenuItem": return ROOT + ".ui.listener";
                case "Type": case "Data": case "Parcel": case "Constants": return ROOT + ".model";
                case "Utils": return ROOT + ".util";
                default:
                    if (c.role.endsWith("Listener")) return ROOT + ".ui.listener";
                    return ROOT + ".core";
            }
        }
        return ROOT + ".misc." + op;
    }

    void assignNested(CI c) {
        String n = c.oldSimple;
        if (c.el.getNestingKind() != NestingKind.MEMBER || !obfClassPart(n)) { c.newSimple = n; c.newPkg = c.outer == null ? "" : c.outer.newPkg; c.rule = "nested kept"; return; }
        String role = computeRole(c);
        String subj = subjectOf(c);
        String name = (subj.isEmpty() ? pascal(n) : subj) + roleSuffix(role);
        c.newSimple = name;
        c.newPkg = c.outer == null ? "" : c.outer.newPkg;
        c.rule = "nested subject/role";
    }

    // resolve collisions after all packages are known
    void resolveClassCollisions() {
        Map<String, List<CI>> byKey = new TreeMap<>();
        for (CI c : classes.values()) {
            if (c.external || !c.topLevel) continue;
            byKey.computeIfAbsent((c.newPkg + "." + c.newSimple).toLowerCase(), k -> new ArrayList<>()).add(c);
        }
        Set<String> taken = new HashSet<>(byKey.keySet());
        for (Map.Entry<String, List<CI>> e : new ArrayList<>(byKey.entrySet())) {
            List<CI> l = e.getValue();
            if (l.size() < 2) continue;
            l.sort(Comparator.comparing(c -> c.oldBin));
            // readable (kept) classes keep their names
            l.sort(Comparator.comparingInt((CI c) -> c.rule.startsWith("kept") ? 0 : 1).thenComparing(c -> c.oldBin));
            int i = 0;
            for (CI c : l) {
                if (i++ == 0) continue;
                String base = c.newSimple;
                int k = i;
                String cand;
                do { cand = base + k++; } while (taken.contains((c.newPkg + "." + cand).toLowerCase()));
                c.newSimple = cand;
                taken.add((c.newPkg + "." + cand).toLowerCase());
                c.rule += " +counter";
            }
        }
    }

    // nested classes must not collide with anything either (rare)
    // =====================================================================
    // fields
    void planFields() {
        resolveClassCollisions();
        // nested class renames collisions within outer
        Map<String, Integer> nestedSeen = new HashMap<>();
        for (CI c : classes.values()) {
            if (c.topLevel || c.external) continue;
            String key = (c.outer == null ? "" : c.outer.oldBin) + "." + c.newSimple;
            int n = nestedSeen.merge(key, 1, Integer::sum);
            if (n > 1) c.newSimple = c.newSimple + n;
        }
        for (Map.Entry<VariableElement, String> e : pendingHints.entrySet()) {
            FI fi = fields.get(e.getKey());
            if (fi != null && fi.paramHint == null && goodHint(e.getValue())) fi.paramHint = e.getValue();
        }
        buildFamilies();
        List<FI> list = new ArrayList<>(fields.values());
        for (FI fi : list) {
            String old = fi.el.getSimpleName().toString();
            Element enc = fi.el.getEnclosingElement();
            if (!(enc instanceof TypeElement)) continue;
            if (fi.el.getKind() == ElementKind.ENUM_CONSTANT) continue;
            if (!obfField(old)) continue;
            if (!isSrc(enc)) continue;
            fi.newName = fieldStem(fi);
        }
        // uniqueness
        for (FI fi : list) {
            if (fi.newName == null) continue;
            TypeElement owner = (TypeElement) fi.el.getEnclosingElement();
            String base = fi.newName;
            int k = 1;
            while (true) {
                String cand = k == 1 ? base : base + k;
                k++;
                boolean clash = isKeyword(cand);
                Set<CompilationUnitTree> cus = fieldRefCUs.getOrDefault(fi.el, Collections.emptySet());
                for (CompilationUnitTree cu : cus) if (localsByCU.getOrDefault(cu, Collections.emptySet()).contains(cand)) clash = true;
                if (!clash && !famNames.computeIfAbsent(find(owner), x -> new HashSet<>()).contains("f:" + cand)) {
                    famNames.get(find(owner)).add("f:" + cand);
                    fi.newName = cand;
                    break;
                }
            }
        }
    }

    String fieldStem(FI fi) {
        boolean constant = fi.el.getModifiers().containsAll(Arrays.asList(Modifier.STATIC, Modifier.FINAL));
        String res = best(fi.res, k -> !k.startsWith("styleable:") && !k.startsWith("attr:"));
        TypeMirror t = fi.el.asType();
        if (res != null) {
            String cat = res.substring(0, res.indexOf(':'));
            String nm = res.substring(res.indexOf(':') + 1);
            String base = lowerFirst(pascal(nm)) + (cat.equals("id") ? "" : pascal(cat));
            if (constant) return upperSnake(base);
            return base;
        }
        if (fi.paramHint != null && !constant) return fi.paramHint;
        String n;
        switch (t.getKind()) {
            case BOOLEAN: n = "flag"; break;
            case BYTE: n = "byteValue"; break;
            case SHORT: n = "shortValue"; break;
            case INT: n = "intValue"; break;
            case LONG: n = "longValue"; break;
            case FLOAT: n = "floatValue"; break;
            case DOUBLE: n = "doubleValue"; break;
            case CHAR: n = "charValue"; break;
            case ARRAY: n = arrayName((ArrayType) t); break;
            case DECLARED: {
                TypeElement te = (TypeElement) ((DeclaredType) t).asElement();
                String sn = te.getSimpleName().toString();
                CI ci = classes.get(te);
                if (ci != null && ci.newSimple != null) sn = ci.newSimple;
                if (sn.equals("String")) n = "text";
                else if (sn.equals("Object")) n = "object";
                else n = lowerFirst(sn);
                break;
            }
            default: n = "value";
        }
        if (constant) return upperSnake(n);
        return n;
    }

    String arrayName(ArrayType t) {
        TypeMirror c = t.getComponentType();
        String e;
        if (c.getKind().isPrimitive()) e = c.getKind().toString().toLowerCase();
        else if (c.getKind() == TypeKind.DECLARED) {
            TypeElement te = (TypeElement) ((DeclaredType) c).asElement();
            CI ci = classes.get(te);
            e = lowerFirst(ci != null && ci.newSimple != null ? ci.newSimple : te.getSimpleName().toString());
        } else if (c.getKind() == TypeKind.ARRAY) e = "nested";
        else e = "item";
        return e + "Array";
    }

    static String upperSnake(String camel) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char ch = camel.charAt(i);
            if (i > 0 && Character.isUpperCase(ch) && (Character.isLowerCase(camel.charAt(i - 1)) || Character.isDigit(camel.charAt(i - 1)))) b.append('_');
            b.append(Character.toUpperCase(ch));
        }
        return b.toString();
    }

    // ---- families (connected inheritance components of source classes)
    Map<TypeElement, TypeElement> famParent = new HashMap<>();
    Map<TypeElement, Set<String>> famNames = new HashMap<>();
    Map<TypeElement, Map<String, String>> famRenamedFrom = new HashMap<>();

    TypeElement find(TypeElement t) {
        famParent.putIfAbsent(t, t);
        TypeElement p = famParent.get(t);
        if (p == t) return t;
        TypeElement r = find(p);
        famParent.put(t, r);
        return r;
    }

    void union(TypeElement a, TypeElement b) {
        TypeElement ra = find(a), rb = find(b);
        if (ra != rb) famParent.put(ra, rb);
    }

    void buildFamilies() {
        for (CI c : classes.values()) {
            if (c.external) continue;
            find(c.el);
            List<TypeMirror> sups = new ArrayList<>();
            if (c.el.getSuperclass().getKind() != TypeKind.NONE) sups.add(c.el.getSuperclass());
            sups.addAll(c.el.getInterfaces());
            for (TypeMirror s : sups) {
                Element se = types.asElement(s);
                if (se instanceof TypeElement && classes.containsKey(se) && !classes.get(se).external) union(c.el, (TypeElement) se);
            }
        }
        // preload names of every member of each family: existing names that will not change
        for (CI c : classes.values()) {
            if (c.external) continue;
            Set<String> set = famNames.computeIfAbsent(find(c.el), k -> new HashSet<>());
            for (Element m : elements.getAllMembers(c.el)) {
                if (m.getKind() == ElementKind.FIELD && !isSrc(m)) set.add("f:" + m.getSimpleName());
                else if (m.getKind() == ElementKind.METHOD && !isSrc(m)) {
                    set.add(sigKey((ExecutableElement) m, m.getSimpleName().toString()));
                    set.add("plain:" + m.getSimpleName());
                }
            }
            for (Element m : c.el.getEnclosedElements()) {
                if (m.getKind() == ElementKind.FIELD) {
                    FI fi = fields.get(m);
                    if (fi == null || !obfField(m.getSimpleName().toString()) || m.getKind() == ElementKind.ENUM_CONSTANT) set.add("f:" + m.getSimpleName());
                } else if (m.getKind() == ElementKind.METHOD) {
                    if (!obfMethod(m.getSimpleName().toString())) {
                        set.add(sigKey((ExecutableElement) m, m.getSimpleName().toString()));
                        set.add("plain:" + m.getSimpleName());
                    }
                }
            }
        }
    }

    String sigKey(ExecutableElement m, String name) {
        StringBuilder b = new StringBuilder("m:").append(name).append('(');
        for (VariableElement p : m.getParameters()) b.append(types.erasure(p.asType())).append(',');
        return b.append(')').toString();
    }

    String uniqueMember(TypeElement owner, String name, String prefix, Element el, ExecutableElement sigFrom) {
        Set<String> set = famNames.computeIfAbsent(find(owner), k -> new HashSet<>());
        String cand = name;
        int k = 2;
        while (true) {
            String key = sigFrom == null ? prefix + cand : sigKey(sigFrom, cand);
            if (!set.contains(key) && !isKeyword(cand)) { set.add(key); return cand; }
            cand = name + k++;
        }
    }

    static final Set<String> KW = new HashSet<>(Arrays.asList("abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
            "class", "const", "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "goto",
            "if", "implements", "import", "instanceof", "int", "interface", "long", "native", "new", "package", "private", "protected",
            "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this", "throw", "throws", "transient",
            "try", "void", "volatile", "while", "true", "false", "null"));
    static boolean isKeyword(String s) { return KW.contains(s); }

    // =====================================================================
    // methods: override groups
    int[] uf;

    int ufFind(int x) { while (uf[x] != x) { uf[x] = uf[uf[x]]; x = uf[x]; } return x; }
    void ufUnion(int a, int b) { a = ufFind(a); b = ufFind(b); if (a != b) uf[a] = b; }

    List<MI> methodList;
    Map<ExecutableElement, Integer> methodIdx = new HashMap<>();
    Set<Integer> blockedGroups = new HashSet<>();

    void planMethods() {
        methodList = new ArrayList<>(methods.values());
        uf = new int[methodList.size()];
        for (int i = 0; i < uf.length; i++) { uf[i] = i; methodIdx.put(methodList.get(i).el, i); }
        Set<Integer> blockedRoots = new HashSet<>();
        for (CI c : classes.values()) {
            if (c.external) continue;
            // every type in the hierarchy of c (including c)
            List<TypeElement> chain = new ArrayList<>();
            Deque<TypeElement> q = new ArrayDeque<>();
            Set<TypeElement> seen = Collections.newSetFromMap(new IdentityHashMap<>());
            q.add(c.el); seen.add(c.el);
            while (!q.isEmpty()) {
                TypeElement t = q.poll();
                chain.add(t);
                List<TypeMirror> sups = new ArrayList<>();
                if (t.getSuperclass().getKind() != TypeKind.NONE) sups.add(t.getSuperclass());
                sups.addAll(t.getInterfaces());
                for (TypeMirror sm : sups) {
                    Element se = types.asElement(sm);
                    if (se instanceof TypeElement && seen.add((TypeElement) se)) q.add((TypeElement) se);
                }
            }
            Map<String, List<ExecutableElement>> byName = new HashMap<>();
            for (TypeElement t : chain) {
                for (Element m : t.getEnclosedElements()) {
                    if (m.getKind() != ElementKind.METHOD) continue;
                    if (m.getModifiers().contains(Modifier.STATIC) || m.getModifiers().contains(Modifier.PRIVATE)) continue;
                    byName.computeIfAbsent(m.getSimpleName().toString(), k -> new ArrayList<>()).add((ExecutableElement) m);
                }
            }
            for (List<ExecutableElement> l : byName.values()) {
                if (l.size() < 2) continue;
                for (ExecutableElement x : l) {
                    for (ExecutableElement y : l) {
                        if (x == y || x.getEnclosingElement() == y.getEnclosingElement()) continue;
                        if (x.getParameters().size() != y.getParameters().size()) continue;
                        if (elements.overrides(x, y, c.el)) {
                            Integer ix = methodIdx.get(x), iy = methodIdx.get(y);
                            if (ix != null && iy != null) ufUnion(ix, iy);
                            else if (ix != null) blockedRoots.add(ix);
                            else if (iy != null) blockedRoots.add(iy);
                        }
                    }
                }
            }
        }
        for (int i : blockedRoots) blockedGroups.add(ufFind(i));
        // normalise blocked set after unions
        Set<Integer> bg = new HashSet<>();
        for (int i = 0; i < uf.length; i++) {
            if (blockedGroups.contains(ufFind(i)) || blockedRoots.contains(i)) bg.add(ufFind(i));
        }
        blockedGroups = bg;
        Map<Integer, List<MI>> groups = new TreeMap<>();
        for (int i = 0; i < uf.length; i++) groups.computeIfAbsent(ufFind(i), k -> new ArrayList<>()).add(methodList.get(i));
        // names first for classes, fields then methods; getter/setter need field new names
        for (Map.Entry<Integer, List<MI>> e : groups.entrySet()) {
            List<MI> g = e.getValue();
            if (skipMethodNaming || blockedGroups.contains(e.getKey())) continue;
            String old = g.get(0).el.getSimpleName().toString();
            if (g.get(0).el.getKind() != ElementKind.METHOD) continue;
            if (!obfMethod(old)) continue;
            boolean allSrcOwners = true;
            for (MI m : g) if (!old.equals(m.el.getSimpleName().toString())) allSrcOwners = false;
            if (!allSrcOwners) continue;
            String stem = methodStem(g);
            // choose a unique name across all families of members
            String name = stem;
            int k = 2;
            outer:
            while (true) {
                for (MI m : g) {
                    TypeElement owner = (TypeElement) m.el.getEnclosingElement();
                    Set<String> set = famNames.computeIfAbsent(find(owner), x -> new HashSet<>());
                    String from = famRenamedFrom.computeIfAbsent(find(owner), x -> new HashMap<>()).get(name);
                    if (set.contains(sigKey(m.el, name)) || set.contains("plain:" + name) || (from != null && !from.equals(old))
                            || isKeyword(name) || libMethodNames.contains(name)) { name = stem + k++; continue outer; }
                }
                break;
            }
            for (MI m : g) {
                TypeElement owner = (TypeElement) m.el.getEnclosingElement();
                famNames.computeIfAbsent(find(owner), x -> new HashSet<>()).add(sigKey(m.el, name));
                famRenamedFrom.computeIfAbsent(find(owner), x -> new HashMap<>()).put(name, old);
                m.newName = name;
                m.group = e.getKey();
            }
        }
        for (MI m : methodList) m.group = ufFind(methodIdx.get(m.el));
    }

    String methodStem(List<MI> g) {
        // getter / setter shapes
        for (MI m : g) {
            if (m.getterField != null) {
                FI fi = fields.get(m.getterField);
                String fn = fi != null && fi.newName != null ? fi.newName : m.getterField.getSimpleName().toString();
                String s = pascal(lowerFirst(fn.matches("[A-Z0-9_]+") ? pascalFromUpper(fn) : fn));
                boolean b = m.el.getReturnType().getKind() == TypeKind.BOOLEAN;
                return (b ? "is" : "get") + s;
            }
            if (m.setterField != null) {
                FI fi = fields.get(m.setterField);
                String fn = fi != null && fi.newName != null ? fi.newName : m.setterField.getSimpleName().toString();
                return "set" + pascal(fn.matches("[A-Z0-9_]+") ? pascalFromUpper(fn) : fn);
            }
        }
        MI rep = g.get(0);
        for (MI m : g) if (m.tree.getBody() != null) { rep = m; break; }
        Map<String, Integer> res = new HashMap<>(), call = new HashMap<>();
        for (MI m : g) {
            m.res.forEach((k, v) -> res.merge(k, v, Integer::sum));
            m.callees.forEach((k, v) -> call.merge(k, v, Integer::sum));
        }
        TypeMirror rt = rep.el.getReturnType();
        String verb;
        if (rt.getKind() == TypeKind.VOID) verb = rep.el.getParameters().isEmpty() ? "run" : "handle";
        else if (rt.getKind() == TypeKind.BOOLEAN) verb = "is";
        else verb = "get";
        String subj = "";
        String r = best(res, k -> !k.startsWith("styleable:") && !k.startsWith("attr:") && !k.startsWith("layout:"));
        String lay = best(res, k -> k.startsWith("layout:"));
        if (lay != null) { subj = pascal(lay.substring(7)); if (rt.getKind() == TypeKind.VOID) verb = "show"; else verb = "inflate"; }
        else if (r != null) subj = pascal(r.substring(r.indexOf(':') + 1));
        if (subj.isEmpty()) {
            String c = best(call, k -> k.length() > 3 && !k.matches("(toString|equals|hashCode|append|valueOf|length|size|iterator|hasNext|next|get|put|add|close|clone|remove|ordinal|name|values|isEmpty|min|max|abs)"));
            if (c != null) {
                String stripped = c.replaceFirst("^(get|set|is|has)(?=[A-Z])", "");
                subj = pascal(stripped);
                if (verb.equals("get") && c.startsWith("set")) verb = "apply";
            }
        }
        if (subj.isEmpty()) {
            TypeMirror t = rt.getKind() == TypeKind.VOID || rt.getKind().isPrimitive()
                    ? (rep.el.getParameters().isEmpty() ? null : rep.el.getParameters().get(0).asType()) : rt;
            if (t != null && t.getKind() == TypeKind.DECLARED) {
                TypeElement te = (TypeElement) ((DeclaredType) t).asElement();
                CI ci = classes.get(te);
                String sn = ci != null && ci.newSimple != null ? ci.newSimple : te.getSimpleName().toString();
                if (!sn.equals("String") && !sn.equals("Object")) subj = sn;
            } else if (t != null && t.getKind() == TypeKind.ARRAY) subj = "Array";
        }
        String old = rep.el.getSimpleName().toString();
        if (subj.isEmpty()) return verb + pascal(old);
        subj = limitWords(subj, 3);
        if (verb.equals("is") && subj.matches("(Is|Has).*")) return lowerFirst(subj);
        return verb + subj;
    }

    static String pascalFromUpper(String upper) {
        StringBuilder b = new StringBuilder();
        for (String p : upper.split("_")) {
            if (p.isEmpty()) continue;
            b.append(p.charAt(0)).append(p.substring(1).toLowerCase());
        }
        return b.toString();
    }

    // =====================================================================
    // widening for package splits
    boolean pkgChanges(Element e) { // is e's top-level class in a package that differs from old pkg relation?
        return true;
    }

    String newPkgOf(Element e) {
        TypeElement t = outermost(e);
        CI c = t == null ? null : classes.get(t);
        return c == null || c.newPkg == null ? pkgOf(e) : c.newPkg;
    }

    void planWidening() {
        // 1) classes (and members) referenced across a package split
        // done during emission scan via markAccess(); here: override groups with package-private members spanning packages
        Map<Integer, List<MI>> groups = new HashMap<>();
        for (MI m : methodList) groups.computeIfAbsent(m.group, k -> new ArrayList<>()).add(m);
        for (List<MI> g : groups.values()) {
            if (g.size() < 2) continue;
            Set<String> pk = new HashSet<>();
            boolean pp = false;
            for (MI m : g) {
                pk.add(newPkgOf(m.el));
                Set<Modifier> mods = m.el.getModifiers();
                if (!mods.contains(Modifier.PUBLIC) && !mods.contains(Modifier.PROTECTED) && !mods.contains(Modifier.PRIVATE)
                        && m.el.getEnclosingElement().getKind() != ElementKind.INTERFACE) pp = true;
            }
            if (pk.size() > 1 && pp) for (MI m : g) {
                if (m.el.getEnclosingElement().getKind() != ElementKind.INTERFACE && !m.el.getModifiers().contains(Modifier.PRIVATE)) widenSet.add(m.el);
            }
        }
    }

    boolean packageAccessOnly(Element e) {
        Set<Modifier> mods = e.getModifiers();
        if (mods.contains(Modifier.PUBLIC) || mods.contains(Modifier.PRIVATE)) return false;
        Element enc = e.getEnclosingElement();
        if (enc != null && enc.getKind() == ElementKind.INTERFACE) return false;
        return true; // default or protected
    }

    // =====================================================================
    // emission
    static class Edit {
        int s, e; String t;
        Edit(int s, int e, String t) { this.s = s; this.e = e; this.t = t; }
    }

    Map<CompilationUnitTree, String> outText = new HashMap<>();
    Map<CompilationUnitTree, String> outPath = new HashMap<>();
    Pattern stringPattern;
    Map<String, String> stringMap = new HashMap<>();

    void emit() throws IOException {
        buildStringMap();
        // two passes: first discover widening (needs sites), then produce edits
        for (CompilationUnitTree cu : units) {
            if (cu.getSourceFile().toUri().equals(rJava.toUri())) continue;
            new SiteScanner(cu, true).scan(cu, null);
        }
        for (CompilationUnitTree cu : units) {
            if (cu.getSourceFile().toUri().equals(rJava.toUri())) continue;
            SiteScanner s = new SiteScanner(cu, false);
            s.scan(cu, null);
            s.finish();
        }
        for (Map.Entry<CompilationUnitTree, String> e : outPath.entrySet()) {
            Path p = outRoot.resolve(e.getValue());
            Files.createDirectories(p.getParent());
            Files.writeString(p, outText.get(e.getKey()), StandardCharsets.UTF_8);
        }
    }

    void buildStringMap() {
        List<String> keys = new ArrayList<>();
        for (CI c : classes.values()) {
            if (c.external) {
                stringMap.put(c.oldBin, c.newFqn());
                continue;
            }
            String oldDot = c.oldPkg + "." + (c.topLevel ? c.oldSimple : binSimple(c));
            stringMap.put(oldDot, newBinary(c));
            if (!c.oldBin.equals(oldDot)) stringMap.put(c.oldBin, newBinary(c));
        }
        keys.addAll(stringMap.keySet());
        keys.sort((a, b) -> b.length() - a.length() != 0 ? b.length() - a.length() : a.compareTo(b));
        StringBuilder sb = new StringBuilder("(?<![\\w$.])(?:");
        boolean first = true;
        for (String k : keys) {
            String slash = k.replace('.', '/');
            if (!first) sb.append('|');
            first = false;
            sb.append(Pattern.quote(k)).append('|').append(Pattern.quote(slash));
        }
        sb.append(")(?![\\w$])");
        stringPattern = Pattern.compile(sb.toString());
    }

    String binSimple(CI c) {
        return c.oldBin.substring(c.oldPkg.length() + 1);
    }

    String newBinary(CI c) {
        if (c.topLevel) return c.newFqn();
        return newBinary(c.outer) + "$" + c.newSimple;
    }

    String mapString(String s) {
        Matcher m = stringPattern.matcher(s);
        StringBuilder sb = new StringBuilder();
        int last = 0;
        boolean ch = false;
        while (m.find()) {
            String k = m.group();
            boolean slash = k.indexOf('/') >= 0;
            String key = slash ? k.replace('/', '.') : k;
            String v = stringMap.get(key);
            if (v == null) continue;
            sb.append(s, last, m.start()).append(slash ? v.replace('.', '/') : v);
            last = m.end();
            ch = true;
        }
        if (!ch) return s;
        sb.append(s.substring(last));
        return sb.toString();
    }

    class SiteScanner extends TreePathScanner<Void, Void> {
        final CompilationUnitTree cu;
        final boolean discover;
        final String src;
        List<Edit> edits = new ArrayList<>();
        Deque<CI> classStack = new ArrayDeque<>();
        CI fileClass;
        // type references to resolve into imports: edit index -> CI
        List<Object[]> typeRefs = new ArrayList<>(); // {start,end,CI}
        Map<String, Set<String>> usedSimple = new HashMap<>();
        Set<String> imports = new TreeSet<>();

        SiteScanner(CompilationUnitTree cu, boolean discover) {
            this.cu = cu; this.discover = discover; this.src = text.get(cu);
        }

        CI siteClass() { return classStack.peek(); }

        @Override
        public Void visitClass(ClassTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            CI ci = e instanceof TypeElement ? classes.get(e) : null;
            if (ci != null && fileClass == null && ci.topLevel) fileClass = ci;
            if (ci != null) {
                classStack.push(ci);
                if (!discover) declEdit(ci, t);
            } else if (e instanceof TypeElement) {
                // anonymous/local class: keep nesting context of enclosing
                classStack.push(classStack.isEmpty() ? new CI() : classStack.peek());
            }
            super.visitClass(t, v);
            classStack.pop();
            return null;
        }

        void declEdit(CI ci, ClassTree t) {
            if (ci.newSimple != null && !ci.newSimple.equals(ci.oldSimple)) {
                int start = (int) sp.getStartPosition(cu, t);
                Matcher m = Pattern.compile("\\b(class|interface|enum)\\s+(" + Pattern.quote(ci.oldSimple) + ")\\b").matcher(src);
                if (m.find(start)) edits.add(new Edit(m.start(2), m.end(2), ci.newSimple));
                else notes.add("class name not found: " + ci.oldBin);
            }
            if (widenSet.contains(ci.el)) widenDecl(t.getModifiers(), (int) sp.getStartPosition(cu, t), ci.el);
        }

        void widenDecl(ModifiersTree mods, int declStart, Element el) {
            Set<Modifier> f = mods.getFlags();
            if (f.contains(Modifier.PUBLIC)) return;
            if (f.contains(Modifier.PRIVATE)) return;
            if (f.contains(Modifier.PROTECTED)) {
                Matcher m = Pattern.compile("\\bprotected\\b").matcher(src);
                int from = (int) sp.getStartPosition(cu, mods);
                if (from < 0) from = declStart;
                if (m.find(from)) { edits.add(new Edit(m.start(), m.end(), "public")); return; }
            }
            List<? extends AnnotationTree> ann = mods.getAnnotations();
            if (!ann.isEmpty()) {
                int end = (int) sp.getEndPosition(cu, ann.get(ann.size() - 1));
                // skip following whitespace to keep formatting stable
                edits.add(new Edit(end, end, " public"));
            } else {
                edits.add(new Edit(declStart, declStart, "public "));
            }
        }

        @Override
        public Void visitMethod(MethodTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            if (!discover && e instanceof ExecutableElement && sp.getStartPosition(cu, t) >= 0 && methods.containsKey(e)) {
                MI mi = methods.get(e);
                CI cls = classStack.peek();
                int start = (int) sp.getStartPosition(cu, t);
                if (e.getKind() == ElementKind.CONSTRUCTOR) {
                    if (cls != null && !cls.newSimple.equals(cls.oldSimple) && mi != null) {
                        int p = ((JCTree) t).pos;
                        if (p >= 0 && src.startsWith(cls.oldSimple, p)) edits.add(new Edit(p, p + cls.oldSimple.length(), cls.newSimple));
                        else notes.add("ctor name not found: " + cls.oldBin);
                    }
                } else if (mi != null && mi.newName != null) {
                    String old = e.getSimpleName().toString();
                    int p = namePos(t, old, start);
                    if (p >= 0) edits.add(new Edit(p, p + old.length(), mi.newName));
                    else notes.add("method name not found: " + old + " in " + cu.getSourceFile().getName());
                }
                if (widenSet.contains(e)) widenDecl(t.getModifiers(), start, e);
            }
            return super.visitMethod(t, v);
        }

        int namePos(MethodTree t, String name, int start) {
            int p = ((JCTree) t).pos;
            if (p >= 0 && src.startsWith(name, p)) return p;
            Matcher m = Pattern.compile("\\b" + Pattern.quote(name) + "\\s*\\(").matcher(src);
            if (m.find(start)) return m.start();
            return -1;
        }

        @Override
        public Void visitVariable(VariableTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            if (!discover && e instanceof VariableElement && e.getKind() == ElementKind.FIELD && sp.getStartPosition(cu, t) >= 0) {
                FI fi = fields.get(e);
                int start = (int) sp.getStartPosition(cu, t);
                if (fi != null && fi.newName != null) {
                    String old = e.getSimpleName().toString();
                    int p = ((JCTree) t).pos;
                    if (!(p >= 0 && src.startsWith(old, p))) {
                        Matcher m = Pattern.compile("\\b" + Pattern.quote(old) + "\\b").matcher(src);
                        p = -1;
                        int from = (int) sp.getEndPosition(cu, t.getType());
                        if (from >= 0 && m.find(from)) p = m.start();
                    }
                    if (p >= 0) edits.add(new Edit(p, p + old.length(), fi.newName));
                    else notes.add("field name not found: " + old);
                }
                if (widenSet.contains(e)) widenDecl(t.getModifiers(), start, e);
            }
            return super.visitVariable(t, v);
        }

        @Override
        public Void visitIdentifier(IdentifierTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            handleRef(t, e, true);
            return super.visitIdentifier(t, v);
        }

        // Existing imports. Imports of top-level source classes are dropped (finish() adds the needed ones again),
        // nested-class and static imports are rewritten to the new canonical names.
        int keptImportEnd = -1;

        String canonical(CI ci) { return ci.topLevel ? ci.newFqn() : canonical(ci.outer) + "." + ci.newSimple; }

        @Override
        public Void visitImport(ImportTree t, Void v) {
            if (!overrideMode) return super.visitImport(t, v);
            if (discover) return null;
            Tree q = t.getQualifiedIdentifier();
            int s = (int) sp.getStartPosition(cu, q), en = (int) sp.getEndPosition(cu, q);
            int stmtStart = (int) sp.getStartPosition(cu, t);
            int stmtEnd = src.indexOf(';', en) + 1;
            Element e = trees.getElement(new TreePath(getCurrentPath(), q));
            String rep = null;
            boolean drop = false;
            if (!t.isStatic() && e instanceof TypeElement && classes.containsKey(e) && !classes.get(e).external) {
                CI ci = classes.get(e);
                if (ci.topLevel) drop = true;
                else rep = canonical(ci);
            } else if (t.isStatic() && e != null && e.getEnclosingElement() instanceof TypeElement) {
                CI oc = classes.get(e.getEnclosingElement());
                if (oc != null && !oc.external) {
                    String mn = e.getSimpleName().toString();
                    if (e instanceof ExecutableElement) { MI mi = methods.get(e); if (mi != null && mi.newName != null) mn = mi.newName; }
                    else if (e instanceof VariableElement) { FI fi = fields.get(e); if (fi != null && fi.newName != null) mn = fi.newName; }
                    rep = canonical(oc) + "." + mn;
                }
            }
            if (drop) {
                int end = stmtEnd;
                while (end < src.length() && (src.charAt(end) == ' ' || src.charAt(end) == '\t')) end++;
                if (src.startsWith("\r\n", end)) end += 2;
                else if (end < src.length() && src.charAt(end) == '\n') end++;
                edits.add(new Edit(stmtStart, end, ""));
            } else {
                if (rep != null && s >= 0 && en > s) edits.add(new Edit(s, en, rep));
                keptImportEnd = Math.max(keptImportEnd, stmtEnd);
            }
            return null;
        }

        @Override
        public Void visitMemberSelect(MemberSelectTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            if (e instanceof TypeElement) {
                CI ci = classes.get(e);
                if (ci != null && ci.topLevel) {
                    // fully qualified reference to a top-level class: replace whole span
                    int s = (int) sp.getStartPosition(cu, t), en = (int) sp.getEndPosition(cu, t);
                    if (s >= 0 && en > s) {
                        if (discover) checkAccess(siteClass(), e);
                        if (!discover) typeRefs.add(new Object[]{s, en, ci});
                        recordSimple(ci.newSimple, ci.newFqn());
                        return null; // do not descend into the package qualifier
                    }
                }
            }
            handleRef(t, e, false);
            return super.visitMemberSelect(t, v);
        }

        void recordSimple(String simple, String fqn) {
            if (simple == null) return;
            usedSimple.computeIfAbsent(simple, k -> new TreeSet<>()).add(fqn);
        }

        @Override
        public Void visitLiteral(LiteralTree t, Void v) {
            if (!discover && t.getKind() == Tree.Kind.STRING_LITERAL) {
                int s = (int) sp.getStartPosition(cu, t), en = (int) sp.getEndPosition(cu, t);
                if (s >= 0 && en > s) {
                    String lit = src.substring(s, en);
                    String m = mapString(lit);
                    if (!m.equals(lit)) edits.add(new Edit(s, en, m));
                }
            }
            return super.visitLiteral(t, v);
        }

        // access-site discovery + member rename edits
        void handleRef(Tree t, Element e, boolean ident) {
            if (e == null) return;
            CI site = siteClass();
            if (discover) {
                checkAccess(site, e);
                return;
            }
            int s = (int) sp.getStartPosition(cu, t), en = (int) sp.getEndPosition(cu, t);
            if (s < 0 || en <= s) return;
            if (e instanceof TypeElement) {
                CI ci = classes.get(e);
                if (ci != null) {
                    if (ci.topLevel) {
                        if (ident) {
                            typeRefs.add(new Object[]{s, en, ci});
                            recordSimple(ci.newSimple, ci.newFqn());
                        }
                    } else {
                        // member class: rename tail identifier only
                        if (!ci.newSimple.equals(ci.oldSimple)) edits.add(new Edit(en - ci.oldSimple.length(), en, ci.newSimple));
                        recordSimple(ci.newSimple, ci.newFqn());
                    }
                } else {
                    recordSimple(e.getSimpleName().toString(), ((TypeElement) e).getQualifiedName().toString());
                }
                return;
            }
            if (e.getKind() == ElementKind.TYPE_PARAMETER) {
                recordSimple(e.getSimpleName().toString(), "#typevar#" + e.getSimpleName());
                return;
            }
            String nn = null;
            String old = e.getSimpleName().toString();
            if (e instanceof ExecutableElement && e.getKind() == ElementKind.METHOD) {
                MI mi = methods.get(e);
                if (mi != null) nn = mi.newName;
            } else if (e instanceof VariableElement && e.getKind() == ElementKind.FIELD) {
                FI fi = fields.get(e);
                if (fi != null) nn = fi.newName;
            }
            if (nn != null && !nn.equals(old)) {
                if (src.startsWith(old, en - old.length())) edits.add(new Edit(en - old.length(), en, nn));
                else notes.add("ref name mismatch " + old + " at " + cu.getSourceFile().getName() + ":" + s);
            }
        }

        @Override
        public Void visitNewClass(NewClassTree t, Void v) {
            if (discover) {
                Element e = trees.getElement(getCurrentPath());
                if (e instanceof ExecutableElement) checkAccess(siteClass(), e);
            }
            return super.visitNewClass(t, v);
        }

        @Override
        public Void visitMemberReference(MemberReferenceTree t, Void v) {
            Element e = trees.getElement(getCurrentPath());
            if (!discover && e != null && !t.getName().contentEquals("<init>")) {
                String nn = null;
                if (e instanceof ExecutableElement) { MI mi = methods.get(e); if (mi != null) nn = mi.newName; }
                int en = (int) sp.getEndPosition(cu, t);
                String old = t.getName().toString();
                if (nn != null && src.startsWith(old, en - old.length())) edits.add(new Edit(en - old.length(), en, nn));
            }
            return super.visitMemberReference(t, v);
        }

        void checkAccess(CI site, Element e) {
            if (site == null || site.external) return;
            Element owner = e;
            Element target = e;
            if (e instanceof TypeElement) {
                CI ci = classes.get(e);
                if (ci == null || ci.external) return;
                if (e.getModifiers().contains(Modifier.PUBLIC) || e.getModifiers().contains(Modifier.PRIVATE)) return;
                Element enc = e.getEnclosingElement();
                if (enc instanceof TypeElement && enc.getKind() == ElementKind.INTERFACE) return;
                CI oc = classes.get(outermost(e));
                if (!site.newPkg.equals(oc.newPkg) && site.oldPkg.equals(oc.oldPkg)) widenSet.add(e);
                return;
            }
            if (!(e instanceof ExecutableElement) && !(e instanceof VariableElement)) return;
            if (e.getKind() == ElementKind.PARAMETER || e.getKind() == ElementKind.LOCAL_VARIABLE
                    || e.getKind() == ElementKind.EXCEPTION_PARAMETER || e.getKind() == ElementKind.RESOURCE_VARIABLE
                    || e.getKind() == ElementKind.ENUM_CONSTANT) return;
            Element enc = e.getEnclosingElement();
            if (!(enc instanceof TypeElement) || !isSrc(enc)) return;
            if (!packageAccessOnly(e)) return;
            CI oc = classes.get(outermost(enc));
            if (oc == null || oc.external || oc.newPkg == null) return;
            CI stc = classes.get(outermost(site.el));
            if (stc == null) return;
            if (!stc.newPkg.equals(oc.newPkg) && stc.oldPkg.equals(oc.oldPkg)) {
                widenSet.add(e);
                if (e instanceof ExecutableElement) {
                    Integer idx = methodIdx.get(e);
                    if (idx != null) {
                        int g = ufFind(idx);
                        for (int i = 0; i < methodList.size(); i++) if (ufFind(i) == g) {
                            ExecutableElement me = methodList.get(i).el;
                            if (!me.getModifiers().contains(Modifier.PRIVATE) && me.getEnclosingElement().getKind() != ElementKind.INTERFACE) widenSet.add(me);
                        }
                    }
                }
            }
        }

        void finish() {
            if (fileClass == null) { notes.add("no top-level class in " + cu.getSourceFile().getName()); return; }
            String pkg = fileClass.newPkg;
            String srcPkgPath = "package ";
            // decide per reference: simple name via import, same-package simple, or FQN
            String selfName = fileClass.newSimple;
            Map<String, String> chosen = new HashMap<>(); // simple -> fqn imported
            // own class names and same-package-known names claim simple names first
            Set<String> forbid = new HashSet<>();
            for (Map.Entry<String, Set<String>> e : usedSimple.entrySet()) if (e.getValue().size() > 1) forbid.add(e.getKey());
            // classes declared in this file (all top-levels) claim their names
            for (CI c : classes.values()) if (c.cu == cu && c.topLevel) { chosen.put(c.newSimple, c.newFqn()); }
            for (Object[] r : typeRefs) {
                CI ci = (CI) r[2];
                String simple = ci.newSimple, fqn = ci.newFqn();
                String rep;
                if (ci.external) {
                    // R must be imported from the namespace package
                    if (!forbid.contains(simple) && (!chosen.containsKey(simple) || chosen.get(simple).equals(fqn))) {
                        chosen.put(simple, fqn); imports.add(fqn); rep = simple;
                    } else rep = fqn;
                } else if (ci.newPkg.equals(pkg) && !forbid.contains(simple) && (!chosen.containsKey(simple) || chosen.get(simple).equals(fqn))) {
                    chosen.put(simple, fqn); rep = simple;
                } else if (!forbid.contains(simple) && (!chosen.containsKey(simple) || chosen.get(simple).equals(fqn))) {
                    chosen.put(simple, fqn); imports.add(fqn); rep = simple;
                } else rep = fqn;
                edits.add(new Edit((Integer) r[0], (Integer) r[1], rep));
            }
            // package declaration
            PackageTree pt = cu.getPackage();
            int ps = (int) sp.getStartPosition(cu, pt.getPackageName());
            int pe = (int) sp.getEndPosition(cu, pt.getPackageName());
            edits.add(new Edit(ps, pe, pkg));
            int semi = src.indexOf(';', pe);
            if (!imports.isEmpty()) {
                // override mode: the new project imports follow the imports that were kept (library ones)
                boolean after = overrideMode && keptImportEnd >= 0;
                StringBuilder ib = new StringBuilder(after ? "\n" : "");
                boolean any = false;
                for (String i : imports) {
                    String ipkg = i.substring(0, i.lastIndexOf('.'));
                    if (ipkg.equals(pkg)) continue;
                    ib.append("\n").append("import ").append(i).append(';');
                    any = true;
                }
                if (any) {
                    int at = after ? keptImportEnd : semi + 1;
                    edits.add(new Edit(at, at, after ? ib.toString() : "\n" + ib));
                }
            }
            // apply
            edits.sort((a, b) -> a.s != b.s ? Integer.compare(b.s, a.s) : Integer.compare(b.e, a.e));
            StringBuilder out = new StringBuilder(src);
            int lastStart = Integer.MAX_VALUE;
            for (Edit ed : edits) {
                if (ed.e > lastStart && !(ed.s == ed.e)) { notes.add("overlapping edit skipped in " + cu.getSourceFile().getName() + " @" + ed.s); continue; }
                out.replace(ed.s, ed.e, ed.t);
                lastStart = ed.s;
            }
            outText.put(cu, out.toString());
            outPath.put(cu, pkg.replace('.', '/') + "/" + selfName + ".java");
        }
    }

    // =====================================================================
    // override mode: classes keep their names, an explicit list renames / moves what is listed
    //   C <TAB> currentCanonicalName <TAB> newSimpleName | newFullyQualifiedName (top level only: moves the package)
    //   M <TAB> ownerCanonicalName <TAB> oldName <TAB> paramSimpleTypes(a,b,c | empty | *) <TAB> newName
    //   F <TAB> ownerCanonicalName <TAB> oldName <TAB> newName
    Path overridesFile;
    boolean overrideMode, skipMethodNaming;
    List<String> overrideErrors = new ArrayList<>();
    List<String> ovrMembers = new ArrayList<>();

    void planOverrides() throws IOException {
        for (CI c : classes.values()) {
            if (c.external) continue;
            c.newPkg = c.oldPkg; c.newSimple = c.oldSimple; c.rule = "kept";
        }
        buildFamilies();
        skipMethodNaming = true;
        planMethods();
        applyOverrides();
    }

    static boolean validIdent(String s) {
        if (s.isEmpty() || !Character.isJavaIdentifierStart(s.charAt(0))) return false;
        for (int i = 1; i < s.length(); i++) if (!Character.isJavaIdentifierPart(s.charAt(i))) return false;
        return true;
    }

    void ovrError(String msg) { overrideErrors.add(msg); log("override skipped: " + msg); }

    void applyOverrides() throws IOException {
        Map<String, CI> byCanon = new HashMap<>();
        for (CI c : classes.values()) if (!c.external) byCanon.put(c.el.getQualifiedName().toString(), c);
        List<String[]> rows = new ArrayList<>();
        for (String l : Files.readAllLines(overridesFile, StandardCharsets.UTF_8)) {
            l = l.replace("\r", "");
            if (l.isBlank() || l.startsWith("#")) continue;
            rows.add(l.split("\t", -1));
        }
        int nc = 0, nm = 0, nf = 0;
        for (String[] r : rows) if (r[0].equals("C") && r.length >= 3 && applyClassOverride(r, byCanon)) nc++;
        for (String[] r : rows) if (r[0].equals("M") && r.length >= 5 && applyMethodOverride(r, byCanon)) nm++;
        for (String[] r : rows) if (r[0].equals("F") && r.length >= 4 && applyFieldOverride(r, byCanon)) nf++;
        // class name collisions (case-insensitive: Windows file names)
        Map<String, CI> seen = new HashMap<>();
        for (CI c : classes.values()) {
            if (c.external) continue;
            String key = c.topLevel ? (c.newPkg + "." + c.newSimple).toLowerCase() : (newBinary(c.outer) + "$" + c.newSimple).toLowerCase();
            CI prev = seen.put(key, c);
            if (prev != null) overrideErrors.add("CLASS NAME COLLISION " + newBinary(c) + " <- " + c.oldBin + " and " + prev.oldBin);
            if (!c.topLevel) for (CI o = c.outer; o != null; o = o.outer)
                if (o.newSimple.equals(c.newSimple)) overrideErrors.add("NESTED CLASS NAMED LIKE ITS OWNER " + newBinary(c));
        }
        log("overrides applied: classes=" + nc + " methods=" + nm + " fields=" + nf + " errors=" + overrideErrors.size());
    }

    boolean applyClassOverride(String[] r, Map<String, CI> byCanon) {
        CI c = byCanon.get(r[1]);
        if (c == null) { ovrError("C unknown class " + r[1]); return false; }
        String nn = r[2].strip();
        String pkg = c.newPkg;
        if (nn.contains(".")) {
            if (!c.topLevel) { ovrError("C nested class cannot move: " + r[1]); return false; }
            pkg = nn.substring(0, nn.lastIndexOf('.')); nn = nn.substring(nn.lastIndexOf('.') + 1);
        }
        if (!validIdent(nn) || isKeyword(nn)) { ovrError("C bad class name " + nn + " for " + r[1]); return false; }
        c.newSimple = nn; c.newPkg = pkg; c.rule = "override";
        return true;
    }

    static String tail(String type) {
        String t = type.replace("...", "[]").replaceAll("<.*>", "").trim();
        String arr = "";
        while (t.endsWith("[]")) { arr += "[]"; t = t.substring(0, t.length() - 2).trim(); }
        int i = Math.max(t.lastIndexOf('.'), t.lastIndexOf('$'));
        return t.substring(i + 1) + arr;
    }

    boolean paramsMatch(ExecutableElement m, String spec) {
        if (spec.equals("*")) return true;
        List<String> want = new ArrayList<>();
        for (String p : spec.split(",")) if (!p.isBlank()) want.add(tail(p));
        List<? extends VariableElement> ps = m.getParameters();
        if (ps.size() != want.size()) return false;
        for (int i = 0; i < ps.size(); i++) if (!tail(types.erasure(ps.get(i).asType()).toString()).equals(want.get(i))) return false;
        return true;
    }

    boolean sameErasedParams(ExecutableElement a, ExecutableElement b) {
        List<? extends VariableElement> pa = a.getParameters(), pb = b.getParameters();
        if (pa.size() != pb.size()) return false;
        for (int i = 0; i < pa.size(); i++)
            if (!types.erasure(pa.get(i).asType()).toString().equals(types.erasure(pb.get(i).asType()).toString())) return false;
        return true;
    }

    boolean applyMethodOverride(String[] r, Map<String, CI> byCanon) {
        CI owner = byCanon.get(r[1]);
        if (owner == null) { ovrError("M unknown class " + r[1]); return false; }
        String oldName = r[2], nn = r[4].strip();
        if (!validIdent(nn) || isKeyword(nn)) { ovrError("M bad method name " + nn + " for " + r[1] + "." + oldName); return false; }
        List<ExecutableElement> cand = new ArrayList<>();
        for (Element e : owner.el.getEnclosedElements())
            if (e.getKind() == ElementKind.METHOD && e.getSimpleName().contentEquals(oldName) && paramsMatch((ExecutableElement) e, r[3])) cand.add((ExecutableElement) e);
        if (cand.size() != 1) { ovrError("M " + r[1] + "." + oldName + "(" + r[3] + ") matches " + cand.size() + " methods"); return false; }
        MI mi = methods.get(cand.get(0));
        if (mi == null) { ovrError("M not a source method " + r[1] + "." + oldName); return false; }
        if (mi.newName != null && mi.newName.equals(nn)) return false;
        if (blockedGroups.contains(mi.group)) { ovrError("M " + r[1] + "." + oldName + " overrides or implements a library method"); return false; }
        List<MI> group = new ArrayList<>();
        for (MI m : methodList) if (m.group == mi.group) group.add(m);
        for (MI m : group) {
            TypeElement ow = (TypeElement) m.el.getEnclosingElement();
            for (CI c2 : classes.values()) {
                if (c2.external || !find(c2.el).equals(find(ow))) continue;
                for (Element e : c2.el.getEnclosedElements()) {
                    if (e.getKind() != ElementKind.METHOD || !(methods.get(e) != null)) continue;
                    MI o = methods.get(e);
                    String cur = o.newName != null ? o.newName : e.getSimpleName().toString();
                    if (cur.equals(nn) && o.group != mi.group && sameErasedParams(o.el, m.el)) { ovrError("M name clash: " + nn + " already used in " + c2.oldBin + " (renaming " + r[1] + "." + oldName + ")"); return false; }
                }
            }
            for (Element e : elements.getAllMembers(ow))
                if (e.getKind() == ElementKind.METHOD && !isSrc(e) && e.getSimpleName().contentEquals(nn)
                        && ((ExecutableElement) e).getParameters().size() == m.el.getParameters().size()) {
                    ovrError("M " + nn + " would collide with library method in " + r[1]); return false;
                }
        }
        for (MI m : group) {
            m.newName = nn;
            CI c = classes.get(m.el.getEnclosingElement());
            ovrMembers.add("M\t" + (c == null ? "?" : c.oldBin) + "\t" + oldName + "\t" + nn + "\t" + m.el.getParameters().size());
        }
        return true;
    }

    boolean applyFieldOverride(String[] r, Map<String, CI> byCanon) {
        CI owner = byCanon.get(r[1]);
        if (owner == null) { ovrError("F unknown class " + r[1]); return false; }
        String oldName = r[2], nn = r[3].strip();
        if (!validIdent(nn) || isKeyword(nn)) { ovrError("F bad field name " + nn + " for " + r[1] + "." + oldName); return false; }
        VariableElement el = null;
        for (Element e : owner.el.getEnclosedElements())
            if ((e.getKind() == ElementKind.FIELD) && e.getSimpleName().contentEquals(oldName)) el = (VariableElement) e;
        FI fi = el == null ? null : fields.get(el);
        if (fi == null) { ovrError("F unknown field " + r[1] + "." + oldName); return false; }
        if (nn.equals(oldName)) return false;
        for (CI c2 : classes.values()) {
            if (c2.external || !find(c2.el).equals(find(owner.el))) continue;
            for (Element e : c2.el.getEnclosedElements()) {
                if (e.getKind() != ElementKind.FIELD || e == el) continue;
                FI o = fields.get(e);
                String cur = o != null && o.newName != null ? o.newName : e.getSimpleName().toString();
                if (cur.equals(nn)) { ovrError("F name clash: " + nn + " already a field of " + c2.oldBin + " (renaming " + r[1] + "." + oldName + ")"); return false; }
            }
        }
        for (Element e : elements.getAllMembers(owner.el))
            if (e.getKind() == ElementKind.FIELD && !isSrc(e) && e.getSimpleName().contentEquals(nn)) { ovrError("F " + nn + " hides an inherited library field in " + r[1]); return false; }
        for (CompilationUnitTree cu : fieldRefCUs.getOrDefault(el, Collections.emptySet()))
            if (localsByCU.getOrDefault(cu, Collections.emptySet()).contains(nn)) { ovrError("F " + nn + " would be shadowed by a local variable in " + cu.getSourceFile().getName() + " (" + r[1] + "." + oldName + ")"); return false; }
        fi.newName = nn;
        ovrMembers.add("F\t" + owner.oldBin + "\t" + oldName + "\t" + nn + "\t");
        return true;
    }

    void writeOverrideReports() throws IOException {
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("ovr-classes.tsv"), StandardCharsets.UTF_8))) {
            for (CI c : classes.values()) if (!c.external && !newBinary(c).equals(c.oldBin)) w.print(c.oldBin + "\t" + newBinary(c) + "\n");
        }
        Files.write(reportDir.resolve("ovr-members.tsv"), ovrMembers, StandardCharsets.UTF_8);
        Files.write(reportDir.resolve("ovr-errors.txt"), overrideErrors, StandardCharsets.UTF_8);
    }

    // =====================================================================
    // reports
    void writeReports() throws IOException {
        List<CI> all = classes.values().stream().filter(c -> !c.external).sorted(Comparator.comparing(c -> c.oldBin)).collect(Collectors.toList());
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("classes.tsv"), StandardCharsets.UTF_8))) {
            w.println("old\tnew\trule\trole");
            for (CI c : all) w.println(c.oldBin + "\t" + newBinary(c) + "\t" + c.rule + "\t" + (c.role == null ? "" : c.role));
        }
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("methods.tsv"), StandardCharsets.UTF_8))) {
            w.println("class\told\tnew\tsignature");
            for (MI m : methods.values()) {
                if (m.newName == null) continue;
                CI c = classes.get(m.el.getEnclosingElement());
                w.println((c == null ? "?" : newBinary(c)) + "\t" + m.el.getSimpleName() + "\t" + m.newName + "\t" + sigKey(m.el, m.el.getSimpleName().toString()).substring(2));
            }
        }
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("fields.tsv"), StandardCharsets.UTF_8))) {
            w.println("class\told\tnew\ttype");
            for (FI f : fields.values()) {
                if (f.newName == null) continue;
                CI c = classes.get(f.el.getEnclosingElement());
                w.println((c == null ? "?" : newBinary(c)) + "\t" + f.el.getSimpleName() + "\t" + f.newName + "\t" + f.el.asType());
            }
        }
        if (overrideMode) writeOverrideReports();
        Files.write(reportDir.resolve("notes.txt"), notes, StandardCharsets.UTF_8);
        Files.write(reportDir.resolve("string-literals.txt"), literalCandidates, StandardCharsets.UTF_8);
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(reportDir.resolve("widened.txt"), StandardCharsets.UTF_8))) {
            for (Element e : widenSet) w.println(e.getKind() + " " + (e.getEnclosingElement() == null ? "" : e.getEnclosingElement()) + "." + e);
        }
        long renM = methods.values().stream().filter(m -> m.newName != null).count();
        long renF = fields.values().stream().filter(f -> f.newName != null).count();
        Files.writeString(reportDir.resolve("stats.txt"), "classes=" + all.size() + "\nmethodsRenamed=" + renM + "\nfieldsRenamed=" + renF
                + "\nwidened=" + widenSet.size() + "\nnotes=" + notes.size() + "\n", StandardCharsets.UTF_8);
    }
}
