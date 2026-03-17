/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.repository

import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getExpenses(recurrence: Recurrence): Flow<List<Expense>>
    fun getIncomes(recurrence: Recurrence): Flow<List<Income>>
    fun getAllExpenses(): Flow<List<Expense>>
    fun getAllIncomes(): Flow<List<Income>>
    suspend fun addExpense(expense: Expense)
    suspend fun addIncome(income: Income)
}

interface CategoryRepository {
    fun getCategories(): Flow<List<Category>>
    suspend fun addCategory(category: Category)
    suspend fun deleteCategory(category: Category)
}
