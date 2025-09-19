package com.tpln.msgpush.db;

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
import com.tpln.msgpush.dao.MsgDisturbDao;
import com.tpln.msgpush.dao.MsgDisturbDao_Impl;
import com.tpln.msgpush.dao.MsgPushItemDao;
import com.tpln.msgpush.dao.MsgPushItemDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MsgPushDatabase_Impl extends MsgPushDatabase {
   private volatile MsgDisturbDao _msgDisturbDao;
   private volatile MsgPushItemDao _msgPushItemDao;

   public void clearAllTables() {
      super.assertNotMainThread();
      SupportSQLiteDatabase var2 = super.getOpenHelper().getWritableDatabase();

      try {
         super.beginTransaction();
         var2.execSQL("DELETE FROM `msg_push_items`");
         var2.execSQL("DELETE FROM `msg_disturb_times`");
         var2.execSQL("DELETE FROM `msg_disturb_users`");
         super.setTransactionSuccessful();
      } finally {
         super.endTransaction();
         var2.query("PRAGMA wal_checkpoint(FULL)").close();
         if (!var2.inTransaction()) {
            var2.execSQL("VACUUM");
         }

      }

   }

   protected InvalidationTracker createInvalidationTracker() {
      return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"msg_push_items", "msg_disturb_times", "msg_disturb_users"});
   }

   protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration var1) {
      RoomOpenHelper var2 = new RoomOpenHelper(var1, new RoomOpenHelper.Delegate(this, 1) {
         final MsgPushDatabase_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void createAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("CREATE TABLE IF NOT EXISTS `msg_push_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sourceAppId` TEXT, `destAppId` TEXT, `msgType` INTEGER NOT NULL, `msgInnerStatus` INTEGER NOT NULL, `openPackage` TEXT, `createTime` INTEGER NOT NULL, `msgContent` TEXT, `sourceUserId` TEXT, `sourceUserName` TEXT, `sourceUserAvatar` TEXT, `targetUserId` TEXT, `targetUserName` TEXT, `targetUserAvatar` TEXT, `gameName` TEXT, `gameLevel` TEXT, `gameId` TEXT, `gameType` TEXT, `gameTypeName` TEXT, `gameCompleteTime` TEXT, `gameRoomId` TEXT, `promiseTime` INTEGER, `teamType` TEXT, `cluster` TEXT, `messageSource` INTEGER, `messageDest` INTEGER)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `msg_disturb_times` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `repeatDays` TEXT NOT NULL, `repeatDaysStr` TEXT NOT NULL, `isEnabled` INTEGER NOT NULL, `isCommon` INTEGER NOT NULL)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `msg_disturb_users` (`userId` TEXT NOT NULL, PRIMARY KEY(`userId`))");
            var1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            var1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a8abc4589abbf6d1ba8043b7a40bbd70')");
         }

         public void dropAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("DROP TABLE IF EXISTS `msg_push_items`");
            var1.execSQL("DROP TABLE IF EXISTS `msg_disturb_times`");
            var1.execSQL("DROP TABLE IF EXISTS `msg_disturb_users`");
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
            HashMap var2 = new HashMap(26);
            var2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String)null, 1));
            var2.put("sourceAppId", new TableInfo.Column("sourceAppId", "TEXT", false, 0, (String)null, 1));
            var2.put("destAppId", new TableInfo.Column("destAppId", "TEXT", false, 0, (String)null, 1));
            var2.put("msgType", new TableInfo.Column("msgType", "INTEGER", true, 0, (String)null, 1));
            var2.put("msgInnerStatus", new TableInfo.Column("msgInnerStatus", "INTEGER", true, 0, (String)null, 1));
            var2.put("openPackage", new TableInfo.Column("openPackage", "TEXT", false, 0, (String)null, 1));
            var2.put("createTime", new TableInfo.Column("createTime", "INTEGER", true, 0, (String)null, 1));
            var2.put("msgContent", new TableInfo.Column("msgContent", "TEXT", false, 0, (String)null, 1));
            var2.put("sourceUserId", new TableInfo.Column("sourceUserId", "TEXT", false, 0, (String)null, 1));
            var2.put("sourceUserName", new TableInfo.Column("sourceUserName", "TEXT", false, 0, (String)null, 1));
            var2.put("sourceUserAvatar", new TableInfo.Column("sourceUserAvatar", "TEXT", false, 0, (String)null, 1));
            var2.put("targetUserId", new TableInfo.Column("targetUserId", "TEXT", false, 0, (String)null, 1));
            var2.put("targetUserName", new TableInfo.Column("targetUserName", "TEXT", false, 0, (String)null, 1));
            var2.put("targetUserAvatar", new TableInfo.Column("targetUserAvatar", "TEXT", false, 0, (String)null, 1));
            var2.put("gameName", new TableInfo.Column("gameName", "TEXT", false, 0, (String)null, 1));
            var2.put("gameLevel", new TableInfo.Column("gameLevel", "TEXT", false, 0, (String)null, 1));
            var2.put("gameId", new TableInfo.Column("gameId", "TEXT", false, 0, (String)null, 1));
            var2.put("gameType", new TableInfo.Column("gameType", "TEXT", false, 0, (String)null, 1));
            var2.put("gameTypeName", new TableInfo.Column("gameTypeName", "TEXT", false, 0, (String)null, 1));
            var2.put("gameCompleteTime", new TableInfo.Column("gameCompleteTime", "TEXT", false, 0, (String)null, 1));
            var2.put("gameRoomId", new TableInfo.Column("gameRoomId", "TEXT", false, 0, (String)null, 1));
            var2.put("promiseTime", new TableInfo.Column("promiseTime", "INTEGER", false, 0, (String)null, 1));
            var2.put("teamType", new TableInfo.Column("teamType", "TEXT", false, 0, (String)null, 1));
            var2.put("cluster", new TableInfo.Column("cluster", "TEXT", false, 0, (String)null, 1));
            var2.put("messageSource", new TableInfo.Column("messageSource", "INTEGER", false, 0, (String)null, 1));
            var2.put("messageDest", new TableInfo.Column("messageDest", "INTEGER", false, 0, (String)null, 1));
            TableInfo var6 = new TableInfo("msg_push_items", var2, new HashSet(0), new HashSet(0));
            TableInfo var3 = TableInfo.read(var1, "msg_push_items");
            StringBuilder var5;
            if (!var6.equals(var3)) {
               var5 = new StringBuilder();
               var5.append("msg_push_items(com.tpln.msgpush.entity.MsgPushItemEntity).\n Expected:\n");
               var5.append(var6);
               var5.append("\n Found:\n");
               var5.append(var3);
               return new RoomOpenHelper.ValidationResult(false, var5.toString());
            } else {
               var2 = new HashMap(7);
               var2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String)null, 1));
               var2.put("startTime", new TableInfo.Column("startTime", "INTEGER", true, 0, (String)null, 1));
               var2.put("endTime", new TableInfo.Column("endTime", "INTEGER", true, 0, (String)null, 1));
               var2.put("repeatDays", new TableInfo.Column("repeatDays", "TEXT", true, 0, (String)null, 1));
               var2.put("repeatDaysStr", new TableInfo.Column("repeatDaysStr", "TEXT", true, 0, (String)null, 1));
               var2.put("isEnabled", new TableInfo.Column("isEnabled", "INTEGER", true, 0, (String)null, 1));
               var2.put("isCommon", new TableInfo.Column("isCommon", "INTEGER", true, 0, (String)null, 1));
               var3 = new TableInfo("msg_disturb_times", var2, new HashSet(0), new HashSet(0));
               var6 = TableInfo.read(var1, "msg_disturb_times");
               if (!var3.equals(var6)) {
                  var5 = new StringBuilder();
                  var5.append("msg_disturb_times(com.tpln.msgpush.entity.DisturbTimeEntity).\n Expected:\n");
                  var5.append(var3);
                  var5.append("\n Found:\n");
                  var5.append(var6);
                  return new RoomOpenHelper.ValidationResult(false, var5.toString());
               } else {
                  var2 = new HashMap(1);
                  var2.put("userId", new TableInfo.Column("userId", "TEXT", true, 1, (String)null, 1));
                  var6 = new TableInfo("msg_disturb_users", var2, new HashSet(0), new HashSet(0));
                  TableInfo var4 = TableInfo.read(var1, "msg_disturb_users");
                  if (!var6.equals(var4)) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("msg_disturb_users(com.tpln.msgpush.entity.DisturbUserEntity).\n Expected:\n");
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
      }, "a8abc4589abbf6d1ba8043b7a40bbd70", "bddbac6db1d394f394c27fe1e7e6cc74");
      SupportSQLiteOpenHelper.Configuration var3 = Configuration.builder(var1.context).name(var1.name).callback(var2).build();
      return var1.sqliteOpenHelperFactory.create(var3);
   }

   public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> var1) {
      return Arrays.asList();
   }

   public MsgDisturbDao getDisturbDao() {
      if (this._msgDisturbDao != null) {
         return this._msgDisturbDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._msgDisturbDao == null) {
                  MsgDisturbDao_Impl var1 = new MsgDisturbDao_Impl(this);
                  this._msgDisturbDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               MsgDisturbDao var15 = this._msgDisturbDao;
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

   public MsgPushItemDao getMsgPushItemDao() {
      if (this._msgPushItemDao != null) {
         return this._msgPushItemDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._msgPushItemDao == null) {
                  MsgPushItemDao_Impl var1 = new MsgPushItemDao_Impl(this);
                  this._msgPushItemDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               MsgPushItemDao var15 = this._msgPushItemDao;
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

   public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
      return new HashSet();
   }

   protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
      HashMap var1 = new HashMap();
      var1.put(MsgPushItemDao.class, MsgPushItemDao_Impl.getRequiredConverters());
      var1.put(MsgDisturbDao.class, MsgDisturbDao_Impl.getRequiredConverters());
      return var1;
   }
}
