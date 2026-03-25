/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.data.repository.CategoryRepositoryImpl
import io.alexsander.cashflow.data.repository.TransactionRepositoryImpl
import io.alexsander.cashflow.domain.usecase.*
import io.alexsander.cashflow.presentation.navigation.AddRoute
import io.alexsander.cashflow.presentation.navigation.AppNavigation
import io.alexsander.cashflow.presentation.navigation.CategoriesRoute
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.presentation.viewmodel.ViewModelFactory

private fun NavDestination?.shouldShowBottomBar(): Boolean {
    return when {
        this?.hasRoute<CategoriesRoute>() == true -> false
        this?.hasRoute<AddRoute>() == true -> false
        else -> true
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
class MainActivity : ComponentActivity() {
    private lateinit var viewModelFactory: ViewModelFactory

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Repositories
        val transactionRepository = TransactionRepositoryImpl()
        val categoryRepository = CategoryRepositoryImpl()
        
        // Initialize Use Cases
        val getExpensesUseCase = GetExpensesUseCase(transactionRepository)
        val getAllExpensesUseCase = GetAllExpensesUseCase(transactionRepository)
        val getIncomesUseCase = GetIncomesUseCase(transactionRepository)
        val addExpenseUseCase = AddExpenseUseCase(transactionRepository)
        val addIncomeUseCase = AddIncomeUseCase(transactionRepository)
        val getCategoriesUseCase = GetCategoriesUseCase(categoryRepository)
        val addCategoryUseCase = AddCategoryUseCase(categoryRepository)
        val deleteCategoryUseCase = DeleteCategoryUseCase(categoryRepository)
        
        // Initialize ViewModelFactory
        viewModelFactory = ViewModelFactory(
            getExpensesUseCase,
            getAllExpensesUseCase,
            getIncomesUseCase,
            addExpenseUseCase,
            addIncomeUseCase,
            getCategoriesUseCase,
            addCategoryUseCase,
            deleteCategoryUseCase
        )

        enableEdgeToEdge()
        setContent {
            CashFlowTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    AppNavigation(viewModelFactory = viewModelFactory)
                }
            }
        }
    }
}
