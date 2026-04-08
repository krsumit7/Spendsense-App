package com.spendsense.data.dao

import androidx.room.*
import com.spendsense.data.entities.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    @Insert
    suspend fun insertExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("SELECT SUM(amount) FROM expenses WHERE strftime('%Y-%m', date/1000, 'unixepoch') = :monthYear")
    suspend fun getTotalExpenseForMonth(monthYear: String): Double?

    @Query("SELECT category, SUM(amount) as total FROM expenses WHERE strftime('%Y-%m', date/1000, 'unixepoch') = :monthYear GROUP BY category")
    suspend fun getCategoryWiseExpense(monthYear: String): List<CategoryExpense>
}

data class CategoryExpense(val category: String, val total: Double)