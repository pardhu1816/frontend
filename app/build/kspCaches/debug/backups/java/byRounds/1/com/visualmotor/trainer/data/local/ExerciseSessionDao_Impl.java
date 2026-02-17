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
import com.visualmotor.trainer.data.model.ExerciseSession;
import com.visualmotor.trainer.data.model.ExerciseType;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Integer;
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
public final class ExerciseSessionDao_Impl implements ExerciseSessionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ExerciseSession> __insertionAdapterOfExerciseSession;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<ExerciseSession> __deletionAdapterOfExerciseSession;

  private final EntityDeletionOrUpdateAdapter<ExerciseSession> __updateAdapterOfExerciseSession;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsSynced;

  public ExerciseSessionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExerciseSession = new EntityInsertionAdapter<ExerciseSession>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `exercise_sessions` (`id`,`patientId`,`exerciseType`,`difficultyLevel`,`startTime`,`endTime`,`durationSeconds`,`isPaused`,`isCompleted`,`score`,`accuracy`,`averageReactionTimeMs`,`totalAttempts`,`correctAttempts`,`missedAttempts`,`syncedToCloud`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSession entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        final String _tmp = __converters.fromExerciseType(entity.getExerciseType());
        statement.bindString(3, _tmp);
        statement.bindLong(4, entity.getDifficultyLevel());
        statement.bindLong(5, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getEndTime());
        }
        statement.bindLong(7, entity.getDurationSeconds());
        final int _tmp_1 = entity.isPaused() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindLong(10, entity.getScore());
        statement.bindDouble(11, entity.getAccuracy());
        statement.bindLong(12, entity.getAverageReactionTimeMs());
        statement.bindLong(13, entity.getTotalAttempts());
        statement.bindLong(14, entity.getCorrectAttempts());
        statement.bindLong(15, entity.getMissedAttempts());
        final int _tmp_3 = entity.getSyncedToCloud() ? 1 : 0;
        statement.bindLong(16, _tmp_3);
      }
    };
    this.__deletionAdapterOfExerciseSession = new EntityDeletionOrUpdateAdapter<ExerciseSession>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `exercise_sessions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSession entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfExerciseSession = new EntityDeletionOrUpdateAdapter<ExerciseSession>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `exercise_sessions` SET `id` = ?,`patientId` = ?,`exerciseType` = ?,`difficultyLevel` = ?,`startTime` = ?,`endTime` = ?,`durationSeconds` = ?,`isPaused` = ?,`isCompleted` = ?,`score` = ?,`accuracy` = ?,`averageReactionTimeMs` = ?,`totalAttempts` = ?,`correctAttempts` = ?,`missedAttempts` = ?,`syncedToCloud` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSession entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        final String _tmp = __converters.fromExerciseType(entity.getExerciseType());
        statement.bindString(3, _tmp);
        statement.bindLong(4, entity.getDifficultyLevel());
        statement.bindLong(5, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getEndTime());
        }
        statement.bindLong(7, entity.getDurationSeconds());
        final int _tmp_1 = entity.isPaused() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindLong(10, entity.getScore());
        statement.bindDouble(11, entity.getAccuracy());
        statement.bindLong(12, entity.getAverageReactionTimeMs());
        statement.bindLong(13, entity.getTotalAttempts());
        statement.bindLong(14, entity.getCorrectAttempts());
        statement.bindLong(15, entity.getMissedAttempts());
        final int _tmp_3 = entity.getSyncedToCloud() ? 1 : 0;
        statement.bindLong(16, _tmp_3);
        statement.bindLong(17, entity.getId());
      }
    };
    this.__preparedStmtOfMarkAsSynced = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE exercise_sessions SET syncedToCloud = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertSession(final ExerciseSession session,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfExerciseSession.insertAndReturnId(session);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSession(final ExerciseSession session,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfExerciseSession.handle(session);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSession(final ExerciseSession session,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfExerciseSession.handle(session);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsSynced(final long sessionId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsSynced.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, sessionId);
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
          __preparedStmtOfMarkAsSynced.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getSessionById(final long sessionId,
      final Continuation<? super ExerciseSession> $completion) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, sessionId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ExerciseSession>() {
      @Override
      @Nullable
      public ExerciseSession call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final ExerciseSession _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _result = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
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
  public Flow<List<ExerciseSession>> getSessionsByPatient(final long patientId) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE patientId = ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercise_sessions"}, new Callable<List<ExerciseSession>>() {
      @Override
      @NonNull
      public List<ExerciseSession> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final List<ExerciseSession> _result = new ArrayList<ExerciseSession>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSession _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _item = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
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
  public Object getRecentSessions(final long patientId, final int limit,
      final Continuation<? super List<ExerciseSession>> $completion) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE patientId = ? ORDER BY startTime DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ExerciseSession>>() {
      @Override
      @NonNull
      public List<ExerciseSession> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final List<ExerciseSession> _result = new ArrayList<ExerciseSession>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSession _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _item = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
            _result.add(_item);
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
  public Flow<List<ExerciseSession>> getSessionsByType(final long patientId,
      final ExerciseType type) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE patientId = ? AND exerciseType = ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    final String _tmp = __converters.fromExerciseType(type);
    _statement.bindString(_argIndex, _tmp);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercise_sessions"}, new Callable<List<ExerciseSession>>() {
      @Override
      @NonNull
      public List<ExerciseSession> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final List<ExerciseSession> _result = new ArrayList<ExerciseSession>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSession _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp_1);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_2 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_3 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_4 != 0;
            _item = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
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
  public Object getSessionsInDateRange(final long patientId, final long startDate,
      final long endDate, final Continuation<? super List<ExerciseSession>> $completion) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE patientId = ? AND startTime >= ? AND startTime <= ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ExerciseSession>>() {
      @Override
      @NonNull
      public List<ExerciseSession> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final List<ExerciseSession> _result = new ArrayList<ExerciseSession>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSession _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _item = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
            _result.add(_item);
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
  public Object getLastCompletedSession(final long patientId,
      final Continuation<? super ExerciseSession> $completion) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE patientId = ? AND isCompleted = 1 ORDER BY startTime DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ExerciseSession>() {
      @Override
      @Nullable
      public ExerciseSession call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final ExerciseSession _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _result = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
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
  public Object getCompletedSessionCount(final long patientId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM exercise_sessions WHERE patientId = ? AND isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
  public Object getAverageAccuracy(final long patientId,
      final Continuation<? super Float> $completion) {
    final String _sql = "SELECT AVG(accuracy) FROM exercise_sessions WHERE patientId = ? AND isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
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
  public Object getAverageReactionTime(final long patientId,
      final Continuation<? super Long> $completion) {
    final String _sql = "SELECT AVG(averageReactionTimeMs) FROM exercise_sessions WHERE patientId = ? AND isCompleted = 1 AND exerciseType = 'REACTION_SPEED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Long>() {
      @Override
      @Nullable
      public Long call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Long _result;
          if (_cursor.moveToFirst()) {
            final Long _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(0);
            }
            _result = _tmp;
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
  public Object getUnsyncedSessions(final Continuation<? super List<ExerciseSession>> $completion) {
    final String _sql = "SELECT * FROM exercise_sessions WHERE syncedToCloud = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ExerciseSession>>() {
      @Override
      @NonNull
      public List<ExerciseSession> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDifficultyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "difficultyLevel");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "accuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfTotalAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAttempts");
          final int _cursorIndexOfCorrectAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "correctAttempts");
          final int _cursorIndexOfMissedAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "missedAttempts");
          final int _cursorIndexOfSyncedToCloud = CursorUtil.getColumnIndexOrThrow(_cursor, "syncedToCloud");
          final List<ExerciseSession> _result = new ArrayList<ExerciseSession>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSession _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpDifficultyLevel;
            _tmpDifficultyLevel = _cursor.getInt(_cursorIndexOfDifficultyLevel);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final float _tmpAccuracy;
            _tmpAccuracy = _cursor.getFloat(_cursorIndexOfAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final int _tmpTotalAttempts;
            _tmpTotalAttempts = _cursor.getInt(_cursorIndexOfTotalAttempts);
            final int _tmpCorrectAttempts;
            _tmpCorrectAttempts = _cursor.getInt(_cursorIndexOfCorrectAttempts);
            final int _tmpMissedAttempts;
            _tmpMissedAttempts = _cursor.getInt(_cursorIndexOfMissedAttempts);
            final boolean _tmpSyncedToCloud;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfSyncedToCloud);
            _tmpSyncedToCloud = _tmp_3 != 0;
            _item = new ExerciseSession(_tmpId,_tmpPatientId,_tmpExerciseType,_tmpDifficultyLevel,_tmpStartTime,_tmpEndTime,_tmpDurationSeconds,_tmpIsPaused,_tmpIsCompleted,_tmpScore,_tmpAccuracy,_tmpAverageReactionTimeMs,_tmpTotalAttempts,_tmpCorrectAttempts,_tmpMissedAttempts,_tmpSyncedToCloud);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
