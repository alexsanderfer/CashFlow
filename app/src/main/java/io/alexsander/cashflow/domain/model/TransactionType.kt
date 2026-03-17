package io.alexsander.cashflow.domain.model


enum class TransactionType {
    EXPENSE,
    INCOME;

    fun toDisplayName(): String = when (this) {
        EXPENSE -> "Expenses"
        INCOME -> "Incomes"
    }
}