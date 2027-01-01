"""Move decompiler-flattened nested classes (Outer$Name.java) back into Outer.java as static nested classes.

The binary class names stay exactly the same (Outer$Name), so names derived from them at run time
(Lua function names such as math.abs / gg.alert, stack traces, the dex-overlay remap tables) do not change.
References Outer$Name are rewritten to Outer.Name everywhere.

usage: py -3 nest_dollar_classes.py <javaSrcRoot>
"""
import re
import sys
from pathlib import Path

root = Path(sys.argv[1])
files = sorted(root.rglob('*.java'))
nested = {}  # Path of nested file -> (outer simple, inner simple, outer path)
for f in files:
    stem = f.stem
    if '$' not in stem:
        continue
    outer, inner = stem.rsplit('$', 1)
    if not re.match(r'[A-Za-z_]\w*$', inner) or any(not re.match(r'[A-Za-z_]\w*$', p) for p in stem.split('$')[1:]):
        print('skip (anonymous/numeric)', f)
        continue
    op = f.with_name(outer + '.java')
    if not op.exists():
        print('skip (no outer file)', f)
        continue
    nested[f] = (outer, inner, op)

IMPORT = re.compile(r'^import\s+[^;]+;\s*$', re.M)


def split_unit(text):
    """-> (imports list, body starting at the first type declaration, without package/imports)"""
    imports = IMPORT.findall(text)
    # body: from the end of the last import / package line
    last = 0
    for m in re.finditer(r'^(?:package|import)\s+[^;]+;[ \t]*\r?\n', text, re.M):
        last = m.end()
    return [i.strip() for i in imports], text[last:].strip('\r\n') + '\n'


def class_decl_re(name):
    return re.compile(r'^((?:(?:public|protected|private|abstract|final|static|strictfp)\s+)*)(class|interface|enum)\s+' + re.escape(name) + r'\b', re.M)


JAVA_LANG = set('Object String Class System Math Thread Runnable Process Runtime Error Exception Throwable Integer Long '
                'Short Byte Character Boolean Float Double Number Void Override Deprecated Iterable Package Enum Record '
                'StringBuilder StringBuffer Comparable Cloneable CharSequence ClassLoader Compiler SecurityManager '
                'ThreadLocal InheritableThreadLocal StackTraceElement'.split())


def simple_imports(path):
    return {i.rstrip(';').split('.')[-1] for i in IMPORT.findall(path.read_text(encoding='utf-8'))}


# a nested class must not shadow an imported type, a same-package type or a java.lang type used by the merged code
by_outer_all = {}
for f, (outer, inner, op) in nested.items():
    by_outer_all.setdefault(op, []).append(f)
for op, fs in by_outer_all.items():
    names = simple_imports(op)
    for f in fs:
        names |= simple_imports(f)
    same_pkg = {p.stem for p in op.parent.glob('*.java') if '$' not in p.stem}
    for f in fs:
        inner = nested[f][1]
        if inner in names or inner in same_pkg or inner in JAVA_LANG:
            print('skip (name clash: %s)' % inner, f)
            del nested[f]

by_outer = {}
for f, (outer, inner, op) in nested.items():
    by_outer.setdefault(op, []).append((f, outer, inner))
# deepest first: A$B$C goes into A$B before A$B goes into A
order = sorted(by_outer, key=lambda p: -p.stem.count('$'))

ref_map = {}  # 'Outer$Inner' -> 'Outer.Inner'
for f, (outer, inner, op) in nested.items():
    ref_map[outer + '$' + inner] = (outer + '.' + inner).replace('$', '.')

for op in order:
    items = by_outer[op]
    otext = op.read_text(encoding='utf-8')
    o_imports, _ = split_unit(otext)
    all_imports = list(o_imports)
    pieces = []
    for f, outer, inner in sorted(items, key=lambda x: x[2].lower()):
        t = f.read_text(encoding='utf-8')
        imps, body = split_unit(t)
        for i in imps:
            if i in all_imports:
                continue
            q = i[len('import '):].rstrip(';').strip()
            sn = q.split('.')[-1]
            clash = [x for x in all_imports if x != i and x.rstrip(';').split('.')[-1] == sn and not x.startswith('import static')]
            if clash and not i.startswith('import static'):
                # another import already uses this simple name: refer to this one by its qualified name
                body = re.sub(r'(?<![\w$.])' + re.escape(sn) + r'(?![\w$])', q, body)
                continue
            all_imports.append(i)
        # same-package types the nested class used by simple name must not be captured by an import of the outer file
        pkg_name = re.search(r'^package\s+([\w.]+);', t, re.M).group(1)
        own_imported = {x.rstrip(';').split('.')[-1] for x in imps}
        same_pkg_types = {p.stem for p in f.parent.glob('*.java') if '$' not in p.stem}
        for x in all_imports:
            if x.startswith('import static'):
                continue
            sn = x.rstrip(';').split('.')[-1]
            if sn in same_pkg_types and sn not in own_imported and x.rstrip(';').split(' ')[-1] != pkg_name + '.' + sn:
                body = re.sub(r'(?<![\w$.])' + re.escape(sn) + r'(?![\w$])', pkg_name + '.' + sn, body)
        full = outer + '$' + inner
        m = class_decl_re(full).search(body)
        if not m:
            raise SystemExit('no class declaration in ' + str(f))
        mods = m.group(1)
        if 'static' not in mods.split():
            mods = mods + 'static '
        body = body[:m.start()] + mods + m.group(2) + ' ' + inner + body[m.end():]
        # constructors
        body = re.sub(r'(?m)^(\s*(?:(?:public|protected|private)\s+)?)' + re.escape(full) + r'(\s*\()', r'\1' + inner + r'\2', body)
        body = '\n'.join(('    ' + l) if l.strip() else '' for l in body.rstrip('\n').split('\n'))
        pieces.append(body)
    # insert before the final closing brace of the outer class
    close = otext.rstrip().rfind('}')
    new = otext[:close].rstrip('\n') + '\n\n' + '\n\n'.join(pieces) + '\n}\n'
    # rebuild the import block
    if o_imports or all_imports:
        _, obody = split_unit(new)
        pkg = re.search(r'^package\s+[^;]+;', new, re.M).group(0)
        groups = {}
        for i in sorted(set(all_imports), key=lambda s: s.replace('import static ', 'import ~')):
            name = i[len('import '):].rstrip(';').strip()
            g = name.split('.')[0]
            groups.setdefault(g, []).append(i)
        block = '\n\n'.join('\n'.join(v) for k, v in sorted(groups.items()))
        new = pkg + '\n\n' + block + '\n\n' + obody
    op.write_text(new, encoding='utf-8', newline='\n')
    for f, _, _ in items:
        f.unlink()

# rewrite references everywhere (longest names first)
keys = sorted(ref_map, key=len, reverse=True)
pat = re.compile(r'(?<![\w$])(' + '|'.join(re.escape(k) for k in keys) + r')(?![\w$])')
changed = 0
imp_pat = re.compile(r'^import\s+([\w.]+)\.(' + '|'.join(re.escape(k) for k in keys) + r');[ 	]*$', re.M)
for f in root.rglob('*.java'):
    t = f.read_text(encoding='utf-8')
    # import pkg.Outer$Inner;  ->  import pkg.Outer;  (usages become Outer.Inner)
    seen_imp = set(IMPORT.findall(t))
    def fix_import(m):
        line = 'import %s.%s;' % (m.group(1), m.group(2).split('$')[0])
        if line in seen_imp:
            return ''
        seen_imp.add(line)
        return line
    t2 = imp_pat.sub(fix_import, t)
    n = pat.sub(lambda m: ref_map[m.group(1)], t2)
    n = re.sub(r'\n\n\n+(?=import )', '\n\n', n)
    if n != t:
        f.write_text(n, encoding='utf-8', newline='')
        changed += 1
print('nested classes moved:', len(nested), 'outer files:', len(by_outer), 'files with rewritten references:', changed)
