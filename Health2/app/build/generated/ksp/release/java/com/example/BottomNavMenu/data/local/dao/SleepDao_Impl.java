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
import com.example.BottomNavMenu.core.database.converter.HealthDataConverter;
import com.example.BottomNavMenu.core.database.converter.SleepQuality;
import com.example.BottomNavMenu.data.local.entity.SleepEntity;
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
public final class SleepDao_Impl implements SleepDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SleepEntity> __insertionAdapterOfSleepEntity;

  private final DateConverter __dateConverter = new DateConverter();

  private final HealthDataConverter __healthDataConverter = new HealthDataConverter();

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  public SleepDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSleepEntity = new EntityInsertionAdapter<SleepEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `sleeps` (`id`,`date`,`deepSleepMinutes`,`lightSleepMinutes`,`remSleepMinutes`,`awakeMinutes`,`quality`,`recordedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SleepEntity entity) {
        statement.bindLong(1, entity.getId());
        final String _tmp = __dateConverter.fromLocalDate(entity.getDate());
        if (_tmp == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, _tmp);
        }
        statement.bindLong(3, entity.getDeepSleepMinutes());
        statement.bindLong(4, entity.getLightSleepMinutes());
        statement.bindLong(5, entity.getRemSleepMinutes());
        statement.bindLong(6, entity.getAwakeMinutes());
        final String _tmp_1 = __healthDataConverter.fromSleepQuality(entity.getQuality());
        if (_tmp_1 == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp_1);
        }
        statement.bindLong(8, entity.getRecordedAt());
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sleeps WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final SleepEntity item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSleepEntity.insert(item);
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
  public Flow<List<SleepEntity>> observeAll() {
    final String _sql = "SELECT * FROM sleeps ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sleeps"}, new Callable<List<SleepEntity>>() {
      @Override
      @NonNull
      public List<SleepEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfDeepSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "deepSleepMinutes");
          final int _cursorIndexOfLightSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "lightSleepMinutes");
          final int _cursorIndexOfRemSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "remSleepMinutes");
          final int _cursorIndexOfAwakeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "awakeMinutes");
          final int _cursorIndexOfQuality = CursorUtil.getColumnIndexOrThrow(_cursor, "quality");
          final int _cursorIndexOfRecordedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "recordedAt");
          final List<SleepEntity> _result = new ArrayList<SleepEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SleepEntity _item;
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
            final int _tmpDeepSleepMinutes;
            _tmpDeepSleepMinutes = _cursor.getInt(_cursorIndexOfDeepSleepMinutes);
            final int _tmpLightSleepMinutes;
            _tmpLightSleepMinutes = _cursor.getInt(_cursorIndexOfLightSleepMinutes);
            final int _tmpRemSleepMinutes;
            _tmpRemSleepMinutes = _cursor.getInt(_cursorIndexOfRemSleepMinutes);
            final int _tmpAwakeMinutes;
            _tmpAwakeMinutes = _cursor.getInt(_cursorIndexOfAwakeMinutes);
            final SleepQuality _tmpQuality;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfQuality)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfQuality);
            }
            _tmpQuality = __healthDataConverter.toSleepQuality(_tmp_2);
            final long _tmpRecordedAt;
            _tmpRecordedAt = _cursor.getLong(_cursorIndexOfRecordedAt);
            _item = new SleepEntity(_tmpId,_tmpDate,_tmpDeepSleepMinutes,_tmpLightSleepMinutes,_tmpRemSleepMinutes,_tmpAwakeMinutes,_tmpQuality,_tmpRecordedAt);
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
      final Continuation<? super SleepEntity> $completion) {
    final String _sql = "SELECT * FROM sleeps WHERE date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __dateConverter.fromLocalDate(date);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SleepEntity>() {
      @Override
      @Nullable
      public SleepEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfDeepSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "deepSleepMinutes");
          final int _cursorIndexOfLightSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "lightSleepMinutes");
          final int _cursorIndexOfRemSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "remSleepMinutes");
          final int _cursorIndexOfAwakeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "awakeMinutes");
          final int _cursorIndexOfQuality = CursorUtil.getColumnIndexOrThrow(_cursor, "quality");
          final int _cursorIndexOfRecordedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "recordedAt");
          final SleepEntity _result;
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
            final int _tmpDeepSleepMinutes;
            _tmpDeepSleepMinutes = _cursor.getInt(_cursorIndexOfDeepSleepMinutes);
            final int _tmpLightSleepMinutes;
            _tmpLightSleepMinutes = _cursor.getInt(_cursorIndexOfLightSleepMinutes);
            final int _tmpRemSleepMinutes;
            _tmpRemSleepMinutes = _cursor.getInt(_cursorIndexOfRemSleepMinutes);
            final int _tmpAwakeMinutes;
            _tmpAwakeMinutes = _cursor.getInt(_cursorIndexOfAwakeMinutes);
            final SleepQuality _tmpQuality;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfQuality)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfQuality);
            }
            _tmpQuality = __healthDataConverter.toSleepQuality(_tmp_3);
            final long _tmpRecordedAt;
            _tmpRecordedAt = _cursor.getLong(_cursorIndexOfRecordedAt);
            _result = new SleepEntity(_tmpId,_tmpDate,_tmpDeepSleepMinutes,_tmpLightSleepMinutes,_tmpRemSleepMinutes,_tmpAwakeMinutes,_tmpQuality,_tmpRecordedAt);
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
  public Flow<List<SleepEntity>> observeRecent(final int limit) {
    final String _sql = "SELECT * FROM sleeps ORDER BY date DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sleeps"}, new Callable<List<SleepEntity>>() {
      @Override
      @NonNull
      public List<SleepEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfDeepSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "deepSleepMinutes");
          final int _cursorIndexOfLightSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "lightSleepMinutes");
          final int _cursorIndexOfRemSleepMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "remSleepMinutes");
          final int _cursorIndexOfAwakeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "awakeMinutes");
          final int _cursorIndexOfQuality = CursorUtil.getColumnIndexOrThrow(_cursor, "quality");
          final int _cursorIndexOfRecordedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "recordedAt");
          final List<SleepEntity> _result = new ArrayList<SleepEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SleepEntity _item;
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
            final int _tmpDeepSleepMinutes;
            _tmpDeepSleepMinutes = _cursor.getInt(_cursorIndexOfDeepSleepMinutes);
            final int _tmpLightSleepMinutes;
            _tmpLightSleepMinutes = _cursor.getInt(_cursorIndexOfLightSleepMinutes);
            final int _tmpRemSleepMinutes;
            _tmpRemSleepMinutes = _cursor.getInt(_cursorIndexOfRemSleepMinutes);
            final int _tmpAwakeMinutes;
            _tmpAwakeMinutes = _cursor.getInt(_cursorIndexOfAwakeMinutes);
            final SleepQuality _tmpQuality;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfQuality)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfQuality);
            }
            _tmpQuality = __healthDataConverter.toSleepQuality(_tmp_2);
            final long _tmpRecordedAt;
            _tmpRecordedAt = _cursor.getLong(_cursorIndexOfRecordedAt);
            _item = new SleepEntity(_tmpId,_tmpDate,_tmpDeepSleepMinutes,_tmpLightSleepMinutes,_tmpRemSleepMinutes,_tmpAwakeMinutes,_tmpQuality,_tmpRecordedAt);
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
