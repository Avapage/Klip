# Third party notices

Klip uses components maintained by other projects. Consult their current license texts and the exact versions included in a particular build before distributing it.

- [youtubedl-android](https://github.com/yausername/youtubedl-android) provides the Android integration for yt-dlp and FFmpeg. The upstream repository identifies its project license as GPL-3.0.
- [yt-dlp](https://github.com/yt-dlp/yt-dlp) provides media extraction and downloading. See its repository for its license and component notices.
- [FFmpeg](https://ffmpeg.org) 7.1 series, as bundled by youtubedl-android 0.18.1 (Termux build), provides media processing. That build is configured with `--enable-gpl --enable-version3` and without `--enable-nonfree`, so the FFmpeg binaries distributed with Klip are licensed under GPL version 3. Enabled GPL components include libx264, libx265, libxvid, libvidstab, and librubberband. Corresponding source is available from the FFmpeg project and the upstream [youtubedl-android](https://github.com/yausername/youtubedl-android) and [Termux packages](https://github.com/termux/termux-packages) repositories.

The bundled FFmpeg build was audited on 22 December 2026 against the exact youtubedl-android 0.18.1 artifact shipped with Klip 0.3.1, by reading the configure line embedded in the binaries for all four ABIs. Klip's own code is licensed under GPL-3.0-only; see LICENSE. These notices do not replace the upstream license texts or the separate source, license, and notice obligations for bundled dependencies.

- [Tinos](https://github.com/googlefonts/tinos) font, designed by Steve Matteson and distributed under the SIL Open Font License 1.1. The license is included at `app/src/main/assets/fonts/OFL-Tinos.txt`.
