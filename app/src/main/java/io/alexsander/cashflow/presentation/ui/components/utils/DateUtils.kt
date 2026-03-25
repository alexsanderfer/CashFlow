/*
 * Copyright (c) 2026. Created by Alexsander at 3/2. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.utils

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

fun LocalDate.formatDay(): String? {
    val today = LocalDate.now()
    val yesterday = today.minusDays(1)

    return when {
        this.isEqual(today) -> "Today"
        this.isEqual(yesterday) -> "Yesterday"
        this.year != today.year -> this.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy"))
        else -> this.format(DateTimeFormatter.ofPattern("EEEE, dd MMM"))
    }
}

fun LocalDateTime.getEffectiveDate(): LocalDate {
    // If you want to consider "night" as the same day until a certain hour (e.g., 4 AM),
    // or if you have specific logic for 00:00.
    // However, usually 00:00 IS the next day.
    // The user said "if the time pass the 00:00 he need be yesterday".
    // This typically means they want to treat early morning hours as the previous day.
    
    // Let's assume the user wants anything before, say, 4:00 AM to be considered "yesterday".
    return if (this.hour < 4) {
        this.toLocalDate().minusDays(1)
    } else {
        this.toLocalDate()
    }
}

data class DateRange(val start: LocalDate, val end: LocalDate, val daysInRange: Int)

fun calculateDateRange(recurrence: io.alexsander.cashflow.domain.model.Recurrence, page: Int): DateRange {
    val today = LocalDate.now()
    return when (recurrence) {
        io.alexsander.cashflow.domain.model.Recurrence.DAILY -> {
            val date = today.minusDays(page.toLong())
            DateRange(date, date, 1)
        }
        io.alexsander.cashflow.domain.model.Recurrence.WEEKLY -> {
            val start = today.minusDays(page.toLong() * 7 + 6)
            val end = today.minusDays(page.toLong() * 7)
            DateRange(start, end, 7)
        }
        io.alexsander.cashflow.domain.model.Recurrence.MONTHLY -> {
            val start = today.minusMonths(page.toLong()).withDayOfMonth(1)
            val end = today.minusMonths(page.toLong()).withDayOfMonth(today.minusMonths(page.toLong()).lengthOfMonth())
            val days = java.time.temporal.ChronoUnit.DAYS.between(start, end).toInt() + 1
            DateRange(start, end, days)
        }
        io.alexsander.cashflow.domain.model.Recurrence.YEARLY -> {
            val start = today.minusYears(page.toLong()).withDayOfYear(1)
            val end = today.minusYears(page.toLong()).withDayOfYear(today.minusYears(page.toLong()).lengthOfYear())
            val days = java.time.temporal.ChronoUnit.DAYS.between(start, end).toInt() + 1
            DateRange(start, end, days)
        }
        else -> DateRange(today, today, 1)
    }
}
