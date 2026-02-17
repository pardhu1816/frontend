package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.ai.AIEngine
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.repository.ExerciseRepository
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

/**
 * State for an active exercise session.
 */
data class ExerciseSessionState(
    val sessionId: Long = 0,
    val exerciseType: ExerciseType = ExerciseType.REACTION_SPEED,
    val difficulty: Int = 1,
    val sessionState: SessionState = SessionState.NOT_STARTED,
    val timeElapsedSeconds: Int = 0,
    val timeRemainingSeconds: Int = 120, // 2 minute sessions
    val score: Int = 0,
    val currentRound: Int = 0,
    val totalRounds: Int = 10,
    val accuracy: Float = 0f,
    val correctAttempts: Int = 0,
    val incorrectAttempts: Int = 0,
    val missedAttempts: Int = 0,
    val reactionTimes: List<Long> = emptyList(),
    val averageReactionTime: Long = 0,
    
    // Exercise-specific state
    val targetVisible: Boolean = false,
    val targetColor: ExerciseColor? = null,
    val targetShape: ExerciseShape? = null,
    val targetPosition: Pair<Float, Float> = 0.5f to 0.5f,
    val optionColors: List<ExerciseColor> = emptyList(),
    val optionShapes: List<ExerciseShape> = emptyList(),
    val targetAppearTime: Long = 0,
    val showFeedback: Boolean = false,
    val feedbackCorrect: Boolean = false,
    
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * Colors for exercises.
 */
enum class ExerciseColor(val displayName: String, val hexColor: Long) {
    RED("Red", 0xFFE53935),
    BLUE("Blue", 0xFF1E88E5),
    GREEN("Green", 0xFF43A047),
    YELLOW("Yellow", 0xFFFDD835),
    PURPLE("Purple", 0xFF8E24AA),
    ORANGE("Orange", 0xFFFB8C00),
    PINK("Pink", 0xFFD81B60),
    TEAL("Teal", 0xFF00897B)
}

/**
 * Shapes for exercises.
 */
enum class ExerciseShape(val displayName: String) {
    CIRCLE("Circle"),
    SQUARE("Square"),
    TRIANGLE("Triangle"),
    STAR("Star"),
    HEXAGON("Hexagon"),
    DIAMOND("Diamond")
}

/**
 * ViewModel for exercise session gameplay.
 */
class ExerciseSessionViewModel(
    private val exerciseRepository: ExerciseRepository,
    private val userRepository: UserRepository,
    private val aiEngine: AIEngine
) : ViewModel() {
    
    private val _state = MutableStateFlow(ExerciseSessionState())
    val state: StateFlow<ExerciseSessionState> = _state.asStateFlow()
    
    private var timerJob: Job? = null
    private var gameLoopJob: Job? = null
    private var patientProfileId: Long = 0
    
    /**
     * Initialize exercise session.
     */
    fun initSession(exerciseType: ExerciseType, difficulty: Int) {
        viewModelScope.launch {
            _state.update { 
                it.copy(
                    isLoading = true,
                    exerciseType = exerciseType,
                    difficulty = difficulty,
                    totalRounds = 5 + (difficulty * 2), // More rounds at higher difficulty
                    timeRemainingSeconds = 60 + (difficulty * 30) // More time at higher difficulty
                )
            }
            
            // Get patient profile
            userRepository.currentUserId.first()?.let { userId ->
                val profile = userRepository.getPatientProfile(userId)
                if (profile != null) {
                    patientProfileId = profile.id
                    
                    // Create session in database
                    val session = exerciseRepository.createSession(
                        patientId = profile.id,
                        exerciseType = exerciseType,
                        difficultyLevel = difficulty
                    )
                    
                    _state.update { 
                        it.copy(
                            sessionId = session.id,
                            isLoading = false,
                            sessionState = SessionState.NOT_STARTED
                        )
                    }
                }
            }
        }
    }
    
    /**
     * Start the exercise session.
     */
    fun startSession() {
        _state.update { it.copy(sessionState = SessionState.IN_PROGRESS) }
        startTimer()
        startGameLoop()
    }
    
    /**
     * Pause the session.
     */
    fun pauseSession() {
        timerJob?.cancel()
        gameLoopJob?.cancel()
        _state.update { it.copy(sessionState = SessionState.PAUSED) }
    }
    
    /**
     * Resume the session.
     */
    fun resumeSession() {
        _state.update { it.copy(sessionState = SessionState.IN_PROGRESS) }
        startTimer()
        startGameLoop()
    }
    
    /**
     * End the session and calculate results.
     */
    fun endSession() {
        timerJob?.cancel()
        gameLoopJob?.cancel()
        
        viewModelScope.launch {
            val currentState = _state.value
            val totalAttempts = currentState.correctAttempts + currentState.incorrectAttempts + currentState.missedAttempts
            val accuracy = if (totalAttempts > 0) 
                currentState.correctAttempts.toFloat() / totalAttempts else 0f
            val avgReactionTime = if (currentState.reactionTimes.isNotEmpty())
                currentState.reactionTimes.average().toLong() else 0L
            
            // Complete session in database
            exerciseRepository.completeSession(
                sessionId = currentState.sessionId,
                score = currentState.score,
                accuracy = accuracy,
                averageReactionTimeMs = avgReactionTime,
                totalAttempts = totalAttempts,
                correctAttempts = currentState.correctAttempts,
                missedAttempts = currentState.missedAttempts
            )
            
            _state.update { 
                it.copy(
                    sessionState = SessionState.COMPLETED,
                    accuracy = accuracy,
                    averageReactionTime = avgReactionTime
                )
            }
        }
    }
    
    /**
     * Start the session timer.
     */
    private fun startTimer() {
        timerJob = viewModelScope.launch {
            while (_state.value.timeRemainingSeconds > 0 && 
                   _state.value.sessionState == SessionState.IN_PROGRESS) {
                delay(1000)
                _state.update { 
                    it.copy(
                        timeElapsedSeconds = it.timeElapsedSeconds + 1,
                        timeRemainingSeconds = it.timeRemainingSeconds - 1
                    )
                }
            }
            
            if (_state.value.timeRemainingSeconds <= 0) {
                endSession()
            }
        }
    }
    
    /**
     * Start the game loop for generating targets.
     */
    private fun startGameLoop() {
        gameLoopJob = viewModelScope.launch {
            while (_state.value.currentRound < _state.value.totalRounds &&
                   _state.value.sessionState == SessionState.IN_PROGRESS) {
                
                // Show target based on exercise type
                when (_state.value.exerciseType) {
                    ExerciseType.REACTION_SPEED -> runReactionSpeedRound()
                    ExerciseType.COLOR_MATCHING -> runColorMatchingRound()
                    ExerciseType.SHAPE_IDENTIFICATION -> runShapeIdentificationRound()
                    ExerciseType.OBJECT_TRACKING -> runObjectTrackingRound()
                    ExerciseType.HAND_EYE_COORDINATION -> runHandEyeCoordinationRound()
                    ExerciseType.CAMERA_EXERCISE -> runCameraExerciseRound()
                    ExerciseType.MEMORY_SEQUENCE -> runMemorySequenceRound()
                    ExerciseType.VISUAL_SCANNING -> runVisualScanningRound()
                }
                
                _state.update { it.copy(currentRound = it.currentRound + 1) }
            }
            
            if (_state.value.currentRound >= _state.value.totalRounds) {
                endSession()
            }
        }
    }
    
    /**
     * Reaction speed exercise round.
     */
    private suspend fun runReactionSpeedRound() {
        // Random delay before showing target
        val delayTime = (1000..3000).random() - (_state.value.difficulty * 100)
        delay(delayTime.toLong().coerceAtLeast(500))
        
        // Show target at random position
        val position = Random.nextFloat() to Random.nextFloat()
        _state.update { 
            it.copy(
                targetVisible = true,
                targetPosition = position,
                targetColor = ExerciseColor.values().random(),
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        // Wait for tap or timeout
        val timeout = (2000 - _state.value.difficulty * 100).toLong().coerceAtLeast(500)
        delay(timeout)
        
        // If target still visible, count as missed
        if (_state.value.targetVisible) {
            _state.update { 
                it.copy(
                    targetVisible = false,
                    missedAttempts = it.missedAttempts + 1,
                    showFeedback = true,
                    feedbackCorrect = false
                )
            }
            delay(500)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Color matching exercise round.
     */
    private suspend fun runColorMatchingRound() {
        val targetColor = ExerciseColor.values().random()
        val options = mutableListOf(targetColor)
        while (options.size < 4) {
            val color = ExerciseColor.values().random()
            if (color !in options) options.add(color)
        }
        options.shuffle()
        
        _state.update {
            it.copy(
                targetVisible = true,
                targetColor = targetColor,
                optionColors = options,
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        // Wait for selection or timeout
        val timeout = (5000 - _state.value.difficulty * 300).toLong().coerceAtLeast(2000)
        delay(timeout)
        
        if (_state.value.targetVisible) {
            _state.update {
                it.copy(
                    targetVisible = false,
                    missedAttempts = it.missedAttempts + 1,
                    showFeedback = true,
                    feedbackCorrect = false
                )
            }
            delay(500)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Shape identification exercise round.
     */
    private suspend fun runShapeIdentificationRound() {
        val targetShape = ExerciseShape.values().random()
        val options = mutableListOf(targetShape)
        while (options.size < 4) {
            val shape = ExerciseShape.values().random()
            if (shape !in options) options.add(shape)
        }
        options.shuffle()
        
        _state.update {
            it.copy(
                targetVisible = true,
                targetShape = targetShape,
                optionShapes = options,
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        val timeout = (5000 - _state.value.difficulty * 300).toLong().coerceAtLeast(2000)
        delay(timeout)
        
        if (_state.value.targetVisible) {
            _state.update {
                it.copy(
                    targetVisible = false,
                    missedAttempts = it.missedAttempts + 1,
                    showFeedback = true,
                    feedbackCorrect = false
                )
            }
            delay(500)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Object tracking exercise round.
     */
    private suspend fun runObjectTrackingRound() {
        // Moving target simulation
        val startPos = Random.nextFloat() to Random.nextFloat()
        _state.update {
            it.copy(
                targetVisible = true,
                targetPosition = startPos,
                targetColor = ExerciseColor.values().random(),
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        // Move target across screen
        repeat(10) {
            delay(200)
            val newX = (_state.value.targetPosition.first + (Random.nextFloat() - 0.5f) * 0.2f).coerceIn(0.1f, 0.9f)
            val newY = (_state.value.targetPosition.second + (Random.nextFloat() - 0.5f) * 0.2f).coerceIn(0.1f, 0.9f)
            _state.update { it.copy(targetPosition = newX to newY) }
        }
        
        _state.update { it.copy(targetVisible = false) }
        delay(500)
    }
    
    /**
     * Hand-eye coordination exercise round.
     */
    private suspend fun runHandEyeCoordinationRound() {
        // Similar to reaction speed but requires dragging to target
        val startPos = Random.nextFloat() to Random.nextFloat()
        
        _state.update {
            it.copy(
                targetVisible = true,
                targetPosition = startPos,
                targetColor = ExerciseColor.BLUE,
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        val timeout = (4000 - _state.value.difficulty * 200).toLong().coerceAtLeast(1500)
        delay(timeout)
        
        if (_state.value.targetVisible) {
            _state.update {
                it.copy(
                    targetVisible = false,
                    missedAttempts = it.missedAttempts + 1
                )
            }
        }
        delay(500)
    }
    
    /**
     * Camera-based exercise round.
     */
    private suspend fun runCameraExerciseRound() {
        // Simplified - would use CameraX in real implementation
        _state.update {
            it.copy(
                targetVisible = true,
                targetPosition = 0.5f to 0.5f,
                targetAppearTime = System.currentTimeMillis()
            )
        }
        
        delay(3000)
        
        _state.update {
            it.copy(
                targetVisible = false,
                correctAttempts = it.correctAttempts + 1,
                score = it.score + 10
            )
        }
        delay(500)
    }

    /**
     * Memory sequence exercise round.
     */
    private suspend fun runMemorySequenceRound() {
        // Placeholder implementation
        delay(2000)
        _state.update { 
            it.copy(
                correctAttempts = it.correctAttempts + 1,
                score = it.score + 50
            )
        }
        delay(500)
    }

    /**
     * Visual scanning exercise round.
     */
    private suspend fun runVisualScanningRound() {
        // Placeholder implementation
        delay(2000)
        _state.update { 
            it.copy(
                correctAttempts = it.correctAttempts + 1,
                score = it.score + 50
            )
        }
        delay(500)
    }
    
    /**
     * Handle user tap on target.
     */
    fun onTargetTapped() {
        if (!_state.value.targetVisible) return
        
        val reactionTime = System.currentTimeMillis() - _state.value.targetAppearTime
        
        _state.update {
            it.copy(
                targetVisible = false,
                correctAttempts = it.correctAttempts + 1,
                score = it.score + calculateScore(reactionTime),
                reactionTimes = it.reactionTimes + reactionTime,
                showFeedback = true,
                feedbackCorrect = true
            )
        }
        
        viewModelScope.launch {
            delay(300)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Handle color selection in color matching.
     */
    fun onColorSelected(color: ExerciseColor) {
        if (!_state.value.targetVisible) return
        
        val reactionTime = System.currentTimeMillis() - _state.value.targetAppearTime
        val isCorrect = color == _state.value.targetColor
        
        _state.update {
            it.copy(
                targetVisible = false,
                correctAttempts = if (isCorrect) it.correctAttempts + 1 else it.correctAttempts,
                incorrectAttempts = if (!isCorrect) it.incorrectAttempts + 1 else it.incorrectAttempts,
                score = if (isCorrect) it.score + calculateScore(reactionTime) else it.score,
                reactionTimes = if (isCorrect) it.reactionTimes + reactionTime else it.reactionTimes,
                showFeedback = true,
                feedbackCorrect = isCorrect
            )
        }
        
        viewModelScope.launch {
            delay(500)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Handle shape selection.
     */
    fun onShapeSelected(shape: ExerciseShape) {
        if (!_state.value.targetVisible) return
        
        val reactionTime = System.currentTimeMillis() - _state.value.targetAppearTime
        val isCorrect = shape == _state.value.targetShape
        
        _state.update {
            it.copy(
                targetVisible = false,
                correctAttempts = if (isCorrect) it.correctAttempts + 1 else it.correctAttempts,
                incorrectAttempts = if (!isCorrect) it.incorrectAttempts + 1 else it.incorrectAttempts,
                score = if (isCorrect) it.score + calculateScore(reactionTime) else it.score,
                reactionTimes = if (isCorrect) it.reactionTimes + reactionTime else it.reactionTimes,
                showFeedback = true,
                feedbackCorrect = isCorrect
            )
        }
        
        viewModelScope.launch {
            delay(500)
            _state.update { it.copy(showFeedback = false) }
        }
    }
    
    /**
     * Calculate score based on reaction time.
     */
    private fun calculateScore(reactionTimeMs: Long): Int {
        return when {
            reactionTimeMs < 200 -> 100
            reactionTimeMs < 400 -> 80
            reactionTimeMs < 600 -> 60
            reactionTimeMs < 800 -> 40
            reactionTimeMs < 1000 -> 20
            else -> 10
        }
    }
    
    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        gameLoopJob?.cancel()
    }
}
