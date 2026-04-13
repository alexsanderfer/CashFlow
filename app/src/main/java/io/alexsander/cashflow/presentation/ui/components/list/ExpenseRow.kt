/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.presentation.ui.components.common.CategoryBadge
import io.alexsander.cashflow.presentation.ui.components.common.utils.getEffectiveDate
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ExpenseRow(
    modifier: Modifier = Modifier,
    amount: Double,
    note: String,
    expenses: Expense,
    recurrence: Recurrence,
    date: LocalDateTime,
    category: Category?
) {
    val amountAndSymbol = "- ${getCurrencySymbol()} ${amount.formatLocalizedAmount()}"

    val effectiveDate = date.getEffectiveDate()
    val isToday = effectiveDate.isEqual(LocalDate.now())

    // If it's today (considering the 00:00 - 04:00 window), show only time.
    val formattedDateTime = if (isToday) {
        date.format(DateTimeFormatter.ofPattern("HH:mm"))
    } else {
        date.format(DateTimeFormatter.ofPattern("MMM d, HH:mm"))
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = expenses.note,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 2.dp),
            )
            Text(
                text = amountAndSymbol,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.SemiBold,
                textAlign = androidx.compose.ui.text.style.TextAlign.End,
            )
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            category?.let { CategoryBadge(category = it) }

            Text(
                text = formattedDateTime,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseRowPreview() {
    val category = Category("Food", Color.Red)
    val expense = Expense(
        amount = 50.0,
        recurrence = Recurrence.DAILY,
        note = "Lunch",
        date = LocalDateTime.now(),
        categoryId = 0L
    ).apply {
        this.category = category
    }
    CashFlowTheme {
        ExpenseRow(
            amount = expense.amount,
            note = expense.note,
            expenses = expense,
            recurrence = expense.recurrence,
            date = expense.date,
            category = expense.category,
            modifier = Modifier.padding(16.dp)
        )
    }
}
