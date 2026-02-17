package com.visualmotor.trainer.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.visualmotor.trainer.data.model.Gender
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*
import com.visualmotor.trainer.ui.viewmodel.*

/**
 * Main settings screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateToNotifications: () -> Unit,
    onNavigateToReminders: () -> Unit,
    onNavigateToAccessibility: () -> Unit,
    @Suppress("UNUSED_PARAMETER") onNavigateToLanguage: () -> Unit,
    onNavigateToPrivacy: () -> Unit,
    onNavigateToSecurity: () -> Unit,
    onNavigateToCalibration: () -> Unit,
    onNavigateToOfflineMode: () -> Unit,
    onNavigateToFeedback: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToProfile: () -> Unit,
    @Suppress("UNUSED_PARAMETER") onNavigateToEditProfile: () -> Unit,
    onLogout: () -> Unit,
    onBack: () -> Unit,
    viewModel: ProfileViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    val user = state.user

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Profile section
            item {
                Card(
                    onClick = onNavigateToProfile,
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = White)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(PrimaryBlue, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            val initials = user?.fullName?.split(" ")?.let {
                                (it.firstOrNull()?.take(1) ?: "") + (it.getOrNull(1)?.take(1) ?: "")
                            } ?: "U"
                            Text(
                                text = initials.uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                color = White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = user?.fullName ?: "User",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "View Profile",
                                style = MaterialTheme.typography.bodySmall,
                                color = PrimaryBlue
                            )
                        }
                        
                        Icon(Icons.Filled.ChevronRight, null, tint = Gray400)
                    }
                }
            }
            
            item { Spacer(modifier = Modifier.height(8.dp)) }
            
            // General settings
            item {
                Text(
                    text = "General",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            item {
                SettingsCard {
                    SettingsItem(
                        icon = Icons.Filled.Notifications,
                        title = "Notifications",
                        subtitle = "Manage alerts and reminders",
                        onClick = onNavigateToNotifications
                    )
                    SettingsDivider()
                    SettingsItem(
                        icon = Icons.Filled.Alarm,
                        title = "Training Reminders",
                        subtitle = "Set daily training times",
                        onClick = onNavigateToReminders
                    )
                }
            }
            
            // Accessibility
            item {
                Text(
                    text = "Accessibility",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            item {
                SettingsCard {
                    SettingsItem(
                        icon = Icons.Filled.Accessibility,
                        title = "Accessibility",
                        subtitle = "Font size, contrast, haptics",
                        onClick = onNavigateToAccessibility
                    )
                    SettingsDivider()
                    SettingsItem(
                        icon = Icons.Filled.Tune,
                        title = "Device Calibration",
                        subtitle = "Calibrate touch sensitivity",
                        onClick = onNavigateToCalibration
                    )
                }
            }
            
            // Data & Storage
            item {
                Text(
                    text = "Data & Storage",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            item {
                SettingsCard {
                    SettingsItem(
                        icon = Icons.Filled.CloudOff,
                        title = "Offline Mode",
                        subtitle = "Download exercises for offline use",
                        onClick = onNavigateToOfflineMode
                    )
                    SettingsDivider()
                    SettingsItem(
                        icon = Icons.Filled.Security,
                        title = "Privacy",
                        subtitle = "Data sharing preferences",
                        onClick = onNavigateToPrivacy
                    )
                    SettingsDivider()
                    SettingsItem(
                        icon = Icons.Filled.Lock,
                        title = "Security",
                        subtitle = "PIN, biometrics",
                        onClick = onNavigateToSecurity
                    )
                }
            }
            
            // Support
            item {
                Text(
                    text = "Support",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            item {
                SettingsCard {
                    SettingsItem(
                        icon = Icons.Filled.Feedback,
                        title = "Feedback & Bug Report",
                        subtitle = "Help us improve",
                        onClick = onNavigateToFeedback
                    )
                    SettingsDivider()
                    SettingsItem(
                        icon = Icons.Filled.Info,
                        title = "About",
                        subtitle = "Version 1.0.0",
                        onClick = onNavigateToAbout
                    )
                }
            }
            
            // Logout
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedButton(
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AlertRed)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Log Out")
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun SettingsCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(content = content)
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(PrimaryBlue.copy(alpha = 0.1f), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(22.dp)
            )
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = Gray400
        )
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 72.dp),
        color = Gray200
    )
}

/**
 * Notification settings screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationSettingsScreen(onBack: () -> Unit) {
    var pushEnabled by remember { mutableStateOf(true) }
    var reminderEnabled by remember { mutableStateOf(true) }
    var progressEnabled by remember { mutableStateOf(true) }
    var tipsEnabled by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            SettingsCard {
                SwitchSettingsItem(
                    title = "Push Notifications",
                    subtitle = "Enable all push notifications",
                    checked = pushEnabled,
                    onCheckedChange = { pushEnabled = it }
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Training Reminders",
                    subtitle = "Daily reminders to train",
                    checked = reminderEnabled,
                    onCheckedChange = { reminderEnabled = it },
                    enabled = pushEnabled
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Progress Updates",
                    subtitle = "Weekly progress summaries",
                    checked = progressEnabled,
                    onCheckedChange = { progressEnabled = it },
                    enabled = pushEnabled
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Tips & Suggestions",
                    subtitle = "AI-powered training tips",
                    checked = tipsEnabled,
                    onCheckedChange = { tipsEnabled = it },
                    enabled = pushEnabled
                )
            }
        }
    }
}

@Composable
private fun SwitchSettingsItem(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    enabled: Boolean = true
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = if (enabled) TextPrimary else TextSecondary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            enabled = enabled
        )
    }
}

/**
 * Training reminders screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingRemindersScreen(onBack: () -> Unit) {
    var remindersEnabled by remember { mutableStateOf(true) }
    var selectedTime by remember { mutableStateOf("09:00 AM") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Training Reminders") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SettingsCard {
                SwitchSettingsItem(
                    title = "Daily Reminders",
                    subtitle = "Get reminded to train every day",
                    checked = remindersEnabled,
                    onCheckedChange = { remindersEnabled = it }
                )
            }
            
            if (remindersEnabled) {
                Text(
                    text = "Reminder Time",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary
                )
                
                SettingsCard {
                    Column(modifier = Modifier.padding(16.dp)) {
                        listOf("09:00 AM", "12:00 PM", "06:00 PM", "08:00 PM").forEach { time ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedTime = time }
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedTime == time,
                                    onClick = { selectedTime = time }
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(time)
                            }
                        }
                    }
                }
                
                Text(
                    text = "Reminder Days",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("M", "T", "W", "T", "F", "S", "S").forEachIndexed { index, day ->
                        var selected by remember { mutableStateOf(index < 5) }
                        FilterChip(
                            selected = selected,
                            onClick = { selected = !selected },
                            label = { Text(day) }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Accessibility settings screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccessibilitySettingsScreen(
    onBack: () -> Unit,
    viewModel: AccessibilityViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Accessibility") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Font Size",
                style = MaterialTheme.typography.labelLarge
            )
            
            SettingsCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("A", style = MaterialTheme.typography.bodySmall)
                        Text(
                            "A",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                    Slider(
                        value = state.fontScale,
                        onValueChange = { viewModel.setFontScale(it) },
                        valueRange = 0.8f..1.4f
                    )
                    Text(
                        text = "Current: ${(state.fontScale * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
            
            Text(
                text = "Visual",
                style = MaterialTheme.typography.labelLarge
            )
            
            SettingsCard {
                SwitchSettingsItem(
                    title = "High Contrast",
                    subtitle = "Increase color contrast",
                    checked = state.highContrast,
                    onCheckedChange = { viewModel.setHighContrast(it) }
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Reduced Motion",
                    subtitle = "Minimize animations",
                    checked = state.reducedMotion,
                    onCheckedChange = { viewModel.setReducedMotion(it) }
                )
            }
            
            Text(
                text = "Feedback",
                style = MaterialTheme.typography.labelLarge
            )
            
            SettingsCard {
                SwitchSettingsItem(
                    title = "Haptic Feedback",
                    subtitle = "Vibration on interactions",
                    checked = state.hapticFeedback,
                    onCheckedChange = { viewModel.setHapticFeedback(it) }
                )
            }
        }
    }
}

/**
 * Language selection screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageSelectionScreen(
    onBack: () -> Unit,
    viewModel: LanguageViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()
    
    val languages = listOf(
        Triple("English", "🇺🇸", "en"),
        Triple("Spanish", "🇪🇸", "es"),
        Triple("French", "🇫🇷", "fr"),
        Triple("German", "🇩🇪", "de"),
        Triple("Hindi", "🇮🇳", "hi"),
        Triple("Chinese", "🇨🇳", "zh")
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Language") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(languages) { (language, flag, code) ->
                Card(
                    onClick = { viewModel.setLanguage(code) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedLanguage == code)
                            PrimaryBlue.copy(alpha = 0.1f) else White
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = flag,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = language,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        if (selectedLanguage == code) {
                            Icon(
                                Icons.Filled.Check,
                                null,
                                tint = PrimaryBlue
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacySettingsScreen(onBack: () -> Unit) {
    var shareAnalytics by remember { mutableStateOf(true) }
    var shareWithDoctor by remember { mutableStateOf(true) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SettingsCard {
                SwitchSettingsItem(
                    title = "Share Analytics",
                    subtitle = "Help improve the app with anonymous data",
                    checked = shareAnalytics,
                    onCheckedChange = { shareAnalytics = it }
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Share with Doctor",
                    subtitle = "Allow your doctor to view your progress",
                    checked = shareWithDoctor,
                    onCheckedChange = { shareWithDoctor = it }
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            OutlinedButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = AlertRed)
            ) {
                Icon(Icons.Filled.Delete, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Delete All My Data")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecuritySettingsScreen(onBack: () -> Unit) {
    var pinEnabled by remember { mutableStateOf(false) }
    var biometricEnabled by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Security") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            SettingsCard {
                SwitchSettingsItem(
                    title = "PIN Lock",
                    subtitle = "Require PIN to open app",
                    checked = pinEnabled,
                    onCheckedChange = { pinEnabled = it }
                )
                SettingsDivider()
                SwitchSettingsItem(
                    title = "Biometric Login",
                    subtitle = "Use fingerprint or face",
                    checked = biometricEnabled,
                    onCheckedChange = { biometricEnabled = it }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceCalibrationScreen(
    onNavigateToProcess: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Device Calibration") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Filled.TouchApp,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(64.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Touch Calibration",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Calibrate your screen for accurate touch detection during exercises",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                modifier = Modifier.padding(horizontal = 32.dp),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            PrimaryButton(
                text = "Start Calibration",
                onClick = onNavigateToProcess
            )
        }
    }
}

/**
 * Screen that handles the actual calibration process.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalibrationProcessScreen(
    onCalibrationComplete: () -> Unit,
    onBack: () -> Unit,
    viewModel: CalibrationViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calibrating...") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                LinearProgressIndicator(
                    progress = { state.progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Draw the calibration target
            state.currentPoint?.let { point ->
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val x = maxWidth * point.first
                    val y = maxHeight * point.second
                    
                    Box(
                        modifier = Modifier
                            .offset(x = x - 25.dp, y = y - 25.dp)
                            .size(50.dp)
                            .background(PrimaryBlue, CircleShape)
                            .clickable { viewModel.onTargetTapped() },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color.White, CircleShape)
                        )
                    }
                }
            }

            if (state.isFinished) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier.padding(32.dp),
                        colors = CardDefaults.cardColors(containerColor = White)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                Icons.Filled.CheckCircle,
                                null,
                                tint = SuccessGreen,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Calibration Successful", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(24.dp))
                            PrimaryButton(
                                text = "Finish",
                                onClick = onCalibrationComplete,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfflineModeScreen(
    onBack: () -> Unit,
    viewModel: OfflineViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Offline Mode") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SettingsCard {
                SwitchSettingsItem(
                    title = "Enable Offline Mode",
                    subtitle = "Download exercises for offline use",
                    checked = state.isOfflineModeEnabled,
                    onCheckedChange = { viewModel.toggleOfflineMode(it) }
                )
            }
            
            if (state.isOfflineModeEnabled) {
                AppCard {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Downloaded Exercises", fontWeight = FontWeight.Medium)
                            Text("${state.downloadedCount} of ${state.totalCount}", color = TextSecondary)
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        LinearProgressIndicator(
                            progress = { state.downloadProgress },
                            modifier = Modifier.fillMaxWidth()
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Storage used: ${state.storageUsedMb} MB",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            if (state.isDownloading) {
                                Text(
                                    text = state.downloadStatus,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PrimaryBlue
                                )
                            }
                        }
                    }
                }
                
                PrimaryButton(
                    text = if (state.isDownloading) "Downloading..." else "Download All Exercises",
                    onClick = { viewModel.downloadAllExercises() },
                    enabled = !state.isDownloading && state.downloadedCount < state.totalCount,
                    modifier = Modifier.fillMaxWidth()
                )

                if (state.downloadedCount == state.totalCount && !state.isDownloading) {
                    Text(
                        text = "All exercises are available offline",
                        style = MaterialTheme.typography.bodySmall,
                        color = SuccessGreen,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(
    onBack: () -> Unit,
    viewModel: FeedbackViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current
    
    LaunchedEffect(state.submitSuccess) {
        if (state.submitSuccess) {
            android.widget.Toast.makeText(context, "Feedback submitted successfully!", android.widget.Toast.LENGTH_SHORT).show()
            viewModel.resetSubmitSuccess()
            onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Feedback") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Type", style = MaterialTheme.typography.labelLarge)
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Feedback", "Bug Report", "Feature Request").forEach { type ->
                    FilterChip(
                        selected = state.feedbackType == type,
                        onClick = { viewModel.onFeedbackTypeChange(type) },
                        label = { Text(type) }
                    )
                }
            }
            
            OutlinedTextField(
                value = state.message,
                onValueChange = { viewModel.onMessageChange(it) },
                label = { Text("Your message") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                minLines = 5,
                enabled = !state.isSubmitting
            )

            if (state.error != null) {
                Text(
                    text = state.error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            
            PrimaryButton(
                text = if (state.isSubmitting) "Submitting..." else "Submit",
                onClick = { viewModel.submitFeedback() },
                enabled = state.message.isNotEmpty() && !state.isSubmitting,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * About screen showing app information.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(PrimaryBlue.copy(alpha = 0.1f), RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AppShortcut,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(80.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Visual Motor Trainer",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "Version 1.0.0",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            SettingsCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "The Visual Motor Trainer is designed to help patients improve their hand-eye coordination and visual processing through AI-powered exercises and real-time feedback.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Developed By",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary,
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            SettingsCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Business, null, tint = PrimaryBlue)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("VisualMotor Health Solutions")
                    }
                    SettingsDivider()
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 12.dp)) {
                        Icon(Icons.Filled.Public, null, tint = PrimaryBlue)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("www.visualmotortrainer.com")
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "© 2024 VisualMotor Trainer. All rights reserved.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    @Suppress("UNUSED_PARAMETER") onNavigateToEditProfile: () -> Unit,
    onBack: () -> Unit,
    viewModel: ProfileViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    val user = state.user
    val patientProfile = state.patientProfile
    val doctorProfile = state.doctorProfile

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(PrimaryBlue, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            val initials = user?.fullName?.split(" ")?.let {
                                (it.firstOrNull()?.take(1) ?: "") + (it.getOrNull(1)?.take(1) ?: "")
                            } ?: "U"
                            Text(
                                text = initials.uppercase(),
                                style = MaterialTheme.typography.headlineLarge,
                                color = White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = user?.fullName ?: "User",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        
                        Text(
                            text = user?.email ?: "email@example.com",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
                
                item {
                    SettingsCard {
                        ProfileItem("Full Name", user?.fullName ?: "-")
                        SettingsDivider()
                        ProfileItem("Email", user?.email ?: "-")
                        SettingsDivider()
                        ProfileItem("Phone", user?.phoneNumber ?: "-")
                        
                        if (patientProfile != null) {
                            SettingsDivider()
                            ProfileItem("Age", "${patientProfile.age} years")
                            SettingsDivider()
                            ProfileItem("Gender", patientProfile.gender.name.lowercase().capitalize())
                        }
                    }
                }
                
                if (patientProfile != null) {
                    item {
                        Text(
                            text = "Medical Information",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextSecondary
                        )
                    }
                    
                    item {
                        SettingsCard {
                            ProfileItem("Condition", patientProfile.medicalConditions.joinToString { it.displayName })
                            SettingsDivider()
                            ProfileItem("Goals", patientProfile.therapyGoals.joinToString { it.displayName })
                        }
                    }
                } else if (doctorProfile != null) {
                    item {
                        Text(
                            text = "Professional Information",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextSecondary
                        )
                    }
                    
                    item {
                        SettingsCard {
                            ProfileItem("Specialization", doctorProfile.specialization)
                            SettingsDivider()
                            ProfileItem("License", doctorProfile.licenseNumber)
                            SettingsDivider()
                            ProfileItem("Affiliation", doctorProfile.hospitalAffiliation)
                            SettingsDivider()
                            ProfileItem("Experience", "${doctorProfile.yearsOfExperience} years")
                        }
                    }
                }
                
                item {
                    SecondaryButton(
                        text = "Edit Profile",
                        onClick = onNavigateToEditProfile,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

 @OptIn(ExperimentalMaterial3Api::class, androidx.compose.ui.ExperimentalComposeUiApi::class)
@Composable
fun EditProfileScreen(
    onProfileUpdated: () -> Unit,
    onBack: () -> Unit,
    viewModel: ProfileViewModel = run {
        val app = com.visualmotor.trainer.VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val state by viewModel.state.collectAsState()
    val user = state.user
    val patientProfile = state.patientProfile
    
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf<Gender?>(null) }
    
    LaunchedEffect(user, patientProfile) {
        user?.let {
            fullName = it.fullName
            phoneNumber = it.phoneNumber
        }
        patientProfile?.let {
            age = it.age.toString()
            selectedGender = it.gender
        }
    }

    LaunchedEffect(state.saveSuccess) {
        if (state.saveSuccess) {
            viewModel.resetSaveSuccess()
            onProfileUpdated()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AppTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = "Full Name",
                    leadingIcon = Icons.Filled.Person,
                    modifier = Modifier.fillMaxWidth()
                )
                
                AppTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = "Phone Number",
                    leadingIcon = Icons.Filled.Phone,
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone,
                    modifier = Modifier.fillMaxWidth()
                )
                
                if (patientProfile != null) {
                    AppTextField(
                        value = age,
                        onValueChange = { if (it.all { c -> c.isDigit() }) age = it },
                        label = "Age",
                        leadingIcon = Icons.Filled.Cake,
                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number,
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    Text("Gender", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Gender.entries.forEach { gender ->
                            FilterChip(
                                selected = selectedGender == gender,
                                onClick = { selectedGender = gender },
                                label = { Text(gender.name.lowercase().capitalize()) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                PrimaryButton(
                    text = if (state.isSaving) "Saving..." else "Save Changes",
                    onClick = {
                        viewModel.updateProfile(
                            fullName = fullName,
                            phoneNumber = phoneNumber,
                            age = age.toIntOrNull(),
                            gender = selectedGender
                        )
                    },
                    enabled = !state.isSaving && fullName.isNotEmpty() && phoneNumber.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

// Utility extension for capitalization
private fun String.capitalize() = replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

@Composable
private fun ProfileItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}
