package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.visualmotor.trainer.ai.AIEngine
import com.visualmotor.trainer.data.repository.ExerciseRepository
import com.visualmotor.trainer.data.repository.TherapyRepository
import com.visualmotor.trainer.data.repository.UserRepository

/**
 * Factory for creating ViewModels with their required dependencies.
 * This resolves the crash when ViewModels with constructor arguments are accessed via the default provider.
 */
class ViewModelFactory(
    private val userRepository: UserRepository,
    private val exerciseRepository: ExerciseRepository,
    private val therapyRepository: TherapyRepository,
    private val aiEngine: AIEngine
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(userRepository) as T
            }
            modelClass.isAssignableFrom(ProfileViewModel::class.java) -> {
                ProfileViewModel(userRepository) as T
            }
            modelClass.isAssignableFrom(ExerciseSessionViewModel::class.java) -> {
                ExerciseSessionViewModel(exerciseRepository, userRepository, aiEngine) as T
            }
            modelClass.isAssignableFrom(OfflineViewModel::class.java) -> {
                OfflineViewModel(exerciseRepository) as T
            }
            modelClass.isAssignableFrom(FeedbackViewModel::class.java) -> {
                FeedbackViewModel(userRepository) as T
            }
            modelClass.isAssignableFrom(LanguageViewModel::class.java) -> {
                LanguageViewModel(com.visualmotor.trainer.VisualMotorTrainerApp.instance.preferencesManager) as T
            }
            modelClass.isAssignableFrom(AccessibilityViewModel::class.java) -> {
                AccessibilityViewModel(com.visualmotor.trainer.VisualMotorTrainerApp.instance.preferencesManager) as T
            }
            modelClass.isAssignableFrom(CalibrationViewModel::class.java) -> {
                CalibrationViewModel() as T
            }
            // Add other ViewModels here as needed (e.g., ProgressViewModel, DoctorViewModel)
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
