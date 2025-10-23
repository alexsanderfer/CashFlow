/*
 * Copyright (c) 2025. Created by Alexsander at 10/23. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.navigation.CategoriesRoute
import io.alexsander.cashflow.navigation.ReportsRoute
import io.alexsander.cashflow.ui.theme.Shapes

@ExperimentalMaterial3Api
@Composable
fun Add(
    modifier: Modifier = Modifier,
    navController: NavController,
    onClick: () -> Unit = {}
) {
    var isDestructive by remember { mutableStateOf(false) }
    val context = LocalContext.current

    var amount by remember { mutableStateOf("") }


    Column(
        modifier = Modifier,
        content = {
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
                    modifier = Modifier.padding(end = 16.dp),
                    detailContent = {
                        UnstyledTextField(
                            value = amount,
                            onValueChange = { newAmount ->
                                amount = newAmount
                            },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = {
                                Text(
                                    "0.00",
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            },
                            arrangement = Arrangement.End,
                            maxLines = 1,
                            textStyle = TextStyle(
                                textAlign = TextAlign.Right,
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                            )
                        )
                    })
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(
                    label = "Recurrence",
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(
                    label = "Date",
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(
                    label = "Note",
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(
                    label = "Category",
                )
            }
        }
    )
}

//https://youtu.be/_kJ650jdRg8
