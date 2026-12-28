# BitChord Lavender — Jane Mod changelog

## 1.12-jane.10 (2026-12-28)

- **Update without uninstall, for real**: the debug signing config now uses
  Jane's keystore explicitly in CI (instead of relying on the runner's
  ~/.android), and the workflow verifies the APK signer's fingerprint.
- Version bumped to `1.12-jane.10` (versionCode 58).

## 1.12-jane.9 (2026-12-28)

- **Transpose chord**: while chords are shown above the lyrics, - / + buttons
  shift every chord by semitones (tap the middle pill to reset), for sheets
  written in a different key or for a capo than the recording.
- Version bumped to `1.12-jane.9` (versionCode 57).

## 1.12-jane.8 (2026-12-28)

- **Chords placed by the song's clock**: when a chord sheet's script differs
  from the synced lyrics, labels are now spread by lyric timestamps instead
  of line count, and chord starts within a line are kept in order — the
  highlight no longer jumps at random against the music.
- Version bumped to `1.12-jane.8` (versionCode 56).

## 1.12-jane.7 (2026-12-28)

- **Chord timing follows the song**: each chord's start now comes from the
  column it is written at over the sheet's lyric, mapped through the
  word-synced lyric timings where available, so the highlight changes chord
  where the song does instead of in equal slices.
- **Lavender Daily Mix**: a panel on the empty Search tab; one tap starts
  today's station drawn from your own top picks (history and taste),
  rotating by date.
- Version bumped to `1.12-jane.7` (versionCode 55).

## 1.12-jane.6 (2026-12-27)

- **Chords light up in turn**: on the lyric line being sung, its chords now
  light up one by one across the line's span — brighter, slightly larger,
  on a lavender pill — so the next chord change is visible while playing
  along. Each chord owns an equal share of the line, since chord sheets
  carry no per-chord timing.
- Version bumped to `1.12-jane.6` (versionCode 54).

## 1.12-jane.5 (2026-12-27)

- **Chords above lyrics, different scripts**: when a chord sheet is written
  in a different script from the synced lyrics (romaji sheet over kanji
  lyrics), chord labels are now laid over the lyric lines in order, spread
  across the song, instead of matching almost nothing. Tab-staff fingering
  diagrams in a sheet are no longer mistaken for lyrics, and interlude bar
  lines keep their chords.
- Version bumped to `1.12-jane.5` (versionCode 53).

## 1.12-jane.4 (2026-12-27)

- **Guitar Chords above the lyrics**: the Chord button in the lyrics view now
  toggles chord labels written above each synced lyric line, so the words
  stay visible while playing along. The fingering diagrams and full chord
  sheet moved behind a "Diagram jari" button shown while chords are on.
- Version bumped to `1.12-jane.4` (versionCode 52).

## 1.12-jane.3 (2026-12-27)

- **New feature: Guitar Chords** (lyrics view). A lavender "Chord" button
  floats over the lyrics; it looks the playing song up on Free Chord Book
  (free-chords.com) and shows the chords used, a fingering diagram for each
  chord, and the full chord sheet over the lyrics, for learning on guitar.
- Version bumped to `1.12-jane.3` (versionCode 51).

## 1.12-jane.2 (2026-12-27)

- **New feature: Anime Mode** (Search tab). A lavender shortcut panel with
  one-tap curated searches for anime openings, endings, soundtracks,
  anison, Bleach OP/OST, and anime lo-fi.
- Version bumped to `1.12-jane.2` (versionCode 50).

## 1.12-jane.1 (2026-12-27)

First Lavender Mod release, based on upstream BitChord 1.12.

- **New feature: Lavender Aura** (Settings → Appearance). Four levels —
  Off / Soft / Bloom / Deep (Mati / Lembut / Mekar / Pekat) — tinting the
  whole app lavender in both dark and light mode. Bloom is the default and
  the choice is remembered across launches. The lock-screen player follows
  the same aura.
- **Lavender identity**: app renamed to **BitChord Lavender**, launcher icon
  gradient changed from red to lavender, Android Auto accent and window
  background follow the lavender palette.
- **Modder credit**: Settings footer and TV About now credit **Jane** as the
  modder; `MAINTAINERS.md` lists Jane as this fork's maintainer.
- **Updater disabled**: the upstream GitHub release check is off so an
  official build never overwrites this mod. Updates come from Jane.
- Version bumped to `1.12-jane.1` (versionCode 49).

### Licence / attribution

BitChord Lavender is a modified version of upstream
[BitChord](https://github.com/TeamBitChord/BitChord), modified by Jane on
2026-12-27, and is free software under the GNU GPL v3.0 — see `LICENSE`.
Original copyright notices are preserved. If you redistribute this mod (APK
included), you must also provide the corresponding source under the GPL.
