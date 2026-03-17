package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.usecase.GetExpensesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ExpensesState(
    val recurrence: Recurrence = Recurrence.DAILY,
    val sumTotal: Double = 0.0,
    val grandTotal: Double = 0.0,
    val expenses: List<Expense> = emptyList()
)

class ExpensesViewModel(
    private val getExpensesUseCase: GetExpensesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ExpensesState())
    val uiState: StateFlow<ExpensesState> = _uiState.asStateFlow()

    init {
        setRecurrence(Recurrence.DAILY)
    }

    fun setRecurrence(recurrence: Recurrence) {
        viewModelScope.launch {
            getExpensesUseCase(recurrence).collectLatest { expenses ->
                _uiState.update { currentState ->
                    currentState.copy(
                        recurrence = recurrence,
                        expenses = expenses,
                        sumTotal = expenses.sumOf { it.amount }
                    )
                }
            }
        }
    }
}
