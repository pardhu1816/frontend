package com.visualmotor.trainer.ui.screens.exercise

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.visualmotor.trainer.ui.components.AppCard
import com.visualmotor.trainer.ui.theme.*
import kotlinx.coroutines.delay

enum class ShapeType {
    CIRCLE, SQUARE, TRIANGLE, STAR
}

enum class TargetStatus {
    EMPTY, CORRECT, WRONG
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShapeMatchingScreen(
    onBack: () -> Unit,
    onNextLevel: () -> Unit,
    onPause: () -> Unit,
    onRestart: () -> Unit
) {
    // Game State
    var currentLevel by remember { mutableIntStateOf(1) }
    var score by remember { mutableIntStateOf(0) }
    var progress by remember { mutableFloatStateOf(0.0f) }
    var isPaused by remember { mutableStateOf(false) }
    var showLevelUpDialog by remember { mutableStateOf(false) }
    var isAIActive by remember { mutableStateOf(true) }
    
    // Dynamic Difficulty Settings
    val baseTime = 30
    val levelTime = (baseTime - (currentLevel - 1) * 3).coerceAtLeast(10)
    var timeLeft by remember { mutableIntStateOf(levelTime) }
    
    // AI Monitoring Animation
    val infiniteTransition = rememberInfiniteTransition(label = "AI Pulse")
    val aiPulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Pulse"
    )

    // Game logic for shuffling
    val shapeTypes = remember<List<ShapeType>> { listOf(ShapeType.CIRCLE, ShapeType.SQUARE, ShapeType.TRIANGLE, ShapeType.STAR) }
    val targets = remember { mutableStateListOf<Pair<ShapeType, TargetStatus>>() }
    var selectedShape by remember { mutableStateOf<ShapeType?>(null) }
    
    fun shuffleBoard() {
        targets.clear()
        // Randomize the order of targets to make it harder
        val shuffled = shapeTypes.shuffled()
        shuffled.forEach { targets.add(it to TargetStatus.EMPTY) }
        selectedShape = null
    }

    // Initialize board
    LaunchedEffect(Unit) {
        shuffleBoard()
    }

    // Timer Effect
    LaunchedEffect(key1 = timeLeft, key2 = isPaused) {
        if (timeLeft > 0 && !isPaused) {
            delay(1000L)
            timeLeft--
        } else if (timeLeft == 0 && !isPaused) {
            // Game Over logic could go here
        }
    }

    // Auto Level Up Dialog Trigger
    LaunchedEffect(progress) {
        if (progress >= 1f) {
            showLevelUpDialog = true
        }
    }
    
    fun startNextLevel() {
        currentLevel++
        progress = 0.0f
        timeLeft = (baseTime - (currentLevel - 1) * 3).coerceAtLeast(10)
        shuffleBoard()
        showLevelUpDialog = false
        onNextLevel()
    }

    if (showLevelUpDialog) {
        Dialog(onDismissRequest = { }) {
            Card(
                modifier = Modifier.padding(16.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Stars, null, tint = AccentYellow, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Level Complete!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Ready for Level ${currentLevel + 1}?", style = MaterialTheme.typography.bodyLarge)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {
                            startNextLevel()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Level ${currentLevel + 1}")
                    }
                }
            }
        }
    }

    if (isPaused) {
        Dialog(onDismissRequest = { isPaused = false }) {
            Card(
                modifier = Modifier.padding(16.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.PauseCircle, null, tint = PrimaryBlue, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Session Paused", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { isPaused = false },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Resume Training")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                        Text("Quit Exercise", color = AlertRed)
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "Shape Matching",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(if(isAIActive) PrimaryBlue else Gray400, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                if(isAIActive) "AI MONITORING ACTIVE" else "AI MONITORING DISABLED",
                                style = MaterialTheme.typography.labelSmall,
                                color = if(isAIActive) PrimaryBlue else Gray400,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { isAIActive = !isAIActive }) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = if(isAIActive) PrimaryBlue.copy(alpha = 0.1f) else (Gray200 as Color), 
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.AutoAwesome, 
                                null, 
                                tint = if(isAIActive) PrimaryBlue else Gray500, 
                                modifier = Modifier
                                    .size(20.dp)
                                    .then(if(isAIActive) Modifier.graphicsLayer(scaleX = aiPulseScale, scaleY = aiPulseScale) else Modifier)
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Current Exercise Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "CURRENT EXERCISE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Gray500,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Level $currentLevel: Hard Mode",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Timer circular indicator
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { timeLeft.toFloat() / levelTime },
                        modifier = Modifier.size(48.dp),
                        color = if (timeLeft < 5) AlertRed else AccentYellow,
                        strokeWidth = 4.dp,
                        trackColor = Gray200,
                    )
                    Text("${timeLeft}s", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress Bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = PrimaryBlue,
                trackColor = Gray200
            )

            Spacer(modifier = Modifier.height(64.dp))

            // Source Shapes (Fixed order)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                shapeTypes.forEach { type ->
                    val color = when(type) {
                        ShapeType.CIRCLE -> PrimaryBlue
                        ShapeType.SQUARE -> Color(0xFFFF8A00)
                        ShapeType.TRIANGLE -> Color(0xFFEBC112)
                        ShapeType.STAR -> Color(0xFFE54343)
                    }
                    SourceShapeItem(
                        shapeType = type, 
                        color = color,
                        isSelected = selectedShape == type,
                        onClick = { if (!isPaused) selectedShape = type }
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Randomized Targets
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                targets.forEachIndexed { index, (type, status) ->
                    ShapeTarget(
                        shapeType = type, 
                        status = status,
                        onClick = {
                            if (!isPaused && selectedShape != null && status == TargetStatus.EMPTY) {
                                if (selectedShape == type) {
                                    targets[index] = type to TargetStatus.CORRECT
                                    score += (10 * currentLevel)
                                    progress += 0.25f
                                    if (progress >= 1f) progress = 1f
                                } else {
                                    targets[index] = type to TargetStatus.WRONG
                                    score = (score - 5).coerceAtLeast(0)
                                }
                                selectedShape = null
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // AI Monitoring Status Card
            AppCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if(isAIActive) Color(0xFFF0F7FF) else Color(0xFFF5F5F5)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                color = if(isAIActive) PrimaryBlue.copy(alpha = 0.1f) else (Gray300 as Color), 
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if(isAIActive) Icons.Filled.AutoAwesome else Icons.Filled.CloudOff, 
                            null, 
                            tint = if(isAIActive) PrimaryBlue else Gray600
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            if(isAIActive) "AI BIOMETRIC FEEDBACK" else "MONITORING OFF",
                            style = MaterialTheme.typography.labelSmall,
                            color = if(isAIActive) PrimaryBlue else Gray600,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if(isAIActive) buildAnnotatedString {
                                append("Current Score: ")
                                withStyle(style = SpanStyle(color = PrimaryBlue, fontWeight = FontWeight.Bold)) {
                                    append("$score")
                                }
                                append("\nAI is analyzing your reaction speed and precision.")
                            } else buildAnnotatedString { append("Biometric tracking is disabled. Enable to track progress.") },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Control Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        isPaused = true
                        onPause()
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF8A00)),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFFF8A00))
                ) {
                    Text("Pause", fontWeight = FontWeight.Bold)
                }
                
                OutlinedButton(
                    onClick = {
                        timeLeft = (baseTime - (currentLevel - 1) * 3).coerceAtLeast(10)
                        score = 0
                        progress = 0.0f
                        isPaused = false
                        shuffleBoard()
                        onRestart()
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFE54343)),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFE54343))
                ) {
                    Text("Restart", fontWeight = FontWeight.Bold)
                }
                
                Button(
                    onClick = {
                        startNextLevel()
                    },
                    modifier = Modifier.weight(1.5f),
                    shape = RoundedCornerShape(12.dp),
                    enabled = progress >= 1f,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Next Level", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, null, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun SourceShapeItem(
    shapeType: ShapeType, 
    color: Color, 
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(64.dp)
            .border(
                width = if (isSelected) 3.dp else 0.dp,
                color = if (isSelected) color else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(if (isSelected) 4.dp else 0.dp)
            .background(color, RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        ShapeGraphics(shapeType, color, isSource = true)
    }
}

@Composable
fun ShapeGraphics(shapeType: ShapeType, color: Color, isSource: Boolean) {
    val contentColor = if (isSource) Color.White else color
    when (shapeType) {
        ShapeType.CIRCLE -> {
            Box(modifier = Modifier.size(40.dp).background(contentColor, CircleShape), contentAlignment = Alignment.Center) {
                Box(modifier = Modifier.size(16.dp).background(if (isSource) color else Color.White, CircleShape))
            }
        }
        ShapeType.SQUARE -> {
            Box(modifier = Modifier.size(28.dp).background(contentColor, RoundedCornerShape(2.dp)), contentAlignment = Alignment.Center) {
                Box(modifier = Modifier.size(12.dp).background(if (isSource) color else Color.White, RoundedCornerShape(1.dp)))
            }
        }
        ShapeType.TRIANGLE -> {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val path = Path().apply {
                    moveTo(size.width / 2, 0f)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(path, contentColor)
            }
        }
        ShapeType.STAR -> {
            Icon(Icons.Filled.Star, null, tint = contentColor, modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
fun ShapeTarget(
    shapeType: ShapeType, 
    status: TargetStatus,
    onClick: () -> Unit
) {
    val borderColor = when (status) {
        TargetStatus.EMPTY -> Gray300
        TargetStatus.CORRECT -> SuccessGreen
        TargetStatus.WRONG -> AlertRed
    }
    
    Box(contentAlignment = Alignment.TopEnd) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clickable { onClick() }
                .then(
                    if (status == TargetStatus.WRONG) {
                        Modifier.background(AlertRed.copy(alpha = 0.1f))
                    } else Modifier
                )
                .border(
                    width = 2.dp,
                    color = borderColor,
                    shape = if (shapeType == ShapeType.CIRCLE) CircleShape else if (shapeType == ShapeType.TRIANGLE) PathShape() else RoundedCornerShape(8.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (status == TargetStatus.EMPTY) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null,
                    tint = Gray300,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                ShapeGraphics(
                    shapeType = shapeType, 
                    color = if (status == TargetStatus.CORRECT) SuccessGreen else AlertRed, 
                    isSource = false
                )
            }
        }
        
        if (status == TargetStatus.CORRECT) {
            Box(
                modifier = Modifier
                    .offset(x = 4.dp, y = (-4).dp)
                    .size(20.dp)
                    .background(SuccessGreen, CircleShape)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Check, null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        } else if (status == TargetStatus.WRONG) {
            Box(
                modifier = Modifier
                    .offset(x = 4.dp, y = (-4).dp)
                    .size(20.dp)
                    .background(AlertRed, CircleShape)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Close, null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
    }
}

class PathShape : Shape {
    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            moveTo(size.width / 2, 0f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}
