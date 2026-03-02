/*
 * Copyright (c) 2026. Created by Alexsander at 3/2. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components.utils

import java.time.LocalDate

fun LocalDate.formatDay(): String? {
    val today = LocalDate.now()
    val yesterday = LocalDate.now().minusDays(1)

    return when {
        this.isEqual(today) -> "Today"
        this.isEqual(yesterday) -> "Yesterday"
        this.year != today.year -> this.format(java.time.format.DateTimeFormatter.ofPattern("DDD, dd MMMM yyyy"))
        else -> this.format(java.time.format.DateTimeFormatter.ofPattern("E, dd MMM"))
    }
}