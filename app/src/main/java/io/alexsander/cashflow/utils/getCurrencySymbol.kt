package io.alexsander.cashflow.utils

import java.util.Currency
import java.util.Locale

/**
 * Returns the currency symbol for the current default locale.
 * If the currency cannot be determined, returns "$".
 */
fun getCurrencySymbol(): String {
    return try {
        val currency = Currency.getInstance(Locale.getDefault())
        currency?.symbol ?: "$"
    } catch (e: Exception) {
        "$"
    }
}
