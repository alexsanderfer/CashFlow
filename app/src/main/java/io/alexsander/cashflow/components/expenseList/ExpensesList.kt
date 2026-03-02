/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components.expenseList

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.components.ExpenseItem
import io.alexsander.cashflow.components.ExpensesDayGroup
import io.alexsander.cashflow.components.mock.mockExpenses
import io.alexsander.cashflow.models.Expense
import io.alexsander.cashflow.models.Recurrence
import io.alexsander.cashflow.models.groupByDay
import io.alexsander.cashflow.ui.theme.CashFlowTheme
import java.time.LocalDate

@Composable
fun ExpensesList(
    modifier: Modifier = Modifier,
    expenses: List<Expense>,
    recurrence: Recurrence = Recurrence.DAILY
) {
    val today = LocalDate.now()
    val groupedExpenses = expenses.groupByDay()

    LazyColumn(
        modifier = Modifier
            .fillMaxHeight()
            .padding(bottom = 68.dp),
    ) {
        itemsIndexed(
            ArrayList(groupedExpenses.keys),
            key = { _, date -> date }
        ) { index, date ->
            if (groupedExpenses[date] != null) {
                ExpensesDayGroup(
                    date = date,
                    dayExpenses = groupedExpenses[date]!!,
                    expenses = expenses,
                    category = expenses[index].category,
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
        }
    }

    /*val groupedExpenses = when (recurrence) {
        Recurrence.DAILY -> expenses.groupBy { "Today" }
        Recurrence.WEEKLY -> expenses.groupBy { expense ->
            when {
                expense.date.isEqual(today) -> "Today"
                expense.date.isEqual(today.minusDays(1)) -> "Yesterday"
                else -> expense.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d"))
            }
        }

        Recurrence.MONTHLY -> expenses.groupBy { expense ->
            val weekOfMonth = (expense.date.dayOfMonth - 1) / 7 + 1
            "Week $weekOfMonth"
        }

        Recurrence.YEARLY -> expenses.groupBy { expense ->
            expense.date.format(DateTimeFormatter.ofPattern("MMMM"))
        }

        else -> expenses.groupBy { expense ->
            expense.date.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))
        }
    }

    val groupKeys = when (recurrence) {
        Recurrence.DAILY -> listOf("Today")
        Recurrence.WEEKLY -> {
            val keys = mutableListOf<String>()
            if (expenses.any { it.date.isEqual(today) }) keys.add("Today")
            if (expenses.any { it.date.isEqual(today.minusDays(1)) }) keys.add("Yesterday")
            val others = expenses
                .filter { !it.date.isEqual(today) && !it.date.isEqual(today.minusDays(1)) }
                .sortedByDescending { it.date }
                .map { it.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d")) }
                .distinct()
            keys.addAll(others)
            keys
        }

        Recurrence.MONTHLY -> {
            expenses.sortedByDescending { it.date }
                .map { expense ->
                    val weekOfMonth = (expense.date.dayOfMonth - 1) / 7 + 1
                    "Week $weekOfMonth"
                }
                .distinct()
        }

        Recurrence.YEARLY -> {
            expenses.sortedByDescending { it.date }
                .map { it.date.format(DateTimeFormatter.ofPattern("MMMM")) }
                .distinct()
        }

        else -> groupedExpenses.keys.toList()
    }*/

    /* LazyColumn(
         modifier = modifier.fillMaxSize().padding(bottom = 68.dp),
     ) {
         groupKeys.forEach { groupName ->
             val groupExpenses = groupedExpenses[groupName] ?: emptyList()
             if (groupExpenses.isNotEmpty()) {
                 item {
                     Row(
                         modifier = Modifier
                             .fillMaxWidth()
                             .padding(top = 16.dp, bottom = 4.dp),
                         horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
                     ) {
                         Text(
                             text = groupName,
                             style = MaterialTheme.typography.titleSmall,
                             fontWeight = FontWeight.Bold,
                             color = MaterialTheme.colorScheme.primary
                         )
                     }
                     HorizontalDivider(
                         modifier = Modifier.padding(bottom = 8.dp),
                         color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                     )
                 }
                 items(groupExpenses) { expense ->
                     ExpenseItem(
                         amount = expense.amount,
                         note = expense.note,
                         recurrence = expense.recurrence,
                         date = expense.date,
                         category = expense.category
                     )
                     Spacer(modifier = Modifier.padding(4.dp))
                 }
                 item {
                     val groupTotal = groupExpenses.sumOf { it.amount }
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

         item {
             Spacer(modifier = Modifier.height(48.dp))
         }
     }*/
}

@Preview(showBackground = true)
@Composable
private fun ExpensesListPreview() {
    CashFlowTheme {
        Surface {
            ExpensesList(expenses = mockExpenses)
        }
    }
}
