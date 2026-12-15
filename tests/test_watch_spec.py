"""Strict watchpoint spec validation.

WatchSpec.java is pure Java, so it is compiled and driven for real here (the
same pattern as PermRules in test_lua_bridge). Each bad form must fail with a
specific message rather than silently coercing the target to address 0, and the
Lua / Link / WatchHost call sites must all validate through WatchSpec.
"""

from __future__ import annotations

import shutil
import subprocess
from pathlib import Path

import pytest

from nexus.tree import RES_DIR

ROOT = Path(__file__).resolve().parent.parent
JAVA = RES_DIR / "java"
SPEC_SRC = JAVA / "host/org/vekendian/nexus/modules/WatchSpec.java"
ADDRESS_HINT = " (expected 0xHEX or module+0xHEX)"

RUNNER = r'''
import java.io.*;
import org.vekendian.nexus.modules.WatchSpec;

public class Runner {
  static String nullIf(String s) {
    return "__NULL__".equals(s) ? null : s;
  }

  public static void main(String[] args) throws Exception {
    BufferedReader r = new BufferedReader(
        new InputStreamReader(System.in, "UTF-8"));
    String line;
    while ((line = r.readLine()) != null) {
      if (line.length() == 0) continue;
      String[] p = line.split("\t", -1);
      String op = p[0];
      try {
        WatchSpec.Parsed s;
        if ("parse".equals(op)) {
          s = WatchSpec.parse(p.length > 1 ? p[1] : null);
        } else if ("fields".equals(op)) {
          s = WatchSpec.parseFields(nullIf(p[1]), nullIf(p[2]),
              nullIf(p[3]), nullIf(p[4]), nullIf(p[5]),
              "true".equals(p[6]), nullIf(p[7]));
        } else {
          throw new IllegalArgumentException("unknown op");
        }
        System.out.println("OK\t" + s.address + "\t" + s.module + "\t"
            + s.offset + "\t" + s.type + "\t" + s.len + "\t"
            + s.backtrace + "\t" + s.mode);
      } catch (Throwable e) {
        String msg = e.getMessage();
        if (msg == null) msg = "";
        msg = msg.replace("\t", " ").replace("\n", " ");
        System.out.println("ERR\t" + msg);
      }
    }
  }
}
'''


@pytest.fixture(scope="module")
def watchspec(tmp_path_factory):
    javac, java = shutil.which("javac"), shutil.which("java")
    if not (javac and java):
        pytest.skip("no JDK on this machine; run build-engine.sh to compile instead")
    assert SPEC_SRC.is_file()
    work = tmp_path_factory.mktemp("watchspec")
    (work / "Runner.java").write_text(RUNNER, encoding="utf-8")
    subprocess.run([javac, "-nowarn", "-proc:none", "-d", str(work),
                    str(SPEC_SRC), str(work / "Runner.java")],
                   check=True, capture_output=True, text=True)
    return work, java


def _run(watchspec, lines):
    work, java = watchspec
    out = subprocess.run([java, "-cp", str(work), "Runner"],
                         input="\n".join(lines) + "\n",
                         check=True, capture_output=True, text=True)
    results = []
    for raw in out.stdout.splitlines():
        parts = raw.split("\t")
        if parts[0] == "OK":
            results.append(("OK", parts[1:]))
        else:
            results.append(("ERR", "\t".join(parts[1:])))
    assert len(results) == len(lines), out.stdout + out.stderr
    return results


def _ok(record):
    return {
        "address": int(record[0]),
        "module": record[1],
        "offset": int(record[2]),
        "type": record[3],
        "len": int(record[4]),
        "backtrace": record[5] == "true",
        "mode": record[6],
    }


def test_valid_lua_specs_parse_to_expected_fields(watchspec):
    cases = [
        "parse\tw4:0x7c00001000",
        "parse\tr8:0X1000",
        "parse\tw:0x20",
        "parse\trw2:0x30;bt=1;mode=full",
        "parse\tx:0x40",
        "parse\tx8:0x50",
        "parse\tr1:libFoo.so+0x0",
        "parse\tw4:libFoo.so+0x1a0;bt=true;mode=count",
        "parse\tW4:0xABCDEF",
    ]
    out = _run(watchspec, cases)
    assert all(status == "OK" for status, _ in out), out
    vals = [_ok(v) for _, v in out]
    assert vals[0] == {
        "address": 0x7c00001000, "module": "", "offset": 0, "type": "w",
        "len": 4, "backtrace": False, "mode": "sampled"}
    assert vals[1]["address"] == 0x1000 and vals[1]["type"] == "r" \
        and vals[1]["len"] == 8
    assert vals[2]["len"] == 4 and vals[2]["mode"] == "sampled"
    assert vals[3] == {
        "address": 0x30, "module": "", "offset": 0, "type": "rw",
        "len": 2, "backtrace": True, "mode": "full"}
    assert vals[4]["type"] == "x" and vals[4]["len"] == 8
    assert vals[5]["type"] == "x" and vals[5]["len"] == 8
    assert vals[6] == {
        "address": 0, "module": "libFoo.so", "offset": 0, "type": "r",
        "len": 1, "backtrace": False, "mode": "sampled"}
    assert vals[7]["module"] == "libFoo.so" and vals[7]["offset"] == 0x1a0
    assert vals[7]["backtrace"] is True and vals[7]["mode"] == "count"
    assert vals[8]["type"] == "w" and vals[8]["address"] == 0xABCDEF


@pytest.mark.parametrize("spec,error", [
    ("w4", "bad watch spec: w4"),
    ("", "bad watch spec:"),
    ("w4:nothex", "bad watch address: nothex" + ADDRESS_HINT),
    ("w4:1000", "bad watch address: 1000" + ADDRESS_HINT),
    ("w4:", "bad watch address:  (expected 0xHEX or module+0xHEX)"),
    ("w4:0x0", "bad watch address: 0x0" + ADDRESS_HINT),
    ("w4:0x0000", "bad watch address: 0x0000" + ADDRESS_HINT),
    ("w4:lib.so+nope", "bad watch address: lib.so+nope" + ADDRESS_HINT),
    ("w4:lib.so+10", "bad watch address: lib.so+10" + ADDRESS_HINT),
    ("w4:lib.so+", "bad watch address: lib.so+" + ADDRESS_HINT),
    ("w4:+0x10", "bad watch address: +0x10" + ADDRESS_HINT),
    ("w4:lib.so+0x10+0x20", "bad watch address: lib.so+0x10+0x20" + ADDRESS_HINT),
    ("z4:0x1000", "bad watch type: z"),
    ("ww4:0x1000", "bad watch type: ww"),
    ("w3:0x1000", "bad watch len: 3"),
    ("w0:0x1000", "bad watch len: 0"),
    ("x3:0x1000", "bad watch len: 3"),
    ("w4:0x1000;mode=bogus", "bad watch mode: bogus"),
    ("w4:0x1000;foo=bar", "bad watch option: foo=bar"),
    ("w4:0x1000;bt=maybe", "bad watch option: bt=maybe"),
])
def test_bad_lua_specs_are_rejected_with_specific_errors(watchspec, spec, error):
    out = _run(watchspec, ["parse\t" + spec])
    status, value = out[0]
    assert status == "ERR", (spec, out)
    if error.endswith(":"):
        assert value.startswith(error), (spec, value)
    else:
        assert value == error, (spec, value)


def test_valid_key_value_watch_fields(watchspec):
    cases = [
        "fields\t0x1000\t\t0x0\tw\t4\tfalse\tsampled",
        "fields\t\tlibFoo.so\t0x0\tr\t8\tfalse\tfull",
        "fields\t__NULL__\tlib.so\t0x10\trw\t2\ttrue\tcount",
        "fields\t0x1000\t\t0x0\tx\t4\tfalse\tsampled",
    ]
    out = _run(watchspec, cases)
    assert all(status == "OK" for status, _ in out), out
    vals = [_ok(v) for _, v in out]
    assert vals[0]["address"] == 0x1000 and vals[0]["module"] == ""
    assert vals[1]["module"] == "libFoo.so" and vals[1]["offset"] == 0
    assert vals[2] == {
        "address": 0, "module": "lib.so", "offset": 0x10, "type": "rw",
        "len": 2, "backtrace": True, "mode": "count"}
    assert vals[3]["type"] == "x" and vals[3]["len"] == 8


@pytest.mark.parametrize("line,error", [
    ("fields\t1000\t\t0x0\tw\t4\tfalse\tsampled",
     "bad watch address: 1000" + ADDRESS_HINT),
    ("fields\t0x0\t\t0x0\tw\t4\tfalse\tsampled",
     "bad watch address: 0x0" + ADDRESS_HINT),
    ("fields\t\tlib.so\tnothex\tw\t4\tfalse\tsampled",
     "bad watch address: nothex" + ADDRESS_HINT),
    ("fields\t\tlib.so\t10\tw\t4\tfalse\tsampled",
     "bad watch address: 10" + ADDRESS_HINT),
    ("fields\t\tlib.so\t\tw\t4\tfalse\tsampled",
     "bad watch address:  (expected 0xHEX or module+0xHEX)"),
    ("fields\tgarbage\tlib.so\t0x10\tw\t4\tfalse\tsampled",
     "bad watch address: garbage" + ADDRESS_HINT),
    ("fields\t0x1000\t\t0x0\tz\t4\tfalse\tsampled",
     "bad watch type: z"),
    ("fields\t0x1000\t\t0x0\tw\t3\tfalse\tsampled",
     "bad watch len: 3"),
    ("fields\t0x1000\t\t0x0\tw\tx\tfalse\tsampled",
     "bad watch len: x"),
    ("fields\t0x1000\t\t0x0\tw\t4\tfalse\tbogus",
     "bad watch mode: bogus"),
])
def test_bad_key_value_watch_fields_are_rejected(watchspec, line, error):
    out = _run(watchspec, [line])
    status, value = out[0]
    assert status == "ERR", (line, out)
    if error.endswith(":"):
        assert value.startswith(error), (line, value)
    else:
        assert value == error, (line, value)


def test_call_sites_delegate_to_watchspec_instead_of_lenient_parsing():
    lua = (JAVA / "host/org/vekendian/nexus/modules/LuaBridge.java").read_text(
        encoding="utf-8")
    watch = (JAVA / "host/org/vekendian/nexus/modules/WatchHost.java").read_text(
        encoding="utf-8")
    link = (JAVA / "host/org/vekendian/nexus/link/LinkServer.java").read_text(
        encoding="utf-8")
    assert "WatchSpec.parse(specText)" in lua
    assert "parseHexLenient" not in lua
    assert "parseHexLenient" not in watch
    for call in ("WatchSpec.validateType", "WatchSpec.validateLen",
                 "WatchSpec.validateMode", "WatchSpec.validateTarget"):
        assert call in watch, call
    assert "WatchSpec.parseFields(" in link
    assert "parseHexLenient" not in link
    assert 'parseDecLenient(kvGet(params, "since", "0"), 0)' in link


def test_docs_and_help_document_strict_watch_errors():
    strings = (RES_DIR / "res/values/nexus_strings.xml").read_text(
        encoding="utf-8")
    assert "bad watch address: &lt;text&gt;" in strings
    assert "types r,w,rw,x; len 1,2,4,8" in strings
    assert "bad watch type/len/mode/option" in strings
    docs = (ROOT / "docs/NEXUS-API-DOCS.md").read_text(encoding="utf-8")
    assert "## `nexus.watch`" in docs
    assert "bad watch address: <text> (expected 0xHEX or module+0xHEX)" in docs
    assert "bad watch type: <type>" in docs
    assert "bad watch len: <len>" in docs
    assert "bad watch mode: <mode>" in docs
