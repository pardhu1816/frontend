# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Keep data classes for Room
-keep class com.visualmotor.trainer.data.model.** { *; }

# Keep AI Engine
-keep class com.visualmotor.trainer.ai.** { *; }
