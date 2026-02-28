/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.models

import androidx.compose.ui.graphics.Color
import io.github.serpro69.kfaker.Faker
import java.time.LocalDate

data class Expense(
    val id: Int,
    val amount: Double,
    val recurrence: Recurrence,
    val note: String,
    val date: LocalDate,
    val category: Category
)

