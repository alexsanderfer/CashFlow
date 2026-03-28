/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.alexsander.cashflow.R

enum class Recurrence(
    val nameRes: Int,
    val targetRes: Int,
    val genericTargetRes: Int
) {
    NONE(R.string.recurrence_none, R.string.none, R.string.recurrence_none),
    DAILY(R.string.recurrence_daily, R.string.today, R.string.recurrence_daily),
    WEEKLY(R.string.recurrence_weekly, R.string.recurrence_this_week, R.string.recurrence_weekly),
    MONTHLY(R.string.recurrence_monthly, R.string.recurrence_this_month, R.string.recurrence_monthly),
    YEARLY(R.string.recurrence_yearly, R.string.recurrence_this_year, R.string.recurrence_yearly);

    val nameLabel: String
        @Composable
        get() = stringResource(nameRes)

    val target: String
        @Composable
        get() = stringResource(targetRes)

    val genericTarget: String
        @Composable
        get() = stringResource(genericTargetRes)
}

fun String.toRecurrence(): Recurrence {
    return Recurrence.entries.find { it.name == this } ?: Recurrence.NONE
}
