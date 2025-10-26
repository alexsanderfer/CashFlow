/*
 * Copyright (c) 2025. Created by Alexsander at 10/26. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun convertMillisToLocalizedDate(millis: Long): String {
    // Formato mais localizado - se adapta ao país do usuário
    val formatter = SimpleDateFormat.getDateInstance(SimpleDateFormat.MEDIUM, Locale.getDefault())
    return formatter.format(Date(millis))
}

fun convertMillisToDate(millis: Long): String {
    // Usa o formato local do dispositivo
    val formatter = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
    return formatter.format(Date(millis))
}

