#!/usr/bin/env python3
"""Fold single-use top-level classes back into the class that uses them (as static nested classes).

The decompiler exploded every anonymous / helper class of the original app into its own top-level file
(MainServiceClickListener7, ExitHelperInOutTask12, Script$alert$1 ...).  A class that is referenced from exactly one
other source file belongs inside that file.  This script moves such classes in rounds (leaf classes first).  The moved
code is byte-for-byte the same except for the class header (`static` is added), the references to the old name and
imports that would clash with the owner's imports (written fully qualified then).

    py -3 -X utf8 tools/refactor/nest.py <src-root> <res-dir> <manifest> --out nests.tsv

Every round is verified with javac.  A class whose move does not compile is blamed by line number and excluded; the
round is repeated without it.  Result: <out> = TSV  oldFqn <TAB> ownerFqn <TAB> nestedName.
"""
import argparse
import os
import re
import subprocess
import sys

ANDROID_JAR = os.path.join(os.environ.get('ANDROID_HOME', ''), 'platforms', 'android-34', 'android.jar')
R_JAR = 'app/build/intermediates/compile_and_runtime_not_namespaced_r_class_jar/debug/processDebugResources/R.jar'
JAVAC = os.path.join(os.environ.get('JAVA_HOME', ''), 'bin', 'javac')

CANDIDATE_SUFFIX = re.compile(r'(Listener|Task|Callable|Runnable|Thread|Callback|Watcher|Handler|Worker|Comparator|'
                              r'Adapter|Receiver|Action|Filter|Helper\d*|Wrapper|Request|State)\d*$')

JAVA_LANG = set('''Object String Process ProcessBuilder Runtime Thread Runnable Math Integer Long Short Byte Character
Boolean Float Double Number System StringBuilder StringBuffer Class ClassLoader Exception Throwable Error RuntimeException
Iterable Comparable Enum Void ThreadLocal Override Deprecated SuppressWarnings StackTraceElement SecurityException
IllegalStateException IllegalArgumentException NullPointerException Appendable CharSequence Cloneable AutoCloseable
Readable Record InterruptedException OutOfMemoryError StackOverflowError AssertionError Package Compiler'''.split())


def mask(text):
    """text with comments, string and char literals blanked out (same length, newlines kept)"""
    out = []
    i, n = 0, len(text)
    while i < n:
        c = text[i]
        if c == '/' and i + 1 < n and text[i + 1] == '/':
            j = text.find('\n', i)
            j = n if j < 0 else j
            out.append(' ' * (j - i)); i = j
        elif c == '/' and i + 1 < n and text[i + 1] == '*':
            j = text.find('*/', i + 2)
            j = n if j < 0 else j + 2
            out.append(re.sub(r'[^\n]', ' ', text[i:j])); i = j
        elif c == '"' or c == "'":
            j = i + 1
            while j < n and text[j] != c and text[j] != '\n':
                j += 2 if text[j] == '\\' else 1
            j = min(j + 1, n)
            out.append(c + ' ' * (j - i - 2) + c if j - i >= 2 else text[i:j]); i = j
        else:
            out.append(c); i += 1
    return ''.join(out)


IDENT = re.compile(r'[A-Za-z_$][A-Za-z0-9_$]*')


class Src:
    def __init__(self, path, text):
        self.path = path
        self.text = text
        m = re.search(r'^package\s+([\w.]+)\s*;', text, re.M)
        self.pkg = m.group(1) if m else ''
        self.name = os.path.basename(path)[:-5]
        self.fqn = self.pkg + '.' + self.name if self.pkg else self.name
        self.masked = mask(text)
        self.tokens = set(IDENT.findall(self.masked))
        self.imports = re.findall(r'^import\s+([\w.]+)\s*;', self.masked, re.M)
        self.import_names = {i.rsplit('.', 1)[-1]: i for i in self.imports}


def load(root):
    files = {}
    for d, _, fs in os.walk(root):
        for f in fs:
            if f.endswith('.java'):
                p = os.path.join(d, f)
                files[p] = Src(p, open(p, encoding='utf-8', newline='').read())
    return files


def top_level_decls(s):
    return re.findall(r'^(?:@\w+(?:\([^)]*\))?\s+)*(?:(?:public|abstract|final|static|strictfp)\s+)*'
                      r'(class|interface|enum|@interface)\s+([\w$]+)', s.masked, re.M)


def header_end(masked):
    end = 0
    for m in re.finditer(r'^(package|import)\s[^;]*;[ \t]*\r?\n?', masked, re.M):
        end = m.end()
    return end


def decl_match(masked, name):
    return re.search(r'^((?:@\w+(?:\([^)]*\))?\s+)*)((?:(?:public|private|protected|abstract|final|static|strictfp)\s+)*)'
                     r'(class|interface|enum|@interface)\s+' + re.escape(name) + r'(?![\w$])', masked, re.M)


def extends_or_implements(y, x_name):
    m = decl_match(y.masked, y.name)
    if not m:
        return True
    brace = y.masked.find('{', m.end())
    head = y.masked[m.end():brace]
    return re.search(r'(?<![\w$])' + re.escape(x_name) + r'(?![\w$])', head) is not None


def nested_name(x, y, taken):
    """old name minus the owner prefix, unless that collides with an identifier visible in the owner or the moved class"""
    conflicts = set(taken) | y.tokens | (x.tokens - {x.name}) | set(x.import_names) | set(y.import_names) | JAVA_LANG
    full = x.name.replace('$', '')
    base = x.name
    if base.startswith(y.name) and len(base) > len(y.name):
        base = base[len(y.name):]
    base = base.replace('$', '')
    if not base or not (base[0].isalpha() or base[0] == '_'):
        base = 'Inner' + base
    base = base[0].upper() + base[1:]
    for cand in (base, full):
        if cand not in conflicts:
            return cand
    k = 2
    while '%s_%d' % (full, k) in conflicts:
        k += 1
    return '%s_%d' % (full, k)


def replace_token(text, old, new, skip_after_dot=False):
    """replace the identifier `old` (in code only) by `new`"""
    masked = mask(text)
    pat = re.compile(r'(?<![\w$%s])' % ('.' if skip_after_dot else '') + re.escape(old) + r'(?![\w$])')
    out, last = [], 0
    for m in pat.finditer(masked):
        out.append(text[last:m.start()]); out.append(new); last = m.end()
    out.append(text[last:])
    return ''.join(out)


def indent(body):
    return ''.join(('    ' + l if l.strip() else l) for l in body.splitlines(True))


def apply_owner(y, xs, files, by_pkg):
    """returns (new owner text, [(x, nestedName, firstLine, lastLine)]) for moving the classes xs into y"""
    text = y.text
    bound = {}
    for t in y.tokens:
        o = by_pkg.get((y.pkg, t))
        if o is not None and o is not y:
            bound[t] = o.fqn
    bound.update(y.import_names)
    add_imports, drop = set(), set()
    taken = set()
    parts = []
    for x in xs:
        nn = nested_name(x, y, taken)
        taken.add(nn)
        m = decl_match(x.masked, x.name)
        kind = m.group(3)
        mods = m.group(2).split()
        vis = [t for t in mods if t in ('public', 'private', 'protected')]
        rest = [t for t in mods if t not in ('public', 'private', 'protected', 'static')]
        static = [] if kind in ('interface', 'enum', '@interface') else ['static']
        head = m.group(1) + ' '.join(vis + static + rest + [kind]) + ' ' + nn
        start = header_end(x.masked)
        body = x.text[start:]
        mm = decl_match(x.masked[start:], x.name)
        body = body[:mm.start()] + head + body[mm.end():]
        body = replace_token(body, x.name, nn)
        needed = list(x.imports)
        if x.pkg != y.pkg:
            for t in x.tokens:
                o = by_pkg.get((x.pkg, t))
                if o is not None and o is not x:
                    needed.append(o.fqn)
        for im in needed:
            simple = im.rsplit('.', 1)[-1]
            if simple in bound and bound[simple] != im:
                body = replace_token(body, simple, im, skip_after_dot=True)       # fully qualified in the body
            elif simple in JAVA_LANG and simple in y.tokens and simple not in y.import_names and not im.startswith('java.lang.'):
                body = replace_token(body, simple, im, skip_after_dot=True)
            else:
                bound[simple] = im
                add_imports.add(im)
        # names x used implicitly from java.lang that the owner binds differently
        for t in x.tokens & JAVA_LANG:
            if t in bound and bound[t] != 'java.lang.' + t and t not in x.import_names:
                body = replace_token(body, t, 'java.lang.' + t, skip_after_dot=True)
        drop.add(x.fqn)
        text = re.sub(r'^import\s+' + re.escape(x.fqn) + r'\s*;[ \t]*\r?\n', '', text, flags=re.M)
        if x.pkg:
            text = re.sub(r'(?<![\w$.])' + re.escape(x.pkg) + r'\.' + re.escape(x.name) + r'(?![\w$])', nn, text)
        text = replace_token(text, x.name, nn)
        parts.append((x, nn, indent(body.strip('\r\n') + '\n')))
    have = set(re.findall(r'^import\s+([\w.]+)\s*;', mask(text), re.M))
    add = sorted(i for i in add_imports
                 if i not in have and i not in drop and not (i.rsplit('.', 1)[0] == y.pkg and not i.endswith('*')))
    if add:
        pos = header_end(mask(text))
        block = ''.join('import %s;\n' % i for i in add)
        text = (block + '\n' + text) if pos == 0 else text[:pos] + block + text[pos:]
    end = text.rstrip().rfind('}')
    head_text = text[:end].rstrip('\r\n') + '\n\n'
    regions, cur = [], head_text.count('\n') + 1
    pieces = []
    for x, nn, body in parts:
        n = body.count('\n')
        regions.append((x, nn, cur, cur + n))
        pieces.append(body)
        cur += n + 1
    return head_text + '\n'.join(pieces) + '\n' + text[end:], regions


NOT_PUBLIC = re.compile(r'^(?:constructor |method |variable )?([\w$]+)(?:\((.*)\))? (?:is not public|has (?:protected|package-private|private) access) in ([\w.$]+)')


def count_params(sig):
    sig = sig.strip()
    if not sig:
        return 0
    depth, n = 0, 1
    for ch in sig:
        depth += ch == '<'
        depth -= ch == '>'
        n += ch == ',' and depth == 0
    return n


def widen_text(text, name, nparams, is_member):
    """make the first matching declaration public; returns new text or None"""
    masked = mask(text)
    if not is_member:
        m = decl_match(masked, name)
        if not m or 'public' in m.group(2).split():
            return None
        pos = m.start(2)
        return text[:pos] + 'public ' + text[pos:]
    pat = re.compile(r'^([ \t]+)((?:(?:protected|static|final|abstract|synchronized|native|strictfp|default)\s+)*)'
                     r'(?:<[^>\n]+>\s+)?(?:[\w$.<>\[\],? ]+?\s+)?' + re.escape(name) + r'\s*\(', re.M)
    for m in pat.finditer(masked):
        end, depth = m.end(), 1
        while end < len(masked) and depth:
            depth += masked[end] == '('
            depth -= masked[end] == ')'
            end += 1
        if nparams is not None and count_params(masked[m.end():end - 1]) != nparams:
            continue
        mods = m.group(2).split()
        if 'public' in mods or 'private' in mods:
            continue
        pos = m.start(2)
        if 'protected' in mods:
            return text[:pos] + text[pos:].replace('protected', 'public', 1)
        return text[:pos] + 'public ' + text[pos:]
    return None


def widen_requests(errs, files):
    """javac access errors -> {path: [(name, nparams, is_member)]}"""
    reqs = {}
    by_simple = {}
    for s in files.values():
        by_simple.setdefault(s.name, []).append(s)
    for path, line, msg in errs:
        m = NOT_PUBLIC.match(msg)
        if not m:
            continue
        name, params, owner = m.group(1), m.group(2), m.group(3)
        if params is None and '.' in owner and owner.rsplit('.', 1)[-1][:1].islower():       # class in package `owner`
            fp = os.path.join(args_src, *owner.split('.'), name + '.java')
            if os.path.exists(fp):
                reqs.setdefault(fp, set()).add((name, None, False))
            continue
        cls = owner.rsplit('.', 1)[-1]
        cands = by_simple.get(cls) or [s for s in files.values() if re.search(r'(?<![w$])class\s+' + re.escape(cls) + r'', s.masked)]
        for s in cands:
            reqs.setdefault(s.path, set()).add((name, None if params is None else count_params(params), True))
    return reqs


def run_javac(root, outdir):
    srcs = []
    for d, _, fs in os.walk(root):
        srcs += [os.path.join(d, f) for f in fs if f.endswith('.java')]
    os.makedirs(os.path.join(outdir, 'classes'), exist_ok=True)
    lst = os.path.join(outdir, 'sources.txt')
    with open(lst, 'w', encoding='utf-8') as f:
        f.write('\n'.join('"%s"' % s.replace('\\', '/') for s in srcs))
    cmd = [JAVAC, '-source', '8', '-target', '8', '-nowarn', '-proc:none', '-Xmaxerrs', '3000', '-encoding', 'UTF-8',
           '-cp', ANDROID_JAR + os.pathsep + R_JAR, '-d', os.path.join(outdir, 'classes'), '@' + lst]
    r = subprocess.run(cmd, capture_output=True)
    out = (r.stdout + r.stderr).decode('utf-8', 'replace')
    errs = [(os.path.normpath(m.group(1)), int(m.group(2)), m.group(3))
            for m in re.finditer(r'^(.+?\.java):(\d+): error: (.*)$', out, re.M)]
    return r.returncode == 0, errs, out


def main():
    global args_src
    ap = argparse.ArgumentParser()
    ap.add_argument('src'); ap.add_argument('res'); ap.add_argument('manifest')
    ap.add_argument('--out', required=True)
    ap.add_argument('--tmp', default=os.path.join(os.environ.get('TEMP', '.'), 'nestcheck'))
    ap.add_argument('--dry', action='store_true')
    ap.add_argument('--max-lines', type=int, default=900)
    ap.add_argument('--rounds', type=int, default=8)
    ap.add_argument('--only', default='', help='comma separated owner simple names (debug)')
    a = ap.parse_args()
    args_src = a.src

    xml_refs = set()
    for d, _, fs in os.walk(a.res):
        for f in fs:
            if f.endswith('.xml'):
                xml_refs |= set(re.findall(r'com\.[\w.]+', open(os.path.join(d, f), encoding='utf-8', errors='replace').read()))
    xml_refs |= set(re.findall(r'com\.[\w.$]+', open(a.manifest, encoding='utf-8', errors='replace').read()))

    bad_x = set()      # classes whose move failed to compile
    log = []
    for rnd in range(a.rounds):
        files = load(a.src)
        by_name = {}
        by_pkg = {(s.pkg, s.name): s for s in files.values()}
        dup = set()
        for s in files.values():
            if s.name in by_name:
                dup.add(s.name)
            by_name[s.name] = s
        refs = {}
        for s in files.values():
            for t in s.tokens:
                x = by_name.get(t)
                if x is not None and x is not s:
                    refs.setdefault(x.name, set()).add(s.path)
        string_names = set()
        for s in files.values():
            for lit in re.findall(r'"((?:[^"\\\n]|\\.)*)"', s.text):
                string_names |= {t for t in IDENT.findall(lit) if t in by_name}
        plan = {}
        for x in files.values():
            users = refs.get(x.name, set())
            if len(users) != 1 or x.name in dup or x.fqn in bad_x:
                continue
            y = files[next(iter(users))]
            if x.fqn in xml_refs or x.name in string_names or x.pkg == 'com.application.entry':
                continue
            if re.search(r'\bnative\b', x.masked) or y.path == x.path or x.name in JAVA_LANG:
                continue
            if len(top_level_decls(x)) != 1 or len(top_level_decls(y)) != 1 or decl_match(x.masked, x.name) is None:
                continue
            if not (re.search(r'\d$', x.name) or '$' in x.name or CANDIDATE_SUFFIX.search(x.name)):
                continue
            if x.text.count('\n') > a.max_lines or y.text.count('\n') > 20000:
                continue
            if extends_or_implements(y, x.name):
                continue
            if a.only and y.name not in a.only.split(','):
                continue
            plan[x.path] = y.path
        plan = {xp: yp for xp, yp in plan.items() if yp not in plan}      # leaf-first
        if not plan:
            break
        print('round %d: %d classes' % (rnd, len(plan)), flush=True)
        if a.dry:
            for xp, yp in sorted(plan.items()):
                print('  %s -> %s' % (os.path.basename(xp), os.path.basename(yp)))
            break
        original = {}
        for xp, yp in plan.items():
            original[xp] = files[xp].text
            original[yp] = files[yp].text
        for attempt in range(6):
            by_owner = {}
            for xp, yp in plan.items():
                if files[xp].fqn not in bad_x:
                    by_owner.setdefault(yp, []).append(files[xp])
            round_log, regions_by_owner = [], {}
            for yp, xs in by_owner.items():
                text, regions = apply_owner(files[yp], sorted(xs, key=lambda s: s.name), files, by_pkg)
                open(yp, 'w', encoding='utf-8', newline='').write(text)
                regions_by_owner[os.path.normpath(yp)] = regions
                for x, nn, _, _ in regions:
                    os.path.exists(x.path) and os.remove(x.path)
                    round_log.append((x.fqn, files[yp].fqn, nn))
            ok, errs, out = run_javac(a.src, a.tmp)
            print('  attempt %d: javac %s (%d errors)' % (attempt, 'OK' if ok else 'FAILED', len(errs)), flush=True)
            if ok:
                break
            reqs = widen_requests(errs, files)
            if reqs:
                for p, t in original.items():                              # restore, widen, retry the same plan
                    open(p, 'w', encoding='utf-8', newline='').write(t)
                done = 0
                for p, items in reqs.items():
                    cur = original.get(p) or open(p, encoding='utf-8', newline='').read()
                    for name, npar, is_member in items:
                        new_text = widen_text(cur, name, npar, is_member)
                        if new_text is not None:
                            cur = new_text; done += 1
                    if p in original:
                        original[p] = cur
                    open(p, 'w', encoding='utf-8', newline='').write(cur)
                    if p in files:
                        files[p] = Src(p, cur)
                print('  widened %d declarations to public' % done, flush=True)
                if done:
                    by_pkg = {(s.pkg, s.name): s for s in files.values()}
                    continue
            blamed = set()
            for path, line, msg in errs:
                regs = regions_by_owner.get(path)
                if regs is None:
                    continue
                hit = [x.fqn for x, _, lo, hi in regs if lo <= line <= hi]
                blamed |= set(hit) if hit else {x.fqn for x, _, _, _ in regs}
            if not blamed:
                open(os.path.join(a.tmp, 'errors.txt'), 'w', encoding='utf-8').write(out)
                sys.exit('javac failed outside the nest owners, see %s' % os.path.join(a.tmp, 'errors.txt'))
            for path, line, msg in errs[:12]:
                if os.environ.get('NEST_VERBOSE'):
                    print('    %s:%d %s' % (os.path.basename(path), line, msg[:150]))
            print('  excluded: %s' % sorted(b.rsplit('.', 1)[-1] for b in blamed), flush=True)
            bad_x |= blamed
            for p, t in original.items():                                  # restore and retry
                open(p, 'w', encoding='utf-8', newline='').write(t)
        else:
            sys.exit('did not converge')
        log += round_log
    if not a.dry:
        with open(a.out, 'w', encoding='utf-8', newline='\n') as f:
            for x, y, n in log:
                f.write('%s\t%s\t%s\n' % (x, y, n))
        print('nested %d classes -> %s; kept top-level because they do not compile nested: %d' % (len(log), a.out, len(bad_x)))
        with open(a.out + '.excluded', 'w', encoding='utf-8', newline='\n') as f:
            f.write('\n'.join(sorted(bad_x)))


main()
