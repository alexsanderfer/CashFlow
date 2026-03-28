/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.data.repository

import io.alexsander.cashflow.data.datasource.local.CategoryDao
import io.alexsander.cashflow.data.datasource.local.ExpenseDao
import io.alexsander.cashflow.data.datasource.local.IncomeDao
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.repository.CategoryRepository
import io.alexsander.cashflow.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class TransactionRepositoryImpl(
    private val expenseDao: ExpenseDao,
    private val incomeDao: IncomeDao,
    private val categoryDao: CategoryDao
) : TransactionRepository {

    private fun <T> Flow<List<T>>.withCategories(
        categoryFetcher: suspend (Long) -> Category?
    ): Flow<List<T>> where T : Any {
        return this.map { items ->
            items.forEach { item ->
                if (item is Expense) {
                    item.categoryId?.let { id ->
                        item.category = categoryFetcher(id)
                    }
                } else if (item is Income) {
                    item.categoryId?.let { id ->
                        item.category = categoryFetcher(id)
                    }
                }
            }
            items
        }
    }

    override fun getExpenses(recurrence: Recurrence): Flow<List<Expense>> {
        return getAllExpenses().map { expenses ->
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
        return getAllIncomes().map { incomes ->
            val today = LocalDate.now()
            incomes.filter { income ->
                when (recurrence) {
                    Recurrence.DAILY -> income.date.toLocalDate().isEqual(today)
                    Recurrence.WEEKLY -> ChronoUnit.DAYS.between(income.date.toLocalDate(), today) < 7
                    Recurrence.MONTHLY -> income.date.month == today.month && income.date.year == today.year
                    Recurrence.YEARLY -> income.date.year == today.year
                    else -> true
                }
            }
        }
    }

    override fun getAllExpenses(): Flow<List<Expense>> {
        return combine(expenseDao.getAllExpenses(), categoryDao.getAllCategories()) { expenses, categories ->
            expenses.forEach { expense ->
                expense.category = categories.find { it.id == expense.categoryId }
            }
            expenses
        }
    }

    override fun getAllIncomes(): Flow<List<Income>> {
        return combine(incomeDao.getAllIncomes(), categoryDao.getAllCategories()) { incomes, categories ->
            incomes.forEach { income ->
                income.category = categories.find { it.id == income.categoryId }
            }
            incomes
        }
    }

    override suspend fun addExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    override suspend fun addIncome(income: Income) {
        incomeDao.insertIncome(income)
    }
}

class CategoryRepositoryImpl(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getCategories(): Flow<List<Category>> = categoryDao.getAllCategories()

    override suspend fun addCategory(category: Category) {
        categoryDao.insertCategory(category)
    }

    override suspend fun deleteCategory(category: Category) {
        categoryDao.deleteCategory(category)
    }
}
