package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ReportsState(
    val recurrence: Recurrence = Recurrence.WEEKLY,
    val recurrenceMenuOpened: Boolean = false,
    val selectedTab: TransactionType = TransactionType.EXPENSE
)

class ReportsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ReportsState())
    val uiState: StateFlow<ReportsState> = _uiState.asStateFlow()

    fun setRecurrence(recurrence: Recurrence) {
        _uiState.update { currentState ->
            currentState.copy(
                recurrence = recurrence
            )
        }
    }

    fun setSelectedTab(tab: TransactionType) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun openRecurrenceMenu() {
        _uiState.update { currentState ->
            currentState.copy(
                recurrenceMenuOpened = true
            )
        }
    }

    fun closeRecurrenceMenu() {
        _uiState.update { currentState ->
            currentState.copy(
                recurrenceMenuOpened = false
            )
        }
    }
}
