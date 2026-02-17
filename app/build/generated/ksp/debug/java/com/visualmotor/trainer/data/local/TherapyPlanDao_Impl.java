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
import com.visualmotor.trainer.data.model.ExercisePrescription;
import com.visualmotor.trainer.data.model.TherapyPlan;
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
public final class TherapyPlanDao_Impl implements TherapyPlanDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TherapyPlan> __insertionAdapterOfTherapyPlan;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<TherapyPlan> __deletionAdapterOfTherapyPlan;

  private final EntityDeletionOrUpdateAdapter<TherapyPlan> __updateAdapterOfTherapyPlan;

  private final SharedSQLiteStatement __preparedStmtOfDeactivateAllPlansForPatient;

  public TherapyPlanDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTherapyPlan = new EntityInsertionAdapter<TherapyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `therapy_plans` (`id`,`patientId`,`doctorId`,`title`,`description`,`createdAt`,`updatedAt`,`startDate`,`endDate`,`isActive`,`exercisePrescriptions`,`weeklyGoalSessions`,`weeklyGoalMinutes`,`targetAccuracy`,`notes`,`isAISuggested`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TherapyPlan entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        if (entity.getDoctorId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getDoctorId());
        }
        statement.bindString(4, entity.getTitle());
        statement.bindString(5, entity.getDescription());
        statement.bindLong(6, entity.getCreatedAt());
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindLong(8, entity.getStartDate());
        if (entity.getEndDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getEndDate());
        }
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(10, _tmp);
        final String _tmp_1 = __converters.fromExercisePrescriptions(entity.getExercisePrescriptions());
        statement.bindString(11, _tmp_1);
        statement.bindLong(12, entity.getWeeklyGoalSessions());
        statement.bindLong(13, entity.getWeeklyGoalMinutes());
        statement.bindDouble(14, entity.getTargetAccuracy());
        statement.bindString(15, entity.getNotes());
        final int _tmp_2 = entity.isAISuggested() ? 1 : 0;
        statement.bindLong(16, _tmp_2);
      }
    };
    this.__deletionAdapterOfTherapyPlan = new EntityDeletionOrUpdateAdapter<TherapyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `therapy_plans` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TherapyPlan entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTherapyPlan = new EntityDeletionOrUpdateAdapter<TherapyPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `therapy_plans` SET `id` = ?,`patientId` = ?,`doctorId` = ?,`title` = ?,`description` = ?,`createdAt` = ?,`updatedAt` = ?,`startDate` = ?,`endDate` = ?,`isActive` = ?,`exercisePrescriptions` = ?,`weeklyGoalSessions` = ?,`weeklyGoalMinutes` = ?,`targetAccuracy` = ?,`notes` = ?,`isAISuggested` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TherapyPlan entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        if (entity.getDoctorId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getDoctorId());
        }
        statement.bindString(4, entity.getTitle());
        statement.bindString(5, entity.getDescription());
        statement.bindLong(6, entity.getCreatedAt());
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindLong(8, entity.getStartDate());
        if (entity.getEndDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getEndDate());
        }
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(10, _tmp);
        final String _tmp_1 = __converters.fromExercisePrescriptions(entity.getExercisePrescriptions());
        statement.bindString(11, _tmp_1);
        statement.bindLong(12, entity.getWeeklyGoalSessions());
        statement.bindLong(13, entity.getWeeklyGoalMinutes());
        statement.bindDouble(14, entity.getTargetAccuracy());
        statement.bindString(15, entity.getNotes());
        final int _tmp_2 = entity.isAISuggested() ? 1 : 0;
        statement.bindLong(16, _tmp_2);
        statement.bindLong(17, entity.getId());
      }
    };
    this.__preparedStmtOfDeactivateAllPlansForPatient = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE therapy_plans SET isActive = 0 WHERE patientId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertPlan(final TherapyPlan plan, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTherapyPlan.insertAndReturnId(plan);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePlan(final TherapyPlan plan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTherapyPlan.handle(plan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePlan(final TherapyPlan plan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTherapyPlan.handle(plan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deactivateAllPlansForPatient(final long patientId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeactivateAllPlansForPatient.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, patientId);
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
          __preparedStmtOfDeactivateAllPlansForPatient.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getPlanById(final long planId,
      final Continuation<? super TherapyPlan> $completion) {
    final String _sql = "SELECT * FROM therapy_plans WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, planId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TherapyPlan>() {
      @Override
      @Nullable
      public TherapyPlan call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExercisePrescriptions = CursorUtil.getColumnIndexOrThrow(_cursor, "exercisePrescriptions");
          final int _cursorIndexOfWeeklyGoalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalSessions");
          final int _cursorIndexOfWeeklyGoalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalMinutes");
          final int _cursorIndexOfTargetAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAccuracy");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsAISuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isAISuggested");
          final TherapyPlan _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final Long _tmpDoctorId;
            if (_cursor.isNull(_cursorIndexOfDoctorId)) {
              _tmpDoctorId = null;
            } else {
              _tmpDoctorId = _cursor.getLong(_cursorIndexOfDoctorId);
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final Long _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            }
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final List<ExercisePrescription> _tmpExercisePrescriptions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfExercisePrescriptions);
            _tmpExercisePrescriptions = __converters.toExercisePrescriptions(_tmp_1);
            final int _tmpWeeklyGoalSessions;
            _tmpWeeklyGoalSessions = _cursor.getInt(_cursorIndexOfWeeklyGoalSessions);
            final int _tmpWeeklyGoalMinutes;
            _tmpWeeklyGoalMinutes = _cursor.getInt(_cursorIndexOfWeeklyGoalMinutes);
            final float _tmpTargetAccuracy;
            _tmpTargetAccuracy = _cursor.getFloat(_cursorIndexOfTargetAccuracy);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final boolean _tmpIsAISuggested;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAISuggested);
            _tmpIsAISuggested = _tmp_2 != 0;
            _result = new TherapyPlan(_tmpId,_tmpPatientId,_tmpDoctorId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpExercisePrescriptions,_tmpWeeklyGoalSessions,_tmpWeeklyGoalMinutes,_tmpTargetAccuracy,_tmpNotes,_tmpIsAISuggested);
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
  public Object getActivePlanForPatient(final long patientId,
      final Continuation<? super TherapyPlan> $completion) {
    final String _sql = "SELECT * FROM therapy_plans WHERE patientId = ? AND isActive = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TherapyPlan>() {
      @Override
      @Nullable
      public TherapyPlan call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExercisePrescriptions = CursorUtil.getColumnIndexOrThrow(_cursor, "exercisePrescriptions");
          final int _cursorIndexOfWeeklyGoalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalSessions");
          final int _cursorIndexOfWeeklyGoalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalMinutes");
          final int _cursorIndexOfTargetAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAccuracy");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsAISuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isAISuggested");
          final TherapyPlan _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final Long _tmpDoctorId;
            if (_cursor.isNull(_cursorIndexOfDoctorId)) {
              _tmpDoctorId = null;
            } else {
              _tmpDoctorId = _cursor.getLong(_cursorIndexOfDoctorId);
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final Long _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            }
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final List<ExercisePrescription> _tmpExercisePrescriptions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfExercisePrescriptions);
            _tmpExercisePrescriptions = __converters.toExercisePrescriptions(_tmp_1);
            final int _tmpWeeklyGoalSessions;
            _tmpWeeklyGoalSessions = _cursor.getInt(_cursorIndexOfWeeklyGoalSessions);
            final int _tmpWeeklyGoalMinutes;
            _tmpWeeklyGoalMinutes = _cursor.getInt(_cursorIndexOfWeeklyGoalMinutes);
            final float _tmpTargetAccuracy;
            _tmpTargetAccuracy = _cursor.getFloat(_cursorIndexOfTargetAccuracy);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final boolean _tmpIsAISuggested;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAISuggested);
            _tmpIsAISuggested = _tmp_2 != 0;
            _result = new TherapyPlan(_tmpId,_tmpPatientId,_tmpDoctorId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpExercisePrescriptions,_tmpWeeklyGoalSessions,_tmpWeeklyGoalMinutes,_tmpTargetAccuracy,_tmpNotes,_tmpIsAISuggested);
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
  public Flow<List<TherapyPlan>> getPlansByPatient(final long patientId) {
    final String _sql = "SELECT * FROM therapy_plans WHERE patientId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"therapy_plans"}, new Callable<List<TherapyPlan>>() {
      @Override
      @NonNull
      public List<TherapyPlan> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExercisePrescriptions = CursorUtil.getColumnIndexOrThrow(_cursor, "exercisePrescriptions");
          final int _cursorIndexOfWeeklyGoalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalSessions");
          final int _cursorIndexOfWeeklyGoalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalMinutes");
          final int _cursorIndexOfTargetAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAccuracy");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsAISuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isAISuggested");
          final List<TherapyPlan> _result = new ArrayList<TherapyPlan>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TherapyPlan _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final Long _tmpDoctorId;
            if (_cursor.isNull(_cursorIndexOfDoctorId)) {
              _tmpDoctorId = null;
            } else {
              _tmpDoctorId = _cursor.getLong(_cursorIndexOfDoctorId);
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final Long _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            }
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final List<ExercisePrescription> _tmpExercisePrescriptions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfExercisePrescriptions);
            _tmpExercisePrescriptions = __converters.toExercisePrescriptions(_tmp_1);
            final int _tmpWeeklyGoalSessions;
            _tmpWeeklyGoalSessions = _cursor.getInt(_cursorIndexOfWeeklyGoalSessions);
            final int _tmpWeeklyGoalMinutes;
            _tmpWeeklyGoalMinutes = _cursor.getInt(_cursorIndexOfWeeklyGoalMinutes);
            final float _tmpTargetAccuracy;
            _tmpTargetAccuracy = _cursor.getFloat(_cursorIndexOfTargetAccuracy);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final boolean _tmpIsAISuggested;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAISuggested);
            _tmpIsAISuggested = _tmp_2 != 0;
            _item = new TherapyPlan(_tmpId,_tmpPatientId,_tmpDoctorId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpExercisePrescriptions,_tmpWeeklyGoalSessions,_tmpWeeklyGoalMinutes,_tmpTargetAccuracy,_tmpNotes,_tmpIsAISuggested);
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
  public Flow<List<TherapyPlan>> getPlansByDoctor(final long doctorId) {
    final String _sql = "SELECT * FROM therapy_plans WHERE doctorId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, doctorId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"therapy_plans"}, new Callable<List<TherapyPlan>>() {
      @Override
      @NonNull
      public List<TherapyPlan> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfExercisePrescriptions = CursorUtil.getColumnIndexOrThrow(_cursor, "exercisePrescriptions");
          final int _cursorIndexOfWeeklyGoalSessions = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalSessions");
          final int _cursorIndexOfWeeklyGoalMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoalMinutes");
          final int _cursorIndexOfTargetAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "targetAccuracy");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsAISuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isAISuggested");
          final List<TherapyPlan> _result = new ArrayList<TherapyPlan>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TherapyPlan _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final Long _tmpDoctorId;
            if (_cursor.isNull(_cursorIndexOfDoctorId)) {
              _tmpDoctorId = null;
            } else {
              _tmpDoctorId = _cursor.getLong(_cursorIndexOfDoctorId);
            }
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final Long _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            }
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final List<ExercisePrescription> _tmpExercisePrescriptions;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfExercisePrescriptions);
            _tmpExercisePrescriptions = __converters.toExercisePrescriptions(_tmp_1);
            final int _tmpWeeklyGoalSessions;
            _tmpWeeklyGoalSessions = _cursor.getInt(_cursorIndexOfWeeklyGoalSessions);
            final int _tmpWeeklyGoalMinutes;
            _tmpWeeklyGoalMinutes = _cursor.getInt(_cursorIndexOfWeeklyGoalMinutes);
            final float _tmpTargetAccuracy;
            _tmpTargetAccuracy = _cursor.getFloat(_cursorIndexOfTargetAccuracy);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final boolean _tmpIsAISuggested;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsAISuggested);
            _tmpIsAISuggested = _tmp_2 != 0;
            _item = new TherapyPlan(_tmpId,_tmpPatientId,_tmpDoctorId,_tmpTitle,_tmpDescription,_tmpCreatedAt,_tmpUpdatedAt,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpExercisePrescriptions,_tmpWeeklyGoalSessions,_tmpWeeklyGoalMinutes,_tmpTargetAccuracy,_tmpNotes,_tmpIsAISuggested);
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
