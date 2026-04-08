package com.spendsense.data.repository

import android.content.Context
import com.spendsense.data.dao.*
import com.spendsense.data.database.AppDatabase
import com.spendsense.data.entities.*
import kotlinx.coroutines.flow.Flow

class FinanceRepository(context: Context) {
    private val expenseDao = AppDatabase.getInstance(context).expenseDao()
    private val incomeDao = AppDatabase.getInstance(context).incomeDao()
    private val budgetDao = AppDatabase.getInstance(context).budgetDao()

    fun getAllExpenses(): Flow<List<Expense>> = expenseDao.getAllExpenses()
    fun getAllIncomes(): Flow<List<Income>> = incomeDao.getAllIncomes()

    suspend fun addExpense(expense: Expense) = expenseDao.insertExpense(expense)
    suspend fun deleteExpense(expense: Expense) = expenseDao.deleteExpense(expense)
    suspend fun addIncome(income: Income) = incomeDao.insertIncome(income)
    suspend fun deleteIncome(income: Income) = incomeDao.deleteIncome(income)

    suspend fun getTotalExpenseForMonth(monthYear: String): Double =
        expenseDao.getTotalExpenseForMonth(monthYear) ?: 0.0

    suspend fun getTotalIncomeForMonth(monthYear: String): Double =
        incomeDao.getTotalIncomeForMonth(monthYear) ?: 0.0

    suspend fun getCategoryWiseExpense(monthYear: String): List<CategoryExpense> =
        expenseDao.getCategoryWiseExpense(monthYear)

    fun getBudgetForMonth(monthYear: String): Flow<Budget?> =
        budgetDao.getBudgetForMonth(monthYear)

    suspend fun setBudget(monthYear: String, amount: Double) {
        budgetDao.setBudget(Budget(monthYear = monthYear, limitAmount = amount))
    }
}