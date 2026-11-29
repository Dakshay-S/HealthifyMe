package com.example.BottomNavMenu.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.BottomNavMenu.core.database.converter.DateConverter;
import com.example.BottomNavMenu.data.local.entity.CaloriesEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalStateException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.time.LocalDate;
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
public final class CaloriesDao_Impl implements CaloriesDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CaloriesEntity> __insertionAdapterOfCaloriesEntity;

  private final DateConverter __dateConverter = new DateConverter();

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  public CaloriesDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCaloriesEntity = new EntityInsertionAdapter<CaloriesEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `calories` (`id`,`date`,`basalMetabolicRate`,`dailyTarget`,`consumedCalories`,`burnedCalories`,`recordedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CaloriesEntity entity) {
        statement.bindLong(1, entity.getId());
        final String _tmp = __dateConverter.fromLocalDate(entity.getDate());
        if (_tmp == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, _tmp);
        }
        statement.bindDouble(3, entity.getBasalMetabolicRate());
        statement.bindDouble(4, entity.getDailyTarget());
        statement.bindDouble(5, entity.getConsumedCalories());
        statement.bindDouble(6, entity.getBurnedCalories());
        statement.bindLong(7, entity.getRecordedAt());
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM calories WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final CaloriesEntity item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCaloriesEntity.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CaloriesEntity>> observeAll() {
    final String _sql = "SELECT * FROM calories ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"calories"}, new Callable<List<CaloriesEntity>>() {
      @Override
      @NonNull
      public List<CaloriesEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfBasalMetabolicRate = CursorUtil.getColumnIndexOrThrow(_cursor, "basalMetabolicRate");
          final int _cursorIndexOfDailyTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyTarget");
          final int _cursorIndexOfConsumedCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedCalories");
          final int _cursorIndexOfBurnedCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "burnedCalories");
          final int _cursorIndexOfRecordedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "recordedAt");
          final List<CaloriesEntity> _result = new ArrayList<CaloriesEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CaloriesEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final LocalDate _tmpDate;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfDate);
            }
            final LocalDate _tmp_1 = __dateConverter.toLocalDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDate', but it was NULL.");
            } else {
              _tmpDate = _tmp_1;
            }
            final double _tmpBasalMetabolicRate;
            _tmpBasalMetabolicRate = _cursor.getDouble(_cursorIndexOfBasalMetabolicRate);
            final double _tmpDailyTarget;
            _tmpDailyTarget = _cursor.getDouble(_cursorIndexOfDailyTarget);
            final double _tmpConsumedCalories;
            _tmpConsumedCalories = _cursor.getDouble(_cursorIndexOfConsumedCalories);
            final double _tmpBurnedCalories;
            _tmpBurnedCalories = _cursor.getDouble(_cursorIndexOfBurnedCalories);
            final long _tmpRecordedAt;
            _tmpRecordedAt = _cursor.getLong(_cursorIndexOfRecordedAt);
            _item = new CaloriesEntity(_tmpId,_tmpDate,_tmpBasalMetabolicRate,_tmpDailyTarget,_tmpConsumedCalories,_tmpBurnedCalories,_tmpRecordedAt);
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
  public Object getByDate(final LocalDate date,
      final Continuation<? super CaloriesEntity> $completion) {
    final String _sql = "SELECT * FROM calories WHERE date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __dateConverter.fromLocalDate(date);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CaloriesEntity>() {
      @Override
      @Nullable
      public CaloriesEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfBasalMetabolicRate = CursorUtil.getColumnIndexOrThrow(_cursor, "basalMetabolicRate");
          final int _cursorIndexOfDailyTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyTarget");
          final int _cursorIndexOfConsumedCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedCalories");
          final int _cursorIndexOfBurnedCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "burnedCalories");
          final int _cursorIndexOfRecordedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "recordedAt");
          final CaloriesEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final LocalDate _tmpDate;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfDate);
            }
            final LocalDate _tmp_2 = __dateConverter.toLocalDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.time.LocalDate', but it was NULL.");
            } else {
              _tmpDate = _tmp_2;
            }
            final double _tmpBasalMetabolicRate;
            _tmpBasalMetabolicRate = _cursor.getDouble(_cursorIndexOfBasalMetabolicRate);
            final double _tmpDailyTarget;
            _tmpDailyTarget = _cursor.getDouble(_cursorIndexOfDailyTarget);
            final double _tmpConsumedCalories;
            _tmpConsumedCalories = _cursor.getDouble(_cursorIndexOfConsumedCalories);
            final double _tmpBurnedCalories;
            _tmpBurnedCalories = _cursor.getDouble(_cursorIndexOfBurnedCalories);
            final long _tmpRecordedAt;
            _tmpRecordedAt = _cursor.getLong(_cursorIndexOfRecordedAt);
            _result = new CaloriesEntity(_tmpId,_tmpDate,_tmpBasalMetabolicRate,_tmpDailyTarget,_tmpConsumedCalories,_tmpBurnedCalories,_tmpRecordedAt);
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
