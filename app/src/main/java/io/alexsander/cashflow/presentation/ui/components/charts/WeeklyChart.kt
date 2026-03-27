/*
 * Copyright (c) 2026. Created by Alexsander at 3/17. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.charts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.himanshoe.charty.bar.BarChart
import com.himanshoe.charty.bar.config.BarChartConfig
import com.himanshoe.charty.bar.data.BarData
import com.himanshoe.charty.color.ChartyColor
import com.himanshoe.charty.common.config.Animation
import com.himanshoe.charty.common.config.ChartScaffoldConfig
import com.himanshoe.charty.common.config.CornerRadius
import io.alexsander.cashflow.data.datasource.local.mockExpenses
import io.alexsander.cashflow.domain.model.DayExpenses
import io.alexsander.cashflow.domain.model.DayIncomes
import io.alexsander.cashflow.domain.model.Expense
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.groupByDayInWeek
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import java.time.DayOfWeek

@Composable
fun WeeklyChart(
    modifier: Modifier = Modifier,
    expenses: List<Expense> = emptyList(),
    incomes: List<Income> = emptyList()
) {
    val groupedData: Map<String, Double> = if (expenses.isNotEmpty()) {
        expenses.groupByDayInWeek().mapValues { it.value.total }
    } else {
        incomes.groupByDayInWeek().mapValues { it.value.total }
    }
    
    // Calculate a consistent max value for the background track
    val maxVal = groupedData.values.maxOfOrNull { it }?.toFloat() ?: 0f
    val chartMax = (maxVal * 1.2f).coerceAtLeast(100f)

    val days = listOf(
        DayOfWeek.SUNDAY,
        DayOfWeek.MONDAY,
        DayOfWeek.TUESDAY,
        DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY,
        DayOfWeek.FRIDAY,
        DayOfWeek.SATURDAY
    )

    // Base scaffold config to ensure identical offsets for both charts
    val baseScaffold = ChartScaffoldConfig(
        gridColor = Color.Transparent,
        showLabels = true,
        showAxis = true,
        axisColor = Color.LightGray.copy(alpha = 0.2f),
        labelTextStyle = MaterialTheme.typography.labelSmall.copy(
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )
    )

    // To remove the extra space while forcing identical scales, we add an 8th "invisible" bar 
    // and stretch the chart so that this 8th bar is perfectly hidden outside the clipped Box.
    val totalBars = days.size + 1
    val widthFraction = totalBars.toFloat() / days.size.toFloat()

    Box(
        modifier = modifier
            .height(160.dp)
            .graphicsLayer(clip = true)
    ) {
        // This modifier stretches the chart to make room for the hidden 8th bar
        val syncModifier = Modifier
            .fillMaxSize()
            .layout { measurable, constraints ->
                val extendedWidth = (constraints.maxWidth * widthFraction).toInt()
                val placeable = measurable.measure(
                    constraints.copy(minWidth = extendedWidth, maxWidth = extendedWidth)
                )
                layout(constraints.maxWidth, constraints.maxHeight) {
                    placeable.placeRelative(0, 0)
                }
            }

        // Background track chart
        BarChart(
            modifier = syncModifier,
            data = {
                days.map { day ->
                    BarData(
                        label = day.name.take(3).uppercase(),
                        value = chartMax
                    )
                } + BarData(label = "", value = chartMax, color = ChartyColor.Solid(Color.Transparent))
            },
            //color = ChartyColor.Solid(Color(0xFF3A3A3C).copy(alpha = 0.1f)),
            color = ChartyColor.Solid(Color.Transparent),
            barConfig = BarChartConfig(
                barWidthFraction = 0.7f,
                animation = Animation.Disabled,
                cornerRadius = CornerRadius.Large
            ),
            scaffoldConfig = baseScaffold
        )

        // Actual value chart overlaid on top
        BarChart(
            modifier = syncModifier,
            data = {
                days.map { day ->
                    val total = (groupedData[day.name] ?: 0.0).toFloat()
                    BarData(
                        label = day.name.take(3).uppercase(),
                        value = total
                    )
                } + BarData(label = "", value = chartMax, color = ChartyColor.Solid(Color.Transparent))
            },
            color = ChartyColor.Solid(MaterialTheme.colorScheme.primary),
            barConfig = BarChartConfig(
                barWidthFraction = 0.5f,
                animation = Animation.Enabled(),
                cornerRadius = CornerRadius.Large
            ),
            scaffoldConfig = baseScaffold.copy(
                axisColor = Color.Transparent,
                labelTextStyle = baseScaffold.labelTextStyle.copy(color = Color.Transparent)
            )
        )
    }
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
