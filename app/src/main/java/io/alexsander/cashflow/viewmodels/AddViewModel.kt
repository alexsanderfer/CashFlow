/*
 * Copyright (c) 2025. Created by Alexsander at 10/24. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.viewmodels

import androidx.lifecycle.ViewModel

data class AddScreenState(
    val amount: Number,
    val recurrence: String = "",
)

class AddViewModel : ViewModel() {
}