/*
 * Copyright (c) 2025. Created by Alexsander at 10/29. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.ui.theme.CashFlowTheme

@ExperimentalMaterial3Api
@Composable
fun Expense(
    modifier: Modifier = Modifier,
    navController: NavController,
) {

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.expenses)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text("Expense Screen")
        }
    }
}


@ExperimentalMaterial3Api
@Preview(showBackground = true, showSystemUi = true, name = "Expense", uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ExpensePreview() {
    CashFlowTheme {
        val navController = rememberNavController()
        Expense(navController = navController)
    }
}
