package com.visualmotor.trainer.ui.screens.doctor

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
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.random.Random

/**
 * Doctor dashboard with patient overview and alerts.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDashboardScreen(
    onNavigateToPatientList: () -> Unit,
    onNavigateToPatientDetail: (Long) -> Unit,
    onNavigateToAlerts: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    // Demo data
    val doctorName = "Dr. Smith"
    val totalPatients = 12
    val activePatients = 8
    val unreadAlerts = 3
    
    val demoPatients = listOf(
        PatientListItem(1, 1, "John Doe", 45, listOf(MedicalCondition.STROKE_RECOVERY), 
            System.currentTimeMillis() - 3600000, 0.82f, 7, false),
        PatientListItem(2, 2, "Jane Smith", 38, listOf(MedicalCondition.PARKINSONS), 
            System.currentTimeMillis() - 86400000, 0.68f, 3, true),
        PatientListItem(3, 3, "Bob Johnson", 52, listOf(MedicalCondition.TRAUMATIC_BRAIN_INJURY), 
            System.currentTimeMillis() - 172800000, 0.75f, 0, true)
    )
    
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(280.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                
                // Doctor profile header
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(PrimaryBlue, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "DS",
                            style = MaterialTheme.typography.titleLarge,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = doctorName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Neurologist",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(8.dp))
                
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Dashboard, null) },
                    label = { Text("Dashboard") },
                    selected = true,
                    onClick = { }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.People, null) },
                    label = { Text("Patients") },
                    selected = false,
                    onClick = onNavigateToPatientList
                )
                NavigationDrawerItem(
                    icon = { 
                        BadgedBox(badge = {
                            if (unreadAlerts > 0) {
                                Badge { Text(unreadAlerts.toString()) }
                            }
                        }) {
                            Icon(Icons.Filled.Notifications, null)
                        }
                    },
                    label = { Text("Alerts") },
                    selected = false,
                    onClick = onNavigateToAlerts
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Compare, null) },
                    label = { Text("Compare Patients") },
                    selected = false,
                    onClick = { }
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                HorizontalDivider()
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Settings, null) },
                    label = { Text("Settings") },
                    selected = false,
                    onClick = onNavigateToSettings
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = "Good Morning,",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                            Text(
                                text = doctorName,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { 
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Filled.Menu, "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = onNavigateToAlerts) {
                            BadgedBox(badge = {
                                if (unreadAlerts > 0) {
                                    Badge { Text(unreadAlerts.toString()) }
                                }
                            }) {
                                Icon(Icons.Outlined.Notifications, "Alerts")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundPrimary)
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(BackgroundSecondary),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Stats row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatCard(
                            title = "Total",
                            value = totalPatients.toString(),
                            icon = Icons.Filled.People,
                            iconColor = PrimaryBlue,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            title = "Active",
                            value = activePatients.toString(),
                            icon = Icons.Filled.CheckCircle,
                            iconColor = SuccessGreen,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            title = "Alerts",
                            value = unreadAlerts.toString(),
                            icon = Icons.Filled.Warning,
                            iconColor = AlertRed,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                // Critical alerts
                if (unreadAlerts > 0) {
                    item {
                        AlertCard(
                            title = "Attention Required",
                            message = "$unreadAlerts patients need your attention. Tap to view alerts.",
                            severity = AlertCardSeverity.WARNING,
                            onDismiss = { },
                            actionText = "View All",
                            onAction = onNavigateToAlerts
                        )
                    }
                }
                
                // Active patients section
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Active Patients",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        TextButton(onClick = onNavigateToPatientList) {
                            Text("See All")
                            Icon(Icons.Filled.ChevronRight, null, Modifier.size(20.dp))
                        }
                    }
                }
                
                items(demoPatients) { patient ->
                    PatientCard(
                        patient = patient,
                        onClick = { onNavigateToPatientDetail(patient.patientId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PatientCard(
    patient: PatientListItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = if (patient.hasAlert) AlertRed.copy(alpha = 0.15f) 
                               else PrimaryBlue.copy(alpha = 0.15f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = patient.fullName.split(" ").map { it.first() }.take(2).joinToString(""),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (patient.hasAlert) AlertRed else PrimaryBlue
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = patient.fullName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (patient.hasAlert) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Filled.Error,
                            contentDescription = "Alert",
                            tint = AlertRed,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                
                Text(
                    text = "${patient.age} years \u2022 ${patient.medicalConditions.firstOrNull()?.displayName ?: ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.Whatshot,
                        null,
                        tint = if (patient.streakDays > 0) AccentOrange else Gray400,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = " ${patient.streakDays} day streak",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    Text(
                        text = "Accuracy: ${(patient.averageAccuracy * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = when {
                            patient.averageAccuracy >= 0.8f -> SuccessGreen
                            patient.averageAccuracy >= 0.6f -> AccentOrange
                            else -> AlertRed
                        }
                    )
                }
            }
            
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = Gray400
            )
        }
    }
}

/**
 * Patient list screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientListScreen(
    onPatientSelected: (Long) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    
    val demoPatients = listOf(
        PatientListItem(1, 1, "John Doe", 45, listOf(MedicalCondition.STROKE_RECOVERY), System.currentTimeMillis() - 3600000, 0.82f, 7, false),
        PatientListItem(2, 2, "Jane Smith", 38, listOf(MedicalCondition.PARKINSONS), System.currentTimeMillis() - 86400000, 0.68f, 3, true),
        PatientListItem(3, 3, "Bob Johnson", 52, listOf(MedicalCondition.TRAUMATIC_BRAIN_INJURY), System.currentTimeMillis() - 172800000, 0.75f, 0, true),
        PatientListItem(4, 4, "Alice Brown", 31, listOf(MedicalCondition.VISUAL_IMPAIRMENT), System.currentTimeMillis() - 259200000, 0.91f, 12, false),
        PatientListItem(5, 5, "Charlie Wilson", 42, listOf(MedicalCondition.STROKE_RECOVERY), System.currentTimeMillis() - 345600000, 0.55f, 2, true)
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Patients") },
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
        ) {
            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search patients...") },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp)
            )
            
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(demoPatients.filter { it.fullName.contains(searchQuery, ignoreCase = true) }) { patient ->
                    PatientCard(
                        patient = patient,
                        onClick = { onPatientSelected(patient.patientId) }
                    )
                }
            }
        }
    }
}

/**
 * Patient detail screen showing clinical progress and therapy management.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientDetailScreen(
    patientId: Long,
    onNavigateToLiveProgress: () -> Unit,
    onNavigateToTherapyPlan: () -> Unit,
    onNavigateToNotes: () -> Unit,
    onNavigateToReport: () -> Unit,
    onBack: () -> Unit
) {
    // Demo patient lookup
    val patients = listOf(
        Pair(1L, "John Doe"),
        Pair(2L, "Jane Smith"),
        Pair(3L, "Bob Johnson"),
        Pair(4L, "Alice Brown"),
        Pair(5L, "Charlie Wilson")
    )
    val patientName = patients.find { it.first == patientId }?.second ?: "Unknown Patient"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Patient Profile") },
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
                .padding(padding)
                .background(BackgroundSecondary),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Patient Header Card
            item {
                AppCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(PrimaryBlue.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = patientName.split(" ").map { it.first() }.take(2).joinToString(""),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(patientName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("ID: #VM-00$patientId \u2022 Active since Oct 2023", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                }
            }

            // Quick Actions
            item {
                Text("Clinical Actions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ActionCard(
                        title = "Therapy Plan",
                        icon = Icons.AutoMirrored.Filled.Assignment,
                        color = PrimaryBlue,
                        onClick = onNavigateToTherapyPlan,
                        modifier = Modifier.weight(1f)
                    )
                    ActionCard(
                        title = "Live Monitor",
                        icon = Icons.Filled.MonitorHeart,
                        color = AlertRed,
                        onClick = onNavigateToLiveProgress,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ActionCard(
                        title = "Clinical Notes",
                        icon = Icons.Filled.EditNote,
                        color = AccentOrange,
                        onClick = onNavigateToNotes,
                        modifier = Modifier.weight(1f)
                    )
                    ActionCard(
                        title = "Gen Report",
                        icon = Icons.Filled.Summarize,
                        color = SuccessGreen,
                        onClick = onNavigateToReport,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Recent Activity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }
            
            item {
                AppCard {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        ActivityItem("Completed Eye Tracking Level 2", "2 hours ago", SuccessGreen)
                        ActivityItem("Low accuracy alert triggered", "5 hours ago", AlertRed)
                        ActivityItem("Assigned new Therapy Plan", "Yesterday", PrimaryBlue)
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivityItem(title: String, time: String, color: androidx.compose.ui.graphics.Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(time, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Medium)
        }
    }
}

/**
 * Performance alerts screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerformanceAlertsScreen(
    onAlertClicked: (Long) -> Unit,
    onBack: () -> Unit
) {
    val alerts = listOf(
        PerformanceAlert(1, 1, "John Doe", "Low Accuracy", "Accuracy dropped to 45% in last session", System.currentTimeMillis() - 3600000, true),
        PerformanceAlert(2, 2, "Jane Smith", "Missed Sessions", "Patient hasn't trained for 3 days", System.currentTimeMillis() - 14400000, true),
        PerformanceAlert(3, 1, "John Doe", "Increased Reaction Time", "Reaction time increased by 30%", System.currentTimeMillis() - 86400000, false)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Performance Alerts") },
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
                .padding(padding)
                .background(BackgroundSecondary),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(alerts) { alert ->
                AlertItemCard(
                    alert = alert,
                    onClick = { onAlertClicked(alert.patientId) }
                )
            }
        }
    }
}

@Composable
private fun AlertItemCard(
    alert: PerformanceAlert,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = if (alert.isCritical) AlertRed.copy(alpha = 0.1f) else AccentOrange.copy(alpha = 0.1f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (alert.isCritical) Icons.Filled.PriorityHigh else Icons.Filled.Notifications,
                    contentDescription = null,
                    tint = if (alert.isCritical) AlertRed else AccentOrange,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = alert.patientName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = alert.type,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (alert.isCritical) AlertRed else AccentOrange
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = alert.description,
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
}

data class PerformanceAlert(
    val id: Long,
    val patientId: Long,
    val patientName: String,
    val type: String,
    val description: String,
    val timestamp: Long,
    val isCritical: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveProgressScreen(patientId: Long, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Monitoring") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(AlertRed.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.MonitorHeart, null, tint = AlertRed, modifier = Modifier.size(64.dp))
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Real-time Performance Data", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Patient #$patientId is currently not in a session.", color = TextSecondary, textAlign = TextAlign.Center)
            
            Spacer(modifier = Modifier.height(40.dp))
            
            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Last Session Stats", fontWeight = FontWeight.Bold)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Heart Rate")
                        Text("72 BPM", color = PrimaryBlue, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Eye Focus")
                        Text("Stable", color = SuccessGreen, fontWeight = FontWeight.Bold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Hand Tremor")
                        Text("Minimal", color = SuccessGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TherapyPlanBuilderScreen(patientId: Long, onViewAISuggestion: () -> Unit, onPlanSaved: () -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Build Therapy Plan") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Assign Exercises", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            
            listOf("Eye Tracking", "Reaction Time", "Object Following", "Peripheral Vision").forEach { exercise ->
                var checked by remember { mutableStateOf(false) }
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { checked = !checked }.padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(exercise)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            PrimaryButton(
                text = "View AI Recommendations",
                onClick = onViewAISuggestion,
                modifier = Modifier.fillMaxWidth()
            )
            
            SecondaryButton(
                text = "Save Plan for Patient",
                onClick = onPlanSaved,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AISuggestedPlanScreen(patientId: Long, onAccept: () -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Recommendations") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Filled.AutoAwesome, null, tint = PrimaryBlue, modifier = Modifier.size(64.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text("AI Analysis for Patient #$patientId", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Based on recent performance drop in coordination, the following adjustments are recommended:", textAlign = TextAlign.Center, color = TextSecondary)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            AppCard {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("\u2022 Increase Eye Tracking frequency to daily", fontWeight = FontWeight.Medium)
                    Text("\u2022 Reduce difficulty of Reaction Time to Level 1", fontWeight = FontWeight.Medium)
                    Text("\u2022 Add Haptic Feedback exercises", fontWeight = FontWeight.Medium)
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            PrimaryButton(text = "Apply Recommendations", onClick = onAccept, modifier = Modifier.fillMaxWidth())
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorNotesScreen(patientId: Long, onBack: () -> Unit) {
    var noteText by remember { mutableStateOf("") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clinical Notes") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                label = { Text("Enter your clinical notes here...") },
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(text = "Save Note", onClick = onBack, modifier = Modifier.fillMaxWidth())
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenerateReportScreen(patientId: Long, onBack: () -> Unit) {
    var isGenerating by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Generate Report") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (!isGenerating) {
                Icon(Icons.Filled.Summarize, null, tint = SuccessGreen, modifier = Modifier.size(80.dp))
                Spacer(modifier = Modifier.height(24.dp))
                Text("Ready to generate progress report for Patient #$patientId", textAlign = TextAlign.Center, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(32.dp))
                PrimaryButton(text = "Generate PDF Report", onClick = { isGenerating = true }, modifier = Modifier.fillMaxWidth())
            } else {
                CircularProgressIndicator(color = SuccessGreen)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Generating report...", fontWeight = FontWeight.Bold)
                
                LaunchedEffect(Unit) {
                    kotlinx.coroutines.delay(2000)
                    onBack()
                }
            }
        }
    }
}

@Composable fun PerformanceComparisonScreen(onBack: () -> Unit) { PlaceholderScreen("Comparison", onBack) }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlaceholderScreen(title: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text("Screen coming soon...")
        }
    }
}
