package io.alexsander.cashflow.utils

import java.text.NumberFormat
import java.util.Locale

/**
 * Formats a Double value to a localized string with thousand separators
 * and decimal points based on the default locale.
 */
fun Double.formatLocalizedAmount(): String {
    val formatter = NumberFormat.getNumberInstance(Locale.getDefault())
    formatter.minimumFractionDigits = 2
    formatter.maximumFractionDigits = 2
    return formatter.format(this)
}
