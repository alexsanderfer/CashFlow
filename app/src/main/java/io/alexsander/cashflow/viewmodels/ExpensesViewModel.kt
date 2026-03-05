package io.alexsander.cashflow.viewmodels

import androidx.lifecycle.ViewModel
import io.alexsander.cashflow.components.mock.mockExpenses
import io.alexsander.cashflow.models.Expense
import io.alexsander.cashflow.models.Recurrence
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class ExpensesState(
    val recurrence: Recurrence = Recurrence.DAILY,
    val sumTotal: Double = 0.0,
    val grandTotal: Double = 0.0,
    val expenses: List<Expense> = emptyList()
)

class ExpensesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ExpensesState())
    val uiState: StateFlow<ExpensesState> = _uiState.asStateFlow()

    init {
        updateExpenses(Recurrence.DAILY)
    }

    fun setRecurrence(recurrence: Recurrence) {
        updateExpenses(recurrence)
    }

    private fun updateExpenses(recurrence: Recurrence) {
        val today = LocalDate.now()
        val filteredExpenses = mockExpenses.filter { expense ->
            when (recurrence) {
                Recurrence.DAILY -> expense.date.toLocalDate().isEqual(today)
                Recurrence.WEEKLY -> ChronoUnit.DAYS.between(expense.date.toLocalDate(), today) < 7
                Recurrence.MONTHLY -> expense.date.month == today.month && expense.date.year == today.year
                Recurrence.YEARLY -> expense.date.year == today.year
                else -> true
            }
        }
        val total = filteredExpenses.sumOf { it.amount }
        val grandTotal = mockExpenses.sumOf { it.amount }
        _uiState.update { currentState ->
            currentState.copy(
                recurrence = recurrence,
                expenses = filteredExpenses,
                sumTotal = total,
                grandTotal = grandTotal
            )
        }
    }

}
