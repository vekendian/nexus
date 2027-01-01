# UI audit, pwatch plan, and better Nexus Link plan

Audit of `main` @ `6650176` ("Home: rebuild landing screen…"). Static audit of
the patcher templates, the Java host sources, and the resources; no device and
no decoded GG 101.4 tree were available, so anything that needs a screen is
marked **verify on device**. Line refs are as of that commit; symbol names are
the stable handle.

How it was checked:

* `python3 -m pytest tests/ -q` → **453 passed, 255 skipped, 9 failed**.
  All 9 failures are the test suite assuming a decoded tree on the
  author's device (see §4) — not product failures.
* Contrast ratios computed from `nexus_colors.xml` (WCAG formula).
* Greps over `nexus/*.py` templates, `resources/java/**`, `resources/res/**`
  for hardcoded colours/strings, touch targets, `contentDescription`, units.

Severity: **P0** = user-visible wrong/invisible, **P1** = degraded or
inconsistent, **P2** = polish/systemic.

---

## 1. Confirmed bugs (fix first, each with its test)

### P0-1. Colour *resource IDs* passed to `setTextColor(int)` — twice

`NexusHost.color()` returns a resource **id** (`0x7f06xxxx`), and
`colorValue()` exists precisely because passing that id to `setTextColor`
"reads `0x7f06xxxx` as ARGB: a half-transparent navy"
(`NexusHost.java:551-574`). Two call sites still do exactly that:

* `NexusHost.statusColor()` (`NexusHost.java:874-888`) returns
  `color(host, "nexus_ok" | "nexus_bad" | "nexus_text" | "nexus_text2")`, and
  `ModuleCards.setColor()` (`ModuleCards.java:81-88`) passes it straight to
  `setTextColor(int)`. **Every module card's status line is a garbled
  half-transparent colour, in every state** — running/error/finished are
  indistinguishable hues of navy. Worse, `tests/test_modules_ui.py:445-446`
  *asserts* the buggy call (`'color(host, "nexus_ok")' in java`), so the test
  encodes the bug.
* `NexusToast.build()` (`NexusToast.java:177-180`) does
  `int colour = NexusHost.resourceId(context, "nexus_text", "color");
  text.setTextColor(colour);` — same bug. Toast text is dark blue at ~50%
  alpha on the dark toast surface: effectively unreadable, on the one surface
  whose whole job is feedback. (`dotColor()` in the same file resolves
  correctly via `getColor()` — the dot is fine, the words are not.)

Fix: both go through the existing `colorValue(...)` helper. Add a
source-scan test (see §4) so `setTextColor(<expr>)` where the expr is a raw
`resourceId(...)`/`color(...)` result fails the build. Fix the asserting
test to expect `colorValue`.

### P0-2. Link "Turn off" is styled as the primary action

`LinkDialog.styleQuiet()` (`LinkDialog.java:411-416`) is meant to make the
toggle quiet when the link is on:

```java
Drawable surface = drawable("nexus_bg_button");   // the orange pill
button.setBackground(surface != null ? surface : quietPill());
button.setTextColor(colorValue("nexus_text", …)); // white
```

`nexus_bg_button` is the filled orange pill, so **Turn off looks identical to
Turn on** except the label colour flips dark→white (see P0-3). The class
comment even says the quiet shape exists so "Turn off" and "New port" don't
look like the forward action — the drawable lookup defeats it; `quietPill()`
only ever shows if the resource is missing. Fix: use `quietPill()` (or the
existing outline-pill drawables) for the off state, keep the orange pill only
for Turn on. Same shape: footer "action" buttons in `NexusHost.permissions`
are all orange/white, so primary vs secondary is never distinguishable there
either (§2, three pairings).

### P0-3. Three different label colours on the same orange

| Pairing | Where | Contrast on `#FF7A00` |
|---|---|---|
| Dark `#1A1A1C` on orange | GG dialog positive button (`smali.py` `DIALOG_PRIMARY`, `NexusHost.showDialog`), `LinkDialog.stylePrimary`, `NexusDialogPrimaryButton` | **6.65:1 ✓** |
| White on orange | Global button (`nexus_btn_text.xml`), `NexusDialogContentButton`/bar buttons (all GG dialog negative/neutral buttons), permissions footer buttons | **2.61:1 ✗** (fails AA for normal text) |
| Grey `#A8A8B0` on orange | `NexusHost.showDialog` sets negative/neutral text to `nexus_text2` over the bar-button orange pill | **1.11:1 ✗✗ illegible** |

One accent, three answers to "what colour is text on it". The dark pairing is
the only legible one and already exists as a token (`nexus_on_orange`). Fix:
make orange always carry `nexus_on_orange` (change `nexus_btn_text.xml`'s
enabled colour, drop the grey override in `showDialog`), i.e. solve it in the
token/selector, not per-dialog. Disabled states keep `nexus_text2` on
`nexus_surface_alt` (5.24:1, fine).

### P0-4. Server and Permissions dialogs cannot scroll

`LinkDialog.build()` (`LinkDialog.java:102-202`) has **no `ScrollView`**, and
`NexusHost.permissions()` (`NexusHost.java:294-409`) builds its root the same
way. The Server dialog stacks status + big toggle + Address/Port rows + full
token + a long Agent-prompt line + feedback + hint + Close. On a short screen
(landscape,split-screen, small phone, font scale >1) the bottom — including
Close — is off-screen and unreachable except Back. The Activity dialogs got
this right (`ScrollView` with weight 1); the two older dialogs didn't.
`LinkActivityDialog` is the pattern to copy. Related: the prompt/token values
sit beside a Copy button at weight 1, so at 13sp monospace the 32-char token
wraps mid-string (readable, but the "shown in full" promise in the class
comment only holds by wrapping).

### P0-5. NexusToast: swipe-to-dismiss is dead code; toasts stack

`NexusToast.present()` adds the window with `FLAG_NOT_TOUCHABLE`
(`NexusToast.java:72-74`) and then installs an `OnTouchListener` for
swipe-to-dismiss (`:89-126`). A not-touchable window never delivers touches,
so the gesture can never fire. Also: every `show()` adds a new window at the
same gravity/`y=-104dp` with no replacement of the previous one, and the
delayed auto-dismiss isn't cancelled when a swipe-dismiss does happen (the
double `removeView` is swallowed, but the model is "hope exceptions don't
matter"). Fix: either make it touchable (and handle the focus/through-touch
consequences for the game under it — probably not wanted) or delete the
gesture; keep a single current toast with a token to cancel its handler.

Also in the same file: `NexusToast.OK` is never used by any caller (only
`NEUTRAL`/`ERROR` are), and the error paths of `LinkDialog`/`LinkActivityDialog`
fall back to stock `Toast.makeText` (`LinkDialog.java:490-496`,
`LinkActivityDialog.java:413-419`) — the exact invisible-under-overlay toast
both class comments warn about, used precisely when the dialog failed to open.

### P1-6. Press feedback missing where taps land

* Activity rows (`LinkActivityDialog.row()`, `:154-206`): `setClickable(true)`
  with **no background** — no ripple, no pressed state. The row also has no
  chevron/affordance, and its preview is `setSingleLine(true)` with no
  ellipsizer, so long code clips hard instead of trailing off (the 60-char
  `…` from `previewOf` is often pre-empted by the narrower actual width).
* Module remove control (`nexus_extension_card.xml`): 32dp `LinearLayout`
  with the solid `nexus_bg_tag` — no ripple, so a tap on the main destructive
  control of the Modules tab gives no feedback on the control itself.
* Success path is fine elsewhere (`nexus_bg_card_click` ripples on shortcut
  and settings cards) — the inconsistency is the point.

### P1-7. Touch targets below 48dp

* Module remove: **32×32dp** (above). Below the 48dp minimum and the only
  way to delete a module.
* LinkDialog small actions (`actionButton()`, `:321-342`): `minWidth/
  minHeight` explicitly **0**, vertical padding 2dp, 12sp text → ~24dp tall
  Copy / New port buttons.
* Close/Clear buttons in both Link dialogs: vertical padding 0, height from
  the theme's 35dp `minHeight` — under 48.
* Permissions Allow/Ask: `minWidth 88dp` but no `minHeight` (theme gives
  35dp). Widths are generous; heights are not.

### P1-8. Accessible names missing on icon-only controls

* **SAF mode switch**: `EXECUTE_MODE_BUTTON` (`layout.py:725-729`) is an
  icon-only `ImageView` with no `contentDescription`. Its two states differ
  only by the arrow tail (straight vs bent) — the mode name ("Normal"/"SAF")
  is never written anywhere in the dialog. Switch state is icon-shape-only.
* **Browse ("…") button**: background glyph + `SafMode.clearBrowseText()`
  blanks its text → TalkBack announces an unnamed button.
* **Inactive navbar tabs**: `_nav_tab` sets the label `gone` when inactive
  and nothing ever sets a `contentDescription` on the tab (the smali
  `_state_on/_state_off` only toggles pill/icon/label visibility). Inactive
  tabs are unlabeled buttons to a screen reader.
* **Module remove**: clickable `LinearLayout`, inner `ImageView` has no
  description; the control has no name at all.
* Decorative icons in shortcut/env cards are not marked
  `importantForAccessibility="no"` (the float icon is — the one place it was
  done). The LinkDialog status dot (`●` TextView) likewise needs hiding.
* Positive: the float's icon/speed/time-jump controls do have descriptions
  (`layout.py:1102,1163-1211`) — extend that pattern inward.

### P1-9. Selector/state bugs in the button drawables

* `nexus_bg_primary.xml`: the `state_enabled="false"` item is the **same
  orange** as enabled — a disabled primary button is indistinguishable from
  an enabled one (and its text colour has no disabled state either).
* `nexus_choice_text.xml`: both selector items are `nexus_text` — the
  selector is dead; selected vs not is bg-only (the comment says colour
  carries it; the check glyph in `NexusHost.markChosen` is the second
  channel, good, but the text selector pretends to participate).
* `nexus_bg_choice.xml`: order is enabled → **selected → pressed** → default,
  so pressing the selected side (the common tap) never shows the pressed
  shape. Pressed must precede selected, or be combined.
* `nexus_bg_card_click.xml` ripple has no mask item (its siblings
  `nexus_bg_row`/`nexus_bg_fab` do it differently again) — verify on device
  whether the ripple overflows the 24dp corners.
* Resting keyboard keys paint **nothing** (`KBD_SELECTOR_NEW`, pressed-only).
  Intentional per the comment, but: keys are `focusable`, so D-pad/keyboard
  focus lands on an invisible target with no focused state (deliberately
  excluded to avoid a stuck pressed colour). Trade-off to re-decide, not a
  silent default.

### P1-10. Activity detail mislabels file runs; busy/stuck read as "0 ms"

`LinkActivity.Entry` records no kind, so a `/v1/run-file` attempt is shown in
the detail dialog under "Sent code" with the *path* in the code block
(`LinkActivityDialog.java:221-223`). Refused runs (busy/stuck) record `ms=0`
and render "0 ms". Detail title also duplicates the list title ("Activity").
Fix belongs with the Link work (§6): record `kind` (`run`/`run-file`) and a
 nullable duration.

---

## 2. Inconsistencies (systemic, not one-line fixes)

### P2-11. Units: `dip` in generated layouts, `dp` in resources

`test_design_system` enforces "units are dp" — but only over
`resources/res/**`. The generated main-screen XML (`nexus/layout.py`) uses
`dip` **101 times** and is never scanned, so Nexus's own flagship screen
violates the stated rule while passing the test. Either convert
`layout.py` to `dp` (cosmetic, zero risk — `dip`≡`dp`) or scope the rule
honestly to shipped resources. Also note `FLOAT_*` attrs in `layout.py` mix
`dp` into the same file.

### P2-12. No RTL support in Nexus-owned UI

`layout.py` uses `layout_marginLeft/Right` ×19 and `paddingLeft/Right` ×13,
**zero** `marginStart/End`; Java dialogs use `setPadding(left,…)` /
`leftMargin` throughout; no vector declares `autoMirrored`, so the chevron,
exit and file-input arrows never flip. GG ships 54 locales and Nexus reuses
GG's localized strings for the settings rows — but Nexus's own strings exist
only in English (`values/` only, no `values-<locale>`), so e.g. a German
locale device gets German GG rows inside an English Nexus screen, with tab
labels ("Home/Modules/Settings", fixed 78dp-wide Link labels, 62dp activity
times) sized for English. The strings file's own comment says adding a
locale is "one file per locale" — true, but the fixed-width label columns in
`LinkDialog.addRow` (78dp) and `LinkActivityDialog.row` (62dp/78dp) will
clip long translations. RTL pass = Start/End everywhere + `autoMirrored` on
directional vectors + min-width label columns.

### P2-13. Colours are duplicated as literals outside the token table

The design test forbids raw colours **in resources**, but the same colours
are re-typed as literals in Java and smali, where they can drift:

* Java fallbacks disagree with the tokens they fall back to:
  `nexus_text` falls back to `0xffe8e8ec` (token is `#FFFFFF`),
  `nexus_orange` to `0xffff7a1a` (token `#FF7A00`). Link status colours use
  Material reds/greens (`0xff43a047`, `0xffe53935`, `0xff8a8a92`) instead of
  the existing `nexus_ok`/`nexus_bad` tokens (contrast on dialog surface
  `#2A2A2E`: #43A047 4.33:1, #E53935 3.38:1 vs tokens 8.20:1 / 4.72:1).
  Divider in Activity rows is raw `0x1fffffff`.
* Smali templates hardcode token values: nav icon filters
  `0xff1a1a1c`/`0xffa8a8b0` (`smali.py:218,268`), power icon
  `0xffffe3cc`/`0xffa8a8b0` (`:846,948`), button text `0xff1a1a1c` (`:1246`),
  settings highlight `0x33ff7a00` (`:1530,1705`). Change a token and the
  home screen silently keeps the old colour.
* Java-drawn shapes ignore the radius scale: `setCornerRadius(dp(10))` in
  both Link dialogs (scale is `{3,8,16,20,24,26,28,32}`), ripple alphas as
  literals. The test can't see any of this (§4).

### P2-14. Global bold flattens hierarchy

`NexusText`/`NexusEditText` as `android:textViewStyle`/`editTextStyle` make
**every** TextView bold unless a layout overrides it — including env-card
labels (11sp), power-card subline, settings row labels, module meta/desc
(`nexus_extension_card.xml` only bolds the title in XML; the theme bolds the
rest anyway) and every Java-built dialog label. The comment owns the
decision, but the consequence is that Nexus-owned screens have exactly one
weight, and layouts that *do* write `textStyle="bold"` are redundant. If
hierarchy matters, labels that must stay regular need an explicit style —
there is currently no "regular text" style to reference. (Verify on device
how much this dominates; the fix is a `NexusTextRegular` + applying it to
secondary labels, or accepting the look deliberately.)

### P2-15. Two settings homes, two row languages

Home ▸ Settings tab: five 24dp-radius cards. Floating Settings
(`service_config`): flat GG `MediumText` rows under orange section bands —
and Permissions + Nexus Link exist **only** in the second one. Same
destinations, different chrome, and the newer features are hidden in the
less discoverable surface. (The Settings row for Exit was removed in
execution — the INTERFACE shortcut on Home is the one Exit affordance
on Nexus's own screens; GG's floating-interface exit is untouched.)

Radius hierarchy is mostly mapped in `test_design_system` (24dp = settings
row/card, 16dp = button) but module cards and the empty-state use the
16dp *button* radius (`nexus_bg_card_sm`) while every other top-level card
on Home is 24dp — module cards read as smaller than their siblings.

### P2-16. Hardcoded English strings outside the string table

`SafMode` carries a dozen user-visible literals (`"No folder selected"`,
`"Folder: … (no filesystem path)"`, error lines…), as do the
`EXECUTE_SAF_FOLDER`/`EXECUTE_SAF_LINES` layout injections in `layout.py`
("Select folder", "No folder selected", "No script selected" — duplicated
wording in two places that must agree by hand). These bypass the
resources-by-name discipline every other Nexus string follows
(`nexus_str_*` + pinned ids where smali reads them), so they can't be
localized and aren't covered by the duplicate-wording truthfulness tests.

### P2-17. Dead code / reserved things that look load-bearing

* `nexus_power_glow`: pinned id + `findViewById` + animate blocks in both
  power methods (`smali.py:853,955`), but the view was deliberately removed
  from the layout (a test asserts its absence). The smali lookups are dead;
  remove them or restore the view — half-alive is worst.
* `nexus_indicator` colour token: unused, kept as "reserved" by the design
  test.
* `nexus_saf_file_label` pinned id: the label view was removed; id remains.
* `LinkStore.rotate()`: full token-rotation implementation with **no UI
  caller** (see §6 — the docs already claim the button exists).
* `NexusToast.OK`: unused kind (P0-5).

### P2-18. Dialog construction is copy-pasted ×3

`LinkDialog`, `LinkActivityDialog`, and `NexusHost.permissions` each carry
their own `dp()`, `text()`, `colorValue()`, `resourceId()`, quiet-pill
`shape()`, window styling, and stock-Toast fallback — already drifting
(inline vs method `styleWindow`, different paddings for the same footer
pattern, `dp(10)` radii in two places that happen to match). One shared
helper in the host package (`NexusUi`: dp/text/colour/window/footer-button
factories) removes a class of §1 bugs and is the prerequisite for the
pwatch/watch UI in §5 reusing the same dialogs.

### P2-19. GG surfaces: colour everywhere, rhythm almost nowhere

`transform_gg_surface` recolours 42 layouts but is structurally forbidden
from spacing; only `service_searcher` gets breathing room, and row layouts
get ripple-only. So Nexus screens run a 12/16/20dp rhythm while GG list
rows keep stock density — visible side-by-side in Saved list vs Modules.
This is a deliberate safety posture (recolour can't break wiring); any
spacing work needs per-layout anchors like `transform_searcher_space` and
is listed as follow-up, not a bug.

### P2-20. Fixed heights vs font scale (verify on device)

Power card `108dip` fixed height with 22sp title + 14sp subline at 22dp
padding; navbar pill `40dip`; header row `40dip`. At font scale 1.3 these
clip rather than grow. The card is `gravity=center_vertical`, so overflow
clips top/bottom, not wraps. Convert to `minHeight` where the design allows.

---

## 3. What is consistent and should stay

The token discipline in `resources/res` *is* enforced and passing; the
float got content descriptions, hairlines and contrast-over-game treatment;
Link/Activity dialogs got selectable full values and in-dialog feedback
instead of invisible toasts; strings-by-name with English fallbacks means a
missing lookup degrades to words, never blank controls. The fixes above are
mostly "extend the existing rules to the places they don't reach yet"
(generated XML, Java literals, smali literals) rather than new rules.

---

## 4. Test/tooling findings (why the above shipped)

* **Suite only runs on the author's device.** `GG_TREE` was hardcoded to a
  local absolute path in three test files. Some tests skip
  when it's absent; others (`test_modules_ui` ×5, `test_truthfulness` ×1)
  die with `FileNotFoundError`. The luaj-reference test's skip condition is
  wrong in a subtler way: it skips only when *both* the stock tree and the
  shipped `smali_luajava` port are absent, but the port always exists, so
  off-device it runs against the port alone and reports every
  `Lluaj/LuaValue;` reference as unresolvable. Fix: one `gg_tree` fixture
  (`NEXUS_GG_TREE` env or the known path), `pytest.skip` centrally, and key
  the luaj index on the stock tree specifically.
* **Design-system tests scan only `resources/res`.** Generated layouts
  (`layout.py` output), Java literals and smali literals — the three places
  §2 found drift — are all outside the scan. Extend: render `layout.render`
  with fixture ids and scan the XML; scan Java for raw `0x` colours outside
  an allowlist and for `setTextColor(resourceId…)`; scan smali templates for
  token-valued literals.
* **A test asserts the P0-1 bug.** `test_modules_ui.py:445` pins
  `color(host, "nexus_ok")`. Truthfulness-style tests should assert the
  *resolved* helper, not the call that happens to be there.
* **No screenshot/golden coverage.** `tools/float_mocks.py` hand-draws
  candidate floats with PIL (palette re-typed as literals there too) — it
  can drift from `layout.py` silently and nothing compares them. Minimum
  viable step: generate mock inputs *from* the layout constants, or accept
  device screenshots as the record and delete the mock's authority.

---

## 5. Plan: adding pwatch

*Reference:* [ri-char/pwatch](https://github.com/ri-char/pwatch) — a small
CLI (Rust, ~600 lines own code) that installs a hardware breakpoint/
watchpoint on another process via `perf_event_open`
(`PERF_TYPE_BREAKPOINT`, `HW_BREAKPOINT_R/W/RW/X`, len 1/2/4/8), one event
per thread of the target pid (or a single `-t` tid), sampling user regs +
optional callchain, printing `pid/tid`, regs (`x0…x30,fp,lr,sp,pc` on
aarch64) and backtrace. Ships musl-static x86_64/aarch64 builds; README
says root Android works. EnenH's `pwatch-c` is the same idea in C++ via libperf.

### 5.1 Licensing gate (decide before any code)

pwatch is **GPL-3.0**; Nexus is MIT. Copying its Rust into Nexus would make
the combined work GPL. Options, in order of preference:

1. **Clean-room reimplementation** (recommended): write Nexus's own
   watchpoint engine from the kernel perf ABI (documented, stable if
   hairy), in C or Rust, without copying pwatch source. The ABI knowledge
   isn't copyrightable; keep notes of sources consulted. Small: the engine
   is genuinely tiny.
2. **Ship upstream binary unmodified as a separate program**, with GPL
   notices + source offer for that binary. Legally cleaner than (1) is
   *not* guaranteed — separate-process aggregation vs derivative is a
   judgement call; get advice before shipping, and keep it mechanically
   separate (own binary, own file, invoked by path).
3. Forking the Rust into the MIT tree: not viable without relicensing the
   whole project.

Note `pwatch-c` has **no LICENSE file** — treat as all-rights-reserved, do
not copy. If reimplementing, also audit upstream before trusting parity:
`perf.rs` sets `exclude_callchain_kernel` twice (1 then 0), and its sample
parser adds an unconditional `offset += 8` after the optional callchain —
verify sample layout against the kernel ABI with a recorded sample rather
than assuming upstream's offsets are right.

### 5.2 Feasibility spikes (kill criteria early, needs a rooted arm64 device)

The engine needs `perf_event_open` on threads owned by **another app's
uid**. From Nexus's own process that fails without `CAP_PERFMON`/root and
against Android's SELinux/perf policy. So the delivery question *is* the
project. Spike in this order, each ~½ day on device:

* **S1 — privilege path.** Can Nexus (app domain) exec `su -c` via Magisk
  and run a helper as root? GG's root mode already implies `su` works
  device-side; confirm from the app process, with the standard prompt.
* **S2 — perf permission.** As root: `perf_event_open(PERF_TYPE_BREAKPOINT,
  pid=tid)` on a game thread — fd returned? Check
  `kernel.perf_event_paranoid` and SELinux denials in logcat.
* **S3 — exec location.** Where can a root-launched binary live?
  App-private storage is no-exec for the app domain but root (su domain)
  may exec from `/data/local/tmp` after a root-side copy. Test both;
  plain app-domain exec from `filesDir` is expected to fail (SELinux) —
  if it surprisingly works, the design simplifies a lot.
* **S4 — target discovery.** How does Nexus learn the target **pid**?
  `gg.getTargetInfo()` fields are undocumented in this repo (dump them on
  device via Link first); fallback is `pidof <package>` from the root
  shell. Also confirm thread enumeration (`/proc/<pid>/task`) as root.
* **S5 — limits.** arm64 hardware watchpoint slots are few (perf will
  fail opens past them); new threads spawned after install are **not**
  covered by upstream's model (it snapshots tids once) — decide if Nexus
  re-scans on an interval or accepts the blind spot and says so in UI.

Kill criteria: no root path, or perf denied even as root on the test
device class → fall back to the poll watcher (§5.7) and stop.

### 5.3 Architecture (if spikes pass)

```
Lua: nexus.watch.*          Link/MCP: /v1/watch…        UI: Debug tab (§5.6)
        \                        |                            /
         └────────────── NexusHost WatchHost (Java) ────────┘
                    specs · process mgmt · event ring buffer
                              │  spawn (root) · kill on stop
                    sidecar binary (static, arm64 first)
                              │  perf_event_open per tid
                    target game process (hw watchpoints)
```

* **Sidecar protocol:** JSON-lines on stdout, one object per event:
  `{type:"sample", pid, tid, pc, lr, sp, regs:{…}, bt:[…], lost:N}` plus
  `{type:"ready", tids:[…], failed:[…]}` and errors as
  `{type:"error", code, message}`. Human/ANSI output stays a CLI concern;
  Nexus never parses colours. Exit codes distinguish "no perf permission"
  from "target gone" from "bad spec".
* **WatchHost (Java, host package like Link):** owns specs and the sidecar
  process, parses lines on a reader thread into a bounded ring buffer
  (newest-k, with a dropped/lost counter surfaced, never silent), and is
  the only thing that talks to `su`. Lifecycle ties to Nexus power state:
  power-off ⇒ kill sidecar; target pid change/death ⇒ stop that watch and
  say why. A user script running does **not** block watches (the sidecar
  is independent of the Lua thread) — a real advantage over poll-watching.
* **Flood control is a feature, not polish:** a hot address traps per
  access. Modes: `count` (tally per tid/pc only), `sampled` (first N +
  every Nth), `full` (capped). Default conservative; UI shows
  events/lost/rate so the user sees they're being sampled.

### 5.4 Public API

```lua
-- Lua (nexus.* namespace, like nexus.modules.*)
local id = nexus.watch.set({
  address = 0x7C… ,            -- absolute, or
  module  = "libfoo.so", offset = 0x1234,   -- resolved at set time, rebased note below
  type    = "w",               -- r | w | rw | x
  len     = 4,                 -- 1|2|4|8 (x ignores it)
  backtrace = true,
  mode    = "sampled",         -- count | sampled | full
})
nexus.watch.list()             -> { {id=…, address=…, type=…, hits=…, lost=…}, … }
nexus.watch.events(id, since)  -> { events = {…}, cursor = N, lost = M }
nexus.watch.clear(id)          -> true | "error"
nexus.watch.clear()            -- all
```

Semantics to pin down in design review:

* `module+offset` resolves via `gg.getRangesList()` at set time and stores
  both forms; after a target restart the absolute address is stale —
  `list()` should flag "target changed; re-resolve" instead of silently
  watching a wrong address. (Auto-rebase on `nexus.watch.events` poll is a
  phase-2 option.)
* Permission: watching is sensitive (it's how you find the writer of any
  value). Gate behind the existing capability system as a new
  `watch` capability in `LuaBridge.capabilities()` + `PermRules`, with the
  same ask/allow/always UX — don't bolt a new prompt shape on.
* Errors are strings in Lua-land (`true | "error"` convention of gg), and
  structured (`code`) on the wire. "Root unavailable" and "perf denied"
  are distinct codes; the dialog shows the sentence, agents get the code.

### 5.5 Delivery & build

* New `build-native.sh` beside `build-engine.sh`: pinned toolchain
  (NDK clang for a C implementation, or cargo with
  `aarch64-linux-android`/musl if Rust), static output, stripped, with a
  `--check` mode like the engine build. Own implementation ⇒ no vendored
  crates beyond what's needed (`libc` syscall wrappers only; no tokio —
  blocking reads on a thread are enough and shrink the binary).
* Placement in the patched tree needs a new copy step (`nexus/tree.py`
  `copy_resources` only handles `res/`): ship the binary as a raw
  resource (pinned id in `nexus_ids.json`, raw type — the audit/aapt path
  already exists) **or** under `lib/<abi>/` if S3 shows the loader path is
  friendlier. First target arm64-v8a (current devices + GG's own ABIs);
  armeabi-v7a only if S2 shows perf hw breakpoints behave there — decide
  from the GG tree's ABI list at implementation time, don't guess now.
* Postflight: assert the artifact landed, is the right ABI, and the
  `WatchHost` smali (from `build-engine.sh` regeneration) matches sources
  — same `--check` discipline as host Java.
* User-facing availability state everywhere: no-root / no-perf / wrong-ABI
  must render as "Watchpoints unavailable: <reason>" in Lua error, dialog
  and MCP tool result — never a silent no-op or a crash.

### 5.6 The Debug tab — fifth tab in the floating interface

GameGuardian's floating interface (`service_dialog.xml`, owned by
`MainService`) has four tabs — **Search, Saved list, Memory editor,
Settings** (the `gg.TAB_SEARCH / TAB_SAVED_LIST / TAB_MEMORY_EDITOR /
TAB_SETTINGS` constants). pwatch gets a **fifth tab, Debug, with a bug
icon**, in that tab bar — not in Nexus's own Home navbar (`main.xml`'s
Home/Modules/Settings, a different surface that this plan does not touch).
The Debug tab is the primary UI for §5.3–5.4: watches are listed, created
and cleared there, and hits stream into its events list. The tab is
always present (discoverability); its *contents* degrade when the engine
is unavailable (§5.2 spikes), in which case the panel shows why.

**Discovery — done, against the supported build found in this workspace.**
`GameGuardian-101.4.apk` (workspace root, sha256 `774b84cc…e12bd8`,
versionCode 16155, randomized package `catch_.me_.if_.you_.can_`) decodes
cleanly with the bundled apktool 2.8.1 and **passes Nexus preflight**;
the decoded tree is kept at `gg1014_src/` in the workspace root (outside
the repo). The 102.1 APKs also present (16158) fail preflight on dozens
of anchors — unsupported, as expected. Findings D1–D4:

* **D1 — tab bar anatomy (both halves must be added).** Root is
  `android.fix.TabHost`. Pages are children of the
  `@android:id/tabcontent` `FrameLayout`: `search_page`
  (`0x7f05011b`), `memory_editor_page` (`0xcf`), `config_page` (`0x48`),
  `saved_page` (`0x115`) — `TabHost.setContent(pageId)` shows/hides them,
  so page swapping needs **no** manual show/hide patch. The visible bar
  is a `TabWidget` (`@android:id/tabs`, weight 1) whose tabs are created
  in code; a second, `gone` container holds four template
  `FrameLayout`s — `config_tab`, `search_tab` (+`search_tab_counter`
  badge), `saved_tab` (+counter), `memory_tab` — each wrapping a 48dp
  `ImageView` (12dp padding, `ic_*_white_24dp` PNG: tune/magnify/save/
  list-bulleted). After `addTab`, a loop in `MainService.Z()` walks the
  `TabWidget` children by index and moves each template into its tab
  (min 48dp, weight-1 params). **Debug therefore needs both**: a
  `nexus_tab_debug` template `FrameLayout` (clone `memory_tab`, icon id
  `nexus_debug_tab_icon`, src `@drawable/nexus_ic_bug`) in the gone
  container, *and* a `nexus_panel_debug` page in `tabcontent`.
* **D2 — tab creation & switching.** `Z()` calls private
  `N(tag, contentId, iconId)` four times in order — `N("settings",
  config_page, config_tab_icon)`, `N("search", …)`, `N("saved", …)`,
  `N("memory", …)` — indices **0=settings, 1=search, 2=saved,
  3=memory**. `N` builds the spec (indicator drawable from the icon
  `ImageView` via `Config.m()`, text-only and `tab_indicator_holo`
  fallbacks) and `addTab`s it. The clone loop's index→template mapping
  is an if-chain (0→config, 1→search, 2→saved, 3→memory; anything else
  skips cloning) — Debug needs a `==4 → nexus_tab_debug` branch there.
  `MainService$h.onTabChanged` then toggles auxiliary views by index
  (toolbars `z/v/w`, info row `r/s`, `ConfigListAdapter.l(tab==0)`);
  for index 4 its defaults already hide all three page toolbars but
  leave `toolbar_row` itself up. `getActiveTab()` is
  `MainService.H()` → `TabHost.getCurrentTab()` verbatim.
* **D3 — constants.** `Script.smali` `B3` registers
  `TAB_SETTINGS=0, TAB_SEARCH=1, TAB_SAVED_LIST=2, TAB_MEMORY_EDITOR=3`.
  Debug appends as **4**; existing values don't shift. Scripts switching
  on ==3/==2/==1 fall through on 4 (see D5), and `setCurrentTab(3)`
  callers (e.g. editor goto-memory) are unaffected.
* **D4 — indicator.** No count maths: the loop gives every tab child
  weight-1 params + 48dp mins, so a fifth tab shares width automatically.
  Watch only `tab_indicator_holo.xml`'s `minWidth="80dip"` (fallback
  indicator path) — five tabs want 400dp; verify on a narrow phone.
* **D5 — other `H()` consumers (spot-checked).** `ItemContextMenu`,
  `HexConverter`, `n1.b`, `EditorListener$b` all chain
  `==1 (search) / ==3 (memory) / ==2 (saved) / else 0` — index 4 lands
  in the settings/default branch. (`Tools.H()` is a different method —
  cached 48dp density — ignore hits there.) Remaining full audit of
  `H()` callers is a pre-ship checklist item, not a blocker.

**Wiring (Option A, now fully anchored — no Option B needed):**

1. `service_dialog.xml`: add the `nexus_tab_debug` template (above) and
   the `nexus_panel_debug` page. Page starts in `tabcontent` like its
   siblings (TabHost hides non-current pages itself).
2. `MainService.Z()`: add a fifth call after the memory one —
   `N("debug", nexus_panel_debug, nexus_debug_tab_icon)` — anchored on
   the exact stock block; and the index==4 branch in the clone loop.
3. `MainService$h.onTabChanged`: on index 4, hide `toolbar_row` and call
   a new `MainService.nexusDebugTab(Z)` delegate appended to
   `MainService.smali` (instance method — it has the `TabHost` field
   `m` to hand `DebugHost` the root); on any other index, restore the
   toolbar row and call it with false. Stock branches already restore
   `z/v/w` themselves every change, so Debug self-heals.
4. Nothing else in `N`/TabHost needs touching: clicks, indicator,
   page show/hide, `getActiveTab()→4`, and search-completed tab jumps
   all stay GG's own logic.

**Layout & assets:**

* `nexus_ic_bug.xml` — 24dp bug vector (white fill, tinted by the same
  state machinery as sibling tab icons; if siblings use a selector
  drawable, ship `nexus_ic_bug` + pressed/selected variants the same
  way). No new colours; `autoMirrored` not applicable (symmetric glyph).
* `layout.py` gets a structural transform for `service_dialog.xml`
  (same "spelled-out exception" status as `transform_execute_saf` and
  `transform_dialog_empty_state`, and sequenced with the latter in
  `cli.py`): insert the `nexus_tab_debug` template after `memory_tab`
  in the gone container (cloned attrs,
  `contentDescription="@string/nexus_str_tab_debug"` on the icon, like
  its siblings (which carry none today — another §1 P1-8 instance to
  fix only for Debug, not retrofit the stock four)), and insert
  `nexus_panel_debug` as a fifth page in `@android:id/tabcontent`.
  Pinned ids in `nexus_ids.json` (next free
  slots after `0x7f05018e`; audit-first, don't reuse the `0x…180` gap
  blind): `nexus_tab_debug`, `nexus_panel_debug`, drawable
  `nexus_ic_bug`, string `nexus_str_tab_debug` ("Debug"). The generic
  `transform_gg_surface` recolour must run so the new tab gets the Nexus
  button/field treatment like its siblings.
  `transform_dialog_empty_state`'s explicit-visible rewrites of
  `addr_list`/`saved_list` are untouched — Debug must not be enrolled in
  `setEmptyView` logic (it isn't a list adapter page).
* Panel contents are built in Java (LinkDialog pattern, `NexusUi`
  helpers §2-18) into the container by `DebugHost`, so no second layout
  file for GG releases to rename: availability banner (root/perf/ABI
  state + reason), target line (package, pid, tid count), watch list
  (address or `module+offset`, type/len, hits/lost/rate, Clear per row),
  events list (time, tid, pc/lr as `module+0x…` where resolvable,
  backtrace expander), and an **Add watch** button opening a small
  dialog (hex address *or* module+offset, type `r/w/rw/x`, len
  `1/2/4/8`, backtrace, mode `count/sampled/full`). All controls ≥48dp,
  all icon-only controls get `contentDescription`, errors inline on the
  panel (never a stock Toast under the float, §1 P0-5).
* Refresh lifecycle: polling of the event cursor runs **only while the
  panel is visible and attached** (start in `onTabShown`/attach, stop on
  hide/detach/power-off) — an always-on handler polling a ring buffer
  behind a game is battery for nothing. Entering watches from elsewhere
  (saved-list row "Watch address", phase 2) needs GG adapter surgery —
  its own spike, not part of the tab MVP. An unread-hits badge on the
  bug icon is phase 2 polish, only if the tab anatomy has a badge slot.

**Patcher/Java inventory (mirrors the Link feature shape):**

* `nexus/debugtab.py` (new, like `nexus/link.py`): the
  `service_dialog.xml` transform + the `MainService` smali glue
  (delegates into `org.vekendian.nexus.debug.DebugHost`). Live beside
  `layout.py`'s generic transforms rather than inside them, because this
  one is structural.
* `resources/java/host/org/vekendian/nexus/debug/DebugHost.java` (+ the
  `WatchHost` of §5.3 it renders into): panel construction, add-watch
  dialog, polling loop, lifecycle. Regenerated smali via
  `build-engine.sh` like every host class.
* `checks.py`: preflight anchors for the tab bar shape, the four page
  views, and the switch shapes (D2); postflight asserts Debug tab +
  panel present exactly once, panel starts `gone`, the four stock tabs
  unchanged and in order, icon/string ids present. `resids` audit must
  stay clean (new pins clear GG's table).
* `gg` surface decisions: `gg.getActiveTab()` returning the Debug index
  is a behaviour change scripts must survive — document it; do **not**
  add `gg.TAB_DEBUG` by editing GG's constant table (the help-text tests
  pin the stock constant set) — expose `nexus.watch.TAB_DEBUG` or just
  document the integer in `nexus.watch` docs and the Lua help's nexus
  section.
* Tests (`tests/test_debug_tab.py`, tree-free synthetic fixtures so they
  run off-device per §4): transform inserts exactly one tab + one panel
  from a fixture `service_dialog.xml`, is idempotent, switch contains
  the Debug case with correct index, panel starts gone, stock tabs
  untouched; Java structural checks (poll start/stop pairing, ≥48dp
  controls, contentDescriptions). On-device acceptance: five tabs render
  aligned with correct indicator; Debug hides/shows all four stock pages
  correctly including after a search completes; add-watch → hit appears
  in events; leaving the tab stops polling (logcat/battery sanity);
  unavailable-engine device shows the reason, not a crash.

Effort: discovery done (above; tree in workspace `gg1014_src/`),
layout+smali surgery + checks/tests 2–4d (anchors now known exactly),
panel UI 2–3d (overlaps §5.7 step 3 — the tab *is* step 3's UI).

### 5.7 Phasing & fallback

1. **Spikes S1–S5** (§5.2) — go/no-go on root+perf. *(gate)*
2. **Engine MVP:** sidecar + WatchHost + Lua API, `count/sampled` modes,
   events ring; tested against a toy target (a tiny APK/binary that
   writes a known address in a loop): assert hit tid/pc and count
   accuracy vs upstream pwatch run on the same target (parity check
   catches sample-layout offset bugs in *either* implementation).
3. **UI:** the **Debug tab** (§5.6) — fifth tab in the floating
   interface, bug icon: set-by-address/module+offset, watch list with
   hits/lost/rate, events list, clear (Java-built panel reusing the
   extracted `NexusUi` helpers from §2-18). Phase 2: "Watch address"
   from a saved-list/search row (GG-adapter surgery — its own spike).
4. **Link/MCP:** endpoints riding on the Link v2 event cursor (§6):
   `POST /v1/watch`, `GET /v1/watch`, `GET /v1/watch/{id}/events?since=`,
   `DELETE /v1/watch/{id}`; MCP tools `nexus_watch_set/list/events/clear`.
   Symbolication (module+offset formatting of pc/bt via ranges +
   `/proc/<pid>/maps` read by the sidecar) — phase 2; raw addresses with
   module hints from ranges is the honest MVP.

**Fallback if spikes fail — poll watcher:** same Lua/UI/Link surface, but
events come from sampling `gg.getValues` on a timer. It cannot tell you
*who* wrote, misses between-sample writes, and fights a running user
script for the Lua thread — label it "Poll watch" in every surface so the
two are never confused. It de-risks UI/API work and is a reasonable
permanent feature for non-root users, but it is not pwatch.

Risks to state plainly: roots are a minority of installs; perf hw
breakpoints are detectable by the target (upstream `pwatch-c` warns
userland detection exists — this is a debugging tool, not stealth);
backtraces on arm64 without frame pointers are often shallow (callchain
is fp-walking) — set expectations in UI copy; per-thread opens × watches
× slots exhaust quickly, hence caps.

Effort (rough, after spikes): engine+WatchHost 3–5d, Lua+perms 1–2d,
Debug tab surgery+panel (§5.6) 4–7d, Link/MCP 2d, on-device matrix +
parity testing 3–5d.

---

## 6. Plan: a better Nexus Link

Current Link (v1): loopback, bearer token, four routes
(`GET /v1/health` open; `GET /v1/help|rules`, `POST /v1/run`,
`POST /v1/run-file` authed), synchronous one-chunk runs, in-memory Activity
log, MCP shim in Python. The design decisions worth keeping: loopback-only,
token, memory-as-Lua (no per-call memory tools — deliberate, commit
`da41666`), user-script priority. Everything below is additive/versioned;
`/v1/run` synchronous behaviour stays as a compatibility shim.

### 6.1 Limits that motivate the work

* **No way to stop, bound, or even abandon a run cleanly.** `LinkLua` joins
  the worker with `joinFor(next, 0)` — forever (`LinkLua.java:144`). The
  socket timeout doesn't apply during the join, and the MCP client's 30s
  timeout disconnecting changes nothing server-side: an ignored-interrupt
  chunk leaves the HTTP handler thread blocked indefinitely (one leaked
  thread per stuck attempt) until a *new* run happens to interrupt it.
  There is no per-request deadline and no cancel endpoint (the only stop
  is "send another run and hope").
* **`print()` is dropped and tables come back as rendered text.** Success
  discards the script log; failure returns it as the error. Results are
  `LuaValue.g0()` strings — agents must hand-build JSON in Lua (the MCP
  `nexus_target` tool literally string-concats JSON in Lua, which breaks
  on quotes/newlines in values and iterates `pairs` in arbitrary order).
* **Setup friction:** the token-rotation code exists (`LinkStore.rotate()`)
  but **no button calls it** — `docs/NEXUS-MCP.md` already claims "a
  deliberate token rotation" button changes the token; it doesn't exist.
  The Server dialog has no Copy for the *address* (only token and prompt),
  "New port" while off flashes "Not listening", and the prompt shown while
  off (remembered port) contradicts the address row ("-"). The agent
  prompt assumes a checkout on disk (`LinkPrompt.REPO = ""`,
  `install-mcp.sh REPO_URL` empty): pasted into an agent without the repo
  it fails at `bash install-mcp.sh`. Discovery is manual: read port+token
  off the phone, type them into the client config.
* **Small mismatches:** MCP validator allows `::1`/`localhost` but the
  server binds IPv4 `127.0.0.1` only (and its URL regex actually rejects
  `http://[::1]:port` despite the allowlist containing `::1`); thread-per-
  connection with backlog 8; no `Host` check (Origin check covers browsers,
  Host validation is standard defence-in-depth for loopback servers);
  constant-time compare exits early on length (token length is public, but
  the comment oversells it); Activity log is in-memory only (restart =
  blank history, which reads as "nothing happened"); clipboard copies are
  plain clips (no sensitive flag on API 33+).
* **Doc drift:** `docs/NEXUS-MCP.md` Tests section still says the suite
  asserts "generated Lua for each memory tool" (tools dropped in
  `da41666`); README step 2 frames `--print-config` as "run a chunk".

### 6.2 Phase L1 — quick wins, no wire break (days)

Server/dialog (Java):

* Wire **Rotate token** button (confirm dialog, then refresh; existing
  `rotate()`), Copy **address** button, and unify the off-state: address/
  port rows show the remembered port with "(not listening)" rather than
  `-`, prompt block always matches what's displayed. New-port while off
  picks-and-remembers instead of flashing "Not listening".
* Scrollable Server dialog (P0-4) and token colours (P2-13) land here —
  same files.
* Health gains `features:["run","run-file","help","rules"]` (additive).
* Per-request deadline: optional `?timeout_ms=` / `X-Nexus-Timeout-Ms` on
  `/v1/run(-file)`; on expiry the server interrupts the worker (existing
  interrupt plumbing) and returns `504 {"error":"timeout"}` — bounded by
  the same cooperative-interrupt caveat, but the HTTP thread now always
  ends. Fix the leaked-handler thread as part of this (`joinFor` with the
  deadline, not 0).
* `POST /v1/cancel` (authed): interrupts the current **agent** run only;
  `409` if a user script is running (never interruptible by design).
  Returns `{interrupted:true}` / `{interrupted:false, reason:"idle"}`.
* Optional `X-Request-Id` echoed in the response and recorded in Activity
  (correlates MCP call ↔ dialog row; `nexus_run` generates one).
* `Host` must be `127.0.0.1:<port>` or `localhost:<port>` else `421`-style
  `400 host-not-allowed`; bounded executor (fixed pool + queue) replaces
  thread-per-connection; sensitive clipboard flag where available.

MCP client (`nexus_mcp.py`):

* Split timeouts: health & control calls short (5s), runs long/per-call —
  `nexus_run` gains optional `timeout_ms`.
* `nexus_cancel` tool; errors for `504`/cancel use the existing hint style.

### 6.3 Phase L2 — async jobs, events, structured results (the real upgrade)

Wire v2 (keep v1 routes; `VERSION=2` in health, `features` grows):

| Route | Meaning |
|---|---|
| `POST /v1/runs` | `{source\|path, timeout_ms?, format?}` → `202 {id, status:"queued"}` |
| `GET /v1/runs/{id}` | `{id, status: running\|ok\|error\|interrupted\|timeout, ms, kind}` |
| `GET /v1/runs/{id}/result` | the result (see format below) |
| `DELETE /v1/runs/{id}` | cancel (agent runs only) |
| `GET /v1/runs?since=<cursor>` | recent/completed runs (Activity, machine-readable) |
| `GET /v1/events?since=<cursor>` (long-poll `?wait_ms=`) | unified cursor over run lifecycle + logs + (later) watch events |

Semantics: still **one Lua state** — a queue of one running + N pending,
with the v1 rule preserved as policy: a pending agent run interrupts the
running agent run only when the client asks (submit with
`interrupt_previous:true`, the v1 shim's behaviour) — default is queue,
because "long runs do not survive a new run" is the #1 surprise in the
current rules. User script running ⇒ `409` at submit, unchanged.

Result formats (`format` on submit, default `lua` for compat):

* `lua` — today's `g0()` string.
* `json` — walk the returned `LuaValue`: scalars native, tables →
  arrays/objects with depth/item/string caps (report truncation), int64
  outside double-safe range tagged `{"$i64":"…"}` (addresses!), cycles
  guarded. This kills JSON-in-Lua everywhere (`nexus_target` becomes a
  server-side `GET /v1/target` or a `json` run — either way, no string
  concat).
* Logs: captured script log returned as `logs` for **both** success and
  failure (`print()` stops being silently dropped; still documented as
  such in `lua` format). `luaExec` already has the log — plumbing, not
  invention.

MCP: `nexus_run_async`/`nexus_run_status`/`nexus_run_cancel`/
`nexus_events` tools, `structuredContent` on health/target, help/rules/
health exposed as MCP **resources** (`resources/list` currently returns
`[]`), protocol versions refreshed. The sync `nexus_run` becomes
submit+poll with its `timeout_ms`, preserving today's tool contract.

Activity: entries gain `kind` + request-id (P1-10), and `/v1/runs` reads
from the same store — dialog and wire stop being two implementations.

### 6.4 Phase L3 — discovery & setup (the papercut layer)

* **Canonical port first:** on enable, try the documented convention port
  (43128) before randomising? — No: that silently changes installs that
  memorised their random port. Instead: MCP `--discover` tries
  `NEXUS_LINK_PORT`, then the last-known, then a small scan of the
  convention port ± none — keep it boring: exact-port config remains the
  contract; discovery is a fallback probe of `/v1/health` (unauthenticated
  by design) on candidate ports from env/file only. No broadcast/LAN
  discovery — loopback-only stays absolute.
* **Link file export:** a Server-dialog button writes `nexus-link.json`
  (`{url, token, version}`) via SAF to a user-chosen folder; MCP gains
  `NEXUS_LINK_FILE`. Warn in-dialog that the file contains the token
  (shared storage) — convenience with eyes open. This replaces the
  read-the-phone dance for Termux-on-same-device agents.
* **Standalone agent prompt:** set `REPO`/`REPO_URL` to the canonical
  repo URL so the copied prompt clones-and-installs anywhere (today it
  assumes a checkout). Keep the sync tests that pin the two constants
  together.
* **QR code** of `url+token` in the Server dialog (setup from desktop):
  nice-to-have, only if a dependency-free encoder is acceptable — flag
  the maintenance cost, don't absorb a QR library casually.
* Installer/docs sync: fix the stale sentences in §6.1, document v2
  negotiation (`features`), keep `--no-files` semantics across v2 tools.

### 6.5 Phase L4 — hardening & operability

* Authn: keep bearer; add optional token expiry (dialog-set, default
  never), and a failure counter in health (`auth_failures`) — loopback
  threat model is local apps, so no lockout theatre.
* Optional on-disk Activity (bounded, opt-in toggle, redaction off by
  default but a "scrub secrets from log" toggle is cheap insurance since
  results can contain anything a script prints).
* Server metrics in health: runs, errors, timeouts, lost watch events
  (§5) — one counters struct, no logging framework.
* Soak test: fake-Link suite already exists (`tests/test_mcp.py`
  `FakeLink`); extend it to v2 jobs/events, plus a real-device scripted
  pass (curl + MCP) per release.

Effort (rough): L1 2–3d, L2 5–8d (server jobs + json walker + MCP),
L3 2–3d, L4 1–2d. Sequencing note: L2's event cursor is the transport
pwatch needs (§5.7) — do L1 → pwatch spikes in parallel → L2 → pwatch
Link/MCP.

---

## 7. Plan: a better Modules menu

The Modules tab today (`PANEL_EXTENSIONS` in `layout.py`, FAB
`nexus_extensions_add`, cards from `nexus_extension_card.xml` bound by
`ModuleCards.bind` via `NexusHost.draw`) is a **read-only list with two
actions: add (FAB → SAF picker) and remove (× → confirm dialog)**. The
engine underneath already exposes what a menu needs — `NexusExecutor.run/
stop`, `jarSpec` (JAR/DEX exports), `luaSource`, `loadModule`, and
`ModuleInfo` carrying `version` + `dependsOn` — but the UI surfaces none
of it. Note the deliberate history: per-module Run/Stop controls and the
global autostart-run/stop-all rows were *removed* on purpose
(`tests/test_modules_ui.py`: “Run/Stop control was removed”, “extensions
manage their own lifecycle”). This plan reintroduces **per-module**
actions inside a detail view — not the deleted global rows — and flags
that as an explicit reversal of that decision to re-confirm before M2.

### 7.1 What's wrong, concretely

* **Cards are dead ends.** Tapping a card does nothing; there is no detail
  view, so version, dependencies, full error text, exported methods and
  Lua source are all unreachable in-app (they exist via Lua/Link only).
* **The status line conflates three things.** `moduleDesc` replaces the
  author's description with a state word while running/finished/stopped,
  colours it via the broken P0-1 path (every state renders navy), and on
  error dumps unbounded `Error: <message>` text into an unclamped
  TextView — one long Lua traceback blows up the card. `version` is never
  displayed at all. Lua modules aren't even labelled (only JAR/DEX get a
  type suffix in `moduleMeta`), and `dependsOn`/missing-dependency state
  is invisible — a module whose dependency arrives is silently flipped
  ERROR→IDLE→running by `recheckDependents` with no explanation anywhere.
* **Autostart is shown but toothless.** The meta line advertises it, but
  nothing in the UI can change it; it isn't persisted either
  (`ModuleStore` entries are `path|type|deps|name|desc|version` — no
  autostart field, so it's re-derived from the manifest annotation, and
  for Lua modules it is simply always `true` by `ModuleRecord` default).
* **Every state change nukes the list.** `draw()` does `removeAllViews()`
  and re-inflates every card on each render/resume/`modulesChanged()` —
  scroll position resets to the top constantly while a module runs and
  reports state.
* **Add flow is silent where it matters.** Re-picking an installed module
  is a registry no-op (“first copy wins”) that returns the existing path —
  the user gets no “already installed / replace?” signal and keeps the
  stale version. The rejection toast still says “(.lua or .jar)” although
  .dex imports fine. There's no progress feedback while a large file
  copies off-thread, no path-entry alternative to the SAF picker (Lua
  `install(path)` exists; the menu can't do it), and no share/open-with
  entry.
* **No organisation.** Import order only; no count/summary header, no
  search, no grouping (running vs libraries vs errors), no per-card
  context actions. The empty state is one text line in a card — and the
  *engine-failure* state reuses that same text view/style, so “you have
  none” and “the loader is broken” look identical; the cached boot
  `failure` in `NexusHost` also can't be retried from the UI.

### 7.2 Target UX

**Card v2** (same list, informative at a glance):

```
┌──────────────────────────────────────────────────────────────┐
│ [icon] zip-viewer            v3        ● Running   [⋯] [×]  │
│        JAR · 1.2 MB · exports 4 methods                      │
│        “Browse any zip on the device.”  (description, own…)  │
└──────────────────────────────────────────────────────────────┘
```

* Leading type tile (`@drawable/nexus_ic_code`/`nexus_ic_jar`-style
  vectors in a `nexus_bg_tag` tile — new icons, existing tokens only):
  Lua vs JAR vs DEX distinguishable without reading.
* Title (1 line, ellipsized) + version chip when `version > 0`.
* Meta line: **type always labelled** · size · deps summary
  (`needs: eclipse` / `missing: eclipse` in orange/red) ·
  autostart dot+word when on.
* Own description line (author text, 2-line clamp) — state moves to a
  **status pill** (dot + word, resolved colours per §1 P0-3 tokens):
  Idle grey, Running green, Finished white, Stopped orange-dim,
  Error red. JAR/DEX pill reads “Loaded” (libraries don't run).
* Error: pill + first line of message, clamped; full text in detail.
* Remove (×) stays but becomes a real 48dp icon button with ripple and
  `contentDescription="Remove <name>"`; a **⋯ overflow** (48dp) opens the
  same action menu as long-press (below). Card tap → detail.
* Radius aligns with other top-level cards (24dp/`nexus_bg_card_click`
  ripple instead of today's 16dp `nexus_bg_card_sm`, §2-15).

**Detail dialog** (Java-built like Link's, `NexusUi` helpers §2-18;
host-context overlay window, scrollable — applying P0-4's lesson):

* Header: name, version, type tile, status pill.
* Meta grid: id (for `nexus.modules.import()`), filename, size,
  autostart (toggle, §7.3 M2), dependencies (each marked ✓ present /
  ✗ missing — presence resolved against the current module list).
* Body by type: Lua → nothing extra (description + actions); JAR/DEX →
  **exports list** from `executor.jarSpec(id)` (method signatures,
  copyable); Lua → **View source** (`executor.luaSource(id)`, monospace
  scrollable, size-capped display with honest truncation).
* Error section when in ERROR: full message, Copy button.
* Actions row (contextual): **Run** (Lua, not running; also “Retry” from
  ERROR), **Stop** (Lua, running), **Copy id**, **Remove…** (existing
  confirm, relabelled from stock OK to “Remove”). JAR/DEX show “Library —
  import from Lua” instead of Run/Stop.
* Long-press on a card opens the same actions as a list dialog
  (Run/Stop · Autostart toggle · Details · Copy id · Remove…) — one
  action implementation, two entry points.

**Add menu** (FAB tap → small menu instead of jumping straight to SAF):

* “Add from device…” (today's SAF picker, unchanged),
* “Add from path…” (text-field dialog → `LuaModules.install(ctx, executor,
  path)` — already host-side, zero new engine surface; inline error on
  “cannot read …”),
* phase 3: share/open-with intent into the existing `ModulePicker`
  proxy (needs a `manifest.py` intent-filter anchor — its own spike).

**Header summary** above the list: “N modules · M running” (+ red
“E errors” when E>0), and three distinct empty states: *none yet*
(icon + text + inline **Add module** button, not just FAB lore),
*no matches* (search), *engine failed* (failure text, red dot, **Retry**
button that clears the cached `NexusHost.failure` and re-runs
`ensureExecutor`).

### 7.3 Phases

**M1 — card & list fundamentals (no engine changes).** Fix P0-1 first
(backlog #1). Card v2 layout + icons/strings/pinned ids; status pill with
`colorValue` resolution; type/version/deps in meta (all already in
`ModuleInfo`); remove-button target/ripple/name; summary header.
Scroll preservation: incremental bind in `ModuleCards` (keyed by module
path — update text/state in place, add/remove only diffs) *or*, as the
cheap step 1, save/restore the parent `ScrollView` scrollY around
`draw()`'s rebuild. New card subview ids: prefer **name lookups from
Java** (`NexusHost.resourceId(...)`, the LinkDialog pattern) over
extending `RENDER_IDS` — `modules.py` hard-caps the render delegate at
`.registers 18`, so growing the arg list means touching that assert,
`test_invoke_arity`, and every `_ids()` fixture for zero user benefit.
Pinned ids are still added to `nexus_ids.json` for the views themselves.
Tests: card XML structure (icon/titles/pill ids, 48dp remove),
`moduleDesc`/`statusColor` no longer conflated (state ≠ description),
meta always carries type+version-when-set.

**M2 — detail view + per-module actions + engine prerequisites.**
Host: `ModuleDetail` dialog in `NexusHost` (or a `ModuleCards` sibling),
wired from card tap and long-press; actions call existing
`executor.run/stop/jarSpec/luaSource` — no engine change for those.
Two engine additions to `NexusExecutor` (registry dexexec implements;
host+registry ship together so the API pair moves in lockstep):
`setAutostart(id, boolean)` and `replace(id, Uri)` (stop → remove →
register new copy, preserving the user's autostart choice + custom
metadata, then `recheckDependents`). Persistence: `ModuleStore` gains a
7th field for the *user's* autostart choice — careful with the current
`split("\\|", 6)` and the legacy 5-field compatibility path (extend the
same “fewer fields = older shape” logic; absent field ⇒ follow
manifest/default, which for Lua today means `true`). Re-picking an
installed module now prompts “already installed — Replace?” instead of
the silent no-op.
Tests: store migration fixtures (5/6/7-field lines), registry
replace/autostart unit tests in `test_modules_engine.py` style, detail
dialog structural asserts, action-by-type/state matrix (JAR never
offered Run).

**M3 — add-flow v2.** FAB menu (device/path), import progress row
(honest indeterminate state while `importUri`'s thread copies; success
toast via `NexusToast.OK` — its first real use — “Added <name>” /
“Updated <name>”), fixed rejection wording (“.lua, .jar or .dex”),
replace prompt from M2. Share intent as a separate spike (manifest
anchor risk).

**M4 — organisation at scale.** Search field (name/id/description,
`NexusEditText` styling) + filter chips (All · Lua · Libraries ·
Errors) + grouping/sort (Errors → Running → Idle → Libraries, then
name; or plain import order toggle). State kept in `NexusHost` statics
and applied *after* the incremental bind from M1, so filtering doesn't
fight scroll restoration. Only worth building once a user has dozens of
modules — but it's nearly free after M1's keyed bind exists.

Explicitly **not** in this plan: per-module permission ACLs (caps are
per-*script* by design in `PermRules`; a module's own calls go through
the same gate — showing “what this module may call” would need new
telemetry, not just UI), cloud/URL installs (supply-chain + prompt
design of their own), and resurrecting the deleted global
Run-all/Stop-all rows.

Effort (rough): M1 2–3d, M2 4–6d (incl. store migration + registry
semantics), M3 2d, M4 1–2d. M1 is prerequisite to nothing else pending
except the Debug tab's list patterns (§5.6 reuses the same card idioms).

---

## 8. Plan: motion, system colour (Material You), light/dark

Today Nexus is **always dark, always brand orange, and barely animated**:

* One dark token set (`nexus_colors.xml`); `layout.STYLES_NEW` pins
  window/background/status/navigation colours to it; no `values-night`,
  `values-v31` or `drawable-night` anywhere in Nexus resources (and GG
  101.4 ships none either — checked in `gg1014_src/`). GG's activities
  declare `configChanges=…|uiMode|…`, so a system day/night flip reaches
  the process without recreation — resources just have nothing to resolve
  differently.
* Accent is fixed `#FF7A00` as tokens *and* as literals in Java/smali
  (§2-13); zero `@android:color/system_*` references in Nexus resources.
* Animation inventory is four hardcoded spots: navbar label alpha
  (`smali.py` `_state_on`, 150ms `DecelerateInterpolator`), incoming-panel
  fade (`nexusFadeIn`, 150ms), power-glow alpha (300ms, on the dead
  `nexus_power_glow` view, §2-17), and `NexusToast` (200ms in / 150ms out).
  Dialogs use whatever the platform default is, pill buttons explicitly
  null out `stateListAnimator`, and **nothing reads the system animator
  duration scale** — a user with animations off (developer options /
  accessibility) still gets every fade at full length.

### 8.1 Principles

* Follow the system by default (night follows `uiMode`; accent follows
  Material You on API 31+), brand orange remains the pre-31 and float
  fallback. No new dependencies: everything here is platform resources +
  framework APIs (the host compiles against `android.jar` only — no
  AndroidX/Material library can be assumed in GG's single dex).
* Motion is alpha/translation/scale only (GPU-cheap), durations from one
  table, and **the system animator scale is law**: `0` = instant
  everywhere, including infinite pulses (which simply don't run).
* Non-goals: no runtime manual theme toggle in v1 (§8.6), no animating
  GG-owned internals (float progress, keyboard keys — phase-2 spikes),
  no elevation/shadow language (flat-UI tests stay).

### 8.2 Prerequisite: tokenise the literals (blocks everything below)

Light tokens and dynamic accent only work if surfaces *read tokens*.
The known literal-pins (§2-13, backlog #1/#12): smali nav/power icon
filters (`0xff1a1a1c`, `0xffa8a8b0`, `0xffffe3cc`), settings highlight
(`0x33ff7a00`), Java fallback hexes (several disagreeing with their
tokens), Link status reds/greens, and ripple literals
(`#26FFFFFF`/`#33FFFFFF`/`#33000000`). Convert ripples to a
`nexus_ripple` colour token (referenced as `android:color="@color/…"`,
overridden in `values-night`), resolve smali colours via
`Resources.getColor` by pinned id (smali already fetches drawables this
way in `DIALOG_SURFACE`), and make every Java fallback equal its token.
GG-side hardcoded colours are a small, enumerable set in 101.4 (6 layout
files; the background ones already map to tokens in
`transform_gg_surface`), with the service-dialog tab counters
(`#ffffffff` text) the main light-theme straggler to sweep.

### 8.3 Light theme (“white theme”) — token restructure

`values/nexus_colors.xml` becomes the **light** palette;
`values-night/nexus_colors.xml` holds today's dark palette verbatim.
Every existing `@color/nexus_*` reference then adapts with zero layout
changes. Float tokens (`nexus_float_*`, readout, shadow) are defined
*only in base values* with their dark values and **not** overridden at
night — the float sits over games, so it stays dark in both modes by
design; its ring gets its own pinned token `nexus_float_accent` (brand
orange, §8.4) so dynamic accent can't wash it out.

Candidate light tokens (contrasts computed, WCAG):

| Token | Light | Key pairs (computed) |
|---|---|---|
| `nexus_bg` | `#F5F5F7` | text 16.4:1 |
| `nexus_surface` | `#FFFFFF` | text2 6.5:1, ok/bad below |
| `nexus_surface_high` (dialogs) | `#ECECF1` | text2 5.5:1 |
| `nexus_surface_alt` | `#DDE0E6` | disabled text2 4.9:1 |
| `nexus_divider` | `#D4D6DD` | — |
| `nexus_text` | `#17171A` | on orange 6.9:1 |
| `nexus_text2` | `#5C5E66` | on surface 6.5:1 |
| `nexus_on_container` | `#8A4A00` | on surface 6.9:1 (dark mode's `#FFE3CC` would vanish on white) |
| `nexus_orange` (fill) | `#FF7A00` (unchanged) | dark text 6.7:1; **as icon/text on white only 2.6:1** → see text-accent split below |
| `nexus_ok` / `nexus_bad` | `#1E7B34` / `#C62828` | 5.3:1 / 5.6:1 on surface (today's pastels wash out on white) |

Two light-specific splits: (1) orange used as *text/icon tint on light
surfaces* (env icons, small action labels, `nexus_orange_dim`) needs a
darker step — `#C75B00` reaches ~4.3:1 on white, `#B45309` 5.0:1 — so
light `nexus_orange_dim` becomes the text-safe step while the fill stays
`#FF7A00` with dark text (P0-3's unified pairing). (2) The power-card
gradient (`nexus_ring_on`/`nexus_power_highlight`) goes light-bright
(`#FF8A1E`→`#F56E00`, dark text 7.6/6.1:1) instead of today's browns.
`nexus_scrim` stays `#C0000000` in both modes.

System bars are handled **in code, not styles**: GG ships no
`values-night/styles.xml`, and duplicating its whole `FixTheme` per
qualifier would drift every release. `NexusHost.boot` (already per-resume)
applies resolved `nexus_bg` to status/navigation colours and sets/clears
`WINDOW_FLAG_LIGHT_STATUS_BAR|LIGHT_NAVIGATION_BAR` from the current
`uiMode` night mask. Dialogs inherit the activity bars. Known gap to
verify on device: flipping system night *while Nexus is open* — GG
activities swallow `uiMode` via `configChanges`, so nothing re-runs;
home repaints on next resume via `boot`, already-inflated GG dialogs
stay stale until reopened (acceptable, document it).

### 8.4 Material You (dynamic colour, API 31+)

Verified against the shipped `tools/android-34.jar`: `R.color` carries
`system_accent1_0…1000`, `system_accent2_*`, `system_accent3_*`,
`system_neutral1/2_*`, `system_error*`. Implementation is pure resource
overrides — new files `resources/res/values-v31/nexus_colors.xml`
(light) and `values-night-v31/nexus_colors.xml` (dark) overriding **only
accent tokens** (everything else falls through to §8.3):

| Token | v31 (light) | v31-night (dark) |
|---|---|---|
| `nexus_orange` | M3 light-primary step of `system_accent1` | M3 dark-primary step |
| `nexus_on_orange` | its paired on-primary step | its paired step |
| `nexus_orange_dim` | one step darker than light primary | one step lighter than dark primary |
| `nexus_on_container` | accent1 container-content step | paired step |
| `nexus_indicator`, rings/gradient | — phase 2 | — phase 2 |

**Pair integrity is the whole game:** never mix steps across families —
on-accent must be the M3-specified partner of the chosen primary step,
because arbitrary accent1 steps (pale yellow-green seeds) fail contrast
with white or black text alike. Exact step names are task T1: confirm
against the API-34 framework mapping, then lock them in the two files
with the pairing asserted by test (both files define exactly the same
token set). Semantic `nexus_ok/bad` and the scrim never follow the
wallpaper; `nexus_float_accent` (§8.3) pins the float ring to brand
orange. Pre-31 devices see no change at all (qualifier ignored — but
verify `aapt2` builds the v31 references cleanly with GG's compileSdk 34
framework, the one build risk in this section).

Runtime “System accent vs Brand” toggle: **not in v1** — resource
qualifiers aren't runtime-switchable, and a Java-only toggle would leave
GG surfaces on wallpaper colour while Nexus surfaces showed brand.
Revisit only with the §8.6 manual-theme work.

### 8.5 Animation

Create `NexusAnim` (host `modules` package, used by `NexusHost`,
`NexusToast`, Link/Debug dialogs):

* `scale()`: reads `Settings.Global.ANIMATOR_DURATION_SCALE` (fallback 1)
  via the app context, refreshed on `boot`; `0` ⇒ every helper is instant.
  Effective duration = table value × scale, rounded, capped at 600ms so
  a 10× developer setting doesn't make dialogs unusable.
* Table: micro 80ms (press/ripple-adjacent), short 150ms (tab/panel),
  medium 220ms (dialog enter, power crossfade), exit 150ms. Enter easing
  `PathInterpolator(0.2, 0, 0, 1)` (emphasized), exit `Decelerate`→ use
  accelerate-out consistently; toast keeps its current feel, re-timed
  through the table.
* Generation guards: every animated hide/show captures a token; stale
  end-actions (the incoming panel's fade-end, label-gone) no-op if the
  desired state changed meanwhile — this is what makes tab-spam safe.

Targets, in dependency order:

1. **Tabs + panels (the visible win).** Move pill/label/icon painting
   out of smali (`_state_on/_state_off`) into `NexusHost.applyTabState`
   called from a new `r` delegate alongside the existing
   `nexusApplyTab` — smali keeps panel visibility; Java gets
   `ValueAnimator`s: pill padding 10dp↔16dp animated, icon tint via
   `ArgbEvaluator` colour-filter crossfade, label fade in/out sequenced
   (outgoing label goes `gone` only at fade end, generation-guarded).
   Panel switch: incoming fade + 8dp rise (180ms emphasized) via
   `NexusAnim`, replacing `nexusFadeIn`'s smali block; outgoing stays
   instant (siblings in one column can't crossfade heights). The Debug
   tab (§5.6) inherits this for free.
2. **Power card.** `TransitionDrawable(ring_off→ring_on)` 250ms +
   icon-tint `ArgbEvaluator` (`nexus_text2 ↔ nexus_on_container`);
   replaces instant swaps and the dead glow animation can be deleted
   with its view (§2-17).
3. **Dialogs.** `res/anim/nexus_dialog_in.xml` / `_out.xml`
   (fade + scale 0.96→1, pivot centre) referenced from `NexusDialog`
   via `android:windowEnterAnimation/windowExitAnimation` — GG dialogs
   (funnelled through the theme) and Nexus dialogs animate identically;
   verify over-game overlay windows still animate.
4. **Press states.** `res/animator/nexus_press.xml` (scale 0.96, 120ms,
   state_pressed) on the FAB and float speed buttons only. Wide pill
   buttons keep `@null` stateListAnimator + ripple (scaling a full-width
   pill reads as a glitch).
5. **Lists & micro-feedback.** New-module card gets a one-time
   fade/rise (and the failure/success toast uses `NexusAnim`); Link
   feedback text fades out instead of vanishing; permissions' chosen
   check pops (scale 0.8→1). Card-enter stagger only on first draw /
   after import, never on routine re-renders (needs §7 M1's incremental
   bind so animations don't replay on every state change).

Explicitly out: GG float scan animations, keyboard key transitions
(GG-owned classes; the pressed-only selector is deliberate §1 P1-9), and
any layout-property animation beyond the navbar pill's padding.

Tests: pure-Java duration/scale math extracted so it compiles and runs
in the existing engine-test harness style (scale 0 ⇒ 0, cap enforced);
structural asserts (no direct `setDuration(150)` literals left outside
`NexusAnim` in host Java; `NexusDialog` carries both window animations;
smali no longer contains `_state_on` alpha blocks once migrated).
Device matrix: animator scale 0 / 0.5× / 1× / 1.5×, tab-spam, dialog
open-over-game, toast stacking (with P0-5's single-toast fix).

### 8.6 Manual theme override (phase 2, spike-gated)

A Settings row *System / Dark / Light* would need uiMode overriding per
context: `createConfigurationContext` for Nexus-built dialogs is easy;
GG's own activity/dialogs resolve resources from the activity config, so
a real override means patching `r` to `updateConfiguration` at boot plus
handling `onConfigurationChanged` (GG swallows `uiMode`, so our delegate
must repaint home + system bars itself). Doable, but it's the riskiest
item here for the least demand — v1 ships auto-follow (§8.3/§8.4) and
this becomes a spike only if users ask.

### 8.7 Phasing & effort

| Phase | Work | Effort |
|---|---|---|
| A1 | Tokenise literals (§8.2; overlaps backlog #1/#12) | 1–2d |
| A2 | Light palette restructure + system-bar code (§8.3) | 2–3d |
| A3 | Material You overrides + pair verification on device (§8.4) | 1–2d |
| A4 | `NexusAnim` + dialog animations + toast/feedback (§8.5.3–5) | 1–2d |
| A5 | Tab/power animation migration to Java (§8.5.1–2) | 3–4d |
| A6 | Manual override spike (§8.6) | 1d spike, 2–3d if pursued |

A2/A3 share the token files and land together or not at all; A4 is
independent and can precede them (it makes the current dark UI feel
finished while palettes are in flight). Design-system tests must learn
the new files: skip `values*/nexus_colors.xml` in the literal-colour
scan by filename pattern, allow `@android:color/` references in
`values-v31*`, and assert light/dark/v31 token sets stay in parity.

---

## 9. Plan: x86_64 disassembler, and label-left/value-right settings rows

### 9.1 How GG's disassembler works (from the 101.4 tree)

It is **pure Java — 78,794 lines of smali in one class**, no native code:

* `android/ext/m.smali` — the mega-decoder. `m.g([I, J, I, StringBuilder)`
  (the ~26k-line method at 49956) is the **ARM64** disassembler:
  scratch `int[8]` from `m.d()`, address, mode int, output builder.
  `m.e(...)` (~48k lines) is the combined ARM/Thumb engine behind the
  assembler path; `m.k(...)` wraps it for text→bytes assembly.
* `android/ext/n.smali` — the ARM/Thumb decoder state machine
  (`n$d` state), entered via `n.o` (ARM) and `n.q` (Thumb), each
  returning one instruction string for an (address, opcode) pair.
* Lua surface (`Script$disasm.b3`): `gg.disasm(type, address, opcode)`
  with `gg.ASM_ARM=4` → `n.o`, `gg.ASM_THUMB=5` → `n.q`,
  `gg.ASM_ARM64=6` → `m.g`. Note the opcode arrives as a **32-bit int** —
  fine for fixed-width ARM, fatal for variable-length x86 (see §9.2).
* UI surfaces: the **HexConverter** (“value format”) dialog reads its
  arch spinner (`SystemSpinnerType.getSelected()`) and shows the current
  value disassembled (mode branch → `m.g` for ARM64, `n` methods for
  ARM/Thumb), and assembles typed text back via `m.k`; the memory-item
  context menu’s Disassemble and the memory editor (`n1`) both call
  `m.g` directly (ARM64-only paths today).

### 9.2 x86_64 disassembler plan

**Decision: Capstone (BSD-licensed) via NDK, not a Java decoder port.**
x86-64 is variable-length with prefixes/REX/ModRM/SIB/VEX — writing a
correct decoder from scratch is the 26k-line `m.g` problem squared, and
the world already maintains this decoder. GG’s own ARM engines prove
the *shape* to mirror (one-instruction-in, string-out), not a codebase
to extend.

* **Engine:** Capstone single-file amalgamation (`capstone.c/.h`,
  generated once upstream) vendored under `native/capstone/` with its
  BSD licence, built by extending `build-native.sh`: NDK clang
  (`aarch64-linux-android34-clang`, 16 KB-aligned for modern Android)
  → `libnexusdis.so` for `arm64-v8a` first (the supported APK’s arch;
  usable from Lua/UI on any bytes regardless of host arch), `x86_64`
  added when/if an emulator profile exists. Pin the Capstone release
  + hash; `--check` compiles and smoke-runs a known encoding
  (`48 89 d8` → `mov rax, rbx`).
* **Bridge:** `org.vekendian.nexus.disasm.X86Disasm` in the host —
  `System.loadLibrary("nexusdis")` guarded (failure ⇒ every surface
  reports “x86_64 disassembler unavailable”, mirroring `WatchHost`’s
  `engine-unavailable` honesty); JNI `nativeDisasm(byte[] code,
  long address) -> String` returning the first instruction only.
  Packaging follows the plan-§5.2 spike answers (tree `lib/<abi>/`
  under `extractNativeLibs=false` needs the load-from-APK alignment
  checks; fallback is extract-to-`filesDir` + `System.load(path)` —
  reuse whichever the pwatch spike proves).
* **Lua:** patch `Script$disasm.b3` with a type-7 branch
  (`gg.ASM_X86_64 = 7`, registered in `Script.B3` beside the other ASM
  constants): arg3 may be an **integer** (first 4 bytes, LE — matches
  HexConverter/editor values) or a **hex string** of up to 15 bytes
  (the real fix for the 32-bit ceiling). Document both; the integer
  form is the subset, the string form is the API.
* **UI tiers:** T1 Lua only (above). T2 HexConverter: add an
  “x86_64” arch-spinner entry (its items come from GG string
  resources — patch the selection branch to route mode→`X86Disasm`
  on the current value’s 4 bytes; assembler direction stays
  ARM-only and the dialog says so for x86). T3 ItemContextMenu
  Disassemble: read 15 bytes at the item address via GG’s own memory
  read and decode one instruction. T4 memory-editor listing
  (`n1`) is **out of scope**: its rows are fixed-size values, and a
  variable-length listing is a new adapter mode, not a decoder swap.
* **Synergy:** the Debug tab (§5.6) can later symbolise pwatch
  backtraces through the same bridge — one JNI surface, two features.
* Effort: vendor+build 1d, JNI bridge 1d, Lua patch 1d, HexConverter
  1–2d, ItemContextMenu 1d, parity tests vs `capstone` CLI on the
  device matrix 1d.

### 9.3 Settings rows: label left, value right (floating interface)

**Findings that constrain the design** (from `ConfigListAdapter` +
`service_config.xml` in the 101.4 tree):

* Rows are single `TextView`s in one inflated `LinearLayout`;
  `l(Z)` collects visible children into the adapter array, localises
  each TextView’s text (`b2.g`), then calls `p(TextView)` — which
  applies **GG’s own runtime icons to 10 rows** (autopause→pause,
  history_limit→history, icons_size→tooltip_edit,
  saved_list_updates→content_save, speeds→speedometer,
  time_jump→fast_forward, unrandomizer→dice,
  use_small_list_items→list_bulleted, help→help_circle,
  screenshot→cellphone_screenshot) via `Tools.c` compound drawables.
  Our layout `drawableStart` icons cover the other ~49 rows; for
  these 10, GG’s posted `Tools$s` runnable replaces the compound
  drawable — acceptable (GG’s glyphs), but the plan must not fight it.
* Dispatch is by **view id** (`onItemClick` → `Config.b(id)`), and
  `getView` returns the collected children by position. Any wrapper
  must therefore keep child order 1:1 and carry the row id itself.
* Rows today show **no values at all** (except the orange tint for
  “on” toggles); values live only inside the per-item edit dialogs
  (`Config$p` descriptors carry the prefs keys + formatters).

**Plan (layout + one hook, no per-row smali):**

1. **Layout:** each row `TextView` becomes
   `LinearLayout(horizontal, id=rowId, gravity=center_vertical,
   paddingLeft=20dp)` containing the original `TextView` (label,
   weight 1, keeps its `drawableStart` icon from the icon pass) and a
   new value `TextView` (no id, `gravity=end`, `nexus_text2`, 13sp).
   Separators unchanged; `config_icon` special row keeps its shape
   plus the value slot under the example icon only if trivial.
2. **`l()` descent patch (one anchor):** the `instanceof TextView`
   check in the collection loop must descend into wrapper child 0 so
   localisation (`b2.g`) and `p()` (GG icons/tint) keep applying to
   the label. This is the only smali change; everything else is XML.
3. **Population (Java):** add a `nexusSettingsShown` delegate call
   from `MainService$h.onTabChanged` when index 0 (settings) is
   shown — the same hook shape as `nexusDebugTab` — passing the
   `TabHost`/service so `NexusHost.populateSettingsValues` can walk
   `config_page` wrappers and fill value views from a per-row
   formatter table: booleans → On/Off, ints/floats plain, enums via
   the same string arrays the edit dialogs use, paths/su strings
   middle-ellipsis, speeds list joined. Source of truth per row is
   `Config.b(id)`’s descriptor (`Config$p`) read reflectively, with
   direct `Tools.M0()` prefs keys as the fallback where a descriptor
   exposes no formatter — enumerate both during implementation spike.
   Nexus’s own rows participate: Permissions shows its default
   summary (or blank), Link Server shows On/Off from `LinkHost`.
4. **Refresh points:** settings-tab show (hook above) covers dialog
   edits (you return to the tab → values re-read); the tint highlight
   from `x()` keeps working because it paints the row id’s view,
   now the wrapper.
5. **Tests:** transform tests (wrapper structure, id/order preserved,
   separator untouched), `l()`-patch anchor tests, Java formatter
   unit tests for the pure formatting functions; device matrix:
   toggle a bool → value flips On/Off on return, edit speeds →
   list updates, GG-icon rows still show GG glyphs, in-app language
   switch still localises labels, every row still opens its dialog.
* Effort: layout transform 1d, `l()` patch 0.5d, populate Java +
  formatters 2–3d, tests/device 1–2d. Main risks: `b2.g` localisation
  regressions if the descent patch mis-fires (mitigated by keeping
  the TextView path byte-identical for non-wrapper children), and
  `Config$p` reflection brittleness across GG releases (anchored by
  preflight like everything else).

---

## 10. Plan: parallel search (GG is single-threaded — new instance of what?)

### 10.1 How a GG search actually flows today

`gg.searchNumber(...)` (`Script$searchNumber.c3`) parses its arguments
and calls `android/ext/i2.n(...)` → `i2.o(...)`, which parses the
search-text expression (the `123;456::15` group syntax) and dispatches
to the type-specific executors (`i2.k/m/...`). The memory work itself
happens in GG's **native daemon**: a separate root process
(`android-daemon`, strings-verified) shipped as per-ABI ELFs in
`res/raw/ydw0/1/2/5/7/8` (x86, x86_64, AArch64, ARM) and extracted at
runtime. `BusyApiFunction` subclasses park the calling Lua thread
until `MainService` delivers the completion — and delivery goes to
**`MainService.b`, the single “current script” slot**. Nexus Link
already lives inside these constraints: one agent run at a time,
interrupting the previous (see `LinkLua`).

Three singleton layers, in order:

1. **Lua**: each `Script` gets its own `Globals`, so two Scripts *can*
   run Lua concurrently — this layer is not the blocker.
2. **Completion routing**: `MainService.b` holds exactly one current
   script. A second concurrent `searchNumber` overwrites the slot;
   the first script’s completion is delivered to the wrong script
   (or lost) and its thread parks forever. There is no request
   correlation id in the Lua→Java→daemon path to route by.
3. **Daemon**: one daemon process per GG install, one search at a
   time conceptually — its results store is the single source
   `gg.getResults*` reads. Even with perfect routing, two searches
   would serialise inside the daemon (its internal scan may itself
   be multi-core — unknown and unchangeable, closed binary).

### 10.2 Options evaluated

| Option | What “new instance” means | Verdict |
|---|---|---|
| **A. Concurrent Scripts in one process** | Second `Script`+Globals via patched `MainService.b` → per-script queue | **Not worth it:** routing patch is deep smali surgery on the completion path, and the daemon serialises anyway — gain is only Lua-side preparation overlap |
| **B. Second GG/Nexus process** (different package) | Two installs, two Links, coordinator splits chunks between them | **Primary for concurrent searches — user-verified:** two or more GG instances can attach to the same target process simultaneously (tested on device). Each process has its own daemon, Globals, Link and results store, so two daemons genuinely scan in parallel; the remaining spikes are fleet packaging and write-conflict policy (below), not coexistence |
| **C. Nexus-native parallel scanner sidecar** | New root-launched native worker (the §5 pwatch delivery mechanism) with its own thread pool reading `/proc/<pid>/mem` | **Complementary (single-search sharding):** sidesteps all three singleton layers — it never touches GG’s daemon, Lua state, or results store for the scan itself; results re-enter GG through one ordinary `gg.loadResults` call at the end. The only option that speeds up *one* search; B (below) parallelises *across* searches with zero new native code |
| **D. Shard one search across Link jobs** | Sequential sub-searches via `gg.setRanges` in one chunk | No true parallelism (daemon serialises, plus restart cost per shard); useful only for progress/cancel granularity — already possible today, not a feature |

### 10.3 Recommended design: instance fleet (B) + scanner sharding (C)

**Track 1 — instance fleet (primary, no new native code).** User-tested
fact: two or more GG instances attach to the same target simultaneously,
each with its own daemon — so N instances scan in parallel today, with
GG’s own engines and semantics. What’s missing is packaging and
coordination, both cheap:

* **Worker builds:** the only difference between primary and worker
  APKs is the manifest `package` (applicationId) and label — Nexus class
  names are applicationId-independent, and the patcher already rewrites
  the randomized GG package. Parameterise `PKG_NEW`/label in
  `manifest.py` via profile or a `--package/--label` apply flag:
  `org.vekendian.nexus` (primary), `org.vekendian.nexusw2`,
  `org.vekendian.nexusw3`… (workers), all signed with the same key.
  Each install has its own sandbox, `LinkStore` (port/token), module
  storage and Link dialog.
* **Attach:** each instance attaches via its own UI once (there is no
  Lua attach API); verify attach persistence across restarts per
  instance in the spike, and document the one-time tap-through in the
  fleet setup prompt. Daemon coexistence is user-verified; still
  record socket names (`/proc/net/unix` with 2 instances up) for the
  >2 scaling question.
* **Coordinator:** lives in the MCP client (`nexus_mcp.py`), not on
  device — a fleet registry (`NEXUS_INSTANCES_FILE`: named
  `{url, token}` entries, written by the installer per worker) plus an
  optional `instance` argument on the **existing** tools
  (`nexus_run`, `nexus_run_file`, `nexus_health`, …) routing each call
  to the chosen worker’s Link. **No new Lua `nexus.*` surface and no
  new Link endpoints for parallel search** (explicit constraint): all
  worker work is plain `gg.*` chunks over the existing `/v1/run`
  (`gg.setRanges(subset)`, `gg.searchNumber(...)`, paged
  `gg.getResults`), so the agent itself does the sharding by issuing
  concurrent `nexus_run` calls per instance — optionally, a single
  convenience fan-out tool may be added later, but nothing depends on
  it. Results merge client-side (dedupe/sort) and load into the
  primary via one `gg.loadResults` chunk for refinement.
* **Write policy (hard rule, documented in /v1/rules + usage prompt):**
  exactly one instance — the primary — may write/freeze; workers are
  search-only. Two daemons writing one target is the undefined case
  the fleet must never create.

**Track 2 — scanner sharding (C, for single-search latency).**

* **Worker:** extend the §5 sidecar binary (same root-launch spikes
  S1–S3 gate it) with a `--scan` mode, or a sibling `nexus-scan`
  binary from `build-native.sh`: pthread pool sized to online cores,
  ranges read from `/proc/<pid>/maps` by the worker itself or handed
  down by the coordinator, each thread scans assigned page-aligned
  shards via `pread`/`process_vm_readv` on `/proc/<pid>/mem`,
  emitting JSON-line batches (`{"type":"hit","addr":N,"value":...}`,
  `{"type":"progress",...}`, `{"type":"done","hits":N}`). SIGTERM =
  cancel (same protocol family as pwatch).
* **Query subset v1 (honest subset, documented):** exact numeric
  search for the `gg.TYPE_*` family with sign EQUAL, plus
  memoryFrom/memoryTo limits and XOR-encode — the 80% case. Fuzzy
  (needs previous-value snapshots), group expressions (`;`/`::`),
  and string searches are explicitly v2, reusing GG itself for
  refinement after the parallel pass (load hits via `loadResults`,
  then the user/agent refines in GG as today).
* **Coordinator:** `ScanHost` beside `WatchHost` in the host:
  resolves target pid/ranges (one `gg.getRangesList` call through
  the existing busy-gate at job start, or maps from the worker),
  shards by range size, launches the worker, streams results into a
  bounded ring, offers an optional **verify pass** (single-threaded
  re-read of hits to drop torn-snapshot false positives before
  `loadResults`), and owns cancel/progress state.
* **Surfaces (no new API):** no Lua `nexus.scan.*`, no `/v1/scan*`
  endpoint. The scanner is driven only from the Debug tab (§5.6
  scans section, same idiom as watches); results enter GG via a
  generated `gg.loadResults({...})` chunk through the existing
  `Script.lua` seam, landing in GG’s own Search tab for refinement
  exactly like fleet results.
* **Semantics to document:** hits are a torn snapshot (target keeps
  running; GG searches have the same property), read-only (no
  writes/freezes from the scanner), root required (same gate as
  pwatch — which also means *no* scanner vs a user script conflict:
  the worker is independent of the Lua thread, unlike every GG-native
  search).

### 10.4 The search dialog: Single / Parallel modes (new menu)

The dialog users actually see is GG’s `service_searcher`
(“Enter a value to search for” and its variants), owned by the
3,735-line `android/ext/Searcher` class: constructor modes `(F, E)`
select the variant (initial number search, address search, refine,
fuzzy/changed-value), rows are shown/hidden per variant, and the
positive button executes through `j2`. Parallel mode belongs *in
this dialog*, as a mode row — not as a new screen:

* **Layout (`service_searcher.xml`, via the existing searcher
  transform step so the Nexus button restyle applies):** after
  `type_row`, insert a `nexus_search_mode_row`:
  label “Mode”, two `android.fix.Button`s **Single | Parallel**
  (segmented pair, pill styling from `transform_gg_surface`), a
  workers summary `TextView` (`nexus_search_workers`, e.g.
  “3 workers attached”), and a progress `TextView`
  (`nexus_search_progress`, hidden unless running). New ids pinned
  like the other searcher rows; the row is `gone` by default.
* **Variant gating:** the row (and Parallel behaviour) exists only
  for *initial* number/address searches. Refine, fuzzy/changed and
  mask variants hide it — their results live in one daemon’s store
  by definition. Gating reads the constructor mode fields `F/E`
  reflectively from the install hook (values enumerated from the
  `j2` construction sites during implementation); default is always
  Single, reset every time the dialog opens.
* **Wiring (two anchored patches + one Java hook):**
  1. `Searcher.<init>` tail → `NexusHost.installSearchParallel(root,
     this)`: attaches toggle listeners, resolves workers (below),
     sets row visibility by variant. Parameters are read from the
     views directly (number `EditText`, sign/type spinners, limit,
     mask/offset fields) plus the ranges mask via the same getter
     `Searcher` itself uses for `MemoryRange` (discovery step —
     mirror it, don’t guess).
  2. `Searcher.onClick(DialogInterface, I)` head → if Parallel is
     selected and variant is initial-search, call
     `NexusHost.runParallelSearch(...)` and return; the stock path
     is otherwise byte-identical. Single mode is therefore
     provably untouched.
* **Fleet discovery from inside the primary:** workers’ Link
  tokens live in their private sandboxes, so the dialog cannot just
  dial siblings. Ship a tiny `FleetProvider` in every fleet APK:
  manifest adds a `signature`-level permission
  (`org.vekendian.nexus.FLEET`, same signer for the whole fleet)
  and an exported provider (`<package>.fleet`) whose `info` call
  returns `{linkOn, url, token, targetPackage}` from its own
  `LinkHost`/`LinkStore`. The primary enumerates installed
  `org.vekendian.nexus*` packages, queries each provider (failures
  simply shrink the worker list), and shows only workers whose
  Link is on **and** whose attached target matches the primary’s.
  Fallback if provider enumeration is blocked on some OEM: shared
  `fleet.json` in external storage written by the installer.
* **Execution (all plain `gg.*` over existing `/v1/run`):**
  coordinator threads (one per worker) POST chunks:
  `gg.setRanges(<all>)` once, then per assigned interval
  `gg.searchNumber(text, type, encrypted, sign, from, to, limit)`
  followed by paged `gg.getResults(1000, skip)` address lists
  (chunk returns comma-joined addresses — no new serialization).
  Intervals are page-aligned, disjoint, size-weighted splits of the
  selected ranges (coordinator reads them via `gg.getRangesList`
  on the primary). Merge → dedupe/sort → `gg.loadResults` batches
  into the primary → switch to Search tab (`MainService.U0(1)`)
  → `NexusToast` summary (“Parallel search: N hits · 3/3 workers”).
  Progress text updates per worker completion; Cancel during a run
  posts `/v1/cancel` to every worker, loads partial hits, and
  reports “(cancelled)”. Per-worker timeouts reuse the existing
  `?timeout_ms=` deadline; a dead worker degrades to partial
  results with its name in the summary — never a silent hang.
* **Refine afterwards** happens in the primary as today (single
  mode) — parallel only ever produces the initial result set.

### 10.5 Spikes & phasing (benchmark gate first)

* **S0 — benchmark the incumbent:** time a GG-daemon search over a
  ~500 MB range on device (Link `nexus_run` with `gg.searchNumber`
  timing) vs a trivial single-thread `/proc/pid/mem` scan from a
  shell tool. If the daemon already saturates all cores, parallel
  scan gains only concurrency/overlap, and the honest deliverable
  shrinks to “more concurrent agent jobs” (option A’s overlap) —
  measured, not assumed.
* **S1 — sidecar correctness:** single-thread scan mode; hit set must
  equal GG’s on the same target/range/value (diff the address sets).
* **S2 — thread scaling:** shards × {1,2,4,cores}; publish the curve
  in docs so limits are honest (memory-bandwidth-bound).
* **S3 — surfaces + verify pass** as in §10.3; then Lua/Link/MCP/Debug.
* **F0 — fleet spike (cheap, do first):** build one worker package
  (one-line manifest change by hand is enough for the spike), install
  alongside the primary, attach both to one target, confirm from
  `/proc/net/unix` + memory maps that two daemons coexist, run the
  same search on both Links concurrently, and diff timing vs
  sequential + vs S0. Also verify attach persistence per instance
  across restarts. (Coexistence itself is user-verified; this phase
  measures it and checks the scaling limits.)
* **F1 — fleet packaging + coordinator:** `--package/--label`
  patcher parameters, installer `--workers N` (builds/installs the
  worker APKs’ configs + fleet file), and MCP multi-instance
  routing on the existing tools (no new Lua/Link API). The §10.4
  dialog is F2, after F1 proves the fleet. No device-native code.
* S1–S3 (scanner) proceed only if F0 shows single-search latency is
  the remaining pain worth a native engine.

Effort: F0 ½d (device), F1 2–3d, sidecar scanner (Track 2) 3–5d,
coordinator+surfaces 3–4d, correctness/perf matrix 2d. Track 2 shares
the §5.2 root/exec spikes — if those fail, Track 1 (fleet) is
unaffected and remains the parallel-search answer.

---

## 11. Backlog (ordered)

| # | Item | Sev | Files | Test to add |
|---|---|---|---|---|
| 1 | P0-1 colour-id bugs (×2) + fix asserting test | P0 | `NexusToast.java`, `NexusHost.java`, `test_modules_ui.py` | source scan: no `setTextColor(resourceId…)` |
| 2 | P0-3 on-orange = `nexus_on_orange` everywhere | P0 | `nexus_btn_text.xml`, `NexusHost.java`, `nexus_styles.xml` | selector values + contrast ≥4.5 for enabled pairings |
| 3 | P0-2 Turn-off quiet pill | P0 | `LinkDialog.java` | assert `styleQuiet` doesn't reference `nexus_bg_button` |
| 4 | P0-4 scrollable Server/Permissions dialogs | P0 | `LinkDialog.java`, `NexusHost.java` | structural: root contains ScrollView |
| 5 | P0-5 toast touchable-or-remove-gesture + single-toast | P0 | `NexusToast.java`, Link dialogs | no `FLAG_NOT_TOUCHABLE`+listener combo; no stock Toast in link pkg |
| 6 | §4 `gg_tree` fixture + skip logic; extend design scans (layout.py, Java, smali literals) | P1 | `tests/conftest.py` (new), `test_design_system.py` | suite green off-device (`GG_TREE` absent ⇒ skips, 0 failures) |
| 7 | `NexusUi` helper extraction (§2-18) | P1 | new host class; 3 dialogs | existing link/host tests stay green |
| 8 | P1-6/7/8 feedback, 48dp targets, a11y names (SAF toggle text/desc, tab descs, remove desc, decorative icons) | P1 | layouts, `layout.py`, card xml | scan: clickable ⇒ desc or text; min target sizes |
| 9 | P1-9 selector fixes (primary disabled, choice order/text) | P1 | 3 drawables | XML assertions |
| 10 | Link L1 (§6.2): rotate button, copy address, deadline+cancel, host check, pool | P1 | `Link*`, `nexus_mcp.py`, docs | `test_link.py`/`test_mcp.py` via FakeLink |
| 11 | pwatch spikes S1–S5 (§5.2) | gate | device only | recorded go/no-go + logcat evidence |
| 12 | Hardcoded-string sweep into `nexus_strings.xml` (SafMode, EXECUTE_SAF_*) | P2 | `SafMode.java`, `layout.py`, strings | duplicate-wording test covers them |
| 13 | Dead code removal (§2-17) | P2 | `smali.py`, `nexus_ids.json`, tokens | id/week: pin audit must pass |
| 14 | Debug tab: fifth tab (bug icon) in `service_dialog` (§5.6) — D1–D5 resolved from `gg1014_src/`; 5th `N()` call + clone-loop branch + `$h` hook | P1 | `nexus/debugtab.py` (new), `layout.py`, `smali.py`, `checks.py`, `nexus_ids.json`, `DebugHost.java` | fixture tests from stock-shaped `service_dialog`; on-device tab-switch matrix |
| 15 | RTL/i18n pass (§2-12), font-scale heights (§2-20) | P2 | `layout.py`, vectors, Java | Start/End scan; no fixed text heights |
| 16 | Link L2 jobs/events/json (§6.3) → pwatch engine/API/UI (§5.3–5.7) → Link L3/L4 | P1–P2 | as §5/§6 | toy-target parity; FakeLink v2 tests |
| 17 | Modules M1: card v2, status pill, summary header, scroll-preserving bind (§7.3) | P1 | `nexus_extension_card.xml`, icons, `ModuleCards.java`, `NexusHost.java`, `nexus_ids.json` | card structure + desc/status separation tests |
| 18 | Modules M2: detail dialog + Run/Stop/autostart/replace; `setAutostart`/`replace` + store v7 migration (§7.3) | P1 | `NexusExecutor.java`, `ModuleRegistry.java`, `ModuleStore.java`, `NexusHost.java` | store migration fixtures; action-by-type matrix |
| 19 | Modules M3: FAB menu (device/path), import progress + replaced wording (§7.3) | P2 | `NexusHost.java` (picker/path), `PANEL_EXTENSIONS`/FAB | add-flow structural tests |
| 20 | Modules M4: search/filter/group for large lists (§7.3) | P2 | `NexusHost.java`, `layout.py` panel | filter logic tests |
| 21 | A1 tokenise literals (smali/Java/ripples) — prerequisite for light + dynamic (§8.2) | P1 | `smali.py`, host Java, ripple drawables | literal scans in design tests |
| 22 | A2 light palette (`values`/`values-night`) + code-side system bars (§8.3) | P1 | `nexus_colors.xml` (+night), `NexusHost.java`, design tests | contrast-pair asserts; light screenshots |
| 23 | A3 Material You `values-v31`/`values-night-v31` accent overrides (§8.4) | P2 | `values-v31*/nexus_colors.xml`, float-accent token | pair-parity test; API31+ device wallpaper check |
| 24 | A4 `NexusAnim` (system scale) + dialog window animations + toast/feedback timing (§8.5) | P1 | new `NexusAnim.java`, `nexus_styles.xml`, `res/anim/` | scale-math unit tests; structural asserts |
| 25 | A5 tab/power animation migration smali→Java (§8.5.1–2) | P2 | `smali.py`, `NexusHost.java` | tab-spam device matrix |
| 26 | A6 manual System/Dark/Light override spike (§8.6) | P2 | settings row + `r` delegate (spike) | go/no-go note |
| 27 | x86_64 disassembler: Capstone vendor + JNI bridge (§9.2) | P2 | `native/capstone/`, `build-native.sh`, `X86Disasm.java` host class | known-encoding smoke; parity vs capstone CLI |
| 28 | `gg.disasm` type 7 (`ASM_X86_64`) + hex-string form (§9.2 T1) | P2 | `Script$disasm.smali`, `Script.smali` B3, lua help | lua-bridge template tests |
| 29 | HexConverter x86_64 mode + ItemContextMenu disasm (§9.2 T2/T3) | P2 | `HexConverter.smali`, `ItemContextMenu.smali` anchors | structural anchors; device check |
| 30 | Settings label/value rows: wrapper layout + `l()` descent + populate hook (§9.3) | P1 | `layout.py` service_config, `ConfigListAdapter` l(), `NexusHost` populate | transform tests; device toggle matrix |
| 31 | Parallel search F0/S0: fleet coexistence + daemon-vs-memfd benchmark on device (§10.4) | gate | device only | recorded timings; socket names; attach persistence |
| 32 | Fleet packaging: `--package/--label` apply params + worker builds (§10.3 Track 1) | P1 | `manifest.py`, `cli.py`, profiles, installer | two-package install side by side |
| 33 | MCP fleet routing on existing tools: instances file + `instance` arg, no new Lua/Link API (§10.3 Track 1) | P1 | `nexus_mcp.py`, `install-mcp.sh` | FakeLink multi-instance tests |
| 34 | Search dialog Single/Parallel mode: mode row, variant gating, FleetProvider discovery, in-process coordinator (§10.4) | P1 | `layout.py` searcher step, `Searcher`/`Searcher.onClick` anchors, `FleetProvider`, `NexusHost` | transform tests; device two-instance matrix |
| 35 | Parallel scanner sidecar `--scan` mode: sharded pthread scan + JSON protocol (§10.3 Track 2) | P2 | `native/` (extends pwatch binary), `build-native.sh` | hit-set parity vs GG on device |
| 36 | `ScanHost` + Debug-tab scan trigger (no Lua/Link scan API; results via `gg.loadResults` chunk) (§10.3 Track 2) | P2 | new host class beside `WatchHost`, `DebugHost` | job lifecycle tests |

## Appendix — unverified (needs device or a GG tree)

* All visual claims beyond computed contrast: actual rendering of every
  screen, ripple corner behaviour (P1-9), font-scale clipping (P2-20),
  Server-dialog overflow height (P0-4 is structural — no ScrollView —
  but the exact break-point screen is a device measurement).
* GG-owned layout specifics beyond the tab bar: the decoded 101.4 tree
  (`gg1014_src/` in the workspace root, preflight PASS) resolved §5.6
  D1–D5 from stock `service_dialog.xml`/`MainService.smali`, but runtime
  rendering (float sizes, indicator at five tabs, service_config row
  chrome, keyboard focus) still needs a device. Nexus's test suite still
  hardcodes a local absolute tree path (§4) rather than
  this one — the `NEXUS_GG_TREE` fixture fix stands.
* `gg.getTargetInfo()` field set (pwatch S4) and whether any existing
  channel reaches GG's root daemon from Nexus Java (pwatch alternative
  delivery — not investigated, assumed unavailable).
* pwatch upstream sample-layout suspicion (§5.1) — needs a recorded
  perf sample to confirm either way.

---

## Execution status (2026-12-13)

Implemented and verified off-device (full suite **492 passed**, preflight +
postflight PASS and a signed APK build against the decoded GG 101.4 tree in
`gg1014_src/`; host smali regenerated via `build-engine.sh --check`):

* **§1 bugs:** P0-1 colour-id fixes (`statusColor`, toast text — the
  asserting test now guards the fix), P0-2 quiet Turn-off, P0-3 single
  dark-on-orange pairing (btn/choice selectors, footer + bar buttons,
  check glyph), P0-4 scrollable Server/Permissions dialogs, P0-5 toast
  single-instance/no-dead-gesture + NexusToast in Link error paths,
  P1-6 row ripple + ellipsize, P1-7 48dp targets, P1-8 a11y names
  (nav tabs, SAF toggle/browse, decorative icons, remove dot), P1-9
  selector/disable/mask fixes, P1-10 Activity kind + request-id + real
  labels (no more “0 ms” / “Sent code” for file runs).
* **§4 tests:** suite is green with a real tree linked; design scans
  extended (qualifier colour files, dynamic-pair parity). The
  `NEXUS_GG_TREE` fixture centralisation itself is still pending (§4).
* **§5 pwatch:** clean-room sidecar (`native/pwatch.c`, `build-native.sh`,
  upstream-CLI compatible, graceful `perf-denied`), `WatchHost` engine
  host (specs, sidecar process, hit ring, modes), Link `/v1/watch*` +
  MCP `nexus_watch_*`, Lua `nexus.watch.set/list/events/clear` behind the
  shared `watch.use` capability, and the **Debug fifth tab** (§5.6,
  Option A anchored on the real tree: template + page, fifth `N()` call,
  clone-loop branch, `$h` hook, `DebugHost` panel).
* **§6 Link:** rotate-token button (wiring the dead `rotate()`), copy
  address, sane New-port-while-off, per-request deadline (504, no more
  unbounded join), `POST /v1/cancel`, async jobs (`/v1/runs*` + MCP tools),
  `format=json` structured results, Host allowlist, bounded thread pools,
  request-id correlation, health `features`, short control-plane timeouts
  in the MCP client.
* **§7 Modules:** card v2 (type tile, version chip, always-labelled type,
  deps needs/missing, status pill separate from description), scroll
  preservation, summary header + distinct failure/retry empty state,
  detail dialog (Run/Stop, autostart toggle, copy-id, view-source,
  JAR exports, full error), `setAutostart` + replace-on-reimport with
  persisted user choice (store 7th field, legacy shapes still parse).
  Search/filter grouping (M4) not implemented — list sizes don't need it yet.
* **§8 theme/motion:** light palette in `values/` + dark in
  `values-night/`, Material You overrides in `values-v31/` +
  `values-night-v31/` (qualifier order corrected after an aapt2 build
  failure proved `values-v31-night` invalid), float palette pinned dark,
  ripple tokens, code-side system bars following uiMode, `NexusAnim`
  (system animator scale + pure-math tests), dialog window animations,
  press-scale on FAB/float buttons, scaled durations in the smali
  navbar/panel fades. Manual theme override (§8.6) remains deferred by design.
* **Prompts:** standalone remote install prompt (curl-piped installer +
  `--from-url`, no checkout/git needed) and a token-free usage prompt in
  the Server dialog, `install-mcp.sh --print-prompt/--print-usage-prompt`,
  installer end-of-run usage print, docs updated. Repo/raw constants are
  pinned in↔shell by tests.

**Device-gated remainder (cannot be verified in this environment):**
pwatch spikes S1–S5 on a rooted arm64 device (su exec from the app,
perf permission, exec location, target pid, slot limits) and a parity run
against upstream pwatch; the sidecar therefore ships as source +
`build-native.sh` and every surface reports `engine-unavailable` until a
binary is installed. Runtime visual checks: five-tab indicator on narrow
phones, light-theme rendering, dynamic-colour wallpaper spot-checks,
animator-scale matrix, Modules detail flows, and Link jobs under a real
user script. Manual System/Dark/Light override (§8.6) awaits demand.
Section 9 was executed in a follow-up pass: Capstone is fetched at
build time by `build-native.sh --disasm` (pinned 5.0.6 tarball +
sha256, rather than vendoring ~19 MB of tables; the built
`resources/native-lib/arm64-v8a/libnexusdis.so` *is* committed and
copied into patched trees), the JNI bridge is host-smoke-tested
(`mov rax, rbx` via int and hex forms), `gg.disasm` type 7 +
`gg.ASM_X86_64` are patched in, settings rows are wrapped
label|value with `l()` descent + reflective `Config$p` population,
and the APK carries the library (with an extract-from-APK load
fallback). Deferred from §9: HexConverter/ItemContextMenu x86 tiers
(T2/T3 — spinner-item construction is `SystemSpinnerType`/`c$x`
machinery needing its own anchored patch), and on-device checks
(five-tab indicator, value refresh after dialogs, 16 KB-page load).
Section 10 was then executed in a further pass: fleet packaging
(`--package/--label` worker builds, verified end-to-end with
`org.vekendian.nexusw2`), MCP multi-instance routing on existing
tools (no new Lua `nexus.*`, no `/v1/scan`), the Single/Parallel
search-dialog mode row with `j2` hooks + in-process coordinator
over `gg.*` Link chunks, signature-permission `FleetProvider`
discovery, and Track-2's `--scan` sidecar mode + `ScanHost` +
Debug-tab scans UI (host self-test finds all planted patterns;
live `/proc/pid/mem` needs the rooted-device spike). Deferred:
HexConverter/ItemContextMenu x86 tiers (T2/T3), on-device fleet
and pixel checks.

A final pass ran the built APK end-to-end on an Android 14
x86_64 emulator (AVD in `/tmp`, KVM; the emulator needed a setuid
`su` shim bind-mounted over `/system/xbin/su` in zygote's mount
namespace plus `others` traverse permission on the daemon dir —
app seccomp traps `setuid`/`setgid` and the bounding set is empty,
so this scaffolding is emulator-only). The E2E run verified:
first-run installation flow (Quick start → root → notification +
overlay permissions → daemon load), Nexus Home/Modules/Settings
tabs, the five-tab float UI including Debug, Nexus Link
(health/auth/run, x86_64 disasm int+hex forms on-device), float
Settings icons and label/value rows. It also found and fixed
three on-device bugs: (1) the `$h` Debug hook used
`invoke-direct` to a virtual method (`IncompatibleClassChangeError`
on first tab change) — now `invoke-virtual`; (2) switching to the
Debug tab crashed `MainService.q1` (`z0[currentTab-1]` length 3 —
`z0` grown to 4, the shared constructor size register restored to
3 for the `D` toolbar array); (3) the `nexusDebugTab` entry branch
was inverted (`if-eq` vs `if-ne`), which made
`populateSettingsValues` unreachable and the toolbar visibility
backwards — settings values now populate (colon-insensitive label
stripping with field fallbacks). Also fixed en route:
`extractNativeLibs` flip (install failure `res=-2` with the sidecar
library in `lib/`), an x86_64 `libnexusdis.so` build for emulators,
and nav-pill label fit at narrow widths. Still device-gated:
fleet attach/search against real targets (the emulator daemon has
no capabilities for `/proc` enumeration or ptrace of other apps),
pwatch sidecar spikes, and the Single/Parallel search-dialog row
against a live target.

A subsequent device pass (real rooted hardware) found six more
issues, all fixed: the Debug tab always reported the engine
unavailable because nothing installed the sidecar — pwatch now
ships in the APK as pinned `ydw_pwatch_<abi>` raw resources
(build-native.sh installs both ABIs), extracts to
`filesDir/native/pwatch` on first use, and launches through GG's
own `e2.r` root helper with `su -c`/direct fallbacks; Parallel
search dismissed the dialog before discovering there were no
workers — the intercept now consults the cached fleet discovery
and declines into GG's stock single search with a toast when the
fresh cache is empty; floating Settings showed GG's stock row
icons doubled over the Nexus layout icons — `ConfigListAdapter.p()`
is now a no-op (it only sets stock icons); the right-aligned
settings values could overflow — narrower slot with end padding
and single-line ellipsizing; dialogs shown outside the `f.t`
funnel via `f.w()` (e.g. the daemon "Fix it" dialog) kept stock
chrome — `w()` now installs the same Nexus surface + primary
button as `t()`; and the orange power card / float frame gained
an **Accent colour** setting (Nexus Settings tab → Nexus orange
vs Material You from `system_accent1_*` on API 31+, orange
fallback below), applied live to the Home power card and the
floating icon frame via runtime tinting hooks, persisted per
instance. Also fixed en route: the Debug page's transparent
background, and the nav-pill label fit at narrow widths.

A third device pass then removed the in-dialog parallel search
entirely (mode row + j2 hooks unwired; fleet/MCP infrastructure
kept), renamed the Material You accent option to **Follow
system** (dynamic colour on API 31+, wallpaper primary colour on
API 27–30, reads always through the application context), made
the Debug page transparent like the search page again, and hid
the toolbar row on the floating Settings tab as well as Debug.
Row mark colours now follow the accent at runtime with distinct
tones — selected (checked/marked) at 38% alpha, highlight
(focused row) at 16% — in `b3.a`, `y0$b.e` and the settings "on"
highlight, replacing the single hardcoded orange both states
shared. The **Value Format** dialog gained an **x86_64 opcodes**
entry (format 14 appended to `n1.l/v/g` so persisted bitmasks
keep their meaning; the `n1` renderer decodes via
`X86Disasm.disasmLong`), and search-result rows gained a bug-icon
button beside the checkbox that toggles a hardware watchpoint on
the row address (position-tagged in `n1.getView`, resolved via
the adapter's `e(I)J`, created/started or cleared through
`WatchHost` with toast feedback) — the one-tap path into pwatch
that replaces the manual Debug-tab form for the common case.

One more device pass found the accent setting only partially
effective: the `values-v31`/`values-night-v31` resource remap made
`nexus_orange` follow the system dynamic colour on API 31+
regardless of the picker, so "Nexus Orange" could never make the
theme orange. The remap is gone — the theme is static Nexus
orange on every API level, and Follow system drives the runtime
surfaces (power card, float frame, row tints) via
`system_accent1_*` (API 31+) or the wallpaper primary colour
(API 27–30), always reading prefs through the application
context. The power card additionally re-applies its accent at
every tab settle (`nexusApplyTab` tail → `refreshPowerCardAccent`)
so a picker change made from another tab, or a layout
re-inflation on resume, can no longer leave it stale; picker and
retint paths log their outcome under the `NexusMod` tag.

Appearance (light/dark) is now an explicit app Settings-tab
choice — Follow system / Light / Dark (GG ships no AppCompat
night mode). Implementation took two iterations on device:
mutating the shared app `Resources` via `updateConfiguration`
in boot did not survive GG's own locale wrapper (`La/b`), whose
`getResources()` force-applies a cached static `Configuration`
onto the shared resources — once that snapshot captured dark
night bits, every recreate stayed dark. The shipped mechanism
wraps the activity base context in `La/a.attachBaseContext`
(chained after GG's own wrap) via `createConfigurationContext`
with forced night bits (`NexusHost.wrapUiMode`), and keeps the
`La/b` static config's night bits synced with the choice
(`syncLaBConfig`, follow = system bits) so no consumer can
re-impose a stale mode. The picker saves, syncs, and recreates
the activity; cold starts come up in the chosen mode directly.

### Round 4 (2026-12-13, device feedback): theme-wide accent, Light float fix, info-only Debug, working row watch button

Follow-system accent now covers the whole UI instead of only the
power card and float frame. Static XML colours cannot change at
runtime, so accent surfaces carry `android:tag="nexus_accent_*"`
markers and `NexusHost.applyAccentToTree` repaints them: icons
(`nexus_accent_icon`), the Home wordmark (`nexus_accent_text`),
shape backgrounds (navbar pill, FAB — `nexus_accent_bg`, tinted)
and solid bands (`nexus_accent_solid`, colour swapped outright —
a tint does not reach a `ColorDrawable` or a ripple wrapping
one). The pass runs on activity resume, at every tab settle,
on dialog show (dialog action bars are tinted the same way),
on every floating-panel tab switch (`nexusDebugTab` →
`tintFloatChrome`, which tints only the state-selected item of
GG's tab-indicator selector), and from `populateSettingsValues`
— including its pass over the settings adapter's prebuilt
`View[]`, because that hook fires inside the tab-change
callback, ahead of the layout pass that attaches the page (a
tree walk of the TabHost reached 129 views and zero bands).
`retintFloatFrameNow` (picker + power-on) also re-runs the
settings populate pass, so picking an accent while the panel
already shows Settings repaints the bands immediately. Code-side
surfaces follow suit: toast dot, Link dialog feedback text and
primary buttons, Link activity status colour, and the
permissions scope note all resolve through `accentColor`.
The accent picker also recreates the activity so stateful
widgets that resolved the static colour at inflation (checkbox
tints, ripples) re-resolve. The `N` logo glyphs (bubble + panel
header) deliberately stay wordmark orange in both modes, like
an app icon.

Light theme in the floating interface: the float deliberately
keeps its dark surface in both modes, but the Debug panel used
the day palette (`nexus_text` #17171A) — near-black on dark,
invisible. The panel now uses fixed float-safe colours (white
title, #B4B4BC secondary, green/red status) via `infoLine`.

The Debug tab is now info-only: engine availability, target,
watch list with status/hits/lost, scan list with status/progress
and errors, and latest hits. Add watch / New scan / Clear /
Load results controls (and their dialogs, plus the now-dead
helpers) are gone — watches are created from the search-result
row button, scans are reported, not launched, from here.

The row watch (bug-icon) button silently did nothing when the
results list carried a header: `ListView.getAdapter()` then
returns a `HeaderViewListAdapter`, which has no `e(I)J`, so the
reflective lookup threw into a silent catch. `rowAddress` now
unwraps `getWrappedAdapter()` layers and falls back to parsing
the row's rendered address text; every failure path now logs
under `NexusMod` and toasts (no address / failed to start with
the underlying error) instead of swallowing the tap. Live
confirmation still needs a rooted device with a real target —
the emulator daemon cannot enumerate processes.

Verified on the emulator (Android 14, Light + Follow system
and Nexus orange): Home/Settings icons, wordmark, navbar pill
and dialog buttons follow the accent; float settings bands and
the float tab underline flip with the picker, including the
panel-open-on-Settings case; Debug info lines readable in
Light. Suite: 531 passed, 243 skipped; preflight/postflight PASS.

### Round 5 (2026-12-13, device feedback): light float surface, white-on-light ink, dialog buttons, notch fill, centred Debug, prefs persistence

The floating panel's backdrop is palette-aware now:
`nexus_scrim` is the same 75% translucency in both modes —
white in the light palette, black in the dark — instead of
75% black always, so Light no longer renders as a black slab
with light pages inside it. Everything drawn on the scrim
resolves ink from the palette tokens: Debug panel lines
(`nexus_text`/`nexus_text2`/`nexus_ok`/`nexus_bad` resolved
through a freshly wrapped context), float tab glyphs (current
tab in the accent, the rest in text2), header/info/toolbar icons
in text, tab counter badges tinted to the accent, and the
settings rows' label/value ink + row-icon tint repainted on
every populate. The panel window gained
`FLAG_LAYOUT_IN_SCREEN` in the i1 params transform, so the
scrim also paints the status-bar/notch strip (i1 already pads
content for the top inset); the strip above the tab bar is
filled in both modes instead of showing the wallpaper.

White-on-light fixes: the permissions dialog labels (inherited
theme ink resolved white through the application context — now
explicit `nexus_text`, and `dialogContext` wraps the ui-mode
config so dialogs follow the picker, not the system); the
power card's ON-state ink now follows the accent's luminance
(dark ink on light dynamic tones instead of washed-out white);
`themedContext` applies `wrapUiMode` so every Nexus dialog
resolves the picked palette.

Orange buttons in Follow-system mode: content buttons (global
pill in GG dialog layouts, permissions choice/footer buttons,
module detail buttons) carry `nexus_accent_button` and are
tinted per state by the accent tree pass — selected/pressed
states take the accent, grey rests stay grey — and dialog
EditText underlines tint the same way. Accent-dialog bar
buttons were already covered; code-built quiet outline buttons
(Link dialog) are untagged and unchanged.

The search-row bug button now opens a Debug dialog for the
row's address (engine state, target, current watch status /
hits / lost, latest hit events) with Watch / Remove watch as
the affirmative action — a tap can no longer silently start a
watchpoint or fall through to editing the row's value.

Debug tab info is centred (full-width centred lines instead of
left-aligned).

Theme/accent persistence hardening: GG's crash-recovery sweep
deletes foreign prefs files after force-stop boots, and its
second process clobbers mirrored keys in its own prefs file
with stale values. Choices now live in an atomically rewritten
`files/nexus_ui_state.txt` (legacy prefs files still read as
fallback), so picker choices survive force-stops and cold
boots. A theme flip while the interface runs repaints the
float scrim/glyphs/Debug ink/settings rows from wrapped
contexts (the service context itself freezes at creation);
search-result row text still takes the new palette on the
next interface start.

Resource-qualifier audit for newer Android (user device is
Android 16 / API 36): GG ships no `values-v31`/`values-v27`/
`values-night*` variants at all, and Nexus ships exactly one
qualifier palette (`values-night/nexus_colors.xml`). The only
qualified GG styles (`values-land`, `values-h384dp-land`)
restyle `ListItemText`'s parent only, over the remapped base
styles. Postflight now fails if a v27/v31 variant ever carries
`nexus_*` tokens or a land styles file pins text colours.

Verified on the emulator (Light/Dark × Follow/Nexus orange,
including live flips with the interface running and cold boots
after force-stop): notch strip filled in both modes, centred
readable Debug info, permissions labels/buttons correct,
power-card ink legible on light accents. Suite: 531 passed,
243 skipped; preflight/postflight PASS. Still unverified
without a rooted device + live target: the row Debug dialog
against real search results, and an oversized app icon in the
float frame (now a foreground ring with rounded clipping, so
the frame draws over whatever the icon brings).

### Round 6 (2026-12-13, device feedback): pastel-token palette, all-dialog button tint, row debug touch

White text hunt: GG's semantic colours (`process_name` is
literally #FFFFFF; `address`, `region_*`, `type_*`,
`pointer_*`, `daemon_*` are dark-UI pastels) were the remaining
white-on-light source — process list names, search/saved/memory
row text, type selectors. `transform_gg_colors` now recolours
those tokens in `res/values/colors.xml` to legible light tones
of the same hue, and the original pastels ship in
`res/values-night/gg_colors.xml` so Dark keeps GG's look.
Postflight asserts both halves. (The only hardcoded
`textColor` literals in GG layouts are the two tab counters —
white on the orange badge, intended.)

Orange buttons hunt: the tag-only tint missed buttons GG
creates in code (theme buttonStyle pill) and buttons whose
backgrounds GG reapplies after show (search dialog mode grid).
`applyDialogAccent` now walks the whole dialog decor tinting
every Button (per-state for selectors), CompoundButton
(button tint; Switch thumb+track) and EditText underline to
the accent, skipping only buttons tagged
`nexus_no_accent_tint` (Link's quiet outline). In Nexus-orange
mode this is a no-op visually (accent == orange); Follow mode
now has no static-orange controls left in funnel dialogs —
verified on the emulator via the permissions dialog (Round 5)
and a funnel dialog OK button here.

The row bug button opened the value editor on device: it is a
plain ImageView and its taps were reaching the row. It now
also carries a consuming touch listener (press feedback on
DOWN, Debug dialog on UP, `clickable=true` in the layout), so
the tap cannot fall through regardless of view class quirks.

Verified: patched-tree token values (light `process_name`
#FF17171A, night #FFFFFFFF), dialog button tint on emulator,
531 tests pass. Still device-only: process list readability
with a live daemon, search/execute dialog buttons against
real dialogs, and the row Debug dialog against real results
(the emulator daemon cannot start without its root scaffolding
in this session; the tint path itself is proven on other
funnel dialogs).

### Round 7 (2026-12-13, device feedback): Agent tab dashboard, glyph tint off

Nexus Link now lives on its own **Agent** tab (index 1, directly
right of Settings) in the floating interface, robot glyph
(`nexus_ic_agent`, stroke-style like the Debug bug). Because
the insert shifts every later tab by one, the whole index chain
moved deliberately: template-clone dispatch remapped
(1 agent, 2 search->cond_a template, 3 saved->cond_9, 4
memory->cond_8, 5 debug), `z0` grown to 5, `q1`'s toolbar-slot
comparison adjusted to `currentTab-2` (D slots stay
search/saved/memory), and the delegate branches on 5 (Debug) /
1 (Agent) / 0 (Settings). The float Settings page lost the
Nexus Link band and both rows (and their adapter dispatch
cases); postflight asserts their absence plus the Agent tab's
presence.

The Agent page is a dashboard (`AgentHost`, link package):
robot header, status card (dot + Listening/Not listening/failed
reason + Turn on/off primary), Connection section (address and
port with Copy, New port, token with Copy and Rotate), and an
Activity section (8 newest runs with status-coloured heads and
previews, All activity opens the existing detail dialog). It
rebuilds on show and after every action, and tints also rebuild
it after a theme flip (same reopen-stale fix as Debug).

Tab/toolbar glyphs are no longer ink-tinted black: unselected
tab icons and all header/info/toolbar icons keep their stock
white glyphs (shadow carries them over the scrim); the current
tab's glyph and underline keep the accent.

Verified on the emulator: tab order Settings/Agent/Search/
Saved/Memory/Debug, dashboard renders and Turn on binds
(127.0.0.1:44655), Settings has no Link section, Search
toolbar still switches correctly, Debug still opens at index
5. Suite: 529 passed (link-settings tests rewritten to the
Agent home), preflight/postflight PASS.

### Round 8 (2026-12-13, device feedback): GG pastel palette, universal dialog tint, row touch, Agent cards, launch tab, dark-on-dark

White text in Light traced to GG's semantic colour tokens
(`process_name` was #FFFFFF; `address`/`region_*`/`type_*`/
`pointer_*`/`daemon_*` are dark-UI pastels). `transform_gg_colors`
recolours them in base `values/colors.xml` to legible light
tones of the same hue; the originals ship in
`values-night/gg_colors.xml` for Dark. Process list and
search/saved/memory row text use them.

Remaining orange controls traced to three gaps, all closed:
dialog content buttons created in code (theme pill, no XML tag)
and GG's post-show background reapplications — the dialog
accent pass now walks every Button (per-state for selectors),
CompoundButton and Switch, plus EditText underlines, skipping
only explicitly tagged quiet buttons; the execute dialog's
SAF/Normal mode switch is tagged and re-tinted inside SafMode
on every background swap; float search-row checkboxes tint at
bind time (`prepareAddressRow` in the n1 hook). The row bug
button also gained a consuming touch listener (plain ImageView
taps were reaching the row editor) and `clickable=true`.

Stock-white dialog text (the search dialog's encrypted-mode
checkbox label) is repainted from palette tokens in the dialog
pass — exact GG whites only, designed colours untouched.

Agent tab regrouped as a proper dashboard: page background is
the settings surface colour (re-resolved per build), Address
through Token form one connected card, Activity its own card.
Launch behaviour: panel-show hook (`MainService.c1`) redirects
a restored Agent tab to Search, so the panel always launches
on Search while Agent stays one tap away.

Dark-on-dark after a live theme flip traced to ink repainted
in the new palette over surfaces baked in the old one.
Settings page surface repaints per populate (container views
only — band elements keep their accent), section band text
picks ink by accent luminance, row texts repaint at every bind
from wrapped tokens via the shared `b3.a` hook, and visible
lists rebind on the chrome pass. Verified live flips both
ways (Settings surface/labels/bands, memory row colours).

Suite: 529 passed; preflight/postflight PASS.

### Round 9 (2026-12-13, device feedback): layered-button glyphs, outline fields, radio tint

Layered pill+glyph buttons (execute mode switch, file selector)
lost their glyphs when the whole layer-list took the accent
tint — the tint now applies to the base pill layer only, and
the glyphs themselves went dark-on-accent (tokenized
`nexus_on_orange` strokes) so they read on orange and on light
dynamic tones. Dialog single-choice radios kept the static
orange theme tint despite `setCheckMarkTintList` (framework
radio's baked tint wins); rows now swap in Nexus's own radio
selector (`nexus_ic_radio`, white fills) with a per-state tint
list (accent checked / text2 unchecked) and clear the stock
start compound drawable. Dialog accent pass also runs a second
frame later (list rows bind after the first post) and is
guarded per-subtree so one exotic background cannot abort the
remaining tints (an empty LayerDrawable in GG's execute dialog
did exactly that).

Input fields are outline-only: the abc textfield replacement
is now a transparent-fill selector (`nexus_bg_field`, token
strokes), and dialog EditTexts get that drawable tinted to the
accent instead of a tint over a filled rect. Verified on the
execute dialog: transparent field, accent outline, visible
mode/browse glyphs, accent buttons with adaptive ink.

Suite: 529 passed; preflight/postflight PASS.

### Round 10 (2026-12-13, device feedback): row-text bind-end repaint, checkbox/radio swaps, progress tints, accent glyphs everywhere

Remaining inverted text after flips traced to bind order:
GG's adapters set some row colours *after* the shared `b3.a`
hook runs, so mid-bind repaints were overwritten (memory rows
lost their hex values entirely after a Dark->Light flip).
Row texts now repaint at the very end of bind in every
adapter (`b3.a` tail plus new end-of-`getView` hooks in
`AddressArrayAdapter` and `ArrayAdapter`), and visible lists
rebind on the chrome pass. Static float texts (info row,
status bar) remap by token-value pairs resolved from forced
light/dark contexts (`repaintFloatTexts`).

Checkboxes and dialog radios ignored external tints (their
framework drawables carry baked theme tints), so both now swap
in Nexus selector drawables with per-state tint lists (accent
checked, text2 unchecked; radio likewise). Progress bars
(search spinner, readout bars) tint determinate+indeterminate
in the accent pass and on the HotPoint. Layered pill+glyph
buttons tint only their base layer so glyphs survive (execute
mode/file buttons, dark glyphs on accent). Button ink follows
accent luminance. Every float icon now wears the accent
(speed buttons and settings row icons included, per request
for consistency) instead of black/white fills.

Dialog accent pass runs a second frame later (list rows bind
after the first post) and is guarded per-subtree (an empty
LayerDrawable in GG's execute dialog used to abort it). The
row Debug dialog falls back to a summary toast if it ever
fails to show, so a tap never looks dead.

Verified on the emulator: Dark and Light flips both ways
(settings surface/labels/bands, memory row values), accent
picker radios, execute dialog outline field + visible glyphs.
Suite: 529 passed; preflight/postflight PASS.

### Round 11 (2026-12-13, device feedback): row debug button removed, icon shadows off, Debug WIP

The per-row bug button is gone entirely (layout insertion,
n1 bind hook, and its Java handlers deleted; postflight now
asserts absence). Row checkboxes keep their accent look via
the shared `b3.a` tintRowTexts hook. Icon shadows removed:
the float frame's black shade ring is gone from both the XML
drawable and the code-built layer (accent ring only), and
float glyphs zero their elevation in the tint walks since
the accent tint carries them. The Debug panel now states
plainly under its title that hardware watchpoints are work in
progress and not usable yet.

Suite: 529 passed; preflight/postflight PASS.

### Round 12 (2026-12-13, device feedback): dialog checkboxes orange, dark-on-dark text, x86_64 in values list

Three device-reported bugs, all traced to code that already
existed but never ran on the reported surface:

* Dialog checkboxes stayed framework orange (search dialog's
  "value is encrypted" / mode_hacking box included) and their
  labels rendered in on-pill ink (dark-on-dark). Root cause:
  `tintAllDialogButtonsNode` matched `Button` before
  `CompoundButton`/`Switch`, but CheckBox/RadioButton/Switch all
  extend Button through CompoundButton, so they took the pill
  path and never got the Nexus selector swap. The walk now
  matches Switch, then CompoundButton (CheckBox -> checkbox
  selector, RadioButton -> radio selector, ToggleButton left
  alone), then Button; `tintButtonBackground` also refuses
  compound buttons outright.
* Dark text on dark theme (and its mirror, white-on-white in
  Light): dialog/float text repaint now remaps exact
  opposite-palette token values for *every* TextView (buttons
  and edit fields included; hints too), plus the legacy
  #FFFFFF/#AAAAAA rules for non-pill views. The Value Format
  dialog's first rows were white because `n1.g()` entries 0-3
  are hardcoded -1 spans; they now use process_name, which
  flips with the palette. A one-shot global-layout pass in
  `clampDialogHeight` catches list rows that bind after the
  posted passes. Verified on the emulator: the Value Format
  dialog is fully legible in Light (was white-on-white).
* x86_64 opcodes never appeared in the values list. Four
  compounding causes, all fixed: (1) the search dialog's format
  checkboxes (q0$b) had no x86 entry — an eighth checkbox
  (@id/nexus_x86_check) with bit 14 was added, its label/colour
  remapped to l()/g() index 14; (2) the shared row renderer
  n1.c (search + saved rows) had no bit-14 branch — it now
  disassembles into the ARM64 slot (b3.i); (3) n1.b compared
  the current tab against the stock Saved index (2), which
  after the Agent insert truncated the format list on the
  Search tab and wrote the wrong mask — the comparison and
  every other stock tab-index site (HexConverter,
  ItemContextMenu, EditorListener$b) now use the shifted
  indices; (4) the saved dialog keeps its 7-entry truncation
  plus x86_64 as position 7, remapped to bit 14 in n1$b.
  Two persistence traps fixed along the way: the default
  format mask and R()'s store-default still carried stock
  bit 14 (making x86 default-on, and making the checked set
  {h,D,F,X} equal the store-default so g2 *removed* the
  prefs key) — both now use the bit-14-cleared default.
  Verified on the emulator: "X: x86_64 opcodes" appears and
  ticks in both the full and saved format dialogs and stays
  checked across restarts; the Capstone JNI itself is
  host-verified (mov rax, rbx via int/long/hex forms).

The Debug panel now shows only the work-in-progress note.

Suite: 533 passed; preflight/postflight PASS.

### Round 13 (2026-12-13, device feedback): scroll chrome, x86/ARM64 overlap, X64 label + order

* Sidebar/edge scroll orange when held: overscroll glow colour
  comes from the static theme accent, so it stayed orange under
  a follow-system picker. Scroll containers now get the current
  accent via EdgeEffectFactory (API 31+, reflected; field
  reflection below), and the scrollbar thumb is tinted
  reflectively where the platform lets us reach it.
* Text selection highlight/handles orange: highlight now
  follows the runtime accent (public setHighlightColor, applied
  in the accent walk); handles use Nexus droplet drawables
  (theme items on NexusDialog/FixTheme) with an accent-token
  fill, retinted reflectively at selection-change time where
  reflection is permitted (blocked on the API 34 emulator —
  handles there render in the default accent orange).
* x86_64 overriding ARM (x64): the shared row renderer decoded
  x86 into the ARM64 slot and skipped the ARM64 segment. It now
  decodes x86 first, runs ARM64 as before, and combines both
  texts (ARM64 first, ';'-separated) in the slot; either format
  alone renders exactly as before.
* x86_64 in the search menu/values list: already selectable via
  the search dialog's eighth checkbox (bit 14) and rendered by
  n1.c; with the combine fix it now displays alongside ARM64
  instead of replacing it, in Search, Saved and Memory.
* Prefix X -> X64, and in the full Value Format dialog x86_64
  now sits directly below ARM (x64) (display order
  [0..6, X64, 7..13]; format bits unchanged, n1$b maps
  positions back to bits). Saved dialog already had it there.

Verified on the emulator: X64 below A8 in both format dialogs
with state round-tripping across reopen + restart (prefs
inspected), droplet handle renders in the edit dialog.
Suite: 533 passed (updated); preflight/postflight PASS.

### Round 14 (2026-12-13, device feedback): scrollbars still orange, droplet orange, X64 spacing/colour/case, tab placement

* Scrollbar still orange: there is no theme attribute for the
  thumb (only the view attrs scrollbarThumbHorizontal/Vertical)
  and the framework fields the reflection used no longer exist
  on current releases (verified on API 34: NoSuchFieldException
  for mEdgeGlow*/mScrollBarThumb/mEdgeEffectFactory, and no
  getEdgeEffectFactory method). Scrollable views in Nexus
  layouts now carry scrollbarThumbHorizontal/Vertical pointing
  at a neutral grey.selector drawable, and the accent walk sets
  overScrollMode=never (public API) so the orange edge glow
  cannot draw at all; reflective tints remain for older APIs.
* Droplet still orange: handles are created lazily and the
  reflective retint is blocked on current releases, so the
  fallback fill now matters: droplet vectors fill with
  nexus_text (dark on light, light on dark) instead of the
  orange token. Highlight already follows the accent.
* Value Format placement: MainService$h visibility checks used
  stock tab indices. Shifted by the Agent tab: info_cnt on
  Search (2), saved_format on Saved (3), info_mem (filter +
  Value Format) and app_name-hidden on Memory (4). Search tab
  no longer shows Value Format; Memory tab regains it.
* X64 spacing/colour/case: blank separator row between
  ARM (x64) and X86_64 in both format dialogs (and a top
  margin in the search-dialog checkbox list); the g() colour
  for x86_64 is region_slow (yellow); disassembly text is
  uppercased like GG's ARM output except the x of 0x;
  label arg is now X86_64.

Verified on the emulator: Memory tab shows "No filter." +
prefixes incl. yellow X64; memory rows show combined
ARM64 + uppercase X86 text ("ADD BYTE PTR [RAX], AL" with
lowercase 0x); dialogs show the blank gap and yellow X64;
Search tab has no format label; saved_format back on Saved;
droplet dark-on-light; scrollbar thumb grey. Suite: 535+
passed; preflight/postflight PASS.

### Round 15 (2026-12-13, device feedback): row spacing, Copy X86_64, X64 colour

* The space belongs between instructions in the values list,
  not in Value Format: the Round 14 blank dialog rows are
  reverted (dialogs are back to adjacent A8/X64 entries); the
  combined row slot now renders "ARM64; X86_64" with a space
  after the semicolon.
* Copy X86_64 opcode: ItemContextMenu gained X86_64 as a
  fourth asm format (loop bound 4, bit-14 gate). The copy
  loop decodes X86_64 in place for index 3 (address in
  v35/v36, value in v10/v11) — carrying the text in a spare
  register across loops is rejected by the verifier
  (Undefined merge / wide-pair high half). Entry reads
  "Copy X86_64 opcode: <instruction>" like the ARM entries.
* New colour token nexus_x64 (yellow with pink: #A3472B light,
  #FFC773 dark), resolved by name via NexusHost.x64Color()
  for the smali colour table (no pinned colour id exists).
  The row slot spans only the X86_64 portion in that colour,
  matching the Value Format dialog entry; ARM64 keeps the
  slot colour.

Verified on the emulator: memory rows show
"<UNDEFINED>...; ADD BYTE PTR [RAX], AL" with the X86 part in
the X64 colour; long-press menu shows "Copy X86_64 opcode:
ADD BYTE PTR [RAX], AL" and tapping it works; dialogs back
to adjacent A8/X64 with the new colour. Suite: all passing;
preflight/postflight PASS.
