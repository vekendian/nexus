#!/usr/bin/env python3
"""End-to-end check of the app on the LDPlayer emulator with the encrypted SeKoPrime test script.

    py -3 -X utf8 tools/e2e/seka_e2e.py <tag> [--install <apk>]

Cold start -> dismiss update notice -> start the floating service -> open the panel (select the launcher
process) -> "Execute script" with /mnt/shared/Pictures/SeKoPrime_Test_enc.lua -> walk every item of the
script menu, checking the texts of every dialog -> exit.  The process must not crash (logcat is scanned for
FATAL EXCEPTION / AndroidRuntime of the app).  A journal is written to tools/e2e/out/<tag>/journal.txt.
Exit code 0 = all checks passed.
"""
import os
import re
import sys
import time

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import ui  # noqa: E402

SCRIPT = '/mnt/shared/Pictures/SeKoPrime_Test_enc.lua'
OUT_ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'out')


class Journal:
    def __init__(self, tag):
        self.dir = os.path.join(OUT_ROOT, tag)
        os.makedirs(self.dir, exist_ok=True)
        self.lines = []
        self.failures = []

    def log(self, msg):
        line = time.strftime('%H:%M:%S ') + msg
        print(line, flush=True)
        self.lines.append(line)

    def check(self, ok, what):
        self.log(('PASS ' if ok else 'FAIL ') + what)
        if not ok:
            self.failures.append(what)
            ui.shot(os.path.join(self.dir, 'fail_%02d.png' % len(self.failures)))
        return ok

    def save(self):
        with open(os.path.join(self.dir, 'journal.txt'), 'w', encoding='utf-8') as f:
            f.write('\n'.join(self.lines) + '\n')


def dialog_texts(ns):
    return [n['text'] for n in ns if n['text'] and n['pkg'] == ui.PKG]


def wait_menu(j, title, timeout=20):
    n, ns = ui.wait_for(title, timeout)
    j.check(n is not None, 'menu shown: %s' % title)
    return ns


def choose(j, item, title=None):
    if title:
        ns = wait_menu(j, title)
    else:
        ns = None
    ok = ui.tap_node(item, exact=True, ns=ns)
    j.check(ok, 'choose "%s"' % item)
    time.sleep(1.2)


def expect_alert(j, *needles, timeout=20):
    """wait for a gg.alert containing every needle, log its text and press OK"""
    end = time.time() + timeout
    ns, joined = [], ''
    while time.time() < end:
        ns = ui.nodes()
        joined = '\n'.join(dialog_texts(ns))
        if needles and all(x in joined for x in needles):
            break
        time.sleep(0.8)
    j.log('alert: ' + joined.replace('\n', ' | ')[:400])
    j.check(all(x in joined for x in needles), 'alert contains %s' % (needles,))
    if not ui.tap_node('button1', ns=ns):
        ui.tap_node('OK', exact=True, ns=ns)
    time.sleep(1.2)
    return joined


def crashes():
    log = ui.adb('logcat', '-d', '-v', 'brief', '*:E')
    bad = [l for l in log.splitlines()
           if ('FATAL EXCEPTION' in l or 'AndroidRuntime' in l or 'ANR in ' in l)]
    return bad


def start_app(j):
    ui.sh('am force-stop %s' % ui.PKG)
    ui.adb('logcat', '-c')
    ui.sh('am start -n %s/com.application.entry.MainActivity' % ui.PKG)
    # start-up notices (new version, "old version found - uninstall?", ...) come in varying order;
    # never press "ДА"/button1 on unknown dialogs: the old-version dialog would uninstall a package
    shown = False
    end = time.time() + 40
    while time.time() < end:
        ns = ui.nodes()
        title = ui.find('alertTitle', ns)
        if title is not None:
            j.log('dismiss dialog: ' + title['text'])
            if not (ui.tap_node('ИГНОР', exact=True, ns=ns) or ui.tap_node('OK', exact=True, ns=ns)
                    or ui.tap_node('ОК', exact=True, ns=ns)):
                ui.sh('input keyevent KEYCODE_BACK')
            time.sleep(1.5)
            continue
        if ui.find('btn_start_usage', ns) is not None:
            time.sleep(1.5)
            if ui.find('alertTitle') is None:
                shown = True
                break
            continue
        time.sleep(1)
    j.check(shown, 'main activity shown')
    ui.tap_node('btn_start_usage')
    time.sleep(5)


def open_panel(j):
    for attempt in range(6):
        ns = ui.nodes()
        if ui.find('search_toolbar', ns) is not None:
            j.check(True, 'panel opened')
            return ns
        if ui.find('select_dialog_listview', ns) is not None and ui.find('launcher3', ns) is not None:
            ui.tap_node('launcher3', ns=ns)
            j.log('process selected: launcher3')
            time.sleep(3)
            continue
        ui.tap(36, 70)                                      # floating icon (top-left)
        time.sleep(3)
    j.check(False, 'panel opened')
    return None


def run_script(j, ns):
    bar = ui.find('search_toolbar', ns)
    b = bar['bounds']
    ui.tap(b[2] - 34, (b[1] + b[3]) // 2)                   # last toolbar button: execute script
    n, ns = ui.wait_for('file_selector', 10)
    if not j.check(n is not None, 'execute-script dialog shown'):
        return False
    field = ui.find('file', ns, exact=True)
    if field is None or field['text'] != SCRIPT:
        ui.tap(field['x'], field['y'])
        ui.sh('input keyevent KEYCODE_MOVE_END')
        ui.sh('input keyevent --longpress ' + ' '.join(['KEYCODE_DEL'] * 80))
        ui.sh("input text '%s'" % SCRIPT)
        time.sleep(1)
    ui.tap_node('button1', ns=ui.nodes())
    return True


def walk_menu(j):
    main = 'SeKoPrime Test Menu'
    choose(j, '1. Addcoin simulation', main)
    choose(j, '20,000 coins', 'Addcoin simulation')
    expect_alert(j, 'SIMULATION COMPLETE', 'Selected: 20000', 'Offsets: 3', 'No memory was modified.')

    choose(j, '2. Fly simulation', main)
    expect_alert(j, 'Fly simulation completed')

    choose(j, '3. Speed simulation', main)
    choose(j, 'x3', 'Speed simulation')

    choose(j, '4. Jump simulation', main)
    expect_alert(j, 'Jump simulation completed')

    choose(j, '5. Environment diagnostics', main)
    expect_alert(j, 'GameGuardian table: OK', 'gg.choice: OK', 'gg.alert: OK', 'gg.toast: OK',
                 'string library: OK', 'table library: OK', 'Process:', 'Source:')

    choose(j, '6. Execution trace', main)
    expect_alert(j, 'Application started',
                 'addcoin | base=0x10000000 | offset=0x123450 | address=0x10123450 | type=DWORD | value=20000',
                 'fly.speed | base=0x10000000 | offset=0x567890 | address=0x10567890 | type=FLOAT | value=2.5',
                 'speed.multiplier | base=0x10000000 | offset=0x6789A0 | address=0x106789A0 | type=FLOAT | value=3',
                 'jump.height | base=0x10000000 | offset=0x89ABC0 | address=0x1089ABC0 | type=FLOAT | value=3.5',
                 'ENV debug library = OK')

    choose(j, '7. Information', main)
    expect_alert(j, 'SeKoPrime_Test', 'Version: 1.0', 'Author: Cuterity Research', 'Synthetic offsets only.')

    choose(j, '8. Exit', main)
    time.sleep(2)
    j.check(ui.find(main) is None, 'script menu closed after Exit')


def main(argv):
    tag = argv[0] if argv else 'run'
    j = Journal(tag)
    if '--install' in argv:
        apk = argv[argv.index('--install') + 1]
        out = ui.adb('install', '-r', apk, timeout=300)
        j.check('Success' in out, 'install %s' % os.path.basename(apk))
    start_app(j)
    ns = open_panel(j)
    if ns is not None and run_script(j, ns):
        walk_menu(j)
    bad = crashes()
    for l in bad:
        j.log('logcat: ' + l)
    j.check(not bad, 'no crash / ANR in logcat')
    ui.shot(os.path.join(j.dir, 'final.png'))
    j.log('RESULT: %s (%d failures)' % ('OK' if not j.failures else 'FAILED', len(j.failures)))
    j.save()
    return 0 if not j.failures else 1


if __name__ == '__main__':
    sys.exit(main(sys.argv[1:]))
