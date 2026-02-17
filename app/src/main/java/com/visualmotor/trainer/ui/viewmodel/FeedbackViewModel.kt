package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FeedbackState(
    val feedbackType: String = "Feedback",
    val message: String = "",
    val isSubmitting: Boolean = false,
    val submitSuccess: Boolean = false,
    val error: String? = null
)

class FeedbackViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FeedbackState())
    val state: StateFlow<FeedbackState> = _state.asStateFlow()

    fun onFeedbackTypeChange(type: String) {
        _state.update { it.copy(feedbackType = type) }
    }

    fun onMessageChange(message: String) {
        _state.update { it.copy(message = message) }
    }

    fun submitFeedback() {
        val message = _state.value.message
        if (message.isBlank()) return

        viewModelScope.launch {
            _state.update { it.copy(isSubmitting = true, error = null) }
            try {
                // Simulate network request
                delay(1500)
                
                // In a real app, we would send this to a backend or save to database
                // For now, we just simulate success
                _state.update { it.copy(isSubmitting = false, submitSuccess = true) }
            } catch (e: Exception) {
                _state.update { it.copy(isSubmitting = false, error = e.message ?: "Failed to submit feedback") }
            }
        }
    }

    fun resetSubmitSuccess() {
        _state.update { it.copy(submitSuccess = false, message = "") }
    }
}
