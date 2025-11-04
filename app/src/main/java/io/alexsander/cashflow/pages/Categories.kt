/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.godaddy.android.colorpicker.ClassicColorPicker
import com.godaddy.android.colorpicker.HsvColor
import com.godaddy.android.colorpicker.harmony.ColorHarmonyMode
import com.godaddy.android.colorpicker.harmony.HarmonyColorPicker
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.navigation.CategoriesRoute
import io.alexsander.cashflow.ui.theme.Shapes
import io.alexsander.cashflow.viewmodels.CategoriesViewModel

@ExperimentalMaterial3Api
@Composable
fun Categories(
    modifier: Modifier = Modifier,
    viewModel: CategoriesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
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
                TableRow(label = "Groceries")
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(label = "Bills")
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(label = "Take out")
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.dp,
                    modifier = modifier.padding(horizontal = 16.dp)
                )
                TableRow(label = "Subscriptions")
            }

            if (uiState.colorPickerShowing) {
                Dialog(
                    onDismissRequest = viewModel::hideColorPicker,
                    properties = DialogProperties(),
                    content = {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            shape = Shapes.large,
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                HarmonyColorPicker(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(300.dp), // Define uma altura fixa
                                    color = HsvColor.from(color = uiState.newCategoryColor),
                                    onColorChanged = { color ->
                                        viewModel.setCategoryNewColor(color.toColor())
                                    },
                                    harmonyMode = ColorHarmonyMode.SHADES,
                                    showBrightnessBar = true
                                )

                                TextButton(
                                    onClick = viewModel::hideColorPicker,
                                    modifier = Modifier.align(Alignment.End)
                                ) {
                                    Text("Done")
                                }
                            }
                        }
                    }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        onClick = {},
                        shape = CircleShape,
                        modifier = Modifier
                            .size(width = 24.dp, height = 24.dp),
                        color = Color.Blue,
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                    ) { }

                    TextField(
                        value = "",
                        onValueChange = { },
                    )

                    IconButton(
                        onClick = {},
                        modifier = Modifier.background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(16.dp)
                        )
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_send),
                            contentDescription = "Add",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }


        }
    )
}


@Preview(showBackground = true)
@Composable
private fun TextFieldWithColorPicker() {
    var name by remember { mutableStateOf("") }
    var color by remember { mutableStateOf(Color.Blue) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                onClick = {},
                shape = CircleShape,
                modifier = Modifier
                    .size(width = 24.dp, height = 24.dp),
                color = Color.Blue,
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline
                )
            ) { }

            TextField(
                value = name,
                onValueChange = { name = it },
            )

            IconButton(
                onClick = {},
                modifier = Modifier.background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(16.dp)
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_send),
                    contentDescription = "Add",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

// https://youtu.be/1y4y0vOIvhc