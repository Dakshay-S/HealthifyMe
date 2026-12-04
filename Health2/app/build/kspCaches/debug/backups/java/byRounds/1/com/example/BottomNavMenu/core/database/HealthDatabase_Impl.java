package com.example.BottomNavMenu.core.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.BottomNavMenu.data.local.dao.CaloriesDao;
import com.example.BottomNavMenu.data.local.dao.CaloriesDao_Impl;
import com.example.BottomNavMenu.data.local.dao.SleepDao;
import com.example.BottomNavMenu.data.local.dao.SleepDao_Impl;
import com.example.BottomNavMenu.data.local.dao.StepsDao;
import com.example.BottomNavMenu.data.local.dao.StepsDao_Impl;
import com.example.BottomNavMenu.data.local.dao.UserDao;
import com.example.BottomNavMenu.data.local.dao.UserDao_Impl;
import com.example.BottomNavMenu.data.local.dao.WeightDao;
import com.example.BottomNavMenu.data.local.dao.WeightDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class HealthDatabase_Impl extends HealthDatabase {
  private volatile UserDao _userDao;

  private volatile StepsDao _stepsDao;

  private volatile WeightDao _weightDao;

  private volatile CaloriesDao _caloriesDao;

  private volatile SleepDao _sleepDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` TEXT NOT NULL, `displayName` TEXT NOT NULL, `email` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `steps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `stepsCount` INTEGER NOT NULL, `dailyGoal` INTEGER NOT NULL, `recordedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_steps_date` ON `steps` (`date`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `weights` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `weightKg` REAL NOT NULL, `measuredAt` INTEGER NOT NULL, `note` TEXT)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_weights_measuredAt` ON `weights` (`measuredAt`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `calories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `basalMetabolicRate` REAL NOT NULL, `dailyTarget` REAL NOT NULL, `consumedCalories` REAL NOT NULL, `burnedCalories` REAL NOT NULL, `recordedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_calories_date` ON `calories` (`date`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `sleeps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `deepSleepMinutes` INTEGER NOT NULL, `lightSleepMinutes` INTEGER NOT NULL, `remSleepMinutes` INTEGER NOT NULL, `awakeMinutes` INTEGER NOT NULL, `quality` TEXT, `recordedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_sleeps_date` ON `sleeps` (`date`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f785968ba5593eaba8e39546aea2551a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `steps`");
        db.execSQL("DROP TABLE IF EXISTS `weights`");
        db.execSQL("DROP TABLE IF EXISTS `calories`");
        db.execSQL("DROP TABLE IF EXISTS `sleeps`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(5);
        _columnsUsers.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.example.BottomNavMenu.data.local.entity.UserEntity).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsSteps = new HashMap<String, TableInfo.Column>(5);
        _columnsSteps.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSteps.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSteps.put("stepsCount", new TableInfo.Column("stepsCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSteps.put("dailyGoal", new TableInfo.Column("dailyGoal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSteps.put("recordedAt", new TableInfo.Column("recordedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSteps = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSteps = new HashSet<TableInfo.Index>(1);
        _indicesSteps.add(new TableInfo.Index("index_steps_date", true, Arrays.asList("date"), Arrays.asList("ASC")));
        final TableInfo _infoSteps = new TableInfo("steps", _columnsSteps, _foreignKeysSteps, _indicesSteps);
        final TableInfo _existingSteps = TableInfo.read(db, "steps");
        if (!_infoSteps.equals(_existingSteps)) {
          return new RoomOpenHelper.ValidationResult(false, "steps(com.example.BottomNavMenu.data.local.entity.StepsEntity).\n"
                  + " Expected:\n" + _infoSteps + "\n"
                  + " Found:\n" + _existingSteps);
        }
        final HashMap<String, TableInfo.Column> _columnsWeights = new HashMap<String, TableInfo.Column>(4);
        _columnsWeights.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeights.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeights.put("measuredAt", new TableInfo.Column("measuredAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeights.put("note", new TableInfo.Column("note", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWeights = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWeights = new HashSet<TableInfo.Index>(1);
        _indicesWeights.add(new TableInfo.Index("index_weights_measuredAt", false, Arrays.asList("measuredAt"), Arrays.asList("ASC")));
        final TableInfo _infoWeights = new TableInfo("weights", _columnsWeights, _foreignKeysWeights, _indicesWeights);
        final TableInfo _existingWeights = TableInfo.read(db, "weights");
        if (!_infoWeights.equals(_existingWeights)) {
          return new RoomOpenHelper.ValidationResult(false, "weights(com.example.BottomNavMenu.data.local.entity.WeightEntity).\n"
                  + " Expected:\n" + _infoWeights + "\n"
                  + " Found:\n" + _existingWeights);
        }
        final HashMap<String, TableInfo.Column> _columnsCalories = new HashMap<String, TableInfo.Column>(7);
        _columnsCalories.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("basalMetabolicRate", new TableInfo.Column("basalMetabolicRate", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("dailyTarget", new TableInfo.Column("dailyTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("consumedCalories", new TableInfo.Column("consumedCalories", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("burnedCalories", new TableInfo.Column("burnedCalories", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalories.put("recordedAt", new TableInfo.Column("recordedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCalories = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCalories = new HashSet<TableInfo.Index>(1);
        _indicesCalories.add(new TableInfo.Index("index_calories_date", true, Arrays.asList("date"), Arrays.asList("ASC")));
        final TableInfo _infoCalories = new TableInfo("calories", _columnsCalories, _foreignKeysCalories, _indicesCalories);
        final TableInfo _existingCalories = TableInfo.read(db, "calories");
        if (!_infoCalories.equals(_existingCalories)) {
          return new RoomOpenHelper.ValidationResult(false, "calories(com.example.BottomNavMenu.data.local.entity.CaloriesEntity).\n"
                  + " Expected:\n" + _infoCalories + "\n"
                  + " Found:\n" + _existingCalories);
        }
        final HashMap<String, TableInfo.Column> _columnsSleeps = new HashMap<String, TableInfo.Column>(8);
        _columnsSleeps.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("deepSleepMinutes", new TableInfo.Column("deepSleepMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("lightSleepMinutes", new TableInfo.Column("lightSleepMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("remSleepMinutes", new TableInfo.Column("remSleepMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("awakeMinutes", new TableInfo.Column("awakeMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("quality", new TableInfo.Column("quality", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSleeps.put("recordedAt", new TableInfo.Column("recordedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSleeps = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSleeps = new HashSet<TableInfo.Index>(1);
        _indicesSleeps.add(new TableInfo.Index("index_sleeps_date", true, Arrays.asList("date"), Arrays.asList("ASC")));
        final TableInfo _infoSleeps = new TableInfo("sleeps", _columnsSleeps, _foreignKeysSleeps, _indicesSleeps);
        final TableInfo _existingSleeps = TableInfo.read(db, "sleeps");
        if (!_infoSleeps.equals(_existingSleeps)) {
          return new RoomOpenHelper.ValidationResult(false, "sleeps(com.example.BottomNavMenu.data.local.entity.SleepEntity).\n"
                  + " Expected:\n" + _infoSleeps + "\n"
                  + " Found:\n" + _existingSleeps);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f785968ba5593eaba8e39546aea2551a", "1f95dc61f165f916f3c9b8811aa02828");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","steps","weights","calories","sleeps");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `steps`");
      _db.execSQL("DELETE FROM `weights`");
      _db.execSQL("DELETE FROM `calories`");
      _db.execSQL("DELETE FROM `sleeps`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(StepsDao.class, StepsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WeightDao.class, WeightDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CaloriesDao.class, CaloriesDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SleepDao.class, SleepDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public StepsDao stepsDao() {
    if (_stepsDao != null) {
      return _stepsDao;
    } else {
      synchronized(this) {
        if(_stepsDao == null) {
          _stepsDao = new StepsDao_Impl(this);
        }
        return _stepsDao;
      }
    }
  }

  @Override
  public WeightDao weightDao() {
    if (_weightDao != null) {
      return _weightDao;
    } else {
      synchronized(this) {
        if(_weightDao == null) {
          _weightDao = new WeightDao_Impl(this);
        }
        return _weightDao;
      }
    }
  }

  @Override
  public CaloriesDao caloriesDao() {
    if (_caloriesDao != null) {
      return _caloriesDao;
    } else {
      synchronized(this) {
        if(_caloriesDao == null) {
          _caloriesDao = new CaloriesDao_Impl(this);
        }
        return _caloriesDao;
      }
    }
  }

  @Override
  public SleepDao sleepDao() {
    if (_sleepDao != null) {
      return _sleepDao;
    } else {
      synchronized(this) {
        if(_sleepDao == null) {
          _sleepDao = new SleepDao_Impl(this);
        }
        return _sleepDao;
      }
    }
  }
}
