/*
 * Copyright (c) 2025. Created by Alexsander at 11/5. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.pages

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.godaddy.android.colorpicker.HsvColor
import com.godaddy.android.colorpicker.harmony.ColorHarmonyMode
import com.godaddy.android.colorpicker.harmony.HarmonyColorPicker
import io.alexsander.cashflow.R
import io.alexsander.cashflow.components.CustomDialog
import io.alexsander.cashflow.components.ModernBackButton
import io.alexsander.cashflow.components.ModernLargeTopAppBar
import io.alexsander.cashflow.components.UnstyledTextField
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.ui.theme.Shapes
import io.alexsander.cashflow.viewmodels.CategoriesViewModel

@ExperimentalMaterial3Api
@Composable
fun Categories(
    modifier: Modifier = Modifier,
    viewModel: CategoriesViewModel = viewModel(),
    navController: NavController,
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    var categoryPendingDeletion by remember { mutableStateOf<Category?>(null) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.categories),
                navigationIcon = {
                    ModernBackButton(
                        onClick = navController::popBackStack
                    )
                },
                scrollBehavior = scrollBehavior,
            )
        },
        content = { innerPadding ->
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
                        // Estado vazio
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                modifier = Modifier.size(100.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                shape = CircleShape
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_add_fill),
                                        contentDescription = null,
                                        modifier = Modifier.size(48.dp),
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                text = "No categories yet",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Keep your finances organized by adding your first category below",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 24.dp)
                            )
                        }
                    } else {
                        // Card container para categorias
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                                .padding(top = 16.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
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
                                                    false
                                                } else false
                                            }
                                        )

                                        SwipeToDismissBox(
                                            state = dismissState,
                                            enableDismissFromStartToEnd = false,
                                            backgroundContent = {
                                                val color = MaterialTheme.colorScheme.errorContainer
                                                Box(
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .clip(
                                                            if (index == 0 && uiState.categories.size == 1) RoundedCornerShape(20.dp)
                                                            else if (index == 0) RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                                                            else if (index == uiState.categories.lastIndex) RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
                                                            else RoundedCornerShape(0.dp)
                                                        )
                                                        .background(color)
                                                        .padding(horizontal = 24.dp),
                                                    contentAlignment = Alignment.CenterEnd
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.Delete,
                                                        contentDescription = "Delete",
                                                        tint = MaterialTheme.colorScheme.error
                                                    )
                                                }
                                            }
                                        ) {
                                            Column {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .background(MaterialTheme.colorScheme.surfaceContainer)
                                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                                ) {
                                                    Surface(
                                                        color = category.color.copy(alpha = 0.15f),
                                                        shape = CircleShape,
                                                        modifier = Modifier.size(40.dp),
                                                    ) {
                                                        Box(contentAlignment = Alignment.Center) {
                                                            Text(
                                                                text = category.name.firstOrNull()?.toString()?.uppercase() ?: "",
                                                                style = MaterialTheme.typography.titleMedium.copy(
                                                                    fontWeight = FontWeight.Bold,
                                                                    color = category.color
                                                                )
                                                            )
                                                        }
                                                    }

                                                    Spacer(modifier = Modifier.width(16.dp))

                                                    Text(
                                                        text = category.name,
                                                        style = MaterialTheme.typography.bodyLarge.copy(
                                                            fontWeight = FontWeight.Medium,
                                                            letterSpacing = 0.2.sp
                                                        ),
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                }

                                                if (index < uiState.categories.lastIndex) {
                                                    HorizontalDivider(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(start = 72.dp),
                                                        thickness = 0.5.dp,
                                                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                                                    )
                                                }
                                            }
                                        }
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
                                            withStyle(
                                                SpanStyle(
                                                    fontWeight = FontWeight.Bold,
                                                    color = candidate.color
                                                )
                                            ) {
                                                append(categoryName)
                                            }
                                            append("? ")
                                            withStyle(
                                                SpanStyle(
                                                    color = MaterialTheme.colorScheme.error,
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
                                shape = RoundedCornerShape(24.dp),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                Column(
                                    modifier = Modifier.padding(24.dp),
                                    verticalArrangement = Arrangement.spacedBy(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(
                                        text = "Choose Color",
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.align(Alignment.Start)
                                    )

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

                // Campo de entrada flutuante na parte inferior
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 20.dp)
                                        .padding(bottom = 24.dp),
                                    shape = RoundedCornerShape(24.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 8.dp,
                                    shadowElevation = 8.dp,
                                    border = BorderStroke(
                                        1.dp,
                                        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Surface(
                                            onClick = viewModel::showColorPicker,
                                            shape = CircleShape,
                                            modifier = Modifier.size(40.dp),
                                            color = uiState.newCategoryColor,
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    painter = painterResource(id = R.drawable.ic_chevron_up_and_down),
                                                    contentDescription = "Choose color",
                                                    modifier = Modifier.size(16.dp),
                                                    tint = if (uiState.newCategoryColor.luminance() > 0.5f) Color.Black else Color.White
                                                )
                                            }
                                        }

                                        UnstyledTextField(
                                            value = uiState.newCategoryName,
                                            onValueChange = viewModel::setNewCategoryName,
                                            placeholder = {
                                                Text(
                                                    "New category...",
                                                    style = MaterialTheme.typography.bodyLarge,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                                )
                                            },
                                            modifier = Modifier.weight(1f),
                                            maxLines = 1,
                                            singleLine = true,
                                            trailingIcon = {
                                                if (uiState.newCategoryName.isNotEmpty()) {
                                                    IconButton(
                                                        onClick = { viewModel.setNewCategoryName("") }
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Default.Close,
                                                            contentDescription = "Clear",
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                    }
                                                }
                                            },
                                            keyboardActions = KeyboardActions(
                                                onDone = {
                                                    if (uiState.newCategoryName.isNotBlank()) {
                                                        viewModel.createNewCategory()
                                                    }
                                                }
                                            ),
                                            keyboardOptions = KeyboardOptions(
                                                autoCorrectEnabled = true,
                                                capitalization = KeyboardCapitalization.Words
                                            )
                                        )

                                        IconButton(
                                            onClick = {
                                                if (uiState.newCategoryName.isNotBlank()) {
                                                    viewModel.createNewCategory()
                                                }
                                            },
                                            enabled = uiState.newCategoryName.isNotBlank(),
                                            modifier = Modifier
                                                .size(40.dp)
                                                .background(
                                                    color = if (uiState.newCategoryName.isNotBlank())
                                                        MaterialTheme.colorScheme.primary
                                                    else
                                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                                    shape = CircleShape
                                                ),
                                        ) {
                                            Icon(
                                                painterResource(R.drawable.ic_send),
                                                contentDescription = "Add",
                                                modifier = Modifier.size(20.dp),
                                                tint = if (uiState.newCategoryName.isNotBlank())
                                                    MaterialTheme.colorScheme.onPrimary
                                                else
                                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                            )
                                        }
                                    }
                                }
            }
        }
    )
}

