/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import io.alexsander.cashflow.presentation.ui.components.utils.getEffectiveDate
import java.time.LocalDate
import java.time.LocalDateTime

data class Income(
    val id: Int,
    val amount: Double,
    val recurrence: Recurrence,
    val note: String,
    val date: LocalDateTime,
    val category: Category
)

data class DayIncomes(
    val incomes: MutableList<Income>,
    val total: Double,
)

fun List<Income>.groupByDayOfWeek(): Map<LocalDate, DayIncomes> {
    val dataMap: MutableMap<LocalDate, DayIncomes> = mutableMapOf()

    this.forEach { income ->
        val date = income.date.getEffectiveDate()

        val currentDayIncomes = dataMap.getOrPut(date) {
            DayIncomes(incomes = mutableListOf(), total = 0.0)
        }

        currentDayIncomes.incomes.add(income)
        dataMap[date] = currentDayIncomes.copy(
            total = currentDayIncomes.total + income.amount
        )
    }

    dataMap.values.forEach { dayIncomes ->
        dayIncomes.incomes.sortBy { income -> income.date }
    }

    return dataMap.toSortedMap(compareByDescending { it })
}

fun List<Income>.groupByDayInWeek(): Map<String, DayIncomes> {
    val dataMap: MutableMap<String, DayIncomes> = mutableMapOf()

    this.forEach { income ->
        val dayOfWeek = income.date.toLocalDate().dayOfWeek.name

        if (dataMap[dayOfWeek] == null) {
            dataMap[dayOfWeek] = DayIncomes(incomes = mutableListOf(), total = 0.0)
        }

        dataMap[dayOfWeek]!!.incomes.add(income)
        dataMap[dayOfWeek] = dataMap[dayOfWeek]!!.copy(
            total = dataMap[dayOfWeek]!!.total + income.amount
        )
    }

    return dataMap.toSortedMap(compareByDescending { it })
}

fun List<Income>.groupByMonth(): Map<String, DayIncomes> {
    val dataMap: MutableMap<String, DayIncomes> = mutableMapOf()

    this.forEach { income ->
        val month = income.date.month.name

        if (dataMap[month] == null) {
            dataMap[month] = DayIncomes(incomes = mutableListOf(), total = 0.0)
        }

        dataMap[month]!!.incomes.add(income)
        dataMap[month] = dataMap[month]!!.copy(
            total = dataMap[month]!!.total + income.amount
        )
    }

    return dataMap
}
