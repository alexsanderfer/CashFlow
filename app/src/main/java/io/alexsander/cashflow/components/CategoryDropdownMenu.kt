/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components

import GlassmorphismDropdownMenu
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

@Composable
fun CategoryDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    items: List<String>,
    itemColors: List<Color>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    offset: DpOffset = DpOffset(0.dp, 4.dp),
) {
    GlassmorphismDropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        items = items,
        itemColors = itemColors,
        selectedItem = selectedItem,
        onItemSelected = onItemSelected,
        offset = offset,
    )
}
