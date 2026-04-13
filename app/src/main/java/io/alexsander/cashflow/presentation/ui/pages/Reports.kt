/*
 * Copyright (c) 2026. Created by Alexsander at 3/16. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import GlassmorphismDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.common.CustomTopBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import io.alexsander.cashflow.R
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.Recurrence.MONTHLY
import io.alexsander.cashflow.domain.model.Recurrence.WEEKLY
import io.alexsander.cashflow.domain.model.Recurrence.YEARLY
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.presentation.ui.components.charts.MonthlyChart
import io.alexsander.cashflow.presentation.ui.components.charts.WeeklyChart
import io.alexsander.cashflow.presentation.ui.components.list.expenseList.ExpensesList
import io.alexsander.cashflow.presentation.ui.components.list.incomeList.IncomesList
import io.alexsander.cashflow.presentation.ui.components.navigation.ModernTabRow
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.presentation.viewmodel.ReportPageState
import io.alexsander.cashflow.presentation.viewmodel.ReportPageViewModel
import io.alexsander.cashflow.presentation.viewmodel.ReportsState
import io.alexsander.cashflow.presentation.viewmodel.ReportsViewModel
import io.alexsander.cashflow.presentation.viewmodel.ViewModelFactory
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@ExperimentalMaterial3Api
@Composable
fun Reports(
    reportsViewModel: ReportsViewModel,
    viewModelFactory: ViewModelFactory
) {
    val reportsState by reportsViewModel.uiState.collectAsState()

    Reports(
        reportsState = reportsState,
        onOpenRecurrenceMenu = { reportsViewModel.openRecurrenceMenu() },
        onCloseRecurrenceMenu = { reportsViewModel.closeRecurrenceMenu() },
        onRecurrenceSelected = { reportsViewModel.setRecurrence(it) },
        onTabSelected = { reportsViewModel.setSelectedTab(it) },
        pageContent = { page ->
            val reportPageViewModel: ReportPageViewModel = viewModel(
                key = "${reportsState.recurrence.name}_${reportsState.selectedTab.name}_$page",
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return ReportPageViewModel(
                            page = page,
                            recurrence = reportsState.recurrence,
                            transactionType = reportsState.selectedTab,
                            getAllExpensesUseCase = viewModelFactory.getAllExpensesUseCase,
                            getAllIncomesUseCase = viewModelFactory.getAllIncomesUseCase
                        ) as T
                    }
                }
            )
            val pageState by reportPageViewModel.uiState.collectAsState()

            ReportPage(
                state = pageState,
                recurrence = reportsState.recurrence,
                currencySymbol = getCurrencySymbol()
            )
        }
    )
}

@ExperimentalMaterial3Api
@Composable
fun Reports(
    reportsState: ReportsState,
    onOpenRecurrenceMenu: () -> Unit,
    onCloseRecurrenceMenu: () -> Unit,
    onRecurrenceSelected: (Recurrence) -> Unit,
    onTabSelected: (TransactionType) -> Unit,
    pageContent: @Composable (Int) -> Unit
) {
    val recurrences = listOf(WEEKLY, MONTHLY, YEARLY)
    val recurrenceLabels = mutableListOf<String>()
    for (recurrence in recurrences) {
        recurrenceLabels.add(stringResource(recurrence.genericTargetRes))
    }

    val pagerState = rememberPagerState(pageCount = { 52 })

    Scaffold(
        topBar = {
            CustomTopBar(
                title = stringResource(R.string.reports),
                actions = {
                    IconButton(
                        onClick = onOpenRecurrenceMenu,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FilterList,
                            contentDescription = "Filter by week, month, year",
                        )

                        GlassmorphismDropdownMenu(
                            expanded = reportsState.recurrenceMenuOpened,
                            onDismissRequest = onCloseRecurrenceMenu,
                            items = recurrenceLabels,
                            selectedItem = stringResource(reportsState.recurrence.genericTargetRes),
                            onItemSelected = { selectedName ->
                                val index = recurrenceLabels.indexOf(selectedName)
                                if (index != -1) {
                                    onRecurrenceSelected(recurrences[index])
                                }
                                onCloseRecurrenceMenu()
                            },
                            offset = DpOffset(0.dp, 40.dp)
                        )
                    }
                },
                bottomContent = {
                    ModernTabRow(
                        tabs = TransactionType.entries,
                        selectedTab = reportsState.selectedTab,
                        onTabSelected = onTabSelected,
                        tabLabel = { type ->
                            when (type) {
                                TransactionType.EXPENSE -> stringResource(R.string.expenses)
                                TransactionType.INCOME -> stringResource(R.string.incomes)
                            }
                        }
                    )
                }
            )
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            reverseLayout = true
        ) { page ->
            pageContent(page)
        }
    }
}

@Composable
fun ReportPage(
    state: ReportPageState,
    recurrence: Recurrence,
    currencySymbol: String
) {
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM")
    val dateRangeText = if (recurrence == Recurrence.DAILY) {
        state.dateStart.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"))
    } else {
        "${state.dateStart.format(dateFormatter)} - ${state.dateEnd.format(dateFormatter)}"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(dateRangeText, style = MaterialTheme.typography.titleSmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(currencySymbol, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        state.totalInRange.formatLocalizedAmount(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(stringResource(R.string.avg_day), style = MaterialTheme.typography.titleSmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(currencySymbol, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        state.avgPerDay.formatLocalizedAmount(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (state.type == TransactionType.EXPENSE) {
            if (state.expenses.isNotEmpty()) {
                if (recurrence == MONTHLY || recurrence == YEARLY) {
                    MonthlyChart(expenses = state.expenses)
                } else {
                    WeeklyChart(expenses = state.expenses)
                }
            }
            ExpensesList(
                expenses = state.expenses,
                recurrence = recurrence
            )
        } else {
            if (state.incomes.isNotEmpty()) {
                if (recurrence == MONTHLY || recurrence == YEARLY) {
                    MonthlyChart(incomes = state.incomes)
                } else {
                    WeeklyChart(incomes = state.incomes)
                }
            }
            IncomesList(
                incomes = state.incomes,
                recurrence = recurrence
            )
        }
    }
}

@ExperimentalMaterial3Api
@Preview(showBackground = true)
@Composable
fun ReportsPreview() {
    CashFlowTheme {
        Reports(
            reportsState = ReportsState(
                recurrence = WEEKLY,
                recurrenceMenuOpened = false,
                selectedTab = TransactionType.EXPENSE
            ),
            onOpenRecurrenceMenu = {},
            onCloseRecurrenceMenu = {},
            onRecurrenceSelected = {},
            onTabSelected = {},
            pageContent = {
                ReportPage(
                    state = ReportPageState(
                        expenses = emptyList(),
                        dateStart = LocalDateTime.now().minusDays(7),
                        dateEnd = LocalDateTime.now(),
                        avgPerDay = 0.0,
                        totalInRange = 0.0,
                        type = TransactionType.EXPENSE
                    ),
                    recurrence = WEEKLY,
                    currencySymbol = "$"
                )
            }
        )
    }
}
