package com.premiumbilling.core.util

import org.junit.Assert.assertEquals
import org.junit.Test

class GstCalculatorTest {
    @Test
    fun `intra state GST splits equally`() {
        val tax = GstCalculator.calculateTax(1000.0, 18.0, isInterState = false)
        assertEquals(90.0, tax.cgst, 0.0)
        assertEquals(90.0, tax.sgst, 0.0)
        assertEquals(0.0, tax.igst, 0.0)
    }

    @Test
    fun `inter state GST uses IGST`() {
        val tax = GstCalculator.calculateTax(1000.0, 18.0, isInterState = true)
        assertEquals(0.0, tax.cgst, 0.0)
        assertEquals(0.0, tax.sgst, 0.0)
        assertEquals(180.0, tax.igst, 0.0)
    }
}
