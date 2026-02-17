package com.visualmotor.trainer.ui.screens.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*
import com.visualmotor.trainer.ui.viewmodel.ProfileViewModel
import com.visualmotor.trainer.VisualMotorTrainerApp
import com.visualmotor.trainer.ui.viewmodel.ViewModelFactory

/**
 * Main patient dashboard screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientDashboardScreen(
    onNavigateToExercise: (ExerciseType) -> Unit,
    onNavigateToTrainingCategories: () -> Unit,
    onNavigateToProgress: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToGamification: () -> Unit,
    profileViewModel: ProfileViewModel = run {
        val app = VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    val profileState by profileViewModel.state.collectAsState()
    
    // Use user's full name if available, otherwise "John" as fallback
    val userName = profileState.user?.fullName ?: "John"
    
    // Demo data - in real app would come from ViewModel or ProfileState
    val streakDays = profileState.patientProfile?.streakDays ?: 7
    val totalSessions = profileState.patientProfile?.totalSessions ?: 42
    val averageAccuracy = profileState.patientProfile?.averageAccuracy ?: 0.78f
    val currentDifficulty = profileState.patientProfile?.currentDifficultyLevel ?: 5
    
    val todayRecommendation = AIRecommendation(
        id = 1,
        patientId = 1,
        exerciseType = ExerciseType.REACTION_SPEED,
        recommendedDifficulty = currentDifficulty,
        estimatedDurationMinutes = 5,
        reason = "Your reaction time has been improving! Let's challenge you further.",
        priority = RecommendationPriority.HIGH
    )
    
    var selectedNavItem by remember { mutableIntStateOf(0) }
    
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
                            text = userName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Notifications */ }) {
                        Badge(
                            containerColor = AlertRed
                        ) {
                            Icon(Icons.Outlined.Notifications, "Notifications")
                        }
                    }
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Outlined.Settings, "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundPrimary)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = White
            ) {
                NavigationBarItem(
                    selected = selectedNavItem == 0,
                    onClick = { selectedNavItem = 0 },
                    icon = { Icon(if (selectedNavItem == 0) Icons.Filled.Home else Icons.Outlined.Home, null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedNavItem == 1,
                    onClick = { 
                        selectedNavItem = 1
                        onNavigateToTrainingCategories()
                    },
                    icon = { Icon(if (selectedNavItem == 1) Icons.Filled.FitnessCenter else Icons.Outlined.FitnessCenter, null) },
                    label = { Text("Training") }
                )
                NavigationBarItem(
                    selected = selectedNavItem == 2,
                    onClick = { 
                        selectedNavItem = 2
                        onNavigateToProgress()
                    },
                    icon = { Icon(if (selectedNavItem == 2) Icons.Filled.Insights else Icons.Outlined.Insights, null) },
                    label = { Text("Progress") }
                )
                NavigationBarItem(
                    selected = selectedNavItem == 3,
                    onClick = {
                        selectedNavItem = 3
                        onNavigateToSettings()
                    },
                    icon = { Icon(if (selectedNavItem == 3) Icons.Filled.Settings else Icons.Outlined.Settings, null) },
                    label = { Text("Settings") }
                )
            }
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
            // Streak indicator
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StreakIndicator(streakDays = streakDays)
                    
                    TextButton(onClick = onNavigateToGamification) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = AccentYellow,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Badges", color = AccentOrange)
                    }
                }
            }
            
            // AI Recommendation Card
            item {
                GradientCard(
                    gradientColors = listOf(PrimaryBlue, PrimaryBlueDark),
                    onClick = { onNavigateToExercise(todayRecommendation.exerciseType) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = AccentYellow,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "AI Recommendation",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = White.copy(alpha = 0.8f)
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Text(
                                text = todayRecommendation.exerciseType.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = White
                            )
                            
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            Text(
                                text = todayRecommendation.reason,
                                style = MaterialTheme.typography.bodySmall,
                                color = White.copy(alpha = 0.8f)
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Timer,
                                    contentDescription = null,
                                    tint = White.copy(alpha = 0.8f),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${todayRecommendation.estimatedDurationMinutes} min",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = White.copy(alpha = 0.8f)
                                )
                                
                                Spacer(modifier = Modifier.width(16.dp))
                                
                                Icon(
                                    imageVector = Icons.Filled.Speed,
                                    contentDescription = null,
                                    tint = White.copy(alpha = 0.8f),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Level ${todayRecommendation.recommendedDifficulty}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = White.copy(alpha = 0.8f)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(White.copy(alpha = 0.2f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Start",
                                tint = White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }
            
            // Stats row - FIXED ALIGNMENT
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min), // Forces all children to have same height
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Sessions",
                        value = totalSessions.toString(),
                        icon = Icons.Filled.FitnessCenter,
                        iconColor = PrimaryBlue,
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                    StatCard(
                        title = "Accuracy",
                        value = "${(averageAccuracy * 100).toInt()}%",
                        icon = Icons.Filled.GpsFixed,
                        iconColor = SuccessGreen,
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                    StatCard(
                        title = "Level",
                        value = currentDifficulty.toString(),
                        icon = Icons.AutoMirrored.Filled.TrendingUp,
                        iconColor = AccentOrange,
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
            }
            
            // Quick training section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Quick Training",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextButton(onClick = onNavigateToTrainingCategories) {
                        Text("See All")
                        Icon(
                            imageVector = Icons.Filled.ChevronRight,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            
            // Exercise categories
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(ExerciseType.entries.take(4)) { exerciseType ->
                        QuickExerciseCard(
                            exerciseType = exerciseType,
                            onClick = { onNavigateToExercise(exerciseType) }
                        )
                    }
                }
            }
            
            // Today's Progress
            item {
                Text(
                    text = "Today's Progress",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            item {
                AppCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressWithPercentage(
                            progress = 0.6f,
                            size = 80.dp,
                            progressColor = SuccessGreen
                        )
                        
                        Spacer(modifier = Modifier.width(20.dp))
                        
                        Column {
                            Text(
                                text = "3 of 5 exercises",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Keep going! You're doing great.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            LinearProgressIndicator(
                                progress = { 0.6f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp),
                                color = SuccessGreen,
                                trackColor = Gray200,
                            )
                        }
                    }
                }
            }
            
            // Spacer at bottom
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun QuickExerciseCard(
    exerciseType: ExerciseType,
    onClick: () -> Unit
) {
    val color = when (exerciseType) {
        ExerciseType.REACTION_SPEED -> ExerciseRed
        ExerciseType.COLOR_MATCHING -> ExercisePurple
        ExerciseType.SHAPE_IDENTIFICATION -> ExerciseBlue
        ExerciseType.OBJECT_TRACKING -> ExerciseGreen
        ExerciseType.MEMORY_SEQUENCE -> ExerciseOrange
        ExerciseType.VISUAL_SCANNING -> ExerciseTeal
        ExerciseType.HAND_EYE_COORDINATION -> ExerciseOrange
        ExerciseType.CAMERA_EXERCISE -> ExerciseTeal
    }
    
    val icon = when (exerciseType) {
        ExerciseType.REACTION_SPEED -> Icons.Filled.Speed
        ExerciseType.COLOR_MATCHING -> Icons.Filled.Palette
        ExerciseType.SHAPE_IDENTIFICATION -> Icons.Filled.Category
        ExerciseType.OBJECT_TRACKING -> Icons.Filled.GpsFixed
        ExerciseType.MEMORY_SEQUENCE -> Icons.Filled.Psychology
        ExerciseType.VISUAL_SCANNING -> Icons.Filled.Search
        ExerciseType.HAND_EYE_COORDINATION -> Icons.Filled.TouchApp
        ExerciseType.CAMERA_EXERCISE -> Icons.Filled.CameraAlt
    }
    
    Card(
        onClick = onClick,
        modifier = Modifier.width(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = exerciseType.displayName,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                maxLines = 2
            )
        }
    }
}
