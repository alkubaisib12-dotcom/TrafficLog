package com.example.trafficlog.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.trafficlog.model.Vehicle;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VehicleDao_Impl implements VehicleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Vehicle> __insertionAdapterOfVehicle;

  private final EntityDeletionOrUpdateAdapter<Vehicle> __deletionAdapterOfVehicle;

  private final EntityDeletionOrUpdateAdapter<Vehicle> __updateAdapterOfVehicle;

  private final SharedSQLiteStatement __preparedStmtOfDeleteVehicleById;

  public VehicleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVehicle = new EntityInsertionAdapter<Vehicle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `vehicles` (`id`,`user_id`,`type`,`image_uri`,`license_plate`,`registration_date`,`registration_expiry`,`insurance_company`,`insurance_expiry`,`mot_last_date`,`mot_next_date`,`tax_last_date`,`tax_next_date`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Vehicle entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.userId);
        if (entity.type == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.type);
        }
        if (entity.imageUri == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.imageUri);
        }
        if (entity.licensePlate == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.licensePlate);
        }
        if (entity.registrationDate == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.registrationDate);
        }
        if (entity.registrationExpiry == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.registrationExpiry);
        }
        if (entity.insuranceCompany == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.insuranceCompany);
        }
        if (entity.insuranceExpiry == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.insuranceExpiry);
        }
        if (entity.motLastDate == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.motLastDate);
        }
        if (entity.motNextDate == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.motNextDate);
        }
        if (entity.taxLastDate == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.taxLastDate);
        }
        if (entity.taxNextDate == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.taxNextDate);
        }
      }
    };
    this.__deletionAdapterOfVehicle = new EntityDeletionOrUpdateAdapter<Vehicle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `vehicles` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Vehicle entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfVehicle = new EntityDeletionOrUpdateAdapter<Vehicle>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `vehicles` SET `id` = ?,`user_id` = ?,`type` = ?,`image_uri` = ?,`license_plate` = ?,`registration_date` = ?,`registration_expiry` = ?,`insurance_company` = ?,`insurance_expiry` = ?,`mot_last_date` = ?,`mot_next_date` = ?,`tax_last_date` = ?,`tax_next_date` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Vehicle entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.userId);
        if (entity.type == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.type);
        }
        if (entity.imageUri == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.imageUri);
        }
        if (entity.licensePlate == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.licensePlate);
        }
        if (entity.registrationDate == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.registrationDate);
        }
        if (entity.registrationExpiry == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.registrationExpiry);
        }
        if (entity.insuranceCompany == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.insuranceCompany);
        }
        if (entity.insuranceExpiry == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.insuranceExpiry);
        }
        if (entity.motLastDate == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.motLastDate);
        }
        if (entity.motNextDate == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.motNextDate);
        }
        if (entity.taxLastDate == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.taxLastDate);
        }
        if (entity.taxNextDate == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.taxNextDate);
        }
        statement.bindLong(14, entity.id);
      }
    };
    this.__preparedStmtOfDeleteVehicleById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM vehicles WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insertVehicle(final Vehicle vehicle) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfVehicle.insertAndReturnId(vehicle);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteVehicle(final Vehicle vehicle) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfVehicle.handle(vehicle);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateVehicle(final Vehicle vehicle) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfVehicle.handle(vehicle);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteVehicleById(final int vehicleId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteVehicleById.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, vehicleId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteVehicleById.release(_stmt);
    }
  }

  @Override
  public List<Vehicle> getVehiclesForUser(final int userId) {
    final String _sql = "SELECT * FROM vehicles WHERE user_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
      final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
      final int _cursorIndexOfImageUri = CursorUtil.getColumnIndexOrThrow(_cursor, "image_uri");
      final int _cursorIndexOfLicensePlate = CursorUtil.getColumnIndexOrThrow(_cursor, "license_plate");
      final int _cursorIndexOfRegistrationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "registration_date");
      final int _cursorIndexOfRegistrationExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "registration_expiry");
      final int _cursorIndexOfInsuranceCompany = CursorUtil.getColumnIndexOrThrow(_cursor, "insurance_company");
      final int _cursorIndexOfInsuranceExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "insurance_expiry");
      final int _cursorIndexOfMotLastDate = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_last_date");
      final int _cursorIndexOfMotNextDate = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_next_date");
      final int _cursorIndexOfTaxLastDate = CursorUtil.getColumnIndexOrThrow(_cursor, "tax_last_date");
      final int _cursorIndexOfTaxNextDate = CursorUtil.getColumnIndexOrThrow(_cursor, "tax_next_date");
      final List<Vehicle> _result = new ArrayList<Vehicle>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Vehicle _item;
        _item = new Vehicle();
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _item.userId = _cursor.getInt(_cursorIndexOfUserId);
        if (_cursor.isNull(_cursorIndexOfType)) {
          _item.type = null;
        } else {
          _item.type = _cursor.getString(_cursorIndexOfType);
        }
        if (_cursor.isNull(_cursorIndexOfImageUri)) {
          _item.imageUri = null;
        } else {
          _item.imageUri = _cursor.getString(_cursorIndexOfImageUri);
        }
        if (_cursor.isNull(_cursorIndexOfLicensePlate)) {
          _item.licensePlate = null;
        } else {
          _item.licensePlate = _cursor.getString(_cursorIndexOfLicensePlate);
        }
        if (_cursor.isNull(_cursorIndexOfRegistrationDate)) {
          _item.registrationDate = null;
        } else {
          _item.registrationDate = _cursor.getString(_cursorIndexOfRegistrationDate);
        }
        if (_cursor.isNull(_cursorIndexOfRegistrationExpiry)) {
          _item.registrationExpiry = null;
        } else {
          _item.registrationExpiry = _cursor.getString(_cursorIndexOfRegistrationExpiry);
        }
        if (_cursor.isNull(_cursorIndexOfInsuranceCompany)) {
          _item.insuranceCompany = null;
        } else {
          _item.insuranceCompany = _cursor.getString(_cursorIndexOfInsuranceCompany);
        }
        if (_cursor.isNull(_cursorIndexOfInsuranceExpiry)) {
          _item.insuranceExpiry = null;
        } else {
          _item.insuranceExpiry = _cursor.getString(_cursorIndexOfInsuranceExpiry);
        }
        if (_cursor.isNull(_cursorIndexOfMotLastDate)) {
          _item.motLastDate = null;
        } else {
          _item.motLastDate = _cursor.getString(_cursorIndexOfMotLastDate);
        }
        if (_cursor.isNull(_cursorIndexOfMotNextDate)) {
          _item.motNextDate = null;
        } else {
          _item.motNextDate = _cursor.getString(_cursorIndexOfMotNextDate);
        }
        if (_cursor.isNull(_cursorIndexOfTaxLastDate)) {
          _item.taxLastDate = null;
        } else {
          _item.taxLastDate = _cursor.getString(_cursorIndexOfTaxLastDate);
        }
        if (_cursor.isNull(_cursorIndexOfTaxNextDate)) {
          _item.taxNextDate = null;
        } else {
          _item.taxNextDate = _cursor.getString(_cursorIndexOfTaxNextDate);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Vehicle getVehicleById(final int vehicleId) {
    final String _sql = "SELECT * FROM vehicles WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, vehicleId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
      final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
      final int _cursorIndexOfImageUri = CursorUtil.getColumnIndexOrThrow(_cursor, "image_uri");
      final int _cursorIndexOfLicensePlate = CursorUtil.getColumnIndexOrThrow(_cursor, "license_plate");
      final int _cursorIndexOfRegistrationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "registration_date");
      final int _cursorIndexOfRegistrationExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "registration_expiry");
      final int _cursorIndexOfInsuranceCompany = CursorUtil.getColumnIndexOrThrow(_cursor, "insurance_company");
      final int _cursorIndexOfInsuranceExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "insurance_expiry");
      final int _cursorIndexOfMotLastDate = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_last_date");
      final int _cursorIndexOfMotNextDate = CursorUtil.getColumnIndexOrThrow(_cursor, "mot_next_date");
      final int _cursorIndexOfTaxLastDate = CursorUtil.getColumnIndexOrThrow(_cursor, "tax_last_date");
      final int _cursorIndexOfTaxNextDate = CursorUtil.getColumnIndexOrThrow(_cursor, "tax_next_date");
      final Vehicle _result;
      if (_cursor.moveToFirst()) {
        _result = new Vehicle();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        _result.userId = _cursor.getInt(_cursorIndexOfUserId);
        if (_cursor.isNull(_cursorIndexOfType)) {
          _result.type = null;
        } else {
          _result.type = _cursor.getString(_cursorIndexOfType);
        }
        if (_cursor.isNull(_cursorIndexOfImageUri)) {
          _result.imageUri = null;
        } else {
          _result.imageUri = _cursor.getString(_cursorIndexOfImageUri);
        }
        if (_cursor.isNull(_cursorIndexOfLicensePlate)) {
          _result.licensePlate = null;
        } else {
          _result.licensePlate = _cursor.getString(_cursorIndexOfLicensePlate);
        }
        if (_cursor.isNull(_cursorIndexOfRegistrationDate)) {
          _result.registrationDate = null;
        } else {
          _result.registrationDate = _cursor.getString(_cursorIndexOfRegistrationDate);
        }
        if (_cursor.isNull(_cursorIndexOfRegistrationExpiry)) {
          _result.registrationExpiry = null;
        } else {
          _result.registrationExpiry = _cursor.getString(_cursorIndexOfRegistrationExpiry);
        }
        if (_cursor.isNull(_cursorIndexOfInsuranceCompany)) {
          _result.insuranceCompany = null;
        } else {
          _result.insuranceCompany = _cursor.getString(_cursorIndexOfInsuranceCompany);
        }
        if (_cursor.isNull(_cursorIndexOfInsuranceExpiry)) {
          _result.insuranceExpiry = null;
        } else {
          _result.insuranceExpiry = _cursor.getString(_cursorIndexOfInsuranceExpiry);
        }
        if (_cursor.isNull(_cursorIndexOfMotLastDate)) {
          _result.motLastDate = null;
        } else {
          _result.motLastDate = _cursor.getString(_cursorIndexOfMotLastDate);
        }
        if (_cursor.isNull(_cursorIndexOfMotNextDate)) {
          _result.motNextDate = null;
        } else {
          _result.motNextDate = _cursor.getString(_cursorIndexOfMotNextDate);
        }
        if (_cursor.isNull(_cursorIndexOfTaxLastDate)) {
          _result.taxLastDate = null;
        } else {
          _result.taxLastDate = _cursor.getString(_cursorIndexOfTaxLastDate);
        }
        if (_cursor.isNull(_cursorIndexOfTaxNextDate)) {
          _result.taxNextDate = null;
        } else {
          _result.taxNextDate = _cursor.getString(_cursorIndexOfTaxNextDate);
        }
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
