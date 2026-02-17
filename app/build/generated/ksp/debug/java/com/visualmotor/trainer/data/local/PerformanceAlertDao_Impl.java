package com.visualmotor.trainer.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.visualmotor.trainer.data.model.AlertSeverity;
import com.visualmotor.trainer.data.model.AlertType;
import com.visualmotor.trainer.data.model.PerformanceAlert;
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
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PerformanceAlertDao_Impl implements PerformanceAlertDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PerformanceAlert> __insertionAdapterOfPerformanceAlert;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<PerformanceAlert> __deletionAdapterOfPerformanceAlert;

  private final EntityDeletionOrUpdateAdapter<PerformanceAlert> __updateAdapterOfPerformanceAlert;

  private final SharedSQLiteStatement __preparedStmtOfMarkAsRead;

  private final SharedSQLiteStatement __preparedStmtOfDismissAlert;

  public PerformanceAlertDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPerformanceAlert = new EntityInsertionAdapter<PerformanceAlert>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `performance_alerts` (`id`,`patientId`,`createdAt`,`alertType`,`message`,`severity`,`isRead`,`isDismissed`,`relatedSessionId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceAlert entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getCreatedAt());
        final String _tmp = __converters.fromAlertType(entity.getAlertType());
        statement.bindString(4, _tmp);
        statement.bindString(5, entity.getMessage());
        final String _tmp_1 = __converters.fromAlertSeverity(entity.getSeverity());
        statement.bindString(6, _tmp_1);
        final int _tmp_2 = entity.isRead() ? 1 : 0;
        statement.bindLong(7, _tmp_2);
        final int _tmp_3 = entity.isDismissed() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        if (entity.getRelatedSessionId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getRelatedSessionId());
        }
      }
    };
    this.__deletionAdapterOfPerformanceAlert = new EntityDeletionOrUpdateAdapter<PerformanceAlert>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `performance_alerts` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceAlert entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPerformanceAlert = new EntityDeletionOrUpdateAdapter<PerformanceAlert>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `performance_alerts` SET `id` = ?,`patientId` = ?,`createdAt` = ?,`alertType` = ?,`message` = ?,`severity` = ?,`isRead` = ?,`isDismissed` = ?,`relatedSessionId` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceAlert entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPatientId());
        statement.bindLong(3, entity.getCreatedAt());
        final String _tmp = __converters.fromAlertType(entity.getAlertType());
        statement.bindString(4, _tmp);
        statement.bindString(5, entity.getMessage());
        final String _tmp_1 = __converters.fromAlertSeverity(entity.getSeverity());
        statement.bindString(6, _tmp_1);
        final int _tmp_2 = entity.isRead() ? 1 : 0;
        statement.bindLong(7, _tmp_2);
        final int _tmp_3 = entity.isDismissed() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        if (entity.getRelatedSessionId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getRelatedSessionId());
        }
        statement.bindLong(10, entity.getId());
      }
    };
    this.__preparedStmtOfMarkAsRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE performance_alerts SET isRead = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDismissAlert = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE performance_alerts SET isDismissed = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAlert(final PerformanceAlert alert,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPerformanceAlert.insertAndReturnId(alert);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAlert(final PerformanceAlert alert,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPerformanceAlert.handle(alert);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAlert(final PerformanceAlert alert,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPerformanceAlert.handle(alert);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markAsRead(final long alertId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkAsRead.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, alertId);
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
          __preparedStmtOfMarkAsRead.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object dismissAlert(final long alertId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDismissAlert.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, alertId);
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
          __preparedStmtOfDismissAlert.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PerformanceAlert>> getActiveAlertsByPatient(final long patientId) {
    final String _sql = "SELECT * FROM performance_alerts WHERE patientId = ? AND isDismissed = 0 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, patientId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance_alerts"}, new Callable<List<PerformanceAlert>>() {
      @Override
      @NonNull
      public List<PerformanceAlert> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfAlertType = CursorUtil.getColumnIndexOrThrow(_cursor, "alertType");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfSeverity = CursorUtil.getColumnIndexOrThrow(_cursor, "severity");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final int _cursorIndexOfIsDismissed = CursorUtil.getColumnIndexOrThrow(_cursor, "isDismissed");
          final int _cursorIndexOfRelatedSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "relatedSessionId");
          final List<PerformanceAlert> _result = new ArrayList<PerformanceAlert>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceAlert _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final AlertType _tmpAlertType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfAlertType);
            _tmpAlertType = __converters.toAlertType(_tmp);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AlertSeverity _tmpSeverity;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfSeverity);
            _tmpSeverity = __converters.toAlertSeverity(_tmp_1);
            final boolean _tmpIsRead;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_2 != 0;
            final boolean _tmpIsDismissed;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsDismissed);
            _tmpIsDismissed = _tmp_3 != 0;
            final Long _tmpRelatedSessionId;
            if (_cursor.isNull(_cursorIndexOfRelatedSessionId)) {
              _tmpRelatedSessionId = null;
            } else {
              _tmpRelatedSessionId = _cursor.getLong(_cursorIndexOfRelatedSessionId);
            }
            _item = new PerformanceAlert(_tmpId,_tmpPatientId,_tmpCreatedAt,_tmpAlertType,_tmpMessage,_tmpSeverity,_tmpIsRead,_tmpIsDismissed,_tmpRelatedSessionId);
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
  public Flow<List<PerformanceAlert>> getUnreadAlerts() {
    final String _sql = "SELECT * FROM performance_alerts WHERE isRead = 0 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance_alerts"}, new Callable<List<PerformanceAlert>>() {
      @Override
      @NonNull
      public List<PerformanceAlert> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfAlertType = CursorUtil.getColumnIndexOrThrow(_cursor, "alertType");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfSeverity = CursorUtil.getColumnIndexOrThrow(_cursor, "severity");
          final int _cursorIndexOfIsRead = CursorUtil.getColumnIndexOrThrow(_cursor, "isRead");
          final int _cursorIndexOfIsDismissed = CursorUtil.getColumnIndexOrThrow(_cursor, "isDismissed");
          final int _cursorIndexOfRelatedSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "relatedSessionId");
          final List<PerformanceAlert> _result = new ArrayList<PerformanceAlert>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceAlert _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPatientId;
            _tmpPatientId = _cursor.getLong(_cursorIndexOfPatientId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final AlertType _tmpAlertType;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfAlertType);
            _tmpAlertType = __converters.toAlertType(_tmp);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final AlertSeverity _tmpSeverity;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfSeverity);
            _tmpSeverity = __converters.toAlertSeverity(_tmp_1);
            final boolean _tmpIsRead;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsRead);
            _tmpIsRead = _tmp_2 != 0;
            final boolean _tmpIsDismissed;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsDismissed);
            _tmpIsDismissed = _tmp_3 != 0;
            final Long _tmpRelatedSessionId;
            if (_cursor.isNull(_cursorIndexOfRelatedSessionId)) {
              _tmpRelatedSessionId = null;
            } else {
              _tmpRelatedSessionId = _cursor.getLong(_cursorIndexOfRelatedSessionId);
            }
            _item = new PerformanceAlert(_tmpId,_tmpPatientId,_tmpCreatedAt,_tmpAlertType,_tmpMessage,_tmpSeverity,_tmpIsRead,_tmpIsDismissed,_tmpRelatedSessionId);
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
  public Flow<Integer> getUnreadAlertCount() {
    final String _sql = "SELECT COUNT(*) FROM performance_alerts WHERE isRead = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance_alerts"}, new Callable<Integer>() {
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
