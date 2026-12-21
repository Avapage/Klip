package com.avapage.video;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;

public class KlipLogicTest {
    @Test public void versionPartsParsesTagsAndRevisions() {
        assertArrayEquals(new int[]{0, 3, 0, 0}, KlipLogic.versionParts("klip-v0.3.0"));
        assertArrayEquals(new int[]{0, 2, 7, 1}, KlipLogic.versionParts("0.2.7 R1"));
        assertArrayEquals(new int[]{1, 0, 0, 2}, KlipLogic.versionParts("v1.0.0-r2"));
        assertNull(KlipLogic.versionParts(null));
        assertNull(KlipLogic.versionParts("no version here"));
    }

    @Test public void formatChecksRejectShellLikeInput() {
        assertTrue(KlipLogic.isValidFormatId("137"));
        assertTrue(KlipLogic.isValidFormatId("hls-720p.1"));
        assertFalse(KlipLogic.isValidFormatId(null));
        assertFalse(KlipLogic.isValidFormatId("137; rm -rf /"));
        assertTrue(KlipLogic.isValidFormatSelector("137+bestaudio/137"));
        assertFalse(KlipLogic.isValidFormatSelector(null));
        assertFalse(KlipLogic.isValidFormatSelector("best --exec calc"));
    }

    @Test public void cookieLinesAreNetscapeFormatAndSanitized() {
        List<String> lines = KlipLogic.cookieLines(
                "https://example.com/watch?v=1", "session=abc; theme=dark; broken; bad\tname=x");
        assertEquals(2, lines.size());
        assertEquals("example.com\tFALSE\t/\tTRUE\t0\tsession\tabc", lines.get(0));
        assertEquals("example.com\tFALSE\t/\tTRUE\t0\ttheme\tdark", lines.get(1));
        assertTrue(KlipLogic.cookieLines("ftp://example.com/x", "a=b").isEmpty());
        assertTrue(KlipLogic.cookieLines(null, "a=b").isEmpty());
        assertTrue(KlipLogic.cookieLines("https://example.com", null).isEmpty());
    }

    @Test public void persistedQueueItemNeverContainsCookies() {
        Map<String, String> extras = new HashMap<>();
        extras.put("url", "https://example.com/v");
        extras.put("cookies", "session=secret");
        extras.put("page_url", "https://example.com/page");
        extras.put("page_cookies", "session=secret");
        extras.put("format_selector", "137+bestaudio/137");
        Map<String, Object> item = KlipLogic.persistedQueueItem(extras, 2, true, false);
        assertFalse(item.containsKey("cookies"));
        assertFalse(item.containsKey("page_cookies"));
        assertEquals("https://example.com/v", item.get("url"));
        assertEquals("https://example.com/page", item.get("page_url"));
        assertEquals(2, item.get("format"));
        assertEquals(Boolean.TRUE, item.get("playlist"));
        assertEquals(Boolean.FALSE, item.get("wifi_only"));
    }
}
