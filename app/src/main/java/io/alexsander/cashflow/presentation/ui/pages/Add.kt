/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Recurrence
import io.alexsander.cashflow.domain.model.Recurrence.DAILY
import io.alexsander.cashflow.domain.model.Recurrence.MONTHLY
import io.alexsander.cashflow.domain.model.Recurrence.NONE
import io.alexsander.cashflow.domain.model.Recurrence.WEEKLY
import io.alexsander.cashflow.domain.model.Recurrence.YEARLY
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.presentation.navigation.CategoriesRoute
import io.alexsander.cashflow.presentation.ui.components.CategoryDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.DatePickerModal
import io.alexsander.cashflow.presentation.ui.components.ModernBackButton
import io.alexsander.cashflow.presentation.ui.components.ModernLargeTopAppBar
import io.alexsander.cashflow.presentation.ui.components.ModernTabRow
import io.alexsander.cashflow.presentation.ui.components.RecurrenceDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.textfields.CustomTextField
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme
import io.alexsander.cashflow.presentation.ui.theme.Shapes
import io.alexsander.cashflow.presentation.viewmodel.AddScreenState
import io.alexsander.cashflow.presentation.viewmodel.AddViewModel
import io.alexsander.cashflow.presentation.viewmodel.CategoriesViewModel
import io.alexsander.cashflow.utils.convertMillisToLocalizedDate
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Add(
    modifier: Modifier = Modifier,
    navController: NavController,
    initialTransactionType: TransactionType = TransactionType.EXPENSE,
    addViewModel: AddViewModel,
    categoriesViewModel: CategoriesViewModel
) {
    val context = LocalContext.current
    val state by addViewModel.uiState.collectAsState()

    // Get categories from CategoriesViewModel (starts with defaults in that ViewModel)
    val categoriesState by categoriesViewModel.uiState.collectAsState()
    val categories = categoriesState.categories

    LaunchedEffect(Unit) {
        addViewModel.setTransactionType(initialTransactionType)
    }

    val expenseSubmittedMsg = stringResource(R.string.expense_submitted)
    val incomeSubmittedMsg = stringResource(R.string.income_submitted)

    AddContent(
        modifier = modifier,
        state = state,
        categories = categories,
        onTransactionTypeChange = addViewModel::setTransactionType,
        onAmountChange = addViewModel::setAmount,
        onRecurrenceChange = addViewModel::setRecurrence,
        onDateChange = { millis ->
            val date = Instant.ofEpochMilli(millis)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            addViewModel.setDate(date)
        },
        onNoteChange = addViewModel::setNote,
        onCategoryChange = addViewModel::setCategory,
        onBackClick = { navController.popBackStack() },
        onAddCategoryClick = { navController.navigate(CategoriesRoute) },
        onSubmitClick = {
            addViewModel.submitTransaction()
            Toast.makeText(
                context,
                if (state.transactionType == TransactionType.EXPENSE) expenseSubmittedMsg else incomeSubmittedMsg,
                Toast.LENGTH_SHORT
            ).show()
            navController.popBackStack() // Navigate back after submission
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddContent(
    modifier: Modifier = Modifier,
    state: AddScreenState,
    categories: List<Category>,
    onTransactionTypeChange: (TransactionType) -> Unit,
    onAmountChange: (String) -> Unit,
    onRecurrenceChange: (Recurrence) -> Unit,
    onDateChange: (Long) -> Unit,
    onNoteChange: (String) -> Unit,
    onCategoryChange: (Category) -> Unit,
    onBackClick: () -> Unit,
    onAddCategoryClick: () -> Unit,
    onSubmitClick: () -> Unit
) {
    val recurrences = listOf(NONE, DAILY, WEEKLY, MONTHLY, YEARLY)
    var recurrenceMenuOpened by remember { mutableStateOf(false) }

    var categoryMenuOpened by remember { mutableStateOf(false) }

    var showDatePicker by remember { mutableStateOf(false) }

    // Convert LocalDate from state to millis for the DatePicker
    val selectedDateMillis = state.date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.add_transaction_title),
                navigationIcon = {
                    ModernBackButton(
                        onClick = onBackClick,
                    )
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Spacer(modifier = Modifier.height(16.dp))

            ModernTabRow(
                tabs = TransactionType.entries,
                selectedTab = state.transactionType,
                onTabSelected = onTransactionTypeChange,
                tabLabel = { type ->
                    when (type) {
                        TransactionType.EXPENSE -> stringResource(R.string.expenses)
                        TransactionType.INCOME -> stringResource(R.string.incomes)
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                CustomTextField(
                    label = stringResource(R.string.amount_label),
                    value = state.amount,
                    onValueChange = onAmountChange,
                    placeholder = { Text("0.00") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = ImeAction.Next
                    )
                )

                CustomTextField(
                    label = stringResource(R.string.recurrence_label),
                    content = {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            TextButton(
                                onClick = { recurrenceMenuOpened = !recurrenceMenuOpened },
                                modifier = Modifier.fillMaxSize(),
                                shape = Shapes.large,
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = state.recurrence.name,
                                        style = MaterialTheme.typography.bodyLarge,
                                    )
                                    Icon(
                                        painter = painterResource(R.drawable.ic_chevron_up_and_down),
                                        contentDescription = "Select recurrence",
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }

                        RecurrenceDropdownMenu(
                            expanded = recurrenceMenuOpened,
                            onDismissRequest = { recurrenceMenuOpened = false },
                            items = recurrences.map { it.name },
                            selectedItem = state.recurrence.name,
                            onItemClick = { selectedRecurrence ->
                                onRecurrenceChange(selectedRecurrence)
                                recurrenceMenuOpened = false
                            },
                            offset = DpOffset(16.dp, 4.dp)
                        )
                    }
                )

                // Date field
                CustomTextField(label = stringResource(R.string.date_label), content = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        TextButton(
                            onClick = {
                                showDatePicker = true
                            },
                            modifier = Modifier.fillMaxSize(),
                            shape = Shapes.large,
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                              ) {
                                Text(
                                    text = convertMillisToLocalizedDate(selectedDateMillis),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Icon(
                                    painter = painterResource(R.drawable.callendar),
                                    contentDescription = "Select date",
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }

                        if (showDatePicker) {
                            DatePickerModal(
                                initialDate = selectedDateMillis,
                                onDateSelected = { date ->
                                    onDateChange(date)
                                    showDatePicker = false
                                },
                                onDismiss = { showDatePicker = false }
                            )
                        }
                    }

                })

                CustomTextField(
                    label = stringResource(R.string.note_label),
                    value = state.note,
                    onValueChange = onNoteChange,
                    placeholder = { Text(stringResource(R.string.note_placeholder)) },
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    )
                )

                CustomTextField(
                    label = stringResource(R.string.category_label),
                    content = {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            TextButton(
                                onClick = { categoryMenuOpened = !categoryMenuOpened },
                                modifier = Modifier.fillMaxSize(),
                                shape = Shapes.large,
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // mostra a bolinha de cor apenas se houver categoria selecionada
                                    state.category?.let { selectedCategory ->
                                        Surface(
                                            modifier = Modifier.size(12.dp),
                                            shape = CircleShape,
                                            color = selectedCategory.color
                                        ) {}
                                        Spacer(modifier = Modifier.width(12.dp))
                                    }
                                    Text(
                                        text = state.category?.name ?: stringResource(R.string.select_category),
                                        style = MaterialTheme.typography.bodyLarge,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        painter = painterResource(R.drawable.ic_chevron_up_and_down),
                                        contentDescription = "Select category",
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }

                        CategoryDropdownMenu(
                            expanded = categoryMenuOpened,
                            onDismissRequest = { categoryMenuOpened = false },
                            items = categories,
                            // use Category.color directly when available (list may be empty)
                            itemColors = categories.map { it.color },
                            selectedItem = state.category?.name ?: stringResource(R.string.select_category),
                            onItemSelected = { selectedCategory: Category ->
                                onCategoryChange(selectedCategory)
                                categoryMenuOpened = false
                            },
                            onAddNewCategory = {
                                onAddCategoryClick()
                                categoryMenuOpened = false
                            },
                            offset = DpOffset(16.dp, 4.dp)
                        )
                    }
                )
            }

            // Submit button com texto dinâmico
            Button(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = Shapes.large,
                onClick = onSubmitClick,
                enabled = state.amount.isNotEmpty() &&
                        state.amount != "0.00" &&
                        state.amount != "0" &&
                        state.category != null
            ) {
                Text(
                    text = when (state.transactionType) {
                        TransactionType.EXPENSE -> stringResource(R.string.submit_expense)
                        TransactionType.INCOME -> stringResource(R.string.submit_income)
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddPreviewExpense() {
    val sampleCategory = Category(name = "Food", color = Color(0xFFE57373))
    val sampleCategories = listOf(
        sampleCategory,
        Category(name = "Transport", color = Color(0xFF64B5F6)),
        Category(name = "Shopping", color = Color(0xFF81C784))
    )
    val sampleState = AddScreenState(
        amount = "123,45",
        recurrence = DAILY,
        note = "Grocery shopping",
        category = sampleCategory,
        transactionType = TransactionType.EXPENSE,
        date = LocalDate.now()
    )

    CashFlowTheme {
        AddContent(
            state = sampleState,
            categories = sampleCategories,
            onTransactionTypeChange = {},
            onAmountChange = {},
            onRecurrenceChange = {},
            onDateChange = {},
            onNoteChange = {},
            onCategoryChange = {},
            onBackClick = {},
            onAddCategoryClick = {},
            onSubmitClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AddPreviewIncome() {
    val sampleCategory = Category(name = "Salary", color = Color(0xFFE57373))
    val sampleCategories = listOf(
        sampleCategory,
        Category(name = "Transport", color = Color(0xFF64B5F6)),
        Category(name = "Shopping", color = Color(0xFF81C784))
    )
    val sampleState = AddScreenState(
        amount = "1.234,56",
        recurrence = MONTHLY,
        note = "Monthly salary",
        category = sampleCategory,
        transactionType = TransactionType.INCOME,
        date = LocalDate.now()
    )

    CashFlowTheme {
        AddContent(
            state = sampleState,
            categories = sampleCategories,
            onTransactionTypeChange = {},
            onAmountChange = {},
            onRecurrenceChange = {},
            onDateChange = {},
            onNoteChange = {},
            onCategoryChange = {},
            onBackClick = {},
            onAddCategoryClick = {},
            onSubmitClick = {}
        )
    }
}
