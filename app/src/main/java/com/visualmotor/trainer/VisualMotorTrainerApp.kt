package com.visualmotor.trainer

import android.app.Application
import com.visualmotor.trainer.ai.AIEngine
import com.visualmotor.trainer.data.local.AppDatabase
import com.visualmotor.trainer.data.local.PreferencesManager
import com.visualmotor.trainer.data.remote.RetrofitClient
import com.visualmotor.trainer.data.repository.ExerciseRepository
import com.visualmotor.trainer.data.repository.TherapyRepository
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Application class for Visual Motor Trainer.
 * Initializes app-wide dependencies including API service.
 */
class VisualMotorTrainerApp : Application() {

    // Application-scoped coroutine scope
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    
    // Lazy initialization of database
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }
    
    // Repository singletons
    val preferencesManager by lazy { PreferencesManager(this) }

    // API Service
    val apiService by lazy { RetrofitClient.apiService }
    
    val userRepository by lazy {
        UserRepository(
            database.userDao(),
            database.patientProfileDao(),
            database.doctorProfileDao(),
            preferencesManager,
            apiService,
            this
        )
    }
    
    val exerciseRepository by lazy {
        ExerciseRepository(
            database.exerciseSessionDao(),
            database.performanceMetricsDao(),
            database.patientProfileDao(),
            database.badgeDao()
        )
    }
    
    val therapyRepository by lazy {
        TherapyRepository(
            database.therapyPlanDao(),
            database.doctorNoteDao(),
            database.aiRecommendationDao(),
            database.performanceAlertDao()
        )
    }
    
    val aiEngine by lazy { AIEngine() }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // Restore auth token from saved preferences
        appScope.launch {
            userRepository.restoreAuthToken()
        }
    }
    
    companion object {
        lateinit var instance: VisualMotorTrainerApp
            private set
    }
}
