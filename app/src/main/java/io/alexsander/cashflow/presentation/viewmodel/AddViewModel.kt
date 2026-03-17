/*
 * Copyright (c) 2025. Created by Alexsander at 10/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.domain.usecase.AddExpenseUseCase
import io.alexsander.cashflow.domain.usecase.AddIncomeUseCase
import io.alexsander.cashflow.domain.usecase.GetCategoriesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

data class AddScreenState(
    val amount: String = "",
    val recurrence: Recurrence = Recurrence.NONE,
    val date: LocalDate = LocalDate.now(),
    val note: String = "",
    val category: Category? = null,
    val categories: List<Category> = emptyList(),
    val transactionType: TransactionType = TransactionType.EXPENSE,
)

class AddViewModel(
    private val addExpenseUseCase: AddExpenseUseCase,
    private val addIncomeUseCase: AddIncomeUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddScreenState())
    val uiState: StateFlow<AddScreenState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getCategoriesUseCase().collectLatest { categories ->
                _uiState.update { it.copy(categories = categories) }
            }
        }
    }

    fun setAmount(amount: String) {
        _uiState.update { currentState ->
            currentState.copy(
                amount = amount.trim(),
            )
        }
    }

    fun setRecurrence(recurrence: Recurrence) {
        _uiState.update { currentState ->
            currentState.copy(recurrence = recurrence)
        }
    }

    fun setDate(date: LocalDate) {
        _uiState.update { currentState ->
            currentState.copy(date = date)
        }
    }

    fun setNote(note: String) {
        _uiState.update { currentState ->
            currentState.copy(note = note)
        }
    }

    fun setCategory(category: Category) {
        _uiState.update { currentState ->
            currentState.copy(category = category)
        }
    }

    fun setTransactionType(type: TransactionType) {
        _uiState.update { it.copy(transactionType = type) }
    }

    fun submitTransaction() {
        val amount = _uiState.value.amount.toDoubleOrNull() ?: return
        val category = _uiState.value.category ?: return
        
        viewModelScope.launch {
            if (_uiState.value.transactionType == TransactionType.EXPENSE) {
                addExpenseUseCase(
                    Expense(
                        id = 0,
                        amount = amount,
                        recurrence = _uiState.value.recurrence,
                        note = _uiState.value.note,
                        date = _uiState.value.date.atTime(LocalTime.now()),
                        category = category
                    )
                )
            } else {
                addIncomeUseCase(
                    Income(
                        id = 0,
                        amount = amount,
                        recurrence = _uiState.value.recurrence,
                        note = _uiState.value.note,
                        date = _uiState.value.date,
                        category = category
                    )
                )
            }
            // Reset state
            _uiState.update { AddScreenState(categories = it.categories) }
        }
    }
}

// https://youtu.be/v3yXXDm6GN8