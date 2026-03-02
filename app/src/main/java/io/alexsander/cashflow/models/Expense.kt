/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.models

import java.time.LocalDate
import kotlin.collections.listOf

data class Expense(
    val id: Int,
    val amount: Double,
    val recurrence: Recurrence,
    val note: String,
    val date: LocalDate,
    val category: Category
)
data class DayExpenses(
    val expenses: MutableList<Expense>,
    val total: Double,
)

fun List<Expense>.groupByDay(): MutableMap<LocalDate, DayExpenses> {
    val dataMap: MutableMap<LocalDate, DayExpenses> = mutableMapOf()

    this.forEach { expense ->
        val date = expense.date

        if (dataMap[date] == null) {
            dataMap[date] = DayExpenses(
                expenses = mutableListOf(),
                total = 0.0
            )
        }

        dataMap[date]?.expenses?.add(expense)
        dataMap[date]?.total?.plus(expense.amount)

    }

    return dataMap.toSortedMap { a, b ->
        when {
            a > b -> 1
            a < b -> -1
            else -> 0
        }
    }

}

