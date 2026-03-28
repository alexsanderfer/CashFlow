/*
 * Copyright (c) 2025. Created by Alexsander at 11/4. All rights reserved.
 * GitHub: https://github.com/alexsanderfer/
 * Portfolio: https://alexsanderfer.netlify.app/
 */

package io.alexsander.cashflow.presentation.ui.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.ContactSupport
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import io.alexsander.cashflow.R
import io.alexsander.cashflow.data.datasource.local.AppDatabase
import io.alexsander.cashflow.presentation.navigation.CategoriesRoute
import io.alexsander.cashflow.presentation.navigation.LanguageRoute
import io.alexsander.cashflow.presentation.ui.components.CustomDialog
import io.alexsander.cashflow.presentation.ui.components.ModernLargeTopAppBar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            ModernLargeTopAppBar(
                title = stringResource(R.string.settings),
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 120.dp) // Space to avoid being under the floating bottom navigation bar
        ) {
            /*item {
                ProfileCardUI(
                    onViewProfileClick = { navController.navigate(ProfileRoute) }
                )
            }*/

           /* item {
                AccountOptionsUI(
                    onAccountItemClick = { navController.navigate(ProfileRoute) },
                    onPremiumClick = { *//* Navigation *//* }
                )
            }*/

            item {
                GeneralOptionsUI(navController = navController)
            }

           /* item {
                SupportOptionsUI()
            }*/

            item {
                AppVersion()
            }

            item {
                DeveloperMessage()
            }
        }
    }
}

@Composable
fun DeveloperMessage() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Desenvolvido com ❤️",
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center,
            fontSize = 10.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun ProfileCardUI(onViewProfileClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = stringResource(R.string.settings_hello),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Test User", // Hardcoded
                        color = MaterialTheme.colorScheme.secondary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "user@example.com", // Hardcoded
                    color = Color.Gray,
                    fontSize = 12.sp
                )

                Button(
                    modifier = Modifier.padding(top = 10.dp),
                    onClick = onViewProfileClick,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    contentPadding = PaddingValues(horizontal = 20.dp)
                ) {
                    Text(stringResource(R.string.settings_view_profile), color = Color.White)
                }
            }
            // Keep the image from your drawable or use an icon if you prefer
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun AccountOptionsUI(onAccountItemClick: () -> Unit, onPremiumClick: () -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 14.dp)) {
        Text(
            text = stringResource(R.string.settings_account),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SettingsItem(
            icon = Icons.Default.AccountCircle,
            mainText = stringResource(R.string.settings_my_account),
            subText = stringResource(R.string.settings_my_account_subtitle),
            onClick = onAccountItemClick
        )
        SettingsItem(
            icon = Icons.Default.PrivacyTip,
            mainText = stringResource(R.string.settings_privacy),
            subText = stringResource(R.string.settings_privacy_subtitle),
            onClick = {}
        )
        SettingsItem(
            icon = Icons.Default.WorkspacePremium,
            mainText = stringResource(R.string.settings_subscribe_to_premium),
            subText = stringResource(R.string.settings_subscribe_to_premium_subtitle),
            onClick = onPremiumClick
        )
    }
}

@Composable
fun GeneralOptionsUI(navController: NavController) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var deleteDataConfirmationDialog by remember { mutableStateOf(false) }
    
    val eraseAllData: () -> Unit = {
        coroutineScope.launch {
            withContext(Dispatchers.IO) {
                val db = AppDatabase.getDatabase(context)
                db.clearAllTables()
            }
            deleteDataConfirmationDialog = false
        }
    }

    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
        Text(
            text = stringResource(R.string.settings_general),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        // Categories
        SettingsItem(
            icon = Icons.Default.Category,
            mainText = stringResource(R.string.categories),
            subText = stringResource(R.string.categories),
            onClick = { navController.navigate(CategoriesRoute) }
        )

        // Language
        SettingsItem(
            icon = Icons.Default.Language,
            mainText = stringResource(R.string.language),
            subText = stringResource(R.string.settings_customization_subtitle),
            onClick = { navController.navigate(LanguageRoute) }
        )

        //Notifications TODO: Add notifications?
        /*SettingsItem(
            icon = Icons.Default.Notifications,
            mainText = stringResource(R.string.settings_notifications),
            subText = stringResource(R.string.settings_notifications_subtitle),
            onClick = {}
        )*/
        // Customizations
       /* SettingsItem(
            icon = Icons.Default.MoreHoriz,
            mainText = stringResource(R.string.settings_customization),
            subText = stringResource(R.string.settings_customization_subtitle),
            onClick = {}
        )*/

        // Delete data
        SettingsItem(
            icon = Icons.Default.Delete,
            mainText = stringResource(R.string.settings_delete_data),
            mainTextColor = MaterialTheme.colorScheme.error,
            subText = stringResource(R.string.settings_delete_data_subtitle),
            iconColor = MaterialTheme.colorScheme.error,
            onClick = {
                deleteDataConfirmationDialog = true
            }
        )
    }

    if (deleteDataConfirmationDialog) {
        CustomDialog(
            title = stringResource(R.string.settings_delete_data),
            description = {
                Text(
                    text = stringResource(R.string.settings_delete_data_dialog),
                )
            },
            onDismiss = { deleteDataConfirmationDialog = false },
            onConfirm = { eraseAllData() },
            confirmText = "Erase",
            cancelText = "Cancel"
        )
    }
}

@Composable
fun SupportOptionsUI() {
    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
        Text(
            text = stringResource(R.string.settings_support),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SettingsItem(
            icon = Icons.Default.ContactSupport,
            mainText = stringResource(R.string.settings_contact),
            subText = stringResource(R.string.settings_contact_subtitle),
            onClick = {}
        )
        SettingsItem(
            icon = Icons.Default.Feedback,
            mainText = stringResource(R.string.settings_feedback),
            subText = stringResource(R.string.settings_feedback_subtitle),
            onClick = {}
        )
        SettingsItem(
            icon = Icons.Default.Info,
            mainText = stringResource(R.string.settings_about),
            subText = stringResource(R.string.settings_about_subtitle),
            onClick = {}
        )
        SettingsItem(
            icon = Icons.AutoMirrored.Filled.Logout,
            mainText = stringResource(R.string.logout),
            mainTextColor = MaterialTheme.colorScheme.error,
            subText = stringResource(R.string.settings_logout_subtitle),
            onClick = {},
            iconColor = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    mainText: String,
    mainTextColor: Color = MaterialTheme.colorScheme.onSurface,
    subText: String,
    onClick: () -> Unit,
    iconColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .padding(bottom = 8.dp)
            .fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mainText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = mainTextColor
                )
                Text(
                    text = subText,
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.Gray
            )
        }
    }
}

@Composable
fun AppVersion() {
    val context = LocalContext.current
    val versionName = try {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName
    } catch (e: Exception) {
        "1.0.0"
    }

    versionName?.let {
        Text(
            text = stringResource(R.string.settings_version, it),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.Center,
            fontSize = 10.sp,
            color = Color.Gray
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {
    SettingsScreen(navController = rememberNavController())
}
