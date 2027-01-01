#!/usr/bin/env python3
"""Small adb/uiautomator helper for driving GameGuardian on the LDPlayer emulator.

    py -3 -X utf8 tools/e2e/ui.py dump            list visible nodes (text, id, desc, bounds)
    py -3 -X utf8 tools/e2e/ui.py tap <text|id>   tap the first node whose text/id/desc matches
    py -3 -X utf8 tools/e2e/ui.py xy <x> <y>      tap a point
    py -3 -X utf8 tools/e2e/ui.py shot <file>     save a screenshot
"""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

ADB = os.environ.get('ADB', 'adb')
PKG = os.environ.get('GG_PKG', 'com.gameguardian.remap')


def adb(*args, binary=False, timeout=60):
    out = subprocess.run([ADB, *args], capture_output=True, timeout=timeout)
    return out.stdout if binary else out.stdout.decode('utf-8', 'replace')


def sh(cmd, timeout=60):
    return adb('shell', cmd, timeout=timeout)


def nodes():
    for _ in range(3):
        sh('rm -f /sdcard/ui.xml; uiautomator dump /sdcard/ui.xml')
        xml = adb('exec-out', 'cat /sdcard/ui.xml')
        if '<hierarchy' in xml:
            break
        time.sleep(1)
    else:
        return []
    root = ET.fromstring(xml[xml.index('<hierarchy'):])
    result = []
    for n in root.iter('node'):
        b = [int(v) for v in re.findall(r'\d+', n.get('bounds', '[0,0][0,0]'))]
        result.append({
            'text': n.get('text', ''),
            'id': n.get('resource-id', '').split('/')[-1],
            'desc': n.get('content-desc', ''),
            'cls': n.get('class', '').split('.')[-1],
            'pkg': n.get('package', ''),
            'bounds': b,
            'x': (b[0] + b[2]) // 2,
            'y': (b[1] + b[3]) // 2,
        })
    return result


def find(key, ns=None, exact=False):
    ns = nodes() if ns is None else ns
    for n in ns:
        for v in (n['text'], n['id'], n['desc']):
            if v and (v == key if exact else key in v):
                return n
    return None


def tap(x, y):
    sh('input tap %d %d' % (x, y))


def tap_node(key, exact=False, ns=None):
    n = find(key, ns, exact)
    if n is None:
        return False
    tap(n['x'], n['y'])
    return True


def texts(ns=None):
    ns = nodes() if ns is None else ns
    return [n['text'] for n in ns if n['text']]


def wait_for(key, timeout=15, exact=False):
    end = time.time() + timeout
    while time.time() < end:
        ns = nodes()
        n = find(key, ns, exact)
        if n is not None:
            return n, ns
        time.sleep(0.7)
    return None, None


def shot(path):
    with open(path, 'wb') as f:
        f.write(adb('exec-out', 'screencap -p', binary=True))


def main(argv):
    cmd = argv[0] if argv else 'dump'
    if cmd == 'dump':
        for n in nodes():
            if n['text'] or n['id'] or n['desc']:
                print('%-14s %-28s %-24s %-30s %s' % (n['cls'][:14], n['id'][:28], n['desc'][:24],
                                                     n['text'].replace('\n', ' | ')[:60], n['bounds']))
    elif cmd == 'tap':
        print('tapped' if tap_node(argv[1], exact=len(argv) > 2) else 'not found')
    elif cmd == 'xy':
        tap(int(argv[1]), int(argv[2]))
    elif cmd == 'shot':
        shot(argv[1])


if __name__ == '__main__':
    main(sys.argv[1:])
