package io.github.yarkoody.scalesync.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WeightRangeTest {
    @Test
    fun contains_includes_both_ends_only() {
        val r = WeightRange(75f, 85f)
        assertTrue(75f in r)
        assertTrue(80f in r)
        assertTrue(85f in r)
        assertFalse(74.95f in r)
        assertFalse(85.05f in r)
    }

    @Test
    fun parses_dot_and_comma_decimals() {
        assertEquals(WeightRange(75.5f, 85f), WeightRange.parse("75,5", " 85 "))
        assertEquals(WeightRange(75.5f, 85.5f), WeightRange.parse("75.5", "85.5"))
    }

    @Test
    fun rejects_unusable_ranges() {
        assertNull(WeightRange.parse("", "85"))
        assertNull(WeightRange.parse("85", "75"))
        assertNull(WeightRange.parse("80", "80"))
        assertNull(WeightRange.parse("0", "85"))
        assertNull(WeightRange.parse("75", "900"))
        assertNull(WeightRange.parse("NaN", "85"))
    }
}
