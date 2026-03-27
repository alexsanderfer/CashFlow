/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.data.datasource.local

import androidx.compose.ui.graphics.Color
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.domain.model.Income
import io.alexsander.cashflow.domain.model.Recurrence
import io.github.serpro69.kfaker.Faker
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

val mockIncomes: List<Income> by lazy {
    val faker = Faker()
    val categories = listOf(
        Category(name = "Salary", color = Color(0xFF81C784)),
        Category(name = "Freelance", color = Color(0xFF64B5F6)),
        Category(name = "Investments", color = Color(0xFFFFD54F)),
        Category(name = "Gifts", color = Color(0xFFBA68C8))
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
        today, today, // 2 for today
        yesterday, // 1 for yesterday
        thisWeek, // some for this week
        thisMonth, // some for this month
        thisYear // some for this year
    )

    List(20) { index ->
        val date = if (index < dates.size) {
            dates[index]
        } else {
            today.minusDays(faker.random.nextLong(365))
        }

        Income(
            id = index,
            amount = faker.random.nextInt(min = 1000, max = 10000).toDouble() / 100.0,
            recurrence = recurrences.random(),
            note = faker.commerce.productName(),
            date = LocalDateTime.of(date, LocalTime.now()),
            category = categories.random()
        )
    }
}
