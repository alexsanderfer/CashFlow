/*
 * Copyright (c) 2026. Created by Alexsander at 3/16. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import GlassmorphismDropdownMenu
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.presentation.ui.components.*
import androidx.compose.ui.graphics.Color
import io.alexsander.cashflow.presentation.ui.components.charts.WeeklyChart
import io.alexsander.cashflow.presentation.ui.components.expenseList.ExpensesList
import io.alexsander.cashflow.domain.model.Recurrence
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
import io.alexsander.cashflow.presentation.viewmodel.ReportPageViewModel
import io.alexsander.cashflow.presentation.viewmodel.ReportsViewModel
import io.alexsander.cashflow.presentation.viewmodel.ViewModelFactory
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@ExperimentalMaterial3Api
@Composable
fun Reports(
    modifier: Modifier = Modifier,
    navController: NavController,
    reportsViewModel: ReportsViewModel,
    viewModelFactory: ViewModelFactory
) {
    val recurrences = listOf(WEEKLY, MONTHLY, YEARLY)
    val reportsState by reportsViewModel.uiState.collectAsState()
    val pagerState = rememberPagerState(pageCount = { 52 }) // Example: 52 weeks

    val currencySymbol = getCurrencySymbol()

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.reports),
                actions = {
                    IconButton(
                        onClick = { reportsViewModel.openRecurrenceMenu() },
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FilterList,
                            contentDescription = "Filter by week, month, year",
                        )

                        GlassmorphismDropdownMenu(
                            expanded = reportsState.recurrenceMenuOpened,
                            onDismissRequest = { reportsViewModel.closeRecurrenceMenu() },
                            items = recurrences.map { it.genericTarget },
                            selectedItem = reportsState.recurrence.genericTarget,
                            onItemSelected = { selectedName ->
                                recurrences.find { it.genericTarget == selectedName }?.let {
                                    reportsViewModel.setRecurrence(it)
                                }
                                reportsViewModel.closeRecurrenceMenu()
                            },
                            offset = DpOffset(0.dp, 40.dp)
                        )
                    }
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
            val reportPageViewModel: ReportPageViewModel = viewModel(
                key = "${reportsState.recurrence.name}_$page",
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return ReportPageViewModel(
                            page = page,
                            recurrence = reportsState.recurrence,
                            getAllExpensesUseCase = viewModelFactory.getAllExpensesUseCase
                        ) as T
                    }
                }
            )

            val pageState by reportPageViewModel.uiState.collectAsState()

            ReportPage(
                state = pageState,
                recurrence = reportsState.recurrence,
                currencySymbol = currencySymbol
            )
        }
    }
}

@Composable
fun ReportPage(
    state: io.alexsander.cashflow.presentation.viewmodel.State,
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
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Avg/Day", style = MaterialTheme.typography.titleSmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(currencySymbol, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        state.avgPerDay.formatLocalizedAmount(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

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
    }
}

@ExperimentalMaterial3Api
@Preview(showBackground = true)
@Composable
fun ReportsPreview() {
    // In preview we can't easily provide real factory, but we can mock it if needed
}
