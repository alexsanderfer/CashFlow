/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.data.repository

import io.alexsander.cashflow.data.datasource.local.mockExpenses
import io.alexsander.cashflow.data.datasource.local.mockIncomes
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.repository.CategoryRepository
import io.alexsander.cashflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class TransactionRepositoryImpl : TransactionRepository {
    private val _expenses = MutableStateFlow(mockExpenses)
    private val _incomes = MutableStateFlow(mockIncomes)

    override fun getExpenses(recurrence: Recurrence): Flow<List<Expense>> {
        return _expenses.map { expenses ->
            val today = LocalDate.now()
            expenses.filter { expense ->
                when (recurrence) {
                    Recurrence.DAILY -> expense.date.toLocalDate().isEqual(today)
                    Recurrence.WEEKLY -> ChronoUnit.DAYS.between(expense.date.toLocalDate(), today) < 7
                    Recurrence.MONTHLY -> expense.date.month == today.month && expense.date.year == today.year
                    Recurrence.YEARLY -> expense.date.year == today.year
                    else -> true
                }
            }
        }
    }

    override fun getIncomes(recurrence: Recurrence): Flow<List<Income>> {
        return _incomes.map { incomes ->
            val today = LocalDate.now()
            incomes.filter { income ->
                when (recurrence) {
                    Recurrence.DAILY -> income.date.isEqual(today)
                    Recurrence.WEEKLY -> ChronoUnit.DAYS.between(income.date, today) < 7
                    Recurrence.MONTHLY -> income.date.month == today.month && income.date.year == today.year
                    Recurrence.YEARLY -> income.date.year == today.year
                    else -> true
                }
            }
        }
    }

    override fun getAllExpenses(): Flow<List<Expense>> = _expenses

    override fun getAllIncomes(): Flow<List<Income>> = _incomes

    override suspend fun addExpense(expense: Expense) {
        _expenses.value = _expenses.value + expense
    }

    override suspend fun addIncome(income: Income) {
        _incomes.value = _incomes.value + income
    }
}

class CategoryRepositoryImpl : CategoryRepository {
    private val _categories = MutableStateFlow(
        (mockExpenses.map { it.category } + mockIncomes.map { it.category }).distinctBy { it.name }
    )

    override fun getCategories(): Flow<List<Category>> = _categories

    override suspend fun addCategory(category: Category) {
        _categories.value = _categories.value + category
    }

    override suspend fun deleteCategory(category: Category) {
        _categories.value = _categories.value.filter { it.name != category.name }
    }
}
