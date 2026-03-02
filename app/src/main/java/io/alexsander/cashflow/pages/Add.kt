/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.navigation.CategoriesRoute
import io.alexsander.cashflow.components.CategoryDropdownMenu
import io.alexsander.cashflow.components.DatePickerModal
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.components.RecurrenceDropdownMenu
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.models.Recurrence.*
import io.alexsander.cashflow.models.TransactionType
import io.alexsander.cashflow.ui.theme.Shapes
import io.alexsander.cashflow.utils.convertMillisToLocalizedDate
import io.alexsander.cashflow.viewmodels.AddViewModel
import io.alexsander.cashflow.viewmodels.CategoriesViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Add(
    modifier: Modifier = Modifier,
    navController: NavController,
    initialTransactionType: TransactionType = TransactionType.EXPENSE,
    addViewModel: AddViewModel = viewModel(),
    categoriesViewModel: CategoriesViewModel = viewModel()
) {
    val context = LocalContext.current
    val state by addViewModel.uiState.collectAsState()

    val recurrences = listOf(NONE, DAILY, WEEKLY, MONTHLY, YEARLY)
    var recurrenceMenuOpened by remember { mutableStateOf(false) }

    var categoryMenuOpened by remember { mutableStateOf(false) }

    // Get categories from CategoriesViewModel (starts with defaults in that ViewModel)
    val categoriesState by categoriesViewModel.uiState.collectAsState()
    val categories = categoriesState.categories
    val categoryColors: Map<String, Color> = categories.associate { it.name to it.color }

    var showDatePicker by remember { mutableStateOf(false) }

    // Converter LocalDate para millis para o DatePicker (usamos selectedDate abaixo)
    val calendar = Calendar.getInstance()
    val currentDate = calendar.timeInMillis
    var selectedDate by remember { mutableLongStateOf(currentDate) }

    LaunchedEffect(Unit) {
        addViewModel.setTransactionType(initialTransactionType)
    }

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.add_expense),
                navigationIcon = {
                    ModernBackButton(
                        onClick = navController::popBackStack,
                    )
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // TabRow para alternar entre Expenses e Incomes
            TabRow(
                selectedTabIndex = state.transactionType.ordinal,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clip(Shapes.large),
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                contentColor = MaterialTheme.colorScheme.onSurface,
                indicator = { tabPositions ->
                    Box(
                        modifier = Modifier
                            .tabIndicatorOffset(tabPositions[state.transactionType.ordinal])
                            .fillMaxHeight()
                            .padding(4.dp)
                            .clip(Shapes.medium)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                },
                divider = {}
            ) {
                TransactionType.entries.forEach { type ->
                    Tab(
                        selected = state.transactionType == type,
                        onClick = { addViewModel.setTransactionType(type) },
                        text = {
                            Text(
                                text = when (type) {
                                    TransactionType.EXPENSE -> "Expenses"
                                    TransactionType.INCOME -> "Incomes"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = if (state.transactionType == type)
                                    MaterialTheme.colorScheme.onPrimary
                                else
                                    MaterialTheme.colorScheme.onSurface
                            )
                        },
                        modifier = Modifier.zIndex(2f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .clip(Shapes.large)
                    .background(
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                        shape = Shapes.large
                    )
                    .fillMaxWidth()
            ) {

                TableRow(
                    label = "Amount",
                    detailContent = {
                        UnstyledTextField(
                            value = state.amount,
                            onValueChange = addViewModel::setAmount,
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("0.00") },
                            arrangement = Arrangement.End,
                            maxLines = 1,
                            textStyle = TextStyle(
                                textAlign = TextAlign.Right,
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Done
                            )
                        )
                    }
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                TableRow(
                    label = "Recurrence",
                    detailContent = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            TextButton(
                                onClick = { recurrenceMenuOpened = !recurrenceMenuOpened },
                                shape = Shapes.large,
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                ),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = state.recurrence.name,
                                        style = MaterialTheme.typography.bodyLarge,
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        painter = painterResource(R.drawable.ic_chevron_up_and_down),
                                        contentDescription = "Select recurrence",
                                        modifier = Modifier.size(16.dp)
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
                                addViewModel.setRecurrence(selectedRecurrence)
                                recurrenceMenuOpened = false
                            },
                            offset = DpOffset((-140).dp, 40.dp)
                        )
                    }
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                // Date field
                TableRow(label = "Date", detailContent = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        TextButton(
                            onClick = {
                                showDatePicker = true
                            },
                            shape = Shapes.large,
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = convertMillisToLocalizedDate(selectedDate),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    painter = painterResource(R.drawable.callendar),
                                    contentDescription = "Select date",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        if (showDatePicker) {
                            DatePickerModal(
                                initialDate = selectedDate,
                                onDateSelected = { date ->
                                    selectedDate = date
                                    showDatePicker = false
                                },
                                onDismiss = { showDatePicker = false }
                            )
                        }
                    }

                })

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                TableRow(
                    label = "Note",
                    detailContent = {
                        UnstyledTextField(
                            value = state.note,
                            onValueChange = addViewModel::setNote,
                            placeholder = { Text("Leave some notes") },
                            arrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = TextStyle(
                                textAlign = TextAlign.Right,
                            ),
                        )
                    }
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                TableRow(
                    label = "Category",
                    detailContent = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            TextButton(
                                onClick = { categoryMenuOpened = !categoryMenuOpened },
                                shape = Shapes.large,
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                )
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // mostra a bolinha de cor apenas se houver categoria selecionada
                                    state.category?.let { selectedName ->
                                        val selectedColor = categories.find { it.name == selectedName }?.color
                                            ?: categoryColors[selectedName] ?: Color.Gray

                                        Surface(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .padding(end = 4.dp),
                                            shape = CircleShape,
                                            color = selectedColor
                                        ) {}
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = state.category ?: "Select a category",
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        painter = painterResource(R.drawable.ic_chevron_up_and_down),
                                        contentDescription = "Select category",
                                        modifier = Modifier.size(16.dp)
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
                            selectedItem = state.category ?: "Select a category",
                            onItemSelected = { selectedCategory: Category ->
                                addViewModel.setCategory(selectedCategory)
                                categoryMenuOpened = false
                            },
                            onAddNewCategory = {
                                navController.navigate(CategoriesRoute)
                                categoryMenuOpened = false
                            },
                            offset = DpOffset((-140).dp, 40.dp)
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
                onClick = {
                    // Por enquanto usa o submitExpense(), mas você pode expandir depois
                    addViewModel.submitExpense()
                    Toast.makeText(
                        context,
                        "${if (state.transactionType == TransactionType.EXPENSE) "Expense" else "Income"} submitted",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                enabled = state.amount.isNotEmpty() &&
                        state.amount != "0.00" &&
                        state.amount != "0" &&
                        state.category != null
            ) {
                Text(
                    text = when (state.transactionType) {
                        TransactionType.EXPENSE -> "Submit expense"
                        TransactionType.INCOME -> "Submit income"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddPreview() {
    Add(navController = rememberNavController())
}