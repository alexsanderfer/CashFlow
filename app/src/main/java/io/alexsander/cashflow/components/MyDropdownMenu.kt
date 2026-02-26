/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import io.alexsander.cashflow.R

@Composable
fun GlassmorphismDropdownMenu(
    expanded: Boolean,
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    items: List<String>,
    itemColors: List<Color>? = null,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    offset: DpOffset = DpOffset(0.dp, 4.dp),
) {
    Box(modifier = modifier) {
        if (expanded) {
            val density = LocalDensity.current
            val offsetInPx = with(density) {
                IntOffset(offset.x.roundToPx(), offset.y.roundToPx())
            }

            Popup(
                alignment = Alignment.TopCenter,
                onDismissRequest = onDismissRequest,
                properties = PopupProperties(
                    focusable = true,
                    dismissOnBackPress = true,
                    dismissOnClickOutside = true
                ),
                offset = offsetInPx
            ) {
                // Animações de entrada
                val scale by animateFloatAsState(
                    targetValue = if (expanded) 1f else 0.8f,
                    animationSpec = tween(durationMillis = 200),
                    label = "scale"
                )

                val alpha by animateFloatAsState(
                    targetValue = if (expanded) 1f else 0f,
                    animationSpec = tween(durationMillis = 150),
                    label = "alpha"
                )

                Box(
                    modifier = Modifier
                        .scale(scale)
                        .alpha(alpha)
                        .widthIn(min = 280.dp, max = 280.dp)
                        .wrapContentHeight()
                ) {
                    // Camada de blur (fundo desfocado)
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(28.dp))
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                                        MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5f)
                                    )
                                )
                            )
                            .blur(40.dp)
                    )

                    // Camada de glassmorphism
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(28.dp))
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f),
                                        MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.75f)
                                    )
                                )
                            )
                    )

                    // Borda sutil
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(28.dp))
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.White.copy(alpha = 0.2f),
                                        Color.White.copy(alpha = 0.05f)
                                    )
                                )
                            )
                            .padding(1.dp)
                            .clip(RoundedCornerShape(27.dp))
                            .background(Color.Transparent)
                    )

                    // Conteúdo do menu
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        items.forEachIndexed { index, text ->
                            val itemColor = itemColors?.getOrNull(index) ?: Color.Transparent
                            GlassmorphismMenuItem(
                                text = text,
                                isSelected = text == selectedItem,
                                color = itemColor,
                                onClick = {
                                    onItemSelected(text)
                                    onDismissRequest()
                                }
                            )

                            if (index < items.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    thickness = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassmorphismMenuItem(
    text: String,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(
                    color = MaterialTheme.colorScheme.primary
                ),
                onClick = onClick
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Ícone de check para item selecionado
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Selected",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
        }/* else {
            Spacer(modifier = Modifier.width(32.dp)) // 20dp (ícone) + 12dp (spacer)
        }*/

        // Mostrar o círculo colorido apenas se a cor não for transparente
        if (color != Color.Transparent) {
            Surface(
                modifier = Modifier.size(10.dp),
                shape = CircleShape,
                color = color
            ) {}
            Spacer(modifier = Modifier.width(12.dp))
        }

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.onSurface
        )
    }
}
