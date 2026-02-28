/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.viewmodels

import androidx.lifecycle.ViewModel
import io.alexsander.cashflow.components.mock.mockIncomes
import io.alexsander.cashflow.models.Income
import io.alexsander.cashflow.models.Recurrence
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class IncomesState(
    val recurrence: Recurrence = Recurrence.DAILY,
    val sumTotal: Double = 0.0,
    val grandTotal: Double = 0.0,
    val incomes: List<Income> = emptyList()
)

class IncomesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(IncomesState())
    val uiState: StateFlow<IncomesState> = _uiState.asStateFlow()

    init {
        updateIncomes(Recurrence.DAILY)
    }

    fun setRecurrence(recurrence: Recurrence) {
        updateIncomes(recurrence)
    }

    private fun updateIncomes(recurrence: Recurrence) {
        val today = LocalDate.now()
        val filteredIncomes = mockIncomes.filter { income ->
            when (recurrence) {
                Recurrence.DAILY -> income.date.isEqual(today)
                Recurrence.WEEKLY -> ChronoUnit.DAYS.between(income.date, today) < 7
                Recurrence.MONTHLY -> income.date.month == today.month && income.date.year == today.year
                Recurrence.YEARLY -> income.date.year == today.year
                else -> true
            }
        }
        val total = filteredIncomes.sumOf { it.amount }
        val grandTotal = mockIncomes.sumOf { it.amount }
        _uiState.update { currentState ->
            currentState.copy(
                recurrence = recurrence,
                incomes = filteredIncomes,
                sumTotal = total,
                grandTotal = grandTotal
            )
        }
    }

}
