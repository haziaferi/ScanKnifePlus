# ScanKnife+ spec

Scope: the ScanKnife+ Android app (scanner, PDF tools, storage, layout, brand), its build, tests and releases.

History: `SPEC-history.md`, one line per change. It is never a source of current rules.

Kinds: O owner rule · D decided · I inherited · A assumed · Q open.

## Rule index

| ID | Name | Section |
|---|---|---|
| D-R15 | Jobs and how often | 1. Purpose and jobs |
| Q-R135 | How often each tool is used | 1. Purpose and jobs |
| D-R16 | Personal use | 1. Purpose and jobs |
| O-R17 | Offline and de-googled | 2. Principles and platform |
| O-R18 | Device-agnostic camera | 2. Principles and platform |
| D-R19 | Permissions | 2. Principles and platform |
| D-R20 | Licences | 2. Principles and platform |
| D-R21 | App identity | 2. Principles and platform |
| D-R22 | App backup | 2. Principles and platform |
| D-R23 | Languages | 2. Principles and platform |
| D-R25 | OpenScan parity | 3. Scanner engine |
| D-R136 | OpenScan quirks fixed | 3. Scanner engine |
| D-R26 | Dart behaviours kept | 3. Scanner engine |
| D-R27 | Document detection | 3. Scanner engine |
| D-R28 | Auto-capture timing | 3. Scanner engine |
| D-R29 | Book split | 3. Scanner engine |
| D-R30 | Capture modes | 4. Capture |
| D-R31 | Mode lock | 4. Capture |
| D-R32 | Camera lens | 4. Capture |
| D-R33 | Image sizes | 4. Capture |
| D-R34 | Flash and zoom | 4. Capture |
| D-R35 | Camera lifecycle | 4. Capture |
| D-R36 | Auto-capture | 4. Capture |
| D-R37 | Scanner overlay | 4. Capture |
| D-R38 | Failed shot | 4. Capture |
| D-R39 | Camera turned off | 4. Capture |
| D-R40 | Leaving the scanner | 4. Capture |
| D-R41 | Detected outline kept | 4. Capture |
| D-R42 | Page sizes | 5. Review and save |
| I-R43 | Default page size | 5. Review and save |
| D-R44 | Review | 5. Review and save |
| D-R45 | Page edits in Review | 5. Review and save |
| D-R141 | Done in the scan flow | 5. Review and save |
| D-R46 | Check crop | 5. Review and save |
| D-R47 | Document names | 5. Review and save |
| D-R48 | Save dialog | 5. Review and save |
| D-R49 | OCR settings | 6. OCR |
| D-R50 | OCR language and reading | 6. OCR |
| D-R51 | Make searchable on Save | 6. OCR |
| D-R52 | Text copy | 6. OCR |
| D-R53 | Handwriting notice | 6. OCR |
| D-R54 | Text layer | 6. OCR |
| D-R55 | Make PDF searchable tool | 6. OCR |
| D-R56 | Folder layout | 7. Storage and History |
| D-R137 | Scan library records | 7. Storage and History |
| D-R57 | Saving with no folder | 7. Storage and History |
| D-R58 | Saving with a folder | 7. Storage and History |
| D-R59 | Choosing a folder | 7. Storage and History |
| D-R60 | Working copy | 7. Storage and History |
| D-R61 | Sync conflicts | 7. Storage and History |
| D-R62 | Folder out of reach | 7. Storage and History |
| D-R63 | History | 7. Storage and History |
| D-R64 | Deleting and clearing History | 7. Storage and History |
| D-R134 | History search | 7. Storage and History |
| D-R65 | Folder setup | 7. Storage and History |
| D-R66 | Files kept in the app as tool input | 7. Storage and History |
| D-R67 | Home's recent files | 7. Storage and History |
| O-R68 | Target-size ladder | 8. Layout and visual system |
| D-R69 | Applying the steps | 8. Layout and visual system |
| D-R70 | Text styles | 8. Layout and visual system |
| D-R71 | Large text | 8. Layout and visual system |
| D-R72 | Contrast | 8. Layout and visual system |
| D-R73 | Palettes and themes | 8. Layout and visual system |
| D-R142 | Colours over pages | 8. Layout and visual system |
| D-R74 | Dialog titles at large text | 8. Layout and visual system |
| D-R75 | Bottom bar | 8. Layout and visual system |
| D-R130 | Home's scan card | 8. Layout and visual system |
| D-R76 | Moving pages | 8. Layout and visual system |
| D-R77 | Mode controls | 9. Shared components |
| D-R78 | Small single choices | 9. Shared components |
| D-R79 | Page viewer and page grid | 9. Shared components |
| D-R80 | Long files in grids | 9. Shared components |
| D-R81 | Notes | 9. Shared components |
| D-R82 | Confirm dialog | 9. Shared components |
| D-R83 | Commit labels | 9. Shared components |
| D-R143 | Copy | 9. Shared components |
| D-R84 | New-PDF line | 9. Shared components |
| D-R85 | Done screens | 9. Shared components |
| D-R132 | Done headlines | 9. Shared components |
| D-R86 | Password line | 9. Shared components |
| D-R87 | File card | 9. Shared components |
| D-R88 | Page-range field | 9. Shared components |
| D-R89 | Tool screen margins | 9. Shared components |
| D-R90 | Tool catalog | 10. Tools |
| D-R91 | Tool search | 10. Tools |
| D-R92 | Tool sheet height | 10. Tools |
| D-R93 | Empty tool screen | 10. Tools |
| D-R133 | Screens of their own | 10. Tools |
| D-R94 | Passwords in tools | 10. Tools |
| D-R95 | Default author | 10. Tools |
| D-R96 | Output metadata | 10. Tools |
| D-R97 | Web links | 10. Tools |
| D-R98 | Remove links | 10. Tools |
| D-R129 | Remove links wording | 10. Tools |
| D-R99 | Crop pages | 10. Tools |
| D-R100 | Split | 10. Tools |
| D-R101 | Merge | 10. Tools |
| D-R131 | Merge card height | 10. Tools |
| D-R102 | Redact | 10. Tools |
| D-R103 | Add a link | 10. Tools |
| D-R104 | Filters and the filter picker | 10. Tools |
| Q-R105 | New scanner filters | 10. Tools |
| D-R106 | Re-edit a scan | 10. Tools |
| D-R107 | Grayscale | 10. Tools |
| D-R108 | Protect | 10. Tools |
| D-R109 | Tool-quality choices | 10. Tools |
| D-R110 | PDF to images | 10. Tools |
| D-R111 | Images to PDF | 10. Tools |
| D-R138 | Page number placeholders | 10. Tools |
| Q-R139 | Font for page numbers and watermarks | 10. Tools |
| A-R140 | Saved signatures | 10. Tools |
| D-R144 | Rotate commit | 10. Tools |
| D-R145 | Bookmarks' Extract pages | 10. Tools |
| D-R112 | Settings, About and credits | 10. Tools |
| O-R113 | Launcher icon dart | 11. Brand |
| D-R114 | Icon colours | 11. Brand |
| D-R115 | Wordmark | 11. Brand |
| D-R116 | Toolchain | 12. Build, test and release |
| D-R117 | Builds and signing | 12. Build, test and release |
| D-R118 | CI | 12. Build, test and release |
| D-R119 | Device tests | 12. Build, test and release |
| D-R120 | How changes land | 12. Build, test and release |
| D-R121 | Design before build | 12. Build, test and release |
| D-R122 | Code conventions | 12. Build, test and release |
| D-R123 | Release 2.0 | 12. Build, test and release |
| D-R124 | Release channel | 12. Build, test and release |
| D-R125 | No LLM in OCR | Out of scope |
| D-R126 | No handwriting recognition | Out of scope |
| D-R127 | No splash wait | Out of scope |
| D-R128 | OCR redo limits | Out of scope |

## Glossary

| Term | Meaning |
|---|---|
| Folder | The folder the user chooses for their documents, a Storage Access Framework tree that Syncthing can sync. |
| Kept in the app | A file saved in the app's private storage (`filesDir`) because no folder is chosen. |
| Picker save | A file saved through the system picker ("Save elsewhere…"), outside the folder and the app. |
| Scan sources | The folder's `Scan sources/<name>/` subfolders holding each scan's page images and originals. |
| Stored page | A captured page as the app keeps it: perspective-cropped, at most 2400 px on its long edge. |
| Original | The uncropped capture kept beside a stored page, at most 3200 px on its long edge. |
| Parity fixtures | The `.tsv` files in `scanner-core/src/test/resources/parity/`, generated from OpenScan's Dart code by `tools/parity/gen.sh`. |
| Page viewer | The shared view of one page with "Page N of M" and arrows (`PageViewer`). |
| Page grid | The shared grid of page miniatures (`PageGrid`). |
| Page miniature | One page's tile in a page grid or Review's row. |
| Full-screen page view | `PageLightbox`: one page full screen with zoom, arrows and Share. |
| File card | The card at the top of a tool screen naming the chosen file, with Change. |
| Result card | The card on a tool's Done screen naming the saved file, with Open and Share. |
| Password line | The line under a file card or result card saying the output keeps the source's password. |
| Segmented control | `SegmentedChoice`: one row of 2-3 segments, one selected. |
| Tip card | A closable card that points to another tool or explains a limit. |
| Target step | One of T1 to T4 in R68: the minimum drawn size and hit area of a control. |
| Large text | The system text size at 1.3x or 2.0x; layouts are checked at 1.0x, 1.3x and 2.0x. |
| Commit | A dialog's or screen's one primary action. |
| 6T | The owner's OnePlus 6T (Android 11), the main test phone. |
| 9 Pro | The owner's OnePlus 9 Pro (Android 14, API 34), the second test phone. |

## 1. Purpose and jobs

ScanKnife+ is a personal-use fork of PaperKnife+, a Kotlin and Jetpack Compose PDF toolkit, that adds OpenScan's document scanner, ported from Dart to Kotlin. It scans documents with the camera and edits PDFs on the phone, offline, and keeps the results as plain files in a folder the owner syncs with Syncthing.

### D-R15 · Jobs and how often

**Rule:** The jobs below are done as often as each row says. How often each PDF tool is used is open (R135).

**Why:** app-register-layout orders Home and every list, and scores route cost, from these frequencies.

**Values:**

| Job | How often |
|---|---|
| Scan a document | the most frequent job |
| Choose the folder | once |
| Choose the capture mode | once per scan |

**Evidence:** Scan sits in the bar's centre and ranked first in the mockup scoring of 2026-10-16.

**Acceptance:** none: frequencies order the design; they are checked through the layouts that use them (R75, R90, R130).

**Since:** 2026-12-10 · owner · agreed rewording

### Q-R135 · How often each tool is used

**Rule:** How often is each PDF tool used?

**Default:** none proposed: no source says, and the owner's answer of 2026-12-10 left it open.

**Why:** app-register-layout orders the catalog's sections and rows by it, and leaves route cost unscored without it.

**Since:** 2026-12-10 · builder · own words

### D-R16 · Personal use

**Rule:** ScanKnife+ is for the owner's personal use. Copyright is handled by crediting the original creators (R112) and keeping their licences in `NOTICE.md` (R20).

**Acceptance:** none: a scope boundary, checked through R112 and R20.

**Since:** 2026-10-09 · owner · migrated

## 2. Principles and platform

### O-R17 · Offline and de-googled

**Rule:** The app works offline, uses no Google service or cloud backup, and declares no `INTERNET` permission. Documents leave the phone only as plain files in the folder.

**Why:** The owner wants a de-googled, offline-first app; documents reach other devices through Syncthing syncing the folder.

**Evidence:** `AndroidManifest.xml` declares only `CAMERA`; checked 2026-12-10.

**Acceptance:** The merged manifest declares no `INTERNET` permission, and no dependency pulls in Google Play services.

**Not:** An LLM or online OCR service: see R125.

**Since:** 2026-10-11 · owner · migrated

### O-R18 · Device-agnostic camera

**Rule:** Every camera choice works on any Android device and is never tuned to one phone model.

**Why:** The 6T is only the test device; tuning to it would break other phones.

**Acceptance:** none: a design principle applied when each camera change is reviewed, not one measurable behaviour.

**Since:** 2026-10-11 · owner · migrated

### D-R19 · Permissions

**Rule:** The app requests only `CAMERA`, and asks for it when the scanner opens, not when the app starts.

**Evidence:** `AndroidManifest.xml:7`; checked 2026-12-10.

**Acceptance:** The merged manifest lists only `CAMERA`, and a fresh install shows no permission prompt until the scanner is opened.

**Not:** OpenScan's camera permission at app start.

**Since:** 2026-10-09 · owner · migrated

### D-R20 · Licences

**Rule:** ScanKnife+ is GPL-3.0-or-later, and `NOTICE.md` carries the licences of the code it includes, as the rows below say. Code from PaperKnife (AGPL-3.0) is reimplemented, never copied.

**Values:**

| Source | Licence | In `NOTICE.md` |
|---|---|---|
| PaperKnife+ | GPL-3.0-or-later | named |
| OpenScan | BSD-3-Clause | full text |
| Dart SDK `sort.dart` | BSD-3-Clause | named |
| Dart `image` package 4.2.0 | MIT | full text |

**Evidence:** CI checks that the root `NOTICE.md` and `NOTICES` copies mirror the app's assets (since #62).

**Acceptance:** The CI mirror check passes, and `NOTICE.md` contains each row's licence text as the row says.

**Since:** 2026-10-11 · owner · migrated

### D-R21 · App identity

**Rule:** The app is named ScanKnife+ with applicationId `com.haziaferi.scanknifeplus`. New code goes under `com.haziaferi.scanknifeplus.*`; the upstream Kotlin package `com.paperknifeplus.app` is renamed in a change of its own, not yet made.

**Evidence:** `app/build.gradle.kts`; the two source packages exist side by side, checked 2026-12-10.

**Acceptance:** The built APK's package is `com.haziaferi.scanknifeplus` and its label is "ScanKnife+".

**Since:** 2026-10-13 · owner · migrated

### D-R22 · App backup

**Rule:** Android backup is off: `allowBackup="false"`, with every domain excluded.

**Evidence:** `AndroidManifest.xml:14`; checked 2026-12-10.

**Acceptance:** The merged manifest has `allowBackup="false"` and the backup rules exclude every domain.

**Since:** 2026-10-13 · owner · migrated

### D-R23 · Languages

**Rule:** The app is in English and Italian. The Italian uses the informal tu form, and Android 13+ offers a per-app language. The folder name "Scan sources" stays English in both, as it is a real folder on disk.

**Evidence:** #68 added `values-it` with every string and `generateLocaleConfig`.

**Acceptance:** Every string in `values/strings.xml` has an Italian entry in `values-it/strings.xml`.

**Since:** 2026-10-27 · owner · migrated

## 3. Scanner engine

### D-R25 · OpenScan parity

**Rule:** The scanner's primitives, contours, filters, perspective crop and live logic in `:scanner-core` give output bit-identical to OpenScan, except where R27 and R28 replace OpenScan's behaviour. Parity is measured against the parity fixtures generated from OpenScan commit `841d25ace0c9634b9919ac5da44a866e411c17cf` with Dart 3.13.5.

**Evidence:** The Kotlin tests compare bytes, SHA-256 for large buffers, and shortest round-trip doubles; mutation checks (Otsu 32-bit overflow, `Math.round`, a stable sort for `dartSort`, the previous quad ignored or never forgotten) each make tests fail.

**Acceptance:** `./gradlew :scanner-core:test` passes against the parity fixtures.

**Since:** 2026-10-10 · owner · migrated

### D-R136 · OpenScan quirks fixed

**Rule:** The Android-side quirks of OpenScan in the rows below are fixed, and the scanner's output stays as R25 says.

**Values:**

| OpenScan quirk | ScanKnife+ |
|---|---|
| Colons in file names | ASCII names (R47) |
| A name taken is overwritten | a numbered suffix (R47) |
| The whole cache is wiped | only the files of one scan are deleted |
| Saves to a hard-coded Downloads path | saves to the chosen folder (R56) |
| Camera permission asked at app open | asked when the scanner opens (R19) |
| The shutter blocked while a shot encodes | the shutter stays available |

**Evidence:** Android layer decisions, 2026-10-09.

**Acceptance:** `ScanSessionTest` passes, and a second shot can be taken while the first still encodes.

**Since:** 2026-10-09 · owner · migrated

### D-R26 · Dart behaviours kept

**Rule:** Kotlin code in `:scanner-core` reproduces each Dart behaviour in the rows below, so that R25 holds.

**Values:**

| Dart behaviour | Kotlin |
|---|---|
| `round()` rounds ties away from zero; `round`, `floor`, `toInt` throw on NaN or infinity | `dartRound`, `dartFloor`, `dartToInt` |
| `double.clamp` uses `compareTo`, so NaN clamps to the upper bound | `dartClamp`, never `coerceIn` on doubles |
| `int` is 64-bit | `Long` for products and sums past 2^31 (Otsu `wB * wF`, histogram sums) |
| `Uint8List` is unsigned | read with `u8()`, write with `setU8()` |
| `List.sort` is unstable (insertion sort to 33 elements, then dual-pivot quicksort) | `dartSort` wherever OpenScan sorts |
| `ValueNotifier` fires only for a different instance | the same in the live logic |

**Acceptance:** Replacing any row's Kotlin with the Kotlin default makes a parity test fail.

**Since:** 2026-10-09 · builder · migrated

### D-R27 · Document detection

**Rule:** Detection runs OSS-DocumentScanner's outline search first and OpenScan's as the fallback.

**Evidence:** On the hand-marked answer key of 29 photos, with outlines scored on 23, the combination finds 16 against OpenScan's 14 (#58, `docs/scanner-bench/`); the speed pass kept its output bit-identical.

**Acceptance:** The scanner benchmark's detector identity check against the recorded quads passes.

**Since:** 2026-10-23 · owner · migrated

### D-R28 · Auto-capture timing

**Rule:** Auto-capture fires on the thresholds in the rows below.

**Values:**

| Case | Value |
|---|---|
| Page counts as stopped | motion under 2% per second |
| Capture fires | 1.35 s after the page slides in and stops |
| Shake of 3-4% | no auto-capture |
| Two documents in view | flicker between them left as it is |

**Evidence:** Retuned in #57 from the OSS-DocumentScanner comparison (`docs/scanner-bench/`). Not checked: whether OpenScan's quirk of raising the "imminent" cue from the first stable frame survived the retune.

**Acceptance:** On the 6T a page held still is captured 1.35 s after it stops moving, and a page shaking 3-4% is never captured.

**Not:** A 1.5 s hold: the critique proposed it on 2026-11-21, and the owner kept the accepted 1.35 s.

**Since:** 2026-11-21 · owner · migrated

### D-R29 · Book split

**Rule:** In Book mode one landscape shot of two facing pages is split at the centre of the detected spread into two pages, left then right. The split line can be moved in Review, and each page keeps its own copy of the original.

**Evidence:** #35 added the split and `resplitBook`; `document.json` records spread, split, side, turns and shot.

**Acceptance:** `BookCaptureTest` passes: one Book shot is stored as two pages, left then right, each with its own original, and a moved split line re-splits both.

**Not:** OSS-DocumentScanner's gutter finder: it scored worse than the fixed centre (#56).

**Since:** 2026-10-23 · owner · migrated

## 4. Capture

### D-R30 · Capture modes

**Rule:** The scanner has the three capture modes in the rows below, and every mode ends in Review (R44).

**Values:**

| Mode | Behaviour |
|---|---|
| Single page | one shot, then Review |
| Multi page | keeps capturing until Done, then Review |
| Book | one shot of two facing pages split by R29 |

**Acceptance:** The mode band offers the three modes; Single page and Book reach Review after one shot, Multi page after Done.

**Since:** 2026-10-16 · owner · migrated

### D-R31 · Mode lock

**Rule:** The capture mode is locked after the first shot of a scan.

**Acceptance:** After one shot the mode band shows the chosen mode and the others cannot be selected.

**Since:** 2026-10-17 · owner · migrated

### D-R32 · Camera lens

**Rule:** The scanner uses the cameras in the order of the rows below, and offers no lens switch.

**Values:**

| Order | Camera | Outline |
|---|---|---|
| 1 | back camera | yes |
| 2 | external camera | yes |
| 3 | front camera, only when there is no back or external camera | no, manual capture |

**Acceptance:** `LensPolicyTest` passes: a back camera opens first, then an external one, and a front camera only when there is neither, without live detection.

**Not:** A lens switch button.

**Since:** 2026-10-13 · owner · migrated

### D-R33 · Image sizes

**Rule:** Stills are captured at the sensor's full resolution at its native aspect, and stored at the sizes in the rows below. Originals are kept by default.

**Values:**

| Image | Long edge | JPEG quality |
|---|---|---|
| Still from the camera | full sensor | 95 |
| Stored page | at most 2400 px | 85 |
| Original | at most 3200 px | 80 |

**Evidence:** `STILL_JPEG_QUALITY = 95` in `ScanCameraController.kt:84`; `PAGE_MAX_EDGE` and `ORIGINAL_MAX_EDGE` in `StoredImage.kt:14,18` (`:scanner-core`); checked 2026-12-10. A stored page gives OCR about 205 DPI on A4 (`docs/research/ocr-resolution.md`).

**Acceptance:** A captured page's stored image is at most 2400 px and its original at most 3200 px on the long edge.

**Since:** 2026-10-11 · owner · migrated

### D-R34 · Flash and zoom

**Rule:** Stills are taken with the flash off; the torch is a toggle. A tap on the picture focuses at that point, and a pinch zooms.

**Acceptance:** Stills are taken with the flash off, the torch toggles on and off, a tap focuses at the tapped point, and a pinch zooms.

**Since:** 2026-10-11 · owner · migrated

### D-R35 · Camera lifecycle

**Rule:** The camera is released when the app pauses, waiting at most 1 s for it to close, and the scanner screen is locked to portrait. Tablets that ignore the portrait lock at target SDK 37 are left as they are.

**Evidence:** #36 (release on pause, device run on the 6T); `CLOSE_WAIT_MS = 1_000L` in `ScanCameraController.kt:90`.

**Acceptance:** `CameraLifecycleTest`, `CloseWaitTest` and `HoldPortraitTest` pass: the camera closes on pause within 1 s, and the scanner holds portrait.

**Since:** 2026-10-28 · owner · migrated

### D-R36 · Auto-capture

**Rule:** Auto-capture is on by default and the choice is remembered. While it waits the shutter is drawn active and a ring on the shutter fills over the hold; the capture fires when the ring closes. The "holding steady" cue follows a real steadiness signal and is hidden when auto-capture is off.

**Evidence:** #87 (ring), #27 (cue and preference); 6T device run 2026-11-26.

**Acceptance:** On a fresh install auto-capture is on; turned off, it stays off after a restart and the steadiness cue is hidden; while it waits, the ring fills and the capture fires as it closes.

**Since:** 2026-11-26 · owner · migrated

### D-R37 · Scanner overlay

**Rule:** The capture modes sit in a top band under the close, Auto and torch row, and the picture keeps its size and place. Everything drawn over the picture sits on the camera colour at 75%, and the footer under the shutter is solid. Failure banners come before the hold and low-light cues.

**Values:**

| Element | Look |
|---|---|
| Mode band, close, Auto off, torch off, hold steady, low light | camera colour at 75% behind them |
| Selected mode | filled, like Auto on |
| Footer under the shutter | solid |
| Outline and Book split line | the palette's colours |

**Evidence:** #87 on the 6T: the band covers 4 dp of the picture at 1.0x and 58 dp at 2.0x. Contrast measured in `wt/_briefs/layout/l7-measure/contrast.txt`: at least 5.67:1 over a white page in every palette, Rose the lowest.

**Acceptance:** Text and icons over the picture reach at least 4.5:1 over a white page in every palette (R72), and Retry and Dismiss stay above the footer at 2.0x.

**Not:** The modes in the footer with the picture moved up, and an 80% backing: the owner chose the design skill's answer.

**Since:** 2026-11-26 · owner · migrated

### D-R38 · Failed shot

**Rule:** A shot that fails offers a retry.

**Acceptance:** A shot that fails shows a retry, and the retry takes a new shot.

**Since:** 2026-10-11 · owner · migrated

### D-R39 · Camera turned off

**Rule:** When the camera permission is refused, the scanner shows the wording below with a button that opens the app's settings. In low light the scanner shows a low-light hint.

**Values:**

| Case | Text |
|---|---|
| Permission refused | "The camera is turned off for ScanKnife+. Allow it under Permissions in the app's settings." |

**Acceptance:** With the camera permission refused, the scanner shows the row's text and a button that opens the app's settings.

**Since:** 2026-10-17 · owner · migrated

### D-R40 · Leaving the scanner

**Rule:** Leaving the scanner with pages not yet saved, or pressing Back from an edited Single page, opens the "Save the scan?" dialog with the words in the rows below. "Save scan" keeps the pages in the app.

**Values:**

| Case | Element | English | Italian |
|---|---|---|---|
| Both | Title | "Save the scan?" | "Salvare la scansione?" |
| Both | Body | "%d page isn't a PDF yet. Save the scan to finish it later, or discard it." (plural to match) | "%d pagina non è ancora un PDF. Salva la scansione per finirla dopo, oppure eliminala." |
| Both | Commit, filled | "Save scan" | "Salva la scansione" |
| Leaving the scanner | Cancel | "Keep scanning" | "Continua a scansionare" |
| Leaving the scanner | Destructive, red | "Discard" | "Elimina" |
| Back from an edited Single page | Cancel, stays on the edit screen | "Keep editing" | "Continua a modificare" |
| Back from an edited Single page | Destructive, red: discards the page, returns to the camera | "Retake" | "Rifai la scansione" |

**Evidence:** #84.

**Acceptance:** Each case's dialog shows its row's words in each language.

**Since:** 2026-11-25 · owner · migrated

### D-R41 · Detected outline kept

**Rule:** The outline detected at capture is saved with the page, so Crop starts from it.

**Acceptance:** A page captured with an outline opens Crop on that outline.

**Since:** 2026-10-17 · owner · migrated

## 5. Review and save

### D-R42 · Page sizes

**Rule:** A scan saves to one of the page sizes in the rows below.

**Values:**

| Size | Page |
|---|---|
| A4 | 21.0 × 29.7 cm |
| Letter | 8.5 × 11 in |
| Fit | the image's own aspect at A4's long edge, with no margin |

**Evidence:** `PdfPageSize` in `scanner-core/.../export/PdfExport.kt:32`; checked 2026-12-10.

**Acceptance:** A Fit page's long edge equals A4's and its aspect equals the image's.

**Since:** 2026-10-15 · owner · migrated

### I-R43 · Default page size

**Rule:** The Save dialog opens on A4.

**Evidence:** `PdfPageSize.DEFAULT = A4`, `PdfExport.kt:51`; checked 2026-12-10. The handoff asked the owner whether A4 should be the default and no answer is recorded.

**Since:** 2026-12-10 · builder · own words

### D-R44 · Review

**Rule:** Every capture mode ends in Review. Review's row shows the shown page, its neighbours, "All N pages" and Add page; dragging up the row opens a sheet with every page in a grid, Add page as its last tile. Review's arrows only change the page; a page moves with "Move page earlier" and "Move page later".

**Acceptance:** Review shows the row described in every mode; dragging the row up opens the all-pages sheet with Add page last; the arrows change only the shown page.

**Not:** Moving pages by dragging: see R76.

**Since:** 2026-11-01 · owner · migrated

### D-R45 · Page edits in Review

**Rule:** Each page can be rotated, re-cropped, filtered and deleted, and every edit can be undone; a delete is followed by Undo. Rotation is relative to the kept original, and page labels move with their pages.

**Acceptance:** `PageEditingTest` passes: a filter or re-crop can be undone, and a rotation is measured from the original.

**Since:** 2026-10-13 · owner · migrated

### D-R141 · Done in the scan flow

**Rule:** In Review, Done sits bottom-right; in the scanner, the shutter sits centred between the page stack and Done. In OLED the thumbnails in Review's row are dimmed and framed in the surface colour, so they do not outweigh Done.

**Evidence:** `ReviewScreen.kt:143,525`, `ScannerScreen.kt:128`; mockup choices of 2026-10-16.

**Acceptance:** In OLED, Review's thumbnails are drawn dimmed, and Done sits at the bottom right.

**Since:** 2026-10-16 · owner · migrated

### D-R46 · Check crop

**Rule:** Done in Review counts as confirming every page's crop. A page whose detection fell back to the whole frame shows a "Check crop" mark, as do both pages of a Book shot with no outline; rotating or filtering keeps the mark, and cropping clears it.

**Acceptance:** `CheckCropTest` passes.

**Not:** A mark on the thumbnails.

**Since:** 2026-10-26 · owner · migrated

### D-R47 · Document names

**Rule:** A new scan is named `scanknife-scan-YYYY-MM-DD-HHmmss` in local time, in ASCII; a name already taken gets `-2`, `-3` and so on.

**Evidence:** `ScanLibrary.kt:739`; checked 2026-12-10.

**Acceptance:** A scan made at 14:30:05 on 10 October 2026 is named `scanknife-scan-2026-10-10-143005`.

**Not:** OpenScan's `ScanKnife-YYYY-MM-DD-<epoch ms>` scheme.

**Since:** 2026-10-13 · owner · migrated

### D-R48 · Save dialog

**Rule:** The scanner's Save dialog offers Page size, Language and Reading, each a segmented control (R78), and a password. An empty password means none. Each choice's heading sits 8 dp from its control and 16 dp from the group above; the dialog scrolls and its buttons stay in place.

**Evidence:** #86 (6T at 1.0x and 2.0x, and as a 320 dp phone).

**Acceptance:** `SaveDialogTest` passes, and at 2.0x on a 320 dp phone the dialog scrolls while its buttons stay in place.

**Since:** 2026-11-25 · owner · migrated

## 6. OCR

### D-R49 · OCR settings

**Rule:** OCR runs with the settings in the rows below.

**Values:**

| Setting | Value |
|---|---|
| Engine | the owner's Tesseract4Android fork (`com.github.haziaferi`), pinned, bumped by PR |
| Model | `tessdata_fast` |
| Resolution | 200 DPI of the page size chosen in Save; Fit uses A4's long edge |
| Input | a contrast-stretched grey copy of the stored page, whatever the PDF's filter |
| Crop | the user-confirmed crop (R46) |
| Rotation | OSD, turning a page only at confidence 3 or more |
| Words kept in the PDF | all |
| Words kept in the .txt | confidence above 40 |
| Handwriting warning | mean word confidence under 55 |

**Evidence:** `docs/ocr-bench/questions.md` and `results.md`: on the 6T, 200 DPI missed 4.96% of words against 6.45% at 300; the stored page reads almost as well as a full-resolution copy (receipt CER 1.4% against 1.1%); OSD floor 2 made no wrong turn, 3 leaves a margin.

**Acceptance:** OCR reads the contrast-stretched grey stored page at 200 DPI of the chosen size, keeps every word in the PDF and words above 40 in the .txt, and flags a page whose mean word confidence is under 55.

**Not:** A separate full-resolution grey copy for OCR, 300 or 400 DPI (400 broke reading order), and scaling by x-height (it dropped table blocks).

**Since:** 2026-10-27 · owner · migrated

### D-R50 · OCR language and reading

**Rule:** Each OCR job reads English or Italian, defaulting to the phone's language, and reads in one of the modes in the rows below. The language data (`eng`, `ita`, `osd` from `tessdata_fast`, 17.4 MB) is committed to the app's assets.

**Values:**

| Reading | Label | Tesseract page mode |
|---|---|---|
| Automatic | "Automatic" | PSM 3 |
| Tables | "Tables" | PSM 6 |
| Receipts | "Receipts" | PSM 4 |

**Acceptance:** The APK's assets hold `eng`, `ita` and `osd` from `tessdata_fast`, and each Reading choice sets the page mode its row gives.

**Not:** A "Both" language option: pointless, and it reads worse than one language.

**Since:** 2026-10-26 · owner · migrated

### D-R51 · Make searchable on Save

**Rule:** Review's Save has a "Make searchable" switch, on by default and remembered, with the subtitle "Adds the recognised text so you can search and copy it". While it runs the dialog shows "Reading page 2 of 5…" and Cancel reads "Save without text". Leaving the app finishes the page being read, stops, and resumes on return; after the process dies, the save resumes from the last finished page.

**Acceptance:** With the switch on, Save shows the progress line and Cancel saves the PDF without text; the switch survives a restart; a save killed mid-way resumes from the last finished page.

**Since:** 2026-10-26 · owner · migrated

### D-R52 · Text copy

**Rule:** "Also save the text as .txt" saves the recognised text beside the PDF, its pages separated by a form feed. Saved through the picker, a second picker opens for the .txt, and a failed .txt write there shows no message.

**Acceptance:** With the .txt switch on, a .txt of the PDF's name sits beside it, its pages separated by form feeds.

**Since:** 2026-10-26 · owner · migrated

### D-R53 · Handwriting notice

**Rule:** After a save, pages that look handwritten (R49) are named in a Toast: "Page 3 looks handwritten. Its text may be incomplete or wrong." or "%1$d pages look handwritten. Their text may be incomplete or wrong."

**Acceptance:** Saving a scan with a handwritten page shows the Toast naming that page.

**Since:** 2026-10-26 · owner · migrated

### D-R54 · Text layer

**Rule:** The invisible text layer is drawn with PdfBox and an embedded subset of Liberation Sans.

**Evidence:** `PdfTextLayer.kt`.

**Acceptance:** `InvisibleTextTest` passes, and a saved PDF embeds a Liberation Sans subset for its text layer.

**Not:** Tesseract's own `TessPdfRenderer`.

**Since:** 2026-10-26 · builder · migrated

### D-R55 · Make PDF searchable tool

**Rule:** The "Make PDF searchable" tool (id `searchable`, under Convert) adds a text layer to a PDF or to photos, reading each page at 200 DPI of its real size. It skips pages that already have text unless "Redo pages that already have text" is on; a redo removes only the page's old invisible text (render mode 3) before adding the new layer.

**Values:**

| Element | Text |
|---|---|
| Title | "Searchable text for scanned PDFs and photos" |
| Empty screen's top bar | "Choose images" |
| Run button | "Make searchable" |
| Done headline | "PDF made searchable" |
| Report | "%d pages read." / "%d pages already had text and were kept as they were." |
| Output | `<name>-searchable.pdf`, or `images-searchable.pdf` from photos |

**Evidence:** #64, #65, #66. A redo strips forms drawn only by this page in place and copies forms drawn elsewhere for this page (copy-on-write).

**Acceptance:** `SearchablePdfTest` and `SearchableViewTest` pass: a page with text is kept unless Redo is on, and a redo leaves no old render-mode-3 text on the page.

**Not:** Clearing a shared form in place: it would remove text from pages whose new reading found nothing, so a full redo leaves N-1 copies of a form shared by N pages.

**Since:** 2026-10-27 · owner · migrated

## 7. Storage and History

### D-R56 · Folder layout

**Rule:** The folder is a Storage Access Framework tree. Finished PDFs sit at its top level, and each scan's page images and originals sit in a visible `Scan sources/<name>/` subfolder.

**Evidence:** Storage layer from #38; `docs/research/storage-model.md`.

**Acceptance:** `ScanFolderTest` passes: a scan saved into the folder is a PDF at its top level, with its images in `Scan sources/<name>/`.

**Not:** All-files access, as Markor uses: the folder is reached through the Storage Access Framework only.

**Since:** 2026-10-13 · owner · migrated

### D-R137 · Scan library records

**Rule:** Each scan is a folder of its page images and a `document.json` record, read and written as plain files. A scan saved also adds a History entry.

**Evidence:** `ScanLibrary.kt:52`.

**Acceptance:** A saved scan's folder holds its pages and a `document.json` that a restart reads back.

**Not:** Room or KSP: plain files need no schema migration.

**Since:** 2026-10-09 · owner · migrated

### D-R57 · Saving with no folder

**Rule:** With no folder chosen, scans and tool results save to the app's private storage (`filesDir`) with no picker. The commit stays the primary button, and a smaller "Save elsewhere…" opens the system picker. History and Home's folder bar say "Saved in the app until you choose a folder".

**Why:** Uninstalling deletes the app's private files and backup is off (R22), so the user is told where the files are.

**Evidence:** #88.

**Acceptance:** `SavedFilesTest` passes; with no folder, a tool's commit saves without opening a picker.

**Since:** 2026-11-26 · owner · migrated

### D-R58 · Saving with a folder

**Rule:** With a folder chosen, tools save straight into it, and "Save elsewhere…" stays as the secondary choice. A file saved elsewhere is not copied into the folder. Scans save into the folder as before.

**Evidence:** #88.

**Acceptance:** With a folder, a tool's commit writes into the folder without a picker.

**Not:** The picker for every save followed by an automatic copy into the folder: with no folder saving straight into the app (R57), choosing a folder would bring the picker back.

**Since:** 2026-11-26 · owner · migrated

### D-R59 · Choosing a folder

**Rule:** Choosing a folder moves every file kept in the app into it: each file is copied first, and the app's copy is removed once the folder has it. "Move to folder" on Home's folder bar and at the top of History opens Folder setup. A copy that was stopped or killed reruns at the next launch.

**Evidence:** #88; the pending copy is recorded in the `CopyPending` preference.

**Acceptance:** `AppFolderMoveTest` passes: after a folder is chosen every kept file is in it and the app's copy is gone, and an interrupted move finishes at the next launch.

**Not:** Moving files one by one.

**Since:** 2026-11-26 · owner · migrated

### D-R60 · Working copy

**Rule:** While a scan is captured or edited, the app holds a working copy in `filesDir/scans`. Writing the scan back deletes page files the edit made obsolete.

**Acceptance:** Editing a scan and saving it leaves no page file that the edit made obsolete.

**Since:** 2026-10-15 · owner · migrated

### D-R61 · Sync conflicts

**Rule:** A Syncthing `.sync-conflict` copy is merged, and the losing version is kept under a fixed suffix. History labels such files "Conflict copy", and they are left out of the recent-files list.

**Acceptance:** `SyncConflictTest` passes, and History labels a conflict copy "Conflict copy" and leaves it out of the recent list.

**Since:** 2026-10-17 · owner · migrated

### D-R62 · Folder out of reach

**Rule:** When the folder cannot be reached, saving a scan opens a dialog offering "Not now", "Save elsewhere" and "Choose the folder again". A tool saves its output in the app instead, and the folder bar reads "Can't reach" and the folder's name.

**Evidence:** `scan_folder_blocked_choose` and `folder_bar_unreachable` in `strings.xml`; the old failed-copy message `tool_copy_failed` is gone (#88); checked 2026-12-10.

**Acceptance:** With the folder out of reach, saving a scan shows the dialog with its three choices, and `SaveTargetTest` passes for tools.

**Since:** 2026-11-26 · owner · migrated

### D-R63 · History

**Rule:** History keeps its entries across restarts, as the rows below say. A row whose file cannot be opened is removed.

**Why:** Android caps persisted grants (128 before Android 11, 512 after).

**Values:**

| Case | History lists |
|---|---|
| No folder | the files kept in the app, and picker saves |
| A folder | the folder's listing, and picker saves |
| Picker saves | the newest 100, with their grants persisted; older grants are released |
| A file in the folder that is not a scan | tagged "Tool output" |

**Evidence:** #88.

**Acceptance:** `SavedHistoryTest` passes: after a restart History lists what each row gives, and keeps at most 100 picker saves.

**Not:** A retention setting: removed on 2026-10-13. The subtitle "Files made in this session".

**Since:** 2026-11-26 · owner · migrated

### D-R64 · Deleting and clearing History

**Rule:** A file kept in the app has Delete in its History row, with a confirmation (R82). Settings' "Clear history" removes picker saves from the list and releases their grants, keeps files kept in the app listed, and says so in its confirmation. It never deletes a file.

**Why:** History is the only way to reach files kept in the app.

**Acceptance:** Delete on a kept file asks first, then deletes it; "Clear history" leaves kept files listed and deletes no file.

**Since:** 2026-11-26 · owner · migrated

### D-R134 · History search

**Rule:** History has a search over file names and filter chips; both scroll with the rows.

**Values:**

| Element | Text |
|---|---|
| Field | "Search file names" |
| Clear | "Clear search" |
| No match | "No file names match “%1$s”." |

**Evidence:** `HistoryView.kt:137-234`, `history_search*` in `strings.xml`; checked 2026-12-10.

**Acceptance:** Typing in History's search narrows the rows to matching file names, and no match shows the row's text.

**Since:** 2026-10-17 · owner · migrated

### D-R65 · Folder setup

**Rule:** Folder setup's example list sits under an "Example" label, with one neutral bullet colour and plainly sample names. Its "Not now" reads "Not now · keep files in the app".

**Acceptance:** `FolderExampleTest` passes.

**Since:** 2026-11-26 · owner · migrated

### D-R66 · Files kept in the app as tool input

**Rule:** A read-only "ScanKnife+" location in the system picker (a `DocumentsProvider`) lists the files kept in the app, so every tool, Merge's multi-select included, can take them. It shows only while a finished file is kept in the app, never sets the Recent or search flags, and is local only. With no folder, the empty tool screens list the newest PDFs kept in the app.

**Why:** The system picker cannot see `files/saved/`, so without it a kept file reaches a tool only one at a time from History. Without the flags, kept files never surface unasked in another app's Recent view.

**Values:**

| Case | Text |
|---|---|
| First step, no folder | "From the files kept in the app or anywhere on this phone" |
| A chosen input gone | "This file is no longer there." |

**Evidence:** #89; a document id is the index row's UUID, never the file name.

**Acceptance:** `KeptFilesProviderTest` and `KeptToolInputTest` pass.

**Not:** Writing, renaming or deleting through the location.

**Since:** 2026-11-27 · owner · migrated

### D-R67 · Home's recent files

**Rule:** Tapping a file on Home that is not a PDF opens History.

**Acceptance:** Tapping a recent file on Home that is not a PDF opens History.

**Since:** 2026-10-13 · owner · migrated

## 8. Layout and visual system

### O-R68 · Target-size ladder

**Rule:** Every control takes exactly one of the four steps in the rows below, and one hierarchy group always uses the same step.

**Why:** Peers never differ in size; the steps extend the mockup tiers of 2026-10-16 with a 24 dp floor for dense controls.

**Values:**

| Step | Drawn height | Hit area | Who uses it |
|---|---|---|---|
| T1 Commit | 56 dp | 56 dp | the screen's one primary action: the bottom primary button, the bar's Scan, the shutter (drawn larger, never below 56) |
| T2 Act | 48 dp | 48 dp | secondary actions and navigation: top-bar icons and Back, bottom-bar tabs, tabs, segments, list and option rows, dialog buttons, Import photos, Open PDF, viewer arrows, crop handles |
| T3 Inline | 40 dp | 48 dp, at least 8 dp from the next target | tertiary actions in a card or line: Change, See all, text links, chips, the password toggle, a tip card's close |
| T4 Dense | 24 dp | 24 dp, no other target within a 24 dp circle around its centre | only controls inside a page tile or dense grid: the selection disc, the tile's zoom |

**Evidence:** `ui/theme/Targets.kt` (#79).

**Acceptance:** `TargetChecks` passes on every screen at 1.0x and 2.0x: each clickable is at least its step and 24 dp, and no hit areas overlap.

**Not:** A flat 48 dp minimum for every target.

**Since:** 2026-11-21 · owner · own words

### D-R69 · Applying the steps

**Rule:** The steps of R68 apply as the rows below say.

**Values:**

| Case | Rule |
|---|---|
| Large text | a control grows with its text, never below its step; peers in a row grow together to the tallest |
| Same role | the same step on every screen: every bottom primary is T1, every file card's Change is T3 |
| One screen | nothing outweighs the screen's T1 |
| Neighbours | hit areas never overlap; they may touch; T3 and T4 keep their spacing |
| Floor | 24 dp for every target; only T4 reaches it |
| Code | steps are named theme values, never dp literals |

**Evidence:** #79.

**Acceptance:** `TargetChecks` and `DialogTextScaleTest` pass at 1.0x and 2.0x.

**Since:** 2026-11-21 · owner · own words

### D-R70 · Text styles

**Rule:** Every text style comes from `Type.kt` in Plus Jakarta Sans, and no text is under 12 sp. `Type.kt` defines every Material style in use, and the app's own styles are named (`CameraText`, `DocumentText`, `PageNumberText`, `WordmarkText`).

**Evidence:** #82; `documentContent()` is exempt, as it draws a document's own text.

**Acceptance:** A test finds no style under 12 sp, and buttons render in Plus Jakarta Sans.

**Since:** 2026-11-24 · owner · migrated

### D-R71 · Large text

**Rule:** Text follows the system text size. At 2.0x on a 320 × 640 dp screen everything on every screen is reachable, and nothing on any screen scrolls sideways. A tool's file card and choices scroll with its pages, and no label breaks inside a word.

**Acceptance:** `LargeTextLayoutTest` reaches every control at 2.0x on 320 and 384 dp widths.

**Since:** 2026-11-25 · owner · migrated

### D-R72 · Contrast

**Rule:** Text meets the contrast in the rows below.

**Values:**

| Text | Minimum |
|---|---|
| All text | WCAG AA |
| Navigation and button labels | 7:1 |
| Text over the live camera | 4.5:1 over a white page |

**Evidence:** The scanner's mode labels measured 3.31:1 before #87's backing (R37).

**Acceptance:** `CameraContrastTest` passes, and a contrast check of every screen finds navigation and button labels at 7:1 or more and all other text at AA or more.

**Since:** 2026-11-21 · owner · migrated

### D-R73 · Palettes and themes

**Rule:** Settings offers three palettes, Still Water (the default), Rose and Graphite Scholastic, each in a Light and an OLED theme. The blue palettes use a blue accent, and no surface is pure black or pure white. The accent is kept to Scan and the active tab; tool rows and tags are accent-free.

**Evidence:** #42 (theme and tokens).

**Acceptance:** Settings offers the three palettes in Light and OLED, a fresh install opens on Still Water, and no theme colour is `#000000` or `#FFFFFF`.

**Not:** A grey dark theme.

**Since:** 2026-10-16 · owner · migrated

### D-R142 · Colours over pages

**Rule:** Paper, ink and redaction fills show the PDF's own content. Marks drawn over a page, such as the selection, the crop frame and its handles, use the palette's Light accent in both themes, since pages are light.

**Evidence:** `Tool.kt:922`; variants page answers of 2026-11-01.

**Acceptance:** In the OLED theme the crop frame is drawn in the Light theme's accent.

**Since:** 2026-11-01 · owner · migrated

### D-R74 · Dialog titles at large text

**Rule:** At large text a dialog's title shrinks just enough to keep its longest word whole, and never below the dialog's body text size.

**Acceptance:** `DialogTextScaleTest` passes: at 2.0x every dialog title keeps its longest word whole, at no less than the dialog's body text size.

**Since:** 2026-11-24 · owner · migrated

### D-R75 · Bottom bar

**Rule:** The bottom bar holds Home, Scan and History, with Scan in the centre. Unselected tabs are Medium weight and the selected one Bold. History's bar has no back arrow.

**Acceptance:** The bottom bar shows Home, Scan and History, Scan in the centre; the selected tab is Bold and the others Medium.

**Not:** A floating Scan button.

**Since:** 2026-11-24 · owner · migrated

### D-R130 · Home's scan card

**Rule:** Home has a large scan card. Its upper part (icon, title, subtitle) is one T1 target that opens the scanner, with the icon tile in the scan accent and a trailing chevron; "Import photos" and "Open PDF" are T2 buttons of their own below it, so no target nests in another.

**Values:**

| Element | Text |
|---|---|
| Title | "Scan a document" |
| Subtitle | "Pages, receipts or a book spread" |
| TalkBack | "Scan a document, Pages, receipts or a book spread", role Button |

**Evidence:** #85; `home_scan_title`, `home_scan_subtitle` in `strings.xml`.

**Acceptance:** TalkBack reads the card as one button with the label above, and a tap anywhere on its upper part opens the scanner.

**Not:** Only a + button with a card in Tools.

**Since:** 2026-11-25 · owner · migrated

### D-R76 · Moving pages

**Rule:** Pages are moved with arrows, never by dragging.

**Why:** A long-press drag would collide with touch and hold on a miniature (R79).

**Acceptance:** Every page move is made with arrows, and no screen moves a page by dragging.

**Not:** Dragging pages.

**Since:** 2026-11-21 · owner · migrated

## 9. Shared components

### D-R77 · Mode controls

**Rule:** A tool that holds two different jobs uses tabs; a choice of how to do one job uses a segmented control (R78). Tabs stay on every step of every mode, and a mode's named steps sit under them.

**Values:**

| Tool | Control |
|---|---|
| Links | tabs "Remove links" and "Add a link" |
| Split | a segmented control of its three ways |

**Acceptance:** Links shows its two tabs on every step, and Split its three ways on a segmented control.

**Since:** 2026-11-01 · owner · migrated

### D-R78 · Small single choices

**Rule:** Every choice of 2-3 short options uses the segmented control, in one row at one height. The segments stack as full-width rows whenever a label does not fit one line, and labels are shortened so they fit one row at 1.0x and 1.3x where they can.

**Values:**

| Where | Choice |
|---|---|
| Split | its modes; bookmark levels |
| Crop | All pages / Page range |
| Filters | All pages / Page range |
| Remove links | Pages; Links to remove |
| Redact | Black / White |
| PDF to images | Format; Quality |
| Images to PDF | page size |
| Make searchable, scanner Save | Language; Reading |
| Scanner Save | Page size |

**Evidence:** `SegmentedChoice.kt`; #86 moved PDF to images, Images to PDF, Make searchable and the Save dialog onto it. Reading's labels stay whole and stack on a 320 dp phone, as no shortening fits.

**Acceptance:** `LargeTextLayoutTest` at 2.0x in English and Italian: each choice is one row or full-width stacked rows, never wrapped segments.

**Not:** Chips for these choices.

**Since:** 2026-11-25 · owner · migrated

### D-R79 · Page viewer and page grid

**Rule:** A screen that shows one page uses the page viewer, "Page N of M" with arrows above the page, the arrows disabled at the first and last page. A screen that needs every page at a glance shows a page grid under it. A tap on a miniature shows that page where there is a viewer and picks it where there is not; touch and hold opens the full-screen page view titled "Page N of <file>", offered to TalkBack as an action, with a one-line hint under the grid the first time.

**Values:**

| Screen | What its miniatures show |
|---|---|
| Crop | the frame on each page |
| Redact drawing | the box count per page |
| Merge | the pages the field names |
| Add a link | pages to link to |
| Split's Pick pages | pages to pick |

**Evidence:** `PageViewer.kt`, `PageGrid`, `PageLightbox.kt`; #83 put the grid in one scroll with the screen at 2.0x.

**Acceptance:** `PageGridBehaviourTest` passes.

**Not:** Page strips that scroll sideways (R71). A separate readable page card.

**Since:** 2026-11-21 · owner · migrated

### D-R80 · Long files in grids

**Rule:** A page grid shows every page up to 15; a longer file shows two rows and "Show all N pages".

**Acceptance:** A 15-page file shows all 15 miniatures; a 16-page file shows two rows and "Show all 16 pages".

**Since:** 2026-11-01 · owner · migrated

### D-R81 · Notes

**Rule:** A note takes one of the three kinds in the rows below. A closed tip stays closed for that tool, and an (i) in the top bar brings it back.

**Values:**

| Kind | Form | Examples |
|---|---|---|
| A fact about what is saved | inline text | "Form fields, comments and bookmarks stay"; the password line |
| A tip that points elsewhere | a tip card in the screen under the file card, closable | Crop's Redact tip; Filters' quality note |
| A warning about content that could leak or be lost | never closable | Redact's images warning; Redact Done's skipped notice; a lost password |

**Evidence:** `ToolTip.kt`, `ToolUtils.kt`.

**Acceptance:** A closed tip stays closed after the tool is left and reopened and comes back with the (i); a warning has no close button.

**Not:** A tip as a pop-up card.

**Since:** 2026-11-01 · owner · migrated

### D-R82 · Confirm dialog

**Rule:** Every step that cannot be undone asks in one shared dialog: a question as title, the warning line, summary rows (what, where it goes, password), then the buttons. In every dialog that has a commit, the commit is the only filled button, in the danger colour when it deletes.

**Evidence:** `DialogButtons.kt` (#84).

**Acceptance:** `DialogChecks` and `DialogTextScaleTest` pass for every dialog.

**Not:** The warning after the summary rows: it scrolled out of view at 2.0x. A separate check screen before Redact applies.

**Since:** 2026-11-24 · owner · migrated

### D-R83 · Commit labels

**Rule:** A tool that saves one PDF labels its commit "<verb> PDF" or the verb with its object; a tool that saves several files names the count. The rows below give each label.

**Values:**

| Tool | English | Italian |
|---|---|---|
| Compress | "Compress PDF" | "Comprimi il PDF" |
| Crop | "Crop PDF" | "Ritaglia il PDF" |
| Grayscale | "Convert to grayscale" | "Converti in scala di grigi" |
| Remove links | "Remove links" | "Rimuovi i link" |
| Protect | "Protect PDF" | "Proteggi il PDF" |
| Repair | "Repair PDF" | "Ripara il PDF" |
| Split, Pick pages | "Extract 1 page" / "Extract 3 pages" | "Estrai 1 pagina" / "Estrai 3 pagine" |
| Delete | "Delete 1 page" / "Delete 3 pages" | "Elimina 1 pagina" / "Elimina 3 pagine" |
| Split, several files | "Split into 6 files" | |
| Merge | "Merge 3 files" | |
| PDF to ZIP | "Convert and save ZIP" | |
| PDF to image | "Convert 1 page to PNG" / "Convert 3 pages to PNG" | "Converti 1 pagina in PNG" / "Converti 3 pagine in PNG" |
| Image to PDF | "Create PDF from 1 image" / "Create PDF from 3 images" | "Crea un PDF da 1 immagine" / "Crea un PDF da 3 immagini" |

**Evidence:** #84, #93. Split's, Delete's, PDF to image's and Image to PDF's labels take their count from `R.plurals.split_extract_pages`, `R.plurals.delete_delete_pages`, `R.plurals.pdf2img_convert_pages_to` and `R.plurals.img2pdf_create_pdf_from_images` (`SplitView.kt`, `DeleteView.kt`, `PdfToImageView.kt`, `ImageToPdfView.kt`), checked 2026-12-11; other counts shown before a commit stay in the card above it.

**Acceptance:** Each tool's commit reads its row's label in each language.

**Not:** "<verb> and save PDF" and "Extract and save PDF".

**Since:** 2026-12-11 · owner · migrated

### D-R143 · Copy

**Rule:** Text the app shows is in sentence case and comes from `strings.xml`. The same action has the same label on every screen.

**Evidence:** Answers on #46, 2026-10-17.

**Acceptance:** none: applied in review of each string.

**Since:** 2026-10-17 · owner · migrated

### D-R84 · New-PDF line

**Rule:** On the commit screens of Compress, Crop, Grayscale, Remove links, Protect, Repair and Split's Pick pages (rows of R83), the line above the button reads "Saves a new PDF. The original stays as it is." ("Salva un nuovo PDF. L'originale resta com'è.").

**Evidence:** These seven views pass `savesNewPdf = true` to `ToolConfigLayout`; Delete does not; checked 2026-12-11.

**Acceptance:** `ToolLabelsTest` passes.

**Since:** 2026-12-11 · owner · migrated

### D-R85 · Done screens

**Rule:** Every Done screen shows a result card with Open and Share beside it. Under the file name a line gives the size in the locale's format and the folder ("1.2 MB · Download"): the folder only when Android reports it, "In the app" for a file kept in the app, the size whenever it is known. A warning about the result sits inside the card above Open and Share, report rows follow the card, and a before-and-after pair sits at the top of the card.

**Values:**

| Tool | Done screen |
|---|---|
| Split | Open opens the first part, with "Share all" beside; every part in the list opens |
| Redact | before and after, then the skipped notice, in the card; the report card under it |
| Remove links | report rows of what was removed |
| Crop, Remove links, Page numbers, Bookmarks' Extract pages | the line under the headline gives the page count ("12 pages") |

**Evidence:** `SuccessView.kt` (#85 added the size and folder line). `CropView.kt`, `LinksView.kt` and `PageNumbersView.kt` pass `R.plurals.scan_pages` as the line under the headline, and `BookmarksView.kt` does after Extract pages; `BookmarksDoneTest` reads "1 page" and "2 pages"; checked 2026-12-11. Not checked: the Split row is not built; `SplitView.kt:307` shows the plain result card, with no "Share all".

**Acceptance:** `ResultPlaceTest` and `ToolScaffoldTest` pass, and on every Done screen Open and Share sit on the result card.

**Not:** A "Saved to folder" line. "Page numbers added successfully" under "Page numbers added": it repeats the headline.

**Since:** 2026-12-11 · owner · agreed rewording

### D-R132 · Done headlines

**Rule:** Each Done headline states the result in the commit's own words, in the past tense: "Links removed" after "Remove links", "PDF cropped" after "Crop PDF", "PDF made searchable" after "Make searchable". A tool whose commit reads only "Save PDF" states its own result instead, and a headline about pages takes the singular when one page was involved. The rows below give each headline.

**Why:** visual-craft's copy rules ask that the result match the button ("Publish", then "Published") and that one thing have one word.

**Values:**

| Tool | Commit | English | Italian |
|---|---|---|---|
| Compress | "Compress PDF" | "PDF compressed" | "PDF compresso" |
| Crop | "Crop PDF" | "PDF cropped" | "PDF ritagliato" |
| Grayscale | "Convert to grayscale" | "PDF converted to grayscale" | "PDF convertito in scala di grigi" |
| Remove links | "Remove links" | "Links removed" | "Link rimossi" |
| Protect | "Protect PDF" | "PDF protected" | "PDF protetto" |
| Repair | "Repair PDF" | "PDF repaired" | "PDF riparato" |
| Split, Pick pages | "Extract 3 pages" | "Page extracted" / "Pages extracted" | "Pagina estratta" / "Pagine estratte" |
| Delete | "Delete 3 pages" | "Page deleted" / "Pages deleted" | "Pagina eliminata" / "Pagine eliminate" |
| Merge | "Merge 3 files" | "Files merged" | "File uniti" |
| PDF to ZIP | "Convert and save ZIP" | "PDF converted to ZIP" | "PDF convertito in ZIP" |
| PDF to image | "Convert 3 pages to PNG" | "Page converted" / "Pages converted" | "Pagina convertita" / "Pagine convertite" |
| Extract images | "Extract images (ZIP)" | "Images extracted" | "Immagini estratte" |
| Image to PDF | "Create PDF from 3 images" | "PDF created" | "PDF creato" |
| Make searchable | "Make searchable" | "PDF made searchable" | "PDF reso ricercabile" |
| Bookmarks | "Save PDF" | "Bookmarks saved" | "Segnalibri salvati" |
| Bookmarks | "Extract pages" | "Page extracted" / "Pages extracted" | "Pagina estratta" / "Pagine estratte" |
| Metadata | "Save PDF" | "Properties updated" | "Proprietà aggiornate" |
| Page numbers | "Save PDF" | "Page numbers added" | "Numeri di pagina aggiunti" |
| Rearrange | "Save PDF" | "Pages rearranged" | "Pagine riordinate" |
| Rotate | "Save PDF" | "Page rotated" / "Pages rotated" | "Pagina ruotata" / "Pagine ruotate" |
| Sign | "Save PDF" | "PDF signed" | "PDF firmato" |
| Unlock | "Save PDF" | "PDF unlocked" | "PDF sbloccato" |
| Watermark | "Save PDF" | "Watermark added" | "Filigrana aggiunta" |

**Evidence:** `values/strings.xml` and `values-it/strings.xml` hold each row; Split, Delete, PDF to image and Rotate read a plural by the pages involved (`SplitView.kt`, `DeleteView.kt`, `PdfToImageView.kt`, `RotateView.kt`), and Bookmarks picks its headline by the commit that ran (`BookmarksView.kt`); checked 2026-12-11.

**Acceptance:** Each tool's Done headline reads its row in each language; `PasswordLineTest`, `SplitViewTest`, `CropViewTest`, `LinksViewTest` and `BookmarksDoneTest` wait for the new headlines.

**Not:** "<action> complete" for every headline (the judged fixes of 2026-11-01). "PDF saved" on every tool whose commit reads "Save PDF": eight screens would say the same thing.

**Since:** 2026-12-11 · owner · agreed rewording

### D-R86 · Password line

**Rule:** When the output keeps the source's password, one wording shows under the file card and on the result card, and only when something will be saved. A tool saving several files reads "Each file keeps this password."

**Values:**

| Tool | Shows it |
|---|---|
| Remove links, Crop, Filters, Merge, Re-edit | yes |
| Delete, Rearrange, Rotate, Split | yes |

**Evidence:** `PasswordLine()` in `Tool.kt` (#74); Delete, Rearrange, Rotate and Split from #78. Not checked: the several-files wording is not in `strings.xml` yet; every tool shows `tool_keeps_password`.

**Acceptance:** `PasswordLineTest` and `KeepProtectionTest` pass.

**Since:** 2026-11-21 · owner · migrated

### D-R87 · File card

**Rule:** A tool screen's file card is small and shows the file's name, Change (T3) and the password line. Add a link has the same file card as Remove links. The tool's action is pinned full width at the bottom (T1).

**Acceptance:** Every tool screen with a chosen file shows its name, Change and, for a protected file, the password line.

**Since:** 2026-11-01 · owner · migrated

### D-R88 · Page-range field

**Rule:** The page-range field has a visible "Pages" label, the text field's own, so TalkBack reads what was typed. It takes the app's existing range syntax.

**Values:**

| Tool | Uses it |
|---|---|
| Crop | yes |
| Merge | yes, per file |
| Remove links | yes |
| Split, By ranges | yes |

**Acceptance:** TalkBack reads the label and the typed range.

**Since:** 2026-11-20 · owner · migrated

### D-R89 · Tool screen margins

**Rule:** A tool's choice sits 16 dp from the screen's edges and its heading 20 dp; the file card and the pages or images sit at 16 dp. A tool's choices scroll with its pages or images.

**Why:** Pinned above the grid, the choices left the pages no room at 2.0x on 320 × 640 dp (R71).

**Evidence:** #86.

**Acceptance:** On a 320 dp screen a tool's choice is 288 dp wide and scrolls with the pages.

**Since:** 2026-11-25 · owner · migrated

## 10. Tools

### D-R90 · Tool catalog

**Rule:** The tool catalog is one list in four headed sections, Edit, Optimize, Secure and Convert, with a search field (R91). The reader's tool sheet shows the open file as a chip above the list. The two tools decided but not yet built join the sections in the rows below.

**Values:**

| Tool | Section |
|---|---|
| Filters | Optimize |
| Redact | Secure |

**Evidence:** `ToolCatalog.kt`: 24 tools in the four sections; Redact and Filters are not in it; the chip is in `ToolPicker.kt`; checked 2026-12-11.

**Acceptance:** `ToolCatalogTest` passes, and the catalog shows the four sections in order.

**Not:** A two-column grid of cards: it scored 77.1 against the list's 86.0, and all three judges shipped the list.

**Since:** 2026-12-11 · owner · migrated

### D-R91 · Tool search

**Rule:** Both tool sheets (All tools, and the reader's tool sheet) have a search field pinned under the title, with no auto-focus and a clear button (T3). A typed word matches a tool whose name or description, in the app's language, has a word starting with it, ignoring case and accents; a typed word of 5 letters or more may differ in its last letter. Matches keep their section headings, and sections with no match hide.

**Why:** The last-letter rule lets a singular find the plural ("pagina" finds "pagine"). Accepted side effects: a half-typed word of 5 letters can show a near neighbour, and a few loose hits.

**Values:**

| Element | English | Italian |
|---|---|---|
| Placeholder | "Search tools" | "Cerca uno strumento" |
| Nothing found | "No tool matches "…"" | "Nessuno strumento corrisponde a "…"" |

**Evidence:** #85.

**Acceptance:** The search test passes; "file" does not find "Filigrana", and "immagine" finds "immagini".

**Since:** 2026-11-25 · owner · migrated

### D-R92 · Tool sheet height

**Rule:** Both tool sheets open to their content's height, and keep that height while the user types.

**Why:** A sheet that shrank to the matches slid the field from 117 to 647 dp on the 6T.

**Acceptance:** Both tool sheets open to their content's height, and typing in the search leaves the field where it was.

**Not:** Opening half-way.

**Since:** 2026-11-25 · owner · migrated

### D-R93 · Empty tool screen

**Rule:** A tool with no file chosen shows a steps card with its pick button pinned on top ("Choose PDF", "Choose PDFs" or "Choose images"), and under it the newest PDFs from the folder, or from the files kept in the app (R66). The headings are the tools' subtitles.

**Acceptance:** `ToolScaffoldTest` passes: the empty screen shows the pinned pick button and the newest PDFs under it.

**Since:** 2026-10-17 · owner · migrated

### D-R133 · Screens of their own

**Rule:** PDF to text and Compare keep screens of their own rather than the shared tool layout.

**Acceptance:** PDF to text and Compare open their own screens, not the shared tool scaffold.

**Since:** 2026-10-17 · owner · migrated

### D-R94 · Passwords in tools

**Rule:** A tool's output keeps the source's password, and a PDF with only an owner password opens with no prompt. Every prompt checks a typed or handed password the same way, with one of three results: opened, wrong password, or unreadable. Cancel and Back stay live during the check and reset the tool.

**Values:**

| Case | Message |
|---|---|
| A file with no pages or unreadable pages, protected or not (except Remove links) | "Can't read this PDF." |
| Out of memory while saving | "Error: not enough memory for this file." / "Errore: memoria insufficiente per questo file." |

**Evidence:** #78. Merge removes only the entry found unreadable, and a list emptied that way or by hand returns to the pick screen.

**Acceptance:** `LockedFilePromptTest` and `KeepProtectionTest` pass, and a PDF with only an owner password opens with no prompt.

**Not:** Asking each time whether to keep the source's encryption.

**Since:** 2026-11-21 · owner · migrated

### D-R95 · Default author

**Rule:** Tools apply the default author as the rows below say.

**Values:**

| Tool | Default author |
|---|---|
| Remove links, Add a link | applied, saved through `editKeepingProtection` |
| Redact, permissions, dates and XMP removal | not applied (`applyDefaults=false`) |

**Evidence:** #40 stopped the privacy tools leaking the default author; #77 made Remove links apply it.

**Acceptance:** A Remove links output carries the default author, and a Redact output does not.

**Since:** 2026-11-20 · owner · migrated

### D-R96 · Output metadata

**Rule:** Outputs carry no Producer or Creator string. The app creates no XMP; the Metadata tool clears a field left blank and keeps XMP in sync with it.

**Acceptance:** A tool's output has no Producer or Creator entry it did not have before.

**Not:** "ScanKnife+" as Producer and Creator: set by #30, reversed on 2026-10-13.

**Since:** 2026-10-13 · owner · migrated

### D-R97 · Web links

**Rule:** Every web link, inside a PDF or anywhere else in the app, asks before it opens the browser and shows the whole address. Open starts the browser and Cancel stays.

**Evidence:** `AboutView.kt` (the link dialog) and the reader's link handling (#47).

**Acceptance:** `ReaderLinkTest` passes, and a link on About asks first with the whole address.

**Since:** 2026-12-11 · owner · migrated

### D-R98 · Remove links

**Rule:** Remove links removes every link and every script that runs on its own, as the rows below say; a trigger the user fires stays. Its screen shows, in order, Pages, Links to remove, the counts and the button. A page range narrows only the link annotations; scripts that run on their own go from the whole file, and the card says so.

**Values:**

| What | Removed | Counted as |
|---|---|---|
| Link annotations | in the chosen pages | links |
| The named JavaScript tree | always | scripts |
| JavaScript in an automatic trigger (catalog OpenAction and /AA WC WS DS WP DP; page /AA O C; every annotation's PO PC PV PI) | always | scripts |
| URI, Launch, GoToR and SubmitForm in an automatic trigger | always | links |
| A Rendition's own /JS | always; the action goes if no /R is left | scripts |
| With "External links": GoTo, destinations, Named Next/Prev/First/LastPage | kept | |

**Evidence:** #74, #77; an empty or wrong range counts only automatic triggers.

**Acceptance:** `RemoveLinksTest` passes: each row's object is removed or kept, and counted, as the row says.

**Since:** 2026-11-20 · owner · migrated

### D-R129 · Remove links wording

**Rule:** Remove links uses the wording in the rows below.

**Values:**

| Element | Text |
|---|---|
| Task line | "Remove links, all or only external ones, and scripts that run on their own" |
| Italian task line | "Rimuovi i link, tutti o solo quelli esterni, e gli script che si avviano da soli" |
| Tool subtitle | "Remove or add links", until Add a link is built |
| Count tile | "script that runs on its own" / "scripts that run on their own" |
| Report row | "Scripts that run on their own" |
| Progress | "Removing links…" |
| Done headline | "Links removed" (R132) |
| Nothing to remove | the counts read "No links or scripts in this file", the button is disabled and reads "Nothing to remove", no choices show, and nothing is saved |

**Evidence:** #74, #77. The Done headline is `links_done`, "Links removed" ("Link rimossi"); checked 2026-12-11.

**Acceptance:** Each element shows its row's text.

**Since:** 2026-11-20 · owner · migrated

### D-R99 · Crop pages

**Rule:** Crop's frame starts as the whole page, and an edge within 0.5% of the page's edge snaps to it. A tap on a grid page also scrolls the viewer back into view. Its tip card names Redact and says cropping hides content without deleting it; "Go to Redact" joins the tip with Redact (R102).

**Values:**

| State, in order of precedence | Disabled commit reads |
|---|---|
| A range error shown | "Check the page range" |
| Frame untouched | "Move a corner to crop" |
| Empty range untouched | "Type the pages to crop" |

**Evidence:** #75. `CropArea` is one data class of fractions of the displayed page.

**Acceptance:** `CropViewTest` and `PageCropTest` pass.

**Since:** 2026-11-20 · owner · migrated

### D-R100 · Split

**Rule:** Split has three modes on one segmented control, Pick pages, By ranges and By bookmarks. By bookmarks cuts at every level up to the chosen one, with the levels on one row and their counts on one line under it ("Top level makes 6 files, 2 levels 14, 3 levels 23."). A split into several files saves them in a `<name>-parts` folder.

**Values:**

| Case | Behaviour |
|---|---|
| By ranges | a semicolon separates files and commas join pages inside one file ("1-3, 5; 6-9" makes two files) |
| A file without bookmarks | By bookmarks stays visible but disabled, with "This file has no bookmarks"; the subtitle reads "Extract pages or split into files" |

**Evidence:** Engines `splitPdf` and `bookmarkParts` in `PdfSplit.kt` (#39). Not checked: the modes have no screen yet.

**Acceptance:** `PdfSplitTest` passes; once Split's screen is built, it offers the three modes on one segmented control.

**Since:** 2026-11-01 · owner · migrated

### D-R101 · Merge

**Rule:** Each file in Merge has an expand-in-place card holding its Pages field and its page miniatures, shown as large numbered tiles. A range error stays on the collapsed card's Pages pill ("Pages 1-3, 7" with a warning icon), and the button names what to fix ("Check the pages of file 2"). A page named twice is copied, and protected inputs give the output the rows below say.

**Values:**

| Protected inputs | Output |
|---|---|
| All with the same password | keeps that password |
| Different passwords | no password; a line says so, and Done offers Protect |

**Evidence:** Engine `mergePdfs` with `keepRanges` in `PdfMerge.kt` (#39). Not checked: the Pages field has no screen yet; the output dropped the source's password when found on 2026-10-31, to be fixed with a failing test first.

**Acceptance:** `PdfMergeTest` passes; once the Pages field is built, a range error shows on the collapsed card's Pages pill.

**Not:** A separate range sheet.

**Since:** 2026-11-01 · owner · migrated

### D-R131 · Merge card height

**Rule:** A Merge file card's height follows its text, not its thumbnail.

**Why:** The thumbnail's pixel size set the height, so cards grew tall at low density.

**Evidence:** #71.

**Acceptance:** `MergeCardHeightTest` passes.

**Since:** 2026-10-29 · owner · migrated

### D-R102 · Redact

**Rule:** Redact (Italian "Censura") covers boxes the user draws and a phrase to find, in Black or White. Its setup shows one list of what will be redacted, and applying asks in the confirm dialog (R82). The drawing screen is the page viewer with Undo and the box count on one row under the page; the count jumps to the box list under the page, a floating Delete sits on the selected box, and the grid shows a count per page.

**Values:**

| Case | Behaviour |
|---|---|
| Images on a page | a warning, never closable |
| Phrases | one per run |
| Box list | says that words under a box are also removed wherever they appear in the file |
| Streams over 64 MB | left in place and counted as skipped; the Done screen's notice gives the count and what to do, not the limit |
| Done at 2.0x | Open one scroll down, the warning read first |
| Rendering | the platform renderer (`NativePageRasterizer`) |

**Evidence:** Engine `redactPdf` in `Redaction.kt` (#40). Not checked: no screen yet; the two warnings are worded with the owner when it is built.

**Acceptance:** `RedactionTest` passes; once the screen is built, applying asks in the confirm dialog and neither warning can be closed.

**Since:** 2026-11-01 · owner · migrated

### D-R103 · Add a link

**Rule:** Add a link has three named steps under the Links tabs, and links text the user selects, as in any document, to a web address or a page in the same file. Linked text carries the link's own underline in the standard link blue, drawn by PDF viewers with nothing printed into the page; it opens its link on a tap and offers Change and Remove. A page with no text shows a notice and "Make searchable first", which runs OCR and returns to Links.

**Evidence:** Not checked: no screen yet.

**Acceptance:** Once built, selected text with a link added is underlined and a tap opens the link.

**Not:** A drawn link box.

**Since:** 2026-10-31 · owner · migrated

### D-R104 · Filters and the filter picker

**Rule:** The Filters tool and Review's filter sheet use the same tiles: the page's own preview, the name under it, the candidate tag and the selected ring. The Filters tool has a Before and After toggle and keeps a protected PDF's password; Review's sheet adds "Apply to all N pages" under the tiles. Only images are filtered: a scan page keeps its searchable text, and pages of real text are skipped and counted.

**Evidence:** Not checked: the Filters tool has no screen yet.

**Acceptance:** Once built, the Filters tool and Review's sheet show the same tiles, and Review's sheet offers "Apply to all N pages".

**Since:** 2026-11-01 · owner · migrated

### Q-R105 · New scanner filters

**Rule:** Which new scanner filters join the six (Original, Auto, Lighten, Grayscale, B&W, Whiteboard)?

**Default:** none proposed: the candidates (shadow removal, colour document, sharpen, a stronger B&W for faded print) wait for the workshop photos of the printed corpus on the 6T, scored beside the six.

**Why:** Whiteboard scored best of the six (#56); the candidates are meant for receipts, faded print, shadows and colour pages.

**Since:** 2026-10-31 · owner · migrated

### D-R106 · Re-edit a scan

**Rule:** A History row's menu offers Open, Edit scan and Share. Edit scan opens Review on the scan's originals in Scan sources, with the filter sheet of R104. Saving asks "Replace the PDF?" with "Replace PDF" as the commit and "Save as new PDF" beside it; a protected scan asks for its password and keeps it.

**Evidence:** Not checked: no screen yet.

**Acceptance:** Once built, Edit scan in a History row opens Review on the originals, and saving asks "Replace the PDF?".

**Since:** 2026-11-01 · owner · migrated

### D-R107 · Grayscale

**Rule:** Grayscale converts to true grayscale, with a 150 DPI lossless fallback for content it cannot convert. It works from an owner-only decrypted copy as a precaution, and Filters points to it, since it also turns text and drawings grey.

**Evidence:** #37; the decrypted copy was tested on Android 11 only.

**Acceptance:** `GrayscaleConverterTest` passes.

**Since:** 2026-11-21 · owner · migrated

### D-R108 · Protect

**Rule:** Protect's password field is masked, opens the password keyboard and has a Show/Hide password toggle (T3).

**Acceptance:** Protect's field is masked, opens the password keyboard, and its toggle shows and hides the password.

**Not:** A confirm field.

**Since:** 2026-11-24 · owner · migrated

### D-R109 · Tool-quality choices

**Rule:** Annotations that cannot be converted use the fallback, images stay 8-bit, a FreeText annotation's DA colour is rewritten, and JPEG quality stays 0.9.

**Evidence:** Built in #37 (2026-10-14): `GrayscaleConverter.kt:571` regenerates `/DA`; `IMAGE_JPEG_QUALITY = 0.9f` in `ToolUtils.kt:323`. Proposed by the builder, approved by the owner on 2026-12-10.

**Acceptance:** `GrayscaleConverterTest` passes, and tool outputs write their JPEG images at quality 0.9.

**Since:** 2026-12-10 · owner · agreed rewording

### D-R110 · PDF to images

**Rule:** PDF to images shows Format and then Quality, each in its own full-width row under its own label, and the commit names the page count and the chosen format ("Convert 12 pages to JPG"). The file card and both choices scroll with the pages.

**Evidence:** #86: in a full-width row Format (226 dp) and Quality (266 dp) fit one row at 1.3x on a 320 dp phone.

**Acceptance:** PDF to images shows Format, then Quality, each one row at 1.3x on a 320 dp phone, and the commit names the page count.

**Not:** The "Export configuration" card: side by side each half got 120-152 dp against 195-226 needed.

**Since:** 2026-11-25 · owner · migrated

### D-R111 · Images to PDF

**Rule:** Images to PDF's page size has its own row labelled "Page size", the first row of the image grid, scrolling with the images together with the images' heading.

**Evidence:** #86.

**Acceptance:** `ImageToPdfViewTest` passes, and the "Page size" row scrolls with the images.

**Not:** Page size beside "Reorder assets", or pinned above the grid.

**Since:** 2026-11-25 · owner · migrated

### D-R138 · Page number placeholders

**Rule:** Page number text replaces the placeholders in the rows below.

**Values:**

| Placeholder | Becomes |
|---|---|
| `{n}`, `{page}` | the page's number, from 1 |
| `{total}` | the document's page count |
| `{date}` | today's date, in the locale's short format |

**Evidence:** `PageTexts.kt:21`; decided by the builder on 2026-10-14.

**Acceptance:** `{page} of {total}` on page 2 of 5 reads "2 of 5".

**Since:** 2026-10-14 · builder · migrated

### Q-R139 · Font for page numbers and watermarks

**Rule:** Which font draws page numbers and watermarks, and must it cover more than Latin?

**Default:** The PDF standard fonts, Latin only: the app's text is English or Italian (R23), so a Unicode font adds size for text the owner does not write.

**Why:** Left open on 2026-10-14 ("no Unicode font yet") for the UI round, which never settled it.

**Since:** 2026-10-14 · builder · migrated

### A-R140 · Saved signatures

**Rule:** A signature image saved in Sign stays in the app and is not copied into the folder; it leaves only through its export button.

**Evidence:** Not checked: this reads the answer of 2026-10-17 "signature image not copied", which gives no more detail.

**Since:** 2026-10-17 · owner · migrated

### D-R144 · Rotate commit

**Rule:** Rotate's "Save PDF" is disabled until at least one page is turned from where it started. Turning every page back upright disables it again.

**Evidence:** `RotateView.kt` passes `actionEnabled` when any page's rotation is not 0; checked 2026-12-11.

**Acceptance:** `RotateViewTest` passes: "Save PDF" is off at "0 / 2 pages modified", on after "Rotate all 90°", and off again after four turns.

**Not:** Saving an unchanged copy headed "Pages rotated": it reports a change that did not happen.

**Since:** 2026-12-11 · owner · agreed rewording

### D-R145 · Bookmarks' Extract pages

**Rule:** Bookmarks' "Extract pages" is enabled only when at least one bookmark leads to a page. A bookmark that shows "No page" adds nothing to the extracted file.

**Evidence:** `BookmarksView.kt` enables it when some bookmark's `pageIndex` is a page of the file, the same pages `extractBookmarkedPages` writes; checked 2026-12-11.

**Acceptance:** `BookmarksViewTest` passes: "Extract pages" is off when the only bookmark shows "No page", and on when another bookmark leads to a page.

**Not:** Enabling it whenever any bookmark exists: with none leading to a page it wrote an empty PDF.

**Since:** 2026-12-11 · owner · agreed rewording

### D-R112 · Settings, About and credits

**Rule:** Settings uses one-line rows that open sheets, and Clear cache acts at once. About names the authors of OpenScan and PaperKnife+ with no handles, links to the repository for contributors, carries a line saying the owner is not affiliated with them, links to the source code, and shows `NOTICE` with OpenScan's full BSD licence. Upstream branding is removed; the tagline "Native PDF workshop" and the long credits stay.

**Evidence:** #28, #33.

**Acceptance:** `AboutViewTest`, `SettingsViewTest` and `ClearCacheTest` pass, and About shows no handles.

**Not:** Credits for supporters (Hall of Fame).

**Since:** 2026-10-17 · owner · migrated

## 11. Brand

### O-R113 · Launcher icon dart

**Rule:** The launcher icon is a dart of two identical triangles, mirrored top to bottom and touching along the horizontal centre line, inside four light, small crop marks round an A4 box. Colours may change and the existing objects may move or resize; any addition needs the owner's approval first.

**Why:** The dart echoes the forked project's logo for familiarity; sliding or opening the halves loses that, even though blind judges scored it higher. Scissors caused a "knife" conflict, and thick crop marks (4.5 units or more) read as arrows.

**Evidence:** `docs/design/launcher/make_icon.py` generates the drawables (#48).

**Acceptance:** none: a design constraint checked by the owner on any icon change.

**Not:** Sliding, opening or reshaping the halves. A scan line, dashed line or page outline added without approval.

**Since:** 2026-10-20 · owner · migrated

### D-R114 · Icon colours

**Rule:** The icon uses the colours in the rows below.

**Why:** Red recalls the fork, steel is the blade, cyan is the scanner's light.

**Values:**

| Part | Colour |
|---|---|
| Tile | radial navy `#1C2260` to `#080A1E` |
| Red half | pink-white to `#E0284C` |
| Steel half | `#E6EAF1` to `#3C4358` |
| Beam on the seam | cyan `#36E6FF`, three segments, glow halved inside the dart |
| Crop marks | glowing cyan, 1.75 wide |

**Evidence:** #48 (design D8a).

**Acceptance:** Running `make_icon.py` regenerates the drawables with the row's colours and leaves no diff.

**Not:** PaperKnife+'s own colours (`#F43F5E` on `#FAFAFA` with `#18181B`). Purple: it reads as a stock AI choice.

**Since:** 2026-10-20 · owner · migrated

### D-R115 · Wordmark

**Rule:** The wordmark reads "Scan" in Medium and "Knife" in ExtraBold with a smaller raised red "+" (`#C41E3A` on Light, `#F04A66` on OLED); a row on Home and a stack on About.

**Evidence:** #50 (`Wordmark.kt`, `tools/wordmark.py`).

**Acceptance:** `WordmarkTest` passes.

**Since:** 2026-10-20 · owner · migrated

## 12. Build, test and release

### D-R116 · Toolchain

**Rule:** The app builds with the versions in the rows below.

**Values:**

| Part | Version |
|---|---|
| Android Gradle Plugin | 9.3.3 |
| Gradle | 9.7.1 |
| Kotlin | 2.4.21 |
| compileSdk, targetSdk | 37 |
| minSdk | 24, by the owner's choice |
| Compose BOM | 2026.09.00 |
| CameraX | 1.5.3 |

**Evidence:** `app/build.gradle.kts`, `gradle/libs.versions.toml`, the wrapper; checked 2026-12-10.

**Acceptance:** none: the build files are the check.

**Since:** 2026-10-28 · owner · migrated

### D-R117 · Builds and signing

**Rule:** The app has no ABI filters and builds one APK per ABI plus a universal APK; `bundleRelease` runs separately with `-PnoAbiSplits`. Local builds, debug and release alike, are signed with the shared keystore named in `keystore.properties`, which stays outside git with its passwords. CI builds are unsigned unless the repository has a `SIGNING_KEY` secret, which it does not.

**Evidence:** `app/build.gradle.kts:8-51` (signing), `:73` (universal APK); `keystore.properties.example`; AGP cannot bundle with ABI splits and `shrinkResources` together (#62); checked 2026-12-10.

**Acceptance:** A local release build with `keystore.properties` gives signed APKs per ABI and a universal APK; CI without `SIGNING_KEY` uploads unsigned APKs.

**Since:** 2026-12-10 · owner · agreed rewording

### D-R118 · CI

**Rule:** CI builds and runs the unit tests and lint on every pull request to any base, and on a schedule twice a week (Monday and Thursday, 05:17 UTC). Before the build, a step retried up to three times resolves the build's plugins and, through Gradle, Robolectric's Android framework jar, from Google's copy of Maven Central only; the unit tests then run Robolectric offline, so the test JVMs download nothing. The `main` ruleset requires the `build` check.

**Why:** Robolectric left to itself downloads that jar at test time, outside Gradle's retries and cache, and one failed download failed every Robolectric test class (scheduled run of 2026-12-04, #90 twice on 2026-12-10). Maven Central answers CI runners 429 Too Many Requests for it, three attempts in a row on #91.

**Evidence:** `.github/workflows/build.yml`, `settings.gradle.kts` (`exclusiveContent`), `app/build.gradle.kts` (`robolectricAndroidAll`), `gradle/libs.versions.toml` (`robolectricAndroidAll`), ruleset 25093496; #76, #91. The mirror's jar has Maven Central's SHA-1 (`42dc8bf9…`), checked 2026-12-11.

**Acceptance:** With the dependencies resolved, `:app:testDebugUnitTest` passes with the network blocked (Gradle `--offline`, test JVMs behind a dead proxy).

**Not:** Maven Central for that jar, with a longer wait between attempts: the owner chose the mirror (2026-12-11).

**Since:** 2026-12-11 · owner

### D-R119 · Device tests

**Rule:** Device tests are run by hand, not in CI, on the 6T and the 9 Pro. On the 9 Pro an activity stays on screen during the run and `OcrBenchmarkTest` is left out.

**Why:** OxygenOS on the 9 Pro freezes a test process with no visible window.

**Evidence:** #72.

**Acceptance:** none: a working practice.

**Since:** 2026-10-29 · owner · migrated

### D-R120 · How changes land

**Rule:** Each change is a small pull request, one per stage or layer. Before it is called ready it gets an independent gap check and one final check; it is merged on the owner's "Merge it" by the method the README's "How changes land" names (squash by default), never pushed to `main` directly.

**Evidence:** `README.md` "How changes land"; the squash merges #79 to #89 in `git log`; #83 merged by the auto-merge the owner turned on.

**Acceptance:** none: a working practice.

**Since:** 2026-12-11 · owner · migrated

### D-R121 · Design before build

**Rule:** Screens are built only after the owner approves their mockups; layout and design choices go to the owner, while order by dependency is decided by the builder.

**Acceptance:** none: a working practice.

**Since:** 2026-10-09 · owner · migrated

### D-R122 · Code conventions

**Rule:** Code follows the conventions in the rows below.

**Values:**

| Subject | Convention |
|---|---|
| Comments | public KDoc and "why" comments only, each at most 2-3 sentences; no comments that restate code or record history |
| XML comments | never a double hyphen inside |
| Line endings | LF, set by `.gitattributes` |
| Text files (Markdown, plain text) | no hard wrapping mid-sentence |
| Dead code | code a decision makes unnecessary is pruned, not kept dormant |
| Shared parts | a mode or option arrives with the pull request that first uses it |
| Bugs | fixed in the pull request that finds them, with a new test |

**Evidence:** #60 (LF).

**Acceptance:** none: conventions applied in review; the LF setting is checked by `.gitattributes` itself.

**Since:** 2026-10-25 · owner · migrated

### D-R123 · Release 2.0

**Rule:** The first release is version 2.0, versionCode 3. No tag, release or release workflow is made and no AAB is attached to a release, as releases are not published (R124). Release notes are written in English and Italian for the owner's approval, and the README's Download section changes only once a release is published.

**Evidence:** `app/build.gradle.kts:22-23` (#73); draft notes `docs/release-notes/v2.0.md`, untracked.

**Acceptance:** The built APK reports versionName 2.0 and versionCode 3.

**Since:** 2026-12-10 · owner · agreed rewording

### D-R124 · Release channel

**Rule:** Releases are not published: a self-signed release APK per ABI (R117) is installed on the owner's phones by hand.

**Why:** The app is for personal use (R16). android-native-core and kotlin-app-builder default a personal-use app to a self-signed release build for sideloading, since a debug build is unoptimised and leaves debugging on.

**Acceptance:** none: a scope boundary; the build side is checked by R117.

**Not:** GitHub Releases, named as the likely platform on 2026-10-26: worth it only if others should get the app.

**Since:** 2026-12-10 · owner · agreed rewording

## Acceptance list

- R17 · Offline and de-googled: The merged manifest declares no `INTERNET` permission, and no dependency pulls in Google Play services.
- R19 · Permissions: The merged manifest lists only `CAMERA`, and a fresh install shows no permission prompt until the scanner is opened.
- R20 · Licences: The CI mirror check passes, and `NOTICE.md` contains each row's licence text as the row says.
- R21 · App identity: The built APK's package is `com.haziaferi.scanknifeplus` and its label is "ScanKnife+".
- R22 · App backup: The merged manifest has `allowBackup="false"` and the backup rules exclude every domain.
- R23 · Languages: Every string in `values/strings.xml` has an Italian entry in `values-it/strings.xml`.
- R25 · OpenScan parity: `./gradlew :scanner-core:test` passes against the parity fixtures.
- R136 · OpenScan quirks fixed: `ScanSessionTest` passes, and a second shot can be taken while the first still encodes.
- R26 · Dart behaviours kept: Replacing any row's Kotlin with the Kotlin default makes a parity test fail.
- R27 · Document detection: The scanner benchmark's detector identity check against the recorded quads passes.
- R28 · Auto-capture timing: On the 6T a page held still is captured 1.35 s after it stops moving, and a page shaking 3-4% is never captured.
- R29 · Book split: `BookCaptureTest` passes: one Book shot is stored as two pages, left then right, each with its own original, and a moved split line re-splits both.
- R30 · Capture modes: The mode band offers the three modes; Single page and Book reach Review after one shot, Multi page after Done.
- R31 · Mode lock: After one shot the mode band shows the chosen mode and the others cannot be selected.
- R32 · Camera lens: `LensPolicyTest` passes: a back camera opens first, then an external one, and a front camera only when there is neither, without live detection.
- R33 · Image sizes: A captured page's stored image is at most 2400 px and its original at most 3200 px on the long edge.
- R34 · Flash and zoom: Stills are taken with the flash off, the torch toggles on and off, a tap focuses at the tapped point, and a pinch zooms.
- R35 · Camera lifecycle: `CameraLifecycleTest`, `CloseWaitTest` and `HoldPortraitTest` pass: the camera closes on pause within 1 s, and the scanner holds portrait.
- R36 · Auto-capture: On a fresh install auto-capture is on; turned off, it stays off after a restart and the steadiness cue is hidden; while it waits, the ring fills and the capture fires as it closes.
- R37 · Scanner overlay: Text and icons over the picture reach at least 4.5:1 over a white page in every palette (R72), and Retry and Dismiss stay above the footer at 2.0x.
- R38 · Failed shot: A shot that fails shows a retry, and the retry takes a new shot.
- R39 · Camera turned off: With the camera permission refused, the scanner shows the row's text and a button that opens the app's settings.
- R40 · Leaving the scanner: Each case's dialog shows its row's words in each language.
- R41 · Detected outline kept: A page captured with an outline opens Crop on that outline.
- R42 · Page sizes: A Fit page's long edge equals A4's and its aspect equals the image's.
- R44 · Review: Review shows the row described in every mode; dragging the row up opens the all-pages sheet with Add page last; the arrows change only the shown page.
- R45 · Page edits in Review: `PageEditingTest` passes: a filter or re-crop can be undone, and a rotation is measured from the original.
- R141 · Done in the scan flow: In OLED, Review's thumbnails are drawn dimmed, and Done sits at the bottom right.
- R46 · Check crop: `CheckCropTest` passes.
- R47 · Document names: A scan made at 14:30:05 on 10 October 2026 is named `scanknife-scan-2026-10-10-143005`.
- R48 · Save dialog: `SaveDialogTest` passes, and at 2.0x on a 320 dp phone the dialog scrolls while its buttons stay in place.
- R49 · OCR settings: OCR reads the contrast-stretched grey stored page at 200 DPI of the chosen size, keeps every word in the PDF and words above 40 in the .txt, and flags a page whose mean word confidence is under 55.
- R50 · OCR language and reading: The APK's assets hold `eng`, `ita` and `osd` from `tessdata_fast`, and each Reading choice sets the page mode its row gives.
- R51 · Make searchable on Save: With the switch on, Save shows the progress line and Cancel saves the PDF without text; the switch survives a restart; a save killed mid-way resumes from the last finished page.
- R52 · Text copy: With the .txt switch on, a .txt of the PDF's name sits beside it, its pages separated by form feeds.
- R53 · Handwriting notice: Saving a scan with a handwritten page shows the Toast naming that page.
- R54 · Text layer: `InvisibleTextTest` passes, and a saved PDF embeds a Liberation Sans subset for its text layer.
- R55 · Make PDF searchable tool: `SearchablePdfTest` and `SearchableViewTest` pass: a page with text is kept unless Redo is on, and a redo leaves no old render-mode-3 text on the page.
- R56 · Folder layout: `ScanFolderTest` passes: a scan saved into the folder is a PDF at its top level, with its images in `Scan sources/<name>/`.
- R137 · Scan library records: A saved scan's folder holds its pages and a `document.json` that a restart reads back.
- R57 · Saving with no folder: `SavedFilesTest` passes; with no folder, a tool's commit saves without opening a picker.
- R58 · Saving with a folder: With a folder, a tool's commit writes into the folder without a picker.
- R59 · Choosing a folder: `AppFolderMoveTest` passes: after a folder is chosen every kept file is in it and the app's copy is gone, and an interrupted move finishes at the next launch.
- R60 · Working copy: Editing a scan and saving it leaves no page file that the edit made obsolete.
- R61 · Sync conflicts: `SyncConflictTest` passes, and History labels a conflict copy "Conflict copy" and leaves it out of the recent list.
- R62 · Folder out of reach: With the folder out of reach, saving a scan shows the dialog with its three choices, and `SaveTargetTest` passes for tools.
- R63 · History: `SavedHistoryTest` passes: after a restart History lists what each row gives, and keeps at most 100 picker saves.
- R64 · Deleting and clearing History: Delete on a kept file asks first, then deletes it; "Clear history" leaves kept files listed and deletes no file.
- R134 · History search: Typing in History's search narrows the rows to matching file names, and no match shows the row's text.
- R65 · Folder setup: `FolderExampleTest` passes.
- R66 · Files kept in the app as tool input: `KeptFilesProviderTest` and `KeptToolInputTest` pass.
- R67 · Home's recent files: Tapping a recent file on Home that is not a PDF opens History.
- R68 · Target-size ladder: `TargetChecks` passes on every screen at 1.0x and 2.0x: each clickable is at least its step and 24 dp, and no hit areas overlap.
- R69 · Applying the steps: `TargetChecks` and `DialogTextScaleTest` pass at 1.0x and 2.0x.
- R70 · Text styles: A test finds no style under 12 sp, and buttons render in Plus Jakarta Sans.
- R71 · Large text: `LargeTextLayoutTest` reaches every control at 2.0x on 320 and 384 dp widths.
- R72 · Contrast: `CameraContrastTest` passes, and a contrast check of every screen finds navigation and button labels at 7:1 or more and all other text at AA or more.
- R73 · Palettes and themes: Settings offers the three palettes in Light and OLED, a fresh install opens on Still Water, and no theme colour is `#000000` or `#FFFFFF`.
- R142 · Colours over pages: In the OLED theme the crop frame is drawn in the Light theme's accent.
- R74 · Dialog titles at large text: `DialogTextScaleTest` passes: at 2.0x every dialog title keeps its longest word whole, at no less than the dialog's body text size.
- R75 · Bottom bar: The bottom bar shows Home, Scan and History, Scan in the centre; the selected tab is Bold and the others Medium.
- R130 · Home's scan card: TalkBack reads the card as one button with the label above, and a tap anywhere on its upper part opens the scanner.
- R76 · Moving pages: Every page move is made with arrows, and no screen moves a page by dragging.
- R77 · Mode controls: Links shows its two tabs on every step, and Split its three ways on a segmented control.
- R78 · Small single choices: `LargeTextLayoutTest` at 2.0x in English and Italian: each choice is one row or full-width stacked rows, never wrapped segments.
- R79 · Page viewer and page grid: `PageGridBehaviourTest` passes.
- R80 · Long files in grids: A 15-page file shows all 15 miniatures; a 16-page file shows two rows and "Show all 16 pages".
- R81 · Notes: A closed tip stays closed after the tool is left and reopened and comes back with the (i); a warning has no close button.
- R82 · Confirm dialog: `DialogChecks` and `DialogTextScaleTest` pass for every dialog.
- R83 · Commit labels: Each tool's commit reads its row's label in each language.
- R84 · New-PDF line: `ToolLabelsTest` passes.
- R85 · Done screens: `ResultPlaceTest` and `ToolScaffoldTest` pass, and on every Done screen Open and Share sit on the result card.
- R132 · Done headlines: Each tool's Done headline reads its row in each language; `PasswordLineTest`, `SplitViewTest`, `CropViewTest`, `LinksViewTest` and `BookmarksDoneTest` wait for the new headlines.
- R86 · Password line: `PasswordLineTest` and `KeepProtectionTest` pass.
- R87 · File card: Every tool screen with a chosen file shows its name, Change and, for a protected file, the password line.
- R88 · Page-range field: TalkBack reads the label and the typed range.
- R89 · Tool screen margins: On a 320 dp screen a tool's choice is 288 dp wide and scrolls with the pages.
- R90 · Tool catalog: `ToolCatalogTest` passes, and the catalog shows the four sections in order.
- R91 · Tool search: The search test passes; "file" does not find "Filigrana", and "immagine" finds "immagini".
- R92 · Tool sheet height: Both tool sheets open to their content's height, and typing in the search leaves the field where it was.
- R93 · Empty tool screen: `ToolScaffoldTest` passes: the empty screen shows the pinned pick button and the newest PDFs under it.
- R133 · Screens of their own: PDF to text and Compare open their own screens, not the shared tool scaffold.
- R94 · Passwords in tools: `LockedFilePromptTest` and `KeepProtectionTest` pass, and a PDF with only an owner password opens with no prompt.
- R95 · Default author: A Remove links output carries the default author, and a Redact output does not.
- R96 · Output metadata: A tool's output has no Producer or Creator entry it did not have before.
- R97 · Web links: `ReaderLinkTest` passes, and a link on About asks first with the whole address.
- R98 · Remove links: `RemoveLinksTest` passes: each row's object is removed or kept, and counted, as the row says.
- R129 · Remove links wording: Each element shows its row's text.
- R99 · Crop pages: `CropViewTest` and `PageCropTest` pass.
- R100 · Split: `PdfSplitTest` passes; once Split's screen is built, it offers the three modes on one segmented control.
- R101 · Merge: `PdfMergeTest` passes; once the Pages field is built, a range error shows on the collapsed card's Pages pill.
- R131 · Merge card height: `MergeCardHeightTest` passes.
- R102 · Redact: `RedactionTest` passes; once the screen is built, applying asks in the confirm dialog and neither warning can be closed.
- R103 · Add a link: Once built, selected text with a link added is underlined and a tap opens the link.
- R104 · Filters and the filter picker: Once built, the Filters tool and Review's sheet show the same tiles, and Review's sheet offers "Apply to all N pages".
- R106 · Re-edit a scan: Once built, Edit scan in a History row opens Review on the originals, and saving asks "Replace the PDF?".
- R107 · Grayscale: `GrayscaleConverterTest` passes.
- R108 · Protect: Protect's field is masked, opens the password keyboard, and its toggle shows and hides the password.
- R109 · Tool-quality choices: `GrayscaleConverterTest` passes, and tool outputs write their JPEG images at quality 0.9.
- R110 · PDF to images: PDF to images shows Format, then Quality, each one row at 1.3x on a 320 dp phone, and the commit names the page count.
- R111 · Images to PDF: `ImageToPdfViewTest` passes, and the "Page size" row scrolls with the images.
- R138 · Page number placeholders: `{page} of {total}` on page 2 of 5 reads "2 of 5".
- R144 · Rotate commit: `RotateViewTest` passes: "Save PDF" is off at "0 / 2 pages modified", on after "Rotate all 90°", and off again after four turns.
- R145 · Bookmarks' Extract pages: `BookmarksViewTest` passes: "Extract pages" is off when the only bookmark shows "No page", and on when another bookmark leads to a page.
- R112 · Settings, About and credits: `AboutViewTest`, `SettingsViewTest` and `ClearCacheTest` pass, and About shows no handles.
- R114 · Icon colours: Running `make_icon.py` regenerates the drawables with the row's colours and leaves no diff.
- R115 · Wordmark: `WordmarkTest` passes.
- R117 · Builds and signing: A local release build with `keystore.properties` gives signed APKs per ABI and a universal APK; CI without `SIGNING_KEY` uploads unsigned APKs.
- R118 · CI: With the dependencies resolved, `:app:testDebugUnitTest` passes with the network blocked (Gradle `--offline`, test JVMs behind a dead proxy).
- R123 · Release 2.0: The built APK reports versionName 2.0 and versionCode 3.

## Out of scope

### D-R125 · No LLM in OCR

**Rule:** OCR uses no language model.

**Why:** It would break the offline promise (R17), add size, and its invented text would disagree with the image.

**Acceptance:** none: a scope boundary.

**Since:** 2026-10-20 · owner · migrated

### D-R126 · No handwriting recognition

**Rule:** Handwritten pages are not recognised; they only get the warning of R53.

**Why:** On the field set handwriting read at word confidence 22-41.

**Acceptance:** none: a scope boundary.

**Since:** 2026-10-22 · owner · migrated

### D-R127 · No splash wait

**Rule:** The app shows no splash screen wait.

**Acceptance:** none: a scope boundary.

**Since:** 2026-10-13 · owner · migrated

### D-R128 · OCR redo limits

**Rule:** A redo (R55) does not follow forms inside patterns or Type 3 glyphs, and a shared resources dictionary makes every form count as shared.

**Acceptance:** none: a scope boundary.

**Since:** 2026-10-27 · owner · migrated
