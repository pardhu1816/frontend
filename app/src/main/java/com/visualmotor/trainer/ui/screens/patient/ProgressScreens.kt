package com.visualmotor.trainer.ui.screens.patient

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.visualmotor.trainer.data.model.ExerciseType
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*

/**
 * Daily progress analytics screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyProgressScreen(
    onNavigateToWeekly: () -> Unit,
    onNavigateToAccuracyTrend: () -> Unit,
    onNavigateToReactionTrend: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Progress", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundPrimary)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Today's summary card
            item {
                GradientCard(
                    gradientColors = listOf(SuccessGreen, SuccessGreenDark)
                ) {
                    Column {
                        Text(
                            text = "Today's Performance",
                            style = MaterialTheme.typography.titleMedium,
                            color = White
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                                Text("3", style = MaterialTheme.typography.headlineLarge, color = White, fontWeight = FontWeight.Bold)
                                Text("Sessions", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                            }
                            Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                                Text("82%", style = MaterialTheme.typography.headlineLarge, color = White, fontWeight = FontWeight.Bold)
                                Text("Accuracy", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                            }
                            Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                                Text("15", style = MaterialTheme.typography.headlineLarge, color = White, fontWeight = FontWeight.Bold)
                                Text("Minutes", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                            }
                        }
                    }
                }
            }
            
            // Quick actions
            item {
                Text(
                    text = "Analytics",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnalyticsCard(
                        title = "Weekly",
                        icon = Icons.Filled.CalendarMonth,
                        color = PrimaryBlue,
                        onClick = onNavigateToWeekly,
                        modifier = Modifier.weight(1f)
                    )
                    AnalyticsCard(
                        title = "Accuracy",
                        icon = Icons.Filled.ShowChart,
                        color = SuccessGreen,
                        onClick = onNavigateToAccuracyTrend,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnalyticsCard(
                        title = "Reaction",
                        icon = Icons.Filled.Speed,
                        color = AccentOrange,
                        onClick = onNavigateToReactionTrend,
                        modifier = Modifier.weight(1f)
                    )
                    AnalyticsCard(
                        title = "History",
                        icon = Icons.Filled.History,
                        color = ExercisePurple,
                        onClick = onNavigateToHistory,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // Recent sessions
            item {
                Text(
                    text = "Recent Sessions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            // Demo sessions
            items(3) { index ->
                SessionHistoryCard(
                    exerciseName = listOf("Reaction Speed", "Color Matching", "Shape ID")[index],
                    accuracy = listOf(85f, 72f, 90f)[index],
                    duration = listOf("5 min", "4 min", "6 min")[index],
                    timeAgo = listOf("2 hours ago", "5 hours ago", "Yesterday")[index]
                )
            }
        }
    }
}

@Composable
private fun AnalyticsCard(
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
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun SessionHistoryCard(
    exerciseName: String,
    accuracy: Float,
    duration: String,
    timeAgo: String
) {
    AppCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = exerciseName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "$duration • $timeAgo",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            
            Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                Text(
                    text = "${accuracy.toInt()}%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (accuracy >= 80) SuccessGreen else if (accuracy >= 60) AccentOrange else AlertRed
                )
                Text(
                    text = "Accuracy",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}

/**
 * Weekly progress screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklyProgressScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weekly Progress") },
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
            // Weekly summary with chart placeholder
            AppCard {
                Column {
                    Text(
                        text = "This Week",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Chart placeholder
                    androidx.compose.foundation.Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) {
                        // Simple bar chart representation
                        val days = listOf(0.6f, 0.8f, 0.5f, 0.9f, 0.7f, 0.85f, 0f)
                        val barWidth = size.width / 14
                        val maxHeight = size.height * 0.8f
                        
                        days.forEachIndexed { index, value ->
                            val x = index * (size.width / 7) + barWidth / 2
                            val height = maxHeight * value
                            drawRect(
                                color = if (value > 0) androidx.compose.ui.graphics.Color(0xFF2196F3) 
                                       else androidx.compose.ui.graphics.Color(0xFFE0E0E0),
                                topLeft = androidx.compose.ui.geometry.Offset(x, size.height - height),
                                size = androidx.compose.ui.geometry.Size(barWidth, height)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEach {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Week stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Total Sessions",
                    value = "18",
                    icon = Icons.Filled.FitnessCenter,
                    iconColor = PrimaryBlue,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Avg Accuracy",
                    value = "76%",
                    icon = Icons.Filled.GpsFixed,
                    iconColor = SuccessGreen,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccuracyTrendScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Accuracy Trend") },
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
            AppCard {
                Column {
                    Text("Accuracy Over Time", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Line chart placeholder
                    androidx.compose.foundation.Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) {
                        val points = listOf(0.65f, 0.70f, 0.68f, 0.75f, 0.72f, 0.80f, 0.78f)
                        val path = androidx.compose.ui.graphics.Path()
                        
                        points.forEachIndexed { index, value ->
                            val x = index * (size.width / (points.size - 1))
                            val y = size.height - (value * size.height)
                            if (index == 0) path.moveTo(x, y)
                            else path.lineTo(x, y)
                        }
                        
                        drawPath(
                            path = path,
                            color = androidx.compose.ui.graphics.Color(0xFF4CAF50),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Your accuracy has improved by 12% this month!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SuccessGreen
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReactionTimeTrendScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reaction Time Trend") },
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
            AppCard {
                Column {
                    Text("Reaction Time (ms)", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Chart placeholder - lower is better for reaction time
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Average: 385ms",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Best", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            Text("245ms", style = MaterialTheme.typography.titleMedium, color = SuccessGreen)
                        }
                        Column {
                            Text("Average", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            Text("385ms", style = MaterialTheme.typography.titleMedium, color = PrimaryBlue)
                        }
                        Column {
                            Text("Improvement", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            Text("-15%", style = MaterialTheme.typography.titleMedium, color = SuccessGreen)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseHistoryScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exercise History") },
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(10) { index ->
                SessionHistoryCard(
                    exerciseName = ExerciseType.values()[index % ExerciseType.values().size].displayName,
                    accuracy = (60..95).random().toFloat(),
                    duration = "${(3..8).random()} min",
                    timeAgo = if (index == 0) "Today" else if (index == 1) "Yesterday" else "${index} days ago"
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamificationScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Achievements") },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Current streak
                GradientCard(
                    gradientColors = listOf(AccentOrange, AccentOrangeDark)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "7 Day Streak!",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = White
                            )
                            Text(
                                text = "Keep it up! You're on fire! 🔥",
                                style = MaterialTheme.typography.bodyMedium,
                                color = White.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }
            
            item {
                Text(
                    text = "Earned Badges",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BadgeItem(name = "First Steps", description = "Complete first session", isEarned = true)
                    BadgeItem(name = "Week Warrior", description = "7 day streak", isEarned = true)
                    BadgeItem(name = "Precision", description = "80% accuracy", isEarned = true)
                    BadgeItem(name = "Speed Demon", description = "Fast reactions", isEarned = false)
                }
            }
            
            item {
                Text(
                    text = "Upcoming Badges",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BadgeItem(name = "Monthly Master", description = "30 day streak", isEarned = false)
                    BadgeItem(name = "Accuracy Ace", description = "95% accuracy", isEarned = false)
                    BadgeItem(name = "All-Rounder", description = "All exercises", isEarned = false)
                    BadgeItem(name = "Dedicated", description = "50 sessions", isEarned = false)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MissedSessionRecoveryScreen(
    onStartRecovery: (ExerciseType) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catch Up") },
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
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            Icon(
                imageVector = Icons.Filled.Refresh,
                contentDescription = null,
                tint = AccentOrange,
                modifier = Modifier.size(64.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "You missed 2 training days. Let's get back on track!",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            PrimaryButton(
                text = "Start Recovery Session",
                onClick = { onStartRecovery(ExerciseType.REACTION_SPEED) }
            )
        }
    }
}
