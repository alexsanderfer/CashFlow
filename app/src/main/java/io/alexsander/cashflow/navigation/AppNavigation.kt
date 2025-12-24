package io.alexsander.cashflow.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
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
import io.alexsander.cashflow.pages.Settings

@ExperimentalMaterial3Api
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainApp,
        modifier = modifier
    ) {
        composable<MainApp> {
            MainAppContainer(navController = navController)
        }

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

        composable<ProfileRoute> {
            ProfileScreen(navController = navController)
        }
    }
}


@ExperimentalMaterial3Api
@Preview
@Composable
fun MainAppContainer(navController: NavHostController = rememberNavController()) {
    var selectedPage: Any by remember { mutableStateOf(ExpensesRoute) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0), // Remove todos os insets automáticos
        bottomBar = {
            BottomNavigationBar(
                selectedPage = selectedPage,
                onPageSelected = { newPage -> selectedPage = newPage }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Add(transactionType = "EXPENSE"))
                },
                containerColor = MaterialTheme.colorScheme.primary,
                shape = CircleShape,
                modifier = Modifier
                    .offset(y = 50.dp)
                    .size(60.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_add_fill),
                    contentDescription = "Add transaction"
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center

    ) { paddingValues ->
        // Não aplica o paddingValues aqui - deixa as páginas internas controlarem seus próprios paddings
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            when (selectedPage) {
                ExpensesRoute -> {
                    Expense(navController = navController)
                }

                IncomesRoute -> {
                    Income(navController = navController)
                }

                ReportsRoute -> {
                    Reports(navController = navController)
                }

                SettingsRoute -> {
                    Settings(navController = navController)
                }
            }
        }
    }
}