package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * State for profile and edit profile screens.
 */
data class ProfileState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val patientProfile: PatientProfile? = null,
    val doctorProfile: DoctorProfile? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for Profile and Edit Profile functionality.
 */
class ProfileViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    init {
        loadProfile()
    }

    /**
     * Load current user and their profile (patient or doctor).
     */
    fun loadProfile() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                userRepository.currentUserId.first()?.let { userId ->
                    val user = userRepository.getUserById(userId)
                    val patientProfile = userRepository.getPatientProfile(userId)
                    val doctorProfile = userRepository.getDoctorProfile(userId)

                    _state.update {
                        it.copy(
                            isLoading = false,
                            user = user,
                            patientProfile = patientProfile,
                            doctorProfile = doctorProfile
                        )
                    }
                } ?: run {
                    _state.update { it.copy(isLoading = false, error = "User not logged in") }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    /**
     * Update user and profile data.
     */
    fun updateProfile(
        fullName: String,
        phoneNumber: String,
        age: Int? = null,
        gender: Gender? = null,
        specialization: String? = null,
        hospitalAffiliation: String? = null
    ) {
        viewModelScope.launch {
            _state.update { it.copy(isSaving = true, error = null, saveSuccess = false) }
            try {
                val currentUser = _state.value.user ?: return@launch
                
                // Update User entity
                userRepository.updateUser(currentUser.copy(fullName = fullName, phoneNumber = phoneNumber))
                
                val currentPatient = _state.value.patientProfile
                if (currentPatient != null && age != null && gender != null) {
                    userRepository.updatePatientProfile(
                        currentPatient.copy(age = age, gender = gender)
                    )
                }

                // Update Doctor profile if applicable
                val currentDoctor = _state.value.doctorProfile
                if (currentDoctor != null && specialization != null && hospitalAffiliation != null) {
                    userRepository.updateDoctorProfile(
                        currentDoctor.copy(
                            specialization = specialization,
                            hospitalAffiliation = hospitalAffiliation
                        )
                    )
                }

                _state.update { it.copy(isSaving = false, saveSuccess = true) }
                loadProfile() // Refresh data
            } catch (e: Exception) {
                _state.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }
    
    fun resetSaveSuccess() {
        _state.update { it.copy(saveSuccess = false) }
    }
}
