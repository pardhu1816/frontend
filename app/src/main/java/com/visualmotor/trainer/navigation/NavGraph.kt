package com.visualmotor.trainer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.visualmotor.trainer.data.model.ExerciseType
import com.visualmotor.trainer.ui.screens.auth.*
import com.visualmotor.trainer.ui.screens.doctor.*
import com.visualmotor.trainer.ui.screens.exercise.*
import com.visualmotor.trainer.ui.screens.patient.*
import com.visualmotor.trainer.ui.screens.settings.*
import com.visualmotor.trainer.ui.screens.exercise.TrainingCategoriesScreen as ExerciseTrainingCategoriesScreen

/**
 * Main navigation graph for the application.
 * Handles all navigation between screens with proper argument passing.
 */
@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // ============ AUTHENTICATION SCREENS ============
        
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToPatientDashboard = {
                    navController.navigate(Screen.PatientDashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToDoctorDashboard = {
                    navController.navigate(Screen.DoctorDashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                },
                onLoginSuccess = { isPatient ->
                    if (isPatient) {
                        navController.navigate(Screen.PatientDashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.DoctorDashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                }
            )
        }
        
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onSignUpSuccess = { _ ->
                    navController.navigate(Screen.RoleSelection.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onBack = { navController.popBackStack() },
                onResetSent = { 
                    // Link sent, usually user will go back to login
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onRoleSelected = { isPatient ->
                    navController.navigate(Screen.ProfileSetup.route)
                }
            )
        }
        
        composable(Screen.ProfileSetup.route) {
            ProfileSetupScreen(
                onContinue = {
                    navController.navigate(Screen.MedicalConditionSelection.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.MedicalConditionSelection.route) {
            MedicalConditionScreen(
                onContinue = {
                    navController.navigate(Screen.TherapyGoalSelection.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.TherapyGoalSelection.route) {
            TherapyGoalScreen(
                onContinue = {
                    navController.navigate(Screen.PermissionsScreen.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.PermissionsScreen.route) {
            PermissionsScreen(
                onPermissionsGranted = {
                    navController.navigate(Screen.PatientDashboard.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                },
                onSkip = {
                    navController.navigate(Screen.PatientDashboard.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                }
            )
        }
        
        // ============ PATIENT SCREENS ============
        
        composable(Screen.PatientDashboard.route) {
            PatientDashboardScreen(
                onNavigateToExercise = { type ->
                    navController.navigate(Screen.ExerciseDetail.createRoute(type))
                },
                onNavigateToTrainingCategories = {
                    navController.navigate(Screen.TrainingCategories.route)
                },
                onNavigateToProgress = {
                    navController.navigate(Screen.DailyProgress.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToGamification = {
                    navController.navigate(Screen.Gamification.route)
                }
            )
        }
        
        composable(Screen.TrainingCategories.route) {
            ExerciseTrainingCategoriesScreen(
                onExerciseSelected = { type ->
                    navController.navigate(Screen.ExerciseDetail.createRoute(type))
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(
            route = Screen.ExerciseDetail.route,
            arguments = listOf(navArgument("exerciseType") { type = NavType.StringType })
        ) { backStackEntry ->
            val typeString = backStackEntry.arguments?.getString("exerciseType") ?: ""
            val exerciseType = try { ExerciseType.valueOf(typeString) } catch (e: Exception) { ExerciseType.REACTION_SPEED }
            ExerciseDetailScreen(
                exerciseType = exerciseType,
                onStartExercise = { difficulty ->
                    navController.navigate(Screen.ExerciseSession.createRoute(exerciseType, difficulty))
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(
            route = Screen.ExerciseSession.route,
            arguments = listOf(
                navArgument("exerciseType") { type = NavType.StringType },
                navArgument("difficulty") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val typeString = backStackEntry.arguments?.getString("exerciseType") ?: ""
            val difficulty = backStackEntry.arguments?.getInt("difficulty") ?: 1
            val exerciseType = try { ExerciseType.valueOf(typeString) } catch (e: Exception) { ExerciseType.REACTION_SPEED }
            
            if (exerciseType == ExerciseType.SHAPE_IDENTIFICATION) {
                ShapeMatchingScreen(
                    onBack = { navController.popBackStack() },
                    onNextLevel = { /* Logic for next level */ },
                    onPause = { /* Logic for pause */ },
                    onRestart = { /* Logic for restart */ }
                )
            } else {
                ExerciseSessionScreen(
                    exerciseType = exerciseType,
                    difficulty = difficulty,
                    onSessionComplete = { sessionId ->
                        navController.navigate(Screen.SessionSummary.createRoute(sessionId)) {
                            popUpTo(Screen.ExerciseDetail.createRoute(exerciseType)) { inclusive = true }
                        }
                    },
                    onPause = { sessionId ->
                        navController.navigate(Screen.SessionPaused.createRoute(sessionId))
                    },
                    onExit = { navController.popBackStack() }
                )
            }
        }
        
        composable(
            route = Screen.SessionPaused.route,
            arguments = listOf(navArgument("sessionId") { type = NavType.LongType })
        ) { backStackEntry ->
            val sessionId = backStackEntry.arguments?.getLong("sessionId") ?: 0L
            SessionPausedScreen(
                sessionId = sessionId,
                onResume = { navController.popBackStack() },
                onEnd = {
                    navController.navigate(Screen.SessionSummary.createRoute(sessionId)) {
                        popUpTo(Screen.TrainingCategories.route)
                    }
                }
            )
        }
        
        composable(
            route = Screen.SessionSummary.route,
            arguments = listOf(navArgument("sessionId") { type = NavType.LongType })
        ) { backStackEntry ->
            val sessionId = backStackEntry.arguments?.getLong("sessionId") ?: 0L
            SessionSummaryScreen(
                sessionId = sessionId,
                onViewFeedback = {
                    navController.navigate(Screen.AIFeedback.createRoute(sessionId))
                },
                onContinueTraining = {
                    navController.navigate(Screen.TrainingCategories.route) {
                        popUpTo(Screen.PatientDashboard.route)
                    }
                },
                onGoHome = {
                    navController.navigate(Screen.PatientDashboard.route) {
                        popUpTo(Screen.PatientDashboard.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(
            route = Screen.AIFeedback.route,
            arguments = listOf(navArgument("sessionId") { type = NavType.LongType })
        ) { backStackEntry ->
            val sessionId = backStackEntry.arguments?.getLong("sessionId") ?: 0L
            AIFeedbackScreen(
                sessionId = sessionId,
                onDismiss = { navController.popBackStack() }
            )
        }
        
        composable(Screen.DailyProgress.route) {
            DailyProgressScreen(
                onNavigateToWeekly = {
                    navController.navigate(Screen.WeeklyProgress.route)
                },
                onNavigateToAccuracyTrend = {
                    navController.navigate(Screen.AccuracyTrend.route)
                },
                onNavigateToReactionTrend = {
                    navController.navigate(Screen.ReactionTimeTrend.route)
                },
                onNavigateToHistory = {
                    navController.navigate(Screen.ExerciseHistory.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.WeeklyProgress.route) {
            WeeklyProgressScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.AccuracyTrend.route) {
            AccuracyTrendScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.ReactionTimeTrend.route) {
            ReactionTimeTrendScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.ExerciseHistory.route) {
            ExerciseHistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Gamification.route) {
            GamificationScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.MissedSessionRecovery.route) {
            MissedSessionRecoveryScreen(
                onStartRecovery = { type ->
                    navController.navigate(Screen.ExerciseDetail.createRoute(type))
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ============ DOCTOR SCREENS ============

        composable(Screen.DoctorDashboard.route) {
            DoctorDashboardScreen(
                onNavigateToPatientList = {
                    navController.navigate(Screen.PatientList.route)
                },
                onNavigateToPatientDetail = { patientId ->
                    navController.navigate(Screen.PatientDetail.createRoute(patientId))
                },
                onNavigateToAlerts = {
                    navController.navigate(Screen.PerformanceAlerts.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.PatientList.route) {
            PatientListScreen(
                onPatientSelected = { patientId ->
                    navController.navigate(Screen.PatientDetail.createRoute(patientId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.PatientDetail.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            PatientDetailScreen(
                patientId = patientId,
                onNavigateToLiveProgress = {
                    navController.navigate(Screen.LiveProgressMonitoring.createRoute(patientId))
                },
                onNavigateToTherapyPlan = {
                    navController.navigate(Screen.TherapyPlanBuilder.createRoute(patientId))
                },
                onNavigateToNotes = {
                    navController.navigate(Screen.DoctorNotes.createRoute(patientId))
                },
                onNavigateToReport = {
                    navController.navigate(Screen.GenerateReport.createRoute(patientId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.LiveProgressMonitoring.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            LiveProgressScreen(
                patientId = patientId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.TherapyPlanBuilder.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            TherapyPlanBuilderScreen(
                patientId = patientId,
                onViewAISuggestion = {
                    navController.navigate(Screen.AISuggestedPlanReview.createRoute(patientId))
                },
                onPlanSaved = {
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.AISuggestedPlanReview.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            AISuggestedPlanScreen(
                patientId = patientId,
                onAccept = {
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.DoctorNotes.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            DoctorNotesScreen(
                patientId = patientId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PerformanceAlerts.route) {
            PerformanceAlertsScreen(
                onAlertClicked = { patientId ->
                    navController.navigate(Screen.PatientDetail.createRoute(patientId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PerformanceComparison.route) {
            PerformanceComparisonScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.GenerateReport.route,
            arguments = listOf(navArgument("patientId") { type = NavType.LongType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getLong("patientId") ?: 0L
            GenerateReportScreen(
                patientId = patientId,
                onBack = { navController.popBackStack() }
            )
        }

        // ============ SETTINGS SCREENS ============

        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateToNotifications = {
                    navController.navigate(Screen.NotificationSettings.route)
                },
                onNavigateToReminders = {
                    navController.navigate(Screen.TrainingReminders.route)
                },
                onNavigateToAccessibility = {
                    navController.navigate(Screen.AccessibilitySettings.route)
                },
                onNavigateToLanguage = {
                    navController.navigate(Screen.LanguageSelection.route)
                },
                onNavigateToPrivacy = {
                    navController.navigate(Screen.PrivacySettings.route)
                },
                onNavigateToSecurity = {
                    navController.navigate(Screen.SecuritySettings.route)
                },
                onNavigateToCalibration = {
                    navController.navigate(Screen.DeviceCalibration.route)
                },
                onNavigateToOfflineMode = {
                    navController.navigate(Screen.OfflineModeSettings.route)
                },
                onNavigateToFeedback = {
                    navController.navigate(Screen.FeedbackAndBugReport.route)
                },
                onNavigateToAbout = {
                    navController.navigate(Screen.About.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToEditProfile = {
                    navController.navigate(Screen.EditProfile.route)
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.NotificationSettings.route) {
            NotificationSettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.TrainingReminders.route) {
            TrainingRemindersScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.AccessibilitySettings.route) {
            AccessibilitySettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PrivacySettings.route) {
            PrivacySettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SecuritySettings.route) {
            SecuritySettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.DeviceCalibration.route) {
            DeviceCalibrationScreen(
                onNavigateToProcess = {
                    navController.navigate(Screen.CalibrationProcess.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.CalibrationProcess.route) {
            CalibrationProcessScreen(
                onCalibrationComplete = {
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.OfflineModeSettings.route) {
            OfflineModeScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.FeedbackAndBugReport.route) {
            FeedbackScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.About.route) {
            AboutScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateToEditProfile = {
                    navController.navigate(Screen.EditProfile.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.EditProfile.route) {
            EditProfileScreen(
                onProfileUpdated = {
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
