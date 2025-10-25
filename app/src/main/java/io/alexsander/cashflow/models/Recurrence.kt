/*
 * Copyright (c) 2025. Created by Alexsander at 10/25. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.models

sealed class Recurrence(val name: String, val target: String) {
    object NONE : Recurrence("None", "None")
    object DAILY : Recurrence("Daily", "Today")
    object WEEKLY : Recurrence("Weekly", "This week")
    object MONTHLY : Recurrence("Monthly", "This month")
    object YEARLY : Recurrence("Yearly", "This year")
}

fun String.toRecurrence(): Recurrence {
    return when (this) {
        "None" -> Recurrence.NONE
        "Daily" -> Recurrence.DAILY
        "Weekly" -> Recurrence.WEEKLY
        "Monthly" -> Recurrence.MONTHLY
        "Yearly" -> Recurrence.YEARLY
        else -> Recurrence.NONE
    }
}

// https://youtu.be/v3yXXDm6GN8