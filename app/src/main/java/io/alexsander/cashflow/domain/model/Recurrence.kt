/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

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
        "Daily", "Today" -> Recurrence.DAILY
        "Weekly", "This week" -> Recurrence.WEEKLY
        "Monthly", "This month" -> Recurrence.MONTHLY
        "Yearly", "This year" -> Recurrence.YEARLY
        else -> Recurrence.NONE
    }
}
