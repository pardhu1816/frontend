package com.visualmotor.trainer.data.repository

import android.content.Context
import android.util.Log
import com.visualmotor.trainer.data.local.*
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.remote.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import java.security.MessageDigest

/**
 * Repository for user authentication and profile management.
 */
class UserRepository(
    private val userDao: UserDao,
    private val patientProfileDao: PatientProfileDao,
    private val doctorProfileDao: DoctorProfileDao,
    private val preferencesManager: PreferencesManager,
    private val apiService: ApiService,
    private val context: Context
) {
    private val TAG = "UserRepository"

    // Current user session
    val currentUserId: Flow<Long?> = preferencesManager.currentUserId
    val isLoggedIn: Flow<Boolean> = preferencesManager.isLoggedIn
    val userRole: Flow<String?> = preferencesManager.userRole
    
    /**
     * Hash password using SHA-256 (Used only for local database fallback).
     */
    private fun hashPassword(password: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
    
    /**
     * Register a new user.
     */
    suspend fun registerUser(
        email: String,
        password: String,
        fullName: String,
        phoneNumber: String,
        role: UserRole
    ): Result<User> {
        // Try API first - SEND PLAIN PASSWORD TO PHP
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val response = apiService.register(
                    RegisterRequest(
                        email = email,
                        password = password, // Send plain text for PHP password_hash()
                        fullName = fullName,
                        phoneNumber = phoneNumber,
                        role = role.name.lowercase()
                    )
                )
                if (response.isSuccessful && response.body()?.success == true) {
                    val userResponse = response.body()!!.data!!
                    val user = User(
                        id = userResponse.id,
                        email = userResponse.email,
                        passwordHash = hashPassword(password), // Local hash for offline
                        fullName = userResponse.fullName,
                        phoneNumber = userResponse.phoneNumber,
                        role = role,
                        isVerified = userResponse.isVerified,
                        createdAt = userResponse.createdAt,
                        lastLoginAt = userResponse.lastLoginAt
                    )
                    // Save locally
                    userDao.insertUser(user)
                    // Save token
                    val token = userResponse.apiToken
                    if (token != null) {
                        preferencesManager.setCurrentUser(user.id, role.name, token)
                        RetrofitClient.setAuthToken(token)
                    }
                    return Result.success(user)
                } else {
                    val msg = response.body()?.message ?: "Registration failed"
                    return Result.failure(Exception(msg))
                }
            } catch (e: Exception) {
                Log.e(TAG, "API register failed, falling back to local", e)
            }
        }

        // Offline fallback: local registration only
        return try {
            val existingUser = userDao.getUserByEmail(email)
            if (existingUser != null) {
                return Result.failure(Exception("Email already registered"))
            }
            val user = User(
                email = email,
                passwordHash = hashPassword(password),
                fullName = fullName,
                phoneNumber = phoneNumber,
                role = role
            )
            val id = userDao.insertUser(user)
            Result.success(user.copy(id = id))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Authenticate user login.
     */
    suspend fun login(email: String, password: String): Result<User> {
        // Try API first - SEND PLAIN PASSWORD TO PHP
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val response = apiService.login(LoginRequest(email, password)) // Send plain text
                if (response.isSuccessful && response.body()?.success == true) {
                    val userResponse = response.body()!!.data!!
                    val role = UserRole.valueOf(userResponse.role.uppercase())
                    val user = User(
                        id = userResponse.id,
                        email = userResponse.email,
                        passwordHash = hashPassword(password), // Local hash for offline
                        fullName = userResponse.fullName,
                        phoneNumber = userResponse.phoneNumber,
                        role = role,
                        isVerified = userResponse.isVerified,
                        createdAt = userResponse.createdAt,
                        lastLoginAt = userResponse.lastLoginAt
                    )
                    // Cache user locally
                    val existing = userDao.getUserByEmail(email)
                    if (existing != null) {
                        userDao.updateUser(user.copy(id = existing.id))
                    } else {
                        userDao.insertUser(user)
                    }
                    // Save token
                    val token = userResponse.apiToken
                    if (token != null) {
                        preferencesManager.setCurrentUser(userResponse.id, role.name, token)
                        RetrofitClient.setAuthToken(token)
                    } else {
                        preferencesManager.setCurrentUser(userResponse.id, role.name)
                    }
                    return Result.success(user)
                } else {
                    val msg = response.body()?.message ?: "Login failed"
                    return Result.failure(Exception(msg))
                }
            } catch (e: Exception) {
                Log.e(TAG, "API login failed, falling back to local", e)
            }
        }

        // Offline fallback: local auth
        return try {
            val user = userDao.authenticateUser(email, hashPassword(password))
            if (user != null) {
                userDao.updateLastLogin(user.id)
                preferencesManager.setCurrentUser(user.id, user.role.name)
                Result.success(user)
            } else {
                Result.failure(Exception("Invalid email or password"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Reset user password.
     */
    suspend fun resetPassword(email: String, newPassword: String): Result<Boolean> {
        // Try API first
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val response = apiService.resetPassword(ResetPasswordRequest(email, newPassword))
                if (response.isSuccessful && response.body()?.success == true) {
                    // Also update locally
                    val user = userDao.getUserByEmail(email)
                    if (user != null) {
                        userDao.updateUser(user.copy(passwordHash = hashPassword(newPassword)))
                    }
                    return Result.success(true)
                } else {
                    return Result.failure(Exception(response.body()?.message ?: "Reset failed"))
                }
            } catch (e: Exception) {
                Log.e(TAG, "API reset failed, falling back to local", e)
            }
        }

        // Offline fallback
        return try {
            val user = userDao.getUserByEmail(email)
            if (user != null) {
                val updatedUser = user.copy(passwordHash = hashPassword(newPassword))
                userDao.updateUser(updatedUser)
                Result.success(true)
            } else {
                Result.failure(Exception("Email not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Logout current user.
     */
    suspend fun logout() {
        RetrofitClient.setAuthToken(null)
        preferencesManager.clearCurrentUser()
    }

    /**
     * Restore auth token from preferences on app start.
     */
    suspend fun restoreAuthToken() {
        val token = preferencesManager.authToken.firstOrNull()
        if (token != null) {
            RetrofitClient.setAuthToken(token)
        }
    }
    
    /**
     * Verify user OTP (mock implementation).
     */
    suspend fun verifyOtp(userId: Long, otp: String): Result<Boolean> {
        return try {
            // Mock OTP verification - always accept "123456"
            if (otp == "123456") {
                userDao.verifyUser(userId)
                Result.success(true)
            } else {
                Result.failure(Exception("Invalid OTP"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get user by ID.
     */
    suspend fun getUserById(userId: Long): User? = userDao.getUserById(userId)
    
    /**
     * Get user by ID as Flow.
     */
    fun getUserByIdFlow(userId: Long): Flow<User?> = userDao.getUserByIdFlow(userId)
    
    /**
     * Create patient profile.
     */
    suspend fun createPatientProfile(
        userId: Long,
        age: Int,
        gender: Gender,
        medicalConditions: List<MedicalCondition>,
        therapyGoals: List<TherapyGoal>
    ): Result<PatientProfile> {
        return try {
            val profile = PatientProfile(
                userId = userId,
                age = age,
                gender = gender,
                medicalConditions = medicalConditions,
                therapyGoals = therapyGoals
            )
            val id = patientProfileDao.insertProfile(profile)
            Result.success(profile.copy(id = id))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get patient profile by user ID.
     */
    suspend fun getPatientProfile(userId: Long): PatientProfile? = 
        patientProfileDao.getProfileByUserId(userId)
    
    /**
     * Get patient profile as Flow.
     */
    fun getPatientProfileFlow(userId: Long): Flow<PatientProfile?> = 
        patientProfileDao.getProfileByUserIdFlow(userId)
    
    /**
     * Update patient profile.
     */
    suspend fun updatePatientProfile(profile: PatientProfile) {
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val request = PatientProfileRequest(
                    userId = profile.userId,
                    age = profile.age,
                    gender = profile.gender.name,
                    medicalConditions = profile.medicalConditions.map { it.name },
                    therapyGoals = profile.therapyGoals.map { it.name }
                )
                val response = apiService.updatePatientProfile(request)
                if (!response.isSuccessful || response.body()?.success != true) {
                    throw Exception("Failed to update patient profile on server")
                }
            } catch (e: Exception) {
                Log.e(TAG, "API update patient profile failed", e)
                throw e
            }
        }
        patientProfileDao.updateProfile(profile)
    }
    
    /**
     * Create doctor profile.
     */
    suspend fun createDoctorProfile(
        userId: Long,
        specialization: String,
        licenseNumber: String,
        hospitalAffiliation: String,
        yearsOfExperience: Int
    ): Result<DoctorProfile> {
        return try {
            val profile = DoctorProfile(
                userId = userId,
                specialization = specialization,
                licenseNumber = licenseNumber,
                hospitalAffiliation = hospitalAffiliation,
                yearsOfExperience = yearsOfExperience
            )
            val id = doctorProfileDao.insertProfile(profile)
            Result.success(profile.copy(id = id))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get doctor profile by user ID.
     */
    suspend fun getDoctorProfile(userId: Long): DoctorProfile? = 
        doctorProfileDao.getProfileByUserId(userId)
    
    /**
     * Get all patients.
     */
    fun getAllPatients(): Flow<List<PatientProfile>> = patientProfileDao.getAllPatients()
    
    /**
     * Get patients assigned to a doctor.
     */
    fun getPatientsByDoctor(doctorId: Long): Flow<List<PatientProfile>> = 
        patientProfileDao.getPatientsByDoctor(doctorId)
    /**
     * Update user details.
     */
    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    /**
     * Update doctor profile.
     */
    suspend fun updateDoctorProfile(profile: DoctorProfile) {
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val request = DoctorProfileRequest(
                    userId = profile.userId,
                    specialization = profile.specialization,
                    licenseNumber = profile.licenseNumber ?: "",
                    hospitalAffiliation = profile.hospitalAffiliation ?: "",
                    yearsOfExperience = profile.yearsOfExperience
                )
                val response = apiService.updateDoctorProfile(request)
                if (!response.isSuccessful || response.body()?.success != true) {
                    throw Exception("Failed to update doctor profile on server")
                }
            } catch (e: Exception) {
                Log.e(TAG, "API update doctor profile failed", e)
                throw e
            }
        }
        doctorProfileDao.updateProfile(profile)
    }
}

/**
 * Repository for exercise sessions and performance data.
 */
class ExerciseRepository(
    private val exerciseSessionDao: ExerciseSessionDao,
    private val performanceMetricsDao: PerformanceMetricsDao,
    private val patientProfileDao: PatientProfileDao,
    private val badgeDao: BadgeDao
) {
    /**
     * Create a new exercise session.
     */
    suspend fun createSession(
        patientId: Long,
        exerciseType: ExerciseType,
        difficultyLevel: Int
    ): ExerciseSession {
        val session = ExerciseSession(
            patientId = patientId,
            exerciseType = exerciseType,
            difficultyLevel = difficultyLevel,
            startTime = System.currentTimeMillis()
        )
        val id = exerciseSessionDao.insertSession(session)
        return session.copy(id = id)
    }
    
    /**
     * Update an existing session.
     */
    suspend fun updateSession(session: ExerciseSession) {
        exerciseSessionDao.updateSession(session)
    }
    
    /**
     * Complete a session with final metrics.
     */
    suspend fun completeSession(
        sessionId: Long,
        score: Int,
        accuracy: Float,
        averageReactionTimeMs: Long,
        totalAttempts: Int,
        correctAttempts: Int,
        missedAttempts: Int
    ): ExerciseSession? {
        val session = exerciseSessionDao.getSessionById(sessionId) ?: return null
        
        val completedSession = session.copy(
            endTime = System.currentTimeMillis(),
            durationSeconds = ((System.currentTimeMillis() - session.startTime) / 1000).toInt(),
            isCompleted = true,
            isPaused = false,
            score = score,
            accuracy = accuracy,
            averageReactionTimeMs = averageReactionTimeMs,
            totalAttempts = totalAttempts,
            correctAttempts = correctAttempts,
            missedAttempts = missedAttempts
        )
        
        exerciseSessionDao.updateSession(completedSession)
        
        // Update patient profile stats
        patientProfileDao.incrementSessionCount(session.patientId)
        
        // Recalculate average accuracy
        val avgAccuracy = exerciseSessionDao.getAverageAccuracy(session.patientId)
        if (avgAccuracy != null) {
            patientProfileDao.updateAverageAccuracy(session.patientId, avgAccuracy)
        }
        
        return completedSession
    }
    
    /**
     * Get session by ID.
     */
    suspend fun getSessionById(sessionId: Long): ExerciseSession? = 
        exerciseSessionDao.getSessionById(sessionId)
    
    /**
     * Get all sessions for a patient.
     */
    fun getSessionsByPatient(patientId: Long): Flow<List<ExerciseSession>> = 
        exerciseSessionDao.getSessionsByPatient(patientId)
    
    /**
     * Get recent sessions for a patient.
     */
    suspend fun getRecentSessions(patientId: Long, limit: Int = 10): List<ExerciseSession> = 
        exerciseSessionDao.getRecentSessions(patientId, limit)
    
    /**
     * Get sessions by exercise type.
     */
    fun getSessionsByType(patientId: Long, type: ExerciseType): Flow<List<ExerciseSession>> = 
        exerciseSessionDao.getSessionsByType(patientId, type)
    
    /**
     * Get sessions in date range.
     */
    suspend fun getSessionsInDateRange(
        patientId: Long,
        startDate: Long,
        endDate: Long
    ): List<ExerciseSession> = exerciseSessionDao.getSessionsInDateRange(patientId, startDate, endDate)
    
    /**
     * Get last completed session.
     */
    suspend fun getLastCompletedSession(patientId: Long): ExerciseSession? = 
        exerciseSessionDao.getLastCompletedSession(patientId)
    
    /**
     * Get total completed session count.
     */
    suspend fun getCompletedSessionCount(patientId: Long): Int = 
        exerciseSessionDao.getCompletedSessionCount(patientId)
    
    /**
     * Get average accuracy for patient.
     */
    suspend fun getAverageAccuracy(patientId: Long): Float? = 
        exerciseSessionDao.getAverageAccuracy(patientId)
    
    /**
     * Get average reaction time for patient.
     */
    suspend fun getAverageReactionTime(patientId: Long): Long? = 
        exerciseSessionDao.getAverageReactionTime(patientId)
    
    /**
     * Save performance metrics.
     */
    suspend fun savePerformanceMetrics(metrics: PerformanceMetrics): Long = 
        performanceMetricsDao.insertMetrics(metrics)
    
    /**
     * Get metrics for a patient.
     */
    fun getMetricsByPatient(patientId: Long): Flow<List<PerformanceMetrics>> = 
        performanceMetricsDao.getMetricsByPatient(patientId)
    
    /**
     * Get recent metrics.
     */
    suspend fun getRecentMetrics(patientId: Long, days: Int = 7): List<PerformanceMetrics> = 
        performanceMetricsDao.getRecentMetrics(patientId, days)
    
    /**
     * Add a badge for a patient.
     */
    suspend fun addBadge(patientId: Long, badgeType: BadgeType): Long {
        val badge = Badge(patientId = patientId, badgeType = badgeType)
        return badgeDao.insertBadge(badge)
    }
    
    /**
     * Get badges for a patient.
     */
    fun getBadgesByPatient(patientId: Long): Flow<List<Badge>> = 
        badgeDao.getBadgesByPatient(patientId)
    
    /**
     * Check if patient has a specific badge.
     */
    suspend fun hasBadge(patientId: Long, badgeType: BadgeType): Boolean = 
        badgeDao.getBadge(patientId, badgeType) != null
    
    /**
     * Update patient difficulty level.
     */
    suspend fun updateDifficultyLevel(patientId: Long, level: Int) {
        patientProfileDao.updateDifficultyLevel(patientId, level)
    }
    
    /**
     * Update patient streak.
     */
    suspend fun updateStreak(patientId: Long, streak: Int) {
        patientProfileDao.updateStreak(patientId, streak)
    }
}

/**
 * Repository for therapy plans and doctor functionality.
 */
class TherapyRepository(
    private val therapyPlanDao: TherapyPlanDao,
    private val doctorNoteDao: DoctorNoteDao,
    private val aiRecommendationDao: AIRecommendationDao,
    private val performanceAlertDao: PerformanceAlertDao
) {
    /**
     * Create a therapy plan.
     */
    suspend fun createTherapyPlan(plan: TherapyPlan): Long {
        // Deactivate existing plans
        therapyPlanDao.deactivateAllPlansForPatient(plan.patientId)
        return therapyPlanDao.insertPlan(plan)
    }
    
    /**
     * Update therapy plan.
     */
    suspend fun updateTherapyPlan(plan: TherapyPlan) {
        therapyPlanDao.updatePlan(plan.copy(updatedAt = System.currentTimeMillis()))
    }
    
    /**
     * Get active plan for patient.
     */
    suspend fun getActivePlan(patientId: Long): TherapyPlan? = 
        therapyPlanDao.getActivePlanForPatient(patientId)
    
    /**
     * Get plans by patient.
     */
    fun getPlansByPatient(patientId: Long): Flow<List<TherapyPlan>> = 
        therapyPlanDao.getPlansByPatient(patientId)
    
    /**
     * Add a doctor note.
     */
    suspend fun addDoctorNote(note: DoctorNote): Long = 
        doctorNoteDao.insertNote(note)
    
    /**
     * Get notes for patient.
     */
    fun getNotesByPatient(patientId: Long): Flow<List<DoctorNote>> = 
        doctorNoteDao.getNotesByPatient(patientId)
    
    /**
     * Save AI recommendation.
     */
    suspend fun saveRecommendation(recommendation: AIRecommendation): Long = 
        aiRecommendationDao.insertRecommendation(recommendation)
    
    /**
     * Get active recommendations.
     */
    fun getActiveRecommendations(patientId: Long): Flow<List<AIRecommendation>> = 
        aiRecommendationDao.getActiveRecommendations(patientId)
    
    /**
     * Get top recommendation.
     */
    suspend fun getTopRecommendation(patientId: Long): AIRecommendation? = 
        aiRecommendationDao.getTopRecommendation(patientId)
    
    /**
     * Mark recommendation as completed.
     */
    suspend fun markRecommendationCompleted(recommendationId: Long) {
        aiRecommendationDao.markAsCompleted(recommendationId)
    }
    
    /**
     * Save performance alert.
     */
    suspend fun saveAlert(alert: PerformanceAlert): Long = 
        performanceAlertDao.insertAlert(alert)
    
    /**
     * Get active alerts for patient.
     */
    fun getActiveAlerts(patientId: Long): Flow<List<PerformanceAlert>> = 
        performanceAlertDao.getActiveAlertsByPatient(patientId)
    
    /**
     * Get all unread alerts.
     */
    fun getUnreadAlerts(): Flow<List<PerformanceAlert>> = 
        performanceAlertDao.getUnreadAlerts()
    
    /**
     * Get unread alert count.
     */
    fun getUnreadAlertCount(): Flow<Int> = 
        performanceAlertDao.getUnreadAlertCount()
    
    /**
     * Mark alert as read.
     */
    suspend fun markAlertAsRead(alertId: Long) {
        performanceAlertDao.markAsRead(alertId)
    }
    
    /**
     * Dismiss alert.
     */
    suspend fun dismissAlert(alertId: Long) {
        performanceAlertDao.dismissAlert(alertId)
    }
}
