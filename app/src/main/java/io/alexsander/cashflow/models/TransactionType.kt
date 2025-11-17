package io.alexsander.cashflow.models


enum class TransactionType {
    EXPENSE,
    INCOME;

    fun toDisplayName(): String = when (this) {
        EXPENSE -> "Expenses"
        INCOME -> "Incomes"
    }
}