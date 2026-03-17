/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.domain.model

import java.time.LocalDate

data class Income(
    val id: Int,
    val amount: Double,
    val recurrence: Recurrence,
    val note: String,
    val date: LocalDate,
    val category: Category
)
