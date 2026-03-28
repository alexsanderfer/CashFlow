/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

enum class Recurrence(val nameLabel: String, val target: String, val genericTarget: String) {
    NONE("None", "None", "None"),
    DAILY("Daily", "Today", "Daily"),
    WEEKLY("Weekly", "This week", "Weekly"),
    MONTHLY("Monthly", "This month", "Monthly"),
    YEARLY("Yearly", "This year", "Yearly")
}

fun String.toRecurrence(): Recurrence {
    return Recurrence.entries.find { it.nameLabel == this || it.target == this || it.name == this } ?: Recurrence.NONE
}
