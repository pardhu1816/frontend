package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Therapy plan entity created by doctors for patients.
 * Contains structured exercise prescriptions and goals.
 */
@Entity(
    tableName = "therapy_plans",
    foreignKeys = [
        ForeignKey(
            entity = PatientProfile::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = DoctorProfile::class,
            parentColumns = ["id"],
            childColumns = ["doctorId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["patientId"]), Index(value = ["doctorId"])]
)
data class TherapyPlan(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val doctorId: Long?,
    val title: String,
    val description: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val startDate: Long,
    val endDate: Long?,
    val isActive: Boolean = true,
    val exercisePrescriptions: List<ExercisePrescription>,
    val weeklyGoalSessions: Int = 5,
    val weeklyGoalMinutes: Int = 60,
    val targetAccuracy: Float = 0.8f,
    val notes: String = "",
    val isAISuggested: Boolean = false
)

/**
 * Individual exercise prescription within a therapy plan.
 */
data class ExercisePrescription(
    val exerciseType: ExerciseType,
    val recommendedDifficulty: Int, // 1-10
    val durationMinutes: Int,
    val frequencyPerWeek: Int,
    val priority: Int, // 1 = highest priority
    val notes: String = ""
)

/**
 * Doctor's note attached to a patient's record.
 */
@Entity(
    tableName = "doctor_notes",
    foreignKeys = [
        ForeignKey(
            entity = PatientProfile::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = DoctorProfile::class,
            parentColumns = ["id"],
            childColumns = ["doctorId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["patientId"]), Index(value = ["doctorId"])]
)
data class DoctorNote(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val doctorId: Long?,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isPrivate: Boolean = false, // Only visible to doctor if true
    val category: NoteCategory = NoteCategory.GENERAL
)

/**
 * Categories for doctor notes.
 */
enum class NoteCategory(val displayName: String) {
    GENERAL("General"),
    PROGRESS("Progress"),
    CONCERN("Concern"),
    RECOMMENDATION("Recommendation"),
    APPOINTMENT("Appointment")
}
