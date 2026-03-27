/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import io.alexsander.cashflow.domain.usecase.*

class ViewModelFactory(
    val getExpensesUseCase: GetExpensesUseCase,
    val getAllExpensesUseCase: GetAllExpensesUseCase,
    val getIncomesUseCase: GetIncomesUseCase,
    val getAllIncomesUseCase: GetAllIncomesUseCase,
    val addExpenseUseCase: AddExpenseUseCase,
    val addIncomeUseCase: AddIncomeUseCase,
    val getCategoriesUseCase: GetCategoriesUseCase,
    val addCategoryUseCase: AddCategoryUseCase,
    val deleteCategoryUseCase: DeleteCategoryUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(ExpensesViewModel::class.java) -> {
                ExpensesViewModel(getExpensesUseCase) as T
            }
            modelClass.isAssignableFrom(IncomesViewModel::class.java) -> {
                IncomesViewModel(getIncomesUseCase) as T
            }
            modelClass.isAssignableFrom(ReportsViewModel::class.java) -> {
                ReportsViewModel() as T
            }
            modelClass.isAssignableFrom(ReportPageViewModel::class.java) -> {
                throw IllegalArgumentException("ReportPageViewModel requires page and recurrence")
            }
            modelClass.isAssignableFrom(CategoriesViewModel::class.java) -> {
                CategoriesViewModel(
                    getCategoriesUseCase,
                    addCategoryUseCase,
                    deleteCategoryUseCase
                ) as T
            }
            modelClass.isAssignableFrom(AddViewModel::class.java) -> {
                AddViewModel(
                    addExpenseUseCase,
                    addIncomeUseCase,
                    getCategoriesUseCase
                ) as T
            }
            modelClass.isAssignableFrom(CustomDialogViewModel::class.java) -> {
                CustomDialogViewModel() as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
