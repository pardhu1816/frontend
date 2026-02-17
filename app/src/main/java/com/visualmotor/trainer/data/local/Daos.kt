package com.visualmotor.trainer.data.local

import androidx.room.*
import com.visualmotor.trainer.data.model.*
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for User operations.
 */
@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User): Long
    
    @Update
    suspend fun updateUser(user: User)
    
    @Delete
    suspend fun deleteUser(user: User)
    
    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Long): User?
    
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserByIdFlow(userId: Long): Flow<User?>
    
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?
    
    @Query("SELECT * FROM users WHERE email = :email AND passwordHash = :passwordHash LIMIT 1")
    suspend fun authenticateUser(email: String, passwordHash: String): User?
    
    @Query("SELECT * FROM users WHERE role = :role")
    fun getUsersByRole(role: UserRole): Flow<List<User>>
    
    @Query("UPDATE users SET lastLoginAt = :timestamp WHERE id = :userId")
    suspend fun updateLastLogin(userId: Long, timestamp: Long = System.currentTimeMillis())
    
    @Query("UPDATE users SET isVerified = 1 WHERE id = :userId")
    suspend fun verifyUser(userId: Long)
}

/**
 * Data Access Object for PatientProfile operations.
 */
@Dao
interface PatientProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: PatientProfile): Long
    
    @Update
    suspend fun updateProfile(profile: PatientProfile)
    
    @Delete
    suspend fun deleteProfile(profile: PatientProfile)
    
    @Query("SELECT * FROM patient_profiles WHERE id = :profileId")
    suspend fun getProfileById(profileId: Long): PatientProfile?
    
    @Query("SELECT * FROM patient_profiles WHERE userId = :userId LIMIT 1")
    suspend fun getProfileByUserId(userId: Long): PatientProfile?
    
    @Query("SELECT * FROM patient_profiles WHERE userId = :userId")
    fun getProfileByUserIdFlow(userId: Long): Flow<PatientProfile?>
    
    @Query("SELECT * FROM patient_profiles WHERE assignedDoctorId = :doctorId")
    fun getPatientsByDoctor(doctorId: Long): Flow<List<PatientProfile>>
    
    @Query("UPDATE patient_profiles SET streakDays = :streak WHERE id = :profileId")
    suspend fun updateStreak(profileId: Long, streak: Int)
    
    @Query("UPDATE patient_profiles SET currentDifficultyLevel = :level WHERE id = :profileId")
    suspend fun updateDifficultyLevel(profileId: Long, level: Int)
    
    @Query("UPDATE patient_profiles SET totalSessions = totalSessions + 1, lastSessionDate = :date WHERE id = :profileId")
    suspend fun incrementSessionCount(profileId: Long, date: Long = System.currentTimeMillis())
    
    @Query("UPDATE patient_profiles SET averageAccuracy = :accuracy WHERE id = :profileId")
    suspend fun updateAverageAccuracy(profileId: Long, accuracy: Float)
    
    @Query("SELECT * FROM patient_profiles")
    fun getAllPatients(): Flow<List<PatientProfile>>
}

/**
 * Data Access Object for DoctorProfile operations.
 */
@Dao
interface DoctorProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: DoctorProfile): Long
    
    @Update
    suspend fun updateProfile(profile: DoctorProfile)
    
    @Delete
    suspend fun deleteProfile(profile: DoctorProfile)
    
    @Query("SELECT * FROM doctor_profiles WHERE id = :profileId")
    suspend fun getProfileById(profileId: Long): DoctorProfile?
    
    @Query("SELECT * FROM doctor_profiles WHERE userId = :userId LIMIT 1")
    suspend fun getProfileByUserId(userId: Long): DoctorProfile?
    
    @Query("SELECT * FROM doctor_profiles WHERE userId = :userId")
    fun getProfileByUserIdFlow(userId: Long): Flow<DoctorProfile?>
    
    @Query("UPDATE doctor_profiles SET patientCount = :count WHERE id = :profileId")
    suspend fun updatePatientCount(profileId: Long, count: Int)
}

/**
 * Data Access Object for ExerciseSession operations.
 */
@Dao
interface ExerciseSessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: ExerciseSession): Long
    
    @Update
    suspend fun updateSession(session: ExerciseSession)
    
    @Delete
    suspend fun deleteSession(session: ExerciseSession)
    
    @Query("SELECT * FROM exercise_sessions WHERE id = :sessionId")
    suspend fun getSessionById(sessionId: Long): ExerciseSession?
    
    @Query("SELECT * FROM exercise_sessions WHERE patientId = :patientId ORDER BY startTime DESC")
    fun getSessionsByPatient(patientId: Long): Flow<List<ExerciseSession>>
    
    @Query("SELECT * FROM exercise_sessions WHERE patientId = :patientId ORDER BY startTime DESC LIMIT :limit")
    suspend fun getRecentSessions(patientId: Long, limit: Int): List<ExerciseSession>
    
    @Query("SELECT * FROM exercise_sessions WHERE patientId = :patientId AND exerciseType = :type ORDER BY startTime DESC")
    fun getSessionsByType(patientId: Long, type: ExerciseType): Flow<List<ExerciseSession>>
    
    @Query("SELECT * FROM exercise_sessions WHERE patientId = :patientId AND startTime >= :startDate AND startTime <= :endDate ORDER BY startTime DESC")
    suspend fun getSessionsInDateRange(patientId: Long, startDate: Long, endDate: Long): List<ExerciseSession>
    
    @Query("SELECT * FROM exercise_sessions WHERE patientId = :patientId AND isCompleted = 1 ORDER BY startTime DESC LIMIT 1")
    suspend fun getLastCompletedSession(patientId: Long): ExerciseSession?
    
    @Query("SELECT COUNT(*) FROM exercise_sessions WHERE patientId = :patientId AND isCompleted = 1")
    suspend fun getCompletedSessionCount(patientId: Long): Int
    
    @Query("SELECT AVG(accuracy) FROM exercise_sessions WHERE patientId = :patientId AND isCompleted = 1")
    suspend fun getAverageAccuracy(patientId: Long): Float?
    
    @Query("SELECT AVG(averageReactionTimeMs) FROM exercise_sessions WHERE patientId = :patientId AND isCompleted = 1 AND exerciseType = 'REACTION_SPEED'")
    suspend fun getAverageReactionTime(patientId: Long): Long?
    
    @Query("SELECT * FROM exercise_sessions WHERE syncedToCloud = 0")
    suspend fun getUnsyncedSessions(): List<ExerciseSession>
    
    @Query("UPDATE exercise_sessions SET syncedToCloud = 1 WHERE id = :sessionId")
    suspend fun markAsSynced(sessionId: Long)
}

/**
 * Data Access Object for PerformanceMetrics operations.
 */
@Dao
interface PerformanceMetricsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMetrics(metrics: PerformanceMetrics): Long
    
    @Update
    suspend fun updateMetrics(metrics: PerformanceMetrics)
    
    @Query("SELECT * FROM performance_metrics WHERE patientId = :patientId ORDER BY date DESC")
    fun getMetricsByPatient(patientId: Long): Flow<List<PerformanceMetrics>>
    
    @Query("SELECT * FROM performance_metrics WHERE patientId = :patientId AND date = :date LIMIT 1")
    suspend fun getMetricsForDate(patientId: Long, date: Long): PerformanceMetrics?
    
    @Query("SELECT * FROM performance_metrics WHERE patientId = :patientId AND date >= :startDate AND date <= :endDate ORDER BY date ASC")
    suspend fun getMetricsInRange(patientId: Long, startDate: Long, endDate: Long): List<PerformanceMetrics>
    
    @Query("SELECT * FROM performance_metrics WHERE patientId = :patientId ORDER BY date DESC LIMIT :days")
    suspend fun getRecentMetrics(patientId: Long, days: Int): List<PerformanceMetrics>
}

/**
 * Data Access Object for TherapyPlan operations.
 */
@Dao
interface TherapyPlanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlan(plan: TherapyPlan): Long
    
    @Update
    suspend fun updatePlan(plan: TherapyPlan)
    
    @Delete
    suspend fun deletePlan(plan: TherapyPlan)
    
    @Query("SELECT * FROM therapy_plans WHERE id = :planId")
    suspend fun getPlanById(planId: Long): TherapyPlan?
    
    @Query("SELECT * FROM therapy_plans WHERE patientId = :patientId AND isActive = 1 LIMIT 1")
    suspend fun getActivePlanForPatient(patientId: Long): TherapyPlan?
    
    @Query("SELECT * FROM therapy_plans WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getPlansByPatient(patientId: Long): Flow<List<TherapyPlan>>
    
    @Query("SELECT * FROM therapy_plans WHERE doctorId = :doctorId ORDER BY createdAt DESC")
    fun getPlansByDoctor(doctorId: Long): Flow<List<TherapyPlan>>
    
    @Query("UPDATE therapy_plans SET isActive = 0 WHERE patientId = :patientId")
    suspend fun deactivateAllPlansForPatient(patientId: Long)
}

/**
 * Data Access Object for DoctorNote operations.
 */
@Dao
interface DoctorNoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: DoctorNote): Long
    
    @Update
    suspend fun updateNote(note: DoctorNote)
    
    @Delete
    suspend fun deleteNote(note: DoctorNote)
    
    @Query("SELECT * FROM doctor_notes WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getNotesByPatient(patientId: Long): Flow<List<DoctorNote>>
    
    @Query("SELECT * FROM doctor_notes WHERE doctorId = :doctorId ORDER BY createdAt DESC")
    fun getNotesByDoctor(doctorId: Long): Flow<List<DoctorNote>>
}

/**
 * Data Access Object for AIRecommendation operations.
 */
@Dao
interface AIRecommendationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecommendation(recommendation: AIRecommendation): Long
    
    @Update
    suspend fun updateRecommendation(recommendation: AIRecommendation)
    
    @Delete
    suspend fun deleteRecommendation(recommendation: AIRecommendation)
    
    @Query("SELECT * FROM ai_recommendations WHERE patientId = :patientId AND isCompleted = 0 AND expiresAt > :now ORDER BY priority DESC, createdAt DESC")
    fun getActiveRecommendations(patientId: Long, now: Long = System.currentTimeMillis()): Flow<List<AIRecommendation>>
    
    @Query("SELECT * FROM ai_recommendations WHERE patientId = :patientId AND isCompleted = 0 AND expiresAt > :now ORDER BY priority DESC LIMIT 1")
    suspend fun getTopRecommendation(patientId: Long, now: Long = System.currentTimeMillis()): AIRecommendation?
    
    @Query("UPDATE ai_recommendations SET isCompleted = 1 WHERE id = :recommendationId")
    suspend fun markAsCompleted(recommendationId: Long)
    
    @Query("DELETE FROM ai_recommendations WHERE expiresAt < :now")
    suspend fun deleteExpiredRecommendations(now: Long = System.currentTimeMillis())
}

/**
 * Data Access Object for PerformanceAlert operations.
 */
@Dao
interface PerformanceAlertDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: PerformanceAlert): Long
    
    @Update
    suspend fun updateAlert(alert: PerformanceAlert)
    
    @Delete
    suspend fun deleteAlert(alert: PerformanceAlert)
    
    @Query("SELECT * FROM performance_alerts WHERE patientId = :patientId AND isDismissed = 0 ORDER BY createdAt DESC")
    fun getActiveAlertsByPatient(patientId: Long): Flow<List<PerformanceAlert>>
    
    @Query("SELECT * FROM performance_alerts WHERE isRead = 0 ORDER BY createdAt DESC")
    fun getUnreadAlerts(): Flow<List<PerformanceAlert>>
    
    @Query("SELECT COUNT(*) FROM performance_alerts WHERE isRead = 0")
    fun getUnreadAlertCount(): Flow<Int>
    
    @Query("UPDATE performance_alerts SET isRead = 1 WHERE id = :alertId")
    suspend fun markAsRead(alertId: Long)
    
    @Query("UPDATE performance_alerts SET isDismissed = 1 WHERE id = :alertId")
    suspend fun dismissAlert(alertId: Long)
}

/**
 * Data Access Object for NotificationItem operations.
 */
@Dao
interface NotificationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationItem): Long
    
    @Delete
    suspend fun deleteNotification(notification: NotificationItem)
    
    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY createdAt DESC")
    fun getNotificationsByUser(userId: Long): Flow<List<NotificationItem>>
    
    @Query("SELECT * FROM notifications WHERE userId = :userId AND isRead = 0 ORDER BY createdAt DESC")
    fun getUnreadNotifications(userId: Long): Flow<List<NotificationItem>>
    
    @Query("SELECT COUNT(*) FROM notifications WHERE userId = :userId AND isRead = 0")
    fun getUnreadCount(userId: Long): Flow<Int>
    
    @Query("UPDATE notifications SET isRead = 1 WHERE id = :notificationId")
    suspend fun markAsRead(notificationId: Long)
    
    @Query("UPDATE notifications SET isRead = 1 WHERE userId = :userId")
    suspend fun markAllAsRead(userId: Long)
    
    @Query("DELETE FROM notifications WHERE userId = :userId AND createdAt < :before")
    suspend fun deleteOldNotifications(userId: Long, before: Long)
}

/**
 * Data Access Object for Badge operations.
 */
@Dao
interface BadgeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: Badge): Long
    
    @Query("SELECT * FROM badges WHERE patientId = :patientId ORDER BY earnedAt DESC")
    fun getBadgesByPatient(patientId: Long): Flow<List<Badge>>
    
    @Query("SELECT * FROM badges WHERE patientId = :patientId AND badgeType = :type LIMIT 1")
    suspend fun getBadge(patientId: Long, type: BadgeType): Badge?
    
    @Query("SELECT COUNT(*) FROM badges WHERE patientId = :patientId")
    suspend fun getBadgeCount(patientId: Long): Int
}
