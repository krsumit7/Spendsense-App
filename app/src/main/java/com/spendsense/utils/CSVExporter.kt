package com.spendsense.utils

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.spendsense.data.entities.Expense
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object CSVExporter {
    fun exportExpensesToCSV(context: Context, expenses: List<Expense>) {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val fileName = "SpendSense_Expenses_$timeStamp.csv"
        val file = File(context.filesDir, fileName)
        file.printWriter().use { out ->
            out.println("Amount,Category,Date,Note")
            expenses.forEach {
                out.println("${it.amount},${it.category},${Date(it.date)},${it.note}")
            }
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Export CSV"))
    }
}