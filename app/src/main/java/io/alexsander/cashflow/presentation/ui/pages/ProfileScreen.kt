package io.alexsander.cashflow.presentation.ui.pages

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
) {
    var isDark by remember { mutableStateOf(false) }
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    // Background decorativo para realçar o efeito Glass
    Box(modifier = Modifier.fillMaxSize()) {
        // Círculos de gradiente ao fundo para criar profundidade

        Scaffold(
            containerColor = Color.Transparent, // Essencial para ver o fundo
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                LargeTopAppBar(
                    title = { Text(text = stringResource(R.string.profile)) },
                    navigationIcon = {
                        IconButton(
                            onClick = { navController.popBackStack() },
                            content = {
                                Icon(
                                    imageVector = Icons.Default.Build,
                                    contentDescription = "Back"
                                )

                            }
                        )
                    },
                )
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Profile Glass Card
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .glassEffect(RoundedCornerShape(32.dp)) // Aplicando o efeito de vidro
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Avatar com Glow sutil
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.tertiary
                                        )
                                    ),
                                    CircleShape,
                                    alpha = 0.2f
                                )
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.size(60.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Alexsander",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = (-0.5).sp
                            )
                        )

                        Text(
                            text = "alexsander@example.com",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }

                // Section Labels com tipografia refinada
                item { SectionHeader("Settings") }

                item {
                    GlassCardColumn {
                        ModernProfileMenuItem(
                            text = "Edit profile",
                            icon = Icons.Default.Edit,
                            onClick = { }
                        )
                        ModernProfileMenuItem(
                            text = "Dark mode",
                            icon = Icons.Default.Build,
                            showDivider = false,
                            trailing = {
                                CustomModernSwitch(
                                    checked = isDark,
                                    onCheckedChange = { isDark = it })
                            },
                            onClick = { isDark = !isDark }
                        )
                    }
                }

                item { SectionHeader("Account") }

                item {
                    GlassCardColumn(dangerZone = true) {
                        ModernProfileMenuItem(
                            text = "Logout",
                            icon = Icons.AutoMirrored.Filled.ExitToApp,
                            onClick = { },
                            iconTint = MaterialTheme.colorScheme.error,
                            textColor = MaterialTheme.colorScheme.error,
                            showDivider = false
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SectionHeader(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        ),
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
        modifier = Modifier.padding(start = 8.dp, bottom = 4.dp, top = 12.dp)
    )
}

@Composable
fun GlassCardColumn(
    dangerZone: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val bgColor = if (dangerZone) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
    else MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .glassEffect(RoundedCornerShape(24.dp))
            .background(bgColor),
        content = content
    )
}

@Composable
fun ModernProfileMenuItem(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    iconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    showDivider: Boolean = true,
    trailing: @Composable (() -> Unit)? = null
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(iconTint.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = iconTint
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = textColor
                )
            }

            trailing?.invoke()
        }

        if (showDivider) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
            )
        }
    }
}


@Composable
fun Modifier.glassEffect(
    shape: Shape,
    borderAlpha: Float = 0.1f
) = this
    .graphicsLayer { clip = true; this.shape = shape }
    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)) // Transparência do vidro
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

@Composable
fun CustomModernSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    // Animação suave para a posição do polegar (thumb)
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 22.dp else 2.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "thumb_offset"
    )

    // Animação de cor para o track
    val trackColor by animateColorAsState(
        targetValue = if (checked)
            MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
        else
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
        label = "track_color"
    )

    Box(
        modifier = Modifier
            .width(48.dp)
            .height(28.dp)
            .clip(CircleShape)
            .background(trackColor)
            .clickable { onCheckedChange(!checked) }
            .padding(4.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Thumb (O círculo que desliza)
        Box(
            modifier = Modifier
                .offset(x = thumbOffset - 2.dp) // Ajuste fino da posição
                .size(20.dp)
                .graphicsLayer {
                    shadowElevation = 4f
                    shape = CircleShape
                    clip = true
                }
                .background(
                    if (checked) Color.White
                    else MaterialTheme.colorScheme.surfaceVariant
                )
                .border(
                    width = 0.5.dp,
                    color = Color.White.copy(alpha = 0.5f),
                    shape = CircleShape
                )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    CashFlowTheme {
        Surface {
            ProfileScreen(navController = NavController(LocalContext.current))
        }
    }
}
