/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import io.alexsander.cashflow.data.datasource.local.AppDatabase
import io.alexsander.cashflow.data.repository.CategoryRepositoryImpl
import io.alexsander.cashflow.data.repository.TransactionRepositoryImpl
import io.alexsander.cashflow.domain.usecase.AddCategoryUseCase
import io.alexsander.cashflow.domain.usecase.AddExpenseUseCase
import io.alexsander.cashflow.domain.usecase.AddIncomeUseCase
import io.alexsander.cashflow.domain.usecase.DeleteCategoryUseCase
import io.alexsander.cashflow.domain.usecase.GetAllExpensesUseCase
import io.alexsander.cashflow.domain.usecase.GetAllIncomesUseCase
import io.alexsander.cashflow.domain.usecase.GetCategoriesUseCase
import io.alexsander.cashflow.domain.usecase.GetExpensesUseCase
import io.alexsander.cashflow.domain.usecase.GetIncomesUseCase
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
class MainActivity : AppCompatActivity() {
    private lateinit var viewModelFactory: ViewModelFactory

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Database
        val database = AppDatabase.getDatabase(this)
        val expenseDao = database.expenseDao()
        val incomeDao = database.incomeDao()
        val categoryDao = database.categoryDao()
        
        // Initialize Repositories
        val transactionRepository = TransactionRepositoryImpl(expenseDao, incomeDao, categoryDao)
        val categoryRepository = CategoryRepositoryImpl(categoryDao)
        
        // Initialize Use Cases
        val getExpensesUseCase = GetExpensesUseCase(transactionRepository)
        val getAllExpensesUseCase = GetAllExpensesUseCase(transactionRepository)
        val getIncomesUseCase = GetIncomesUseCase(transactionRepository)
        val getAllIncomesUseCase = GetAllIncomesUseCase(transactionRepository)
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
            getAllIncomesUseCase,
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
