package com.spendsense.data.dao

import androidx.room.*
import com.spendsense.data.entities.Budget
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetDao {
    @Query("SELECT * FROM budget WHERE monthYear = :monthYear")
    fun getBudgetForMonth(monthYear: String): Flow<Budget?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setBudget(budget: Budget)
}