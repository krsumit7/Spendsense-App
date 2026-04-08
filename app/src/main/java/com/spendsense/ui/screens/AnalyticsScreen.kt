package com.spendsense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.spendsense.ui.viewmodel.MainViewModel
import com.spendsense.utils.CSVExporter
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(viewModel: MainViewModel, navController: NavController) {
    val context = LocalContext.current
    val categoryExpenses by viewModel.categoryExpenses.collectAsState()
    val totalExpense by viewModel.totalExpenseMonth.collectAsState()
    val currentMonthYear by viewModel.currentMonthYear.collectAsState()
    val allExpenses by viewModel.allExpenses.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Analytics - $currentMonthYear") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                if (allExpenses.isNotEmpty()) {
                    CSVExporter.exportExpensesToCSV(context, allExpenses)
                } else {
                    Toast.makeText(context, "No expenses to export", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text("📎")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (categoryExpenses.isNotEmpty()) {
                AndroidView(
                    factory = { ctx ->
                        PieChart(ctx).apply {
                            val entries = categoryExpenses.map { PieEntry(it.total.toFloat(), it.category) }
                            val dataSet = PieDataSet(entries, "Expenses by Category").apply {
                                // FIXED: Convert IntArray to List<Int>
                                colors = com.github.mikephil.charting.utils.ColorTemplate.MATERIAL_COLORS.toList()
                                valueTextSize = 12f
                            }
                            data = PieData(dataSet)
                            description.isEnabled = false
                            setUsePercentValues(true)
                            animateY(1000)
                        }
                    },
                    modifier = Modifier.height(300.dp).fillMaxWidth()
                )
            } else {
                Text("No expense data for this month", modifier = Modifier.padding(16.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Category Breakdown", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 16.dp))
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(categoryExpenses) {
                    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.padding(12.dp).fillMaxWidth()
                        ) {
                            Text(it.category)
                            Text("₹${it.total}")
                        }
                    }
                }
            }
        }
    }
}