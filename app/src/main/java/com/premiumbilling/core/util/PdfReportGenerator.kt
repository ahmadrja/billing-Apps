package com.premiumbilling.core.util

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PdfReportGenerator @Inject constructor() {
    fun generateGstSummaryReport(
        context: Context,
        businessName: String,
        month: String,
        cgst: Double,
        sgst: Double,
        igst: Double
    ): File {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)
        val paint = Paint().apply { textSize = 14f }

        val lines = listOf(
            "GST Summary Report",
            "Business: $businessName",
            "Month: $month",
            "CGST: ₹$cgst",
            "SGST: ₹$sgst",
            "IGST: ₹$igst",
            "Total GST: ₹${cgst + sgst + igst}"
        )

        var y = 80f
        lines.forEach {
            page.canvas.drawText(it, 40f, y, paint)
            y += 30f
        }
        document.finishPage(page)

        val output = File(context.cacheDir, "gst-summary-$month.pdf")
        output.outputStream().use { document.writeTo(it) }
        document.close()
        return output
    }
}
