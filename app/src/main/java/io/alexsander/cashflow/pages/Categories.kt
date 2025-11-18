/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import android.graphics.drawable.Icon
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.godaddy.android.colorpicker.ClassicColorPicker
import com.godaddy.android.colorpicker.HsvColor
import com.godaddy.android.colorpicker.harmony.ColorHarmonyMode
import com.godaddy.android.colorpicker.harmony.HarmonyColorPicker
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.CustomDialog
import io.alexsander.cashflow.components.DeleteCategoryDialog
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.components.TableRow
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.navigation.CategoriesRoute
import io.alexsander.cashflow.ui.theme.BackgroundElevated
import io.alexsander.cashflow.ui.theme.Shapes
import io.alexsander.cashflow.ui.theme.TopAppBarBackground
import io.alexsander.cashflow.viewmodels.CategoriesViewModel

@ExperimentalMaterial3Api
@Composable
fun Categories(
    modifier: Modifier = Modifier,
    viewModel: CategoriesViewModel = viewModel(),
    navController: NavController,
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    var showDeleteDialog by remember { mutableStateOf(false) }
    var categoryPendingDeletion by remember { mutableStateOf<Category?>(null) }

    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.categories),
                navigationIcon = {
                    ModernBackButton(
                        onClick = navController::popBackStack,
                        label = stringResource(R.string.settings)
                    )
                }
            )
        }, content = { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxHeight()
                    .imePadding(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Lista de categorias com scroll
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {

                    if (uiState.categories.isEmpty()) {
                        // Estado vazio - mensagem centralizada
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No category yet",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Add your first category below",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        }
                    } else {
                        // Lista de categorias
                        LazyColumn(
                            modifier = Modifier
                                .padding(16.dp)
                                .clip(Shapes.large)
                                .background(
                                    MaterialTheme.colorScheme.surfaceContainerHigh,
                                    shape = Shapes.large
                                )
                                .fillMaxWidth()
                        ) {
                            itemsIndexed(
                                key = { _, category -> category.id },
                                items = uiState.categories
                            ) { index, category ->

                                key(category.id) {

                                    val dismissState = rememberSwipeToDismissBoxState(
                                        confirmValueChange = { value ->
                                            if (value == SwipeToDismissBoxValue.EndToStart) {
                                                categoryPendingDeletion = category
                                                false // impede remoção automática
                                            } else false
                                        }
                                    )

                                    SwipeToDismissBox(
                                        state = dismissState,
                                        enableDismissFromStartToEnd = false,
                                        backgroundContent = {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .background(Color.Red)
                                                    .padding(horizontal = 32.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.End
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Delete",
                                                    tint = Color.White
                                                )
                                            }
                                        }
                                    ) {
                                        TableRow(
                                            modifier = Modifier
                                                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .padding(horizontal = 16.dp)
                                                    .fillMaxWidth()
                                            ) {
                                                Surface(
                                                    color = category.color,
                                                    shape = CircleShape,
                                                    modifier = Modifier.size(16.dp),
                                                    border = BorderStroke(
                                                        width = 1.dp,
                                                        color = MaterialTheme.colorScheme.outline
                                                    )
                                                ) {}

                                                Spacer(modifier = Modifier.width(16.dp))

                                                Text(
                                                    text = category.name,
                                                    modifier = Modifier.padding(
                                                        horizontal = 16.dp,
                                                        vertical = 10.dp
                                                    )
                                                )
                                            }
                                        }
                                    }

                                    if (index < uiState.categories.lastIndex) {
                                        HorizontalDivider(
                                            color = MaterialTheme.colorScheme.outline,
                                            thickness = 0.dp,
                                            modifier = Modifier.padding(horizontal = 16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        categoryPendingDeletion?.let { candidate ->
                            val warningText = "This action cannot be undone"
                            val categoryName = candidate.name
                            CustomDialog(
                                title = "Delete ${candidate.name}?",
                                description = {
                                    Text(
                                        text = buildAnnotatedString {

                                            append("Are you sure you want to delete ")

                                            // 👉 estilo só para o nome da categoria
                                            withStyle(
                                                SpanStyle(
                                                    fontWeight = FontWeight.Bold,
                                                    color = candidate.color
                                                )
                                            ) {
                                                append(categoryName)
                                            }

                                            append("? ")

                                            // 👉 estilo do aviso
                                            withStyle(
                                                SpanStyle(
                                                    color = Color.Red,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            ) {
                                                append(warningText)
                                            }
                                        },
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                },
                                icon = Icons.Outlined.Delete,
                                iconTint = MaterialTheme.colorScheme.error,
                                confirmText = "Delete",
                                cancelText = "Cancel",
                                onConfirm = {
                                    viewModel.deleteCategory(candidate)
                                    categoryPendingDeletion = null
                                },
                                onDismiss = { categoryPendingDeletion = null }
                            )
                        }

                    }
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
                                            .height(300.dp),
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

                // Campo de entrada fixo na parte inferior
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        onClick = viewModel::showColorPicker,
                        shape = CircleShape,
                        modifier = Modifier
                            .size(width = 24.dp, height = 24.dp),
                        color = uiState.newCategoryColor,
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                    ) { }

                    Surface(
                        modifier = Modifier
                            .height(42.dp)
                            .weight(1f)
                            .padding(start = 16.dp),
                        shape = Shapes.large,
                        border = BorderStroke(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Column(
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            UnstyledTextField(
                                value = uiState.newCategoryName,
                                onValueChange = viewModel::setNewCategoryName,
                                placeholder = { Text("Category name") },
                                modifier = Modifier
                                    .fillMaxWidth(),
                                maxLines = 1,
                                singleLine = true,
                                trailingIcon = {
                                    if (uiState.newCategoryName.isNotEmpty() || uiState.newCategoryName.isNotBlank()) {
                                        IconButton(
                                            onClick = {
                                                // Clear the field
                                                viewModel.setNewCategoryName("")
                                            },
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = null
                                            )
                                        }
                                    }
                                },
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        viewModel.createNewCategory()
                                        viewModel.setNewCategoryName("")
                                    }
                                ),
                                keyboardOptions = KeyboardOptions(
                                    autoCorrectEnabled = true,
                                    capitalization = KeyboardCapitalization.Words
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = {

                            if (uiState.newCategoryName.isNotEmpty() || uiState.newCategoryName.isNotBlank()) {
                                viewModel.createNewCategory()
                                viewModel.setNewCategoryName("")
                            }

                        },
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .background(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(16.dp)
                            ),
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_send),
                            contentDescription = "Add",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        })
}