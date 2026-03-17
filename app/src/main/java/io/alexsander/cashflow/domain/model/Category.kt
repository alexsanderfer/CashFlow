/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

data class Category(
    val id: Int = Random.nextInt(),
    val name: String,
    val color: Color
)