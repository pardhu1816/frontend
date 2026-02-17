package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.data.local.PreferencesManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AccessibilityState(
    val fontScale: Float = 1.0f,
    val highContrast: Boolean = false,
    val reducedMotion: Boolean = false,
    val hapticFeedback: Boolean = true
)

class AccessibilityViewModel(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    val state: StateFlow<AccessibilityState> = combine(
        preferencesManager.fontSizeScale,
        preferencesManager.highContrast,
        preferencesManager.reducedMotion,
        preferencesManager.hapticFeedback,
    ) { fontScale, highContrast, reducedMotion, hapticFeedback ->
        AccessibilityState(
            fontScale = fontScale,
            highContrast = highContrast,
            reducedMotion = reducedMotion,
            hapticFeedback = hapticFeedback
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AccessibilityState()
    )

    fun setFontScale(scale: Float) {
        viewModelScope.launch {
            preferencesManager.setFontSizeScale(scale)
        }
    }

    fun setHighContrast(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setHighContrast(enabled)
        }
    }

    fun setReducedMotion(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setReducedMotion(enabled)
        }
    }

    fun setHapticFeedback(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setHapticFeedback(enabled)
        }
    }
}
