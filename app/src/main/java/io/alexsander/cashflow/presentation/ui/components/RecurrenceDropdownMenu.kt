/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components

import GlassmorphismDropdownMenu
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.domain.model.Recurrence

@Composable
fun RecurrenceDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    items: List<String>,
    selectedItem: String,
    onItemClick: (Recurrence) -> Unit,
    offset: DpOffset = DpOffset(0.dp, 4.dp)
) {
    val recurrences = listOf(
        Recurrence.DAILY,
        Recurrence.WEEKLY,
        Recurrence.MONTHLY,
        Recurrence.YEARLY
    )
    val recurrenceLabels = recurrences.map { stringResource(it.targetRes) }

    GlassmorphismDropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        items = recurrenceLabels,
        itemColors = List(recurrences.size) { Color.Transparent },
        selectedItem = selectedItem,
        onItemSelected = { selectedName ->
            val index = recurrenceLabels.indexOf(selectedName)
            if (index != -1) {
                onItemClick(recurrences[index])
            }
        },
        offset = offset
    )
}