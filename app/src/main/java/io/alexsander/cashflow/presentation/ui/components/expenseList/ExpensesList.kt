/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.expenseList

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.presentation.ui.components.ExpensesDayGroup
import io.alexsander.cashflow.data.datasource.local.mockExpenses
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.groupByDayOfWeek
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme

@Composable
fun ExpensesList(
    modifier: Modifier = Modifier,
    expenses: List<Expense>,
    recurrence: Recurrence = Recurrence.DAILY
) {
    val groupedExpenses = expenses.groupByDayOfWeek()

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
