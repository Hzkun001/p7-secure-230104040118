package id.antasari.p7_modern_ui_230104040118

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040118.ui.components.GlassCard
import id.antasari.p7_modern_ui_230104040118.ui.theme.P7ModernUiTheme
import kotlinx.coroutines.delay

@Composable
fun SecurityDetailsScreen(
    biometricSignInEnabled: Boolean,
    loginAlertsEnabled: Boolean,
    newDeviceAlertsEnabled: Boolean,
    publicWifiWarningEnabled: Boolean,
    userName: String = "Alex",
    onBack: () -> Unit
) {
    val protections = listOf(
        "Login biometrik" to biometricSignInEnabled,
        "Notifikasi login" to loginAlertsEnabled,
        "Notifikasi perangkat baru" to newDeviceAlertsEnabled,
        "Peringatan Wi-Fi publik" to publicWifiWarningEnabled
    )
    val activeCount = protections.count { it.second }
    val totalCount = protections.size
    val needAttentionCount = totalCount - activeCount

    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(200)
        isVisible = true
    }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.95f)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
    ) {
        Scaffold(
            topBar = {
                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(initialOffsetY = { -it }) + fadeIn()
                ) {
                    SecurityDetailsTopBar(
                        userName = userName,
                        onBackClick = onBack
                    )
                }
            },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(delayMillis = 80)
                    ) + fadeIn(animationSpec = tween(delayMillis = 80))
                ) {
                    SecurityScoreCard(
                        activeCount = activeCount,
                        totalCount = totalCount
                    )
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(delayMillis = 140)
                    ) + fadeIn(animationSpec = tween(delayMillis = 140))
                ) {
                    StatusChipsRow(
                        activeCount = activeCount,
                        needAttentionCount = needAttentionCount
                    )
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(delayMillis = 200)
                    ) + fadeIn(animationSpec = tween(delayMillis = 200))
                ) {
                    Text(
                        text = "Kategori keamanan",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(delayMillis = 260)
                    ) + fadeIn(animationSpec = tween(delayMillis = 260))
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecurityCategoryCard(
                            title = "Metode masuk & kata sandi",
                            description = if (biometricSignInEnabled) {
                                "Login biometrik aktif dan kata sandi dilindungi dengan baik."
                            } else {
                                "Login biometrik belum aktif. Aktifkan untuk perlindungan tambahan pada kata sandi."
                            },
                            icon = Icons.Filled.Lock,
                            status = if (biometricSignInEnabled) "Terlindungi" else "Perlu tindakan",
                            statusColor = if (biometricSignInEnabled)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.error
                        )

                        SecurityCategoryCard(
                            title = "Perangkat & sesi",
                            description = if (newDeviceAlertsEnabled) {
                                "Hanya perangkat tepercaya yang aktif. Notifikasi perangkat baru akan muncul saat ada login baru."
                            } else {
                                "Notifikasi perangkat baru nonaktif. Anda bisa terlambat menyadari login mencurigakan."
                            },
                            icon = Icons.Filled.Devices,
                            status = if (newDeviceAlertsEnabled) "Terlindungi" else "Perlu tindakan",
                            statusColor = if (newDeviceAlertsEnabled)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.error
                        )

                        SecurityCategoryCard(
                            title = "Notifikasi & peringatan",
                            description = when {
                                loginAlertsEnabled && publicWifiWarningEnabled ->
                                    "Notifikasi login dan peringatan Wi-Fi publik aktif. Anda akan cepat mendapat info bila ada aktivitas mencurigakan."

                                loginAlertsEnabled && !publicWifiWarningEnabled ->
                                    "Notifikasi login aktif, namun peringatan Wi-Fi publik belum menyala."

                                !loginAlertsEnabled && publicWifiWarningEnabled ->
                                    "Peringatan Wi-Fi publik aktif, namun notifikasi login belum menyala."

                                else ->
                                    "Tidak ada notifikasi keamanan yang aktif. Anda dapat melewatkan aktivitas mencurigakan."
                            },
                            icon = Icons.Filled.Notifications,
                            status = if (loginAlertsEnabled || publicWifiWarningEnabled)
                                "Sebagian terlindungi"
                            else
                                "Perlu tindakan",
                            statusColor = if (loginAlertsEnabled || publicWifiWarningEnabled)
                                MaterialTheme.colorScheme.tertiary
                            else
                                MaterialTheme.colorScheme.error
                        )
                    }
                }

                AnimatedVisibility(
                    visible = isVisible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(delayMillis = 320)
                    ) + fadeIn(animationSpec = tween(delayMillis = 320))
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Rekomendasi",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        RecommendationCard(
                            protections = protections
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SecurityDetailsTopBar(
    userName: String,
    onBackClick: () -> Unit
) {
    Surface(
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali"
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp)
            ) {
                Text(
                    text = "Detail keamanan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Akun milik $userName",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Filled.Security,
                contentDescription = "Ikon keamanan",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun SecurityScoreCard(
    activeCount: Int,
    totalCount: Int
) {
    val score = (60 + activeCount * 10).coerceAtMost(100)
    val statusText = when {
        score >= 90 -> "Sangat kuat"
        score >= 80 -> "Kuat"
        score >= 70 -> "Cukup baik"
        else -> "Perlu perhatian"
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 26
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = "Status keamanan",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Status Keamanan Akun",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Semua sistem keamanan dirangkum di sini.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Skor $score/100 • $statusText",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$activeCount dari $totalCount perlindungan saat ini aktif.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatusChipsRow(
    activeCount: Int,
    needAttentionCount: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatusChip(
            text = "$activeCount perlindungan aktif",
            backgroundColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
            textColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
        StatusChip(
            text = "$needAttentionCount perlu perhatian",
            backgroundColor = if (needAttentionCount == 0)
                MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.9f)
            else
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.9f),
            textColor = if (needAttentionCount == 0)
                MaterialTheme.colorScheme.onTertiaryContainer
            else
                MaterialTheme.colorScheme.onErrorContainer
        )
    }
}

@Composable
private fun StatusChip(text: String, backgroundColor: Color, textColor: Color) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = backgroundColor,
        shadowElevation = 0.dp
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun SecurityCategoryCard(
    title: String,
    description: String,
    icon: ImageVector,
    status: String,
    statusColor: Color
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 18
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = status,
                color = statusColor,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun RecommendationCard(
    protections: List<Pair<String, Boolean>>
) {
    val firstDisabled = protections.firstOrNull { !it.second }

    val title: String
    val body: String
    val buttonLabel: String

    if (firstDisabled == null) {
        title = "Semua perlindungan aktif"
        body =
            "Semua perlindungan yang direkomendasikan sudah menyala. Tinjau pengaturan secara berkala untuk memastikan akun tetap aman."
        buttonLabel = "Tinjau pengaturan"
    } else {
        title = "Aktifkan ${firstDisabled.first}"
        body =
            "Nyalakan \"${firstDisabled.first}\" untuk menambah satu lapis perlindungan lagi pada akun Anda."
        buttonLabel = "Aktifkan sekarang"
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 20
    ) {
        Column {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            FilledTonalButton(onClick = { /* TODO: navigate / open settings */ }) {
                Text(buttonLabel)
            }
        }
    }
}

@Preview(showBackground = true, name = "Details Light")
@Composable
fun SecurityDetailsScreenPreviewLight() {
    P7ModernUiTheme(darkTheme = false) {
        SecurityDetailsScreen(
            biometricSignInEnabled = true,
            loginAlertsEnabled = true,
            newDeviceAlertsEnabled = false,
            publicWifiWarningEnabled = false,
            userName = "Biometric user",
            onBack = {}
        )
    }
}

@Preview(showBackground = true, name = "Details Dark")
@Composable
fun SecurityDetailsScreenPreviewDark() {
    P7ModernUiTheme(darkTheme = true) {
        SecurityDetailsScreen(
            biometricSignInEnabled = true,
            loginAlertsEnabled = true,
            newDeviceAlertsEnabled = false,
            publicWifiWarningEnabled = false,
            userName = "Biometric user",
            onBack = {}
        )
    }
}
