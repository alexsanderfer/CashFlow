/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.usecase.AddCategoryUseCase
import io.alexsander.cashflow.domain.usecase.DeleteCategoryUseCase
import io.alexsander.cashflow.domain.usecase.GetCategoriesUseCase
import io.alexsander.cashflow.presentation.ui.theme.Primary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CategoriesState(
    val newCategoryColor: Color = Primary,
    val newCategoryName: String = "",
    val colorPickerShowing: Boolean = false,
    val categories: List<Category> = listOf()
)


class CategoriesViewModel(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val addCategoryUseCase: AddCategoryUseCase,
    private val deleteCategoryUseCase: DeleteCategoryUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(CategoriesState())
    val uiState: StateFlow<CategoriesState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getCategoriesUseCase().collectLatest { categories ->
                _uiState.update { it.copy(categories = categories) }
            }
        }
    }

    fun setCategoryNewColor(color: Color) {
        _uiState.update {
            it.copy(newCategoryColor = color)
        }
    }

    fun setNewCategoryName(name: String) {
        _uiState.update {
            it.copy(newCategoryName = name)
        }
    }

    fun showColorPicker() {
        _uiState.update { it.copy(colorPickerShowing = true) }
    }

    fun hideColorPicker() {
        _uiState.update { it.copy(colorPickerShowing = false) }
    }

    fun createNewCategory() {
        viewModelScope.launch {
            val category = Category(
                name = _uiState.value.newCategoryName,
                color = _uiState.value.newCategoryColor
            )
            addCategoryUseCase(category)
            _uiState.update {
                it.copy(
                    newCategoryName = "",
                    newCategoryColor = Primary,
                    colorPickerShowing = false
                )
            }
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            deleteCategoryUseCase(category)
        }
    }
}
