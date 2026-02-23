package com.visualmotor.trainer.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extension for DataStore
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

/**
 * DataStore preferences manager for app settings and user preferences.
 * Handles all non-database persistent data.
 */
class PreferencesManager(private val context: Context) {
    
    private val dataStore = context.dataStore
    
    companion object {
        // User session keys
        private val CURRENT_USER_ID = longPreferencesKey("current_user_id")
        private val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        private val USER_ROLE = stringPreferencesKey("user_role")
        private val API_TOKEN = stringPreferencesKey("api_token")
        private val SAVED_EMAIL = stringPreferencesKey("saved_email")
        private val SAVED_PASSWORD = stringPreferencesKey("saved_password")
        
        // App state keys
        private val IS_FIRST_LAUNCH = booleanPreferencesKey("is_first_launch")
        private val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        private val PERMISSIONS_GRANTED = booleanPreferencesKey("permissions_granted")
        
        // Settings keys
        private val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        private val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        private val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        private val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        private val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        private val DARK_MODE = booleanPreferencesKey("dark_mode")
        private val LANGUAGE = stringPreferencesKey("language")
        private val FONT_SIZE_SCALE = floatPreferencesKey("font_size_scale")
        private val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        private val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        private val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")

        // Offline mode
        private val OFFLINE_MODE = booleanPreferencesKey("offline_mode")
        private val LAST_SYNC_TIME = longPreferencesKey("last_sync_time")
        
        // Session data
        private val LAST_EXERCISE_TYPE = stringPreferencesKey("last_exercise_type")
        private val LAST_DIFFICULTY = intPreferencesKey("last_difficulty")
    }
    
    // User session
    val currentUserId: Flow<Long?> = dataStore.data.map { it[CURRENT_USER_ID] }
    val isLoggedIn: Flow<Boolean> = dataStore.data.map { it[IS_LOGGED_IN] ?: false }
    val userRole: Flow<String?> = dataStore.data.map { it[USER_ROLE] }
    val authToken: Flow<String?> = dataStore.data.map { it[API_TOKEN] }
    val savedEmail: Flow<String?> = dataStore.data.map { it[SAVED_EMAIL] }
    val savedPassword: Flow<String?> = dataStore.data.map { it[SAVED_PASSWORD] }
    
    suspend fun setCurrentUser(userId: Long, role: String, token: String? = null) {
        dataStore.edit { preferences ->
            preferences[CURRENT_USER_ID] = userId
            preferences[IS_LOGGED_IN] = true
            preferences[USER_ROLE] = role
            token?.let { preferences[API_TOKEN] = it }
        }
    }
    
    suspend fun saveCredentials(email: String, password: String) {
        dataStore.edit { preferences ->
            preferences[SAVED_EMAIL] = email
            preferences[SAVED_PASSWORD] = password
        }
    }
    
    suspend fun clearCurrentUser() {
        dataStore.edit { preferences ->
            preferences.remove(CURRENT_USER_ID)
            preferences[IS_LOGGED_IN] = false
            preferences.remove(USER_ROLE)
            preferences.remove(API_TOKEN)
        }
    }
    
    // App state
    val isFirstLaunch: Flow<Boolean> = dataStore.data.map { it[IS_FIRST_LAUNCH] ?: true }
    val onboardingCompleted: Flow<Boolean> = dataStore.data.map { it[ONBOARDING_COMPLETED] ?: false }
    val permissionsGranted: Flow<Boolean> = dataStore.data.map { it[PERMISSIONS_GRANTED] ?: false }
    
    suspend fun setFirstLaunchComplete() {
        dataStore.edit { it[IS_FIRST_LAUNCH] = false }
    }
    
    suspend fun setOnboardingCompleted() {
        dataStore.edit { it[ONBOARDING_COMPLETED] = true }
    }
    
    suspend fun setPermissionsGranted(granted: Boolean) {
        dataStore.edit { it[PERMISSIONS_GRANTED] = granted }
    }
    
    // Settings
    val notificationsEnabled: Flow<Boolean> = dataStore.data.map { it[NOTIFICATIONS_ENABLED] ?: true }
    val reminderHour: Flow<Int> = dataStore.data.map { it[REMINDER_HOUR] ?: 9 }
    val reminderMinute: Flow<Int> = dataStore.data.map { it[REMINDER_MINUTE] ?: 0 }
    val soundEnabled: Flow<Boolean> = dataStore.data.map { it[SOUND_ENABLED] ?: true }
    val vibrationEnabled: Flow<Boolean> = dataStore.data.map { it[VIBRATION_ENABLED] ?: true }
    val darkMode: Flow<Boolean> = dataStore.data.map { it[DARK_MODE] ?: false }
    val language: Flow<String> = dataStore.data.map { it[LANGUAGE] ?: "en" }
    val fontSizeScale: Flow<Float> = dataStore.data.map { it[FONT_SIZE_SCALE] ?: 1.0f }
    val highContrast: Flow<Boolean> = dataStore.data.map { it[HIGH_CONTRAST] ?: false }
    val reducedMotion: Flow<Boolean> = dataStore.data.map { it[REDUCED_MOTION] ?: false }
    val hapticFeedback: Flow<Boolean> = dataStore.data.map { it[HAPTIC_FEEDBACK] ?: true }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { it[NOTIFICATIONS_ENABLED] = enabled }
    }
    
    suspend fun setReminderTime(hour: Int, minute: Int) {
        dataStore.edit {
            it[REMINDER_HOUR] = hour
            it[REMINDER_MINUTE] = minute
        }
    }
    
    suspend fun setSoundEnabled(enabled: Boolean) {
        dataStore.edit { it[SOUND_ENABLED] = enabled }
    }
    
    suspend fun setVibrationEnabled(enabled: Boolean) {
        dataStore.edit { it[VIBRATION_ENABLED] = enabled }
    }
    
    suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { it[DARK_MODE] = enabled }
    }
    
    suspend fun setLanguage(lang: String) {
        dataStore.edit { it[LANGUAGE] = lang }
    }
    
    suspend fun setFontSizeScale(scale: Float) {
        dataStore.edit { it[FONT_SIZE_SCALE] = scale }
    }
    
    suspend fun setHighContrast(enabled: Boolean) {
        dataStore.edit { it[HIGH_CONTRAST] = enabled }
    }

    suspend fun setReducedMotion(enabled: Boolean) {
        dataStore.edit { it[REDUCED_MOTION] = enabled }
    }

    suspend fun setHapticFeedback(enabled: Boolean) {
        dataStore.edit { it[HAPTIC_FEEDBACK] = enabled }
    }
    
    // Offline mode
    val offlineMode: Flow<Boolean> = dataStore.data.map { it[OFFLINE_MODE] ?: false }
    val lastSyncTime: Flow<Long?> = dataStore.data.map { it[LAST_SYNC_TIME] }
    
    suspend fun setOfflineMode(enabled: Boolean) {
        dataStore.edit { it[OFFLINE_MODE] = enabled }
    }
    
    suspend fun setLastSyncTime(time: Long) {
        dataStore.edit { it[LAST_SYNC_TIME] = time }
    }
    
    // Session data
    val lastExerciseType: Flow<String?> = dataStore.data.map { it[LAST_EXERCISE_TYPE] }
    val lastDifficulty: Flow<Int> = dataStore.data.map { it[LAST_DIFFICULTY] ?: 1 }
    
    suspend fun setLastExercise(type: String, difficulty: Int) {
        dataStore.edit {
            it[LAST_EXERCISE_TYPE] = type
            it[LAST_DIFFICULTY] = difficulty
        }
    }
}
