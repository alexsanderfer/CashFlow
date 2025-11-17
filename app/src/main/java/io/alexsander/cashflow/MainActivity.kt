/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.models.TransactionType
import io.alexsander.cashflow.navigation.*
import io.alexsander.cashflow.navigation.item.BottomNavItem
import io.alexsander.cashflow.navigation.item.NavigationBarItem
import io.alexsander.cashflow.pages.*
import io.alexsander.cashflow.ui.theme.CashFlowTheme

private fun NavDestination?.shouldShowBottomBar(): Boolean {
    return when {
        this?.hasRoute<CategoriesRoute>() == true -> false
        this?.hasRoute<Add>() == true -> false
        else -> true
    }
}


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CashFlowTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                var selectedItem by remember { mutableIntStateOf(0) }

                var showBottomBar by rememberSaveable { mutableStateOf(true) }
                showBottomBar = currentDestination.shouldShowBottomBar()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            Box {

                                // 🌙 Navigation Bar
                                NavigationBar(
                                    modifier = Modifier.border(
                                        0.5.dp,
                                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                    ),
                                    containerColor = NavigationBarDefaults.containerColor,
                                    windowInsets = NavigationBarDefaults.windowInsets,
                                    content = {
                                        BottomNavItem.items.forEachIndexed { index, item ->
                                            if (index == 0) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                            }

                                            // Renderiza apenas os itens de navegação (não o FAB)
                                            if (index != 2) {
                                                NavigationBarItem(
                                                    item = item,
                                                    selected = currentDestination?.hasRoute(item.route::class) == true,
                                                    onClick = {
                                                        navController.navigate(item.route) {
                                                            popUpTo(navController.graph.startDestinationId)
                                                            launchSingleTop = true
                                                        }
                                                    },
                                                    label = {
                                                        Text(
                                                            text = stringResource(item.titleRes),
                                                        )
                                                    },
                                                )
                                            }

                                            if (index == BottomNavItem.items.size - 1) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    },
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = CategoriesRoute,
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        composable<ExpensesRoute> {
                            Expense(navController = navController)
                        }

                        composable<IncomesRoute> {
                            Income(navController = navController)
                        }

                        composable<Add> { backStackEntry ->
                            val args = backStackEntry.toRoute<Add>()
                            val transactionType = try {
                                TransactionType.valueOf(args.transactionType)
                            } catch (e: Exception) {
                                TransactionType.EXPENSE
                            }

                            Add(
                                navController = navController,
                                initialTransactionType = transactionType,
                            )
                        }


                        composable<ReportsRoute> {
                            Reports(navController = navController)
                        }

                        composable<SettingsRoute> {
                            Settings(navController = navController)
                        }

                        composable<CategoriesRoute> {
                            Categories(navController = navController)
                        }
                    }
                }
            }
        }
    }
}

// https://youtu.be/v3yXXDm6GN8