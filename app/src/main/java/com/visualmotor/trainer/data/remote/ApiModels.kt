package com.visualmotor.trainer.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Generic API response wrapper matching PHP backend format.
 */
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T?
)

// ============ AUTH ============

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val email: String,
    val password: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("phone_number") val phoneNumber: String,
    val role: String
)

data class ResetPasswordRequest(
    val email: String,
    @SerializedName("new_password") val newPassword: String
)

data class UserResponse(
    val id: Long,
    val email: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("phone_number") val phoneNumber: String,
    val role: String,
    @SerializedName("is_verified") val isVerified: Boolean,
    @SerializedName("api_token") val apiToken: String?,
    @SerializedName("created_at") val createdAt: Long,
    @SerializedName("last_login_at") val lastLoginAt: Long
)

// ============ PROFILES ============

data class PatientProfileRequest(
    @SerializedName("user_id") val userId: Long,
    val age: Int,
    val gender: String,
    @SerializedName("medical_conditions") val medicalConditions: List<String>,
    @SerializedName("therapy_goals") val therapyGoals: List<String>
)

data class PatientProfileResponse(
    val id: Long,
    @SerializedName("user_id") val userId: Long,
    val age: Int,
    val gender: String,
    @SerializedName("medical_conditions") val medicalConditions: List<String>,
    @SerializedName("therapy_goals") val therapyGoals: List<String>,
    @SerializedName("current_difficulty_level") val currentDifficultyLevel: Int,
    @SerializedName("assigned_doctor_id") val assignedDoctorId: Long?,
    @SerializedName("streak_days") val streakDays: Int,
    @SerializedName("total_sessions") val totalSessions: Int,
    @SerializedName("average_accuracy") val averageAccuracy: Float,
    @SerializedName("last_session_date") val lastSessionDate: Long?,
    @SerializedName("profile_image_url") val profileImageUrl: String?,
    val notes: String?
)

data class DoctorProfileRequest(
    @SerializedName("user_id") val userId: Long,
    val specialization: String,
    @SerializedName("license_number") val licenseNumber: String,
    @SerializedName("hospital_affiliation") val hospitalAffiliation: String,
    @SerializedName("years_of_experience") val yearsOfExperience: Int
)

data class DoctorProfileResponse(
    val id: Long,
    @SerializedName("user_id") val userId: Long,
    val specialization: String,
    @SerializedName("license_number") val licenseNumber: String,
    @SerializedName("hospital_affiliation") val hospitalAffiliation: String,
    @SerializedName("years_of_experience") val yearsOfExperience: Int,
    @SerializedName("patient_count") val patientCount: Int,
    @SerializedName("profile_image_url") val profileImageUrl: String?,
    val bio: String?
)

// ============ SESSIONS ============

data class SessionRequest(
    @SerializedName("patient_id") val patientId: Long,
    @SerializedName("exercise_type") val exerciseType: String,
    @SerializedName("difficulty_level") val difficultyLevel: Int,
    @SerializedName("start_time") val startTime: Long,
    @SerializedName("end_time") val endTime: Long? = null,
    @SerializedName("duration_seconds") val durationSeconds: Int = 0,
    @SerializedName("is_paused") val isPaused: Boolean = false,
    @SerializedName("is_completed") val isCompleted: Boolean = false,
    val score: Int = 0,
    val accuracy: Float = 0f,
    @SerializedName("average_reaction_time_ms") val averageReactionTimeMs: Long = 0,
    @SerializedName("total_attempts") val totalAttempts: Int = 0,
    @SerializedName("correct_attempts") val correctAttempts: Int = 0,
    @SerializedName("missed_attempts") val missedAttempts: Int = 0
)

data class SessionResponse(
    val id: Long,
    @SerializedName("patient_id") val patientId: Long,
    @SerializedName("exercise_type") val exerciseType: String,
    @SerializedName("difficulty_level") val difficultyLevel: Int,
    @SerializedName("start_time") val startTime: Long,
    @SerializedName("end_time") val endTime: Long?,
    @SerializedName("duration_seconds") val durationSeconds: Int,
    @SerializedName("is_paused") val isPaused: Int,
    @SerializedName("is_completed") val isCompleted: Int,
    val score: Int,
    val accuracy: Float,
    @SerializedName("average_reaction_time_ms") val averageReactionTimeMs: Long,
    @SerializedName("total_attempts") val totalAttempts: Int,
    @SerializedName("correct_attempts") val correctAttempts: Int,
    @SerializedName("missed_attempts") val missedAttempts: Int,
    @SerializedName("synced_to_cloud") val syncedToCloud: Int
)

// ============ THERAPY ============

data class TherapyPlanRequest(
    @SerializedName("patient_id") val patientId: Long,
    @SerializedName("doctor_id") val doctorId: Long? = null,
    val title: String,
    val description: String = "",
    @SerializedName("start_date") val startDate: Long,
    @SerializedName("end_date") val endDate: Long? = null,
    @SerializedName("exercise_prescriptions") val exercisePrescriptions: List<Map<String, Any>>,
    @SerializedName("weekly_goal_sessions") val weeklyGoalSessions: Int = 5,
    @SerializedName("weekly_goal_minutes") val weeklyGoalMinutes: Int = 60,
    @SerializedName("target_accuracy") val targetAccuracy: Float = 0.8f,
    val notes: String = "",
    @SerializedName("is_ai_suggested") val isAiSuggested: Boolean = false
)

data class DoctorNoteRequest(
    @SerializedName("patient_id") val patientId: Long,
    @SerializedName("doctor_id") val doctorId: Long? = null,
    val content: String,
    @SerializedName("is_private") val isPrivate: Boolean = false,
    val category: String = "GENERAL"
)

// ============ ALERTS ============

data class AlertRequest(
    @SerializedName("patient_id") val patientId: Long,
    @SerializedName("alert_type") val alertType: String,
    val message: String,
    val severity: String,
    @SerializedName("related_session_id") val relatedSessionId: Long? = null
)

data class AlertUpdateRequest(
    val id: Long,
    @SerializedName("is_read") val isRead: Boolean? = null,
    @SerializedName("is_dismissed") val isDismissed: Boolean? = null
)

// ============ PATIENT LIST (for doctors) ============

data class PatientListResponse(
    val id: Long,
    @SerializedName("user_id") val userId: Long,
    @SerializedName("full_name") val fullName: String,
    val email: String,
    val age: Int,
    @SerializedName("medical_conditions") val medicalConditions: List<String>,
    @SerializedName("average_accuracy") val averageAccuracy: Float,
    @SerializedName("streak_days") val streakDays: Int,
    @SerializedName("last_session_date") val lastSessionDate: Long?
)
