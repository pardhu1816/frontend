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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.visualmotor.trainer.data.model.ExerciseType;
import com.visualmotor.trainer.data.model.PerformanceMetrics;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PerformanceMetricsDao_Impl implements PerformanceMetricsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PerformanceMetrics> __insertionAdapterOfPerformanceMetrics;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<PerformanceMetrics> __updateAdapterOfPerformanceMetrics;

  public PerformanceMetricsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPerformanceMetrics = new EntityInsertionAdapter<PerformanceMetrics>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `performance_metrics` (`id`,`patientId`,`date`,`totalSessionsCompleted`,`totalTimeSpentSeconds`,`averageAccuracy`,`averageReactionTimeMs`,`improvementPercentage`,`exerciseBreakdown`,`streakMaintained`,`aiDifficultyAdjustment`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceMetrics entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getDate());
        statement.bindLong(4, entity.getTotalSessionsCompleted());
        statement.bindLong(5, entity.getTotalTimeSpentSeconds());
        statement.bindDouble(6, entity.getAverageAccuracy());
        statement.bindLong(7, entity.getAverageReactionTimeMs());
        statement.bindDouble(8, entity.getImprovementPercentage());
        final String _tmp = __converters.fromExerciseBreakdown(entity.getExerciseBreakdown());
        statement.bindString(9, _tmp);
        final int _tmp_1 = entity.getStreakMaintained() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.getAiDifficultyAdjustment());
      }
    };
    this.__updateAdapterOfPerformanceMetrics = new EntityDeletionOrUpdateAdapter<PerformanceMetrics>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `performance_metrics` SET `id` = ?,`patientId` = ?,`date` = ?,`totalSessionsCompleted` = ?,`totalTimeSpentSeconds` = ?,`averageAccuracy` = ?,`averageReactionTimeMs` = ?,`improvementPercentage` = ?,`exerciseBreakdown` = ?,`streakMaintained` = ?,`aiDifficultyAdjustment` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceMetrics entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getDate());
        statement.bindLong(4, entity.getTotalSessionsCompleted());
        statement.bindLong(5, entity.getTotalTimeSpentSeconds());
        statement.bindDouble(6, entity.getAverageAccuracy());
        statement.bindLong(7, entity.getAverageReactionTimeMs());
        statement.bindDouble(8, entity.getImprovementPercentage());
        final String _tmp = __converters.fromExerciseBreakdown(entity.getExerciseBreakdown());
        statement.bindString(9, _tmp);
        final int _tmp_1 = entity.getStreakMaintained() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.getAiDifficultyAdjustment());
        statement.bindLong(12, entity.getId());
      }
    };
  }

  @Override
  public Object insertMetrics(final PerformanceMetrics metrics,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPerformanceMetrics.insertAndReturnId(metrics);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMetrics(final PerformanceMetrics metrics,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPerformanceMetrics.handle(metrics);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PerformanceMetrics>> getMetricsByPatient(final long patientId) {
    final String _sql = "SELECT * FROM performance_metrics WHERE patientId = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance_metrics"}, new Callable<List<PerformanceMetrics>>() {
      @Override
      @NonNull
      public List<PerformanceMetrics> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalSessionsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessionsCompleted");
          final int _cursorIndexOfTotalTimeSpentSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTimeSpentSeconds");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfImprovementPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "improvementPercentage");
          final int _cursorIndexOfExerciseBreakdown = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseBreakdown");
          final int _cursorIndexOfStreakMaintained = CursorUtil.getColumnIndexOrThrow(_cursor, "streakMaintained");
          final int _cursorIndexOfAiDifficultyAdjustment = CursorUtil.getColumnIndexOrThrow(_cursor, "aiDifficultyAdjustment");
          final List<PerformanceMetrics> _result = new ArrayList<PerformanceMetrics>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceMetrics _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final int _tmpTotalSessionsCompleted;
            _tmpTotalSessionsCompleted = _cursor.getInt(_cursorIndexOfTotalSessionsCompleted);
            final int _tmpTotalTimeSpentSeconds;
            _tmpTotalTimeSpentSeconds = _cursor.getInt(_cursorIndexOfTotalTimeSpentSeconds);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final float _tmpImprovementPercentage;
            _tmpImprovementPercentage = _cursor.getFloat(_cursorIndexOfImprovementPercentage);
            final Map<ExerciseType, Integer> _tmpExerciseBreakdown;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseBreakdown);
            _tmpExerciseBreakdown = __converters.toExerciseBreakdown(_tmp);
            final boolean _tmpStreakMaintained;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStreakMaintained);
            _tmpStreakMaintained = _tmp_1 != 0;
            final int _tmpAiDifficultyAdjustment;
            _tmpAiDifficultyAdjustment = _cursor.getInt(_cursorIndexOfAiDifficultyAdjustment);
            _item = new PerformanceMetrics(_tmpId,_tmpPatientId,_tmpDate,_tmpTotalSessionsCompleted,_tmpTotalTimeSpentSeconds,_tmpAverageAccuracy,_tmpAverageReactionTimeMs,_tmpImprovementPercentage,_tmpExerciseBreakdown,_tmpStreakMaintained,_tmpAiDifficultyAdjustment);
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
  public Object getMetricsForDate(final long patientId, final long date,
      final Continuation<? super PerformanceMetrics> $completion) {
    final String _sql = "SELECT * FROM performance_metrics WHERE patientId = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PerformanceMetrics>() {
      @Override
      @Nullable
      public PerformanceMetrics call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalSessionsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessionsCompleted");
          final int _cursorIndexOfTotalTimeSpentSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTimeSpentSeconds");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfImprovementPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "improvementPercentage");
          final int _cursorIndexOfExerciseBreakdown = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseBreakdown");
          final int _cursorIndexOfStreakMaintained = CursorUtil.getColumnIndexOrThrow(_cursor, "streakMaintained");
          final int _cursorIndexOfAiDifficultyAdjustment = CursorUtil.getColumnIndexOrThrow(_cursor, "aiDifficultyAdjustment");
          final PerformanceMetrics _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final int _tmpTotalSessionsCompleted;
            _tmpTotalSessionsCompleted = _cursor.getInt(_cursorIndexOfTotalSessionsCompleted);
            final int _tmpTotalTimeSpentSeconds;
            _tmpTotalTimeSpentSeconds = _cursor.getInt(_cursorIndexOfTotalTimeSpentSeconds);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final float _tmpImprovementPercentage;
            _tmpImprovementPercentage = _cursor.getFloat(_cursorIndexOfImprovementPercentage);
            final Map<ExerciseType, Integer> _tmpExerciseBreakdown;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseBreakdown);
            _tmpExerciseBreakdown = __converters.toExerciseBreakdown(_tmp);
            final boolean _tmpStreakMaintained;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStreakMaintained);
            _tmpStreakMaintained = _tmp_1 != 0;
            final int _tmpAiDifficultyAdjustment;
            _tmpAiDifficultyAdjustment = _cursor.getInt(_cursorIndexOfAiDifficultyAdjustment);
            _result = new PerformanceMetrics(_tmpId,_tmpPatientId,_tmpDate,_tmpTotalSessionsCompleted,_tmpTotalTimeSpentSeconds,_tmpAverageAccuracy,_tmpAverageReactionTimeMs,_tmpImprovementPercentage,_tmpExerciseBreakdown,_tmpStreakMaintained,_tmpAiDifficultyAdjustment);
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
  public Object getMetricsInRange(final long patientId, final long startDate, final long endDate,
      final Continuation<? super List<PerformanceMetrics>> $completion) {
    final String _sql = "SELECT * FROM performance_metrics WHERE patientId = ? AND date >= ? AND date <= ? ORDER BY date ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, startDate);
    _argIndex = 3;
    _statement.bindLong(_argIndex, endDate);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<PerformanceMetrics>>() {
      @Override
      @NonNull
      public List<PerformanceMetrics> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalSessionsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessionsCompleted");
          final int _cursorIndexOfTotalTimeSpentSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTimeSpentSeconds");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfImprovementPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "improvementPercentage");
          final int _cursorIndexOfExerciseBreakdown = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseBreakdown");
          final int _cursorIndexOfStreakMaintained = CursorUtil.getColumnIndexOrThrow(_cursor, "streakMaintained");
          final int _cursorIndexOfAiDifficultyAdjustment = CursorUtil.getColumnIndexOrThrow(_cursor, "aiDifficultyAdjustment");
          final List<PerformanceMetrics> _result = new ArrayList<PerformanceMetrics>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceMetrics _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final int _tmpTotalSessionsCompleted;
            _tmpTotalSessionsCompleted = _cursor.getInt(_cursorIndexOfTotalSessionsCompleted);
            final int _tmpTotalTimeSpentSeconds;
            _tmpTotalTimeSpentSeconds = _cursor.getInt(_cursorIndexOfTotalTimeSpentSeconds);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final float _tmpImprovementPercentage;
            _tmpImprovementPercentage = _cursor.getFloat(_cursorIndexOfImprovementPercentage);
            final Map<ExerciseType, Integer> _tmpExerciseBreakdown;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseBreakdown);
            _tmpExerciseBreakdown = __converters.toExerciseBreakdown(_tmp);
            final boolean _tmpStreakMaintained;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStreakMaintained);
            _tmpStreakMaintained = _tmp_1 != 0;
            final int _tmpAiDifficultyAdjustment;
            _tmpAiDifficultyAdjustment = _cursor.getInt(_cursorIndexOfAiDifficultyAdjustment);
            _item = new PerformanceMetrics(_tmpId,_tmpPatientId,_tmpDate,_tmpTotalSessionsCompleted,_tmpTotalTimeSpentSeconds,_tmpAverageAccuracy,_tmpAverageReactionTimeMs,_tmpImprovementPercentage,_tmpExerciseBreakdown,_tmpStreakMaintained,_tmpAiDifficultyAdjustment);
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
  public Object getRecentMetrics(final long patientId, final int days,
      final Continuation<? super List<PerformanceMetrics>> $completion) {
    final String _sql = "SELECT * FROM performance_metrics WHERE patientId = ? ORDER BY date DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, days);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<PerformanceMetrics>>() {
      @Override
      @NonNull
      public List<PerformanceMetrics> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalSessionsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSessionsCompleted");
          final int _cursorIndexOfTotalTimeSpentSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTimeSpentSeconds");
          final int _cursorIndexOfAverageAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "averageAccuracy");
          final int _cursorIndexOfAverageReactionTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "averageReactionTimeMs");
          final int _cursorIndexOfImprovementPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "improvementPercentage");
          final int _cursorIndexOfExerciseBreakdown = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseBreakdown");
          final int _cursorIndexOfStreakMaintained = CursorUtil.getColumnIndexOrThrow(_cursor, "streakMaintained");
          final int _cursorIndexOfAiDifficultyAdjustment = CursorUtil.getColumnIndexOrThrow(_cursor, "aiDifficultyAdjustment");
          final List<PerformanceMetrics> _result = new ArrayList<PerformanceMetrics>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceMetrics _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpDate;
            _tmpDate = _cursor.getLong(_cursorIndexOfDate);
            final int _tmpTotalSessionsCompleted;
            _tmpTotalSessionsCompleted = _cursor.getInt(_cursorIndexOfTotalSessionsCompleted);
            final int _tmpTotalTimeSpentSeconds;
            _tmpTotalTimeSpentSeconds = _cursor.getInt(_cursorIndexOfTotalTimeSpentSeconds);
            final float _tmpAverageAccuracy;
            _tmpAverageAccuracy = _cursor.getFloat(_cursorIndexOfAverageAccuracy);
            final long _tmpAverageReactionTimeMs;
            _tmpAverageReactionTimeMs = _cursor.getLong(_cursorIndexOfAverageReactionTimeMs);
            final float _tmpImprovementPercentage;
            _tmpImprovementPercentage = _cursor.getFloat(_cursorIndexOfImprovementPercentage);
            final Map<ExerciseType, Integer> _tmpExerciseBreakdown;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseBreakdown);
            _tmpExerciseBreakdown = __converters.toExerciseBreakdown(_tmp);
            final boolean _tmpStreakMaintained;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStreakMaintained);
            _tmpStreakMaintained = _tmp_1 != 0;
            final int _tmpAiDifficultyAdjustment;
            _tmpAiDifficultyAdjustment = _cursor.getInt(_cursorIndexOfAiDifficultyAdjustment);
            _item = new PerformanceMetrics(_tmpId,_tmpPatientId,_tmpDate,_tmpTotalSessionsCompleted,_tmpTotalTimeSpentSeconds,_tmpAverageAccuracy,_tmpAverageReactionTimeMs,_tmpImprovementPercentage,_tmpExerciseBreakdown,_tmpStreakMaintained,_tmpAiDifficultyAdjustment);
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
