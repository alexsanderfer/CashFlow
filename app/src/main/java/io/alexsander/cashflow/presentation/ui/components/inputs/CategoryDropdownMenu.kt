/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.inputs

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
    categories: List<Category>,
    onCategoryClick: (Category) -> Unit,
    onAddCategoryClick: () -> Unit,
    offset: DpOffset = DpOffset(0.dp, 4.dp),
) {
    val addNewCategoryLabel = "Add New Category"

    // Map Category objects to names and colors expected by GlassmorphismDropdownMenu
    val itemNames = if (categories.isEmpty()) {
        listOf("No categories", addNewCategoryLabel)
    } else {
        categories.map { it.name } + addNewCategoryLabel
    }

    val colors = if (categories.isEmpty()) {
        listOf(Color.Gray, Color.Transparent)
    } else {
        categories.map { it.color } + Color.Transparent
    }

    GlassmorphismDropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        items = itemNames,
        itemColors = colors,
        selectedItem = "", // It's not necessary to show selected item in this menu
        onItemSelected = { selectedName ->
            if (selectedName == addNewCategoryLabel) {
                onAddCategoryClick()
                return@GlassmorphismDropdownMenu
            }

            if (categories.isEmpty()) return@GlassmorphismDropdownMenu

            // Convert selected name back to Category and invoke the provided callback
            categories.find { it.name == selectedName }?.let { selectedCategory ->
                onCategoryClick(selectedCategory)
            }
        },
        offset = offset,
    )
}
