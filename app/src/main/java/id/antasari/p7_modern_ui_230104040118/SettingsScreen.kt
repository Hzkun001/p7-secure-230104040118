package id.antasari.p7_modern_ui_230104040118

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040118.ui.components.GlassCard
import id.antasari.p7_modern_ui_230104040118.ui.theme.P7ModernUiTheme
import kotlinx.coroutines.delay

@Composable
fun SettingsScreen(
    userName: String,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    biometricSignInEnabled: Boolean,
    onBiometricChange: (Boolean) -> Unit,
    loginAlertsEnabled: Boolean,
    onLoginAlertsChange: (Boolean) -> Unit,
    newDeviceAlertsEnabled: Boolean,
    onNewDeviceAlertsChange: (Boolean) -> Unit,
    publicWifiWarningEnabled: Boolean,
    onPublicWifiWarningChange: (Boolean) -> Unit,
    onBackClick: () -> Unit
) {
    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(200)
        isVisible = true
    }

    Scaffold(
        topBar = {
            AnimatedVisibility(
                visible = isVisible,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn()
            ) {
                SettingsTopBar(
                    userName = userName,
                    onBackClick = onBackClick
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // ===== Section: Appearance =====
            SettingsSection(visible = isVisible, delay = 100) {
                Text(
                    text = "Appearance",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                SettingsCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Dark mode",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isDarkMode) "Using dark theme" else "Using light theme",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onDarkModeChange,
                            colors = glassSwitchColors()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ===== Section: Account & sign-in =====
            SettingsSection(visible = isVisible, delay = 200) {
                Text(
                    text = "Account & sign-in",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                SettingsCard {
                    SettingsSwitchItem(
                        title = "Biometric sign-in",
                        description = "Use fingerprint or face to unlock your account.",
                        icon = Icons.Filled.Fingerprint,
                        checked = biometricSignInEnabled,
                        onCheckedChange = onBiometricChange
                    )
                    SettingsInfoItem(
                        title = "Primary sign-in method",
                        description = "Password + biometric (recommended)"
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ===== Section: Alerts & notifications =====
            SettingsSection(visible = isVisible, delay = 300) {
                Text(
                    text = "Alerts & notifications",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                SettingsCard {
                    SettingsSwitchItem(
                        title = "Login alerts",
                        description = "Get notified when your account is used to sign in.",
                        icon = Icons.Filled.Notifications,
                        checked = loginAlertsEnabled,
                        onCheckedChange = onLoginAlertsChange
                    )
                    SettingsSwitchItem(
                        title = "New device alerts",
                        description = "See alerts when a new device logs in.",
                        icon = Icons.Filled.Devices,
                        checked = newDeviceAlertsEnabled,
                        onCheckedChange = onNewDeviceAlertsChange
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ===== Section: Network & activity =====
            SettingsSection(visible = isVisible, delay = 400) {
                Text(
                    text = "Network & activity",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                SettingsCard {
                    SettingsSwitchItem(
                        title = "Public Wi-Fi warnings",
                        description = "Warn me when signing in on unsecured networks.",
                        icon = Icons.Filled.Wifi,
                        checked = publicWifiWarningEnabled,
                        onCheckedChange = onPublicWifiWarningChange
                    )
                    SettingsInfoItem(
                        title = "Recent security activity",
                        description = "Last checked 2 hours ago."
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SettingsSection(
    visible: Boolean,
    delay: Int,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            initialOffsetY = { it / 2 },
            animationSpec = tween(delayMillis = delay)
        ) + fadeIn(animationSpec = tween(delayMillis = delay))
    ) {
        Column {
            content()
        }
    }
}

@Composable
private fun SettingsTopBar(userName: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Column(modifier = Modifier.weight(1f).padding(start = 4.dp)) {
            Text(
                text = "Security settings",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Manage how $userName keeps this account safe.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 22
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            content = content
        )
    }
}

@Composable
private fun SettingsSwitchItem(
    title: String,
    description: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = glassSwitchColors()
        )
    }
}

@Composable
private fun SettingsInfoItem(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun glassSwitchColors() = SwitchDefaults.colors(
    checkedThumbColor = MaterialTheme.colorScheme.primary,
    checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
    uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
    uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant
)

@Preview(showBackground = true, name = "Settings Light")
@Composable
fun SettingsScreenPreviewLight() {
    P7ModernUiTheme(darkTheme = false) {
        SettingsScreen(
            userName = "Alex",
            isDarkMode = false,
            onDarkModeChange = {},
            biometricSignInEnabled = true,
            onBiometricChange = {},
            loginAlertsEnabled = true,
            onLoginAlertsChange = {},
            newDeviceAlertsEnabled = true,
            onNewDeviceAlertsChange = {},
            publicWifiWarningEnabled = true,
            onPublicWifiWarningChange = {},
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Settings Dark")
@Composable
fun SettingsScreenPreviewDark() {
    P7ModernUiTheme(darkTheme = true) {
        SettingsScreen(
            userName = "Alex",
            isDarkMode = true,
            onDarkModeChange = {},
            biometricSignInEnabled = true,
            onBiometricChange = {},
            loginAlertsEnabled = true,
            onLoginAlertsChange = {},
            newDeviceAlertsEnabled = true,
            onNewDeviceAlertsChange = {},
            publicWifiWarningEnabled = true,
            onPublicWifiWarningChange = {},
            onBackClick = {}
        )
    }
}
