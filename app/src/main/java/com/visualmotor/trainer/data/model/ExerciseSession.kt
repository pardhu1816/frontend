package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Exercise session entity tracking individual training sessions.
 * Contains all metrics collected during a session.
 */
@Entity(
    tableName = "exercise_sessions",
    foreignKeys = [
        ForeignKey(
            entity = PatientProfile::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId"])]
)
data class ExerciseSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val exerciseType: ExerciseType,
    val difficultyLevel: Int, // 1-10
    val startTime: Long,
    val endTime: Long? = null,
    val durationSeconds: Int = 0,
    val isPaused: Boolean = false,
    val isCompleted: Boolean = false,
    val score: Int = 0,
    val accuracy: Float = 0f,
    val averageReactionTimeMs: Long = 0,
    val totalAttempts: Int = 0,
    val correctAttempts: Int = 0,
    val missedAttempts: Int = 0,
    val syncedToCloud: Boolean = false
)

/**
 * Enum representing different types of exercises available.
 */
enum class ExerciseType(val displayName: String, val description: String, val iconName: String) {
    REACTION_SPEED(
        "Reaction Speed",
        "Test and improve your reaction time by tapping targets as quickly as possible",
        "speed"
    ),
    COLOR_MATCHING(
        "Color Matching",
        "Match colors to enhance visual perception and cognitive processing",
        "palette"
    ),
    SHAPE_IDENTIFICATION(
        "Shape Identification",
        "Identify shapes to improve visual recognition and memory",
        "shapes"
    ),
    OBJECT_TRACKING(
        "Object Tracking",
        "Follow moving objects to enhance visual tracking abilities",
        "track"
    ),
    MEMORY_SEQUENCE(
        "Memory Sequence",
        "Remember and repeat sequences to boost short-term memory",
        "psychology"
    ),
    VISUAL_SCANNING(
        "Visual Scanning",
        "Scan the screen to find specific targets among distractors",
        "search"
    ),
    HAND_EYE_COORDINATION(
        "Hand-Eye Coordination",
        "Practice precise movements to improve motor control",
        "hand"
    ),
    CAMERA_EXERCISE(
        "Camera Exercise",
        "Use camera-based exercises for real-world motor training",
        "camera"
    )
}

/**
 * Session state for managing exercise flow.
 */
enum class SessionState {
    NOT_STARTED,
    IN_PROGRESS,
    PAUSED,
    COMPLETED
}
