/*
 * Copyright (c) 2026. Created by Alexsander at 3/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.components.common

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composeunstyled.Text
import io.alexsander.cashflow.domain.model.Category
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme

@Composable
fun CategoryBadge(category: Category) {
    Surface(
        color = category.color.copy(alpha = 0.4f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = category.name,
            color = category.color,
            modifier = Modifier
                .padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryBadgePreview() {
    CashFlowTheme {
        CategoryBadge(
            category = Category(
                name = "Food",
                color = Color(0xFFE57373)
            )
        )
    }
}
