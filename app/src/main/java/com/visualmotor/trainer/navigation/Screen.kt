package com.visualmotor.trainer.navigation

import com.visualmotor.trainer.data.model.ExerciseType

/**
 * Sealed class representing all navigation destinations in the app.
 * Provides type-safe navigation with arguments.
 */
sealed class Screen(val route: String) {
    
    // Authentication Screens
    object Splash : Screen("splash")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object OtpVerification : Screen("otp_verification/{phone}") {
        fun createRoute(phone: String) = "otp_verification/$phone"
    }
    object ForgotPassword : Screen("forgot_password")
    object RoleSelection : Screen("role_selection")
    object ProfileSetup : Screen("profile_setup")
    object MedicalConditionSelection : Screen("medical_conditions")
    object TherapyGoalSelection : Screen("therapy_goals")
    object PermissionsScreen : Screen("permissions")
    
    // Patient Screens
    object PatientDashboard : Screen("patient_dashboard")
    object TrainingCategories : Screen("training_categories")
    object ExerciseDetail : Screen("exercise/{exerciseType}") {
        fun createRoute(exerciseType: ExerciseType) = "exercise/${exerciseType.name}"
    }
    object ExerciseSession : Screen("exercise_session/{exerciseType}/{difficulty}") {
        fun createRoute(exerciseType: ExerciseType, difficulty: Int) = 
            "exercise_session/${exerciseType.name}/$difficulty"
    }
    object SessionPaused : Screen("session_paused/{sessionId}") {
        fun createRoute(sessionId: Long) = "session_paused/$sessionId"
    }
    object SessionSummary : Screen("session_summary/{sessionId}") {
        fun createRoute(sessionId: Long) = "session_summary/$sessionId"
    }
    object AIFeedback : Screen("ai_feedback/{sessionId}") {
        fun createRoute(sessionId: Long) = "ai_feedback/$sessionId"
    }
    object DailyProgress : Screen("daily_progress")
    object WeeklyProgress : Screen("weekly_progress")
    object AccuracyTrend : Screen("accuracy_trend")
    object ReactionTimeTrend : Screen("reaction_trend")
    object ExerciseHistory : Screen("exercise_history")
    object Gamification : Screen("gamification")
    object MissedSessionRecovery : Screen("missed_sessions")
    
    // Doctor Screens
    object DoctorDashboard : Screen("doctor_dashboard")
    object PatientList : Screen("patient_list")
    object PatientDetail : Screen("patient_detail/{patientId}") {
        fun createRoute(patientId: Long) = "patient_detail/$patientId"
    }
    object LiveProgressMonitoring : Screen("live_progress/{patientId}") {
        fun createRoute(patientId: Long) = "live_progress/$patientId"
    }
    object PerformanceComparison : Screen("performance_comparison")
    object TherapyPlanBuilder : Screen("therapy_plan_builder/{patientId}") {
        fun createRoute(patientId: Long) = "therapy_plan_builder/$patientId"
    }
    object AISuggestedPlanReview : Screen("ai_plan_review/{patientId}") {
        fun createRoute(patientId: Long) = "ai_plan_review/$patientId"
    }
    object DoctorNotes : Screen("doctor_notes/{patientId}") {
        fun createRoute(patientId: Long) = "doctor_notes/$patientId"
    }
    object PerformanceAlerts : Screen("performance_alerts")
    object GenerateReport : Screen("generate_report/{patientId}") {
        fun createRoute(patientId: Long) = "generate_report/$patientId"
    }
    
    // Settings Screens
    object Settings : Screen("settings")
    object NotificationSettings : Screen("notification_settings")
    object TrainingReminders : Screen("training_reminders")
    object AccessibilitySettings : Screen("accessibility_settings")
    object LanguageSelection : Screen("language_selection")
    object PrivacySettings : Screen("privacy_settings")
    object SecuritySettings : Screen("security_settings")
    object DeviceCalibration : Screen("device_calibration")
    object CalibrationProcess : Screen("calibration_process")
    object OfflineModeSettings : Screen("offline_mode")
    object FeedbackAndBugReport : Screen("feedback")
    object About : Screen("about")
    object Profile : Screen("profile")
    object EditProfile : Screen("edit_profile")
}

/**
 * Bottom navigation items for patient dashboard.
 */
enum class PatientBottomNavItem(
    val route: String,
    val title: String,
    val iconName: String
) {
    HOME(Screen.PatientDashboard.route, "Home", "home"),
    TRAINING(Screen.TrainingCategories.route, "Training", "fitness_center"),
    PROGRESS(Screen.DailyProgress.route, "Progress", "insights"),
    SETTINGS(Screen.Settings.route, "Settings", "settings")
}

/**
 * Drawer navigation items for doctor dashboard.
 */
enum class DoctorDrawerItem(
    val route: String,
    val title: String,
    val iconName: String
) {
    DASHBOARD(Screen.DoctorDashboard.route, "Dashboard", "dashboard"),
    PATIENTS(Screen.PatientList.route, "Patients", "people"),
    ALERTS(Screen.PerformanceAlerts.route, "Alerts", "notifications"),
    COMPARISON(Screen.PerformanceComparison.route, "Compare", "compare"),
    SETTINGS(Screen.Settings.route, "Settings", "settings")
}
