/*
 * Copyright (c) 2025. Created by Alexsander at 10/27. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.navigation.*
import io.alexsander.cashflow.navigation.item.BottomNavItem
import io.alexsander.cashflow.navigation.item.NavigationBarItem
import io.alexsander.cashflow.pages.*
import io.alexsander.cashflow.ui.theme.CashFlowTheme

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

                showBottomBar = when (navBackStackEntry?.destination?.route) {
                    CategoriesRoute::class.qualifiedName -> false
                    else -> true
                }


                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        when {
                            currentDestination?.hasRoute(ExpensesRoute::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = stringResource(R.string.expenses)
                                )
                            }

                            currentDestination?.hasRoute(IncomesRoute::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = stringResource(R.string.incomes)
                                )
                            }

                            currentDestination?.hasRoute(Add::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = stringResource(R.string.add_expense)
                                )
                            }

                            currentDestination?.hasRoute(ReportsRoute::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = stringResource(R.string.reports)
                                )
                            }

                            currentDestination?.hasRoute(SettingsRoute::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = stringResource(R.string.settings)
                                )
                            }

                            currentDestination?.hasRoute(CategoriesRoute::class) == true -> {
                                ModernLargeTopAppBar(
                                    title = "Categories",
                                    navigationIcon = {
                                        ModernBackButton(
                                            onClick = { navController.popBackStack() },
                                            label = stringResource(R.string.settings)
                                        )
                                    }
                                )
                            }
                        }
                    },
                    bottomBar = {
                        if (showBottomBar) {
                            Box {
                                // 🌙 Navigation Bar
                                NavigationBar(
                                    modifier = Modifier,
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
                                                    selected = selectedItem == index,
                                                    onClick = {
                                                        selectedItem = index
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
                                            } else {
                                                Spacer(modifier = Modifier.width(56.dp))
                                            }

                                            if (index == BottomNavItem.items.size - 1) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                            }
                                        }
                                    }
                                )

                                // ⚫ Fundo circular atrás do FAB
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .offset(y = (-32).dp)
                                        .size(72.dp)
                                        .background(
                                            color = MaterialTheme.colorScheme.surface,
                                            shape = CircleShape
                                        )
                                )


                                // ➕ FAB central
                                FloatingActionButton(
                                    onClick = {
                                        selectedItem = 2
                                        navController.navigate(Add) {
                                            launchSingleTop = true
                                        }
                                    },
                                    shape = CircleShape,
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .offset(y = (-28).dp),
                                    content = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_add_fill),
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary
                                        )
                                    },
                                )


                            }
                        }
                    },
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = ExpensesRoute,
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        composable<ExpensesRoute> {
                            Expense(navController = navController)
                        }

                        composable<IncomesRoute> {
                            Income(navController = navController)
                        }

                        composable<Add> {
                            Add(navController = navController)
                        }

                        composable<ReportsRoute> {
                            Reports(navController = navController)
                        }

                        composable<SettingsRoute> {
                            Settings(navController = navController)
                        }

                        composable<CategoriesRoute> {
                            Categories()
                        }
                    }
                }
            }
        }
    }
}

// https://youtu.be/v3yXXDm6GN8