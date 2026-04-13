/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import io.alexsander.cashflow.presentation.ui.components.common.utils.getEffectiveDate
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

@Entity(tableName = "expenses")
class Expense() {
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0
    var amount: Double = 0.0
    var recurrenceName: String = Recurrence.NONE.name
    var note: String = ""
    var dateTimestamp: Long = System.currentTimeMillis()
    var categoryId: Long? = null

    @Ignore
    var category: Category? = null

    var recurrence: Recurrence
        get() = recurrenceName.toRecurrence()
        set(value) {
            recurrenceName = value.name
        }

    var date: LocalDateTime
        get() = LocalDateTime.ofInstant(Instant.ofEpochMilli(dateTimestamp), ZoneId.systemDefault())
        set(value) {
            dateTimestamp = value.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
        }

    constructor(
        amount: Double,
        recurrence: Recurrence,
        note: String,
        date: LocalDateTime,
        categoryId: Long?
    ) : this() {
        this.amount = amount
        this.recurrence = recurrence
        this.note = note
        this.date = date
        this.categoryId = categoryId
    }
}

data class DayExpenses(
    val expenses: MutableList<Expense>,
    val total: Double,
)

fun List<Expense>.groupByDayOfWeek(): Map<LocalDate, DayExpenses> {
    val dataMap: MutableMap<LocalDate, DayExpenses> = mutableMapOf()

    this.forEach { expense ->
        val date = expense.date.getEffectiveDate()

        val currentDayExpenses = dataMap.getOrPut(date) {
            DayExpenses(expenses = mutableListOf(), total = 0.0)
        }

        currentDayExpenses.expenses.add(expense)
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
