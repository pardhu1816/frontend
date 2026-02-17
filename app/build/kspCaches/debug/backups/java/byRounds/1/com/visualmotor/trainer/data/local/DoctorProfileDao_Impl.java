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
import com.visualmotor.trainer.data.model.DoctorProfile;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DoctorProfileDao_Impl implements DoctorProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DoctorProfile> __insertionAdapterOfDoctorProfile;

  private final EntityDeletionOrUpdateAdapter<DoctorProfile> __deletionAdapterOfDoctorProfile;

  private final EntityDeletionOrUpdateAdapter<DoctorProfile> __updateAdapterOfDoctorProfile;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePatientCount;

  public DoctorProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDoctorProfile = new EntityInsertionAdapter<DoctorProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `doctor_profiles` (`id`,`userId`,`specialization`,`licenseNumber`,`hospitalAffiliation`,`yearsOfExperience`,`patientCount`,`profileImageUrl`,`bio`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DoctorProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindString(3, entity.getSpecialization());
        statement.bindString(4, entity.getLicenseNumber());
        statement.bindString(5, entity.getHospitalAffiliation());
        statement.bindLong(6, entity.getYearsOfExperience());
        statement.bindLong(7, entity.getPatientCount());
        if (entity.getProfileImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getProfileImageUrl());
        }
        statement.bindString(9, entity.getBio());
      }
    };
    this.__deletionAdapterOfDoctorProfile = new EntityDeletionOrUpdateAdapter<DoctorProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `doctor_profiles` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DoctorProfile entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfDoctorProfile = new EntityDeletionOrUpdateAdapter<DoctorProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `doctor_profiles` SET `id` = ?,`userId` = ?,`specialization` = ?,`licenseNumber` = ?,`hospitalAffiliation` = ?,`yearsOfExperience` = ?,`patientCount` = ?,`profileImageUrl` = ?,`bio` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DoctorProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindString(3, entity.getSpecialization());
        statement.bindString(4, entity.getLicenseNumber());
        statement.bindString(5, entity.getHospitalAffiliation());
        statement.bindLong(6, entity.getYearsOfExperience());
        statement.bindLong(7, entity.getPatientCount());
        if (entity.getProfileImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getProfileImageUrl());
        }
        statement.bindString(9, entity.getBio());
        statement.bindLong(10, entity.getId());
      }
    };
    this.__preparedStmtOfUpdatePatientCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE doctor_profiles SET patientCount = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertProfile(final DoctorProfile profile,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDoctorProfile.insertAndReturnId(profile);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProfile(final DoctorProfile profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDoctorProfile.handle(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProfile(final DoctorProfile profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDoctorProfile.handle(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePatientCount(final long profileId, final int count,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePatientCount.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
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
          __preparedStmtOfUpdatePatientCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getProfileById(final long profileId,
      final Continuation<? super DoctorProfile> $completion) {
    final String _sql = "SELECT * FROM doctor_profiles WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, profileId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DoctorProfile>() {
      @Override
      @Nullable
      public DoctorProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfSpecialization = CursorUtil.getColumnIndexOrThrow(_cursor, "specialization");
          final int _cursorIndexOfLicenseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "licenseNumber");
          final int _cursorIndexOfHospitalAffiliation = CursorUtil.getColumnIndexOrThrow(_cursor, "hospitalAffiliation");
          final int _cursorIndexOfYearsOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "yearsOfExperience");
          final int _cursorIndexOfPatientCount = CursorUtil.getColumnIndexOrThrow(_cursor, "patientCount");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final DoctorProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final String _tmpSpecialization;
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization);
            final String _tmpLicenseNumber;
            _tmpLicenseNumber = _cursor.getString(_cursorIndexOfLicenseNumber);
            final String _tmpHospitalAffiliation;
            _tmpHospitalAffiliation = _cursor.getString(_cursorIndexOfHospitalAffiliation);
            final int _tmpYearsOfExperience;
            _tmpYearsOfExperience = _cursor.getInt(_cursorIndexOfYearsOfExperience);
            final int _tmpPatientCount;
            _tmpPatientCount = _cursor.getInt(_cursorIndexOfPatientCount);
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpBio;
            _tmpBio = _cursor.getString(_cursorIndexOfBio);
            _result = new DoctorProfile(_tmpId,_tmpUserId,_tmpSpecialization,_tmpLicenseNumber,_tmpHospitalAffiliation,_tmpYearsOfExperience,_tmpPatientCount,_tmpProfileImageUrl,_tmpBio);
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
      final Continuation<? super DoctorProfile> $completion) {
    final String _sql = "SELECT * FROM doctor_profiles WHERE userId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DoctorProfile>() {
      @Override
      @Nullable
      public DoctorProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfSpecialization = CursorUtil.getColumnIndexOrThrow(_cursor, "specialization");
          final int _cursorIndexOfLicenseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "licenseNumber");
          final int _cursorIndexOfHospitalAffiliation = CursorUtil.getColumnIndexOrThrow(_cursor, "hospitalAffiliation");
          final int _cursorIndexOfYearsOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "yearsOfExperience");
          final int _cursorIndexOfPatientCount = CursorUtil.getColumnIndexOrThrow(_cursor, "patientCount");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final DoctorProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final String _tmpSpecialization;
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization);
            final String _tmpLicenseNumber;
            _tmpLicenseNumber = _cursor.getString(_cursorIndexOfLicenseNumber);
            final String _tmpHospitalAffiliation;
            _tmpHospitalAffiliation = _cursor.getString(_cursorIndexOfHospitalAffiliation);
            final int _tmpYearsOfExperience;
            _tmpYearsOfExperience = _cursor.getInt(_cursorIndexOfYearsOfExperience);
            final int _tmpPatientCount;
            _tmpPatientCount = _cursor.getInt(_cursorIndexOfPatientCount);
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpBio;
            _tmpBio = _cursor.getString(_cursorIndexOfBio);
            _result = new DoctorProfile(_tmpId,_tmpUserId,_tmpSpecialization,_tmpLicenseNumber,_tmpHospitalAffiliation,_tmpYearsOfExperience,_tmpPatientCount,_tmpProfileImageUrl,_tmpBio);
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
  public Flow<DoctorProfile> getProfileByUserIdFlow(final long userId) {
    final String _sql = "SELECT * FROM doctor_profiles WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"doctor_profiles"}, new Callable<DoctorProfile>() {
      @Override
      @Nullable
      public DoctorProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfSpecialization = CursorUtil.getColumnIndexOrThrow(_cursor, "specialization");
          final int _cursorIndexOfLicenseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "licenseNumber");
          final int _cursorIndexOfHospitalAffiliation = CursorUtil.getColumnIndexOrThrow(_cursor, "hospitalAffiliation");
          final int _cursorIndexOfYearsOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "yearsOfExperience");
          final int _cursorIndexOfPatientCount = CursorUtil.getColumnIndexOrThrow(_cursor, "patientCount");
          final int _cursorIndexOfProfileImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImageUrl");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final DoctorProfile _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final String _tmpSpecialization;
            _tmpSpecialization = _cursor.getString(_cursorIndexOfSpecialization);
            final String _tmpLicenseNumber;
            _tmpLicenseNumber = _cursor.getString(_cursorIndexOfLicenseNumber);
            final String _tmpHospitalAffiliation;
            _tmpHospitalAffiliation = _cursor.getString(_cursorIndexOfHospitalAffiliation);
            final int _tmpYearsOfExperience;
            _tmpYearsOfExperience = _cursor.getInt(_cursorIndexOfYearsOfExperience);
            final int _tmpPatientCount;
            _tmpPatientCount = _cursor.getInt(_cursorIndexOfPatientCount);
            final String _tmpProfileImageUrl;
            if (_cursor.isNull(_cursorIndexOfProfileImageUrl)) {
              _tmpProfileImageUrl = null;
            } else {
              _tmpProfileImageUrl = _cursor.getString(_cursorIndexOfProfileImageUrl);
            }
            final String _tmpBio;
            _tmpBio = _cursor.getString(_cursorIndexOfBio);
            _result = new DoctorProfile(_tmpId,_tmpUserId,_tmpSpecialization,_tmpLicenseNumber,_tmpHospitalAffiliation,_tmpYearsOfExperience,_tmpPatientCount,_tmpProfileImageUrl,_tmpBio);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
