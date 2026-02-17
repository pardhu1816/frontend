package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the device calibration process.
 */
class CalibrationViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalibrationState())
    val state: StateFlow<CalibrationState> = _state

    private val calibrationPoints = listOf(
        Pair(0.1f, 0.1f), // Top-left
        Pair(0.9f, 0.1f), // Top-right
        Pair(0.5f, 0.5f), // Center
        Pair(0.1f, 0.9f), // Bottom-left
        Pair(0.9f, 0.9f)  // Bottom-right
    )

    init {
        viewModelScope.launch {
            _state.value = CalibrationState(message = "Get ready to calibrate...")
            delay(2000)
            startCalibration()
        }
    }

    private fun startCalibration() {
        viewModelScope.launch {
            calibrationPoints.forEachIndexed { index, point ->
                _state.value = state.value.copy(
                    message = "Tap the circle!",
                    currentPoint = point,
                    progress = (index.toFloat() / calibrationPoints.size)
                )
                delay(3000) // Time for user to tap
            }
            _state.value = state.value.copy(
                message = "Calibration complete!",
                currentPoint = null,
                progress = 1f,
                isFinished = true
            )
        }
    }

    fun onTargetTapped() {
        // In a real scenario, you'd record the tap coordinates
        // and compare them against the target point.
    }
}

/**
 * Data class representing the state of the calibration screen.
 */
data class CalibrationState(
    val message: String = "",
    val currentPoint: Pair<Float, Float>? = null, // Position of the calibration target (0-1 scale)
    val progress: Float = 0f,
    val isFinished: Boolean = false
)
