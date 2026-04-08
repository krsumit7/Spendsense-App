package com.spendsense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.spendsense.ui.screens.*
import com.spendsense.ui.theme.SpendSenseTheme
import com.spendsense.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpendSenseTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    SpendSenseApp()
                }
            }
        }
    }
}

@Composable
fun SpendSenseApp() {
    val viewModel: MainViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(viewModel, navController) }
        composable("add_expense") { AddExpenseScreen(viewModel, navController) }
        composable("add_income") { AddIncomeScreen(viewModel, navController) }
        composable("expenses_list") { ExpensesListScreen(viewModel, navController) }
        composable("analytics") { AnalyticsScreen(viewModel, navController) }
        composable("budget") { BudgetScreen(viewModel, navController) }
    }
}