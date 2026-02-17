package com.visualmotor.trainer.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UserDao _userDao;

  private volatile PatientProfileDao _patientProfileDao;

  private volatile DoctorProfileDao _doctorProfileDao;

  private volatile ExerciseSessionDao _exerciseSessionDao;

  private volatile PerformanceMetricsDao _performanceMetricsDao;

  private volatile TherapyPlanDao _therapyPlanDao;

  private volatile DoctorNoteDao _doctorNoteDao;

  private volatile AIRecommendationDao _aIRecommendationDao;

  private volatile PerformanceAlertDao _performanceAlertDao;

  private volatile NotificationDao _notificationDao;

  private volatile BadgeDao _badgeDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `email` TEXT NOT NULL, `passwordHash` TEXT NOT NULL, `fullName` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `role` TEXT NOT NULL, `isVerified` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `lastLoginAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `patient_profiles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `age` INTEGER NOT NULL, `gender` TEXT NOT NULL, `medicalConditions` TEXT NOT NULL, `therapyGoals` TEXT NOT NULL, `currentDifficultyLevel` INTEGER NOT NULL, `assignedDoctorId` INTEGER, `streakDays` INTEGER NOT NULL, `totalSessions` INTEGER NOT NULL, `averageAccuracy` REAL NOT NULL, `lastSessionDate` INTEGER, `profileImageUrl` TEXT, `notes` TEXT NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_patient_profiles_userId` ON `patient_profiles` (`userId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `doctor_profiles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `specialization` TEXT NOT NULL, `licenseNumber` TEXT NOT NULL, `hospitalAffiliation` TEXT NOT NULL, `yearsOfExperience` INTEGER NOT NULL, `patientCount` INTEGER NOT NULL, `profileImageUrl` TEXT, `bio` TEXT NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_doctor_profiles_userId` ON `doctor_profiles` (`userId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `exercise_sessions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `exerciseType` TEXT NOT NULL, `difficultyLevel` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER, `durationSeconds` INTEGER NOT NULL, `isPaused` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `score` INTEGER NOT NULL, `accuracy` REAL NOT NULL, `averageReactionTimeMs` INTEGER NOT NULL, `totalAttempts` INTEGER NOT NULL, `correctAttempts` INTEGER NOT NULL, `missedAttempts` INTEGER NOT NULL, `syncedToCloud` INTEGER NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_exercise_sessions_patientId` ON `exercise_sessions` (`patientId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `performance_metrics` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `date` INTEGER NOT NULL, `totalSessionsCompleted` INTEGER NOT NULL, `totalTimeSpentSeconds` INTEGER NOT NULL, `averageAccuracy` REAL NOT NULL, `averageReactionTimeMs` INTEGER NOT NULL, `improvementPercentage` REAL NOT NULL, `exerciseBreakdown` TEXT NOT NULL, `streakMaintained` INTEGER NOT NULL, `aiDifficultyAdjustment` INTEGER NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_performance_metrics_patientId_date` ON `performance_metrics` (`patientId`, `date`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `therapy_plans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `doctorId` INTEGER, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `startDate` INTEGER NOT NULL, `endDate` INTEGER, `isActive` INTEGER NOT NULL, `exercisePrescriptions` TEXT NOT NULL, `weeklyGoalSessions` INTEGER NOT NULL, `weeklyGoalMinutes` INTEGER NOT NULL, `targetAccuracy` REAL NOT NULL, `notes` TEXT NOT NULL, `isAISuggested` INTEGER NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`doctorId`) REFERENCES `doctor_profiles`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_therapy_plans_patientId` ON `therapy_plans` (`patientId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_therapy_plans_doctorId` ON `therapy_plans` (`doctorId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `doctor_notes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `doctorId` INTEGER, `content` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `isPrivate` INTEGER NOT NULL, `category` TEXT NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`doctorId`) REFERENCES `doctor_profiles`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_doctor_notes_patientId` ON `doctor_notes` (`patientId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_doctor_notes_doctorId` ON `doctor_notes` (`doctorId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `ai_recommendations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `exerciseType` TEXT NOT NULL, `recommendedDifficulty` INTEGER NOT NULL, `estimatedDurationMinutes` INTEGER NOT NULL, `reason` TEXT NOT NULL, `priority` TEXT NOT NULL, `isCompleted` INTEGER NOT NULL, `expiresAt` INTEGER NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_ai_recommendations_patientId` ON `ai_recommendations` (`patientId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `performance_alerts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `alertType` TEXT NOT NULL, `message` TEXT NOT NULL, `severity` TEXT NOT NULL, `isRead` INTEGER NOT NULL, `isDismissed` INTEGER NOT NULL, `relatedSessionId` INTEGER, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_performance_alerts_patientId` ON `performance_alerts` (`patientId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `notifications` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `title` TEXT NOT NULL, `message` TEXT NOT NULL, `type` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, `actionType` TEXT, `actionData` TEXT, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_notifications_userId` ON `notifications` (`userId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `badges` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` INTEGER NOT NULL, `badgeType` TEXT NOT NULL, `earnedAt` INTEGER NOT NULL, `level` INTEGER NOT NULL, FOREIGN KEY(`patientId`) REFERENCES `patient_profiles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_badges_patientId_badgeType` ON `badges` (`patientId`, `badgeType`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a2bbe8473f72e304d1b349ebdeb3d8b5')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `patient_profiles`");
        db.execSQL("DROP TABLE IF EXISTS `doctor_profiles`");
        db.execSQL("DROP TABLE IF EXISTS `exercise_sessions`");
        db.execSQL("DROP TABLE IF EXISTS `performance_metrics`");
        db.execSQL("DROP TABLE IF EXISTS `therapy_plans`");
        db.execSQL("DROP TABLE IF EXISTS `doctor_notes`");
        db.execSQL("DROP TABLE IF EXISTS `ai_recommendations`");
        db.execSQL("DROP TABLE IF EXISTS `performance_alerts`");
        db.execSQL("DROP TABLE IF EXISTS `notifications`");
        db.execSQL("DROP TABLE IF EXISTS `badges`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(9);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("passwordHash", new TableInfo.Column("passwordHash", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("fullName", new TableInfo.Column("fullName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isVerified", new TableInfo.Column("isVerified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastLoginAt", new TableInfo.Column("lastLoginAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.visualmotor.trainer.data.model.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsPatientProfiles = new HashMap<String, TableInfo.Column>(14);
        _columnsPatientProfiles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("age", new TableInfo.Column("age", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("gender", new TableInfo.Column("gender", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("medicalConditions", new TableInfo.Column("medicalConditions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("therapyGoals", new TableInfo.Column("therapyGoals", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("currentDifficultyLevel", new TableInfo.Column("currentDifficultyLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("assignedDoctorId", new TableInfo.Column("assignedDoctorId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("streakDays", new TableInfo.Column("streakDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("totalSessions", new TableInfo.Column("totalSessions", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("averageAccuracy", new TableInfo.Column("averageAccuracy", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("lastSessionDate", new TableInfo.Column("lastSessionDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("profileImageUrl", new TableInfo.Column("profileImageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPatientProfiles.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPatientProfiles = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPatientProfiles.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPatientProfiles = new HashSet<TableInfo.Index>(1);
        _indicesPatientProfiles.add(new TableInfo.Index("index_patient_profiles_userId", true, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoPatientProfiles = new TableInfo("patient_profiles", _columnsPatientProfiles, _foreignKeysPatientProfiles, _indicesPatientProfiles);
        final TableInfo _existingPatientProfiles = TableInfo.read(db, "patient_profiles");
        if (!_infoPatientProfiles.equals(_existingPatientProfiles)) {
          return new RoomOpenHelper.ValidationResult(false, "patient_profiles(com.visualmotor.trainer.data.model.PatientProfile).\n"
                  + " Expected:\n" + _infoPatientProfiles + "\n"
                  + " Found:\n" + _existingPatientProfiles);
        }
        final HashMap<String, TableInfo.Column> _columnsDoctorProfiles = new HashMap<String, TableInfo.Column>(9);
        _columnsDoctorProfiles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("specialization", new TableInfo.Column("specialization", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("licenseNumber", new TableInfo.Column("licenseNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("hospitalAffiliation", new TableInfo.Column("hospitalAffiliation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("yearsOfExperience", new TableInfo.Column("yearsOfExperience", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("patientCount", new TableInfo.Column("patientCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("profileImageUrl", new TableInfo.Column("profileImageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorProfiles.put("bio", new TableInfo.Column("bio", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDoctorProfiles = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysDoctorProfiles.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDoctorProfiles = new HashSet<TableInfo.Index>(1);
        _indicesDoctorProfiles.add(new TableInfo.Index("index_doctor_profiles_userId", true, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoDoctorProfiles = new TableInfo("doctor_profiles", _columnsDoctorProfiles, _foreignKeysDoctorProfiles, _indicesDoctorProfiles);
        final TableInfo _existingDoctorProfiles = TableInfo.read(db, "doctor_profiles");
        if (!_infoDoctorProfiles.equals(_existingDoctorProfiles)) {
          return new RoomOpenHelper.ValidationResult(false, "doctor_profiles(com.visualmotor.trainer.data.model.DoctorProfile).\n"
                  + " Expected:\n" + _infoDoctorProfiles + "\n"
                  + " Found:\n" + _existingDoctorProfiles);
        }
        final HashMap<String, TableInfo.Column> _columnsExerciseSessions = new HashMap<String, TableInfo.Column>(16);
        _columnsExerciseSessions.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("exerciseType", new TableInfo.Column("exerciseType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("difficultyLevel", new TableInfo.Column("difficultyLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("startTime", new TableInfo.Column("startTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("endTime", new TableInfo.Column("endTime", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("durationSeconds", new TableInfo.Column("durationSeconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("isPaused", new TableInfo.Column("isPaused", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("score", new TableInfo.Column("score", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("accuracy", new TableInfo.Column("accuracy", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("averageReactionTimeMs", new TableInfo.Column("averageReactionTimeMs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("totalAttempts", new TableInfo.Column("totalAttempts", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("correctAttempts", new TableInfo.Column("correctAttempts", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("missedAttempts", new TableInfo.Column("missedAttempts", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSessions.put("syncedToCloud", new TableInfo.Column("syncedToCloud", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExerciseSessions = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysExerciseSessions.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesExerciseSessions = new HashSet<TableInfo.Index>(1);
        _indicesExerciseSessions.add(new TableInfo.Index("index_exercise_sessions_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        final TableInfo _infoExerciseSessions = new TableInfo("exercise_sessions", _columnsExerciseSessions, _foreignKeysExerciseSessions, _indicesExerciseSessions);
        final TableInfo _existingExerciseSessions = TableInfo.read(db, "exercise_sessions");
        if (!_infoExerciseSessions.equals(_existingExerciseSessions)) {
          return new RoomOpenHelper.ValidationResult(false, "exercise_sessions(com.visualmotor.trainer.data.model.ExerciseSession).\n"
                  + " Expected:\n" + _infoExerciseSessions + "\n"
                  + " Found:\n" + _existingExerciseSessions);
        }
        final HashMap<String, TableInfo.Column> _columnsPerformanceMetrics = new HashMap<String, TableInfo.Column>(11);
        _columnsPerformanceMetrics.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("totalSessionsCompleted", new TableInfo.Column("totalSessionsCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("totalTimeSpentSeconds", new TableInfo.Column("totalTimeSpentSeconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("averageAccuracy", new TableInfo.Column("averageAccuracy", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("averageReactionTimeMs", new TableInfo.Column("averageReactionTimeMs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("improvementPercentage", new TableInfo.Column("improvementPercentage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("exerciseBreakdown", new TableInfo.Column("exerciseBreakdown", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("streakMaintained", new TableInfo.Column("streakMaintained", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceMetrics.put("aiDifficultyAdjustment", new TableInfo.Column("aiDifficultyAdjustment", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPerformanceMetrics = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPerformanceMetrics.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPerformanceMetrics = new HashSet<TableInfo.Index>(1);
        _indicesPerformanceMetrics.add(new TableInfo.Index("index_performance_metrics_patientId_date", true, Arrays.asList("patientId", "date"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoPerformanceMetrics = new TableInfo("performance_metrics", _columnsPerformanceMetrics, _foreignKeysPerformanceMetrics, _indicesPerformanceMetrics);
        final TableInfo _existingPerformanceMetrics = TableInfo.read(db, "performance_metrics");
        if (!_infoPerformanceMetrics.equals(_existingPerformanceMetrics)) {
          return new RoomOpenHelper.ValidationResult(false, "performance_metrics(com.visualmotor.trainer.data.model.PerformanceMetrics).\n"
                  + " Expected:\n" + _infoPerformanceMetrics + "\n"
                  + " Found:\n" + _existingPerformanceMetrics);
        }
        final HashMap<String, TableInfo.Column> _columnsTherapyPlans = new HashMap<String, TableInfo.Column>(16);
        _columnsTherapyPlans.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("doctorId", new TableInfo.Column("doctorId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("endDate", new TableInfo.Column("endDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("exercisePrescriptions", new TableInfo.Column("exercisePrescriptions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("weeklyGoalSessions", new TableInfo.Column("weeklyGoalSessions", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("weeklyGoalMinutes", new TableInfo.Column("weeklyGoalMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("targetAccuracy", new TableInfo.Column("targetAccuracy", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTherapyPlans.put("isAISuggested", new TableInfo.Column("isAISuggested", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTherapyPlans = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysTherapyPlans.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        _foreignKeysTherapyPlans.add(new TableInfo.ForeignKey("doctor_profiles", "SET NULL", "NO ACTION", Arrays.asList("doctorId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesTherapyPlans = new HashSet<TableInfo.Index>(2);
        _indicesTherapyPlans.add(new TableInfo.Index("index_therapy_plans_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        _indicesTherapyPlans.add(new TableInfo.Index("index_therapy_plans_doctorId", false, Arrays.asList("doctorId"), Arrays.asList("ASC")));
        final TableInfo _infoTherapyPlans = new TableInfo("therapy_plans", _columnsTherapyPlans, _foreignKeysTherapyPlans, _indicesTherapyPlans);
        final TableInfo _existingTherapyPlans = TableInfo.read(db, "therapy_plans");
        if (!_infoTherapyPlans.equals(_existingTherapyPlans)) {
          return new RoomOpenHelper.ValidationResult(false, "therapy_plans(com.visualmotor.trainer.data.model.TherapyPlan).\n"
                  + " Expected:\n" + _infoTherapyPlans + "\n"
                  + " Found:\n" + _existingTherapyPlans);
        }
        final HashMap<String, TableInfo.Column> _columnsDoctorNotes = new HashMap<String, TableInfo.Column>(7);
        _columnsDoctorNotes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("doctorId", new TableInfo.Column("doctorId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("isPrivate", new TableInfo.Column("isPrivate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDoctorNotes.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDoctorNotes = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysDoctorNotes.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        _foreignKeysDoctorNotes.add(new TableInfo.ForeignKey("doctor_profiles", "SET NULL", "NO ACTION", Arrays.asList("doctorId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDoctorNotes = new HashSet<TableInfo.Index>(2);
        _indicesDoctorNotes.add(new TableInfo.Index("index_doctor_notes_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        _indicesDoctorNotes.add(new TableInfo.Index("index_doctor_notes_doctorId", false, Arrays.asList("doctorId"), Arrays.asList("ASC")));
        final TableInfo _infoDoctorNotes = new TableInfo("doctor_notes", _columnsDoctorNotes, _foreignKeysDoctorNotes, _indicesDoctorNotes);
        final TableInfo _existingDoctorNotes = TableInfo.read(db, "doctor_notes");
        if (!_infoDoctorNotes.equals(_existingDoctorNotes)) {
          return new RoomOpenHelper.ValidationResult(false, "doctor_notes(com.visualmotor.trainer.data.model.DoctorNote).\n"
                  + " Expected:\n" + _infoDoctorNotes + "\n"
                  + " Found:\n" + _existingDoctorNotes);
        }
        final HashMap<String, TableInfo.Column> _columnsAiRecommendations = new HashMap<String, TableInfo.Column>(10);
        _columnsAiRecommendations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("exerciseType", new TableInfo.Column("exerciseType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("recommendedDifficulty", new TableInfo.Column("recommendedDifficulty", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("estimatedDurationMinutes", new TableInfo.Column("estimatedDurationMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("reason", new TableInfo.Column("reason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiRecommendations.put("expiresAt", new TableInfo.Column("expiresAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAiRecommendations = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysAiRecommendations.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesAiRecommendations = new HashSet<TableInfo.Index>(1);
        _indicesAiRecommendations.add(new TableInfo.Index("index_ai_recommendations_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        final TableInfo _infoAiRecommendations = new TableInfo("ai_recommendations", _columnsAiRecommendations, _foreignKeysAiRecommendations, _indicesAiRecommendations);
        final TableInfo _existingAiRecommendations = TableInfo.read(db, "ai_recommendations");
        if (!_infoAiRecommendations.equals(_existingAiRecommendations)) {
          return new RoomOpenHelper.ValidationResult(false, "ai_recommendations(com.visualmotor.trainer.data.model.AIRecommendation).\n"
                  + " Expected:\n" + _infoAiRecommendations + "\n"
                  + " Found:\n" + _existingAiRecommendations);
        }
        final HashMap<String, TableInfo.Column> _columnsPerformanceAlerts = new HashMap<String, TableInfo.Column>(9);
        _columnsPerformanceAlerts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("alertType", new TableInfo.Column("alertType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("severity", new TableInfo.Column("severity", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("isRead", new TableInfo.Column("isRead", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("isDismissed", new TableInfo.Column("isDismissed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformanceAlerts.put("relatedSessionId", new TableInfo.Column("relatedSessionId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPerformanceAlerts = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPerformanceAlerts.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPerformanceAlerts = new HashSet<TableInfo.Index>(1);
        _indicesPerformanceAlerts.add(new TableInfo.Index("index_performance_alerts_patientId", false, Arrays.asList("patientId"), Arrays.asList("ASC")));
        final TableInfo _infoPerformanceAlerts = new TableInfo("performance_alerts", _columnsPerformanceAlerts, _foreignKeysPerformanceAlerts, _indicesPerformanceAlerts);
        final TableInfo _existingPerformanceAlerts = TableInfo.read(db, "performance_alerts");
        if (!_infoPerformanceAlerts.equals(_existingPerformanceAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "performance_alerts(com.visualmotor.trainer.data.model.PerformanceAlert).\n"
                  + " Expected:\n" + _infoPerformanceAlerts + "\n"
                  + " Found:\n" + _existingPerformanceAlerts);
        }
        final HashMap<String, TableInfo.Column> _columnsNotifications = new HashMap<String, TableInfo.Column>(9);
        _columnsNotifications.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("isRead", new TableInfo.Column("isRead", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("actionType", new TableInfo.Column("actionType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotifications.put("actionData", new TableInfo.Column("actionData", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNotifications = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysNotifications.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesNotifications = new HashSet<TableInfo.Index>(1);
        _indicesNotifications.add(new TableInfo.Index("index_notifications_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoNotifications = new TableInfo("notifications", _columnsNotifications, _foreignKeysNotifications, _indicesNotifications);
        final TableInfo _existingNotifications = TableInfo.read(db, "notifications");
        if (!_infoNotifications.equals(_existingNotifications)) {
          return new RoomOpenHelper.ValidationResult(false, "notifications(com.visualmotor.trainer.data.model.NotificationItem).\n"
                  + " Expected:\n" + _infoNotifications + "\n"
                  + " Found:\n" + _existingNotifications);
        }
        final HashMap<String, TableInfo.Column> _columnsBadges = new HashMap<String, TableInfo.Column>(5);
        _columnsBadges.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("patientId", new TableInfo.Column("patientId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("badgeType", new TableInfo.Column("badgeType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("earnedAt", new TableInfo.Column("earnedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("level", new TableInfo.Column("level", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBadges = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysBadges.add(new TableInfo.ForeignKey("patient_profiles", "CASCADE", "NO ACTION", Arrays.asList("patientId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesBadges = new HashSet<TableInfo.Index>(1);
        _indicesBadges.add(new TableInfo.Index("index_badges_patientId_badgeType", true, Arrays.asList("patientId", "badgeType"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoBadges = new TableInfo("badges", _columnsBadges, _foreignKeysBadges, _indicesBadges);
        final TableInfo _existingBadges = TableInfo.read(db, "badges");
        if (!_infoBadges.equals(_existingBadges)) {
          return new RoomOpenHelper.ValidationResult(false, "badges(com.visualmotor.trainer.data.model.Badge).\n"
                  + " Expected:\n" + _infoBadges + "\n"
                  + " Found:\n" + _existingBadges);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a2bbe8473f72e304d1b349ebdeb3d8b5", "c006257026cd568c6c2c06a4acaf0e4d");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","patient_profiles","doctor_profiles","exercise_sessions","performance_metrics","therapy_plans","doctor_notes","ai_recommendations","performance_alerts","notifications","badges");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `patient_profiles`");
      _db.execSQL("DELETE FROM `doctor_profiles`");
      _db.execSQL("DELETE FROM `exercise_sessions`");
      _db.execSQL("DELETE FROM `performance_metrics`");
      _db.execSQL("DELETE FROM `therapy_plans`");
      _db.execSQL("DELETE FROM `doctor_notes`");
      _db.execSQL("DELETE FROM `ai_recommendations`");
      _db.execSQL("DELETE FROM `performance_alerts`");
      _db.execSQL("DELETE FROM `notifications`");
      _db.execSQL("DELETE FROM `badges`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PatientProfileDao.class, PatientProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DoctorProfileDao.class, DoctorProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExerciseSessionDao.class, ExerciseSessionDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PerformanceMetricsDao.class, PerformanceMetricsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TherapyPlanDao.class, TherapyPlanDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DoctorNoteDao.class, DoctorNoteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AIRecommendationDao.class, AIRecommendationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PerformanceAlertDao.class, PerformanceAlertDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NotificationDao.class, NotificationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BadgeDao.class, BadgeDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public PatientProfileDao patientProfileDao() {
    if (_patientProfileDao != null) {
      return _patientProfileDao;
    } else {
      synchronized(this) {
        if(_patientProfileDao == null) {
          _patientProfileDao = new PatientProfileDao_Impl(this);
        }
        return _patientProfileDao;
      }
    }
  }

  @Override
  public DoctorProfileDao doctorProfileDao() {
    if (_doctorProfileDao != null) {
      return _doctorProfileDao;
    } else {
      synchronized(this) {
        if(_doctorProfileDao == null) {
          _doctorProfileDao = new DoctorProfileDao_Impl(this);
        }
        return _doctorProfileDao;
      }
    }
  }

  @Override
  public ExerciseSessionDao exerciseSessionDao() {
    if (_exerciseSessionDao != null) {
      return _exerciseSessionDao;
    } else {
      synchronized(this) {
        if(_exerciseSessionDao == null) {
          _exerciseSessionDao = new ExerciseSessionDao_Impl(this);
        }
        return _exerciseSessionDao;
      }
    }
  }

  @Override
  public PerformanceMetricsDao performanceMetricsDao() {
    if (_performanceMetricsDao != null) {
      return _performanceMetricsDao;
    } else {
      synchronized(this) {
        if(_performanceMetricsDao == null) {
          _performanceMetricsDao = new PerformanceMetricsDao_Impl(this);
        }
        return _performanceMetricsDao;
      }
    }
  }

  @Override
  public TherapyPlanDao therapyPlanDao() {
    if (_therapyPlanDao != null) {
      return _therapyPlanDao;
    } else {
      synchronized(this) {
        if(_therapyPlanDao == null) {
          _therapyPlanDao = new TherapyPlanDao_Impl(this);
        }
        return _therapyPlanDao;
      }
    }
  }

  @Override
  public DoctorNoteDao doctorNoteDao() {
    if (_doctorNoteDao != null) {
      return _doctorNoteDao;
    } else {
      synchronized(this) {
        if(_doctorNoteDao == null) {
          _doctorNoteDao = new DoctorNoteDao_Impl(this);
        }
        return _doctorNoteDao;
      }
    }
  }

  @Override
  public AIRecommendationDao aiRecommendationDao() {
    if (_aIRecommendationDao != null) {
      return _aIRecommendationDao;
    } else {
      synchronized(this) {
        if(_aIRecommendationDao == null) {
          _aIRecommendationDao = new AIRecommendationDao_Impl(this);
        }
        return _aIRecommendationDao;
      }
    }
  }

  @Override
  public PerformanceAlertDao performanceAlertDao() {
    if (_performanceAlertDao != null) {
      return _performanceAlertDao;
    } else {
      synchronized(this) {
        if(_performanceAlertDao == null) {
          _performanceAlertDao = new PerformanceAlertDao_Impl(this);
        }
        return _performanceAlertDao;
      }
    }
  }

  @Override
  public NotificationDao notificationDao() {
    if (_notificationDao != null) {
      return _notificationDao;
    } else {
      synchronized(this) {
        if(_notificationDao == null) {
          _notificationDao = new NotificationDao_Impl(this);
        }
        return _notificationDao;
      }
    }
  }

  @Override
  public BadgeDao badgeDao() {
    if (_badgeDao != null) {
      return _badgeDao;
    } else {
      synchronized(this) {
        if(_badgeDao == null) {
          _badgeDao = new BadgeDao_Impl(this);
        }
        return _badgeDao;
      }
    }
  }
}
