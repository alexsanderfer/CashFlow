/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.incomeList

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
import io.alexsander.cashflow.presentation.ui.components.IncomesDayGroup
import io.alexsander.cashflow.data.datasource.local.mockIncomes
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.groupByDayOfWeek
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme

@Composable
fun IncomesList(
    modifier: Modifier = Modifier,
    incomes: List<Income>,
    recurrence: Recurrence = Recurrence.DAILY
) {
    val groupedIncomes = incomes.groupByDayOfWeek()

    LazyColumn(
        modifier = Modifier
            .fillMaxHeight()
            .padding(bottom = 68.dp),
    ) {
        itemsIndexed(
            ArrayList(groupedIncomes.keys),
            key = { _, date -> date }
        ) { index, date ->
            if (groupedIncomes[date] != null) {
                IncomesDayGroup(
                    date = date,
                    dayIncomes = groupedIncomes[date]!!,
                    category = groupedIncomes[date]!!.incomes.first().category,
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
private fun IncomesListPreview() {
    CashFlowTheme {
        Surface {
            IncomesList(incomes = mockIncomes)
        }
    }
}
