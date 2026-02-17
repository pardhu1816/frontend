package com.visualmotor.trainer.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.visualmotor.trainer.data.model.Gender;
import com.visualmotor.trainer.data.model.MedicalCondition;
import com.visualmotor.trainer.data.model.PatientProfile;
import com.visualmotor.trainer.data.model.TherapyGoal;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PatientProfileDao_Impl implements PatientProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PatientProfile> __insertionAdapterOfPatientProfile;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<PatientProfile> __deletionAdapterOfPatientProfile;

  private final EntityDeletionOrUpdateAdapter<PatientProfile> __updateAdapterOfPatientProfile;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStreak;

  private final SharedSQLiteStatement __preparedStmtOfUpdateDifficultyLevel;

  private final SharedSQLiteStatement __preparedStmtOfIncrementSessionCount;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAverageAccuracy;

  public PatientProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPatientProfile = new EntityInsertionAdapter<PatientProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `patient_profiles` (`id`,`userId`,`age`,`gender`,`medicalConditions`,`therapyGoals`,`currentDifficultyLevel`,`assignedDoctorId`,`streakDays`,`totalSessions`,`averageAccuracy`,`lastSessionDate`,`profileImageUrl`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PatientProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getAge());
        final String _tmp = __converters.fromGender(entity.getGender());
        statement.bindString(4, _tmp);
        final String _tmp_1 = __converters.fromMedicalConditions(entity.getMedicalConditions());
        statement.bindString(5, _tmp_1);
        final String _tmp_2 = __converters.fromTherapyGoals(entity.getTherapyGoals());
        statement.bindString(6, _tmp_2);
        statement.bindLong(7, entity.getCurrentDifficultyLevel());
        if (entity.getAssignedDoctorId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getAssignedDoctorId());
        }
        statement.bindLong(9, entity.getStreakDays());
        statement.bindLong(10, entity.getTotalSessions());
        statement.bindDouble(11, entity.getAverageAccuracy());
        if (entity.getLastSessionDate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getLastSessionDate());
        }
        if (entity.getProfileImageUrl() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getProfileImageUrl());
        }
        statement.bindString(14, entity.getNotes());
      }
    };
    this.__deletionAdapterOfPatientProfile = new EntityDeletionOrUpdateAdapter<PatientProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `patient_profiles` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PatientProfile entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPatientProfile = new EntityDeletionOrUpdateAdapter<PatientProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `patient_profiles` SET `id` = ?,`userId` = ?,`age` = ?,`gender` = ?,`medicalConditions` = ?,`therapyGoals` = ?,`currentDifficultyLevel` = ?,`assignedDoctorId` = ?,`streakDays` = ?,`totalSessions` = ?,`averageAccuracy` = ?,`lastSessionDate` = ?,`profileImageUrl` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PatientProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getAge());
        final String _tmp = __converters.fromGender(entity.getGender());
        statement.bindString(4, _tmp);
        final String _tmp_1 = __converters.fromMedicalConditions(entity.getMedicalConditions());
        statement.bindString(5, _tmp_1);
        final String _tmp_2 = __converters.fromTherapyGoals(entity.getTherapyGoals());
        statement.bindString(6, _tmp_2);
        statement.bindLong(7, entity.getCurrentDifficultyLevel());
        if (entity.getAssignedDoctorId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getAssignedDoctorId());
        }
        statement.bindLong(9, entity.getStreakDays());
        statement.bindLong(10, entity.getTotalSessions());
        statement.bindDouble(11, entity.getAverageAccuracy());
        if (entity.getLastSessionDate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getLastSessionDate());
        }
        if (entity.getProfileImageUrl() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getProfileImageUrl());
        }
        statement.bindString(14, entity.getNotes());
        statement.bindLong(15, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateStreak = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE patient_profiles SET streakDays = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateDifficultyLevel = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE patient_profiles SET currentDifficultyLevel = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementSessionCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE patient_profiles SET totalSessions = totalSessions + 1, lastSessionDate = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateAverageAccuracy = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE patient_profiles SET averageAccuracy = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertProfile(final PatientProfile profile,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPatientProfile.insertAndReturnId(profile);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProfile(final PatientProfile profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPatientProfile.handle(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProfile(final PatientProfile profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPatientProfile.handle(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStreak(final long profileId, final int streak,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStreak.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, streak);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, profileId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateStreak.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDifficultyLevel(final long profileId, final int level,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDifficultyLevel.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, level);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, profileId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateDifficultyLevel.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementSessionCount(final long profileId, final long date,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementSessionCount.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, date);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, profileId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfIncrementSessionCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAverageAccuracy(final long profileId, final float accuracy,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAverageAccuracy.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, accuracy);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, profileId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateAverageAccuracy.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getProfileById(final long profileId,
      final Continuation<? super PatientProfile> $completion) {
    final String _sql = "SELECT * FROM patient_profiles WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, profileId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PatientProfile>() {
      @Override
      @Nullable
      public PatientProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfMedicalConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "medicalConditions");
          final int _cursorIndexOfTherapyGoals = CursorUtil.getColumnIndexOrThrow(_cursor, "therapyGoals");
          final int _cursorIndexOfCurrentDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "currentDifficultyLevel");
          final int _cursorIndexOfAssignedDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedDoctorId");
          final int _cursorIndexOfStreakDays = CursorUtil.getColumnIndexOrThrow(_cursor, "streakDays");
          final int _cursorIndexOfTotalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessions");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfLastSessionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSessionDate");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final PatientProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final Gender _tmpGender;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfGender);
            _tmpGender = __converters.toGender(_tmp);
            final List<MedicalCondition> _tmpMedicalConditions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfMedicalConditions);
            _tmpMedicalConditions = __converters.toMedicalConditions(_tmp_1);
            final List<TherapyGoal> _tmpTherapyGoals;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfTherapyGoals);
            _tmpTherapyGoals = __converters.toTherapyGoals(_tmp_2);
            final int _tmpCurrentDifficultyLevel;
            _tmpCurrentDifficultyLevel = _cursor.getInt(_cursorIndexOfCurrentDifficultyLevel);
            final Long _tmpAssignedDoctorId;
            if (_cursor.isNull(_cursorIndexOfAssignedDoctorId)) {
              _tmpAssignedDoctorId = null;
            } else {
              _tmpAssignedDoctorId = _cursor.getLong(_cursorIndexOfAssignedDoctorId);
            }
            final int _tmpStreakDays;
            _tmpStreakDays = _cursor.getInt(_cursorIndexOfStreakDays);
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final Long _tmpLastSessionDate;
            if (_cursor.isNull(_cursorIndexOfLastSessionDate)) {
              _tmpLastSessionDate = null;
            } else {
              _tmpLastSessionDate = _cursor.getLong(_cursorIndexOfLastSessionDate);
            }
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new PatientProfile(_tmpId,_tmpUserId,_tmpAge,_tmpGender,_tmpMedicalConditions,_tmpTherapyGoals,_tmpCurrentDifficultyLevel,_tmpAssignedDoctorId,_tmpStreakDays,_tmpTotalSessions,_tmpAverageAccuracy,_tmpLastSessionDate,_tmpProfileImageUrl,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getProfileByUserId(final long userId,
      final Continuation<? super PatientProfile> $completion) {
    final String _sql = "SELECT * FROM patient_profiles WHERE userId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PatientProfile>() {
      @Override
      @Nullable
      public PatientProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfMedicalConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "medicalConditions");
          final int _cursorIndexOfTherapyGoals = CursorUtil.getColumnIndexOrThrow(_cursor, "therapyGoals");
          final int _cursorIndexOfCurrentDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "currentDifficultyLevel");
          final int _cursorIndexOfAssignedDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedDoctorId");
          final int _cursorIndexOfStreakDays = CursorUtil.getColumnIndexOrThrow(_cursor, "streakDays");
          final int _cursorIndexOfTotalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessions");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfLastSessionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSessionDate");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final PatientProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final Gender _tmpGender;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfGender);
            _tmpGender = __converters.toGender(_tmp);
            final List<MedicalCondition> _tmpMedicalConditions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfMedicalConditions);
            _tmpMedicalConditions = __converters.toMedicalConditions(_tmp_1);
            final List<TherapyGoal> _tmpTherapyGoals;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfTherapyGoals);
            _tmpTherapyGoals = __converters.toTherapyGoals(_tmp_2);
            final int _tmpCurrentDifficultyLevel;
            _tmpCurrentDifficultyLevel = _cursor.getInt(_cursorIndexOfCurrentDifficultyLevel);
            final Long _tmpAssignedDoctorId;
            if (_cursor.isNull(_cursorIndexOfAssignedDoctorId)) {
              _tmpAssignedDoctorId = null;
            } else {
              _tmpAssignedDoctorId = _cursor.getLong(_cursorIndexOfAssignedDoctorId);
            }
            final int _tmpStreakDays;
            _tmpStreakDays = _cursor.getInt(_cursorIndexOfStreakDays);
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final Long _tmpLastSessionDate;
            if (_cursor.isNull(_cursorIndexOfLastSessionDate)) {
              _tmpLastSessionDate = null;
            } else {
              _tmpLastSessionDate = _cursor.getLong(_cursorIndexOfLastSessionDate);
            }
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new PatientProfile(_tmpId,_tmpUserId,_tmpAge,_tmpGender,_tmpMedicalConditions,_tmpTherapyGoals,_tmpCurrentDifficultyLevel,_tmpAssignedDoctorId,_tmpStreakDays,_tmpTotalSessions,_tmpAverageAccuracy,_tmpLastSessionDate,_tmpProfileImageUrl,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<PatientProfile> getProfileByUserIdFlow(final long userId) {
    final String _sql = "SELECT * FROM patient_profiles WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patient_profiles"}, new Callable<PatientProfile>() {
      @Override
      @Nullable
      public PatientProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfMedicalConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "medicalConditions");
          final int _cursorIndexOfTherapyGoals = CursorUtil.getColumnIndexOrThrow(_cursor, "therapyGoals");
          final int _cursorIndexOfCurrentDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "currentDifficultyLevel");
          final int _cursorIndexOfAssignedDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedDoctorId");
          final int _cursorIndexOfStreakDays = CursorUtil.getColumnIndexOrThrow(_cursor, "streakDays");
          final int _cursorIndexOfTotalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessions");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfLastSessionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSessionDate");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final PatientProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final Gender _tmpGender;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfGender);
            _tmpGender = __converters.toGender(_tmp);
            final List<MedicalCondition> _tmpMedicalConditions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfMedicalConditions);
            _tmpMedicalConditions = __converters.toMedicalConditions(_tmp_1);
            final List<TherapyGoal> _tmpTherapyGoals;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfTherapyGoals);
            _tmpTherapyGoals = __converters.toTherapyGoals(_tmp_2);
            final int _tmpCurrentDifficultyLevel;
            _tmpCurrentDifficultyLevel = _cursor.getInt(_cursorIndexOfCurrentDifficultyLevel);
            final Long _tmpAssignedDoctorId;
            if (_cursor.isNull(_cursorIndexOfAssignedDoctorId)) {
              _tmpAssignedDoctorId = null;
            } else {
              _tmpAssignedDoctorId = _cursor.getLong(_cursorIndexOfAssignedDoctorId);
            }
            final int _tmpStreakDays;
            _tmpStreakDays = _cursor.getInt(_cursorIndexOfStreakDays);
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final Long _tmpLastSessionDate;
            if (_cursor.isNull(_cursorIndexOfLastSessionDate)) {
              _tmpLastSessionDate = null;
            } else {
              _tmpLastSessionDate = _cursor.getLong(_cursorIndexOfLastSessionDate);
            }
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new PatientProfile(_tmpId,_tmpUserId,_tmpAge,_tmpGender,_tmpMedicalConditions,_tmpTherapyGoals,_tmpCurrentDifficultyLevel,_tmpAssignedDoctorId,_tmpStreakDays,_tmpTotalSessions,_tmpAverageAccuracy,_tmpLastSessionDate,_tmpProfileImageUrl,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PatientProfile>> getPatientsByDoctor(final long doctorId) {
    final String _sql = "SELECT * FROM patient_profiles WHERE assignedDoctorId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, doctorId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patient_profiles"}, new Callable<List<PatientProfile>>() {
      @Override
      @NonNull
      public List<PatientProfile> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfMedicalConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "medicalConditions");
          final int _cursorIndexOfTherapyGoals = CursorUtil.getColumnIndexOrThrow(_cursor, "therapyGoals");
          final int _cursorIndexOfCurrentDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "currentDifficultyLevel");
          final int _cursorIndexOfAssignedDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedDoctorId");
          final int _cursorIndexOfStreakDays = CursorUtil.getColumnIndexOrThrow(_cursor, "streakDays");
          final int _cursorIndexOfTotalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessions");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfLastSessionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSessionDate");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<PatientProfile> _result = new ArrayList<PatientProfile>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PatientProfile _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final Gender _tmpGender;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfGender);
            _tmpGender = __converters.toGender(_tmp);
            final List<MedicalCondition> _tmpMedicalConditions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfMedicalConditions);
            _tmpMedicalConditions = __converters.toMedicalConditions(_tmp_1);
            final List<TherapyGoal> _tmpTherapyGoals;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfTherapyGoals);
            _tmpTherapyGoals = __converters.toTherapyGoals(_tmp_2);
            final int _tmpCurrentDifficultyLevel;
            _tmpCurrentDifficultyLevel = _cursor.getInt(_cursorIndexOfCurrentDifficultyLevel);
            final Long _tmpAssignedDoctorId;
            if (_cursor.isNull(_cursorIndexOfAssignedDoctorId)) {
              _tmpAssignedDoctorId = null;
            } else {
              _tmpAssignedDoctorId = _cursor.getLong(_cursorIndexOfAssignedDoctorId);
            }
            final int _tmpStreakDays;
            _tmpStreakDays = _cursor.getInt(_cursorIndexOfStreakDays);
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final Long _tmpLastSessionDate;
            if (_cursor.isNull(_cursorIndexOfLastSessionDate)) {
              _tmpLastSessionDate = null;
            } else {
              _tmpLastSessionDate = _cursor.getLong(_cursorIndexOfLastSessionDate);
            }
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new PatientProfile(_tmpId,_tmpUserId,_tmpAge,_tmpGender,_tmpMedicalConditions,_tmpTherapyGoals,_tmpCurrentDifficultyLevel,_tmpAssignedDoctorId,_tmpStreakDays,_tmpTotalSessions,_tmpAverageAccuracy,_tmpLastSessionDate,_tmpProfileImageUrl,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PatientProfile>> getAllPatients() {
    final String _sql = "SELECT * FROM patient_profiles";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"patient_profiles"}, new Callable<List<PatientProfile>>() {
      @Override
      @NonNull
      public List<PatientProfile> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfAge = CursorUtil.getColumnIndexOrThrow(_cursor, "age");
          final int _cursorIndexOfGender = CursorUtil.getColumnIndexOrThrow(_cursor, "gender");
          final int _cursorIndexOfMedicalConditions = CursorUtil.getColumnIndexOrThrow(_cursor, "medicalConditions");
          final int _cursorIndexOfTherapyGoals = CursorUtil.getColumnIndexOrThrow(_cursor, "therapyGoals");
          final int _cursorIndexOfCurrentDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "currentDifficultyLevel");
          final int _cursorIndexOfAssignedDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "assignedDoctorId");
          final int _cursorIndexOfStreakDays = CursorUtil.getColumnIndexOrThrow(_cursor, "streakDays");
          final int _cursorIndexOfTotalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessions");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfLastSessionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSessionDate");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<PatientProfile> _result = new ArrayList<PatientProfile>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PatientProfile _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final int _tmpAge;
            _tmpAge = _cursor.getInt(_cursorIndexOfAge);
            final Gender _tmpGender;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfGender);
            _tmpGender = __converters.toGender(_tmp);
            final List<MedicalCondition> _tmpMedicalConditions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfMedicalConditions);
            _tmpMedicalConditions = __converters.toMedicalConditions(_tmp_1);
            final List<TherapyGoal> _tmpTherapyGoals;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfTherapyGoals);
            _tmpTherapyGoals = __converters.toTherapyGoals(_tmp_2);
            final int _tmpCurrentDifficultyLevel;
            _tmpCurrentDifficultyLevel = _cursor.getInt(_cursorIndexOfCurrentDifficultyLevel);
            final Long _tmpAssignedDoctorId;
            if (_cursor.isNull(_cursorIndexOfAssignedDoctorId)) {
              _tmpAssignedDoctorId = null;
            } else {
              _tmpAssignedDoctorId = _cursor.getLong(_cursorIndexOfAssignedDoctorId);
            }
            final int _tmpStreakDays;
            _tmpStreakDays = _cursor.getInt(_cursorIndexOfStreakDays);
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final Long _tmpLastSessionDate;
            if (_cursor.isNull(_cursorIndexOfLastSessionDate)) {
              _tmpLastSessionDate = null;
            } else {
              _tmpLastSessionDate = _cursor.getLong(_cursorIndexOfLastSessionDate);
            }
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new PatientProfile(_tmpId,_tmpUserId,_tmpAge,_tmpGender,_tmpMedicalConditions,_tmpTherapyGoals,_tmpCurrentDifficultyLevel,_tmpAssignedDoctorId,_tmpStreakDays,_tmpTotalSessions,_tmpAverageAccuracy,_tmpLastSessionDate,_tmpProfileImageUrl,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
