/*
 * Copyright (c) 2025. Created by Alexsander at 10/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.viewmodels

import androidx.lifecycle.ViewModel
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.models.Recurrence
import io.alexsander.cashflow.models.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate

data class AddScreenState(
    val amount: String = "",
    val recurrence: Recurrence = Recurrence.NONE,
    val date: LocalDate = LocalDate.now(),
    val note: String = "",
    val category: String? = null, // TODO: Is to be the category Modal.
    //val categories: RealmResults<Category>? = null
    val transactionType: TransactionType = TransactionType.EXPENSE,
)

class AddViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AddScreenState())
    val uiState: StateFlow<AddScreenState> = _uiState.asStateFlow()

    fun setAmount(amount: String) {
        var parsed = amount.toDoubleOrNull()

        if (amount.isEmpty()) {
            parsed = 0.0
        }

        if (parsed != null) {
            _uiState.update { currentState ->
                currentState.copy(
                    amount = amount.trim().ifEmpty { "0" },
                )
            }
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

    // Accept Category object
    fun setCategory(category: Category) { // TODO: Replace String with Category Model
        _uiState.update { currentState ->
            currentState.copy(category = category.name)
        }
    }

    // Backwards-compatible overload: accept category name directly
    fun setCategory(categoryName: String) {
        _uiState.update { currentState ->
            currentState.copy(category = categoryName)
        }
    }

    fun setTransactionType(type: TransactionType) {
        _uiState.update { it.copy(transactionType = type) }
    }

    fun submitExpense() {
        // TODO: Save to localdb
    }

}

// https://youtu.be/v3yXXDm6GN8