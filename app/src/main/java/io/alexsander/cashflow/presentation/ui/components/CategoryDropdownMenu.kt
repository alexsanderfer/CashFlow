/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components

import GlassmorphismDropdownMenu
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.domain.model.Category

@Composable
fun CategoryDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    items: List<Category>,
    itemColors: List<Color>? = null,
    selectedItem: String,
    onItemSelected: (Category) -> Unit,
    onAddNewCategory: () -> Unit,
    offset: DpOffset = DpOffset(0.dp, 4.dp),
) {
    val addNewCategoryLabel = "Add New Category"

    // Map Category objects to names and colors expected by GlassmorphismDropdownMenu
    val itemNames = if (items.isEmpty()) {
        listOf("No categories", addNewCategoryLabel)
    } else {
        items.map { it.name } + addNewCategoryLabel
    }

    val colors = if (items.isEmpty()) {
        listOf(Color.Gray, Color.Transparent)
    } else {
        (itemColors ?: items.map { it.color }) + Color.Transparent
    }

    GlassmorphismDropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        items = itemNames,
        itemColors = colors,
        selectedItem = selectedItem,
        onItemSelected = { selectedName ->
            if (selectedName == addNewCategoryLabel) {
                onAddNewCategory()
                return@GlassmorphismDropdownMenu
            }

            if (items.isEmpty()) return@GlassmorphismDropdownMenu

            // Convert selected name back to Category and invoke the provided callback
            items.find { it.name == selectedName }?.let { selectedCategory ->
                onItemSelected(selectedCategory)
            }
        },
        offset = offset,
    )
}
