package com.visualmotor.trainer.data.remote

import retrofit2.Response
import retrofit2.http.*

/**
 * Retrofit API service interface matching the PHP backend endpoints.
 */
interface ApiService {

    // ============ AUTH ============

    @POST("auth/register.php")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<UserResponse>>

    @POST("auth/login.php")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<UserResponse>>

    @POST("auth/reset_password.php")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<ApiResponse<Any>>

    // ============ PATIENT PROFILE ============

    @POST("profiles/patient.php")
    suspend fun createPatientProfile(@Body request: PatientProfileRequest): Response<ApiResponse<PatientProfileResponse>>

    @GET("profiles/patient.php")
    suspend fun getPatientProfile(@Query("user_id") userId: Long): Response<ApiResponse<PatientProfileResponse>>


    @PUT("profiles/patient.php")
    suspend fun updatePatientProfile(@Body request: PatientProfileRequest): Response<ApiResponse<PatientProfileResponse>>

    // ============ DOCTOR PROFILE ============

    @POST("profiles/doctor.php")
    suspend fun createDoctorProfile(@Body request: DoctorProfileRequest): Response<ApiResponse<DoctorProfileResponse>>

    @GET("profiles/doctor.php")
    suspend fun getDoctorProfile(@Query("user_id") userId: Long): Response<ApiResponse<DoctorProfileResponse>>

    @PUT("profiles/doctor.php")
    suspend fun updateDoctorProfile(@Body request: DoctorProfileRequest): Response<ApiResponse<DoctorProfileResponse>>

    // ============ EXERCISE SESSIONS ============

    @POST("sessions/sessions.php")
    suspend fun createSession(@Body request: SessionRequest): Response<ApiResponse<SessionResponse>>

    @GET("sessions/sessions.php")
    suspend fun getSessions(
        @Query("patient_id") patientId: Long,
        @Query("limit") limit: Int? = null
    ): Response<ApiResponse<List<SessionResponse>>>

    @PUT("sessions/sessions.php")
    suspend fun updateSession(@Body request: Map<String, @JvmSuppressWildcards Any>): Response<ApiResponse<SessionResponse>>

    // ============ THERAPY PLANS ============

    @POST("therapy/plans.php")
    suspend fun createTherapyPlan(@Body request: TherapyPlanRequest): Response<ApiResponse<Map<String, Any>>>

    @GET("therapy/plans.php")
    suspend fun getTherapyPlans(@Query("patient_id") patientId: Long): Response<ApiResponse<List<Map<String, Any>>>>

    @PUT("therapy/plans.php")
    suspend fun updateTherapyPlan(@Body request: Map<String, @JvmSuppressWildcards Any>): Response<ApiResponse<Map<String, Any>>>

    // ============ DOCTOR NOTES ============

    @POST("therapy/notes.php")
    suspend fun addDoctorNote(@Body request: DoctorNoteRequest): Response<ApiResponse<Map<String, Any>>>

    @GET("therapy/notes.php")
    suspend fun getDoctorNotes(@Query("patient_id") patientId: Long): Response<ApiResponse<List<Map<String, Any>>>>

    // ============ ALERTS ============

    @POST("alerts/alerts.php")
    suspend fun createAlert(@Body request: AlertRequest): Response<ApiResponse<Map<String, Any>>>

    @GET("alerts/alerts.php")
    suspend fun getAlertsByPatient(@Query("patient_id") patientId: Long): Response<ApiResponse<List<Map<String, Any>>>>

    @GET("alerts/alerts.php")
    suspend fun getUnreadAlerts(@Query("unread") unread: String = "true"): Response<ApiResponse<List<Map<String, Any>>>>

    @PUT("alerts/alerts.php")
    suspend fun updateAlert(@Body request: AlertUpdateRequest): Response<ApiResponse<Any>>

    // ============ PATIENT LIST ============

    @GET("patients/list.php")
    suspend fun getPatientList(@Query("doctor_id") doctorId: Long? = null): Response<ApiResponse<List<PatientListResponse>>>
}
