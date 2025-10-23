/*
 * Copyright (c) 2025. Created by Alexsander at 10/23. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ModernDropdownMenu(
    recurrenceMenuOpened: Boolean,
    onDismissRequest: () -> Unit,
    recurrences: List<String>,
    selectedRecurrence: String,
    onRecurrenceSelected: (String) -> Unit
) {
    DropdownMenu(
        expanded = recurrenceMenuOpened,
        onDismissRequest = onDismissRequest,
        modifier = Modifier
            .clip(RoundedCornerShape(28.dp))
            .background(Color.Red)
            .widthIn(min = 280.dp, max = 280.dp),
        offset = DpOffset(0.dp, 4.dp),
        properties = PopupProperties(
            focusable = true,
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        // Cria uma camada de fundo com blur + transparência
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    clip = true
                    shape = RoundedCornerShape(16.dp)
                }
                .drawBehind {
                    // apenas para manter a camada por trás
                }
                .background(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)
                )
                .blur(30.dp) // blur só no fundo
        ) {}

        // Conteúdo do menu (texto nítido)

        recurrences.forEachIndexed { index, text ->
            DropdownMenuItem(
                text = {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (text == selectedRecurrence)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                },
                onClick = {
                    onRecurrenceSelected(text)
                    onDismissRequest()
                },
                leadingIcon = {
                    if (text == selectedRecurrence) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Selected",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Blue),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ),
                colors = MenuDefaults.itemColors(
                    textColor = MaterialTheme.colorScheme.onSurface,
                    leadingIconColor = MaterialTheme.colorScheme.primary,
                    disabledTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                )
            )

            if (index < recurrences.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 0.5.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                )
            }
        }
    }
}


@Preview
@Composable
private fun MyDropdownPreview() {
    ModernDropdownMenu(
        recurrenceMenuOpened = true,
        onDismissRequest = { },
        recurrences = listOf("Daily", "Weekly", "Monthly", "Yearly"),
        selectedRecurrence = "Daily",
        onRecurrenceSelected = {}
    )
}