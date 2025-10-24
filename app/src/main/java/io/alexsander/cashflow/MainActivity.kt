/*
 * Copyright (c) 2025. Created by Alexsander at 10/24. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.navigation.AddExpenseRoute
import io.alexsander.cashflow.navigation.CategoriesRoute
import io.alexsander.cashflow.navigation.ExpensesRoute
import io.alexsander.cashflow.navigation.ReportsRoute
import io.alexsander.cashflow.navigation.SettingsRoute
import io.alexsander.cashflow.navigation.item.BottomNavItem
import io.alexsander.cashflow.navigation.item.NavigationBarItem
import io.alexsander.cashflow.pages.*
import io.alexsander.cashflow.ui.theme.CashFlowTheme

class MainActivity : ComponentActivity() {
    @ExperimentalMaterial3Api
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CashFlowTheme {
                val navController = rememberNavController()
                var selectedItem by remember { mutableIntStateOf(0) }

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                val currentRoute = currentDestination?.hierarchy?.firstOrNull()

                var showBottomBar by rememberSaveable { mutableStateOf(true) }

                showBottomBar = when (navBackStackEntry?.destination?.route) {
                    CategoriesRoute::class.qualifiedName -> false
                    else -> true
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        when {
                            currentRoute?.hasRoute(ExpensesRoute::class) == true -> {
                                MediumTopAppBar(
                                    title = {
                                        Text(
                                            text = stringResource(R.string.expenses),
                                            style = MaterialTheme.typography.titleLarge,
                                        )
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    )
                                )
                            }

                            currentRoute?.hasRoute(AddExpenseRoute::class) == true -> {
                                MediumTopAppBar(
                                    title = {
                                        Text(
                                            text = stringResource(R.string.add_expense),
                                            style = MaterialTheme.typography.titleLarge,
                                        )
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    )
                                )
                            }

                            currentRoute?.hasRoute(ReportsRoute::class) == true -> {
                                MediumTopAppBar(
                                    title = {
                                        Text(
                                            text = stringResource(R.string.reports),
                                            style = MaterialTheme.typography.titleLarge,
                                        )
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    )
                                )
                            }

                            currentRoute?.hasRoute(SettingsRoute::class) == true -> {
                                MediumTopAppBar(
                                    title = {
                                        Text(
                                            text = stringResource(R.string.settings),
                                            style = MaterialTheme.typography.titleLarge,
                                        )
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    )
                                )
                            }

                            currentRoute?.hasRoute(CategoriesRoute::class) == true -> {
                                MediumTopAppBar(
                                    title = {
                                        Text(
                                            text = "Categories",
                                            style = MaterialTheme.typography.titleLarge,
                                        )
                                    },
                                    navigationIcon = {

                                        Row(
                                            modifier = Modifier,
                                            content = {
                                                TextButton(
                                                    onClick = {
                                                        navController.popBackStack()
                                                    },
                                                    content = {
                                                        Row(
                                                            horizontalArrangement = Arrangement.spacedBy(
                                                                8.dp
                                                            ),
                                                            verticalAlignment = Alignment.CenterVertically
                                                        ) {
                                                            Icon(
                                                                painter = painterResource(R.drawable.ic_arrow_back),
                                                                contentDescription = null,
                                                                modifier = Modifier.size(28.dp)
                                                            )
                                                            Text(
                                                                text = stringResource(R.string.settings),
                                                                style = MaterialTheme.typography.titleSmall
                                                            )
                                                        }
                                                    }
                                                )
                                            }
                                        )

                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.inverseOnSurface,
                                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                                    )
                                )
                            }

                        }
                    },
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(
                                modifier = Modifier,
                                containerColor = NavigationBarDefaults.containerColor,
                                windowInsets = NavigationBarDefaults.windowInsets,
                                content = {
                                    BottomNavItem.items.forEachIndexed { index, item ->
                                        if (index == 0) {
                                            Spacer(modifier = Modifier.width(8.dp))
                                        }

                                        NavigationBarItem(
                                            item = item,
                                            selected = selectedItem == index,
                                            onClick = {
                                                selectedItem = index
                                                navController.navigate(item.route)
                                            },
                                            label = {
                                                Text(
                                                    text = stringResource(item.titleRes),
                                                )
                                            },
                                        )

                                        if (index == BottomNavItem.items.size - 1) {
                                            Spacer(modifier = Modifier.width(8.dp))
                                        }
                                    }
                                }
                            )
                        }
                    },
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = AddExpenseRoute,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<ExpensesRoute> {
                            Expense(navController = navController)
                        }

                        composable<ReportsRoute> {
                            Reports(navController = navController)
                        }

                        composable<AddExpenseRoute> {
                            Add(navController = navController)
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
