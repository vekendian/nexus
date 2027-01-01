#!/usr/bin/env python3
"""Keep docs/remap/*.tsv (used by tools/overlay/DexOverlay.java to map the original bytecode onto the refactored
names) in step with the sources after a refactoring pass.

    sync_tsv.py <remap-dir> --classes <map.tsv>      map.tsv: currentBinaryName <TAB> newBinaryName (nested = Outer$Inner)
                            --nests <nests.tsv>      output of nest.py: oldFqn <TAB> ownerFqn <TAB> nestedName
                            --members <members.tsv>  kind(M|F) <TAB> ownerBinaryName(current) <TAB> oldName <TAB> newName
                                                     [<TAB> paramCount for methods]

Class renames also rename every nested class below them (prefix match on `$`).
"""
import argparse
import os


def read(path):
    with open(path, encoding='utf-8', newline='') as f:
        return f.read().split('\n')


def write(path, lines):
    with open(path, 'w', encoding='utf-8', newline='') as f:
        f.write('\n'.join(lines))


def build_nest_map(path):
    entries = {}
    for line in read(path):
        if line.strip():
            x, y, n = line.split('\t')
            entries[x] = (y, n)

    def binary(fqn, depth=0):
        if fqn not in entries or depth > 20:
            return fqn
        y, n = entries[fqn]
        return binary(y, depth + 1) + '$' + n
    return {x: binary(x) for x in entries}


def remap_name(name, mapping):
    cur = name
    while True:
        if cur in mapping:
            return mapping[cur] + name[len(cur):]
        i = cur.rfind('$')
        if i < 0:
            return name
        cur = cur[:i]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('dir')
    ap.add_argument('--classes'); ap.add_argument('--nests'); ap.add_argument('--members')
    a = ap.parse_args()
    mapping = {}
    if a.nests:
        mapping.update(build_nest_map(a.nests))
    if a.classes:
        for line in read(a.classes):
            if line.strip():
                cur, new = line.split('\t')[:2]
                mapping[cur] = new
    members = {}
    if a.members:
        for line in read(a.members):
            if line.strip():
                p = line.split('\t')
                members[(p[0], p[1], p[2])] = p[3]

    changed = {'classes': 0, 'methods': 0, 'fields': 0}
    path = os.path.join(a.dir, 'classes.tsv')
    out = []
    for i, line in enumerate(read(path)):
        c = line.split('\t')
        if i > 0 and len(c) >= 2:
            n = remap_name(c[1], mapping)
            if n != c[1]:
                c[1] = n; changed['classes'] += 1
            line = '\t'.join(c)
        out.append(line)
    write(path, out)
    for kind, fname in (('M', 'methods.tsv'), ('F', 'fields.tsv')):
        path = os.path.join(a.dir, fname)
        out = []
        for i, line in enumerate(read(path)):
            c = line.split('\t')
            if i > 0 and len(c) >= 4:
                owner = c[0]
                key = (kind, owner, c[2])
                n = remap_name(owner, mapping)
                if n != owner:
                    c[0] = n; changed[fname[:-4]] += 1
                if key in members:
                    c[2] = members[key]; changed[fname[:-4]] += 1
                line = '\t'.join(c)
            out.append(line)
        write(path, out)
    print(changed)


main()
