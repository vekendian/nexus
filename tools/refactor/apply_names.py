#!/usr/bin/env python3
"""Apply a rename list to app/src/main/java with the javac-resolved Remap tool (override mode) and keep the overlay tables
in step.

    py -3 -X utf8 tools/refactor/apply_names.py <overrides.tsv> [--dry]

overrides.tsv (TAB separated; # comments):
    C  <current canonical class name>  <newSimpleName | new.fully.qualified.Name (top level only: moves the package)>
    M  <owner canonical name>  <old method name>  <param simple types, comma separated | empty | *>  <new name>
    F  <owner canonical name>  <old field name>  <new name>

Entries that are unknown, clash with existing names, or override library methods are skipped and listed in
<work>/report/ovr-errors.txt.  The sources are replaced only when --dry is not given.
"""
import argparse
import os
import shutil
import subprocess
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..', '..'))
JAVA_HOME = os.environ.get('JAVA_HOME', '')   # JDK 17
ANDROID_JAR = os.path.join(os.environ.get('ANDROID_HOME', ''), 'platforms', 'android-34', 'android.jar')
R_JAR = os.path.join(ROOT, 'app/build/intermediates/compile_and_runtime_not_namespaced_r_class_jar/debug/processDebugResources/R.jar')
EXPORTS = ['--add-exports=jdk.compiler/com.sun.tools.javac.' + p + '=ALL-UNNAMED' for p in ('tree', 'api', 'code', 'util')]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('overrides')
    ap.add_argument('--dry', action='store_true')
    ap.add_argument('--work', default=os.path.join(os.environ.get('TEMP', '.'), 'applynames'))
    a = ap.parse_args()
    java, javac = os.path.join(JAVA_HOME, 'bin', 'java'), os.path.join(JAVA_HOME, 'bin', 'javac')
    src = os.path.join(ROOT, 'app/src/main/java')
    cls = os.path.join(a.work, 'remapcls')
    out = os.path.join(a.work, 'out')
    rep = os.path.join(a.work, 'report')
    for d in (out, rep):
        shutil.rmtree(d, ignore_errors=True)
        os.makedirs(d)
    os.makedirs(cls, exist_ok=True)
    r = subprocess.run([javac] + EXPORTS + ['-encoding', 'UTF-8', '-d', cls, os.path.join(ROOT, 'tools/remap/Remap.java')],
                       capture_output=True)
    if r.returncode:
        sys.exit(r.stderr.decode('utf-8', 'replace'))
    r = subprocess.run([java, '-Xmx4g'] + EXPORTS + ['-cp', cls, 'Remap', src, R_JAR, out, ANDROID_JAR, rep,
                                                       '--overrides=' + os.path.abspath(a.overrides)], capture_output=True)
    sys.stderr.write(r.stderr.decode('utf-8', 'replace')[-3000:])
    if r.returncode:
        sys.exit('Remap failed')
    errors = open(os.path.join(rep, 'ovr-errors.txt'), encoding='utf-8').read().strip().splitlines()
    print('skipped entries: %d (see %s)' % (len(errors), os.path.join(rep, 'ovr-errors.txt')))
    if a.dry:
        return
    if not os.listdir(out):
        sys.exit('Remap produced no output')
    old_count = sum(len(f) for _, _, f in os.walk(src))
    shutil.rmtree(src)
    shutil.copytree(out, src)
    subprocess.check_call([sys.executable, '-X', 'utf8', os.path.join(ROOT, 'tools/refactor/sync_tsv.py'),
                           os.path.join(ROOT, 'docs/remap'),
                           '--classes', os.path.join(rep, 'ovr-classes.tsv'),
                           '--members', os.path.join(rep, 'ovr-members.tsv')])
    print('sources replaced (%d files before, %d after)' % (old_count, sum(len(f) for _, _, f in os.walk(src))))


main()
