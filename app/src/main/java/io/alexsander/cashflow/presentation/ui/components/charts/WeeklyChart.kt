/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.charts

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.himanshoe.charty.bar.StackedBarChart
import com.himanshoe.charty.bar.config.StackedBarChartConfig
import com.himanshoe.charty.bar.data.BarGroup
import com.himanshoe.charty.color.ChartyColor
import com.himanshoe.charty.common.config.Animation
import io.alexsander.cashflow.data.datasource.local.mockExpenses
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.groupByDayInWeek
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import java.time.DayOfWeek

@Composable
fun WeeklyChart(
    modifier: Modifier = Modifier,
    expenses: List<Expense>
) {
    val groupedExpenses = expenses.groupByDayInWeek()
    // Find the max value to determine the "track" height. 
    val maxExpense = groupedExpenses.values.maxOfOrNull { it.total } ?: 100.0
    val chartMax = (maxExpense * 1.2).coerceAtLeast(1.0).toFloat()

    StackedBarChart(
        modifier = modifier.height(160.dp),
        data = {
            listOf(
                DayOfWeek.SUNDAY,
                DayOfWeek.MONDAY,
                DayOfWeek.TUESDAY,
                DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY,
                DayOfWeek.FRIDAY,
                DayOfWeek.SATURDAY
            ).map { day ->
                val total = (groupedExpenses[day.name]?.total ?: 0.0).toFloat()
                BarGroup(
                    label = day.name.take(3).uppercase(),
                    values = listOf(
                        total,
                        (chartMax - total).coerceAtLeast(0f)
                    )
                )
            }
        },
        colors = ChartyColor.Gradient(
            listOf(
                MaterialTheme.colorScheme.primary,
                Color.Black.copy(alpha = 0.0f) // 20% alpha background track
            )
        ),
        stackedConfig = StackedBarChartConfig(
            barWidthFraction = 0.8f,
            animation = Animation.Enabled(),
        )
    )
}

@Preview(showBackground = true)
@Composable
fun WeeklyChartPreview() {
    CashFlowTheme {
        WeeklyChart(
            modifier = Modifier.padding(16.dp),
            expenses = mockExpenses
        )
    }
}
