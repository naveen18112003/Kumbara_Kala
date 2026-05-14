package com.kumbara.kala.util

import org.junit.Assert.*
import org.junit.Test

class ExtensionsTest {

    @Test
    fun `toReadableFileSize formats correctly`() {
        assertEquals("0 B", 0L.toReadableFileSize())
        assertEquals("1.0 KB", 1024L.toReadableFileSize())
        assertEquals("1.0 MB", (1024L * 1024).toReadableFileSize())
    }

    @Test
    fun `capitalizeWords capitalizes each word`() {
        assertEquals("Hello World", "hello world".capitalizeWords())
        assertEquals("Clay Pot", "clay pot".capitalizeWords())
    }

    @Test
    fun `truncate shortens long strings`() {
        assertEquals("Hello...", "Hello World".truncate(8))
        assertEquals("Short", "Short".truncate(10))
    }

    @Test
    fun `toFormattedDate produces valid date string`() {
        val timestamp = 1704067200000L // 2024-01-01
        val result = timestamp.toFormattedDate()
        assertTrue(result.isNotBlank())
    }
}
