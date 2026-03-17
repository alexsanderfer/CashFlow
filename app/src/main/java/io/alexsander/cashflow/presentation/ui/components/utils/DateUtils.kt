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
