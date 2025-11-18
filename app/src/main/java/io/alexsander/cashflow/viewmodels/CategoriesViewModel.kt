/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.viewmodels

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.pages.Categories
import io.alexsander.cashflow.ui.theme.Primary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CategoriesState(
    val newCategoryColor: Color = Primary,
    val newCategoryName: String = "",
    val colorPickerShowing: Boolean = false,
    val categories: List<Category> = listOf(
        Category(name = "Bills", color = Color.Red),
        Category(name = "Subscriptions", color = Color.Blue),
        Category(name = "Food", color = Color.Yellow),
        Category(name = "Take out", color = Color.Cyan),
        Category(name = "Hobbies", color = Color.Gray),
    )
)


class CategoriesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CategoriesState())
    val uiState: StateFlow<CategoriesState> = _uiState.asStateFlow()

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
        _uiState.update { currentState ->
            currentState.copy(
                colorPickerShowing = true
            )
        }
    }

    fun hideColorPicker() {
        _uiState.update { currentState ->
            currentState.copy(
                colorPickerShowing = false
            )
        }
    }

    fun createNewCategory() {
        val newCategoriesList = mutableListOf(
            Category(
                name = _uiState.value.newCategoryName,
                color = _uiState.value.newCategoryColor
            )
        )


        newCategoriesList.addAll(
            _uiState.value.categories
        )

        _uiState.update {
            it.copy(
                categories = newCategoriesList,
                newCategoryName = "",
                newCategoryColor = Primary,
                colorPickerShowing = false
            )
        }
    }

    fun deleteCategory(category: Category) {
        val newCategoriesList = _uiState.value.categories.toMutableList()
        newCategoriesList.removeIf { it.id == category.id }
        _uiState.update {
            it.copy(categories = newCategoriesList)
        }
    }

}