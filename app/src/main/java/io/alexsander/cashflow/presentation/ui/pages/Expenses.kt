/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import io.alexsander.cashflow.domain.model.Recurrence.DAILY
import io.alexsander.cashflow.domain.model.Recurrence.MONTHLY
import io.alexsander.cashflow.domain.model.Recurrence.WEEKLY
import io.alexsander.cashflow.domain.model.Recurrence.YEARLY
import io.alexsander.cashflow.presentation.ui.components.ModernLargeTopAppBar
import io.alexsander.cashflow.presentation.ui.components.RecurrenceDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.expenseList.ExpensesList
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.presentation.viewmodel.ExpensesViewModel
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol

@ExperimentalMaterial3Api
@Composable
fun Expense(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: ExpensesViewModel = viewModel(),
) {
    val recurrences = listOf(DAILY, WEEKLY, MONTHLY, YEARLY)
    val state by viewModel.uiState.collectAsState()
    var recurrenceModalOpened by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.expenses),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(R.string.total_for),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { recurrenceModalOpened = true }
                        .padding(horizontal = 8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = state.recurrence.target.lowercase(),
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Icon(
                            painter = painterResource(R.drawable.ic_chevron_up_and_down),
                            contentDescription = stringResource(R.string.select_recurrence),
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    RecurrenceDropdownMenu(
                        expanded = recurrenceModalOpened,
                        onDismissRequest = { recurrenceModalOpened = false },
                        items = recurrences.map { it.target },
                        selectedItem = state.recurrence.target,
                        onItemClick = { recurrence ->
                            viewModel.setRecurrence(recurrence)
                            recurrenceModalOpened = false
                        },
                        offset = DpOffset(0.dp, 40.dp)
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "- ${getCurrencySymbol()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .padding(end = 2.dp)
                )
                Text(
                    text = state.sumTotal.formatLocalizedAmount(),
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = 26.sp,
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold
                )
            }

            ExpensesList(
                expenses = state.expenses,
                recurrence = state.recurrence
            )
        }
    }
}

@ExperimentalMaterial3Api
@Preview
@Composable
private fun ExpensePreview() {
    CashFlowTheme {
        Expense(navController = rememberNavController())
    }
}
