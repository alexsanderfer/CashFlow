package io.alexsander.cashflow.presentation.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.alexsander.cashflow.R

// --- COMPONENTE BASE PRIVADO (O Cérebro do Sistema) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BaseModernAppBar(
    modifier: Modifier = Modifier,
    title: String?,
    navigationIcon: @Composable (() -> Unit)?,
    actions: @Composable RowScope.() -> Unit,
    scrollBehavior: TopAppBarScrollBehavior?,
    accentColor: Color?,
    expandedHeight: Dp,
    collapsedHeight: Dp = 64.dp,
    expandedFontSize: TextUnit,
    collapsedFontSize: TextUnit = 20.sp,
    windowInsets: WindowInsets = WindowInsets.statusBars
) {
    val collapsedFraction = scrollBehavior?.state?.collapsedFraction ?: 0f

    // Interpolações dinâmicas
    val currentHeight = lerp(expandedHeight, collapsedHeight, collapsedFraction)
    val currentFontSize = lerp(expandedFontSize, collapsedFontSize, collapsedFraction)
    val titlePaddingStart = lerp(20.dp, 56.dp, collapsedFraction)
    val titlePaddingBottom = lerp(16.dp, 18.dp, collapsedFraction)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(currentHeight + WindowInsets.statusBars.asPaddingValues().calculateTopPadding())
            .glassEffect(
                shape = RoundedCornerShape(
                    bottomStart = lerp(28.dp, 0.dp, collapsedFraction),
                    bottomEnd = lerp(28.dp, 0.dp, collapsedFraction)
                ),
                initialColor = accentColor ?: MaterialTheme.colorScheme.surface
            )
            .windowInsetsPadding(windowInsets)
    ) {
        // Camada de Controle (Ícones e Ações)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(collapsedHeight)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            navigationIcon?.let {
                Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) { it() }
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) { actions() }
        }

        // Título Animado
        title?.let {
            Text(
                text = it,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = titlePaddingStart, bottom = titlePaddingBottom),
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = currentFontSize,
                    letterSpacing = lerp((-0.5).sp, 0.sp, collapsedFraction)
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // Linha de Brilho Inferior (Substitui o Divider)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, MaterialTheme.colorScheme.primary.copy(0.2f), Color.Transparent)
                    )
                )
        )
    }
}

// --- VERSÕES PÚBLICAS ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernLargeTopAppBar(
    title: String? = null,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null,
    accentColor: Color? = null
) {
    BaseModernAppBar(
        title = title,
        navigationIcon = navigationIcon,
        actions = actions,
        scrollBehavior = scrollBehavior,
        accentColor = accentColor,
        expandedHeight = 150.dp,
        expandedFontSize = 34.sp
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernMediumTopAppBar(
    title: String? = null,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null,
    accentColor: Color? = null
) {
    BaseModernAppBar(
        title = title,
        navigationIcon = navigationIcon,
        actions = actions,
        scrollBehavior = scrollBehavior,
        accentColor = accentColor,
        expandedHeight = 110.dp,
        expandedFontSize = 26.sp
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernNormalTopAppBar(
    title: String? = null,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null,
    accentColor: Color? = null
) {
    BaseModernAppBar(
        title = title,
        navigationIcon = navigationIcon,
        actions = actions,
        scrollBehavior = scrollBehavior,
        accentColor = accentColor,
        expandedHeight = 64.dp, // Mesma altura do colapsado
        expandedFontSize = 20.sp
    )
}

// --- BACK BUTTON MODERNIZADO ---

@Composable
fun ModernBackButton(
    onClick: () -> Unit,
    label: String? = null
) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_chevron_back),
                contentDescription = "Voltar",
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            label?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                )
            }
        }
    }
}

// --- HELPERS DE INTERPOLAÇÃO ---
private fun lerp(start: Dp, stop: Dp, fraction: Float): Dp = start + (stop - start) * fraction
private fun lerp(start: TextUnit, stop: TextUnit, fraction: Float): TextUnit =
    (start.value + (stop.value - start.value) * fraction).sp