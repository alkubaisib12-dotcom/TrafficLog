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
import com.example.trafficlog.model.MaintenanceEntry;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class MaintenanceDao_Impl implements MaintenanceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MaintenanceEntry> __insertionAdapterOfMaintenanceEntry;

  private final EntityDeletionOrUpdateAdapter<MaintenanceEntry> __updateAdapterOfMaintenanceEntry;

  private final SharedSQLiteStatement __preparedStmtOfDeleteMaintenanceForVehicle;

  public MaintenanceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMaintenanceEntry = new EntityInsertionAdapter<MaintenanceEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `maintenance_entries` (`id`,`vehicle_id`,`engine_oil_last_changed`,`engine_oil_interval`,`tires_last_changed`,`tires_mileage`,`maintenance_last_service`,`spark_plugs_last_replaced`,`spark_plugs_interval`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaintenanceEntry entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.vehicleId);
        if (entity.engineOilLastChanged == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.engineOilLastChanged);
        }
        if (entity.engineOilInterval == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.engineOilInterval);
        }
        if (entity.tiresLastChanged == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.tiresLastChanged);
        }
        if (entity.tiresMileage == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.tiresMileage);
        }
        if (entity.maintenanceLastService == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.maintenanceLastService);
        }
        if (entity.sparkPlugsLastReplaced == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.sparkPlugsLastReplaced);
        }
        if (entity.sparkPlugsInterval == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.sparkPlugsInterval);
        }
      }
    };
    this.__updateAdapterOfMaintenanceEntry = new EntityDeletionOrUpdateAdapter<MaintenanceEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `maintenance_entries` SET `id` = ?,`vehicle_id` = ?,`engine_oil_last_changed` = ?,`engine_oil_interval` = ?,`tires_last_changed` = ?,`tires_mileage` = ?,`maintenance_last_service` = ?,`spark_plugs_last_replaced` = ?,`spark_plugs_interval` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaintenanceEntry entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.vehicleId);
        if (entity.engineOilLastChanged == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.engineOilLastChanged);
        }
        if (entity.engineOilInterval == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.engineOilInterval);
        }
        if (entity.tiresLastChanged == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.tiresLastChanged);
        }
        if (entity.tiresMileage == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.tiresMileage);
        }
        if (entity.maintenanceLastService == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.maintenanceLastService);
        }
        if (entity.sparkPlugsLastReplaced == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.sparkPlugsLastReplaced);
        }
        if (entity.sparkPlugsInterval == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.sparkPlugsInterval);
        }
        statement.bindLong(10, entity.id);
      }
    };
    this.__preparedStmtOfDeleteMaintenanceForVehicle = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM maintenance_entries WHERE vehicle_id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insertMaintenance(final MaintenanceEntry entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfMaintenanceEntry.insertAndReturnId(entry);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateMaintenance(final MaintenanceEntry entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfMaintenanceEntry.handle(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteMaintenanceForVehicle(final int vehicleId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteMaintenanceForVehicle.acquire();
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
      __preparedStmtOfDeleteMaintenanceForVehicle.release(_stmt);
    }
  }

  @Override
  public MaintenanceEntry getMaintenanceForVehicle(final int vehicleId) {
    final String _sql = "SELECT * FROM maintenance_entries WHERE vehicle_id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, vehicleId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfVehicleId = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicle_id");
      final int _cursorIndexOfEngineOilLastChanged = CursorUtil.getColumnIndexOrThrow(_cursor, "engine_oil_last_changed");
      final int _cursorIndexOfEngineOilInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "engine_oil_interval");
      final int _cursorIndexOfTiresLastChanged = CursorUtil.getColumnIndexOrThrow(_cursor, "tires_last_changed");
      final int _cursorIndexOfTiresMileage = CursorUtil.getColumnIndexOrThrow(_cursor, "tires_mileage");
      final int _cursorIndexOfMaintenanceLastService = CursorUtil.getColumnIndexOrThrow(_cursor, "maintenance_last_service");
      final int _cursorIndexOfSparkPlugsLastReplaced = CursorUtil.getColumnIndexOrThrow(_cursor, "spark_plugs_last_replaced");
      final int _cursorIndexOfSparkPlugsInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "spark_plugs_interval");
      final MaintenanceEntry _result;
      if (_cursor.moveToFirst()) {
        _result = new MaintenanceEntry();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        _result.vehicleId = _cursor.getInt(_cursorIndexOfVehicleId);
        if (_cursor.isNull(_cursorIndexOfEngineOilLastChanged)) {
          _result.engineOilLastChanged = null;
        } else {
          _result.engineOilLastChanged = _cursor.getString(_cursorIndexOfEngineOilLastChanged);
        }
        if (_cursor.isNull(_cursorIndexOfEngineOilInterval)) {
          _result.engineOilInterval = null;
        } else {
          _result.engineOilInterval = _cursor.getString(_cursorIndexOfEngineOilInterval);
        }
        if (_cursor.isNull(_cursorIndexOfTiresLastChanged)) {
          _result.tiresLastChanged = null;
        } else {
          _result.tiresLastChanged = _cursor.getString(_cursorIndexOfTiresLastChanged);
        }
        if (_cursor.isNull(_cursorIndexOfTiresMileage)) {
          _result.tiresMileage = null;
        } else {
          _result.tiresMileage = _cursor.getString(_cursorIndexOfTiresMileage);
        }
        if (_cursor.isNull(_cursorIndexOfMaintenanceLastService)) {
          _result.maintenanceLastService = null;
        } else {
          _result.maintenanceLastService = _cursor.getString(_cursorIndexOfMaintenanceLastService);
        }
        if (_cursor.isNull(_cursorIndexOfSparkPlugsLastReplaced)) {
          _result.sparkPlugsLastReplaced = null;
        } else {
          _result.sparkPlugsLastReplaced = _cursor.getString(_cursorIndexOfSparkPlugsLastReplaced);
        }
        if (_cursor.isNull(_cursorIndexOfSparkPlugsInterval)) {
          _result.sparkPlugsInterval = null;
        } else {
          _result.sparkPlugsInterval = _cursor.getString(_cursorIndexOfSparkPlugsInterval);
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
