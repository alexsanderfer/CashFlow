package io.alexsander.cashflow.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.alexsander.cashflow.R
import io.alexsander.cashflow.models.TransactionType
import io.alexsander.cashflow.pages.Add
import io.alexsander.cashflow.pages.Categories
import io.alexsander.cashflow.pages.Expense
import io.alexsander.cashflow.pages.Income
import io.alexsander.cashflow.pages.ProfileScreen
import io.alexsander.cashflow.pages.Reports
import io.alexsander.cashflow.pages.SettingsScreen
import io.alexsander.cashflow.pages.glassEffect

@ExperimentalMaterial3Api
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainApp,
        modifier = modifier
    ) {
        // O MainAppContainer agora é o dono das abas
        composable<MainApp> {
            MainAppContainer(rootNavController = navController)
        }

        // Telas que NÃO devem ter BottomBar (Sobrepõem tudo)
        composable<AddRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<AddRoute>()
            val transactionType = try {
                TransactionType.valueOf(args.transactionType)
            } catch (e: Exception) {
                TransactionType.EXPENSE
            }

            Add(navController = navController, initialTransactionType = transactionType)
        }

        composable<CategoriesRoute> {
            Categories(navController = navController)
        }

        composable<ProfileRoute> {
            ProfileScreen(navController = navController)
        }
    }
}

@ExperimentalMaterial3Api
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainAppContainer(rootNavController: NavHostController) {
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
        bottomBar = {
            BottomNavigationBar(
                selectedPage = selectedPage,
                onPageSelected = { newRoute ->
                    if (newRoute is AddRoute) {
                        rootNavController.navigate(newRoute)
                    } else {
                        bottomNavController.navigate(newRoute) {
                            popUpTo(bottomNavController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        },
    ) { paddingValues ->
        // Renderizamos o NavHost ocupando a tela toda para o conteúdo passar por baixo da barra
        NavHost(
            navController = bottomNavController,
            startDestination = ExpensesRoute,
            modifier = Modifier.fillMaxSize()
        ) {
            composable<ExpensesRoute> { Expense(navController = rootNavController) }
            composable<IncomesRoute> { Income(navController = rootNavController) }
            composable<ReportsRoute> { Reports(navController = rootNavController) }
            composable<SettingsRoute> { SettingsScreen(navController = rootNavController) }
        }
    }
}