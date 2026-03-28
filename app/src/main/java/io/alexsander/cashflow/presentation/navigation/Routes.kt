/*
 * Copyright (c) 2025. Created by Alexsander at 10/27. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object MainApp

@Serializable
object ExpensesRoute

@Serializable
object IncomesRoute

@Serializable
object ReportsRoute

@Serializable
data class AddRoute(
    val transactionType: String = "EXPENSE"
)

@Serializable
object SettingsRoute

@Serializable
object CategoriesRoute

@Serializable
object ProfileRoute

@Serializable
object LanguageRoute