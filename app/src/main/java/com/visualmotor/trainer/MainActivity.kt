package com.visualmotor.trainer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.visualmotor.trainer.navigation.AppNavGraph
import com.visualmotor.trainer.navigation.Screen
import com.visualmotor.trainer.ui.theme.BackgroundPrimary
import com.visualmotor.trainer.ui.theme.VisualMotorTrainerTheme
import com.visualmotor.trainer.ui.viewmodel.AccessibilityViewModel
import com.visualmotor.trainer.ui.viewmodel.ViewModelFactory

/**
 * Main Activity for the Visual Motor Trainer app.
 * Serves as the single activity host for all Compose screens.
 */
class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val app = VisualMotorTrainerApp.instance
            val factory = ViewModelFactory(
                app.userRepository,
                app.exerciseRepository,
                app.therapyRepository,
                app.aiEngine
            )
            val accessibilityViewModel: AccessibilityViewModel = androidx.lifecycle.viewmodel.compose.viewModel(factory = factory)
            val accessibilityState by accessibilityViewModel.state.collectAsState()

            VisualMotorTrainerTheme(fontScale = accessibilityState.fontScale) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundPrimary
                ) {
                    MainApp()
                }
            }
        }
    }
}

/**
 * Main App composable that sets up navigation.
 */
@Composable
fun MainApp() {
    val navController = rememberNavController()
    
    // Start at splash screen
    AppNavGraph(
        navController = navController,
        startDestination = Screen.Splash.route
    )
}
