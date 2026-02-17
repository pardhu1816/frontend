# AI Integrated Visual Motor Trainer

A comprehensive Android application designed to help patients improve visual perception, reaction speed, and motor control through AI-personalized training exercises.

## Features

### For Patients
- **6 Training Exercise Types:**
  - 🎯 Reaction Speed - Quick tap exercises to improve response time
  - 🎨 Color Matching - Visual recognition and color discrimination
  - 🔷 Shape Identification - Shape recognition and cognitive skills
  - 👁️ Object Tracking - Follow moving objects to improve tracking
  - ✋ Hand-Eye Coordination - Precision and motor control exercises
  - 📷 Camera Exercise - Gesture-based exercises using device camera

- **AI-Powered Personalization:**
  - Adaptive difficulty adjustment based on performance
  - Personalized exercise recommendations
  - Session analysis and feedback
  - Progress prediction and goal tracking

- **Gamification:**
  - Streak tracking and achievements
  - Badges and rewards system
  - Daily/weekly progress challenges
  - Leaderboards (coming soon)

### For Healthcare Providers (Doctors)
- **Patient Management:**
  - View all assigned patients
  - Monitor patient progress in real-time
  - Performance alerts for concerning patterns

- **Therapy Planning:**
  - Create custom therapy plans
  - AI-suggested treatment protocols
  - Prescribe specific exercises with difficulty levels

- **Analysis & Reporting:**
  - Detailed progress analytics
  - Exportable PDF reports
  - Patient comparison tools
  - Doctor notes and observations

## Technology Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose with Material 3
- **Architecture:** MVVM with Clean Architecture principles
- **Local Storage:** Room Database + DataStore Preferences
- **AI Engine:** Rule-based local AI for offline capability
- **Camera:** CameraX for gesture-based exercises

## Project Structure

```
app/src/main/java/com/visualmotor/trainer/
├── ai/                    # AI Engine for performance analysis
├── data/
│   ├── local/            # Room database, DAOs, Converters
│   ├── model/            # Data models and entities
│   └── repository/       # Repository pattern implementations
├── navigation/           # Navigation graph and routes
├── ui/
│   ├── components/       # Reusable UI components
│   ├── screens/          # Feature screens
│   │   ├── auth/         # Authentication screens
│   │   ├── doctor/       # Doctor-specific screens
│   │   ├── exercise/     # Exercise session screens
│   │   ├── patient/      # Patient dashboard and progress
│   │   └── settings/     # Settings and preferences
│   ├── theme/            # Material theme, colors, typography
│   └── viewmodel/        # ViewModels for state management
├── MainActivity.kt       # Main activity entry point
└── VisualMotorTrainerApp.kt  # Application class
```

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17 or newer
- Android SDK 34
- Gradle 8.6+

### Steps to Build

1. **Clone or copy the project:**
   ```bash
   # The project is located at:
   C:\Users\pardh\.gemini\antigravity\scratch\VisualMotorTrainer
   ```

2. **Open in Android Studio:**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory

3. **Sync Gradle:**
   - Android Studio will prompt to sync Gradle files
   - Click "Sync Now" if prompted
   - If Gradle wrapper is missing, Android Studio will offer to create it

4. **Build the project:**
   - Click Build → Make Project, or
   - Use the Gradle panel: Tasks → build → assembleDebug

5. **Run on device/emulator:**
   - Connect an Android device or start an emulator
   - Click the Run button or press Shift+F10

### Alternative: Generate Gradle Wrapper

If you have Gradle installed globally, run:
```bash
gradle wrapper --gradle-version 8.6
```

Then build with:
```bash
./gradlew assembleDebug
```

## Key Classes

### Data Models
- `User` - Base user entity (Patient/Doctor)
- `PatientProfile` - Extended patient information
- `DoctorProfile` - Healthcare provider details
- `ExerciseSession` - Individual training session data
- `TherapyPlan` - Doctor-prescribed treatment plan
- `AIRecommendation` - AI-generated suggestions

### ViewModels
- `AuthViewModel` - Login, signup, profile setup
- `PatientDashboardViewModel` - Patient home screen
- `ExerciseSessionViewModel` - Active exercise logic
- `DoctorDashboardViewModel` - Doctor home screen
- `TherapyPlanBuilderViewModel` - Therapy plan creation

### AI Engine
The `AIEngine` class provides:
- Performance analysis (accuracy, reaction time, consistency)
- Difficulty adjustment recommendations
- Session feedback generation
- Progress predictions
- Alert generation for concerning patterns

## Design System

### Colors
- **Primary:** Blue (#2196F3) - Trust, professionalism
- **Accents:** Orange (#FF9800), Yellow (#FFC107)
- **Status:** Green (success), Red (error/alert)
- **Exercise Colors:** Unique color per exercise type

### Typography
- Headlines: Bold for emphasis
- Body: Regular weight for readability
- Minimum 16sp for accessibility

## Offline Capability

The app is designed to work offline:
- All exercise logic runs locally
- AI analysis is rule-based, no network required
- Data syncs when connectivity returns
- Core features available without internet

## Permissions

- **Camera:** For camera-based exercises
- **Vibration:** Haptic feedback during exercises
- **Notifications:** Training reminders and alerts

## Demo Mode

The app includes demo data for testing:
- Quick access buttons on login screen
- Pre-populated patient and doctor accounts
- Sample exercise history and achievements

## Future Enhancements

- [ ] CameraX integration for gesture tracking
- [ ] Cloud sync for multi-device support
- [ ] Video recording of sessions
- [ ] TensorFlow Lite for advanced ML
- [ ] Localization (multiple languages)
- [ ] Accessibility enhancements

## License

This project is for educational and therapeutic purposes.

---

Built with ❤️ using Jetpack Compose and Kotlin
