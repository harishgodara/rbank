package com.rbank.core.utils

import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class BalanceMaskingTest {

    private val india = Locale.forLanguageTag("en-IN")

    @Test
    fun showsCurrencySymbolAndHidesDigits() {
        assertEquals("₹••••••", maskBalance("INR", india))
    }

    @Test
    fun containsNoDigits() {
        assertFalse(maskBalance("INR", india).any { it.isDigit() })
    }

    @Test
    fun fallsBackToCodeForUnknownCurrency() {
        assertEquals("XYZ1••••••", maskBalance("XYZ1", india))
    }
}
