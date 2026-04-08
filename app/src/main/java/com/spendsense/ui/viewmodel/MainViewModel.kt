package com.spendsense.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.spendsense.data.entities.*
import com.spendsense.data.repository.FinanceRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FinanceRepository(application)

    private val _currentMonthYear = MutableStateFlow(getCurrentMonthYear())
    val currentMonthYear: StateFlow<String> = _currentMonthYear

    val allExpenses = repository.getAllExpenses()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val allIncomes = repository.getAllIncomes()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val totalExpenseMonth = _currentMonthYear.flatMapLatest { monthYear ->
        flow { emit(repository.getTotalExpenseForMonth(monthYear)) }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    val totalIncomeMonth = _currentMonthYear.flatMapLatest { monthYear ->
        flow { emit(repository.getTotalIncomeForMonth(monthYear)) }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    val categoryExpenses = _currentMonthYear.flatMapLatest { monthYear ->
        flow { emit(repository.getCategoryWiseExpense(monthYear)) }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val budget = _currentMonthYear.flatMapLatest { monthYear ->
        repository.getBudgetForMonth(monthYear)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun addExpense(expense: Expense) = viewModelScope.launch { repository.addExpense(expense) }
    fun deleteExpense(expense: Expense) = viewModelScope.launch { repository.deleteExpense(expense) }
    fun addIncome(income: Income) = viewModelScope.launch { repository.addIncome(income) }
    fun deleteIncome(income: Income) = viewModelScope.launch { repository.deleteIncome(income) }
    fun setBudget(amount: Double) = viewModelScope.launch {
        repository.setBudget(_currentMonthYear.value, amount)
    }
    fun updateMonthYear(monthYear: String) { _currentMonthYear.value = monthYear }

    private fun getCurrentMonthYear(): String {
        return SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
    }
}