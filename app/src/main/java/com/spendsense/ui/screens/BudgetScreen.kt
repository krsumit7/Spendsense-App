package com.spendsense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.spendsense.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(viewModel: MainViewModel, navController: NavController) {
    var budgetAmount by remember { mutableStateOf("") }
    val currentBudget by viewModel.budget.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Set Monthly Budget") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (currentBudget != null) {
                Text("Current budget: ₹${currentBudget!!.limitAmount}")
            }
            OutlinedTextField(
                value = budgetAmount,
                onValueChange = { budgetAmount = it },
                label = { Text("Budget Amount") },
                shape = RoundedCornerShape(12.dp)
            )
            Button(
                onClick = {
                    val amount = budgetAmount.toDoubleOrNull()
                    if (amount != null && amount > 0) {
                        viewModel.setBudget(amount)
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Budget")
            }
        }
    }
}