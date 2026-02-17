package com.visualmotor.trainer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.visualmotor.trainer.ai.AIEngine
import com.visualmotor.trainer.data.model.*
import com.visualmotor.trainer.data.repository.ExerciseRepository
import com.visualmotor.trainer.data.repository.TherapyRepository
import com.visualmotor.trainer.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * State for doctor dashboard.
 */
data class DoctorDashboardState(
    val isLoading: Boolean = true,
    val doctorName: String = "",
    val totalPatients: Int = 0,
    val activePatients: Int = 0,
    val patients: List<PatientListItem> = emptyList(),
    val recentAlerts: List<PerformanceAlert> = emptyList(),
    val unreadAlertCount: Int = 0,
    val error: String? = null
)

/**
 * ViewModel for Doctor Dashboard.
 */
class DoctorDashboardViewModel(
    private val userRepository: UserRepository,
    private val exerciseRepository: ExerciseRepository,
    private val therapyRepository: TherapyRepository,
    private val aiEngine: AIEngine
) : ViewModel() {
    
    private val _state = MutableStateFlow(DoctorDashboardState())
    val state: StateFlow<DoctorDashboardState> = _state.asStateFlow()
    
    init {
        loadDashboardData()
    }
    
    fun loadDashboardData() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            
            try {
                userRepository.currentUserId.first()?.let { userId ->
                    val user = userRepository.getUserById(userId)
                    // Load patients
                    userRepository.getAllPatients().collect { patients ->
                        val patientItems = patients.map { profile ->
                            // Get user info
                            val patientUser = userRepository.getUserById(profile.userId)
                            
                            // Check for alerts
                            val sessions = exerciseRepository.getRecentSessions(profile.id, 5)
                            val hasAlert = sessions.isEmpty() || 
                                sessions.take(3).map { it.accuracy }.average() < 0.5
                            
                            PatientListItem(
                                patientId = profile.id,
                                userId = profile.userId,
                                fullName = patientUser?.fullName ?: "Unknown",
                                age = profile.age,
                                medicalConditions = profile.medicalConditions,
                                lastSessionDate = profile.lastSessionDate,
                                averageAccuracy = profile.averageAccuracy,
                                streakDays = profile.streakDays,
                                hasAlert = hasAlert
                            )
                        }
                        
                        _state.update {
                            it.copy(
                                isLoading = false,
                                doctorName = user?.fullName ?: "Doctor",
                                totalPatients = patientItems.size,
                                activePatients = patientItems.count { p ->
                                    p.lastSessionDate != null &&
                                    (System.currentTimeMillis() - p.lastSessionDate) < 7 * 24 * 60 * 60 * 1000
                                },
                                patients = patientItems
                            )
                        }
                    }
                }
                
                // Load alerts
                therapyRepository.getUnreadAlerts().collect { alerts ->
                    _state.update { 
                        it.copy(
                            recentAlerts = alerts.take(5),
                            unreadAlertCount = alerts.size
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
    
    fun markAlertAsRead(alertId: Long) {
        viewModelScope.launch {
            therapyRepository.markAlertAsRead(alertId)
        }
    }
    
    fun refresh() {
        loadDashboardData()
    }
}

/**
 * State for patient detail view.
 */
data class PatientDetailState(
    val isLoading: Boolean = true,
    val patient: PatientProfile? = null,
    val patientUser: User? = null,
    val recentSessions: List<ExerciseSession> = emptyList(),
    val activePlan: TherapyPlan? = null,
    val notes: List<DoctorNote> = emptyList(),
    val alerts: List<PerformanceAlert> = emptyList(),
    val weeklyAccuracy: List<TrendDataPoint> = emptyList(),
    val error: String? = null
)

/**
 * ViewModel for Patient Detail screen.
 */
class PatientDetailViewModel(
    private val userRepository: UserRepository,
    private val exerciseRepository: ExerciseRepository,
    private val therapyRepository: TherapyRepository,
    private val aiEngine: AIEngine
) : ViewModel() {
    
    private val _state = MutableStateFlow(PatientDetailState())
    val state: StateFlow<PatientDetailState> = _state.asStateFlow()
    
    fun loadPatientData(patientId: Long) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            
            try {
                // This would typically query by patient profile ID
                // For demo, we'll use the patient profiles
                userRepository.getAllPatients().first().find { it.id == patientId }?.let { profile ->
                    val user = userRepository.getUserById(profile.userId)
                    val sessions = exerciseRepository.getRecentSessions(profile.id, 20)
                    val activePlan = therapyRepository.getActivePlan(profile.id)
                    
                    // Calculate weekly accuracy trend
                    val weeklyAccuracy = sessions
                        .filter { it.isCompleted }
                        .groupBy { it.startTime / (24 * 60 * 60 * 1000) }
                        .map { (day, daySessions) ->
                            TrendDataPoint(
                                date = day * 24 * 60 * 60 * 1000,
                                value = daySessions.map { it.accuracy }.average().toFloat()
                            )
                        }
                        .takeLast(7)
                    
                    _state.update {
                        it.copy(
                            isLoading = false,
                            patient = profile,
                            patientUser = user,
                            recentSessions = sessions,
                            activePlan = activePlan,
                            weeklyAccuracy = weeklyAccuracy
                        )
                    }
                    
                    // Load notes
                    therapyRepository.getNotesByPatient(patientId).collect { notes ->
                        _state.update { it.copy(notes = notes) }
                    }
                    
                    // Load alerts
                    therapyRepository.getActiveAlerts(patientId).collect { alerts ->
                        _state.update { it.copy(alerts = alerts) }
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
    
    fun addNote(content: String, category: NoteCategory) {
        viewModelScope.launch {
            val patientId = _state.value.patient?.id ?: return@launch
            
            userRepository.currentUserId.first()?.let { userId ->
                val doctorProfile = userRepository.getDoctorProfile(userId)
                
                val note = DoctorNote(
                    patientId = patientId,
                    doctorId = doctorProfile?.id,
                    content = content,
                    category = category
                )
                
                therapyRepository.addDoctorNote(note)
            }
        }
    }
    
    fun dismissAlert(alertId: Long) {
        viewModelScope.launch {
            therapyRepository.dismissAlert(alertId)
        }
    }
    
    fun generateAIPlan() {
        viewModelScope.launch {
            val patient = _state.value.patient ?: return@launch
            val sessions = _state.value.recentSessions
            
            val suggestedPlan = aiEngine.generateSuggestedTherapyPlan(patient, sessions)
            therapyRepository.createTherapyPlan(suggestedPlan)
            
            _state.update { it.copy(activePlan = suggestedPlan) }
        }
    }
}

/**
 * State for therapy plan builder.
 */
data class TherapyPlanBuilderState(
    val isLoading: Boolean = false,
    val patientProfile: PatientProfile? = null,
    val title: String = "",
    val description: String = "",
    val prescriptions: List<ExercisePrescription> = emptyList(),
    val weeklyGoalSessions: Int = 5,
    val weeklyGoalMinutes: Int = 60,
    val targetAccuracy: Float = 0.8f,
    val isSaved: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for Therapy Plan Builder.
 */
class TherapyPlanBuilderViewModel(
    private val userRepository: UserRepository,
    private val therapyRepository: TherapyRepository,
    private val aiEngine: AIEngine
) : ViewModel() {
    
    private val _state = MutableStateFlow(TherapyPlanBuilderState())
    val state: StateFlow<TherapyPlanBuilderState> = _state.asStateFlow()
    
    fun loadPatient(patientId: Long) {
        viewModelScope.launch {
            userRepository.getAllPatients().first().find { it.id == patientId }?.let { profile ->
                _state.update { it.copy(patientProfile = profile) }
            }
        }
    }
    
    fun updateTitle(title: String) {
        _state.update { it.copy(title = title) }
    }
    
    fun updateDescription(description: String) {
        _state.update { it.copy(description = description) }
    }
    
    fun addPrescription(prescription: ExercisePrescription) {
        _state.update { it.copy(prescriptions = it.prescriptions + prescription) }
    }
    
    fun removePrescription(index: Int) {
        _state.update { 
            it.copy(prescriptions = it.prescriptions.toMutableList().apply { removeAt(index) })
        }
    }
    
    fun updateWeeklyGoals(sessions: Int, minutes: Int) {
        _state.update { 
            it.copy(weeklyGoalSessions = sessions, weeklyGoalMinutes = minutes) 
        }
    }
    
    fun savePlan() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            
            val currentState = _state.value
            val patientId = currentState.patientProfile?.id ?: return@launch
            
            userRepository.currentUserId.first()?.let { userId ->
                val doctorProfile = userRepository.getDoctorProfile(userId)
                
                val plan = TherapyPlan(
                    patientId = patientId,
                    doctorId = doctorProfile?.id,
                    title = currentState.title.ifEmpty { "Custom Therapy Plan" },
                    description = currentState.description,
                    startDate = System.currentTimeMillis(),
                    endDate = System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000,
                    exercisePrescriptions = currentState.prescriptions,
                    weeklyGoalSessions = currentState.weeklyGoalSessions,
                    weeklyGoalMinutes = currentState.weeklyGoalMinutes,
                    targetAccuracy = currentState.targetAccuracy
                )
                
                therapyRepository.createTherapyPlan(plan)
                _state.update { it.copy(isLoading = false, isSaved = true) }
            }
        }
    }
}
