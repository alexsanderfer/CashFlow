/*
 * Copyright (c) 2026. Created by Alexsander at 3/2. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.alexsander.cashflow.components.expenseList.ExpensesList
import io.alexsander.cashflow.components.mock.mockExpenses
import io.alexsander.cashflow.models.DayExpenses
import io.alexsander.cashflow.models.Expense
import io.alexsander.cashflow.components.utils.*
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.models.Recurrence
import java.time.LocalDate

@Composable
fun ExpensesDayGroup(
    date: LocalDate,
    dayExpenses: DayExpenses,
    expenses: List<Expense>,
    category: Category
) {

    Column() {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date.formatDay() ?: "",
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(top = 4.dp, bottom = 4.dp),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f)
        )
    }

    ExpenseItem(
        expenses = expenses,
        amount = 10.0,
        note = "Netflix Subscription",
        recurrence = Recurrence.DAILY,
        date = date,
        category = category
    )
}