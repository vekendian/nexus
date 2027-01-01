import re, shutil, sys, os
from pathlib import Path
W = Path('_work')
P = Path('app')
rows = [l.rstrip('\n').split('\t') for l in (W/'report/classes.tsv').read_text(encoding='utf-8').splitlines()[1:]]
m = {}
for old, new, *_ in rows:
    m[old] = new
    m[old.replace('$', '.')] = new.replace('$', '.')   # canonical form for nested
m['catch_.me_.if_.you_.can_.R'] = 'com.gameguardian.R'
keys = sorted(m, key=lambda k: (-len(k), k))
pat = re.compile(r'(?<![\w$.])(' + '|'.join(re.escape(k) for k in keys) + r')(?![\w$])')

def conv(text):
    return pat.sub(lambda mo: m[mo.group(1)], text)

# 1) java sources: swap tree
java = P/'src/main/java'
if java.exists():
    shutil.rmtree(java)
shutil.copytree(W/'out_java', java)

# 2) XML resources + manifest
changed = 0
for f in list((P/'src/main/res').rglob('*.xml')) + [P/'src/main/AndroidManifest.xml']:
    t = f.read_text(encoding='utf-8')
    n = conv(t)
    if f.name == 'AndroidManifest.xml':
        n = n.replace('package="catch_.me_.if_.you_.can_"', 'package="com.gameguardian"', 1)
    if n != t:
        f.write_text(n, encoding='utf-8', newline='')
        changed += 1
print('xml files changed', changed)

# 3) gradle / proguard
g = P/'build.gradle'
t = g.read_text(encoding='utf-8')
t = t.replace("namespace 'catch_.me_.if_.you_.can_'", "namespace 'com.gameguardian'")
g.write_text(t, encoding='utf-8', newline='')
pr = P/'proguard-rules.pro'
pr.write_text("""# The reconstruction keeps its (readable) class layout and entry points.
-keep class com.gameguardian.** { *; }
-dontobfuscate
-dontoptimize
""", encoding='utf-8', newline='')
