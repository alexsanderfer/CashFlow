package io.alexsander.cashflow.presentation.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.glassEffect(
    shape: Shape,
    initialColor: Color = MaterialTheme.colorScheme.surface,
    borderAlpha: Float = 0.1f
): Modifier = this
    .graphicsLayer {
        clip = true
        this.shape = shape
    }
    .background(initialColor.copy(alpha = 0.4f))
    .border(
        width = 1.dp,
        brush = Brush.verticalGradient(
            colors = listOf(
                MaterialTheme.colorScheme.onSurface.copy(alpha = borderAlpha + 0.1f),
                MaterialTheme.colorScheme.onSurface.copy(alpha = borderAlpha)
            )
        ),
        shape = shape
    )
