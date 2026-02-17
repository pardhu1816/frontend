package com.visualmotor.trainer.data.local

import androidx.room.TypeConverter
import com.visualmotor.trainer.data.model.*

/**
 * Type converters for Room database to handle complex types.
 */
class Converters {
    
    // UserRole converters
    @TypeConverter
    fun fromUserRole(role: UserRole): String = role.name
    
    @TypeConverter
    fun toUserRole(value: String): UserRole = UserRole.valueOf(value)
    
    // Gender converters
    @TypeConverter
    fun fromGender(gender: Gender): String = gender.name
    
    @TypeConverter
    fun toGender(value: String): Gender = Gender.valueOf(value)
    
    // MedicalCondition list converters
    @TypeConverter
    fun fromMedicalConditions(conditions: List<MedicalCondition>): String =
        conditions.joinToString(",") { it.name }
    
    @TypeConverter
    fun toMedicalConditions(value: String): List<MedicalCondition> =
        if (value.isEmpty()) emptyList()
        else value.split(",").map { MedicalCondition.valueOf(it) }
    
    // TherapyGoal list converters
    @TypeConverter
    fun fromTherapyGoals(goals: List<TherapyGoal>): String =
        goals.joinToString(",") { it.name }
    
    @TypeConverter
    fun toTherapyGoals(value: String): List<TherapyGoal> =
        if (value.isEmpty()) emptyList()
        else value.split(",").map { TherapyGoal.valueOf(it) }
    
    // ExerciseType converters
    @TypeConverter
    fun fromExerciseType(type: ExerciseType): String = type.name
    
    @TypeConverter
    fun toExerciseType(value: String): ExerciseType = ExerciseType.valueOf(value)
    
    // Exercise breakdown map converters
    @TypeConverter
    fun fromExerciseBreakdown(map: Map<ExerciseType, Int>): String =
        map.entries.joinToString(";") { "${it.key.name}:${it.value}" }
    
    @TypeConverter
    fun toExerciseBreakdown(value: String): Map<ExerciseType, Int> =
        if (value.isEmpty()) emptyMap()
        else value.split(";").associate {
            val parts = it.split(":")
            ExerciseType.valueOf(parts[0]) to parts[1].toInt()
        }
    
    // ExercisePrescription list converters
    @TypeConverter
    fun fromExercisePrescriptions(prescriptions: List<ExercisePrescription>): String =
        prescriptions.joinToString("||") { p ->
            "${p.exerciseType.name}|${p.recommendedDifficulty}|${p.durationMinutes}|${p.frequencyPerWeek}|${p.priority}|${p.notes}"
        }
    
    @TypeConverter
    fun toExercisePrescriptions(value: String): List<ExercisePrescription> =
        if (value.isEmpty()) emptyList()
        else value.split("||").map { entry ->
            val parts = entry.split("|")
            ExercisePrescription(
                exerciseType = ExerciseType.valueOf(parts[0]),
                recommendedDifficulty = parts[1].toInt(),
                durationMinutes = parts[2].toInt(),
                frequencyPerWeek = parts[3].toInt(),
                priority = parts[4].toInt(),
                notes = parts.getOrElse(5) { "" }
            )
        }
    
    // NoteCategory converters
    @TypeConverter
    fun fromNoteCategory(category: NoteCategory): String = category.name
    
    @TypeConverter
    fun toNoteCategory(value: String): NoteCategory = NoteCategory.valueOf(value)
    
    // RecommendationPriority converters
    @TypeConverter
    fun fromRecommendationPriority(priority: RecommendationPriority): String = priority.name
    
    @TypeConverter
    fun toRecommendationPriority(value: String): RecommendationPriority = 
        RecommendationPriority.valueOf(value)
    
    // AlertType converters
    @TypeConverter
    fun fromAlertType(type: AlertType): String = type.name
    
    @TypeConverter
    fun toAlertType(value: String): AlertType = AlertType.valueOf(value)
    
    // AlertSeverity converters
    @TypeConverter
    fun fromAlertSeverity(severity: AlertSeverity): String = severity.name
    
    @TypeConverter
    fun toAlertSeverity(value: String): AlertSeverity = AlertSeverity.valueOf(value)
    
    // NotificationType converters
    @TypeConverter
    fun fromNotificationType(type: NotificationType): String = type.name
    
    @TypeConverter
    fun toNotificationType(value: String): NotificationType = NotificationType.valueOf(value)
    
    // NotificationAction converters
    @TypeConverter
    fun fromNotificationAction(action: NotificationAction?): String? = action?.name
    
    @TypeConverter
    fun toNotificationAction(value: String?): NotificationAction? = 
        value?.let { NotificationAction.valueOf(it) }
    
    // BadgeType converters
    @TypeConverter
    fun fromBadgeType(type: BadgeType): String = type.name
    
    @TypeConverter
    fun toBadgeType(value: String): BadgeType = BadgeType.valueOf(value)
}
