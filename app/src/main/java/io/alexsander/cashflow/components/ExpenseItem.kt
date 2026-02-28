/*
 * Copyright (c) 2026. Created by Alexsander at 2/28. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.components

import android.content.res.Configuration
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composeunstyled.Text
import io.alexsander.cashflow.models.Category
import io.alexsander.cashflow.models.Recurrence
import io.alexsander.cashflow.ui.theme.CashFlowTheme
import io.alexsander.cashflow.utils.formatLocalizedAmount
import io.alexsander.cashflow.utils.getCurrencySymbol
import java.time.LocalDate

@Composable
fun ExpenseItem(
    modifier: Modifier = Modifier,
    amount: Double,
    note: String,
    recurrence: Recurrence,
    date: LocalDate,
    category: Category
) {
    Row() {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = note,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 4.dp),
            )
            Surface(
                color = category.color.copy(alpha = 0.5f),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = category.name,
                    color = category.color,
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.End,
        ) {
            Row(
                modifier = Modifier,
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                androidx.compose.material3.Text(
                    text = "${getCurrencySymbol()} ${amount.formatLocalizedAmount()}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = androidx.compose.ui.text.style.TextAlign.End,
                )
            }

            Text(
                date.toString(),
                modifier = Modifier.padding(top = 4.dp),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpenseItemPreview() {
    CashFlowTheme(dynamicColor = false) {
        Surface {
            ExpenseItem(
                amount = 100.0,
                note = "Groceries",
                recurrence = Recurrence.DAILY,
                date = LocalDate.now(),
                category = Category(
                    name = "Food",
                    color = Color.Red
                )
            )
        }
    }
}