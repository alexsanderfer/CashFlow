/*
 * Copyright (c) 2026. Created by Alexsander at 3/16. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.presentation.ui.components.*
import io.alexsander.cashflow.presentation.ui.components.charts.WeeklyChart
import io.alexsander.cashflow.presentation.ui.components.expenseList.ExpensesList
import io.alexsander.cashflow.domain.model.Recurrence.DAILY
import io.alexsander.cashflow.domain.model.Recurrence.MONTHLY
import io.alexsander.cashflow.domain.model.Recurrence.WEEKLY
import io.alexsander.cashflow.domain.model.Recurrence.YEARLY
import io.alexsander.cashflow.presentation.ui.components.charts.MonthlyChart
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.presentation.viewmodel.CustomDialogViewModel
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import io.alexsander.cashflow.presentation.viewmodel.ExpensesViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@ExperimentalMaterial3Api
@Composable
fun Reports(
    modifier: Modifier = Modifier,
    navController: NavController,
    expensesViewModel: ExpensesViewModel = viewModel(),
) {
    val recurrences = listOf(WEEKLY, MONTHLY, YEARLY)
    val expensesState by expensesViewModel.uiState.collectAsState()
    var recurrenceModalOpened by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        expensesViewModel.setRecurrence(WEEKLY)
    }

    // Date range for the current week (last 7 days)
    val endDate = LocalDate.now()
    val startDate = endDate.minusDays(6)
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM")
    val dateRange = "${startDate.format(dateFormatter)} - ${endDate.format(dateFormatter)}"

    val currencySymbol = getCurrencySymbol()

    // Average per day calculation
    val avgPerDay = if (expensesState.expenses.isNotEmpty()) {
        expensesState.sumTotal / 7
    } else 0.0

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.reports),
                actions = {
                    // Filter by week, month, year
                    // Apply customModal
                    IconButton(
                        onClick = { },
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FilterList,
                            contentDescription = "Filter by week, month, year",
                            modifier = Modifier.clickable(
                                onClick = {
                                    recurrenceModalOpened = true
                                }
                            )
                        )

                        FilterDropdownMenu(
                            expanded = recurrenceModalOpened,
                            onDismissRequest = { recurrenceModalOpened = false },
                            items = recurrences.map { it.target },
                            selectedItem = expensesState.recurrence.target,
                            onItemClick = { recurrence ->
                                expensesViewModel.setRecurrence(recurrence)
                                recurrenceModalOpened = false
                            },
                            offset = DpOffset(0.dp, 40.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column() {
                    // Show the 7 days of the week
                    Text(dateRange, style = MaterialTheme.typography.titleSmall)
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(currencySymbol, style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            expensesState.sumTotal.formatLocalizedAmount(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }
                Column(
                    horizontalAlignment = Alignment.End,
                ) {
                    // Show the average expense/income of the day
                    Text("Avg/Day", style = MaterialTheme.typography.titleSmall)
                    Row(
                    ) {
                        Text(currencySymbol, style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            avgPerDay.formatLocalizedAmount(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (expensesState.recurrence == MONTHLY) {
                MonthlyChart(expenses = expensesState.expenses)
            } else {
                WeeklyChart(expenses = expensesState.expenses)
            }

            ExpensesList(
                expenses = expensesState.expenses,
                recurrence = expensesState.recurrence
            )
        }
    }
}

@ExperimentalMaterial3Api
@Preview(showBackground = true)
@Composable
fun ReportsPreview() {
    CashFlowTheme {
        Reports(navController = rememberNavController())
    }
}
