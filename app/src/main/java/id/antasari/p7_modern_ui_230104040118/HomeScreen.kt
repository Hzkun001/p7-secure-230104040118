package id.antasari.p7_modern_ui_230104040118

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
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
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040118.ui.components.GlassCard
import id.antasari.p7_modern_ui_230104040118.ui.components.PrimaryButton
import id.antasari.p7_modern_ui_230104040118.ui.components.SectionHeader
import id.antasari.p7_modern_ui_230104040118.ui.theme.P7ModernUiTheme
import kotlinx.coroutines.launch

// ================== DATA MODEL ==================

data class SecurityState(
    val biometric: Boolean,
    val loginAlerts: Boolean,
    val newDeviceAlerts: Boolean,
    val wifiWarning: Boolean
)

data class ActivityItem(
    val title: String,
    val subtitle: String,
    val isRisky: Boolean = false
)

data class SecurityManageItemModel(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

// ================== SWIPE BACK CONTAINER ==================

@Composable
private fun SwipeBackContainer(
    modifier: Modifier = Modifier,
    onSwipeBack: () -> Unit,
    content: @Composable BoxScope.() -> Unit
) {
    val density = LocalDensity.current
    val edgeWidthPx = with(density) { 32.dp.toPx() }   // area pinggir kiri
    val triggerPx = with(density) { 64.dp.toPx() }     // jarak minimal geser

    Box(
        modifier = modifier.pointerInput(onSwipeBack) {
            var dragFromEdge = false
            var totalDragX = 0f

            detectHorizontalDragGestures(
                onDragStart = { offset ->
                    dragFromEdge = offset.x <= edgeWidthPx
                    totalDragX = 0f
                },
                onHorizontalDrag = { _, dragAmount ->
                    if (!dragFromEdge) return@detectHorizontalDragGestures
                    if (dragAmount > 0f) {        // hanya geser ke kanan
                        totalDragX += dragAmount
                    }
                },
                onDragEnd = {
                    if (dragFromEdge && totalDragX >= triggerPx) {
                        onSwipeBack()
                    }
                    dragFromEdge = false
                    totalDragX = 0f
                },
                onDragCancel = {
                    dragFromEdge = false
                    totalDragX = 0f
                }
            )
        },
        content = content
    )
}

// ================== ENTRY COMPOSABLE ==================

@Composable
fun HomeScreen(
    userName: String,
    securityState: SecurityState,
    onViewSecurityDetailsClick: () -> Unit,
    onOpenSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var selectedTabIndex by rememberSaveable { mutableStateOf(0) }
    val tabs = listOf("Ringkasan", "Keamanan")

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.95f)
        )
    )

    SwipeBackContainer(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        onSwipeBack = onLogoutClick    // kalau mau jadi "back", ganti ke navBack()
    ) {
        Scaffold(
            topBar = {
                HomeTopBar(
                    userName = userName,
                    onNotificationsClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Notifikasi belum tersedia",
                                withDismissAction = true,
                                duration = SnackbarDuration.Short
                            )
                        }
                    }
                )
            },
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
            ) {
                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary,
                    divider = {}
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            text = {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = if (selectedTabIndex == index)
                                        FontWeight.SemiBold
                                    else
                                        FontWeight.Normal
                                )
                            },
                            selectedContentColor = MaterialTheme.colorScheme.primary,
                            unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (selectedTabIndex) {
                    0 -> HomeOverviewTab(
                        securityState = securityState,
                        onViewSecurityDetailsClick = onViewSecurityDetailsClick,
                        onOpenSettingsClick = onOpenSettingsClick,
                        onLogoutClick = onLogoutClick
                    )

                    1 -> HomeSecurityTab(
                        securityState = securityState,
                        onViewSecurityDetailsClick = onViewSecurityDetailsClick,
                        onOpenSettingsClick = onOpenSettingsClick
                    )
                }
            }
        }
    }
}

// ================== TOP BAR ==================

@Composable
private fun HomeTopBar(userName: String, onNotificationsClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Hai, $userName 👋",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
                            shape = RoundedCornerShape(999.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Akun terlindungi",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ringkasan keamanan akun Anda",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        IconButton(onClick = onNotificationsClick) {
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "Notifikasi",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ================== TAB: RINGKASAN ==================

@Composable
private fun HomeOverviewTab(
    securityState: SecurityState,
    onViewSecurityDetailsClick: () -> Unit,
    onOpenSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        GlassSecurityStatusCard(
            securityState = securityState,
            onViewDetailsClick = onViewSecurityDetailsClick
        )
        SecurityChecklist(
            securityState = securityState,
            onOpenSettingsClick = onOpenSettingsClick
        )
        QuickActions(onOpenSettingsClick = onOpenSettingsClick)
        RecentActivity()
        PrimaryButton(
            text = "Keluar",
            onClick = onLogoutClick,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun GlassSecurityStatusCard(
    securityState: SecurityState,
    onViewDetailsClick: () -> Unit
) {
    val activeCount = listOf(
        securityState.biometric,
        securityState.loginAlerts,
        securityState.newDeviceAlerts,
        securityState.wifiWarning
    ).count { it }

    val score = (60 + activeCount * 10).coerceAtMost(100)
    val statusText = when {
        score >= 90 -> "Sangat kuat"
        score >= 80 -> "Kuat"
        score >= 70 -> "Cukup baik"
        else -> "Perlu perhatian"
    }
    val headline = when {
        activeCount == 4 -> "Semua sistem terlindungi"
        activeCount < 2 -> "Akun Anda rentan"
        else -> "Beberapa perlindungan perlu diperiksa"
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 26
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Status Keamanan Akun",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = headline,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "$score",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "/100",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onViewDetailsClick,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                    containerColor = Color.Transparent
                )
            ) {
                Text("Lihat detail keamanan")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun SecurityChecklist(
    securityState: SecurityState,
    onOpenSettingsClick: () -> Unit
) {
    val protections = listOf(
        "Login biometrik" to securityState.biometric,
        "Notifikasi login" to securityState.loginAlerts,
        "Notifikasi perangkat baru" to securityState.newDeviceAlerts,
        "Peringatan Wi-Fi publik" to securityState.wifiWarning
    )
    val activeCount = protections.count { it.second }

    Column {
        SectionHeader(
            title = "Daftar keamanan",
            subtitle = "$activeCount dari 4 perlindungan aktif"
        )
        Spacer(modifier = Modifier.height(8.dp))
        GlassCard(shapeRadius = 22) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                protections.forEach { (title, enabled) ->
                    SecurityChecklistItem(
                        title = title,
                        enabled = enabled,
                        onEnableClick = onOpenSettingsClick
                    )
                }
            }
        }
    }
}

@Composable
private fun SecurityChecklistItem(
    title: String,
    enabled: Boolean,
    onEnableClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (enabled) Icons.Filled.CheckCircle else Icons.Filled.Warning,
            contentDescription = if (enabled) "Aktif" else "Tidak aktif",
            tint = if (enabled) Color(0xFF22C55E) else MaterialTheme.colorScheme.error,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (!enabled) {
                Text(
                    text = "Aktifkan untuk meningkatkan keamanan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (!enabled) {
            TextButton(onClick = onEnableClick) {
                Text(
                    "Aktifkan",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun QuickActions(onOpenSettingsClick: () -> Unit) {
    Column {
        SectionHeader(title = "Tindakan cepat")
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionCard(
                title = "Metode masuk",
                description = "Kelola kata sandi & biometrik",
                icon = Icons.Filled.Fingerprint,
                onClick = onOpenSettingsClick,
                modifier = Modifier.weight(1f)
            )
            QuickActionCard(
                title = "Pengaturan keamanan",
                description = "Perangkat, notifikasi, dan lainnya",
                icon = Icons.Filled.Security,
                onClick = onOpenSettingsClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.clickable(onClick = onClick),
        shapeRadius = 22
    ) {
        Column {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RecentActivity() {
    val activityItems = listOf(
        ActivityItem(
            "Login dari perangkat Android",
            "Baru saja · Banjarmasin, Indonesia"
        ),
        ActivityItem(
            "Login dari perangkat lain",
            "2 jam yang lalu · Perangkat dikenal Redmi, Banjarmasin",
            isRisky = true
        ),
        ActivityItem(
            "Login biometrik diaktifkan",
            "Hari ini · Sidik jari ditambahkan"
        ),
        ActivityItem(
            "Kata sandi diubah",
            "3 hari yang lalu · Melalui aplikasi seluler"
        )
    )
    Column {
        SectionHeader(title = "Aktivitas terbaru")
        Spacer(modifier = Modifier.height(8.dp))
        GlassCard(shapeRadius = 20) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                activityItems.forEach { item ->
                    RecentActivityItem(item = item)
                }
            }
        }
    }
}

@Composable
private fun RecentActivityItem(item: ActivityItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (item.isRisky) Icons.Filled.Warning else Icons.Filled.Login,
            contentDescription = null,
            tint = if (item.isRisky) MaterialTheme.colorScheme.error
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (item.isRisky) {
            Text(
                "Berisiko",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .background(
                        MaterialTheme.colorScheme.errorContainer,
                        RoundedCornerShape(999.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            )
        }
    }
}

// ================== TAB: KEAMANAN ==================

@Composable
private fun HomeSecurityTab(
    securityState: SecurityState,
    onViewSecurityDetailsClick: () -> Unit,
    onOpenSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        SecurityCenterGlassCard(
            securityState = securityState,
            onViewDetailsClick = onViewSecurityDetailsClick
        )
        ManageSecuritySection(
            onOpenSettingsClick = onOpenSettingsClick,
            onViewSecurityDetailsClick = onViewSecurityDetailsClick
        )
    }
}

@Composable
private fun SecurityCenterGlassCard(
    securityState: SecurityState,
    onViewDetailsClick: () -> Unit
) {
    val activeCount = listOf(
        securityState.biometric,
        securityState.loginAlerts,
        securityState.newDeviceAlerts,
        securityState.wifiWarning
    ).count { it }

    val description = when {
        activeCount == 4 ->
            "Semua perlindungan yang direkomendasikan sudah aktif. Akun Anda terlindungi dengan baik."
        activeCount <= 1 ->
            "Akun Anda berisiko. Aktifkan perlindungan yang direkomendasikan sesegera mungkin."
        else ->
            "Beberapa perlindungan belum aktif. Tinjau pengaturan untuk meningkatkan keamanan."
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shapeRadius = 24
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = "Pusat keamanan",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Pusat keamanan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onViewDetailsClick,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                    containerColor = Color.Transparent
                )
            ) {
                Text("Lihat detail keamanan")
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun ManageSecuritySection(
    onOpenSettingsClick: () -> Unit,
    onViewSecurityDetailsClick: () -> Unit
) {
    val items = listOf(
        SecurityManageItemModel(
            title = "Pengaturan keamanan",
            subtitle = "Perangkat, notifikasi, dan opsi masuk",
            icon = Icons.Filled.Security,
            onClick = onOpenSettingsClick
        ),
        SecurityManageItemModel(
            title = "Riwayat aktivitas",
            subtitle = "Tinjau login dan perubahan akun",
            icon = Icons.Filled.Login,
            onClick = onViewSecurityDetailsClick
        )
    )

    Column {
        SectionHeader(title = "Kelola keamanan")
        Spacer(modifier = Modifier.height(8.dp))
        GlassCard(shapeRadius = 20) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items.forEach { item ->
                    SecurityManageItem(
                        title = item.title,
                        subtitle = item.subtitle,
                        icon = item.icon,
                        onClick = item.onClick
                    )
                }
            }
        }
    }
}

@Composable
private fun SecurityManageItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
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
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = Icons.Filled.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp)
        )
    }
}

// ================== PREVIEW ==================

@Preview(showBackground = true, name = "Home Light")
@Composable
fun HomeScreenPreviewLight() {
    P7ModernUiTheme(darkTheme = false) {
        HomeScreen(
            userName = "Pengguna Biometrik",
            securityState = SecurityState(
                biometric = true,
                loginAlerts = true,
                newDeviceAlerts = false,
                wifiWarning = false
            ),
            onViewSecurityDetailsClick = {},
            onOpenSettingsClick = {},
            onLogoutClick = {}
        )
    }
}

