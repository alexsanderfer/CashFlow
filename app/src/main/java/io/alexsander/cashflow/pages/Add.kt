/*
 * Copyright (c) 2025. Created by Alexsander at 10/23. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import ModernDropdownMenu
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.ui.theme.Shapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Add(
    modifier: Modifier = Modifier,
    navController: NavController,
    onClick: () -> Unit = {}
) {
    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var selectedRecurrence by remember { mutableStateOf("None") }
    val recurrences = listOf("None", "Daily", "Weekly", "Monthly", "Yearly")
    var recurrenceMenuOpened by remember { mutableStateOf(true) }

    Column(
        modifier = modifier,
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
            // Amount field
            TableRow(
                label = "Amount",
                detailContent = {
                    UnstyledTextField(
                        value = amount,
                        onValueChange = { amount = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("0.00") },
                        arrangement = Arrangement.End,
                        maxLines = 1,
                        textStyle = TextStyle(
                            textAlign = TextAlign.Right,
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        )
                    )
                }
            )

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant,
                thickness = 0.5.dp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // Recurrence field
            TableRow(
                label = "Recurrence",
                detailContent = {
                    Box {
                        TextButton(
                            onClick = { recurrenceMenuOpened = !recurrenceMenuOpened },
                            shape = Shapes.large,
                            modifier = Modifier.padding(end = 16.dp),
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = selectedRecurrence,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    painter = painterResource(R.drawable.ic_chevron_up_and_down),
                                    contentDescription = "Select recurrence",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        // O DropdownMenu fica por cima, com o efeito de blur no fundo
                        ModernDropdownMenu(
                            recurrenceMenuOpened = recurrenceMenuOpened,
                            onDismissRequest = { recurrenceMenuOpened = false },
                            recurrences = recurrences,
                            selectedRecurrence = selectedRecurrence,
                            onRecurrenceSelected = {
                                selectedRecurrence = it
                                recurrenceMenuOpened = false
                            }
                        )
                    }
                }
            )

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant,
                thickness = 0.5.dp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // Date field
            TableRow(label = "Date")

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant,
                thickness = 0.5.dp,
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
                thickness = 0.5.dp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // Category field
            TableRow(label = "Category")
        }

        // Submit button
        Button(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            shape = Shapes.large,
            onClick = {},
            enabled = amount.isNotEmpty()
        ) {
            Text(
                text = "Submit expense",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}
