/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.models.TransactionType
import io.alexsander.cashflow.navigation.Add
import io.alexsander.cashflow.ui.theme.CashFlowTheme

@ExperimentalMaterial3Api
@Composable
fun Income(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.incomes),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate( Add(transactionType = TransactionType.INCOME.name)) },
            ) {
                Icon(
                    painterResource(R.drawable.ic_add_fill),
                    contentDescription = "Add a new expense",
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Hello Incomes")
        }
    }

}

@ExperimentalMaterial3Api
@Preview
@Composable
private fun IncomePreview() {
    CashFlowTheme {
        val navController = rememberNavController()
        Income(navController = navController)
    }
}


