@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.visualmotor.trainer.ui.screens.exercise

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.visualmotor.trainer.data.model.ExerciseType
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*
import com.visualmotor.trainer.ui.viewmodel.ExerciseSessionViewModel
import com.visualmotor.trainer.ui.viewmodel.ViewModelFactory

/**
 * Screen showing all exercise categories in a grid layout.
 */
@Composable
fun TrainingCategoriesScreen(
    onExerciseSelected: (ExerciseType) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val categories = ExerciseType.entries.filter {
        it.displayName.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Exercise Categories",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBackIosNew, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundPrimary)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundSecondary)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Select a specialized training modality to begin your rehabilitation or performance session.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                placeholder = { Text("Search training types...", color = TextSecondary) },
                leadingIcon = { Icon(Icons.Filled.Search, null, tint = TextSecondary) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    focusedBorderColor = PrimaryBlue,
                    unfocusedBorderColor = Gray300
                ),
                singleLine = true
            )

            // Grid of categories
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(categories) { category ->
                    CategoryCard(
                        category = category,
                        onClick = { onExerciseSelected(category) }
                    )
                }
            }

            // Daily Goal Card
            Spacer(modifier = Modifier.height(16.dp))
            DailyGoalCard()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CategoryCard(
    category: ExerciseType,
    onClick: () -> Unit
) {
    val (color, icon) = getExerciseColorAndIcon(category)
    val subtitle = getExerciseSubtitle(category)
    // Demo progress
    val progress = remember { (2..8).random() * 0.1f }
    val status = if (progress > 0.7f) "Mastered" else if (progress < 0.2f) "New Session" else "${(progress * 100).toInt()}% Complete"

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = category.displayName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = color,
                trackColor = Gray200
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = status,
                style = MaterialTheme.typography.labelSmall,
                color = if (status == "Mastered") SuccessGreen else color,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun DailyGoalCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Daily Goal",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
                Surface(
                    color = White.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "2 / 5 Exercises",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                LinearProgressIndicator(
                    progress = { 0.4f },
                    modifier = Modifier.weight(1f).height(8.dp).clip(CircleShape),
                    color = White,
                    trackColor = White.copy(alpha = 0.2f)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("40%", color = White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "\"Consistent practice is key to neuroplasticity. Keep going!\"",
                style = MaterialTheme.typography.bodySmall,
                color = White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private fun getExerciseSubtitle(type: ExerciseType): String {
    return when (type) {
        ExerciseType.COLOR_MATCHING -> "VISUAL DISCRIMINATION"
        ExerciseType.SHAPE_IDENTIFICATION -> "SPATIAL AWARENESS"
        ExerciseType.OBJECT_TRACKING -> "SMOOTH PURSUIT"
        ExerciseType.REACTION_SPEED -> "MOTOR RESPONSE"
        ExerciseType.MEMORY_SEQUENCE -> "COGNITIVE LOAD"
        ExerciseType.VISUAL_SCANNING -> "SACCADIC EYE"
        else -> "MOTOR TRAINING"
    }
}

/**
 * Exercise detail screen showing instructions and start options.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailScreen(
    exerciseType: ExerciseType,
    onStartExercise: (difficulty: Int) -> Unit,
    onBack: () -> Unit
) {
    var selectedDifficulty by remember { mutableIntStateOf(3) }
    
    val (color, icon) = getExerciseColorAndIcon(exerciseType)
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(exerciseType.displayName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BackgroundPrimary)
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
            // Exercise icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color.copy(alpha = 0.15f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(56.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = exerciseType.displayName,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = exerciseType.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Instructions card
            AppCard {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "How to Play",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Text(
                        text = getInstructions(exerciseType),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Difficulty selector
            Text(
                text = "Select Difficulty",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.align(Alignment.Start)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { level ->
                    DifficultyChip(
                        level = level,
                        isSelected = selectedDifficulty == level,
                        onClick = { selectedDifficulty = level },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = getDifficultyDescription(selectedDifficulty),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Estimated time
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Timer,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Estimated time: ${2 + selectedDifficulty} minutes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            PrimaryButton(
                text = "Start Exercise",
                onClick = {
                    if (exerciseType == ExerciseType.SHAPE_IDENTIFICATION) {
                        onStartExercise(selectedDifficulty)
                    } else {
                        onStartExercise(selectedDifficulty)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun DifficultyChip(
    level: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = when (level) {
        1 -> SuccessGreen
        2 -> SuccessGreen
        3 -> AccentYellow
        4 -> AccentOrange
        5 -> AlertRed
        else -> Gray500
    }
    
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) color else White
        ),
        border = if (!isSelected) CardDefaults.outlinedCardBorder() else null
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = level.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) White else color
            )
        }
    }
}

private fun getInstructions(type: ExerciseType): String {
    return when (type) {
        ExerciseType.REACTION_SPEED -> 
            "Tap the colored circles as quickly as they appear on screen. The faster you tap, the higher your score!"
        ExerciseType.COLOR_MATCHING -> 
            "A color will be shown at the top. Tap the matching color from the options below as quickly as possible."
        ExerciseType.SHAPE_IDENTIFICATION -> 
            "Identify and tap the correct shape from the options shown. Focus on accuracy and speed."
        ExerciseType.OBJECT_TRACKING -> 
            "Follow the moving object with your finger. Keep your finger on the target as it moves across the screen."
        ExerciseType.HAND_EYE_COORDINATION -> 
            "Drag the object to the highlighted target area. Precision and speed both matter!"
        ExerciseType.CAMERA_EXERCISE -> 
            "Use your device's camera to track your hand movements. Follow the on-screen prompts."
        ExerciseType.MEMORY_SEQUENCE -> 
            "Watch the sequence of items carefully and repeat it in the correct order."
        ExerciseType.VISUAL_SCANNING -> 
            "Find the target item among a group of similar looking distractors as quickly as possible."
    }
}

private fun getDifficultyDescription(level: Int): String {
    return when (level) {
        1 -> "Beginner - Slow targets, more time"
        2 -> "Easy - Gentle pace"
        3 -> "Medium - Balanced challenge"
        4 -> "Hard - Fast targets, less time"
        5 -> "Expert - Maximum challenge"
        else -> ""
    }
}

private fun getExerciseColorAndIcon(type: ExerciseType): Pair<Color, androidx.compose.ui.graphics.vector.ImageVector> {
    return when (type) {
        ExerciseType.REACTION_SPEED -> ExerciseRed to Icons.Filled.Speed
        ExerciseType.COLOR_MATCHING -> ExercisePurple to Icons.Filled.Palette
        ExerciseType.SHAPE_IDENTIFICATION -> ExerciseBlue to Icons.Filled.Category
        ExerciseType.OBJECT_TRACKING -> ExerciseGreen to Icons.Filled.GpsFixed
        ExerciseType.HAND_EYE_COORDINATION -> ExerciseOrange to Icons.Filled.TouchApp
        ExerciseType.CAMERA_EXERCISE -> ExerciseTeal to Icons.Filled.CameraAlt
        ExerciseType.MEMORY_SEQUENCE -> ExerciseYellow to Icons.Filled.Psychology
        ExerciseType.VISUAL_SCANNING -> ExercisePink to Icons.Filled.Search
    }
}

/**
 * Active exercise session screen.
 */
@Composable
fun ExerciseSessionScreen(
    exerciseType: ExerciseType,
    difficulty: Int,
    onSessionComplete: (Long) -> Unit,
    onPause: (Long) -> Unit,
    onExit: () -> Unit,
    viewModel: com.visualmotor.trainer.ui.viewmodel.ExerciseSessionViewModel = run {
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
    
    // Initialize session
    LaunchedEffect(exerciseType, difficulty) {
        viewModel.initSession(exerciseType, difficulty)
    }
    
    var countdown by remember { mutableIntStateOf(3) }
    var started by remember { mutableStateOf(false) }
    
    // Countdown before start
    LaunchedEffect(Unit) {
        while (countdown > 0) {
            kotlinx.coroutines.delay(1000)
            countdown--
        }
        started = true
        viewModel.startSession()
    }
    
    // Handle session completion
    LaunchedEffect(state.sessionState) {
        if (state.sessionState == com.visualmotor.trainer.data.model.SessionState.COMPLETED) {
            onSessionComplete(state.sessionId)
        }
    }
    
    val (exerciseColor, _) = getExerciseColorAndIcon(exerciseType)
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
    ) {
        // Countdown overlay
        androidx.compose.animation.AnimatedVisibility(
            visible = !started,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(PrimaryBlueDark.copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (countdown > 0) countdown.toString() else "GO!",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Get Ready!",
                        style = MaterialTheme.typography.titleLarge,
                        color = White.copy(alpha = 0.8f)
                    )
                }
            }
        }
        
        // Main game area
        if (started) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top bar with stats
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(exerciseColor)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { 
                            viewModel.pauseSession()
                            onPause(state.sessionId) 
                        },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Pause, 
                            contentDescription = "Pause", 
                            tint = White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    
                    Text(
                        text = formatTime(state.timeElapsedSeconds),
                        style = MaterialTheme.typography.titleMedium,
                        color = White,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Text(
                        text = "Score: ${state.score}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )
                }
                
                // Game area
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .padding(16.dp)
                ) {
                    // Target
                    androidx.compose.animation.AnimatedVisibility(
                        visible = state.targetVisible,
                        enter = scaleIn() + fadeIn(),
                        exit = scaleOut() + fadeOut(),
                        modifier = Modifier
                            .offset(
                                x = (state.targetPosition.first * 260).dp,
                                y = (state.targetPosition.second * 360).dp
                            )
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp) // Minimized target size
                                .clip(CircleShape)
                                .background(state.targetColor?.let { Color(it.hexColor) } ?: Color.Blue)
                                .clickable {
                                    viewModel.onTargetTapped()
                                }
                        )
                    }
                    
                    // Feedback
                    androidx.compose.animation.AnimatedVisibility(
                        visible = state.showFeedback,
                        enter = scaleIn() + fadeIn(),
                        exit = fadeOut(),
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Icon(
                            imageVector = if (state.feedbackCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                            contentDescription = null,
                            tint = if (state.feedbackCorrect) SuccessGreen else AlertRed,
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }
                
                // Bottom Round Indicator
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Round ${state.currentRound}/${state.totalRounds}",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                
                // Progress bar
                LinearProgressIndicator(
                    progress = if (state.totalRounds > 0) state.currentRound.toFloat() / state.totalRounds else 0f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = exerciseColor,
                    trackColor = exerciseColor.copy(alpha = 0.2f)
                )
            }
        }
    }
}

private fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format(java.util.Locale.ROOT, "%02d:%02d", mins, secs)
}

/**
 * Session paused screen.
 */
@Composable
fun SessionPausedScreen(
    sessionId: Long,
    onResume: () -> Unit,
    onEnd: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBlueDark.copy(alpha = 0.95f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Pause,
                contentDescription = null,
                tint = White,
                modifier = Modifier.size(64.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Paused",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = White
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Take a breath. Resume when you're ready.",
                style = MaterialTheme.typography.bodyLarge,
                color = White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Button(
                onClick = onResume,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
            ) {
                Icon(Icons.Filled.PlayArrow, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Resume", style = MaterialTheme.typography.titleMedium)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            OutlinedButton(
                onClick = onEnd,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = White)
            ) {
                Icon(Icons.Filled.Stop, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("End Session")
            }
        }
    }
}

/**
 * Session summary screen shown after completing an exercise.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SessionSummaryScreen(
    sessionId: Long,
    onViewFeedback: () -> Unit,
    onContinueTraining: () -> Unit,
    onGoHome: () -> Unit
) {
    // Demo data
    val score = 850
    val accuracy = 0.82f
    val avgReactionTime = 385L
    val correctAttempts = 12
    val totalAttempts = 15
    
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            // Success icon
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(SuccessGreen.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    tint = SuccessGreen,
                    modifier = Modifier.size(56.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Great Job!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "You've completed the session",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Score card
            GradientCard(
                gradientColors = listOf(PrimaryBlue, PrimaryBlueDark)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = score.toString(),
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                        Text("Score", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                    }
                    
                    HorizontalDivider(
                        modifier = Modifier
                            .width(1.dp)
                            .height(60.dp),
                        color = White.copy(alpha = 0.3f)
                    )
                    
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${(accuracy * 100).toInt()}%",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                        Text("Accuracy", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Detailed stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Reaction",
                    value = "${avgReactionTime}ms",
                    icon = Icons.Filled.Speed,
                    iconColor = AccentOrange,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Correct",
                    value = "$correctAttempts/$totalAttempts",
                    icon = Icons.Filled.Check,
                    iconColor = SuccessGreen,
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // AI Feedback button
            OutlinedButton(
                onClick = onViewFeedback,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.AutoAwesome, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("View AI Feedback")
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            PrimaryButton(
                text = "Continue Training",
                onClick = onContinueTraining,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            TextButton(onClick = onGoHome) {
                Text("Back to Home")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * AI Feedback screen with detailed analysis.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIFeedbackScreen(
    sessionId: Long,
    onDismiss: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Feedback") },
                navigationIcon = {
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, "Close")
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
            // Rating
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = AccentYellow,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Performance Rating: Good",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Feedback message
            AppCard {
                Text(
                    text = "You showed excellent focus during the session! Your reaction times are improving, and you maintained consistent accuracy throughout. Keep up the great work!",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Strengths
            Text(
                text = "Strengths",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            FeedbackItem(
                icon = Icons.Filled.CheckCircle,
                color = SuccessGreen,
                text = "Consistent accuracy above 80%"
            )
            FeedbackItem(
                icon = Icons.Filled.CheckCircle,
                color = SuccessGreen,
                text = "Quick reaction times in later rounds"
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Areas to improve
            Text(
                text = "Areas to Improve",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            FeedbackItem(
                icon = Icons.Filled.TipsAndUpdates,
                color = AccentOrange,
                text = "Try to maintain focus during the first few rounds"
            )
            FeedbackItem(
                icon = Icons.Filled.TipsAndUpdates,
                color = AccentOrange,
                text = "Practice peripheral vision exercises"
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Recommendation
            GradientCard(
                gradientColors = listOf(PrimaryBlue, PrimaryBlueDark)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Recommend,
                            contentDescription = null,
                            tint = AccentYellow,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Next Recommendation",
                            style = MaterialTheme.typography.titleSmall,
                            color = White
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Try Color Matching at Level 4 to challenge your visual processing even more!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = White.copy(alpha = 0.9f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            PrimaryButton(
                text = "Got It",
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FeedbackItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    text: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
