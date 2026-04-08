package com.spendsense.data.dao

import androidx.room.*
import com.spendsense.data.entities.Income
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {
    @Query("SELECT * FROM incomes ORDER BY date DESC")
    fun getAllIncomes(): Flow<List<Income>>

    @Insert
    suspend fun insertIncome(income: Income)

    @Delete
    suspend fun deleteIncome(income: Income)

    @Query("SELECT SUM(amount) FROM incomes WHERE strftime('%Y-%m', date/1000, 'unixepoch') = :monthYear")
    suspend fun getTotalIncomeForMonth(monthYear: String): Double?
}