package io.alexsander.cashflow.presentation.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.presentation.ui.pages.Add
import io.alexsander.cashflow.presentation.ui.pages.Categories
import io.alexsander.cashflow.presentation.ui.pages.Expense
import io.alexsander.cashflow.presentation.ui.pages.Income
import io.alexsander.cashflow.presentation.ui.pages.ProfileScreen
import io.alexsander.cashflow.presentation.ui.pages.Reports
import io.alexsander.cashflow.presentation.ui.pages.SettingsScreen
import io.alexsander.cashflow.presentation.viewmodel.ViewModelFactory

@ExperimentalMaterial3Api
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    viewModelFactory: ViewModelFactory
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainApp,
        modifier = modifier
    ) {
        composable<MainApp> {
            MainAppContainer(
                rootNavController = navController,
                viewModelFactory = viewModelFactory
            )
        }

        composable<AddRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<AddRoute>()
            val transactionType = try {
                TransactionType.valueOf(args.transactionType)
            } catch (e: Exception) {
                TransactionType.EXPENSE
            }

            Add(
                navController = navController,
                initialTransactionType = transactionType,
                addViewModel = viewModel(factory = viewModelFactory),
                categoriesViewModel = viewModel(factory = viewModelFactory)
            )
        }

        composable<CategoriesRoute> {
            Categories(
                navController = navController,
                viewModel = viewModel(factory = viewModelFactory)
            )
        }

        composable<ProfileRoute> {
            ProfileScreen(navController = navController)
        }

    }
}

@ExperimentalMaterial3Api
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainAppContainer(
    rootNavController: NavHostController,
    viewModelFactory: ViewModelFactory
) {
    val bottomNavController = rememberNavController()
    val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val selectedPage: Any = when {
        currentDestination?.hasRoute<IncomesRoute>() == true -> IncomesRoute
        currentDestination?.hasRoute<ReportsRoute>() == true -> ReportsRoute
        currentDestination?.hasRoute<SettingsRoute>() == true -> SettingsRoute
        else -> ExpensesRoute
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0.dp),
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val type = if (selectedPage == IncomesRoute) "INCOME" else "EXPENSE"
                    rootNavController.navigate(AddRoute(transactionType = type))
                },
                containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primary,
                contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },
        bottomBar = {
            BottomNavigationBar(
                selectedPage = selectedPage,
                onPageSelected = { newRoute ->
                    bottomNavController.navigate(newRoute) {
                        popUpTo(bottomNavController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        },
    ) { paddingValues ->
        NavHost(
            navController = bottomNavController,
            startDestination = ExpensesRoute,
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            composable<ExpensesRoute> {
                Expense(
                    navController = rootNavController,
                    viewModel = viewModel(factory = viewModelFactory)
                )
            }
            composable<IncomesRoute> {
                Income(
                    navController = rootNavController,
                    viewModel = viewModel(factory = viewModelFactory)
                )
            }
            composable<ReportsRoute> {
                Reports(
                    reportsViewModel = viewModel(factory = viewModelFactory),
                    viewModelFactory = viewModelFactory
                )
            }
            composable<SettingsRoute> {
                SettingsScreen(navController = rootNavController)
            }
        }
    }
}
