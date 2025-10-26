/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.navigation.item

import io.alexsander.cashflow.R
import io.alexsander.cashflow.navigation.*

sealed class BottomNavItem(
    val route: Any,
    val titleRes: Int,
    val selectIconRes: Int,
    val unselectIconRes: Int,
) {
    data object Expenses : BottomNavItem(
        route = ExpensesRoute,
        titleRes = R.string.expenses,
        selectIconRes = R.drawable.ic_upload_fill,
        unselectIconRes = R.drawable.ic_upload
    )

    data object Incomes : BottomNavItem(
        route = IncomesRoute,
        titleRes = R.string.incomes,
        selectIconRes = R.drawable.wallet_plus_fill,
        unselectIconRes = R.drawable.wallet_plus
    )

    data object AddExpense : BottomNavItem(
        route = AddExpenseRoute,
        titleRes = R.string.add_expense,
        selectIconRes = R.drawable.ic_add_fill,
        unselectIconRes = R.drawable.ic_add_fill
    )

    data object Reports : BottomNavItem(
        route = ReportsRoute,
        titleRes = R.string.reports,
        selectIconRes = R.drawable.ic_bar_chart_fill,
        unselectIconRes = R.drawable.ic_bar_chart_line
    )


    data object Settings : BottomNavItem(
        route = SettingsRoute,
        titleRes = R.string.settings,
        selectIconRes = R.drawable.ic_settings_fill,
        unselectIconRes = R.drawable.ic_settings
    )

    companion object {
        val items = listOf(Expenses, Incomes, AddExpense, Reports, Settings)
    }

}
