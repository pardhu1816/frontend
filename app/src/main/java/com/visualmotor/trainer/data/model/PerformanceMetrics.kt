package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Performance metrics entity for tracking patient progress over time.
 * Aggregates data from exercise sessions for analytics.
 */
@Entity(
    tableName = "performance_metrics",
    foreignKeys = [
        ForeignKey(
            entity = PatientProfile::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId", "date"], unique = true)]
)
data class PerformanceMetrics(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val date: Long, // Date timestamp (midnight of that day)
    val totalSessionsCompleted: Int = 0,
    val totalTimeSpentSeconds: Int = 0,
    val averageAccuracy: Float = 0f,
    val averageReactionTimeMs: Long = 0,
    val improvementPercentage: Float = 0f, // Compared to previous day
    val exerciseBreakdown: Map<ExerciseType, Int> = emptyMap(), // Sessions per exercise type
    val streakMaintained: Boolean = true,
    val aiDifficultyAdjustment: Int = 0 // -1, 0, or 1
)

/**
 * Weekly summary of patient performance for analytics.
 */
data class WeeklyPerformanceSummary(
    val weekStartDate: Long,
    val weekEndDate: Long,
    val totalSessions: Int,
    val totalTimeMinutes: Int,
    val averageAccuracy: Float,
    val averageReactionTime: Long,
    val improvementTrend: Float, // Percentage improvement over the week
    val mostImprovedExercise: ExerciseType?,
    val needsAttentionExercise: ExerciseType?,
    val dailyMetrics: List<PerformanceMetrics>
)

/**
 * Data point for trend charts.
 */
data class TrendDataPoint(
    val date: Long,
    val value: Float,
    val label: String = ""
)

/**
 * Exercise history item for display in lists.
 */
data class ExerciseHistoryItem(
    val sessionId: Long,
    val exerciseType: ExerciseType,
    val date: Long,
    val durationSeconds: Int,
    val accuracy: Float,
    val score: Int,
    val difficultyLevel: Int
)
