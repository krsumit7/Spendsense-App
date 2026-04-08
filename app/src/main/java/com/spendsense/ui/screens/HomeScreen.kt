package com.spendsense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.spendsense.ui.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: MainViewModel, navController: NavController) {
    val totalExpense by viewModel.totalExpenseMonth.collectAsState()
    val totalIncome by viewModel.totalIncomeMonth.collectAsState()
    val budget by viewModel.budget.collectAsState()
    val expenses by viewModel.allExpenses.collectAsState()
    val currentMonthYear by viewModel.currentMonthYear.collectAsState()

    val balance = totalIncome - totalExpense
    val budgetProgress = if (budget != null && budget!!.limitAmount > 0) {
        (totalExpense / budget!!.limitAmount).coerceIn(0.0, 1.0).toFloat()
    } else 0f

    Scaffold(
        topBar = { TopAppBar(title = { Text("SpendSense") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("add_expense") }) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("This Month", fontSize = 14.sp, color = Color.Gray)
                        Text(currentMonthYear, fontSize = 12.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            InfoTile("Income", totalIncome, Color(0xFF4CAF50))
                            InfoTile("Expense", totalExpense, Color(0xFFF44336))
                            InfoTile("Balance", balance, Color(0xFF2196F3))
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Monthly Budget", fontSize = 16.sp)
                            Button(onClick = { navController.navigate("budget") }) {
                                Text("Set")
                            }
                        }
                        if (budget != null) {
                            LinearProgressIndicator(
                                progress = budgetProgress,
                                modifier = Modifier.fillMaxWidth(),
                                color = if (budgetProgress > 0.9f) Color.Red else Color(0xFF2196F3)
                            )
                            Text("₹${totalExpense} / ₹${budget!!.limitAmount}", fontSize = 12.sp)
                        } else {
                            Text("No budget set", color = Color.Gray)
                        }
                    }
                }
            }

            item {
                Text("Recent Expenses", fontSize = 18.sp, color = Color(0xFF2196F3))
            }

            items(expenses.take(5)) { expense ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(expense.category, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                            Text(
                                SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(expense.date)),
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                        Text("₹${expense.amount}", color = Color(0xFFF44336))
                    }
                }
            }

            item {
                Button(onClick = { navController.navigate("expenses_list") }) {
                    Text("View All Expenses")
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { navController.navigate("add_income") }) {
                        Text("Add Income")
                    }
                    Button(onClick = { navController.navigate("analytics") }) {
                        Text("Analytics")
                    }
                }
            }
        }
    }
}

@Composable
fun InfoTile(label: String, value: Double, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 14.sp, color = Color.Gray)
        Text("₹${value}", fontSize = 20.sp, color = color, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
    }
}