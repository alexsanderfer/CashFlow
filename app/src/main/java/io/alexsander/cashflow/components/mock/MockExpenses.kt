/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components.mock

import androidx.compose.ui.graphics.Color
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.models.Expense
import io.alexsander.cashflow.models.Recurrence
import io.github.serpro69.kfaker.Faker
import java.time.LocalDate

val faker = Faker()
val mockExpenses: List<Expense> by lazy {
    val faker = Faker()
    val categories = listOf(
        Category(name = "Food", color = Color(0xFFE57373)),
        Category(name = "Transport", color = Color(0xFF64B5F6)),
        Category(name = "Shopping", color = Color(0xFF81C784)),
        Category(name = "Health", color = Color(0xFFFFD54F)),
        Category(name = "Entertainment", color = Color(0xFFBA68C8))
    )
    val recurrences = listOf(
        Recurrence.NONE,
        Recurrence.DAILY,
        Recurrence.WEEKLY,
        Recurrence.MONTHLY,
        Recurrence.YEARLY
    )

    val today = LocalDate.now()
    val yesterday = today.minusDays(1)
    val thisWeek = today.minusDays(3)
    val thisMonth = today.withDayOfMonth(5)
    val thisYear = today.withMonth(1).withDayOfMonth(1)

    val dates = listOf(
        today, today, today, // 3 for today
        yesterday, yesterday, // 2 for yesterday
        thisWeek, thisWeek.minusDays(1), // some for this week
        thisMonth, thisMonth.plusDays(2), // some for this month
        thisYear, thisYear.plusMonths(1) // some for this year
    )

    List(30) { index ->
        val date = if (index < dates.size) {
            dates[index]
        } else {
            today.minusDays(faker.random.nextLong(365))
        }

        Expense(
            id = index,
            amount = faker.random.nextInt(min = 100, max = 5000).toDouble() / 100.0,
            recurrence = recurrences.random(),
            note = faker.commerce.productName(),
            date = date,
            category = categories.random()
        )
    }
}




