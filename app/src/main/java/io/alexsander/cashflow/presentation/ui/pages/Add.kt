/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.presentation.navigation.CategoriesRoute
import io.alexsander.cashflow.presentation.ui.components.CategoryDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.DatePickerModal
import io.alexsander.cashflow.presentation.ui.components.ModernBackButton
import io.alexsander.cashflow.presentation.ui.components.ModernLargeTopAppBar
import io.alexsander.cashflow.presentation.ui.components.RecurrenceDropdownMenu
import io.alexsander.cashflow.presentation.ui.components.textfields.CustomTextField
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Recurrence.*
import io.alexsander.cashflow.domain.model.TransactionType
import io.alexsander.cashflow.presentation.ui.theme.Shapes
import io.alexsander.cashflow.utils.convertMillisToLocalizedDate
import io.alexsander.cashflow.presentation.viewmodel.AddViewModel
import io.alexsander.cashflow.presentation.viewmodel.CategoriesViewModel
import java.util.*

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

    val recurrences = listOf(NONE, DAILY, WEEKLY, MONTHLY, YEARLY)
    var recurrenceMenuOpened by remember { mutableStateOf(false) }

    var categoryMenuOpened by remember { mutableStateOf(false) }

    // Get categories from CategoriesViewModel (starts with defaults in that ViewModel)
    val categoriesState by categoriesViewModel.uiState.collectAsState()
    val categories = categoriesState.categories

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

            // Modern Pill Switcher
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(48.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TransactionType.entries.forEach { type ->
                        val selected = state.transactionType == type
                        val backgroundColor by animateColorAsState(
                            if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                            animationSpec = tween(300), label = "tabBackground"
                        )
                        val contentColor by animateColorAsState(
                            if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                            animationSpec = tween(300), label = "tabContent"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .padding(4.dp)
                                .clip(CircleShape)
                                .background(backgroundColor)
                                .clickable { addViewModel.setTransactionType(type) },
                            contentAlignment = Alignment.Center
                        ) {
                            val text = when (type) {
                                TransactionType.EXPENSE -> "Expenses"
                                TransactionType.INCOME -> "Incomes"
                            }
                            Text(
                                text = text,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                color = contentColor
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                CustomTextField(
                    label = "Amount",
                    value = state.amount,
                    onValueChange = addViewModel::setAmount,
                    placeholder = { Text("0.00") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = ImeAction.Done
                    )
                )

                CustomTextField(
                    label = "Recurrence",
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
                                addViewModel.setRecurrence(selectedRecurrence)
                                recurrenceMenuOpened = false
                            },
                            offset = DpOffset(16.dp, 4.dp)
                        )
                    }
                )

                // Date field
                CustomTextField(label = "Date", content = {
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
                                    text = convertMillisToLocalizedDate(selectedDate),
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

                CustomTextField(
                    label = "Note",
                    value = state.note,
                    onValueChange = addViewModel::setNote,
                    placeholder = { Text("Leave some notes") }
                )

                CustomTextField(
                    label = "Category",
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
                                        text = state.category?.name ?: "Select a category",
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
                            selectedItem = state.category?.name ?: "Select a category",
                            onItemSelected = { selectedCategory: Category ->
                                addViewModel.setCategory(selectedCategory)
                                categoryMenuOpened = false
                            },
                            onAddNewCategory = {
                                navController.navigate(CategoriesRoute)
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
                onClick = {
                    addViewModel.submitTransaction()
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
