package androidx.work.impl;

import android.os.Build.VERSION;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.DependencyDao_Impl;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.PreferenceDao_Impl;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.SystemIdInfoDao_Impl;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkNameDao_Impl;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkProgressDao_Impl;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkSpecDao_Impl;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.model.WorkTagDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public final class WorkDatabase_Impl extends WorkDatabase {
   private volatile DependencyDao _dependencyDao;
   private volatile PreferenceDao _preferenceDao;
   private volatile SystemIdInfoDao _systemIdInfoDao;
   private volatile WorkNameDao _workNameDao;
   private volatile WorkProgressDao _workProgressDao;
   private volatile WorkSpecDao _workSpecDao;
   private volatile WorkTagDao _workTagDao;

   public void clearAllTables() {
      super.assertNotMainThread();
      SupportSQLiteDatabase var3 = super.getOpenHelper().getWritableDatabase();
      boolean var1;
      if (VERSION.SDK_INT >= 21) {
         var1 = true;
      } else {
         var1 = false;
      }

      label279: {
         Throwable var10000;
         label280: {
            boolean var10001;
            if (!var1) {
               try {
                  var3.execSQL("PRAGMA foreign_keys = FALSE");
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label280;
               }
            }

            try {
               super.beginTransaction();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label280;
            }

            if (var1) {
               try {
                  var3.execSQL("PRAGMA defer_foreign_keys = TRUE");
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label280;
               }
            }

            label263:
            try {
               var3.execSQL("DELETE FROM `Dependency`");
               var3.execSQL("DELETE FROM `WorkSpec`");
               var3.execSQL("DELETE FROM `WorkTag`");
               var3.execSQL("DELETE FROM `SystemIdInfo`");
               var3.execSQL("DELETE FROM `WorkName`");
               var3.execSQL("DELETE FROM `WorkProgress`");
               var3.execSQL("DELETE FROM `Preference`");
               super.setTransactionSuccessful();
               break label279;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label263;
            }
         }

         Throwable var2 = var10000;
         super.endTransaction();
         if (!var1) {
            var3.execSQL("PRAGMA foreign_keys = TRUE");
         }

         var3.query("PRAGMA wal_checkpoint(FULL)").close();
         if (!var3.inTransaction()) {
            var3.execSQL("VACUUM");
         }

         throw var2;
      }

      super.endTransaction();
      if (!var1) {
         var3.execSQL("PRAGMA foreign_keys = TRUE");
      }

      var3.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!var3.inTransaction()) {
         var3.execSQL("VACUUM");
      }

   }

   protected InvalidationTracker createInvalidationTracker() {
      return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference"});
   }

   protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration var1) {
      RoomOpenHelper var2 = new RoomOpenHelper(var1, new RoomOpenHelper.Delegate(this, 11) {
         final WorkDatabase_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void createAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            var1.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            var1.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            var1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            var1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cf029002fffdcadf079e8d0a1c9a70ac')");
         }

         public void dropAllTables(SupportSQLiteDatabase var1) {
            var1.execSQL("DROP TABLE IF EXISTS `Dependency`");
            var1.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            var1.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            var1.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            var1.execSQL("DROP TABLE IF EXISTS `WorkName`");
            var1.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            var1.execSQL("DROP TABLE IF EXISTS `Preference`");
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
            var1.execSQL("PRAGMA foreign_keys = ON");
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
            HashMap var3 = new HashMap(2);
            var3.put("work_spec_id", new TableInfo.Column("work_spec_id", "TEXT", true, 1, (String)null, 1));
            var3.put("prerequisite_id", new TableInfo.Column("prerequisite_id", "TEXT", true, 2, (String)null, 1));
            HashSet var2 = new HashSet(2);
            var2.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            var2.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet var4 = new HashSet(2);
            var4.add(new TableInfo.Index("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            var4.add(new TableInfo.Index("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            TableInfo var7 = new TableInfo("Dependency", var3, var2, var4);
            TableInfo var9 = TableInfo.read(var1, "Dependency");
            StringBuilder var6;
            if (!var7.equals(var9)) {
               var6 = new StringBuilder();
               var6.append("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n");
               var6.append(var7);
               var6.append("\n Found:\n");
               var6.append(var9);
               return new RoomOpenHelper.ValidationResult(false, var6.toString());
            } else {
               HashMap var8 = new HashMap(24);
               var8.put("id", new TableInfo.Column("id", "TEXT", true, 1, (String)null, 1));
               var8.put("state", new TableInfo.Column("state", "INTEGER", true, 0, (String)null, 1));
               var8.put("worker_class_name", new TableInfo.Column("worker_class_name", "TEXT", true, 0, (String)null, 1));
               var8.put("input_merger_class_name", new TableInfo.Column("input_merger_class_name", "TEXT", false, 0, (String)null, 1));
               var8.put("input", new TableInfo.Column("input", "BLOB", true, 0, (String)null, 1));
               var8.put("output", new TableInfo.Column("output", "BLOB", true, 0, (String)null, 1));
               var8.put("initial_delay", new TableInfo.Column("initial_delay", "INTEGER", true, 0, (String)null, 1));
               var8.put("interval_duration", new TableInfo.Column("interval_duration", "INTEGER", true, 0, (String)null, 1));
               var8.put("flex_duration", new TableInfo.Column("flex_duration", "INTEGER", true, 0, (String)null, 1));
               var8.put("run_attempt_count", new TableInfo.Column("run_attempt_count", "INTEGER", true, 0, (String)null, 1));
               var8.put("backoff_policy", new TableInfo.Column("backoff_policy", "INTEGER", true, 0, (String)null, 1));
               var8.put("backoff_delay_duration", new TableInfo.Column("backoff_delay_duration", "INTEGER", true, 0, (String)null, 1));
               var8.put("period_start_time", new TableInfo.Column("period_start_time", "INTEGER", true, 0, (String)null, 1));
               var8.put("minimum_retention_duration", new TableInfo.Column("minimum_retention_duration", "INTEGER", true, 0, (String)null, 1));
               var8.put("schedule_requested_at", new TableInfo.Column("schedule_requested_at", "INTEGER", true, 0, (String)null, 1));
               var8.put("run_in_foreground", new TableInfo.Column("run_in_foreground", "INTEGER", true, 0, (String)null, 1));
               var8.put("required_network_type", new TableInfo.Column("required_network_type", "INTEGER", false, 0, (String)null, 1));
               var8.put("requires_charging", new TableInfo.Column("requires_charging", "INTEGER", true, 0, (String)null, 1));
               var8.put("requires_device_idle", new TableInfo.Column("requires_device_idle", "INTEGER", true, 0, (String)null, 1));
               var8.put("requires_battery_not_low", new TableInfo.Column("requires_battery_not_low", "INTEGER", true, 0, (String)null, 1));
               var8.put("requires_storage_not_low", new TableInfo.Column("requires_storage_not_low", "INTEGER", true, 0, (String)null, 1));
               var8.put("trigger_content_update_delay", new TableInfo.Column("trigger_content_update_delay", "INTEGER", true, 0, (String)null, 1));
               var8.put("trigger_max_content_delay", new TableInfo.Column("trigger_max_content_delay", "INTEGER", true, 0, (String)null, 1));
               var8.put("content_uri_triggers", new TableInfo.Column("content_uri_triggers", "BLOB", false, 0, (String)null, 1));
               HashSet var10 = new HashSet(0);
               var4 = new HashSet(2);
               var4.add(new TableInfo.Index("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
               var4.add(new TableInfo.Index("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
               var9 = new TableInfo("WorkSpec", var8, var10, var4);
               var7 = TableInfo.read(var1, "WorkSpec");
               if (!var9.equals(var7)) {
                  var6 = new StringBuilder();
                  var6.append("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n");
                  var6.append(var9);
                  var6.append("\n Found:\n");
                  var6.append(var7);
                  return new RoomOpenHelper.ValidationResult(false, var6.toString());
               } else {
                  HashMap var11 = new HashMap(2);
                  var11.put("tag", new TableInfo.Column("tag", "TEXT", true, 1, (String)null, 1));
                  var11.put("work_spec_id", new TableInfo.Column("work_spec_id", "TEXT", true, 2, (String)null, 1));
                  var10 = new HashSet(1);
                  var10.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                  var2 = new HashSet(1);
                  var2.add(new TableInfo.Index("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
                  var9 = new TableInfo("WorkTag", var11, var10, var2);
                  var7 = TableInfo.read(var1, "WorkTag");
                  if (!var9.equals(var7)) {
                     var6 = new StringBuilder();
                     var6.append("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n");
                     var6.append(var9);
                     var6.append("\n Found:\n");
                     var6.append(var7);
                     return new RoomOpenHelper.ValidationResult(false, var6.toString());
                  } else {
                     var8 = new HashMap(2);
                     var8.put("work_spec_id", new TableInfo.Column("work_spec_id", "TEXT", true, 1, (String)null, 1));
                     var8.put("system_id", new TableInfo.Column("system_id", "INTEGER", true, 0, (String)null, 1));
                     var10 = new HashSet(1);
                     var10.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                     var9 = new TableInfo("SystemIdInfo", var8, var10, new HashSet(0));
                     var7 = TableInfo.read(var1, "SystemIdInfo");
                     if (!var9.equals(var7)) {
                        var6 = new StringBuilder();
                        var6.append("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n");
                        var6.append(var9);
                        var6.append("\n Found:\n");
                        var6.append(var7);
                        return new RoomOpenHelper.ValidationResult(false, var6.toString());
                     } else {
                        var11 = new HashMap(2);
                        var11.put("name", new TableInfo.Column("name", "TEXT", true, 1, (String)null, 1));
                        var11.put("work_spec_id", new TableInfo.Column("work_spec_id", "TEXT", true, 2, (String)null, 1));
                        var10 = new HashSet(1);
                        var10.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                        var2 = new HashSet(1);
                        var2.add(new TableInfo.Index("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
                        var9 = new TableInfo("WorkName", var11, var10, var2);
                        var7 = TableInfo.read(var1, "WorkName");
                        if (!var9.equals(var7)) {
                           var6 = new StringBuilder();
                           var6.append("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n");
                           var6.append(var9);
                           var6.append("\n Found:\n");
                           var6.append(var7);
                           return new RoomOpenHelper.ValidationResult(false, var6.toString());
                        } else {
                           var3 = new HashMap(2);
                           var3.put("work_spec_id", new TableInfo.Column("work_spec_id", "TEXT", true, 1, (String)null, 1));
                           var3.put("progress", new TableInfo.Column("progress", "BLOB", true, 0, (String)null, 1));
                           var2 = new HashSet(1);
                           var2.add(new TableInfo.ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                           var7 = new TableInfo("WorkProgress", var3, var2, new HashSet(0));
                           var9 = TableInfo.read(var1, "WorkProgress");
                           if (!var7.equals(var9)) {
                              var6 = new StringBuilder();
                              var6.append("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n");
                              var6.append(var7);
                              var6.append("\n Found:\n");
                              var6.append(var9);
                              return new RoomOpenHelper.ValidationResult(false, var6.toString());
                           } else {
                              var8 = new HashMap(2);
                              var8.put("key", new TableInfo.Column("key", "TEXT", true, 1, (String)null, 1));
                              var8.put("long_value", new TableInfo.Column("long_value", "INTEGER", false, 0, (String)null, 1));
                              var7 = new TableInfo("Preference", var8, new HashSet(0), new HashSet(0));
                              TableInfo var5 = TableInfo.read(var1, "Preference");
                              if (!var7.equals(var5)) {
                                 StringBuilder var12 = new StringBuilder();
                                 var12.append("Preference(androidx.work.impl.model.Preference).\n Expected:\n");
                                 var12.append(var7);
                                 var12.append("\n Found:\n");
                                 var12.append(var5);
                                 return new RoomOpenHelper.ValidationResult(false, var12.toString());
                              } else {
                                 return new RoomOpenHelper.ValidationResult(true, (String)null);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }, "cf029002fffdcadf079e8d0a1c9a70ac", "8aff2efc47fafe870c738f727dfcfc6e");
      SupportSQLiteOpenHelper.Configuration var3 = SupportSQLiteOpenHelper.Configuration.builder(var1.context).name(var1.name).callback(var2).build();
      return var1.sqliteOpenHelperFactory.create(var3);
   }

   public DependencyDao dependencyDao() {
      if (this._dependencyDao != null) {
         return this._dependencyDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._dependencyDao == null) {
                  DependencyDao_Impl var1 = new DependencyDao_Impl(this);
                  this._dependencyDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               DependencyDao var15 = this._dependencyDao;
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

   public PreferenceDao preferenceDao() {
      if (this._preferenceDao != null) {
         return this._preferenceDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._preferenceDao == null) {
                  PreferenceDao_Impl var1 = new PreferenceDao_Impl(this);
                  this._preferenceDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               PreferenceDao var15 = this._preferenceDao;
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

   public SystemIdInfoDao systemIdInfoDao() {
      if (this._systemIdInfoDao != null) {
         return this._systemIdInfoDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._systemIdInfoDao == null) {
                  SystemIdInfoDao_Impl var1 = new SystemIdInfoDao_Impl(this);
                  this._systemIdInfoDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               SystemIdInfoDao var15 = this._systemIdInfoDao;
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

   public WorkNameDao workNameDao() {
      if (this._workNameDao != null) {
         return this._workNameDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._workNameDao == null) {
                  WorkNameDao_Impl var1 = new WorkNameDao_Impl(this);
                  this._workNameDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               WorkNameDao var15 = this._workNameDao;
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

   public WorkProgressDao workProgressDao() {
      if (this._workProgressDao != null) {
         return this._workProgressDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._workProgressDao == null) {
                  WorkProgressDao_Impl var1 = new WorkProgressDao_Impl(this);
                  this._workProgressDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               WorkProgressDao var15 = this._workProgressDao;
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

   public WorkSpecDao workSpecDao() {
      if (this._workSpecDao != null) {
         return this._workSpecDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._workSpecDao == null) {
                  WorkSpecDao_Impl var1 = new WorkSpecDao_Impl(this);
                  this._workSpecDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               WorkSpecDao var15 = this._workSpecDao;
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

   public WorkTagDao workTagDao() {
      if (this._workTagDao != null) {
         return this._workTagDao;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               if (this._workTagDao == null) {
                  WorkTagDao_Impl var1 = new WorkTagDao_Impl(this);
                  this._workTagDao = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label133:
            try {
               WorkTagDao var15 = this._workTagDao;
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
