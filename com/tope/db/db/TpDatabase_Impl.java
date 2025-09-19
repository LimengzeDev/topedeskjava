package com.tope.db.db;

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
import androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration;
import com.tope.db.dao.AppDao;
import com.tope.db.dao.AppDao_Impl;
import com.tope.db.dao.EntityDao;
import com.tope.db.dao.EntityDao_Impl;
import com.tope.db.dao.SensorsDao;
import com.tope.db.dao.SensorsDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TpDatabase_Impl extends TpDatabase {
   private volatile AppDao _appDao;
   private volatile EntityDao _entityDao;
   private volatile SensorsDao _sensorsDao;

   public void clearAllTables() {
      super.assertNotMainThread();
      SupportSQLiteDatabase var1 = super.getOpenHelper().getWritableDatabase();

      try {
         super.beginTransaction();
         var1.execSQL("DELETE FROM `entity`");
         var1.execSQL("DELETE FROM `sensors_db`");
         var1.execSQL("DELETE FROM `applicationentity`");
         super.setTransactionSuccessful();
      } finally {
         super.endTransaction();
         var1.query("PRAGMA wal_checkpoint(FULL)").close();
         if (!var1.inTransaction()) {
            var1.execSQL("VACUUM");
         }

      }

   }

   protected InvalidationTracker createInvalidationTracker() {
      return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"entity", "sensors_db", "applicationentity"});
   }

   protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration var1) {
      RoomOpenHelper var2 = new RoomOpenHelper(var1, new RoomOpenHelper.Delegate(this, 2) {
         final TpDatabase_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void createAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("CREATE TABLE IF NOT EXISTS `entity` (`address` TEXT, `tel` TEXT, `country` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `sensors_db` (`networkType` TEXT, `app_id` TEXT, `app_name` TEXT, `app_version` TEXT, `device_id` TEXT, `isfirstday` TEXT, `lib` TEXT, `lib_method` TEXT, `lib_version` TEXT, `manufacturer` TEXT, `model` TEXT, `os` TEXT, `os_version` TEXT, `screen_height` TEXT, `screen_width` TEXT, `timezone_offset` TEXT, `wifi` TEXT, `userId` TEXT, `longitude` TEXT, `latitude` TEXT, `time` TEXT, `age` TEXT, `student_type` TEXT, `pad_type` TEXT, `json` TEXT, `code` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `applicationentity` (`controlStatus` INTEGER NOT NULL, `silentControl` INTEGER NOT NULL, `nableStatus` INTEGER NOT NULL, `channel` INTEGER NOT NULL, `edition` TEXT, `createUserName` TEXT, `updateTime` TEXT, `source` INTEGER NOT NULL, `applyProperty` INTEGER NOT NULL, `whitelist` INTEGER NOT NULL, `forcedInstallation` INTEGER NOT NULL, `adapterType` INTEGER NOT NULL, `connectInternet` INTEGER NOT NULL, `trustworthiness` INTEGER NOT NULL, `downloadLink` TEXT, `createTime` TEXT, `applicationRegulateID` INTEGER NOT NULL, `versionCode` TEXT, `versionName` TEXT, `appName` TEXT, `forceUpdateVersion` INTEGER NOT NULL, `clientPlatformFlag` INTEGER NOT NULL, `appIconLink` TEXT, `releaseChannel` TEXT, `versionLevel` TEXT, `remarks` TEXT, `netAddress` TEXT, `checkCode` TEXT, `appSize` TEXT, `launcherName` TEXT, `screenType` TEXT, `locPath` TEXT, `id` INTEGER NOT NULL, `packageName` TEXT NOT NULL, `isValid` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            var1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            var1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3d7803c6d250b0469327fb46c1fcdde1')");
         }

         public void dropAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("DROP TABLE IF EXISTS `entity`");
            var1.execSQL("DROP TABLE IF EXISTS `sensors_db`");
            var1.execSQL("DROP TABLE IF EXISTS `applicationentity`");
            if (this.this$0.mCallbacks != null) {
               int var2 = 0;

               for(int var3 = this.this$0.mCallbacks.size(); var2 < var3; ++var2) {
                  ((RoomDatabase.Callback)this.this$0.mCallbacks.get(var2)).onDestructiveMigration(var1);
               }
            }

         }

         protected void onCreate(SupportSQLiteDatabase var1) {
            if (this.this$0.mCallbacks != null) {
               int var2 = 0;

               for(int var3 = this.this$0.mCallbacks.size(); var2 < var3; ++var2) {
                  ((RoomDatabase.Callback)this.this$0.mCallbacks.get(var2)).onCreate(var1);
               }
            }

         }

         public void onOpen(SupportSQLiteDatabase var1) {
            this.this$0.mDatabase = var1;
            this.this$0.internalInitInvalidationTracker(var1);
            if (this.this$0.mCallbacks != null) {
               int var2 = 0;

               for(int var3 = this.this$0.mCallbacks.size(); var2 < var3; ++var2) {
                  ((RoomDatabase.Callback)this.this$0.mCallbacks.get(var2)).onOpen(var1);
               }
            }

         }

         public void onPostMigrate(SupportSQLiteDatabase var1) {
         }

         public void onPreMigrate(SupportSQLiteDatabase var1) {
            DBUtil.dropFtsSyncTriggers(var1);
         }

         protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase var1) {
            HashMap var2 = new HashMap(5);
            var2.put("address", new TableInfo.Column("address", "TEXT", false, 0, (String)null, 1));
            var2.put("tel", new TableInfo.Column("tel", "TEXT", false, 0, (String)null, 1));
            var2.put("country", new TableInfo.Column("country", "TEXT", false, 0, (String)null, 1));
            var2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String)null, 1));
            var2.put("name", new TableInfo.Column("name", "TEXT", true, 0, (String)null, 1));
            TableInfo var6 = new TableInfo("entity", var2, new HashSet(0), new HashSet(0));
            TableInfo var3 = TableInfo.read(var1, "entity");
            StringBuilder var5;
            if (!var6.equals(var3)) {
               var5 = new StringBuilder();
               var5.append("entity(com.tope.db.tables.Entity).\n Expected:\n");
               var5.append(var6);
               var5.append("\n Found:\n");
               var5.append(var3);
               return new RoomOpenHelper.ValidationResult(false, var5.toString());
            } else {
               var2 = new HashMap(27);
               var2.put("networkType", new TableInfo.Column("networkType", "TEXT", false, 0, (String)null, 1));
               var2.put("app_id", new TableInfo.Column("app_id", "TEXT", false, 0, (String)null, 1));
               var2.put("app_name", new TableInfo.Column("app_name", "TEXT", false, 0, (String)null, 1));
               var2.put("app_version", new TableInfo.Column("app_version", "TEXT", false, 0, (String)null, 1));
               var2.put("device_id", new TableInfo.Column("device_id", "TEXT", false, 0, (String)null, 1));
               var2.put("isfirstday", new TableInfo.Column("isfirstday", "TEXT", false, 0, (String)null, 1));
               var2.put("lib", new TableInfo.Column("lib", "TEXT", false, 0, (String)null, 1));
               var2.put("lib_method", new TableInfo.Column("lib_method", "TEXT", false, 0, (String)null, 1));
               var2.put("lib_version", new TableInfo.Column("lib_version", "TEXT", false, 0, (String)null, 1));
               var2.put("manufacturer", new TableInfo.Column("manufacturer", "TEXT", false, 0, (String)null, 1));
               var2.put("model", new TableInfo.Column("model", "TEXT", false, 0, (String)null, 1));
               var2.put("os", new TableInfo.Column("os", "TEXT", false, 0, (String)null, 1));
               var2.put("os_version", new TableInfo.Column("os_version", "TEXT", false, 0, (String)null, 1));
               var2.put("screen_height", new TableInfo.Column("screen_height", "TEXT", false, 0, (String)null, 1));
               var2.put("screen_width", new TableInfo.Column("screen_width", "TEXT", false, 0, (String)null, 1));
               var2.put("timezone_offset", new TableInfo.Column("timezone_offset", "TEXT", false, 0, (String)null, 1));
               var2.put("wifi", new TableInfo.Column("wifi", "TEXT", false, 0, (String)null, 1));
               var2.put("userId", new TableInfo.Column("userId", "TEXT", false, 0, (String)null, 1));
               var2.put("longitude", new TableInfo.Column("longitude", "TEXT", false, 0, (String)null, 1));
               var2.put("latitude", new TableInfo.Column("latitude", "TEXT", false, 0, (String)null, 1));
               var2.put("time", new TableInfo.Column("time", "TEXT", false, 0, (String)null, 1));
               var2.put("age", new TableInfo.Column("age", "TEXT", false, 0, (String)null, 1));
               var2.put("student_type", new TableInfo.Column("student_type", "TEXT", false, 0, (String)null, 1));
               var2.put("pad_type", new TableInfo.Column("pad_type", "TEXT", false, 0, (String)null, 1));
               var2.put("json", new TableInfo.Column("json", "TEXT", false, 0, (String)null, 1));
               var2.put("code", new TableInfo.Column("code", "TEXT", false, 0, (String)null, 1));
               var2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String)null, 1));
               var6 = new TableInfo("sensors_db", var2, new HashSet(0), new HashSet(0));
               var3 = TableInfo.read(var1, "sensors_db");
               if (!var6.equals(var3)) {
                  var5 = new StringBuilder();
                  var5.append("sensors_db(com.tope.db.tables.TableSensorsEntity).\n Expected:\n");
                  var5.append(var6);
                  var5.append("\n Found:\n");
                  var5.append(var3);
                  return new RoomOpenHelper.ValidationResult(false, var5.toString());
               } else {
                  var2 = new HashMap(35);
                  var2.put("controlStatus", new TableInfo.Column("controlStatus", "INTEGER", true, 0, (String)null, 1));
                  var2.put("silentControl", new TableInfo.Column("silentControl", "INTEGER", true, 0, (String)null, 1));
                  var2.put("nableStatus", new TableInfo.Column("nableStatus", "INTEGER", true, 0, (String)null, 1));
                  var2.put("channel", new TableInfo.Column("channel", "INTEGER", true, 0, (String)null, 1));
                  var2.put("edition", new TableInfo.Column("edition", "TEXT", false, 0, (String)null, 1));
                  var2.put("createUserName", new TableInfo.Column("createUserName", "TEXT", false, 0, (String)null, 1));
                  var2.put("updateTime", new TableInfo.Column("updateTime", "TEXT", false, 0, (String)null, 1));
                  var2.put("source", new TableInfo.Column("source", "INTEGER", true, 0, (String)null, 1));
                  var2.put("applyProperty", new TableInfo.Column("applyProperty", "INTEGER", true, 0, (String)null, 1));
                  var2.put("whitelist", new TableInfo.Column("whitelist", "INTEGER", true, 0, (String)null, 1));
                  var2.put("forcedInstallation", new TableInfo.Column("forcedInstallation", "INTEGER", true, 0, (String)null, 1));
                  var2.put("adapterType", new TableInfo.Column("adapterType", "INTEGER", true, 0, (String)null, 1));
                  var2.put("connectInternet", new TableInfo.Column("connectInternet", "INTEGER", true, 0, (String)null, 1));
                  var2.put("trustworthiness", new TableInfo.Column("trustworthiness", "INTEGER", true, 0, (String)null, 1));
                  var2.put("downloadLink", new TableInfo.Column("downloadLink", "TEXT", false, 0, (String)null, 1));
                  var2.put("createTime", new TableInfo.Column("createTime", "TEXT", false, 0, (String)null, 1));
                  var2.put("applicationRegulateID", new TableInfo.Column("applicationRegulateID", "INTEGER", true, 0, (String)null, 1));
                  var2.put("versionCode", new TableInfo.Column("versionCode", "TEXT", false, 0, (String)null, 1));
                  var2.put("versionName", new TableInfo.Column("versionName", "TEXT", false, 0, (String)null, 1));
                  var2.put("appName", new TableInfo.Column("appName", "TEXT", false, 0, (String)null, 1));
                  var2.put("forceUpdateVersion", new TableInfo.Column("forceUpdateVersion", "INTEGER", true, 0, (String)null, 1));
                  var2.put("clientPlatformFlag", new TableInfo.Column("clientPlatformFlag", "INTEGER", true, 0, (String)null, 1));
                  var2.put("appIconLink", new TableInfo.Column("appIconLink", "TEXT", false, 0, (String)null, 1));
                  var2.put("releaseChannel", new TableInfo.Column("releaseChannel", "TEXT", false, 0, (String)null, 1));
                  var2.put("versionLevel", new TableInfo.Column("versionLevel", "TEXT", false, 0, (String)null, 1));
                  var2.put("remarks", new TableInfo.Column("remarks", "TEXT", false, 0, (String)null, 1));
                  var2.put("netAddress", new TableInfo.Column("netAddress", "TEXT", false, 0, (String)null, 1));
                  var2.put("checkCode", new TableInfo.Column("checkCode", "TEXT", false, 0, (String)null, 1));
                  var2.put("appSize", new TableInfo.Column("appSize", "TEXT", false, 0, (String)null, 1));
                  var2.put("launcherName", new TableInfo.Column("launcherName", "TEXT", false, 0, (String)null, 1));
                  var2.put("screenType", new TableInfo.Column("screenType", "TEXT", false, 0, (String)null, 1));
                  var2.put("locPath", new TableInfo.Column("locPath", "TEXT", false, 0, (String)null, 1));
                  var2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String)null, 1));
                  var2.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 0, (String)null, 1));
                  var2.put("isValid", new TableInfo.Column("isValid", "INTEGER", true, 0, (String)null, 1));
                  var6 = new TableInfo("applicationentity", var2, new HashSet(0), new HashSet(0));
                  TableInfo var4 = TableInfo.read(var1, "applicationentity");
                  if (!var6.equals(var4)) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("applicationentity(com.tope.db.tables.ApplicationEntity).\n Expected:\n");
                     var7.append(var6);
                     var7.append("\n Found:\n");
                     var7.append(var4);
                     return new RoomOpenHelper.ValidationResult(false, var7.toString());
                  } else {
                     return new RoomOpenHelper.ValidationResult(true, (String)null);
                  }
               }
            }
         }
      }, "3d7803c6d250b0469327fb46c1fcdde1", "fde496da2fdf0afae9c7f3fb285e8350");
      SupportSQLiteOpenHelper.Configuration var3 = Configuration.builder(var1.context).name(var1.name).callback(var2).build();
      return var1.sqliteOpenHelperFactory.create(var3);
   }

   public EntityDao entity() {
      if (this._entityDao != null) {
         return this._entityDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._entityDao == null) {
                  EntityDao_Impl var1 = new EntityDao_Impl(this);
                  this._entityDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               EntityDao var15 = this._entityDao;
               return var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label133;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> var1) {
      return Arrays.asList(new TpDatabase_AutoMigration_1_2_Impl());
   }

   public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
      return new HashSet();
   }

   protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
      HashMap var1 = new HashMap();
      var1.put(EntityDao.class, EntityDao_Impl.getRequiredConverters());
      var1.put(SensorsDao.class, SensorsDao_Impl.getRequiredConverters());
      var1.put(AppDao.class, AppDao_Impl.getRequiredConverters());
      return var1;
   }

   public AppDao tableApp() {
      if (this._appDao != null) {
         return this._appDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._appDao == null) {
                  AppDao_Impl var1 = new AppDao_Impl(this);
                  this._appDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               AppDao var15 = this._appDao;
               return var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label133;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public SensorsDao tableSensors() {
      if (this._sensorsDao != null) {
         return this._sensorsDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._sensorsDao == null) {
                  SensorsDao_Impl var1 = new SensorsDao_Impl(this);
                  this._sensorsDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               SensorsDao var15 = this._sensorsDao;
               return var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label133;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
