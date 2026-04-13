/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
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

@Entity(tableName = "incomes")
class Income() {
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
