# Klip - Video Downloader

[![Build](https://github.com/Avapage/Klip/actions/workflows/build.yml/badge.svg)](https://github.com/Avapage/Klip/actions/workflows/build.yml)
[![Release](https://github.com/Avapage/Klip/actions/workflows/release.yml/badge.svg)](https://github.com/Avapage/Klip/actions/workflows/release.yml)
[![Latest release](https://img.shields.io/github/v/release/Avapage/Klip?label=latest&color=0E5B45)](https://github.com/Avapage/Klip/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Avapage/Klip/total?color=B96A00)](https://github.com/Avapage/Klip/releases)
[![Android](https://img.shields.io/badge/Android-10%2B-3DDC84?logo=android&logoColor=white)](#installation)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](#build-from-source)
[![License](https://img.shields.io/github/license/Avapage/Klip?color=1D4E89)](LICENSE)
[![Stars](https://img.shields.io/github/stars/Avapage/Klip?style=social)](https://github.com/Avapage/Klip/stargazers)
[![Forks](https://img.shields.io/github/forks/Avapage/Klip?style=social)](https://github.com/Avapage/Klip/forks)
[![Last commit](https://img.shields.io/github/last-commit/Avapage/Klip?color=0E5B45)](https://github.com/Avapage/Klip/commits/main)
[![Issues](https://img.shields.io/github/issues/Avapage/Klip?color=B96A00)](https://github.com/Avapage/Klip/issues)
[![Repo size](https://img.shields.io/github/repo-size/Avapage/Klip?color=1D4E89)](https://github.com/Avapage/Klip)
[![yt-dlp](https://img.shields.io/badge/Powered%20by-yt--dlp-FF0000)](#features)
[![FFmpeg](https://img.shields.io/badge/FFmpeg-bundled-007808?logo=ffmpeg&logoColor=white)](#features)
[![On-device](https://img.shields.io/badge/Downloads-on--device-0E5B45)](#privacy)
[![No server](https://img.shields.io/badge/No-download%20server-B96A00)](#privacy)

Klip is an Android video and audio downloader that uses [yt-dlp](https://github.com/yt-dlp/yt-dlp) and FFmpeg to save supported media directly to your device. Paste a link or use the built-in browser to find supported video and stream URLs.

**Android 10 or newer** · No Klip download server · Free to use

Only download content you have the right to download. See the [Terms of Use](TERMS.md) and [Privacy Policy](PRIVACY.md).

[Download the Android APK](https://github.com/Avapage/Klip/releases/tag/klip-v0.3.1) · [Installation](#installation) · [Features](#features) · [Troubleshooting](#troubleshooting)

## Download Klip for Android

The three latest app versions are listed below. Choose 0.3.1 for the latest changes.

| Version | Description | Download |
| --- | --- | --- |
| **0.3.1** | Modern interface, visible queued-download notice on launch, queued cookies are no longer stored on disk, privacy policy, terms, security policy, and an in-app legal notice. | [Release and APKs](https://github.com/Avapage/Klip/releases/tag/klip-v0.3.1) |
| **0.3.0** | Targets Android 16, and the download queue now survives Android stopping the app: queued downloads are restored on the next launch. | [Release and APKs](https://github.com/Avapage/Klip/releases/tag/klip-v0.3.0) |
| **0.2.8** | Signed APKs, download queue, format selection, playlist and Wi-Fi-only options, progress notifications, and Indonesian translations. | [Release and APKs](https://github.com/Avapage/Klip/releases/tag/klip-v0.2.8) |

For 0.3.1, choose ARM64 for most modern Android phones, or Universal if you are unsure. Older releases may offer additional APKs.

## Features

- Download supported video or extract audio as MP3 or its original format.
- Choose a preferred video quality of 1080p, 720p, or 480p. If a matching format is unavailable, Klip may fall back to another quality.
- Browse websites within the app and detect some direct video, audio, HLS `.m3u8`, and DASH `.mpd` links.
- Reduce some pop-ups and requests to known advertising domains using the built-in browser protection.
- Download up to eight HLS/DASH fragments concurrently when the source and downloader support it.
- Run a user-started download in the background while Android permits the foreground service to run.
- Open a completed download from the app. Files are saved to **Downloads/Klip**.
- View up to 20 recent Klip files saved in Downloads/Klip after restarting the app. Removed files no longer appear.
- See a different short saying from a collection of 100 each time the app is opened.
- Cancel downloads and check for yt-dlp updates automatically or manually.
- Queue up to ten downloads, choose reported formats, download playlists, and restrict a transfer to Wi-Fi.
- Indonesian translations follow the device language. The built-in browser can disable ad blocking for an individual site.

Klip runs the downloader on the device. Actual download speed depends on the source and your connection. Not every site, media format, or video is supported.

## Installation

1. Download the APK for your device from the links above.
2. Open the APK on Android and allow installation from that source if prompted.
3. Open Klip and paste a supported link, or share a link to the app.
4. Choose a format and start the download. A foreground notification appears while the download runs.
5. Open the completed file from Klip or find it in **Downloads/Klip**.

Klip 0.3.1 uses the same release key as 0.3.0 and 0.2.8, so it installs as a normal update over them. If Android rejects an update from an older debug build because its signing key differs, uninstall the previous build and install the new APK. Files already saved in Downloads remain there; app settings and browser sessions are removed when the app is uninstalled.

## Downloading from websites

If a page link is not recognized, open it in Klip's browser, play the video, and check **Detected media** for available media links. Select a detected source, then choose a format and download it. Detection depends on how each website delivers its media.

The optional browser protection uses a small built-in list of advertising domains and blocks pop-up windows. It does not block every ad and can be turned off if a site does not work.

## Troubleshooting

- **Unsupported URL:** Update the yt-dlp engine in Klip, or try detecting a media link in the built-in browser. A site may still be unsupported.
- **Playback fails:** Open the saved file with a compatible video or audio player.
- **Download fails or is slow:** A website may limit connections, require authentication, or change how it serves media.
- **No media detected:** Play the video in the browser first. Some protected or dynamically delivered media cannot be detected.
- **Update will not install:** Debug builds may have different signing keys. Uninstall the previous build before installing the new one.

DRM-protected content and some login-dependent videos may not work. Download only content you are permitted to access and download.

## Privacy

Downloads are processed on your device without a Klip download server. When you select a media link in the browser, Klip can pass the observed referrer, user agent, and cookies applicable to the media host to yt-dlp. A temporary cookie file is stored in the app's private cache and is removed when the download process completes or is canceled. The app contacts source websites and update providers over the internet.

Klip checks the latest release on GitHub when the app opens, at most once per day after a successful check. Queued downloads are stored in the app's private storage and are restored if Android stops the process; the app tells you on launch how many are waiting, and they run when you start a download. Session cookies are never written to that stored queue: they are kept in memory only, so a restored download runs without them and a login-dependent link may need to be queued again. A download already in progress when the process stops is not resumed. Wi-Fi-only downloads bind to the active Wi-Fi network and are canceled if that network disconnects.

## Build from source

Open this repository in Android Studio with **JDK 17** and **Android SDK 36**, or use the included Gradle wrapper:

```bash
./gradlew :app:assembleDebug
```

APKs are created in `app/build/outputs/apk/arm64/debug/` and `app/build/outputs/apk/universal/debug/`. The project uses [youtubedl-android](https://github.com/yausername/youtubedl-android), [yt-dlp](https://github.com/yt-dlp/yt-dlp), and FFmpeg; each dependency has its own license. See [third-party notices](THIRD_PARTY_NOTICES.md).

## Legal

Klip is a general-purpose on-device tool. Only download content you have
the right to download. Klip does not host or provide media content, and
it is not affiliated with YouTube, Google, yt-dlp, FFmpeg, or any site
you use it with.

- [Privacy Policy](PRIVACY.md)
- [Terms of Use](TERMS.md)
- [Security Policy](SECURITY.md)
- [License](LICENSE)
- [Third-party notices](THIRD_PARTY_NOTICES.md)

Klip's own code is licensed under [GPL-3.0-only](LICENSE). Bundled dependencies have their own licenses and distribution requirements; see [third-party notices](THIRD_PARTY_NOTICES.md).
