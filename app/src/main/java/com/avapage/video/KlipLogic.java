package com.avapage.video;

import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Pure helpers with no Android dependencies, so JVM unit tests can cover them. */
final class KlipLogic {
    private KlipLogic() { }

    // String extras that may be written to disk for a pending queue entry.
    // Cookies are deliberately absent: they stay in memory only, so a queue
    // restored after the process dies runs without session cookies.
    static final String[] PERSISTED_QUEUE_KEYS = {"url", "ref", "agent", "page_url", "format_selector"};

    static int[] versionParts(String value) {
        if (value == null) return null;
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("(?i)(\\d+)\\.(\\d+)\\.(\\d+)(?:[\\s-]*r(\\d+))?").matcher(value);
        if (!m.find()) return null;
        try {
            return new int[]{Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2)),
                    Integer.parseInt(m.group(3)), m.group(4) == null ? 0 : Integer.parseInt(m.group(4))};
        } catch (NumberFormatException e) { return null; }
    }

    static boolean isValidFormatId(String id) {
        return id != null && id.matches("[A-Za-z0-9._-]+");
    }

    static boolean isValidFormatSelector(String selector) {
        return selector != null && selector.matches("[A-Za-z0-9._+/-]+");
    }

    /** Netscape cookie-file lines for one URL, skipping anything malformed. */
    static List<String> cookieLines(String url, String cookies) {
        List<String> lines = new ArrayList<>();
        if (url == null || cookies == null) return lines;
        URI parsed;
        try { parsed = new URI(url); } catch (Exception e) { return lines; }
        String host = parsed.getHost(), scheme = parsed.getScheme();
        if (host == null || !("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme))) return lines;
        for (String cookie : cookies.split(";")) {
            int split = cookie.indexOf('=');
            if (split <= 0) continue;
            String name = cookie.substring(0, split).trim(), value = cookie.substring(split + 1).trim();
            if (name.contains("\t") || name.contains("\n") || name.contains("\r")
                    || value.contains("\t") || value.contains("\n") || value.contains("\r")) continue;
            lines.add(host + "\tFALSE\t/\t" + ("https".equalsIgnoreCase(scheme) ? "TRUE" : "FALSE")
                    + "\t0\t" + name + "\t" + value);
        }
        return lines;
    }

    static String hostOf(String url) {
        if (url == null) return null;
        try { return new URI(url).getHost(); } catch (Exception e) { return null; }
    }

    /**
     * The disk form of one pending queue entry. Only PERSISTED_QUEUE_KEYS are
     * copied from the string extras, so cookies can never reach storage even
     * if a caller passes them in.
     */
    static Map<String, Object> persistedQueueItem(Map<String, String> extras, int format,
                                                  boolean playlist, boolean wifiOnly) {
        Map<String, Object> item = new LinkedHashMap<>();
        for (String key : PERSISTED_QUEUE_KEYS) {
            String value = extras.get(key);
            if (value != null) item.put(key, value);
        }
        item.put("format", format);
        item.put("playlist", playlist);
        item.put("wifi_only", wifiOnly);
        return item;
    }
}
