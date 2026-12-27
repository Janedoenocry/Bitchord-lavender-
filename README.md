<div align="center">

<img src="Logo.png" alt="BitChord Lavender app icon" width="200" />

# BitChord Lavender

### Jane Mod — an aesthetic YouTube Music client, in lavender

**Modded & maintained by Jane** · Version 1.12-jane.1 · GPLv3

</div>

> [!IMPORTANT]
> BitChord Lavender is Jane's modified fork of the upstream
> [BitChord](https://github.com/TeamBitChord/BitChord) project (modified
> 2026-12-27). It is not affiliated with, endorsed by, or connected to YouTube
> or Google in any way. Use it at your own discretion.

## What's different in Jane Mod

- **Lavender Aura** — a new Appearance setting (Off / Soft / Bloom / Deep)
  that tints the whole app lavender, in dark and light mode, lock-screen
  player included. Bloom by default.
- **Lavender identity** — renamed to BitChord Lavender, lavender launcher
  icon gradient, lavender Android Auto accent.
- **Jane is the modder** — see [MAINTAINERS.md](MAINTAINERS.md).
- **No upstream auto-update** — official builds will never overwrite this
  mod; updates come from Jane.
- Full list: [CHANGELOG_JANE.md](CHANGELOG_JANE.md).

Everything else — search/browse/play from YouTube Music, lossless sources,
gapless playback and crossfade, offline downloads, word-synced lyrics,
dynamic artwork theming, Spotify/Discord/Last.fm integrations, sleep timer,
equalizer, and the rest — comes from upstream BitChord. See the upstream
repository for the full feature tour.

## Building

```bash
./gradlew :app:assembleDevDebug     # installable alongside official BitChord
./gradlew :app:assembleProdRelease  # same package as official; needs your keystore
```

Requires JDK 17 and the Android SDK (compileSdk 37). The `dev` flavour uses
the `com.dev.bitchord` package so the mod can sit next to the official app;
the `prod` flavour keeps the official package name, so it can only replace an
official install if signed with the same key (otherwise uninstall first).

## Licence & attribution

BitChord Lavender is free software under the **GNU General Public License
v3.0** — see [LICENSE](LICENSE). It is a modified version of upstream
BitChord; the original project and its contributors retain copyright in the
original code, and their copyright/licence notices are preserved in the
source. Redistributing this mod, APK included, requires providing the
corresponding source under the GPL.
