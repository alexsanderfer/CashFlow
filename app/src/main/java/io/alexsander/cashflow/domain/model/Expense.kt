/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import io.alexsander.cashflow.presentation.ui.components.utils.getEffectiveDate
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.collections.forEach

data class Expense(
    val id: Int,
    val amount: Double,
    val recurrence: Recurrence,
    val note: String,
    val date: LocalDateTime,
    val category: Category
)

data class DayExpenses(
    val expenses: MutableList<Expense>,
    val total: Double,
)

fun List<Expense>.groupByDayOfWeek(): Map<LocalDate, DayExpenses> {
    val dataMap: MutableMap<LocalDate, DayExpenses> = mutableMapOf()

    this.forEach { expense ->
        // Using the effective date logic to group expenses
        val date = expense.date.getEffectiveDate()

        val currentDayExpenses = dataMap.getOrPut(date) {
            DayExpenses(expenses = mutableListOf(), total = 0.0)
        }

        currentDayExpenses.expenses.add(expense)
        // Note: the original total plus was not reassigned
        dataMap[date] = currentDayExpenses.copy(
            total = currentDayExpenses.total + expense.amount
        )
    }

    dataMap.values.forEach { dayExpenses ->
        dayExpenses.expenses.sortBy { expense -> expense.date }
    }

    return dataMap.toSortedMap(compareByDescending { it })
}


fun List<Expense>.groupByDayInWeek(): Map<String, DayExpenses> {
    val dataMap: MutableMap<String, DayExpenses> = mutableMapOf()

    this.forEach { expense ->
        // Using the effective date logic to group expenses
        val dayOfWeek = expense.date.toLocalDate().dayOfWeek.name

        if (dataMap[dayOfWeek] == null) {
            dataMap[dayOfWeek] = DayExpenses(expenses = mutableListOf(), total = 0.0)
        }

        dataMap[dayOfWeek]!!.expenses.add(expense)
        dataMap[dayOfWeek] = dataMap[dayOfWeek]!!.copy(
            total = dataMap[dayOfWeek]!!.total + expense.amount
        )

    }

    return dataMap.toSortedMap(compareByDescending { it })
}

fun List<Expense>.groupByMonth(): Map<String, DayExpenses> {
    val dataMap: MutableMap<String, DayExpenses> = mutableMapOf()

    this.forEach { expense ->
        val month = expense.date.month.name

        if (dataMap[month] == null) {
            dataMap[month] = DayExpenses(expenses = mutableListOf(), total = 0.0)
        }

        dataMap[month]!!.expenses.add(expense)
        dataMap[month] = dataMap[month]!!.copy(
            total = dataMap[month]!!.total + expense.amount
        )
    }

    return dataMap
}
