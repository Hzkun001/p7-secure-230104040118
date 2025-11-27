package id.antasari.p7_modern_ui_230104040118

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import id.antasari.p7_modern_ui_230104040118.ui.theme.P7ModernUiTheme

// Screen yang tersedia di aplikasi
private enum class AppScreen {
    Login,
    Register,
    Home,
    SecurityDetails,
    Settings
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // State untuk dark / light mode (disimpan dengan rememberSaveable)
            var isDarkMode by rememberSaveable { mutableStateOf(false) }

            P7ModernUiTheme(darkTheme = isDarkMode) {
                AppRoot(
                    isDarkMode = isDarkMode,
                    onDarkModeChange = { isDarkMode = it }
                )
            }
        }
    }
}

@Composable
fun AppRoot(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    // Screen yang sedang aktif
    var currentScreen by remember { mutableStateOf(AppScreen.Login) }

    // Nama user yang sedang "login"
    var currentUserName by remember { mutableStateOf("Alex") }

    // State global untuk pengaturan keamanan
    var biometricEnabled by rememberSaveable { mutableStateOf(true) }
    var loginAlertsEnabled by rememberSaveable { mutableStateOf(true) }
    var newDeviceAlertsEnabled by rememberSaveable { mutableStateOf(true) }
    var wifiWarningsEnabled by rememberSaveable { mutableStateOf(true) }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            if (targetState.ordinal > initialState.ordinal) {
                (slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(300)
                ) + fadeIn()) togetherWith (slideOutHorizontally(
                    targetOffsetX = { -it },
                    animationSpec = tween(300)
                ) + fadeOut())
            } else {
                (slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(300)
                ) + fadeIn()) togetherWith (slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(300)
                ) + fadeOut())
            }
        }, label = "Screen Transition"
    ) { screen ->
        when (screen) {
            AppScreen.Login -> {
                LoginScreen(
                    onSignInClick = { email, _ ->
                        // set nama user dari email
                        if (email.isNotBlank()) {
                            currentUserName = email.substringBefore("@")
                                .ifBlank { "User" }
                                .replaceFirstChar { it.uppercaseChar() }
                        }
                        currentScreen = AppScreen.Home
                    },
                    onCreateAccountClick = {
                        currentScreen = AppScreen.Register
                    },
                    onBiometricClick = {
                        // hanya boleh login kalau biometric di Settings ON
                        if (biometricEnabled) {
                            currentUserName = "Biometric user"
                            currentScreen = AppScreen.Home
                        }
                    },
                    isBiometricEnabled = biometricEnabled
                )
            }

            AppScreen.Register -> {
                CreateAccountScreen(
                    onSignUpClick = { name, _, _ ->
                        // setelah sign up, langsung masuk ke Home
                        currentUserName = name.ifBlank { "New user" }
                        currentScreen = AppScreen.Home
                    },
                    onSignInClick = {
                        currentScreen = AppScreen.Login
                    }
                )
            }

            AppScreen.Home -> {
                val securityState = SecurityState(
                    biometric = biometricEnabled,
                    loginAlerts = loginAlertsEnabled,
                    newDeviceAlerts = newDeviceAlertsEnabled,
                    wifiWarning = wifiWarningsEnabled
                )
                HomeScreen(
                    userName = currentUserName,
                    securityState = securityState,
                    onViewSecurityDetailsClick = {
                        currentScreen = AppScreen.SecurityDetails
                    },
                    onOpenSettingsClick = {
                        currentScreen = AppScreen.Settings
                    },
                    onLogoutClick = {
                        currentScreen = AppScreen.Login
                    }
                )
            }

            AppScreen.SecurityDetails -> {
                SecurityDetailsScreen(
                    userName = currentUserName,
                    biometricSignInEnabled = biometricEnabled,
                    loginAlertsEnabled = loginAlertsEnabled,
                    newDeviceAlertsEnabled = newDeviceAlertsEnabled,
                    publicWifiWarningEnabled = wifiWarningsEnabled,
                    onBack = {
                        currentScreen = AppScreen.Home
                    }
                )
            }

            AppScreen.Settings -> {
                SettingsScreen(
                    userName = currentUserName,
                    isDarkMode = isDarkMode,
                    onDarkModeChange = onDarkModeChange,
                    biometricSignInEnabled = biometricEnabled,
                    onBiometricChange = { biometricEnabled = it },
                    loginAlertsEnabled = loginAlertsEnabled,
                    onLoginAlertsChange = { loginAlertsEnabled = it },
                    newDeviceAlertsEnabled = newDeviceAlertsEnabled,
                    onNewDeviceAlertsChange = { newDeviceAlertsEnabled = it },
                    publicWifiWarningEnabled = wifiWarningsEnabled,
                    onPublicWifiWarningChange = { wifiWarningsEnabled = it },
                    onBackClick = {
                        currentScreen = AppScreen.Home
                    }
                )
            }
        }
    }
}
