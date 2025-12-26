package io.alexsander.cashflow.navigation

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.alexsander.cashflow.R

@Composable
fun BottomNavigationBar(
    selectedPage: Any,
    onPageSelected: (Any) -> Unit,
) {
    NavigationBar(
        //containerColor = MaterialTheme.colorScheme.surface,
        //contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        NavigationBarItem(
            selected = selectedPage::class == ExpensesRoute::class,
            onClick = { onPageSelected(ExpensesRoute) },
            icon = {
                Icon(
                    painter = painterResource(
                        if (selectedPage::class == ExpensesRoute::class)
                            R.drawable.ic_upload_fill
                        else
                            R.drawable.ic_upload
                    ),
                    contentDescription = stringResource(R.string.expenses)
                )
            },
            label = {
                Text(text = stringResource(R.string.expenses))
            }
        )

        NavigationBarItem(
            selected = selectedPage::class == IncomesRoute::class,
            onClick = { onPageSelected(IncomesRoute) },
            icon = {
                Icon(
                    painter = painterResource(
                        if (selectedPage::class == IncomesRoute::class)
                            R.drawable.wallet_plus_fill
                        else
                            R.drawable.wallet_plus
                    ),
                    contentDescription = stringResource(R.string.incomes)
                )
            },
            label = {
                Text(text = stringResource(R.string.incomes))
            }
        )

        Spacer(modifier = Modifier.width(40.dp))

        NavigationBarItem(
            selected = selectedPage::class == ReportsRoute::class,
            onClick = { onPageSelected(ReportsRoute) },
            icon = {
                Icon(
                    painter = painterResource(
                        if (selectedPage::class == ReportsRoute::class)
                            R.drawable.ic_bar_chart_fill
                        else
                            R.drawable.ic_bar_chart_line
                    ),
                    contentDescription = stringResource(R.string.reports)
                )
            },
            label = {
                Text(text = stringResource(R.string.reports))
            }
        )

        NavigationBarItem(
            selected = selectedPage::class == SettingsRoute::class,
            onClick = { onPageSelected(SettingsRoute) },
            icon = {
                Icon(
                    painter = painterResource(
                        if (selectedPage::class == SettingsRoute::class)
                            R.drawable.ic_settings_fill
                        else
                            R.drawable.ic_settings
                    ),
                    contentDescription = stringResource(R.string.settings)
                )
            },
            label = {
                Text(text = stringResource(R.string.settings))
            }
        )
    }
}

@Preview
@Composable
private fun BottomNavigationBarPreview() {
    BottomNavigationBar(selectedPage = ExpensesRoute, onPageSelected = {})
}