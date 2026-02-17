package com.visualmotor.trainer.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.visualmotor.trainer.data.model.*

/**
 * Main Room database for the Visual Motor Trainer application.
 * Contains all entities and provides access to DAOs.
 */
@Database(
    entities = [
        User::class,
        PatientProfile::class,
        DoctorProfile::class,
        ExerciseSession::class,
        PerformanceMetrics::class,
        TherapyPlan::class,
        DoctorNote::class,
        AIRecommendation::class,
        PerformanceAlert::class,
        NotificationItem::class,
        Badge::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun patientProfileDao(): PatientProfileDao
    abstract fun doctorProfileDao(): DoctorProfileDao
    abstract fun exerciseSessionDao(): ExerciseSessionDao
    abstract fun performanceMetricsDao(): PerformanceMetricsDao
    abstract fun therapyPlanDao(): TherapyPlanDao
    abstract fun doctorNoteDao(): DoctorNoteDao
    abstract fun aiRecommendationDao(): AIRecommendationDao
    abstract fun performanceAlertDao(): PerformanceAlertDao
    abstract fun notificationDao(): NotificationDao
    abstract fun badgeDao(): BadgeDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        /**
         * Get the singleton database instance.
         * Uses double-checked locking for thread safety.
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "visual_motor_trainer_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
