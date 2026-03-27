/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.usecase

import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.repository.CategoryRepository
import io.alexsander.cashflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow

class GetExpensesUseCase(private val repository: TransactionRepository) {
    operator fun invoke(recurrence: Recurrence): Flow<List<Expense>> = repository.getExpenses(recurrence)
}

class GetAllExpensesUseCase(private val repository: TransactionRepository) {
    operator fun invoke(): Flow<List<Expense>> = repository.getAllExpenses()
}

class GetIncomesUseCase(private val repository: TransactionRepository) {
    operator fun invoke(recurrence: Recurrence): Flow<List<Income>> = repository.getIncomes(recurrence)
}

class GetAllIncomesUseCase(private val repository: TransactionRepository) {
    operator fun invoke(): Flow<List<Income>> = repository.getAllIncomes()
}

class AddExpenseUseCase(private val repository: TransactionRepository) {
    suspend operator fun invoke(expense: Expense) = repository.addExpense(expense)
}

class AddIncomeUseCase(private val repository: TransactionRepository) {
    suspend operator fun invoke(income: Income) = repository.addIncome(income)
}

class GetCategoriesUseCase(private val repository: CategoryRepository) {
    operator fun invoke(): Flow<List<Category>> = repository.getCategories()
}

class AddCategoryUseCase(private val repository: CategoryRepository) {
    suspend operator fun invoke(category: Category) = repository.addCategory(category)
}

class DeleteCategoryUseCase(private val repository: CategoryRepository) {
    suspend operator fun invoke(category: Category) = repository.deleteCategory(category)
}
