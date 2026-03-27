package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.usecase.GetIncomesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IncomesState(
    val recurrence: Recurrence = Recurrence.DAILY,
    val sumTotal: Double = 0.0,
    val incomes: List<Income> = emptyList()
)

class IncomesViewModel(
    private val getIncomesUseCase: GetIncomesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(IncomesState())
    val uiState: StateFlow<IncomesState> = _uiState.asStateFlow()

    init {
        setRecurrence(Recurrence.DAILY)
    }

    fun setRecurrence(recurrence: Recurrence) {
        viewModelScope.launch {
            getIncomesUseCase(recurrence).collectLatest { incomes ->
                _uiState.update { currentState ->
                    currentState.copy(
                        recurrence = recurrence,
                        incomes = incomes,
                        sumTotal = incomes.sumOf { it.amount }
                    )
                }
            }
        }
    }
}
