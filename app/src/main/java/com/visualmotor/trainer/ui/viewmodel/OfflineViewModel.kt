package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.data.repository.ExerciseRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OfflineState(
    val isOfflineModeEnabled: Boolean = true,
    val downloadedCount: Int = 4,
    val totalCount: Int = 6,
    val storageUsedMb: Int = 45,
    val isDownloading: Boolean = false,
    val downloadProgress: Float = 0.67f,
    val downloadStatus: String = ""
)

class OfflineViewModel(
    private val exerciseRepository: ExerciseRepository
) : ViewModel() {

    private val _state = MutableStateFlow(OfflineState())
    val state: StateFlow<OfflineState> = _state.asStateFlow()

    fun toggleOfflineMode(enabled: Boolean) {
        _state.update { it.copy(isOfflineModeEnabled = enabled) }
    }

    fun downloadAllExercises() {
        if (_state.value.isDownloading) return

        viewModelScope.launch {
            _state.update { 
                it.copy(
                    isDownloading = true, 
                    downloadStatus = "Starting download...",
                    downloadProgress = 0.67f 
                ) 
            }

            // Simulate downloading remaining exercises
            val startCount = _state.value.downloadedCount
            val total = _state.value.totalCount
            
            for (i in (startCount + 1)..total) {
                _state.update { it.copy(downloadStatus = "Downloading exercise $i of $total...") }
                
                // Simulate network delay
                var progress = _state.value.downloadProgress
                val progressStep = (1.0f - 0.67f) / (total - startCount) / 5
                
                repeat(5) {
                    delay(500)
                    progress += progressStep
                    _state.update { it.copy(downloadProgress = progress.coerceAtMost(1.0f)) }
                }

                _state.update { 
                    it.copy(
                        downloadedCount = i,
                        storageUsedMb = it.storageUsedMb + (10..15).random()
                    ) 
                }
            }

            _state.update { 
                it.copy(
                    isDownloading = false, 
                    downloadProgress = 1.0f,
                    downloadStatus = "All exercises downloaded successfully!"
                ) 
            }
        }
    }
}
