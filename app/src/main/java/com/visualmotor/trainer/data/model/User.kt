package com.visualmotor.trainer.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * User entity representing both patients and doctors in the system.
 * Role determines which screens and features are accessible.
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val email: String,
    val passwordHash: String,
    val fullName: String,
    val phoneNumber: String,
    val role: UserRole,
    val isVerified: Boolean = true, // Account is verified by default now
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis()
)

/**
 * Enum representing user roles in the application.
 */
enum class UserRole {
    PATIENT,
    DOCTOR
}

/**
 * Enum representing gender options for profile.
 */
enum class Gender {
    MALE,
    FEMALE,
    OTHER
}
