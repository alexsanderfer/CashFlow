/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.CategoryDropdownMenu
import io.alexsander.cashflow.components.DatePickerModal
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.components.RecurrenceDropdownMenu
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.models.Recurrence.*
import io.alexsander.cashflow.navigation.Add
import io.alexsander.cashflow.ui.theme.Shapes
import io.alexsander.cashflow.utils.convertMillisToLocalizedDate
import io.alexsander.cashflow.viewmodels.AddViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Add(
    modifier: Modifier = Modifier,
    navController: NavController,
    onClick: () -> Unit = {},
    addViewModel: AddViewModel = viewModel()
) {
    val context = LocalContext.current

    val state by addViewModel.uiState.collectAsState()
    var note by remember { mutableStateOf("") }

    val recurrences = listOf(
        NONE,
        DAILY,
        WEEKLY,
        MONTHLY,
        YEARLY
    )
    var recurrenceMenuOpened by remember { mutableStateOf(false) }

    var categoryMenuOpened by remember { mutableStateOf(false) }
    val categories = listOf("None", "Food", "Transport", "Entertainment", "Other")
    val categoryColors = mapOf(
        "Food" to Color(0xFFFF6B6B),
        "Transport" to Color(0xFF4ECDC4),
        "Entertainment" to Color(0xFFFFD166),
        "Other" to Color(0xFF95E1D3),
        "None" to null
    )
    var selectedCategory by remember { mutableStateOf("None") }

    var showDatePicker by remember { mutableStateOf(false) }

    // Data atual como padrão
    val calendar = Calendar.getInstance()
    val currentDate = calendar.timeInMillis

    // Estado para armazenar a data selecionada, iniciando com a data atual
    var selectedDate by remember { mutableLongStateOf(currentDate) }

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.add_expense),
                navigationIcon = {
                    ModernBackButton(
                        onClick = navController::popBackStack,
                        label = stringResource(R.string.back)
                    )
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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

                        // Dropdown recurrency
                        RecurrenceDropdownMenu(
                            expanded = recurrenceMenuOpened,
                            onDismissRequest = { recurrenceMenuOpened = false },
                            items = recurrences.map { it.name },
                            selectedItem = state.recurrence.name,
                            onItemSelected = { selectedName ->
                                val selectedRecurrence =
                                    recurrences.find { it.name == selectedName }
                                selectedRecurrence?.let {
                                    addViewModel.setRecurrence(it)
                                }
                                recurrenceMenuOpened = false
                            }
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

                // Note field
                TableRow(
                    label = "Note",
                    detailContent = {
                        UnstyledTextField(
                            value = note,
                            onValueChange = { note = it },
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

                // Category field
                TableRow(label = "Category", detailContent = {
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
                                categoryColors[selectedCategory]?.let {
                                    Surface(
                                        modifier = Modifier.size(10.dp),
                                        shape = CircleShape,
                                        color = it
                                    ) {}
                                }
                                Text(
                                    text = state.category ?: "Select a category",
                                    style = MaterialTheme.typography.bodyLarge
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

                    // Dropdown category
                    CategoryDropdownMenu(
                        expanded = categoryMenuOpened,
                        onDismissRequest = { categoryMenuOpened = false },
                        items = categories,
                        itemColors = categories.map { categoryColors[it] ?: Color.Gray },
                        selectedItem = state.category ?: "Select a category",
                        onItemSelected = { selectedCategory ->
                            val selectedCategory = categories.find { it == selectedCategory }
                            selectedCategory?.let {
                                addViewModel.setCategory(it)
                            }
                            categoryMenuOpened = false
                        },
                    )
                })
            }

            // Submit button
            Button(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = Shapes.large,
                onClick = addViewModel::submitExpense,
                enabled = !(state.amount.isEmpty() || state.amount == "0.00" || state.amount == "0" || state.category == null)
            ) {
                Text(
                    text = "Submit expense",
                    style = MaterialTheme.typography.labelLarge
                )

            }
        }
    }
}