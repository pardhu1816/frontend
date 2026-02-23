package com.visualmotor.trainer.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.AutofillType
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.visualmotor.trainer.ui.components.*
import com.visualmotor.trainer.ui.theme.*
import com.visualmotor.trainer.ui.viewmodel.ProfileViewModel
import com.visualmotor.trainer.VisualMotorTrainerApp
import com.visualmotor.trainer.data.model.UserRole
import com.visualmotor.trainer.ui.viewmodel.ViewModelFactory
import kotlinx.coroutines.launch

/**
 * Login screen for existing users with Autofill support.
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    onLoginSuccess: (isPatient: Boolean) -> Unit,
    profileViewModel: ProfileViewModel = run {
        val app = VisualMotorTrainerApp.instance
        val factory = ViewModelFactory(
            app.userRepository,
            app.exerciseRepository,
            app.therapyRepository,
            app.aiEngine
        )
        androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
    }
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val scope = rememberCoroutineScope()
    val app = VisualMotorTrainerApp.instance
    
    // Auto-fill saved credentials on launch
    LaunchedEffect(Unit) {
        app.preferencesManager.savedEmail.collect { savedE ->
            if (!savedE.isNullOrEmpty() && email.isEmpty()) email = savedE
        }
    }
    LaunchedEffect(Unit) {
        app.preferencesManager.savedPassword.collect { savedP ->
            if (!savedP.isNullOrEmpty() && password.isEmpty()) password = savedP
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            
            // Logo/Header
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        color = PrimaryBlue.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Psychology,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(56.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Welcome Back",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Text(
                text = "Sign in to continue your training",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            
            Spacer(modifier = Modifier.height(40.dp))
            
            // Email field with Autofill
            AppTextField(
                value = email,
                onValueChange = { 
                    email = it
                    errorMessage = null
                },
                label = "Email",
                leadingIcon = Icons.Filled.Email,
                keyboardType = KeyboardType.Email,
                autofillTypes = listOf(AutofillType.EmailAddress),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Password field with Autofill
            AppTextField(
                value = password,
                onValueChange = { 
                    password = it
                    errorMessage = null
                },
                label = "Password",
                leadingIcon = Icons.Filled.Lock,
                isPassword = true,
                autofillTypes = listOf(AutofillType.Password),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextLinkButton(
                    text = "Forgot Password?",
                    onClick = onNavigateToForgotPassword
                )
            }
            
            // Error message
            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(8.dp))
                AlertCard(
                    title = "Login Failed",
                    message = errorMessage!!,
                    severity = AlertCardSeverity.ERROR,
                    onDismiss = { errorMessage = null }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Main button
            PrimaryButton(
                text = "Sign In",
                onClick = {
                    if (email.isEmpty() || password.isEmpty()) {
                        errorMessage = "Please enter email and password"
                        return@PrimaryButton
                    }
                    
                    isLoading = true
                    scope.launch {
                        val result = app.userRepository.login(email, password)
                        isLoading = false
                        
                        result.onSuccess { user ->
                            // Save credentials successfully used
                            app.preferencesManager.saveCredentials(email, password)
                            profileViewModel.loadProfile()
                            onLoginSuccess(user.role == UserRole.PATIENT)
                        }.onFailure { exception ->
                            errorMessage = exception.message ?: "Invalid email or password"
                        }
                    }
                },
                isLoading = isLoading,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))
            
            // Sign up link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                TextLinkButton(
                    text = "Sign Up",
                    onClick = onNavigateToSignUp
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
