package org.polyfrost.damagetint.client

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class OldColorTest {
    @Test
    fun `reads the old color`() {
        assertEquals(0x4DFF8000, readOldColor(listOf(255, 128, 0, 77))?.rawArgb)
        assertNull(readOldColor(null))
    }

    @Test
    fun `ignores a malformed old color`() {
        for (malformed in listOf("red", listOf(255, 0), listOf("a", "b", "c", "d"), mapOf("hsba" to listOf(0, 100, 100, 76)), true)) {
            assertNull(readOldColor(malformed), "$malformed")
        }
    }
}
