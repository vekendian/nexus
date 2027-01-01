import com.google.common.collect.*;
import org.jf.dexlib2.*;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.immutable.*;
import org.jf.dexlib2.immutable.instruction.*;
import org.jf.dexlib2.immutable.reference.*;
import org.jf.dexlib2.rewriter.*;
import org.jf.dexlib2.writer.pool.DexPool;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/**
 * Replaces the translated "state machine" methods of the refactored build with the original Dalvik code.
 *
 *   DexOverlay <ours.dex> <original.dex> <mapDir> <out.dex> [regex of "newClass.newName" to patch]
 *
 * The original method bodies are rewritten with the remap tables (classes/methods/fields .tsv), so every
 * reference points at the refactored names.
 */
public class DexOverlay {
    static final String OLD_R = "Lcatch_/me_/if_/you_/can_/R";
    static final String NEW_R = "Lcom/gameguardian/R";

    static Map<String, String> cmap = new HashMap<>();      // old desc -> new desc
    static Map<String, String> rcmap = new HashMap<>();     // new desc -> old desc
    static Set<String> oldDotted = new HashSet<>();
    static Map<String, String> mmap = new HashMap<>();      // oldDesc|name|(params) -> new name
    static Map<String, String> fmap = new HashMap<>();      // oldDesc|name -> new name
    static Map<String, ClassDef> orig = new HashMap<>();
    static Map<String, ClassDef> ours = new HashMap<>();
    static Map<String, List<String>> oldMethodsByNew = new HashMap<>();
    static Map<String, List<String>> dexToJadx = new HashMap<>();   // oldDesc|dexName|F/M -> jadx names
    static Map<String, String> jadxToDex = new HashMap<>();         // oldDesc|jadxName|F/M -> dex name

    static String desc(String dotted) { if (dotted.startsWith("gg_")) dotted = dotted.substring(3); return "L" + dotted.replace('.', '/') + ";"; }

    static String mapType(String t) {
        int n = 0;
        while (n < t.length() && t.charAt(n) == '[') n++;
        String core = t.substring(n);
        if (core.startsWith(OLD_R)) return t.substring(0, n) + NEW_R + core.substring(OLD_R.length());
        String m = cmap.get(core);
        return m == null ? t : t.substring(0, n) + m;
    }

    static String unmapType(String t) {
        int n = 0;
        while (n < t.length() && t.charAt(n) == '[') n++;
        String core = t.substring(n);
        String m = rcmap.get(core);
        return m == null ? t : t.substring(0, n) + m;
    }

    /** java type (old names, as printed by javac) -> dex descriptor */
    static String jvm(String j) {
        int dims = 0;
        while (j.endsWith("[]")) { dims++; j = j.substring(0, j.length() - 2); }
        String core;
        switch (j) {
            case "int": core = "I"; break; case "long": core = "J"; break; case "boolean": core = "Z"; break;
            case "byte": core = "B"; break; case "short": core = "S"; break; case "char": core = "C"; break;
            case "float": core = "F"; break; case "double": core = "D"; break; case "void": core = "V"; break;
            default:
                int lt = j.indexOf('<');
                if (lt > 0) j = j.substring(0, lt);
                String cand = j;
                while (!oldDotted.contains(cand)) {
                    int i = cand.lastIndexOf('.');
                    if (i < 0) { cand = null; break; }
                    cand = cand.substring(0, i) + "$" + cand.substring(i + 1);
                }
                if (cand == null) {
                    // library class: nested classes start at the first upper case segment
                    String[] seg = j.split("\\.");
                    StringBuilder b = new StringBuilder();
                    boolean inClass = false;
                    for (int i = 0; i < seg.length; i++) {
                        if (i > 0) b.append(inClass ? '$' : '.');
                        if (!inClass && !seg[i].isEmpty() && Character.isUpperCase(seg[i].charAt(0))) inClass = true;
                        b.append(seg[i]);
                    }
                    cand = b.toString();
                }
                core = desc(cand);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dims; i++) sb.append('[');
        return sb.append(core).toString();
    }

    static List<String> lines(Path p) throws IOException {
        List<String> l = Files.readAllLines(p, StandardCharsets.UTF_8);
        return l.subList(1, l.size());
    }

    static void loadMaps(Path dir) throws IOException {
        Map<String, String> newBinToOldBin = new HashMap<>();
        for (String l : lines(dir.resolve("classes.tsv"))) {
            String[] c = l.split("\t");
            if (c.length < 2) continue;
            cmap.put(desc(c[0]), desc(c[1]));
            rcmap.put(desc(c[1]), desc(c[0]));
            oldDotted.add(c[0]);
            newBinToOldBin.put(c[1], c[0]);
        }
        Path jn = dir.resolve("jadx-names.tsv");
        if (Files.exists(jn)) for (String l : lines(jn)) {
            String[] c = l.split("	");
            if (c.length < 4) continue;
            String k = desc(c[0]);
            dexToJadx.computeIfAbsent(k + "|" + c[2] + "|" + c[3], x -> new ArrayList<>()).add(c[1]);
            jadxToDex.put(k + "|" + c[1] + "|" + c[3], c[2]);
        }
        for (String l : lines(dir.resolve("methods.tsv"))) {
            String[] c = l.split("\t");
            if (c.length < 4) continue;
            String oldCls = newBinToOldBin.get(c[0]);
            if (oldCls == null) continue;
            String sig = c[3];
            int p = sig.indexOf('(');
            String name = sig.substring(0, p);
            String ps = sig.substring(p + 1, sig.lastIndexOf(')'));
            StringBuilder pd = new StringBuilder("(");
            if (!ps.isEmpty()) for (String t : splitTypes(ps)) pd.append(jvm(t));
            pd.append(")");
            mmap.put(desc(oldCls) + "|" + name + "|" + pd, c[2]);
        }
        for (String l : lines(dir.resolve("fields.tsv"))) {
            String[] c = l.split("\t");
            if (c.length < 4) continue;
            String oldCls = newBinToOldBin.get(c[0]);
            if (oldCls == null) continue;
            fmap.put(desc(oldCls) + "|" + c[1], c[2]);
        }
    }

    static List<String> splitTypes(String ps) {
        List<String> out = new ArrayList<>();
        int depth = 0; StringBuilder cur = new StringBuilder();
        for (char ch : ps.toCharArray()) {
            if (ch == '<') depth++;
            if (ch == '>') depth--;
            if (ch == ',' && depth == 0) { if (cur.length() > 0) out.add(cur.toString().trim()); cur.setLength(0); }
            else cur.append(ch);
        }
        if (cur.toString().trim().length() > 0) out.add(cur.toString().trim());
        return out;
    }

    static String paramDesc(List<? extends CharSequence> ps) {
        StringBuilder b = new StringBuilder("(");
        for (CharSequence s : ps) b.append(s);
        return b.append(")").toString();
    }

    static String newName(String oldCls, String name, String params, boolean method) {
        Deque<String> q = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        q.add(oldCls);
        String kind = method ? "M" : "F";
        while (!q.isEmpty()) {
            String c = q.poll();
            if (!seen.add(c)) continue;
            List<String> js = dexToJadx.get(c + "|" + name + "|" + kind);
            List<String> cand = new ArrayList<>();
            if (js != null) cand.addAll(js);
            cand.add(name);
            for (String jn : cand) {
                String r = method ? mmap.get(c + "|" + jn + "|" + params) : fmap.get(c + "|" + jn);
                if (r != null) return r;
            }
            if (js != null && js.size() >= 1) {
                // renamed by the decompiler only
                if (!method || js.size() == 1) return js.get(0);
            }
            ClassDef cd = orig.get(c);
            if (cd == null) continue;
            if (cd.getSuperclass() != null) q.add(cd.getSuperclass());
            q.addAll(cd.getInterfaces());
        }
        return name;
    }

    static Method findOursMethod(String cls, String name, List<? extends CharSequence> params, String ret) {
        ClassDef cd = ours.get(cls);
        if (cd == null) return null;
        for (Method m : cd.getMethods())
            if (m.getName().equals(name) && m.getReturnType().equals(ret) && paramDesc(m.getParameterTypes()).equals(paramDesc(params))) return m;
        return null;
    }

    public static void main(String[] a) throws Exception {
        Opcodes ops = Opcodes.forApi(28);
        DexFile oursDex = org.jf.dexlib2.DexFileFactory.loadDexFile(a[0], ops);
        DexFile origDex = org.jf.dexlib2.DexFileFactory.loadDexFile(a[1], ops);
        loadMaps(Paths.get(a[2]));
        Pattern only = a.length > 4 ? Pattern.compile(a[4]) : null;
        for (ClassDef c : origDex.getClasses()) orig.put(c.getType(), c);
        for (ClassDef c : oursDex.getClasses()) ours.put(c.getType(), c);

        // state classes of the translated machines
        Set<String> stateTypes = new HashSet<>();
        for (ClassDef c : oursDex.getClasses()) {
            if (!c.getType().contains("State") || !c.getType().contains("$")) continue;   // translated state machines are nested classes
            for (Field f : c.getInstanceFields()) if (f.getName().equals("intValue")) stateTypes.add(c.getType());
        }

        RewriterModule module = new RewriterModule() {
            @Override public Rewriter<String> getTypeRewriter(Rewriters rw) { return DexOverlay::mapType; }
            @Override public Rewriter<FieldReference> getFieldReferenceRewriter(Rewriters rw) {
                return f -> new ImmutableFieldReference(mapType(f.getDefiningClass()),
                        newName(f.getDefiningClass(), f.getName(), null, false), mapType(f.getType()));
            }
            @Override public Rewriter<MethodReference> getMethodReferenceRewriter(Rewriters rw) {
                return m -> {
                    List<String> ps = new ArrayList<>();
                    for (CharSequence s : m.getParameterTypes()) ps.add(mapType(s.toString()));
                    return new ImmutableMethodReference(mapType(m.getDefiningClass()),
                            newName(m.getDefiningClass(), m.getName(), paramDesc(m.getParameterTypes()), true),
                            ps, mapType(m.getReturnType()));
                };
            }
            @Override public Rewriter<Instruction> getInstructionRewriter(Rewriters rw) {
                Rewriter<Instruction> base = new InstructionRewriter(rw);
                return ins -> {
                    Instruction r = base.rewrite(ins);
                    Opcode op = r.getOpcode();
                    if ((op == Opcode.INVOKE_DIRECT || op == Opcode.INVOKE_DIRECT_RANGE) && r instanceof ReferenceInstruction) {
                        MethodReference mr = (MethodReference) ((ReferenceInstruction) r).getReference();
                        if (!mr.getName().equals("<init>")) {
                            Method tm = findOursMethod(mr.getDefiningClass(), mr.getName(), new ArrayList<CharSequence>(mr.getParameterTypes()), mr.getReturnType());
                            if (tm != null && (tm.getAccessFlags() & AccessFlags.PRIVATE.getValue()) == 0) {
                                if (r instanceof Instruction35c) {
                                    Instruction35c i = (Instruction35c) r;
                                    return new ImmutableInstruction35c(Opcode.INVOKE_VIRTUAL, i.getRegisterCount(), i.getRegisterC(),
                                            i.getRegisterD(), i.getRegisterE(), i.getRegisterF(), i.getRegisterG(), mr);
                                }
                                Instruction3rc i = (Instruction3rc) r;
                                return new ImmutableInstruction3rc(Opcode.INVOKE_VIRTUAL_RANGE, i.getStartRegister(), i.getRegisterCount(), mr);
                            }
                        }
                    }
                    return r;
                };
            }
        };
        DexRewriter rewriter = new DexRewriter(module);

        Map<String, Map<String, Method>> replaced = new HashMap<>();  // class -> (name+desc -> new method)
        int patched = 0, skipped = 0;
        for (ClassDef c : oursDex.getClasses()) {
            for (Method m : c.getMethods()) {
                MethodImplementation impl = m.getImplementation();
                if (impl == null || m.getName().startsWith("<")) continue;
                boolean entry = false;
                for (Instruction i : impl.getInstructions()) {
                    if (i.getOpcode() == Opcode.NEW_INSTANCE && stateTypes.contains(((TypeReference) ((ReferenceInstruction) i).getReference()).getType())) { entry = true; break; }
                }
                if (!entry) continue;
                String id = c.getType() + "." + m.getName();
                if (only != null && !only.matcher(id).find()) continue;
                // old identity
                String oldCls = unmapType(c.getType());
                List<String> oldPs = new ArrayList<>();
                for (CharSequence s : m.getParameterTypes()) oldPs.add(unmapType(s.toString()));
                String oldRet = unmapType(m.getReturnType());
                String oldName = m.getName();
                for (Map.Entry<String, String> e : mmap.entrySet()) {
                    if (e.getValue().equals(m.getName()) && e.getKey().startsWith(oldCls + "|") && e.getKey().endsWith("|" + paramDesc(oldPs))) {
                        oldName = e.getKey().split("\\|")[1]; break;
                    }
                }
                ClassDef oc = orig.get(oldCls);
                Method om = null;
                if (oc != null) for (Method x : oc.getMethods())
                    if (x.getName().equals(oldName) && x.getReturnType().equals(oldRet) && paramDesc(x.getParameterTypes()).equals(paramDesc(oldPs))) om = x;
                if (om == null || om.getImplementation() == null) { System.err.println("SKIP no original for " + id + " -> " + oldCls + "." + oldName + paramDesc(oldPs)); skipped++; continue; }
                boolean ostatic = (om.getAccessFlags() & AccessFlags.STATIC.getValue()) != 0, mstatic = (m.getAccessFlags() & AccessFlags.STATIC.getValue()) != 0;
                if (ostatic != mstatic) { System.err.println("SKIP static mismatch " + id); skipped++; continue; }
                MethodImplementation ni = ImmutableMethodImplementation.of(rewriter.getMethodImplementationRewriter().rewrite(om.getImplementation()));
                ImmutableMethod nm = new ImmutableMethod(c.getType(), m.getName(), m.getParameters(), m.getReturnType(),
                        m.getAccessFlags(), m.getAnnotations(), m.getHiddenApiRestrictions(), ni);
                replaced.computeIfAbsent(c.getType(), k -> new HashMap<>()).put(m.getName() + paramDesc(m.getParameterTypes()) + m.getReturnType(), nm);
                patched++;
                System.out.println("PATCH " + id + "  <=  " + oldCls + "." + oldName);
            }
        }
        List<ClassDef> outClasses = new ArrayList<>();
        for (ClassDef c : oursDex.getClasses()) {
            Map<String, Method> rep = replaced.get(c.getType());
            if (rep == null) { outClasses.add(c); continue; }
            List<Method> ms = new ArrayList<>();
            for (Method m : c.getMethods()) {
                Method r = rep.get(m.getName() + paramDesc(m.getParameterTypes()) + m.getReturnType());
                ms.add(r != null ? r : ImmutableMethod.of(m));
            }
            List<Field> fs = new ArrayList<>();
            for (Field f : c.getFields()) fs.add(ImmutableField.of(f));
            outClasses.add(new ImmutableClassDef(c.getType(), c.getAccessFlags(), c.getSuperclass(),
                    new ArrayList<>(c.getInterfaces()), c.getSourceFile(), new ArrayList<>(c.getAnnotations()), fs, ms));
        }
        // Every reference from transplanted code to our own classes must resolve, otherwise a stale remap table
        // would only show up as NoSuchMethodError/NoSuchFieldError at run time.
        int unresolved = 0;
        for (Map<String, Method> rep : replaced.values()) for (Method m : rep.values()) {
            for (Instruction i : m.getImplementation().getInstructions()) {
                if (!(i instanceof ReferenceInstruction)) continue;
                Object ref = ((ReferenceInstruction) i).getReference();
                String bad = null;
                if (ref instanceof MethodReference) {
                    MethodReference mr = (MethodReference) ref;
                    if (isOurs(mr.getDefiningClass()) && !resolvesMethod(mr.getDefiningClass(), mr, new HashSet<>())) bad = "method " + mr;
                } else if (ref instanceof FieldReference) {
                    FieldReference fr = (FieldReference) ref;
                    if (isOurs(fr.getDefiningClass()) && !resolvesField(fr.getDefiningClass(), fr)) bad = "field " + fr;
                } else if (ref instanceof TypeReference) {
                    String t = ((TypeReference) ref).getType().replaceAll("^\\[+", "");
                    if (isOurs(t) && !ours.containsKey(t)) bad = "type " + t;
                }
                if (bad != null) { System.err.println("UNRESOLVED in " + m.getDefiningClass() + "." + m.getName() + ": " + bad); unresolved++; }
            }
        }
        if (unresolved > 0) { System.out.println("patched=" + patched + " skipped=" + skipped + " unresolved=" + unresolved); System.exit(2); }
        DexPool.writeTo(a[3], new ImmutableDexFile(ops, outClasses));
        System.out.println("patched=" + patched + " skipped=" + skipped);
    }

    static boolean isOurs(String type) { return type.startsWith("Lcom/gameguardian/") || type.startsWith("Lcom/application/"); }

    static boolean resolvesMethod(String cls, MethodReference mr, Set<String> seen) {
        if (!seen.add(cls)) return false;
        ClassDef cd = ours.get(cls);
        if (cd == null) return !isOurs(cls); // framework class: assume the member exists there
        for (Method x : cd.getMethods())
            if (x.getName().equals(mr.getName()) && x.getReturnType().equals(mr.getReturnType())
                    && paramDesc(x.getParameterTypes()).equals(paramDesc(mr.getParameterTypes()))) return true;
        if (cd.getSuperclass() != null && resolvesMethod(cd.getSuperclass(), mr, seen)) return true;
        for (String itf : cd.getInterfaces()) if (resolvesMethod(itf, mr, seen)) return true;
        return false;
    }

    static boolean resolvesField(String cls, FieldReference fr) {
        for (String c = cls; c != null; ) {
            ClassDef cd = ours.get(c);
            if (cd == null) return !isOurs(c);
            for (Field f : cd.getFields()) if (f.getName().equals(fr.getName()) && f.getType().equals(fr.getType())) return true;
            for (String itf : cd.getInterfaces()) { ClassDef ic = ours.get(itf); if (ic != null) for (Field f : ic.getFields()) if (f.getName().equals(fr.getName())) return true; }
            c = cd.getSuperclass();
        }
        return false;
    }
}
