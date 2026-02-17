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
import com.visualmotor.trainer.data.model.AIRecommendation;
import com.visualmotor.trainer.data.model.ExerciseType;
import com.visualmotor.trainer.data.model.RecommendationPriority;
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
public final class AIRecommendationDao_Impl implements AIRecommendationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AIRecommendation> __insertionAdapterOfAIRecommendation;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<AIRecommendation> __deletionAdapterOfAIRecommendation;

  private final EntityDeletionOrUpdateAdapter<AIRecommendation> __updateAdapterOfAIRecommendation;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsCompleted;

  private final SharedSQLiteStatement __preparedStmtOfDeleteExpiredRecommendations;

  public AIRecommendationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAIRecommendation = new EntityInsertionAdapter<AIRecommendation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `ai_recommendations` (`id`,`patientId`,`createdAt`,`exerciseType`,`recommendedDifficulty`,`estimatedDurationMinutes`,`reason`,`priority`,`isCompleted`,`expiresAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AIRecommendation entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getCreatedAt());
        final String _tmp = __converters.fromExerciseType(entity.getExerciseType());
        statement.bindString(4, _tmp);
        statement.bindLong(5, entity.getRecommendedDifficulty());
        statement.bindLong(6, entity.getEstimatedDurationMinutes());
        statement.bindString(7, entity.getReason());
        final String _tmp_1 = __converters.fromRecommendationPriority(entity.getPriority());
        statement.bindString(8, _tmp_1);
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindLong(10, entity.getExpiresAt());
      }
    };
    this.__deletionAdapterOfAIRecommendation = new EntityDeletionOrUpdateAdapter<AIRecommendation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `ai_recommendations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AIRecommendation entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfAIRecommendation = new EntityDeletionOrUpdateAdapter<AIRecommendation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `ai_recommendations` SET `id` = ?,`patientId` = ?,`createdAt` = ?,`exerciseType` = ?,`recommendedDifficulty` = ?,`estimatedDurationMinutes` = ?,`reason` = ?,`priority` = ?,`isCompleted` = ?,`expiresAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AIRecommendation entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getCreatedAt());
        final String _tmp = __converters.fromExerciseType(entity.getExerciseType());
        statement.bindString(4, _tmp);
        statement.bindLong(5, entity.getRecommendedDifficulty());
        statement.bindLong(6, entity.getEstimatedDurationMinutes());
        statement.bindString(7, entity.getReason());
        final String _tmp_1 = __converters.fromRecommendationPriority(entity.getPriority());
        statement.bindString(8, _tmp_1);
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(9, _tmp_2);
        statement.bindLong(10, entity.getExpiresAt());
        statement.bindLong(11, entity.getId());
      }
    };
    this.__preparedStmtOfMarkAsCompleted = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE ai_recommendations SET isCompleted = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteExpiredRecommendations = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM ai_recommendations WHERE expiresAt < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertRecommendation(final AIRecommendation recommendation,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfAIRecommendation.insertAndReturnId(recommendation);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteRecommendation(final AIRecommendation recommendation,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAIRecommendation.handle(recommendation);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateRecommendation(final AIRecommendation recommendation,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAIRecommendation.handle(recommendation);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsCompleted(final long recommendationId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsCompleted.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, recommendationId);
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
          __preparedStmtOfMarkAsCompleted.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteExpiredRecommendations(final long now,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteExpiredRecommendations.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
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
          __preparedStmtOfDeleteExpiredRecommendations.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<AIRecommendation>> getActiveRecommendations(final long patientId,
      final long now) {
    final String _sql = "SELECT * FROM ai_recommendations WHERE patientId = ? AND isCompleted = 0 AND expiresAt > ? ORDER BY priority DESC, createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"ai_recommendations"}, new Callable<List<AIRecommendation>>() {
      @Override
      @NonNull
      public List<AIRecommendation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfRecommendedDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "recommendedDifficulty");
          final int _cursorIndexOfEstimatedDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDurationMinutes");
          final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "expiresAt");
          final List<AIRecommendation> _result = new ArrayList<AIRecommendation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final AIRecommendation _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpRecommendedDifficulty;
            _tmpRecommendedDifficulty = _cursor.getInt(_cursorIndexOfRecommendedDifficulty);
            final int _tmpEstimatedDurationMinutes;
            _tmpEstimatedDurationMinutes = _cursor.getInt(_cursorIndexOfEstimatedDurationMinutes);
            final String _tmpReason;
            _tmpReason = _cursor.getString(_cursorIndexOfReason);
            final RecommendationPriority _tmpPriority;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfPriority);
            _tmpPriority = __converters.toRecommendationPriority(_tmp_1);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final long _tmpExpiresAt;
            _tmpExpiresAt = _cursor.getLong(_cursorIndexOfExpiresAt);
            _item = new AIRecommendation(_tmpId,_tmpPatientId,_tmpCreatedAt,_tmpExerciseType,_tmpRecommendedDifficulty,_tmpEstimatedDurationMinutes,_tmpReason,_tmpPriority,_tmpIsCompleted,_tmpExpiresAt);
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
  public Object getTopRecommendation(final long patientId, final long now,
      final Continuation<? super AIRecommendation> $completion) {
    final String _sql = "SELECT * FROM ai_recommendations WHERE patientId = ? AND isCompleted = 0 AND expiresAt > ? ORDER BY priority DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, now);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<AIRecommendation>() {
      @Override
      @Nullable
      public AIRecommendation call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfRecommendedDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "recommendedDifficulty");
          final int _cursorIndexOfEstimatedDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedDurationMinutes");
          final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "expiresAt");
          final AIRecommendation _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final ExerciseType _tmpExerciseType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfExerciseType);
            _tmpExerciseType = __converters.toExerciseType(_tmp);
            final int _tmpRecommendedDifficulty;
            _tmpRecommendedDifficulty = _cursor.getInt(_cursorIndexOfRecommendedDifficulty);
            final int _tmpEstimatedDurationMinutes;
            _tmpEstimatedDurationMinutes = _cursor.getInt(_cursorIndexOfEstimatedDurationMinutes);
            final String _tmpReason;
            _tmpReason = _cursor.getString(_cursorIndexOfReason);
            final RecommendationPriority _tmpPriority;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfPriority);
            _tmpPriority = __converters.toRecommendationPriority(_tmp_1);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final long _tmpExpiresAt;
            _tmpExpiresAt = _cursor.getLong(_cursorIndexOfExpiresAt);
            _result = new AIRecommendation(_tmpId,_tmpPatientId,_tmpCreatedAt,_tmpExerciseType,_tmpRecommendedDifficulty,_tmpEstimatedDurationMinutes,_tmpReason,_tmpPriority,_tmpIsCompleted,_tmpExpiresAt);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
