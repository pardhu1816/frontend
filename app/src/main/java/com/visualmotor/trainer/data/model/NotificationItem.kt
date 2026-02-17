package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Notification item entity for in-app notifications.
 */
@Entity(
    tableName = "notifications",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userId"])]
)
data class NotificationItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val title: String,
    val message: String,
    val type: NotificationType,
    val createdAt: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val actionType: NotificationAction? = null,
    val actionData: String? = null // JSON encoded action data
)

/**
 * Types of notifications in the app.
 */
enum class NotificationType(val displayName: String) {
    REMINDER("Training Reminder"),
    ACHIEVEMENT("Achievement"),
    AI_RECOMMENDATION("AI Recommendation"),
    DOCTOR_MESSAGE("Doctor Message"),
    STREAK_ALERT("Streak Alert"),
    PROGRESS_UPDATE("Progress Update"),
    SYSTEM("System")
}

/**
 * Possible actions when tapping a notification.
 */
enum class NotificationAction {
    OPEN_EXERCISE,
    OPEN_DASHBOARD,
    OPEN_ANALYTICS,
    OPEN_MESSAGES,
    OPEN_SETTINGS,
    NONE
}

/**
 * Training reminder settings.
 */
data class ReminderSettings(
    val isEnabled: Boolean = true,
    val reminderTimes: List<ReminderTime> = listOf(ReminderTime(9, 0)),
    val reminderDays: List<Int> = listOf(1, 2, 3, 4, 5, 6, 7), // 1 = Monday
    val message: String = "Time for your visual motor training!"
)

/**
 * Time for a reminder.
 */
data class ReminderTime(
    val hour: Int,
    val minute: Int
)

/**
 * Badge/achievement earned by patient.
 */
@Entity(
    tableName = "badges",
    foreignKeys = [
        ForeignKey(
            entity = PatientProfile::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId", "badgeType"], unique = true)]
)
data class Badge(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val badgeType: BadgeType,
    val earnedAt: Long = System.currentTimeMillis(),
    val level: Int = 1 // For badges with multiple levels (bronze, silver, gold)
)

/**
 * Types of badges that can be earned.
 */
enum class BadgeType(val displayName: String, val description: String) {
    FIRST_SESSION("First Steps", "Complete your first training session"),
    STREAK_7("Week Warrior", "Maintain a 7-day training streak"),
    STREAK_30("Monthly Master", "Maintain a 30-day training streak"),
    ACCURACY_80("Precision Player", "Achieve 80% accuracy in a session"),
    ACCURACY_95("Accuracy Ace", "Achieve 95% accuracy in a session"),
    SPEED_DEMON("Speed Demon", "Complete reaction speed exercise under 300ms average"),
    CONSISTENCY("Consistent Performer", "Complete 10 sessions"),
    DEDICATION("Dedicated Trainer", "Complete 50 sessions"),
    IMPROVER("Rising Star", "Improve accuracy by 20% in a week"),
    ALL_ROUNDER("All-Rounder", "Complete all exercise types")
}
