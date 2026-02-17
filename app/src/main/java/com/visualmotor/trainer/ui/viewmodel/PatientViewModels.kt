package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.ai.AIEngine
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.repository.ExerciseRepository
import com.visualmotor.trainer.data.repository.TherapyRepository
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * State for patient dashboard.
 */
data class PatientDashboardState(
    val isLoading: Boolean = true,
    val patientProfile: PatientProfile? = null,
    val userName: String = "",
    val todayRecommendation: AIRecommendation? = null,
    val allRecommendations: List<AIRecommendation> = emptyList(),
    val recentSessions: List<ExerciseSession> = emptyList(),
    val badges: List<Badge> = emptyList(),
    val streakDays: Int = 0,
    val totalSessions: Int = 0,
    val averageAccuracy: Float = 0f,
    val currentDifficulty: Int = 1,
    val isOffline: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for Patient Dashboard.
 */
class PatientDashboardViewModel(
    private val userRepository: UserRepository,
    private val exerciseRepository: ExerciseRepository,
    private val therapyRepository: TherapyRepository,
    private val aiEngine: AIEngine
) : ViewModel() {
    
    private val _state = MutableStateFlow(PatientDashboardState())
    val state: StateFlow<PatientDashboardState> = _state.asStateFlow()
    
    private var currentUserId: Long = 0
    private var patientProfileId: Long = 0
    
    init {
        loadDashboardData()
    }
    
    /**
     * Load all dashboard data.
     */
    fun loadDashboardData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            
            try {
                // Get current user
                userRepository.currentUserId.first()?.let { userId ->
                    currentUserId = userId
                    
                    val user = userRepository.getUserById(userId)
                    val profile = userRepository.getPatientProfile(userId)
                    
                    if (profile != null) {
                        patientProfileId = profile.id
                        
                        // Get recent sessions
                        val recentSessions = exerciseRepository.getRecentSessions(profile.id, 10)
                        
                        // Get or generate AI recommendations
                        val activePlan = therapyRepository.getActivePlan(profile.id)
                        val recommendations = aiEngine.generateDailyRecommendations(
                            profile, recentSessions, activePlan
                        )
                        
                        // Save recommendations
                        recommendations.forEach { rec ->
                            therapyRepository.saveRecommendation(rec)
                        }
                        
                        // Calculate streak
                        val streak = calculateStreak(recentSessions)
                        if (streak != profile.streakDays) {
                            exerciseRepository.updateStreak(profile.id, streak)
                        }
                        
                        _state.update {
                            it.copy(
                                isLoading = false,
                                patientProfile = profile,
                                userName = user?.fullName ?: "Patient",
                                todayRecommendation = recommendations.firstOrNull(),
                                allRecommendations = recommendations,
                                recentSessions = recentSessions,
                                streakDays = streak,
                                totalSessions = profile.totalSessions,
                                averageAccuracy = profile.averageAccuracy,
                                currentDifficulty = profile.currentDifficultyLevel
                            )
                        }
                        
                        // Load badges
                        exerciseRepository.getBadgesByPatient(profile.id).collect { badges ->
                            _state.update { it.copy(badges = badges) }
                        }
                    }
                }
            } catch (e: Exception) {
                _state.update { 
                    it.copy(isLoading = false, error = e.message) 
                }
            }
        }
    }
    
    /**
     * Calculate current streak based on sessions.
     */
    private fun calculateStreak(sessions: List<ExerciseSession>): Int {
        if (sessions.isEmpty()) return 0
        
        val now = System.currentTimeMillis()
        val oneDayMs = 24 * 60 * 60 * 1000L
        
        // Group sessions by day
        val sessionDays = sessions
            .filter { it.isCompleted }
            .map { it.startTime / oneDayMs }
            .distinct()
            .sortedDescending()
        
        if (sessionDays.isEmpty()) return 0
        
        val today = now / oneDayMs
        var streak = 0
        var expectedDay = today
        
        for (day in sessionDays) {
            if (day == expectedDay || day == expectedDay - 1) {
                streak++
                expectedDay = day - 1
            } else {
                break
            }
        }
        
        return streak
    }
    
    /**
     * Mark recommendation as started/completed.
     */
    fun markRecommendationStarted(recommendationId: Long) {
        viewModelScope.launch {
            therapyRepository.markRecommendationCompleted(recommendationId)
        }
    }
    
    /**
     * Refresh data.
     */
    fun refresh() {
        loadDashboardData()
    }
}

/**
 * State for training categories screen.
 */
data class TrainingCategoriesState(
    val categories: List<ExerciseCategoryInfo> = ExerciseType.values().map { type ->
        ExerciseCategoryInfo(
            type = type,
            sessionsCompleted = 0,
            averageAccuracy = 0f,
            lastPlayed = null,
            isLocked = false
        )
    },
    val isLoading: Boolean = false
)

/**
 * Info about an exercise category.
 */
data class ExerciseCategoryInfo(
    val type: ExerciseType,
    val sessionsCompleted: Int,
    val averageAccuracy: Float,
    val lastPlayed: Long?,
    val isLocked: Boolean
)

/**
 * ViewModel for Training Categories screen.
 */
class TrainingCategoriesViewModel(
    private val exerciseRepository: ExerciseRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow(TrainingCategoriesState())
    val state: StateFlow<TrainingCategoriesState> = _state.asStateFlow()
    
    init {
        loadCategories()
    }
    
    private fun loadCategories() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            
            userRepository.currentUserId.first()?.let { userId ->
                val profile = userRepository.getPatientProfile(userId)
                
                if (profile != null) {
                    val categories = ExerciseType.values().map { type ->
                        exerciseRepository.getSessionsByType(profile.id, type).first().let { sessions ->
                            ExerciseCategoryInfo(
                                type = type,
                                sessionsCompleted = sessions.count { it.isCompleted },
                                averageAccuracy = if (sessions.isNotEmpty()) 
                                    sessions.map { it.accuracy }.average().toFloat() else 0f,
                                lastPlayed = sessions.maxByOrNull { it.startTime }?.startTime,
                                isLocked = false
                            )
                        }
                    }
                    
                    _state.update { 
                        it.copy(isLoading = false, categories = categories) 
                    }
                }
            }
        }
    }
}
