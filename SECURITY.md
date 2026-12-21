# Security Policy

## Supported versions

Only the latest published Klip release receives security fixes. Older
releases are not maintained.

## Reporting a problem

If you find a security problem in Klip, please report it privately first
through GitHub's private vulnerability reporting for this repository if it
is available. If it is not available, open an issue that describes the
problem in general terms and ask for a private channel before sharing
details.

Never post passwords, session cookies, private links, signing keys, or
other secrets in a public issue. If a report needs a sample link, use one
that is safe to share.

Please include, where you can:

- the Klip version and Android version;
- what happened and what you expected;
- steps to reproduce, without secrets;
- whether the problem needs a malicious website, a malicious link, or
  physical access to the device.

## Scope

In scope: the Klip app code in this repository, its release process, and
the way it handles links, cookies, the download queue, and downloaded
files.

Out of scope: vulnerabilities in websites you visit, in Android or WebView
itself, and in upstream projects such as yt-dlp and FFmpeg. Please report
those to the project responsible. If an upstream issue affects Klip users,
a heads-up issue here is still welcome.

## What Klip does to protect you

- Downloads run on your device. There is no Klip server holding your data.
- Queued downloads stored on disk do not include session cookies.
- Temporary cookie files live in the app's private cache and are removed
  when the job finishes or is canceled.
- Android backup of private app data is disabled.
- Official releases are signed with the project's release key. Only
  install Klip APKs from the official GitHub releases, and treat APKs from
  other sources as untrusted.

No app can promise perfect security. Keep Android updated, and be careful
with links from people you do not trust.
