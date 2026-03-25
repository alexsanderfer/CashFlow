/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

sealed class Recurrence(val name: String, val target: String, val genericTarget: String) {
    object NONE : Recurrence("None", "None", "None")
    object DAILY : Recurrence("Daily", "Today", "Daily")
    object WEEKLY : Recurrence("Weekly", "This week", "Weekly")
    object MONTHLY : Recurrence("Monthly", "This month", "Monthly")
    object YEARLY : Recurrence("Yearly", "This year", "Yearly")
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
