package com.premiumbilling.core.util

object GstCalculator {
    data class TaxBreakdown(val cgst: Double, val sgst: Double, val igst: Double)

    fun calculateTax(taxableAmount: Double, gstPercent: Double, isInterState: Boolean): TaxBreakdown {
        val totalTax = taxableAmount * (gstPercent / 100.0)
        return if (isInterState) {
            TaxBreakdown(cgst = 0.0, sgst = 0.0, igst = totalTax)
        } else {
            val half = totalTax / 2
            TaxBreakdown(cgst = half, sgst = half, igst = 0.0)
        }
    }
}
