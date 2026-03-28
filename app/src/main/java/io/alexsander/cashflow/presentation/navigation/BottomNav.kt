package io.alexsander.cashflow.presentation.navigation

import android.content.res.Configuration
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import io.alexsander.cashflow.R
import io.alexsander.cashflow.presentation.ui.theme.CashFlowTheme

@Composable
fun BottomNavigationBar(
    selectedPage: Any,
    onPageSelected: (Any) -> Unit,
) {
    Surface {
        NavigationBar(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface,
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
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun BottomNavigationBarPreview() {
    CashFlowTheme() {
        BottomNavigationBar(selectedPage = ExpensesRoute, onPageSelected = {})
    }
}
