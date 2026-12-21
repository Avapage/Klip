# Klip Privacy Policy

Last updated: 22 December 2026

Klip is a free, open-source Android app that downloads media from a link you
provide, on your own device. This policy explains, in plain language, what
data the app handles, where it goes, and what choices you have.

## The short version

- There is no Klip account and no Klip download server.
- The app contains no advertising, no analytics, and no crash reporting.
- The developer does not receive your links, downloads, cookies, or files.
- Downloads are processed on your device and saved to Downloads/Klip.
- The app does contact the websites you choose, and update providers, over
  the internet. Those services can see ordinary connection information, as
  explained below.

## Data stored on your device

Klip stores the following in the app's private storage on your device:

- Your settings, such as the Wi-Fi-only option, browser ad-blocking
  choices, which saying was shown last, and whether you accepted the
  in-app legal notice.
- The time of the last update check and, if a newer Klip release was found,
  its GitHub release link.
- Pending queued downloads: the link, format choice, playlist and Wi-Fi-only
  options, and, for links found in the built-in browser, the referrer, user
  agent, and page link. Session cookies are not written to the stored
  queue. They are kept in memory only, so a queued download restored after
  Android stops the app runs without them.
- Temporary working files in the app's private cache while a download or a
  video information check runs. This can include a temporary cookie file,
  described below. These files are removed when the job finishes or is
  canceled, and leftover temporary files older than a day are cleaned up on
  a later launch.
- Browser data created by websites you visit in the built-in browser, such
  as cookies and site storage, managed by Android's WebView.
- Downloaded files, saved to the Downloads/Klip folder. The download
  history screen simply lists recent files in that folder. There is no
  separate history database.

Android backup of Klip's private app data is disabled in the app.

Versions of Klip before the queue privacy change stored queued session
cookies in the app's private storage. The current version does not write
them there, and restoring a queue saved by an older version rewrites it
without cookies.

## Cookies from the built-in browser

When you pick a detected media link in the built-in browser, Klip can pass
the referrer, user agent, and cookies for the media host, and for the page
host when it differs, to yt-dlp on your device. This helps the source site
recognize the same session you used in the browser. The cookies are written
to a temporary file in the app's private cache for that job and removed
when the job finishes or is canceled. Klip does not send your cookies to
the developer or to any Klip server, because there is none. The source
website receives the cookies that belong to it, as it would from a browser.

Only use this with accounts and content you are entitled to access. See the
Terms of Use.

## Network connections

Klip makes network connections only for these purposes:

- The websites and media hosts you choose, when you browse, check video
  information, or download. Those services receive your IP address, the
  link requested, and ordinary request information such as user agent and,
  where applicable, referrer and cookies for that host. Their own privacy
  policies and terms apply.
- Update checks. Klip checks GitHub for the latest Klip release when the
  app opens, at most once per day after a successful check. It can also
  check for and download yt-dlp engine updates, automatically when the
  last successful engine check was over a day ago, or when you ask. Update providers receive ordinary connection
  information such as your IP address.
- Nothing else. There is no telemetry endpoint.

## Permissions

- Internet and network state: to reach the sites you choose, check for
  updates, and honor the Wi-Fi-only option.
- Notifications: to show download progress and let you cancel.
- Foreground service: to keep a download you started running in the
  background while Android permits it.

Klip does not ask for contacts, location, camera, microphone, or broad
storage access. Downloaded files are written through Android's media store
to Downloads/Klip.

## Your choices and deletion

- Delete downloaded files from Downloads/Klip at any time. They then stop
  appearing in the history screen.
- Clear Klip's storage in Android Settings to remove settings, the stored
  queue, temporary files, and browser data held by the app.
- Uninstall Klip to remove its private app data, settings, queue, and
  browser sessions. Files already saved in Downloads/Klip remain until you
  delete them.
- Turn off browser ad blocking for a site, or for all sites, in the
  built-in browser.
- Because the developer holds no copy of your data, there is nothing to
  request, export, or delete from the developer.

## Children

Klip is not directed at children under 13, or under the age of digital
consent where you live if that age is higher. If you are under that age,
use Klip only with a parent or guardian's involvement.

## Changes and contact

If this policy changes, the updated version will be published in the Klip
repository with a new date above. Material changes to how the app handles
data will also be noted in the release notes for the version that
introduces them.

Questions or privacy concerns: open an issue in the Klip repository on
GitHub. Do not post cookies, passwords, private links, or other secrets in
a public issue.
