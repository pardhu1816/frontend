package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Doctor profile containing professional information.
 * Links to User entity via userId foreign key.
 */
@Entity(
    tableName = "doctor_profiles",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userId"], unique = true)]
)
data class DoctorProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val specialization: String,
    val licenseNumber: String,
    val hospitalAffiliation: String,
    val yearsOfExperience: Int,
    val patientCount: Int = 0,
    val profileImageUrl: String? = null,
    val bio: String = ""
)

/**
 * Data class representing basic patient info for doctor's patient list.
 */
data class PatientListItem(
    val patientId: Long,
    val userId: Long,
    val fullName: String,
    val age: Int,
    val medicalConditions: List<MedicalCondition>,
    val lastSessionDate: Long?,
    val averageAccuracy: Float,
    val streakDays: Int,
    val hasAlert: Boolean = false
)
