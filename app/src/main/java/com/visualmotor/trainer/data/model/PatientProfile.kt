package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Patient profile containing medical and therapy information.
 * Links to User entity via userId foreign key.
 */
@Entity(
    tableName = "patient_profiles",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userId"], unique = true)]
)
data class PatientProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val age: Int,
    val gender: Gender,
    val medicalConditions: List<MedicalCondition>,
    val therapyGoals: List<TherapyGoal>,
    val currentDifficultyLevel: Int = 1, // 1-10 scale
    val assignedDoctorId: Long? = null,
    val streakDays: Int = 0,
    val totalSessions: Int = 0,
    val averageAccuracy: Float = 0f,
    val lastSessionDate: Long? = null,
    val profileImageUrl: String? = null,
    val notes: String = ""
)

/**
 * Enum representing various medical conditions the app supports.
 */
enum class MedicalCondition(val displayName: String) {
    STROKE_RECOVERY("Stroke Recovery"),
    PARKINSONS("Parkinson's Disease"),
    CEREBRAL_PALSY("Cerebral Palsy"),
    TRAUMATIC_BRAIN_INJURY("Traumatic Brain Injury"),
    MOTOR_SKILL_DELAY("Motor Skill Development Delay"),
    VISUAL_IMPAIRMENT("Visual Impairment"),
    GENERAL_COORDINATION("General Coordination Improvement")
}

/**
 * Enum representing therapy goals patients can select.
 */
enum class TherapyGoal(val displayName: String) {
    IMPROVE_REACTION("Improve Reaction Speed"),
    ENHANCE_COORDINATION("Enhance Hand-Eye Coordination"),
    VISUAL_PROCESSING("Visual Processing Training"),
    MOTOR_CONTROL("Fine Motor Control"),
    COGNITIVE_FUNCTION("Cognitive Function Enhancement")
}
