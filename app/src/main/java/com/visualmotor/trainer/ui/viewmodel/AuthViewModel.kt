package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * State for authentication screens.
 */
data class AuthState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentUser: User? = null,
    val isLoggedIn: Boolean = false,
    val selectedRole: UserRole? = null,
    val otpVerified: Boolean = false
)

/**
 * ViewModel for authentication flow.
 */
class AuthViewModel(
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state.asStateFlow()
    
    init {
        // Check login status on init
        viewModelScope.launch {
            userRepository.isLoggedIn.combine(userRepository.currentUserId) { loggedIn, userId ->
                loggedIn to userId
            }.collect { (loggedIn, userId) ->
                if (loggedIn && userId != null) {
                    val user = userRepository.getUserById(userId)
                    _state.update { it.copy(isLoggedIn = true, currentUser = user) }
                }
            }
        }
    }
    
    /**
     * Login with email and password.
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            userRepository.login(email, password)
                .onSuccess { user ->
                    _state.update { 
                        it.copy(isLoading = false, currentUser = user, isLoggedIn = true) 
                    }
                }
                .onFailure { error ->
                    _state.update { 
                        it.copy(isLoading = false, error = error.message) 
                    }
                }
        }
    }
    
    /**
     * Register new user.
     */
    fun signUp(
        email: String,
        password: String,
        fullName: String,
        phoneNumber: String,
        role: UserRole
    ) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            userRepository.registerUser(email, password, fullName, phoneNumber, role)
                .onSuccess { user ->
                    _state.update { 
                        it.copy(isLoading = false, currentUser = user, selectedRole = role) 
                    }
                }
                .onFailure { error ->
                    _state.update { 
                        it.copy(isLoading = false, error = error.message) 
                    }
                }
        }
    }
    
    /**
     * Verify OTP.
     */
    fun verifyOtp(otp: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            val userId = _state.value.currentUser?.id ?: return@launch
            
            userRepository.verifyOtp(userId, otp)
                .onSuccess {
                    _state.update { it.copy(isLoading = false, otpVerified = true) }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.message) }
                }
        }
    }
    
    /**
     * Set selected role.
     */
    fun selectRole(role: UserRole) {
        _state.update { it.copy(selectedRole = role) }
    }
    
    /**
     * Create patient profile.
     */
    fun createPatientProfile(
        age: Int,
        gender: Gender,
        medicalConditions: List<MedicalCondition>,
        therapyGoals: List<TherapyGoal>
    ) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            val userId = _state.value.currentUser?.id ?: return@launch
            
            userRepository.createPatientProfile(userId, age, gender, medicalConditions, therapyGoals)
                .onSuccess {
                    _state.update { it.copy(isLoading = false, isLoggedIn = true) }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.message) }
                }
        }
    }
    
    /**
     * Logout current user.
     */
    fun logout() {
        viewModelScope.launch {
            userRepository.logout()
            _state.update { AuthState() }
        }
    }
    
    /**
     * Clear error message.
     */
    fun clearError() {
        _state.update { it.copy(error = null) }
    }
}
