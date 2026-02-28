/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components.incomeList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.components.IncomeItem
import io.alexsander.cashflow.components.mock.mockIncomes
import io.alexsander.cashflow.models.Income
import io.alexsander.cashflow.models.Recurrence
import io.alexsander.cashflow.ui.theme.CashFlowTheme
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun IncomesList(
    modifier: Modifier = Modifier,
    incomes: List<Income>,
    recurrence: Recurrence = Recurrence.DAILY
) {
    val today = LocalDate.now()

    val groupedIncomes = when (recurrence) {
        Recurrence.DAILY -> incomes.groupBy { "Today" }
        Recurrence.WEEKLY -> incomes.groupBy { income ->
            when {
                income.date.isEqual(today) -> "Today"
                income.date.isEqual(today.minusDays(1)) -> "Yesterday"
                else -> income.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d"))
            }
        }

        Recurrence.MONTHLY -> incomes.groupBy { income ->
            val weekOfMonth = (income.date.dayOfMonth - 1) / 7 + 1
            "Week $weekOfMonth"
        }

        Recurrence.YEARLY -> incomes.groupBy { income ->
            income.date.format(DateTimeFormatter.ofPattern("MMMM"))
        }

        else -> incomes.groupBy { income ->
            income.date.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))
        }
    }

    val groupKeys = when (recurrence) {
        Recurrence.DAILY -> listOf("Today")
        Recurrence.WEEKLY -> {
            val keys = mutableListOf<String>()
            if (incomes.any { it.date.isEqual(today) }) keys.add("Today")
            if (incomes.any { it.date.isEqual(today.minusDays(1)) }) keys.add("Yesterday")
            val others = incomes
                .filter { !it.date.isEqual(today) && !it.date.isEqual(today.minusDays(1)) }
                .sortedByDescending { it.date }
                .map { it.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d")) }
                .distinct()
            keys.addAll(others)
            keys
        }

        Recurrence.MONTHLY -> {
            incomes.sortedByDescending { it.date }
                .map { income ->
                    val weekOfMonth = (income.date.dayOfMonth - 1) / 7 + 1
                    "Week $weekOfMonth"
                }
                .distinct()
        }

        Recurrence.YEARLY -> {
            incomes.sortedByDescending { it.date }
                .map { it.date.format(DateTimeFormatter.ofPattern("MMMM")) }
                .distinct()
        }

        else -> groupedIncomes.keys.toList()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(bottom = 68.dp),
    ) {
        groupKeys.forEach { groupName ->
            val groupIncomes = groupedIncomes[groupName] ?: emptyList()
            if (groupIncomes.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = groupName,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                items(groupIncomes) { income ->
                    IncomeItem(
                        amount = income.amount,
                        note = income.note,
                        recurrence = income.recurrence,
                        date = income.date,
                        category = income.category
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                }
                item {
                    val groupTotal = groupIncomes.sumOf { it.amount }
                    HorizontalDivider(
                        modifier = Modifier.padding(bottom = 8.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Total:",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = " ${getCurrencySymbol()} ${groupTotal.formatLocalizedAmount()}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun IncomesListPreview() {
    CashFlowTheme {
        Surface {
            IncomesList(incomes = mockIncomes)
        }
    }
}
