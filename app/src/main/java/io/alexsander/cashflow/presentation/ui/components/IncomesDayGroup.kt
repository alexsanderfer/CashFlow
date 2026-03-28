/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.alexsander.cashflow.domain.model.DayIncomes
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.presentation.ui.components.utils.*
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import java.time.LocalDate

@Composable
fun IncomesDayGroup(
    date: LocalDate,
    dayIncomes: DayIncomes,
    category: Category? = null
) {
    val getTotalDayIncomeSum = dayIncomes.total
    val getTotalAmountAndSymbol =
        "+ ${getCurrencySymbol()} ${getTotalDayIncomeSum.formatLocalizedAmount()}"

    Column {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = date.formatDay() ?: "",
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .align(Alignment.CenterHorizontally)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            MaterialTheme.colorScheme.secondary.copy(0.2f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier.padding(top = 4.dp, bottom = 4.dp),
        ) {
            dayIncomes.incomes.forEach { income ->
                IncomeRow(
                    income = income,
                    category = income.category ?: category,
                    recurrence = income.recurrence,
                    date = income.date,
                    amount = income.amount,
                    note = income.note,
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 4.dp, end = 12.dp),
        ) {
            Text(
                text = "Total:",
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Text(
                text = getTotalAmountAndSymbol,
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 18.sp,
                color = Color(0xFF4CAF50).copy(alpha = 0.8f)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .align(Alignment.CenterHorizontally)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            MaterialTheme.colorScheme.secondary.copy(0.2f),
                            Color.Transparent
                        )
                    )
                )
        )
    }
}
