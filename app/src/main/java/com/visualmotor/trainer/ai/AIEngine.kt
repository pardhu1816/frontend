package com.visualmotor.trainer.ai

import com.visualmotor.trainer.data.model.*
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * AI Engine - Rule-based artificial intelligence for personalized training.
 * 
 * This engine analyzes patient performance data and provides:
 * - Difficulty adjustments
 * - Exercise recommendations
 * - Feedback messages
 * - Performance alerts for doctors
 * 
 * All logic is local and rule-based - no external API calls required.
 */
class AIEngine {
    
    companion object {
        // Thresholds for performance evaluation
        private const val EXCELLENT_ACCURACY = 0.90f
        private const val GOOD_ACCURACY = 0.75f
        private const val FAIR_ACCURACY = 0.60f
        private const val POOR_ACCURACY = 0.45f
        
        private const val EXCELLENT_REACTION_MS = 250L
        private const val GOOD_REACTION_MS = 400L
        private const val FAIR_REACTION_MS = 600L
        private const val POOR_REACTION_MS = 800L
        
        // Difficulty adjustment thresholds
        private const val INCREASE_DIFFICULTY_ACCURACY = 0.85f
        private const val DECREASE_DIFFICULTY_ACCURACY = 0.50f
        
        private const val SESSIONS_FOR_ADJUSTMENT = 3
        private const val MIN_DIFFICULTY = 1
        private const val MAX_DIFFICULTY = 10
        
        // Streak thresholds
        private const val MISSED_SESSION_DAYS = 2
        private const val STREAK_WARNING_THRESHOLD = 7
    }
    
    /**
     * Analyze a completed session and generate AI feedback.
     */
    fun analyzeSession(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>,
        patientProfile: PatientProfile
    ): AIFeedback {
        val rating = calculateRating(session)
        val strengths = identifyStrengths(session, recentSessions)
        val improvements = identifyImprovements(session, recentSessions)
        val difficultyAdjustment = calculateDifficultyAdjustment(session, recentSessions)
        val nextExercise = recommendNextExercise(session, recentSessions, patientProfile)
        val motivationalMessage = generateMotivationalMessage(rating, patientProfile.streakDays)
        val (shouldAlert, alertReason) = checkForAlerts(session, recentSessions, patientProfile)
        
        return AIFeedback(
            sessionId = session.id,
            overallRating = rating,
            feedbackMessage = generateFeedbackMessage(session, rating),
            strengths = strengths,
            areasToImprove = improvements,
            difficultyAdjustment = difficultyAdjustment,
            nextRecommendedExercise = nextExercise,
            motivationalMessage = motivationalMessage,
            shouldAlertDoctor = shouldAlert,
            alertReason = alertReason
        )
    }
    
    /**
     * Calculate the overall rating for a session.
     */
    private fun calculateRating(session: ExerciseSession): FeedbackRating {
        val accuracy = session.accuracy
        val reactionTime = session.averageReactionTimeMs
        
        // Weighted scoring: accuracy (60%) + reaction time (40%) for reaction exercises
        val score = when (session.exerciseType) {
            ExerciseType.REACTION_SPEED -> {
                val accuracyScore = accuracy * 0.4f
                val reactionScore = when {
                    reactionTime <= EXCELLENT_REACTION_MS -> 0.6f
                    reactionTime <= GOOD_REACTION_MS -> 0.45f
                    reactionTime <= FAIR_REACTION_MS -> 0.3f
                    reactionTime <= POOR_REACTION_MS -> 0.15f
                    else -> 0f
                }
                accuracyScore + reactionScore
            }
            else -> accuracy
        }
        
        return when {
            score >= EXCELLENT_ACCURACY -> FeedbackRating.EXCELLENT
            score >= GOOD_ACCURACY -> FeedbackRating.GOOD
            score >= FAIR_ACCURACY -> FeedbackRating.FAIR
            score >= POOR_ACCURACY -> FeedbackRating.NEEDS_IMPROVEMENT
            else -> FeedbackRating.CONCERNING
        }
    }
    
    /**
     * Identify strengths from the session.
     */
    private fun identifyStrengths(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>
    ): List<String> {
        val strengths = mutableListOf<String>()
        
        // Accuracy improvements
        val previousAccuracy = recentSessions
            .filter { it.exerciseType == session.exerciseType && it.id != session.id }
            .take(3)
            .map { it.accuracy }
            .average()
            .toFloat()
        
        if (previousAccuracy > 0 && session.accuracy > previousAccuracy * 1.1f) {
            strengths.add("Improved accuracy by ${((session.accuracy - previousAccuracy) * 100).toInt()}%")
        }
        
        if (session.accuracy >= EXCELLENT_ACCURACY) {
            strengths.add("Excellent precision in responses")
        }
        
        // Reaction time improvements
        if (session.exerciseType == ExerciseType.REACTION_SPEED) {
            val previousReaction = recentSessions
                .filter { it.exerciseType == ExerciseType.REACTION_SPEED && it.id != session.id }
                .take(3)
                .map { it.averageReactionTimeMs }
                .average()
                .toLong()
            
            if (previousReaction > 0 && session.averageReactionTimeMs < previousReaction * 0.9) {
                strengths.add("Faster reaction time than previous sessions")
            }
            
            if (session.averageReactionTimeMs <= EXCELLENT_REACTION_MS) {
                strengths.add("Outstanding reaction speed")
            }
        }
        
        // Completion
        if (session.isCompleted) {
            strengths.add("Session completed successfully")
        }
        
        // High score on difficult level
        if (session.difficultyLevel >= 7 && session.accuracy >= GOOD_ACCURACY) {
            strengths.add("Great performance at high difficulty")
        }
        
        return strengths.take(3)
    }
    
    /**
     * Identify areas that need improvement.
     */
    private fun identifyImprovements(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>
    ): List<String> {
        val improvements = mutableListOf<String>()
        
        // Low accuracy
        if (session.accuracy < FAIR_ACCURACY) {
            improvements.add("Focus on accuracy - take your time with each response")
        }
        
        // High miss rate
        val missRate = session.missedAttempts.toFloat() / max(session.totalAttempts, 1)
        if (missRate > 0.3f) {
            improvements.add("Try to reduce missed targets - stay focused")
        }
        
        // Slow reaction time
        if (session.exerciseType == ExerciseType.REACTION_SPEED && 
            session.averageReactionTimeMs > FAIR_REACTION_MS) {
            improvements.add("Work on quicker responses - anticipate the targets")
        }
        
        // Declining performance
        val previousAccuracy = recentSessions
            .filter { it.exerciseType == session.exerciseType && it.id != session.id }
            .take(3)
            .map { it.accuracy }
            .average()
            .toFloat()
        
        if (previousAccuracy > 0 && session.accuracy < previousAccuracy * 0.85f) {
            improvements.add("Performance dropped - consider taking a short break")
        }
        
        // Short session
        if (session.durationSeconds < 60) {
            improvements.add("Try to complete longer sessions for better training effect")
        }
        
        return improvements.take(3)
    }
    
    /**
     * Calculate difficulty adjustment based on recent performance.
     */
    private fun calculateDifficultyAdjustment(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>
    ): DifficultyAdjustment {
        // Get recent sessions of the same type
        val sametype = recentSessions
            .filter { it.exerciseType == session.exerciseType }
            .take(SESSIONS_FOR_ADJUSTMENT)
        
        if (sametype.size < SESSIONS_FOR_ADJUSTMENT) {
            // Not enough data - maintain current difficulty
            return DifficultyAdjustment.MAINTAIN
        }
        
        val averageAccuracy = (sametype.map { it.accuracy } + session.accuracy).average().toFloat()
        
        return when {
            averageAccuracy >= INCREASE_DIFFICULTY_ACCURACY -> DifficultyAdjustment.INCREASE
            averageAccuracy <= DECREASE_DIFFICULTY_ACCURACY -> DifficultyAdjustment.DECREASE
            else -> DifficultyAdjustment.MAINTAIN
        }
    }
    
    /**
     * Recommend the next exercise based on performance and goals.
     */
    private fun recommendNextExercise(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>,
        patientProfile: PatientProfile
    ): ExerciseType {
        // Count recent exercise types
        val exerciseCounts = ExerciseType.values().associateWith { type ->
            recentSessions.count { it.exerciseType == type }
        }
        
        // Find least practiced exercises
        val leastPracticed = exerciseCounts.entries
            .filter { it.key != session.exerciseType }
            .minByOrNull { it.value }?.key
        
        // Check which exercises need improvement
        val needsImprovement = recentSessions
            .groupBy { it.exerciseType }
            .filter { it.value.map { s -> s.accuracy }.average() < FAIR_ACCURACY }
            .keys
            .firstOrNull { it != session.exerciseType }
        
        // Prioritize based on therapy goals
        val goalRelatedExercise = patientProfile.therapyGoals.firstNotNullOfOrNull { goal ->
            when (goal) {
                TherapyGoal.IMPROVE_REACTION -> ExerciseType.REACTION_SPEED
                TherapyGoal.ENHANCE_COORDINATION -> ExerciseType.HAND_EYE_COORDINATION
                TherapyGoal.VISUAL_PROCESSING -> ExerciseType.COLOR_MATCHING
                TherapyGoal.MOTOR_CONTROL -> ExerciseType.OBJECT_TRACKING
                TherapyGoal.COGNITIVE_FUNCTION -> ExerciseType.SHAPE_IDENTIFICATION
            }.takeIf { it != session.exerciseType }
        }
        
        // Decision logic
        return when {
            needsImprovement != null -> needsImprovement
            leastPracticed != null && exerciseCounts[leastPracticed]!! < 3 -> leastPracticed
            goalRelatedExercise != null -> goalRelatedExercise
            else -> ExerciseType.values().filter { it != session.exerciseType }.random()
        }
    }
    
    /**
     * Generate a feedback message based on performance.
     */
    private fun generateFeedbackMessage(session: ExerciseSession, rating: FeedbackRating): String {
        val exerciseName = session.exerciseType.displayName
        val accuracy = (session.accuracy * 100).toInt()
        
        return when (rating) {
            FeedbackRating.EXCELLENT -> 
                "Outstanding performance in $exerciseName! You achieved $accuracy% accuracy. Keep up the excellent work!"
            FeedbackRating.GOOD -> 
                "Great job on $exerciseName! With $accuracy% accuracy, you're making solid progress."
            FeedbackRating.FAIR -> 
                "Good effort in $exerciseName. You achieved $accuracy% accuracy. A little more practice will help improve your results."
            FeedbackRating.NEEDS_IMPROVEMENT -> 
                "Your $exerciseName session shows room for improvement at $accuracy% accuracy. Don't give up - consistent practice leads to progress!"
            FeedbackRating.CONCERNING -> 
                "This $exerciseName session was challenging with $accuracy% accuracy. Consider trying a lower difficulty level to build confidence."
        }
    }
    
    /**
     * Generate a motivational message.
     */
    private fun generateMotivationalMessage(rating: FeedbackRating, streakDays: Int): String {
        val streakMessage = when {
            streakDays >= 30 -> "Amazing! You've maintained a $streakDays day streak! 🏆"
            streakDays >= 14 -> "Fantastic $streakDays day streak! You're dedicated! 🌟"
            streakDays >= 7 -> "Great work on your $streakDays day streak! 💪"
            streakDays >= 3 -> "Nice $streakDays day streak! Keep it going! 🔥"
            else -> ""
        }
        
        val encouragement = when (rating) {
            FeedbackRating.EXCELLENT -> "You're on fire! Your dedication is paying off."
            FeedbackRating.GOOD -> "You're doing great! Every session makes you stronger."
            FeedbackRating.FAIR -> "Progress takes time. You're doing better than you think!"
            FeedbackRating.NEEDS_IMPROVEMENT -> "Every expert was once a beginner. Keep practicing!"
            FeedbackRating.CONCERNING -> "Don't be discouraged. Tomorrow is a new opportunity!"
        }
        
        return if (streakMessage.isNotEmpty()) "$streakMessage $encouragement" else encouragement
    }
    
    /**
     * Check if doctor should be alerted about performance.
     */
    private fun checkForAlerts(
        session: ExerciseSession,
        recentSessions: List<ExerciseSession>,
        patientProfile: PatientProfile
    ): Pair<Boolean, String?> {
        // Very low accuracy
        if (session.accuracy < POOR_ACCURACY) {
            return true to "Patient achieved only ${(session.accuracy * 100).toInt()}% accuracy in ${session.exerciseType.displayName}"
        }
        
        // Consistent declining performance
        val recentOfSameType = recentSessions
            .filter { it.exerciseType == session.exerciseType }
            .take(5)
        
        if (recentOfSameType.size >= 3) {
            val accuracyTrend = recentOfSameType.mapIndexed { index, s -> index to s.accuracy }
            val isConsistentlyDeclining = accuracyTrend.zipWithNext().all { (a, b) -> a.second > b.second }
            
            if (isConsistentlyDeclining && recentOfSameType.last().accuracy < FAIR_ACCURACY) {
                return true to "Patient's accuracy in ${session.exerciseType.displayName} has been consistently declining over the last ${recentOfSameType.size} sessions"
            }
        }
        
        // Struggling with difficulty level
        if (session.difficultyLevel <= 2 && session.accuracy < FAIR_ACCURACY) {
            return true to "Patient is struggling even at the lowest difficulty levels"
        }
        
        return false to null
    }
    
    /**
     * Generate daily recommendations for a patient.
     */
    fun generateDailyRecommendations(
        patientProfile: PatientProfile,
        recentSessions: List<ExerciseSession>,
        therapyPlan: TherapyPlan?
    ): List<AIRecommendation> {
        val recommendations = mutableListOf<AIRecommendation>()
        val now = System.currentTimeMillis()
        
        // Check if any session was done today
        val todaySessions = recentSessions.filter { 
            it.startTime > now - 24 * 60 * 60 * 1000 
        }
        
        // Get exercise history and performance
        val exercisePerformance = recentSessions
            .groupBy { it.exerciseType }
            .mapValues { entry -> entry.value.map { it.accuracy }.average().toFloat() }
        
        // If therapy plan exists, prioritize plan exercises
        if (therapyPlan != null) {
            therapyPlan.exercisePrescriptions
                .filter { prescription ->
                    todaySessions.none { it.exerciseType == prescription.exerciseType }
                }
                .forEach { prescription ->
                    recommendations.add(
                        AIRecommendation(
                            patientId = patientProfile.id,
                            exerciseType = prescription.exerciseType,
                            recommendedDifficulty = prescription.recommendedDifficulty,
                            estimatedDurationMinutes = prescription.durationMinutes,
                            reason = "Part of your therapy plan - ${prescription.notes.ifEmpty { "recommended by your doctor" }}",
                            priority = RecommendationPriority.HIGH
                        )
                    )
                }
        }
        
        // Add exercises that need improvement
        exercisePerformance
            .filter { it.value < FAIR_ACCURACY }
            .forEach { (type, accuracy) ->
                if (recommendations.none { it.exerciseType == type }) {
                    recommendations.add(
                        AIRecommendation(
                            patientId = patientProfile.id,
                            exerciseType = type,
                            recommendedDifficulty = max(1, patientProfile.currentDifficultyLevel - 1),
                            estimatedDurationMinutes = 5,
                            reason = "Your ${type.displayName} accuracy (${(accuracy * 100).toInt()}%) could use some practice",
                            priority = RecommendationPriority.NORMAL
                        )
                    )
                }
            }
        
        // Add variety - exercises not done recently
        val notRecentlyDone = ExerciseType.values().filter { type ->
            recentSessions.take(10).none { it.exerciseType == type }
        }
        
        notRecentlyDone.forEach { type ->
            if (recommendations.none { it.exerciseType == type }) {
                recommendations.add(
                    AIRecommendation(
                        patientId = patientProfile.id,
                        exerciseType = type,
                        recommendedDifficulty = patientProfile.currentDifficultyLevel,
                        estimatedDurationMinutes = 5,
                        reason = "Try some ${type.displayName} to maintain variety in your training",
                        priority = RecommendationPriority.LOW
                    )
                )
            }
        }
        
        // Ensure at least one recommendation
        if (recommendations.isEmpty()) {
            val favoriteType = exercisePerformance.maxByOrNull { it.value }?.key 
                ?: ExerciseType.REACTION_SPEED
            
            recommendations.add(
                AIRecommendation(
                    patientId = patientProfile.id,
                    exerciseType = favoriteType,
                    recommendedDifficulty = min(MAX_DIFFICULTY, patientProfile.currentDifficultyLevel + 1),
                    estimatedDurationMinutes = 5,
                    reason = "Continue improving your ${favoriteType.displayName} skills",
                    priority = RecommendationPriority.NORMAL
                )
            )
        }
        
        return recommendations.sortedByDescending { it.priority.ordinal }.take(5)
    }
    
    /**
     * Calculate new difficulty level based on AI analysis.
     */
    fun calculateNewDifficulty(
        currentDifficulty: Int,
        adjustment: DifficultyAdjustment
    ): Int {
        return when (adjustment) {
            DifficultyAdjustment.INCREASE -> min(MAX_DIFFICULTY, currentDifficulty + 1)
            DifficultyAdjustment.DECREASE -> max(MIN_DIFFICULTY, currentDifficulty - 1)
            DifficultyAdjustment.MAINTAIN -> currentDifficulty
        }
    }
    
    /**
     * Generate alerts for missed sessions.
     */
    fun checkMissedSessions(
        patientProfile: PatientProfile,
        recentSessions: List<ExerciseSession>
    ): PerformanceAlert? {
        val now = System.currentTimeMillis()
        val lastSession = recentSessions.maxByOrNull { it.startTime }
        
        if (lastSession == null) {
            // No sessions at all
            return PerformanceAlert(
                patientId = patientProfile.id,
                alertType = AlertType.MISSED_SESSIONS,
                message = "Patient has not completed any training sessions yet",
                severity = AlertSeverity.INFO
            )
        }
        
        val daysSinceLastSession = (now - lastSession.startTime) / (24 * 60 * 60 * 1000)
        
        return when {
            daysSinceLastSession >= 7 -> PerformanceAlert(
                patientId = patientProfile.id,
                alertType = AlertType.MISSED_SESSIONS,
                message = "Patient has not trained for ${daysSinceLastSession.toInt()} days",
                severity = AlertSeverity.CRITICAL,
                relatedSessionId = lastSession.id
            )
            daysSinceLastSession >= 3 -> PerformanceAlert(
                patientId = patientProfile.id,
                alertType = AlertType.MISSED_SESSIONS,
                message = "Patient has not trained for ${daysSinceLastSession.toInt()} days",
                severity = AlertSeverity.WARNING,
                relatedSessionId = lastSession.id
            )
            else -> null
        }
    }
    
    /**
     * Check for badge achievements.
     */
    fun checkBadgeAchievements(
        patientProfile: PatientProfile,
        session: ExerciseSession,
        allSessions: List<ExerciseSession>,
        existingBadges: List<Badge>
    ): List<BadgeType> {
        val newBadges = mutableListOf<BadgeType>()
        val earnedTypes = existingBadges.map { it.badgeType }
        
        // First session badge
        if (allSessions.size == 1 && !earnedTypes.contains(BadgeType.FIRST_SESSION)) {
            newBadges.add(BadgeType.FIRST_SESSION)
        }
        
        // Streak badges
        if (patientProfile.streakDays >= 7 && !earnedTypes.contains(BadgeType.STREAK_7)) {
            newBadges.add(BadgeType.STREAK_7)
        }
        if (patientProfile.streakDays >= 30 && !earnedTypes.contains(BadgeType.STREAK_30)) {
            newBadges.add(BadgeType.STREAK_30)
        }
        
        // Accuracy badges
        if (session.accuracy >= 0.80f && !earnedTypes.contains(BadgeType.ACCURACY_80)) {
            newBadges.add(BadgeType.ACCURACY_80)
        }
        if (session.accuracy >= 0.95f && !earnedTypes.contains(BadgeType.ACCURACY_95)) {
            newBadges.add(BadgeType.ACCURACY_95)
        }
        
        // Speed demon badge
        if (session.exerciseType == ExerciseType.REACTION_SPEED &&
            session.averageReactionTimeMs < 300 &&
            !earnedTypes.contains(BadgeType.SPEED_DEMON)
        ) {
            newBadges.add(BadgeType.SPEED_DEMON)
        }
        
        // Consistency badges
        val completedCount = allSessions.count { it.isCompleted }
        if (completedCount >= 10 && !earnedTypes.contains(BadgeType.CONSISTENCY)) {
            newBadges.add(BadgeType.CONSISTENCY)
        }
        if (completedCount >= 50 && !earnedTypes.contains(BadgeType.DEDICATION)) {
            newBadges.add(BadgeType.DEDICATION)
        }
        
        // All-rounder badge
        val exerciseTypesCompleted = allSessions.map { it.exerciseType }.toSet()
        if (exerciseTypesCompleted.size >= ExerciseType.values().size && 
            !earnedTypes.contains(BadgeType.ALL_ROUNDER)
        ) {
            newBadges.add(BadgeType.ALL_ROUNDER)
        }
        
        return newBadges
    }
    
    /**
     * Generate a suggested therapy plan based on patient profile and performance.
     */
    fun generateSuggestedTherapyPlan(
        patientProfile: PatientProfile,
        recentSessions: List<ExerciseSession>
    ): TherapyPlan {
        val now = System.currentTimeMillis()
        val prescriptions = mutableListOf<ExercisePrescription>()
        
        // Analyze performance by exercise type
        val exercisePerformance = recentSessions
            .groupBy { it.exerciseType }
            .mapValues { entry -> entry.value.map { it.accuracy }.average().toFloat() }
        
        // Create prescriptions based on goals
        patientProfile.therapyGoals.forEachIndexed { index, goal ->
            val exerciseType = when (goal) {
                TherapyGoal.IMPROVE_REACTION -> ExerciseType.REACTION_SPEED
                TherapyGoal.ENHANCE_COORDINATION -> ExerciseType.HAND_EYE_COORDINATION
                TherapyGoal.VISUAL_PROCESSING -> ExerciseType.COLOR_MATCHING
                TherapyGoal.MOTOR_CONTROL -> ExerciseType.OBJECT_TRACKING
                TherapyGoal.COGNITIVE_FUNCTION -> ExerciseType.SHAPE_IDENTIFICATION
            }
            
            val currentPerformance = exercisePerformance[exerciseType] ?: 0.5f
            val recommendedDifficulty = when {
                currentPerformance >= 0.85f -> min(MAX_DIFFICULTY, patientProfile.currentDifficultyLevel + 2)
                currentPerformance >= 0.70f -> min(MAX_DIFFICULTY, patientProfile.currentDifficultyLevel + 1)
                currentPerformance >= 0.50f -> patientProfile.currentDifficultyLevel
                else -> max(MIN_DIFFICULTY, patientProfile.currentDifficultyLevel - 1)
            }
            
            prescriptions.add(
                ExercisePrescription(
                    exerciseType = exerciseType,
                    recommendedDifficulty = recommendedDifficulty,
                    durationMinutes = if (index == 0) 10 else 5,
                    frequencyPerWeek = if (index == 0) 5 else 3,
                    priority = index + 1,
                    notes = "Focus exercise for ${goal.displayName}"
                )
            )
        }
        
        // Add exercises for weak areas
        exercisePerformance
            .filter { it.value < 0.60f }
            .filter { entry -> prescriptions.none { it.exerciseType == entry.key } }
            .forEach { (type, _) ->
                prescriptions.add(
                    ExercisePrescription(
                        exerciseType = type,
                        recommendedDifficulty = max(1, patientProfile.currentDifficultyLevel - 2),
                        durationMinutes = 5,
                        frequencyPerWeek = 2,
                        priority = prescriptions.size + 1,
                        notes = "Remedial practice - needs improvement"
                    )
                )
            }
        
        return TherapyPlan(
            patientId = patientProfile.id,
            doctorId = null,
            title = "AI-Suggested Training Plan",
            description = "Personalized plan based on your performance data and therapy goals",
            startDate = now,
            endDate = now + 30L * 24 * 60 * 60 * 1000, // 30 days
            exercisePrescriptions = prescriptions,
            weeklyGoalSessions = 5,
            weeklyGoalMinutes = prescriptions.sumOf { it.durationMinutes * it.frequencyPerWeek },
            targetAccuracy = 0.80f,
            notes = "This plan was automatically generated and can be adjusted by your doctor",
            isAISuggested = true
        )
    }
}
