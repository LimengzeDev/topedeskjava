package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

public final class WorkSpecDao_Impl implements WorkSpecDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<WorkSpec> __insertionAdapterOfWorkSpec;
   private final SharedSQLiteStatement __preparedStmtOfDelete;
   private final SharedSQLiteStatement __preparedStmtOfIncrementWorkSpecRunAttemptCount;
   private final SharedSQLiteStatement __preparedStmtOfMarkWorkSpecScheduled;
   private final SharedSQLiteStatement __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
   private final SharedSQLiteStatement __preparedStmtOfResetScheduledState;
   private final SharedSQLiteStatement __preparedStmtOfResetWorkSpecRunAttemptCount;
   private final SharedSQLiteStatement __preparedStmtOfSetOutput;
   private final SharedSQLiteStatement __preparedStmtOfSetPeriodStartTime;

   public WorkSpecDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfWorkSpec = new EntityInsertionAdapter<WorkSpec>(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, WorkSpec var2) {
            if (var2.id == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.id);
            }

            var1.bindLong(2, (long)WorkTypeConverters.stateToInt(var2.state));
            if (var2.workerClassName == null) {
               var1.bindNull(3);
            } else {
               var1.bindString(3, var2.workerClassName);
            }

            if (var2.inputMergerClassName == null) {
               var1.bindNull(4);
            } else {
               var1.bindString(4, var2.inputMergerClassName);
            }

            byte[] var3 = Data.toByteArray(var2.input);
            if (var3 == null) {
               var1.bindNull(5);
            } else {
               var1.bindBlob(5, var3);
            }

            var3 = Data.toByteArray(var2.output);
            if (var3 == null) {
               var1.bindNull(6);
            } else {
               var1.bindBlob(6, var3);
            }

            var1.bindLong(7, var2.initialDelay);
            var1.bindLong(8, var2.intervalDuration);
            var1.bindLong(9, var2.flexDuration);
            var1.bindLong(10, (long)var2.runAttemptCount);
            var1.bindLong(11, (long)WorkTypeConverters.backoffPolicyToInt(var2.backoffPolicy));
            var1.bindLong(12, var2.backoffDelayDuration);
            var1.bindLong(13, var2.periodStartTime);
            var1.bindLong(14, var2.minimumRetentionDuration);
            var1.bindLong(15, var2.scheduleRequestedAt);
            var1.bindLong(16, (long)var2.runInForeground);
            Constraints var4 = var2.constraints;
            if (var4 != null) {
               var1.bindLong(17, (long)WorkTypeConverters.networkTypeToInt(var4.getRequiredNetworkType()));
               var1.bindLong(18, (long)var4.requiresCharging());
               var1.bindLong(19, (long)var4.requiresDeviceIdle());
               var1.bindLong(20, (long)var4.requiresBatteryNotLow());
               var1.bindLong(21, (long)var4.requiresStorageNotLow());
               var1.bindLong(22, var4.getTriggerContentUpdateDelay());
               var1.bindLong(23, var4.getTriggerMaxContentDelay());
               byte[] var5 = WorkTypeConverters.contentUriTriggersToByteArray(var4.getContentUriTriggers());
               if (var5 == null) {
                  var1.bindNull(24);
               } else {
                  var1.bindBlob(24, var5);
               }
            } else {
               var1.bindNull(17);
               var1.bindNull(18);
               var1.bindNull(19);
               var1.bindNull(20);
               var1.bindNull(21);
               var1.bindNull(22);
               var1.bindNull(23);
               var1.bindNull(24);
            }

         }

         public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
         }
      };
      this.__preparedStmtOfDelete = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM workspec WHERE id=?";
         }
      };
      this.__preparedStmtOfSetOutput = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET output=? WHERE id=?";
         }
      };
      this.__preparedStmtOfSetPeriodStartTime = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
         }
      };
      this.__preparedStmtOfIncrementWorkSpecRunAttemptCount = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
         }
      };
      this.__preparedStmtOfResetWorkSpecRunAttemptCount = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
         }
      };
      this.__preparedStmtOfMarkWorkSpecScheduled = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
         }
      };
      this.__preparedStmtOfResetScheduledState = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
         }
      };
      this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast = new SharedSQLiteStatement(this, var1) {
         final WorkSpecDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
         }
      };
   }

   private void __fetchRelationshipWorkProgressAsandroidxWorkData(ArrayMap<String, ArrayList<Data>> var1) {
      Set var8 = var1.keySet();
      if (!var8.isEmpty()) {
         int var2;
         if (var1.size() > 999) {
            ArrayMap var25 = new ArrayMap(999);
            int var6 = var1.size();
            var2 = 0;

            while(true) {
               int var3 = 0;
               int var4 = var2;

               int var5;
               do {
                  if (var4 >= var6) {
                     if (var3 > 0) {
                        this.__fetchRelationshipWorkProgressAsandroidxWorkData(var25);
                     }

                     return;
                  }

                  var25.put(var1.keyAt(var4), var1.valueAt(var4));
                  var2 = var4 + 1;
                  var5 = var3 + 1;
                  var4 = var2;
                  var3 = var5;
               } while(var5 != 999);

               this.__fetchRelationshipWorkProgressAsandroidxWorkData(var25);
               var25 = new ArrayMap(999);
            }
         } else {
            StringBuilder var7 = StringUtil.newStringBuilder();
            var7.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            var2 = var8.size();
            StringUtil.appendPlaceholders(var7, var2);
            var7.append(")");
            RoomSQLiteQuery var23 = RoomSQLiteQuery.acquire(var7.toString(), var2 + 0);
            Iterator var9 = var8.iterator();

            for(var2 = 1; var9.hasNext(); ++var2) {
               String var26 = (String)var9.next();
               if (var26 == null) {
                  var23.bindNull(var2);
               } else {
                  var23.bindString(var2, var26);
               }
            }

            Cursor var24 = DBUtil.query(this.__db, var23, false, (CancellationSignal)null);

            label335: {
               Throwable var10000;
               label347: {
                  boolean var10001;
                  try {
                     var2 = CursorUtil.getColumnIndex(var24, "work_spec_id");
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label347;
                  }

                  if (var2 == -1) {
                     var24.close();
                     return;
                  }

                  while(true) {
                     ArrayList var27;
                     try {
                        do {
                           if (!var24.moveToNext()) {
                              break label335;
                           }
                        } while(var24.isNull(var2));

                        var27 = (ArrayList)var1.get(var24.getString(var2));
                     } catch (Throwable var20) {
                        var10000 = var20;
                        var10001 = false;
                        break;
                     }

                     if (var27 != null) {
                        try {
                           var27.add(Data.fromByteArray(var24.getBlob(0)));
                        } catch (Throwable var19) {
                           var10000 = var19;
                           var10001 = false;
                           break;
                        }
                     }
                  }
               }

               Throwable var22 = var10000;
               var24.close();
               throw var22;
            }

            var24.close();
         }
      }
   }

   private void __fetchRelationshipWorkTagAsjavaLangString(ArrayMap<String, ArrayList<String>> var1) {
      Set var8 = var1.keySet();
      if (!var8.isEmpty()) {
         int var2;
         if (var1.size() > 999) {
            ArrayMap var25 = new ArrayMap(999);
            int var6 = var1.size();
            var2 = 0;

            while(true) {
               int var3 = 0;

               int var4;
               int var5;
               do {
                  if (var2 >= var6) {
                     if (var3 > 0) {
                        this.__fetchRelationshipWorkTagAsjavaLangString(var25);
                     }

                     return;
                  }

                  var25.put(var1.keyAt(var2), var1.valueAt(var2));
                  var4 = var2 + 1;
                  var5 = var3 + 1;
                  var2 = var4;
                  var3 = var5;
               } while(var5 != 999);

               this.__fetchRelationshipWorkTagAsjavaLangString(var25);
               var25 = new ArrayMap(999);
               var2 = var4;
            }
         } else {
            StringBuilder var7 = StringUtil.newStringBuilder();
            var7.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            var2 = var8.size();
            StringUtil.appendPlaceholders(var7, var2);
            var7.append(")");
            RoomSQLiteQuery var23 = RoomSQLiteQuery.acquire(var7.toString(), var2 + 0);
            Iterator var26 = var8.iterator();

            for(var2 = 1; var26.hasNext(); ++var2) {
               String var9 = (String)var26.next();
               if (var9 == null) {
                  var23.bindNull(var2);
               } else {
                  var23.bindString(var2, var9);
               }
            }

            Cursor var24 = DBUtil.query(this.__db, var23, false, (CancellationSignal)null);

            label335: {
               Throwable var10000;
               label347: {
                  boolean var10001;
                  try {
                     var2 = CursorUtil.getColumnIndex(var24, "work_spec_id");
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label347;
                  }

                  if (var2 == -1) {
                     var24.close();
                     return;
                  }

                  while(true) {
                     ArrayList var27;
                     try {
                        do {
                           if (!var24.moveToNext()) {
                              break label335;
                           }
                        } while(var24.isNull(var2));

                        var27 = (ArrayList)var1.get(var24.getString(var2));
                     } catch (Throwable var20) {
                        var10000 = var20;
                        var10001 = false;
                        break;
                     }

                     if (var27 != null) {
                        try {
                           var27.add(var24.getString(0));
                        } catch (Throwable var19) {
                           var10000 = var19;
                           var10001 = false;
                           break;
                        }
                     }
                  }
               }

               Throwable var22 = var10000;
               var24.close();
               throw var22;
            }

            var24.close();
         }
      }
   }

   public void delete(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfDelete.acquire();
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.beginTransaction();

      try {
         var2.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDelete.release(var2);
      }

   }

   public List<String> getAllUnfinishedWork() {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var1 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label78: {
         Throwable var10000;
         label77: {
            boolean var10001;
            try {
               var3 = new ArrayList(var1.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label77;
            }

            while(true) {
               try {
                  if (!var1.moveToNext()) {
                     break label78;
                  }

                  var3.add(var1.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var10 = var10000;
         var1.close();
         var2.release();
         throw var10;
      }

      var1.close();
      var2.release();
      return var3;
   }

   public List<String> getAllWorkSpecIds() {
      RoomSQLiteQuery var1 = RoomSQLiteQuery.acquire("SELECT id FROM workspec", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var2 = DBUtil.query(this.__db, var1, false, (CancellationSignal)null);

      ArrayList var3;
      label78: {
         Throwable var10000;
         label77: {
            boolean var10001;
            try {
               var3 = new ArrayList(var2.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label77;
            }

            while(true) {
               try {
                  if (!var2.moveToNext()) {
                     break label78;
                  }

                  var3.add(var2.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var10 = var10000;
         var2.close();
         var1.release();
         throw var10;
      }

      var2.close();
      var1.release();
      return var3;
   }

   public List<WorkSpec> getEligibleWorkForScheduling(int param1) {
      // $FF: Couldn't be decompiled
   }

   public List<Data> getInputsFromPrerequisites(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var10 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label93: {
         Throwable var10000;
         label92: {
            boolean var10001;
            try {
               var3 = new ArrayList(var10.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label93;
                  }

                  var3.add(Data.fromByteArray(var10.getBlob(0)));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         var10.close();
         var2.release();
         throw var11;
      }

      var10.close();
      var2.release();
      return var3;
   }

   public List<WorkSpec> getRunningWork() {
      // $FF: Couldn't be decompiled
   }

   public List<WorkSpec> getScheduledWork() {
      // $FF: Couldn't be decompiled
   }

   public WorkInfo.State getState(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT state FROM workspec WHERE id=?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var3 = this.__db;
      WorkInfo.State var6 = null;
      Cursor var7 = DBUtil.query(var3, var2, false, (CancellationSignal)null);

      try {
         if (var7.moveToFirst()) {
            var6 = WorkTypeConverters.intToState(var7.getInt(0));
         }
      } finally {
         var7.close();
         var2.release();
      }

      return var6;
   }

   public List<String> getUnfinishedWorkWithName(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var10 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label93: {
         Throwable var10000;
         label92: {
            boolean var10001;
            try {
               var3 = new ArrayList(var10.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label93;
                  }

                  var3.add(var10.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         var10.close();
         var2.release();
         throw var11;
      }

      var10.close();
      var2.release();
      return var3;
   }

   public List<String> getUnfinishedWorkWithTag(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var10 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label93: {
         Throwable var10000;
         label92: {
            boolean var10001;
            try {
               var3 = new ArrayList(var10.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label93;
                  }

                  var3.add(var10.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         var10.close();
         var2.release();
         throw var11;
      }

      var10.close();
      var2.release();
      return var3;
   }

   public WorkSpec getWorkSpec(String param1) {
      // $FF: Couldn't be decompiled
   }

   public List<WorkSpec.IdAndState> getWorkSpecIdAndStatesForName(String var1) {
      RoomSQLiteQuery var4 = RoomSQLiteQuery.acquire("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
      if (var1 == null) {
         var4.bindNull(1);
      } else {
         var4.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var13 = DBUtil.query(this.__db, var4, false, (CancellationSignal)null);

      ArrayList var5;
      label93: {
         Throwable var10000;
         label92: {
            int var2;
            int var3;
            boolean var10001;
            try {
               var3 = CursorUtil.getColumnIndexOrThrow(var13, "id");
               var2 = CursorUtil.getColumnIndexOrThrow(var13, "state");
               var5 = new ArrayList(var13.getCount());
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var13.moveToNext()) {
                     break label93;
                  }

                  WorkSpec.IdAndState var6 = new WorkSpec.IdAndState();
                  var6.id = var13.getString(var3);
                  var6.state = WorkTypeConverters.intToState(var13.getInt(var2));
                  var5.add(var6);
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var14 = var10000;
         var13.close();
         var4.release();
         throw var14;
      }

      var13.close();
      var4.release();
      return var5;
   }

   public WorkSpec[] getWorkSpecs(List<String> param1) {
      // $FF: Couldn't be decompiled
   }

   public WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String var1) {
      RoomSQLiteQuery var8 = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?", 1);
      if (var1 == null) {
         var8.bindNull(1);
      } else {
         var8.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      WorkSpec.WorkInfoPojo var223;
      label1948: {
         Throwable var10000;
         Throwable var225;
         label1952: {
            RoomDatabase var6;
            boolean var10001;
            try {
               var6 = this.__db;
            } catch (Throwable var222) {
               var10000 = var222;
               var10001 = false;
               break label1952;
            }

            var223 = null;
            ArrayList var7 = null;

            Cursor var9;
            try {
               var9 = DBUtil.query(var6, var8, true, (CancellationSignal)null);
            } catch (Throwable var221) {
               var10000 = var221;
               var10001 = false;
               break label1952;
            }

            label1953: {
               label1954: {
                  int var2;
                  int var3;
                  int var4;
                  int var5;
                  ArrayMap var10;
                  ArrayMap var226;
                  try {
                     var4 = CursorUtil.getColumnIndexOrThrow(var9, "id");
                     var5 = CursorUtil.getColumnIndexOrThrow(var9, "state");
                     var2 = CursorUtil.getColumnIndexOrThrow(var9, "output");
                     var3 = CursorUtil.getColumnIndexOrThrow(var9, "run_attempt_count");
                     var226 = new ArrayMap();
                     var10 = new ArrayMap();
                  } catch (Throwable var218) {
                     var10000 = var218;
                     var10001 = false;
                     break label1954;
                  }

                  while(true) {
                     String var11;
                     ArrayList var12;
                     try {
                        if (!var9.moveToNext()) {
                           break;
                        }

                        if (!var9.isNull(var4)) {
                           var11 = var9.getString(var4);
                           if ((ArrayList)var226.get(var11) == null) {
                              var12 = new ArrayList();
                              var226.put(var11, var12);
                           }
                        }
                     } catch (Throwable var220) {
                        var10000 = var220;
                        var10001 = false;
                        break label1954;
                     }

                     try {
                        if (!var9.isNull(var4)) {
                           var11 = var9.getString(var4);
                           if ((ArrayList)var10.get(var11) == null) {
                              var12 = new ArrayList();
                              var10.put(var11, var12);
                           }
                        }
                     } catch (Throwable var219) {
                        var10000 = var219;
                        var10001 = false;
                        break label1954;
                     }
                  }

                  try {
                     var9.moveToPosition(-1);
                     this.__fetchRelationshipWorkTagAsjavaLangString(var226);
                     this.__fetchRelationshipWorkProgressAsandroidxWorkData(var10);
                  } catch (Throwable var217) {
                     var10000 = var217;
                     var10001 = false;
                     break label1954;
                  }

                  label1957: {
                     ArrayList var224;
                     label1916: {
                        try {
                           if (!var9.moveToFirst()) {
                              break label1957;
                           }

                           if (!var9.isNull(var4)) {
                              var224 = (ArrayList)var226.get(var9.getString(var4));
                              break label1916;
                           }
                        } catch (Throwable var216) {
                           var10000 = var216;
                           var10001 = false;
                           break label1954;
                        }

                        var224 = null;
                     }

                     ArrayList var227 = var224;
                     if (var224 == null) {
                        try {
                           var227 = new ArrayList();
                        } catch (Throwable var215) {
                           var10000 = var215;
                           var10001 = false;
                           break label1954;
                        }
                     }

                     var224 = var7;

                     try {
                        if (!var9.isNull(var4)) {
                           var224 = (ArrayList)var10.get(var9.getString(var4));
                        }
                     } catch (Throwable var214) {
                        var10000 = var214;
                        var10001 = false;
                        break label1954;
                     }

                     var7 = var224;
                     if (var224 == null) {
                        try {
                           var7 = new ArrayList();
                        } catch (Throwable var213) {
                           var10000 = var213;
                           var10001 = false;
                           break label1954;
                        }
                     }

                     try {
                        var223 = new WorkSpec.WorkInfoPojo();
                        var223.id = var9.getString(var4);
                        var223.state = WorkTypeConverters.intToState(var9.getInt(var5));
                        var223.output = Data.fromByteArray(var9.getBlob(var2));
                        var223.runAttemptCount = var9.getInt(var3);
                        var223.tags = var227;
                        var223.progress = var7;
                     } catch (Throwable var212) {
                        var10000 = var212;
                        var10001 = false;
                        break label1954;
                     }
                  }

                  label1896:
                  try {
                     this.__db.setTransactionSuccessful();
                     break label1953;
                  } catch (Throwable var211) {
                     var10000 = var211;
                     var10001 = false;
                     break label1896;
                  }
               }

               var225 = var10000;

               try {
                  var9.close();
                  var8.release();
                  throw var225;
               } catch (Throwable var209) {
                  var10000 = var209;
                  var10001 = false;
                  break label1952;
               }
            }

            label1892:
            try {
               var9.close();
               var8.release();
               break label1948;
            } catch (Throwable var210) {
               var10000 = var210;
               var10001 = false;
               break label1892;
            }
         }

         var225 = var10000;
         this.__db.endTransaction();
         throw var225;
      }

      this.__db.endTransaction();
      return var223;
   }

   public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForIds(List<String> var1) {
      StringBuilder var6 = StringUtil.newStringBuilder();
      var6.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
      int var2 = var1.size();
      StringUtil.appendPlaceholders(var6, var2);
      var6.append(")");
      RoomSQLiteQuery var8 = RoomSQLiteQuery.acquire(var6.toString(), var2 + 0);
      Iterator var195 = var1.iterator();

      for(var2 = 1; var195.hasNext(); ++var2) {
         String var200 = (String)var195.next();
         if (var200 == null) {
            var8.bindNull(var2);
         } else {
            var8.bindString(var2, var200);
         }
      }

      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      ArrayList var12;
      label1925: {
         Throwable var199;
         Throwable var10000;
         label1936: {
            Cursor var9;
            boolean var10001;
            try {
               var9 = DBUtil.query(this.__db, var8, true, (CancellationSignal)null);
            } catch (Throwable var194) {
               var10000 = var194;
               var10001 = false;
               break label1936;
            }

            label1937: {
               label1919: {
                  int var3;
                  int var4;
                  int var5;
                  ArrayMap var10;
                  ArrayMap var11;
                  try {
                     var2 = CursorUtil.getColumnIndexOrThrow(var9, "id");
                     var5 = CursorUtil.getColumnIndexOrThrow(var9, "state");
                     var3 = CursorUtil.getColumnIndexOrThrow(var9, "output");
                     var4 = CursorUtil.getColumnIndexOrThrow(var9, "run_attempt_count");
                     var10 = new ArrayMap();
                     var11 = new ArrayMap();
                  } catch (Throwable var191) {
                     var10000 = var191;
                     var10001 = false;
                     break label1919;
                  }

                  label1918:
                  while(true) {
                     String var198;
                     ArrayList var201;
                     label1939: {
                        try {
                           if (var9.moveToNext()) {
                              if (!var9.isNull(var2)) {
                                 var198 = var9.getString(var2);
                                 if ((ArrayList)var10.get(var198) == null) {
                                    var201 = new ArrayList();
                                    var10.put(var198, var201);
                                 }
                              }
                              break label1939;
                           }
                        } catch (Throwable var193) {
                           var10000 = var193;
                           var10001 = false;
                           break;
                        }

                        try {
                           var9.moveToPosition(-1);
                           this.__fetchRelationshipWorkTagAsjavaLangString(var10);
                           this.__fetchRelationshipWorkProgressAsandroidxWorkData(var11);
                           var12 = new ArrayList(var9.getCount());
                        } catch (Throwable var188) {
                           var10000 = var188;
                           var10001 = false;
                           break;
                        }

                        while(true) {
                           ArrayList var196;
                           label1897: {
                              try {
                                 if (!var9.moveToNext()) {
                                    break;
                                 }

                                 if (!var9.isNull(var2)) {
                                    var196 = (ArrayList)var10.get(var9.getString(var2));
                                    break label1897;
                                 }
                              } catch (Throwable var190) {
                                 var10000 = var190;
                                 var10001 = false;
                                 break label1918;
                              }

                              var196 = null;
                           }

                           var201 = var196;
                           if (var196 == null) {
                              try {
                                 var201 = new ArrayList();
                              } catch (Throwable var187) {
                                 var10000 = var187;
                                 var10001 = false;
                                 break label1918;
                              }
                           }

                           label1888: {
                              try {
                                 if (!var9.isNull(var2)) {
                                    var196 = (ArrayList)var11.get(var9.getString(var2));
                                    break label1888;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1918;
                              }

                              var196 = null;
                           }

                           ArrayList var7 = var196;
                           if (var196 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1918;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var197 = new WorkSpec.WorkInfoPojo();
                              var197.id = var9.getString(var2);
                              var197.state = WorkTypeConverters.intToState(var9.getInt(var5));
                              var197.output = Data.fromByteArray(var9.getBlob(var3));
                              var197.runAttemptCount = var9.getInt(var4);
                              var197.tags = var201;
                              var197.progress = var7;
                              var12.add(var197);
                           } catch (Throwable var185) {
                              var10000 = var185;
                              var10001 = false;
                              break label1918;
                           }
                        }

                        try {
                           this.__db.setTransactionSuccessful();
                           break label1937;
                        } catch (Throwable var184) {
                           var10000 = var184;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        if (!var9.isNull(var2)) {
                           var198 = var9.getString(var2);
                           if ((ArrayList)var11.get(var198) == null) {
                              var201 = new ArrayList();
                              var11.put(var198, var201);
                           }
                        }
                     } catch (Throwable var192) {
                        var10000 = var192;
                        var10001 = false;
                        break;
                     }
                  }
               }

               var199 = var10000;

               try {
                  var9.close();
                  var8.release();
                  throw var199;
               } catch (Throwable var182) {
                  var10000 = var182;
                  var10001 = false;
                  break label1936;
               }
            }

            label1867:
            try {
               var9.close();
               var8.release();
               break label1925;
            } catch (Throwable var183) {
               var10000 = var183;
               var10001 = false;
               break label1867;
            }
         }

         var199 = var10000;
         this.__db.endTransaction();
         throw var199;
      }

      this.__db.endTransaction();
      return var12;
   }

   public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForName(String var1) {
      RoomSQLiteQuery var8 = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
      if (var1 == null) {
         var8.bindNull(1);
      } else {
         var8.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      ArrayList var12;
      label1798: {
         Throwable var197;
         Throwable var10000;
         label1802: {
            Cursor var9;
            boolean var10001;
            try {
               var9 = DBUtil.query(this.__db, var8, true, (CancellationSignal)null);
            } catch (Throwable var194) {
               var10000 = var194;
               var10001 = false;
               break label1802;
            }

            label1803: {
               label1792: {
                  int var2;
                  int var3;
                  int var4;
                  int var5;
                  ArrayMap var10;
                  ArrayMap var11;
                  try {
                     var4 = CursorUtil.getColumnIndexOrThrow(var9, "id");
                     var5 = CursorUtil.getColumnIndexOrThrow(var9, "state");
                     var2 = CursorUtil.getColumnIndexOrThrow(var9, "output");
                     var3 = CursorUtil.getColumnIndexOrThrow(var9, "run_attempt_count");
                     var11 = new ArrayMap();
                     var10 = new ArrayMap();
                  } catch (Throwable var191) {
                     var10000 = var191;
                     var10001 = false;
                     break label1792;
                  }

                  label1791:
                  while(true) {
                     ArrayList var195;
                     String var198;
                     label1805: {
                        try {
                           if (var9.moveToNext()) {
                              if (!var9.isNull(var4)) {
                                 var198 = var9.getString(var4);
                                 if ((ArrayList)var11.get(var198) == null) {
                                    var195 = new ArrayList();
                                    var11.put(var198, var195);
                                 }
                              }
                              break label1805;
                           }
                        } catch (Throwable var193) {
                           var10000 = var193;
                           var10001 = false;
                           break;
                        }

                        try {
                           var9.moveToPosition(-1);
                           this.__fetchRelationshipWorkTagAsjavaLangString(var11);
                           this.__fetchRelationshipWorkProgressAsandroidxWorkData(var10);
                           var12 = new ArrayList(var9.getCount());
                        } catch (Throwable var188) {
                           var10000 = var188;
                           var10001 = false;
                           break;
                        }

                        while(true) {
                           label1770: {
                              try {
                                 if (!var9.moveToNext()) {
                                    break;
                                 }

                                 if (!var9.isNull(var4)) {
                                    var195 = (ArrayList)var11.get(var9.getString(var4));
                                    break label1770;
                                 }
                              } catch (Throwable var190) {
                                 var10000 = var190;
                                 var10001 = false;
                                 break label1791;
                              }

                              var195 = null;
                           }

                           ArrayList var6 = var195;
                           if (var195 == null) {
                              try {
                                 var6 = new ArrayList();
                              } catch (Throwable var187) {
                                 var10000 = var187;
                                 var10001 = false;
                                 break label1791;
                              }
                           }

                           label1761: {
                              try {
                                 if (!var9.isNull(var4)) {
                                    var195 = (ArrayList)var10.get(var9.getString(var4));
                                    break label1761;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1791;
                              }

                              var195 = null;
                           }

                           ArrayList var7 = var195;
                           if (var195 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1791;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var196 = new WorkSpec.WorkInfoPojo();
                              var196.id = var9.getString(var4);
                              var196.state = WorkTypeConverters.intToState(var9.getInt(var5));
                              var196.output = Data.fromByteArray(var9.getBlob(var2));
                              var196.runAttemptCount = var9.getInt(var3);
                              var196.tags = var6;
                              var196.progress = var7;
                              var12.add(var196);
                           } catch (Throwable var185) {
                              var10000 = var185;
                              var10001 = false;
                              break label1791;
                           }
                        }

                        try {
                           this.__db.setTransactionSuccessful();
                           break label1803;
                        } catch (Throwable var184) {
                           var10000 = var184;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        if (!var9.isNull(var4)) {
                           var198 = var9.getString(var4);
                           if ((ArrayList)var10.get(var198) == null) {
                              var195 = new ArrayList();
                              var10.put(var198, var195);
                           }
                        }
                     } catch (Throwable var192) {
                        var10000 = var192;
                        var10001 = false;
                        break;
                     }
                  }
               }

               var197 = var10000;

               try {
                  var9.close();
                  var8.release();
                  throw var197;
               } catch (Throwable var182) {
                  var10000 = var182;
                  var10001 = false;
                  break label1802;
               }
            }

            label1740:
            try {
               var9.close();
               var8.release();
               break label1798;
            } catch (Throwable var183) {
               var10000 = var183;
               var10001 = false;
               break label1740;
            }
         }

         var197 = var10000;
         this.__db.endTransaction();
         throw var197;
      }

      this.__db.endTransaction();
      return var12;
   }

   public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForTag(String var1) {
      RoomSQLiteQuery var8 = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
      if (var1 == null) {
         var8.bindNull(1);
      } else {
         var8.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      ArrayList var12;
      label1798: {
         Throwable var197;
         Throwable var10000;
         label1802: {
            Cursor var9;
            boolean var10001;
            try {
               var9 = DBUtil.query(this.__db, var8, true, (CancellationSignal)null);
            } catch (Throwable var194) {
               var10000 = var194;
               var10001 = false;
               break label1802;
            }

            label1803: {
               label1792: {
                  int var2;
                  int var3;
                  int var4;
                  int var5;
                  ArrayMap var10;
                  ArrayMap var11;
                  try {
                     var4 = CursorUtil.getColumnIndexOrThrow(var9, "id");
                     var3 = CursorUtil.getColumnIndexOrThrow(var9, "state");
                     var2 = CursorUtil.getColumnIndexOrThrow(var9, "output");
                     var5 = CursorUtil.getColumnIndexOrThrow(var9, "run_attempt_count");
                     var11 = new ArrayMap();
                     var10 = new ArrayMap();
                  } catch (Throwable var191) {
                     var10000 = var191;
                     var10001 = false;
                     break label1792;
                  }

                  label1791:
                  while(true) {
                     ArrayList var6;
                     label1805: {
                        ArrayList var195;
                        try {
                           if (var9.moveToNext()) {
                              if (!var9.isNull(var4)) {
                                 String var198 = var9.getString(var4);
                                 if ((ArrayList)var11.get(var198) == null) {
                                    var195 = new ArrayList();
                                    var11.put(var198, var195);
                                 }
                              }
                              break label1805;
                           }
                        } catch (Throwable var193) {
                           var10000 = var193;
                           var10001 = false;
                           break;
                        }

                        try {
                           var9.moveToPosition(-1);
                           this.__fetchRelationshipWorkTagAsjavaLangString(var11);
                           this.__fetchRelationshipWorkProgressAsandroidxWorkData(var10);
                           var12 = new ArrayList(var9.getCount());
                        } catch (Throwable var188) {
                           var10000 = var188;
                           var10001 = false;
                           break;
                        }

                        while(true) {
                           label1770: {
                              try {
                                 if (!var9.moveToNext()) {
                                    break;
                                 }

                                 if (!var9.isNull(var4)) {
                                    var195 = (ArrayList)var11.get(var9.getString(var4));
                                    break label1770;
                                 }
                              } catch (Throwable var190) {
                                 var10000 = var190;
                                 var10001 = false;
                                 break label1791;
                              }

                              var195 = null;
                           }

                           var6 = var195;
                           if (var195 == null) {
                              try {
                                 var6 = new ArrayList();
                              } catch (Throwable var187) {
                                 var10000 = var187;
                                 var10001 = false;
                                 break label1791;
                              }
                           }

                           label1761: {
                              try {
                                 if (!var9.isNull(var4)) {
                                    var195 = (ArrayList)var10.get(var9.getString(var4));
                                    break label1761;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1791;
                              }

                              var195 = null;
                           }

                           ArrayList var7 = var195;
                           if (var195 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1791;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var196 = new WorkSpec.WorkInfoPojo();
                              var196.id = var9.getString(var4);
                              var196.state = WorkTypeConverters.intToState(var9.getInt(var3));
                              var196.output = Data.fromByteArray(var9.getBlob(var2));
                              var196.runAttemptCount = var9.getInt(var5);
                              var196.tags = var6;
                              var196.progress = var7;
                              var12.add(var196);
                           } catch (Throwable var185) {
                              var10000 = var185;
                              var10001 = false;
                              break label1791;
                           }
                        }

                        try {
                           this.__db.setTransactionSuccessful();
                           break label1803;
                        } catch (Throwable var184) {
                           var10000 = var184;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        if (!var9.isNull(var4)) {
                           var1 = var9.getString(var4);
                           if ((ArrayList)var10.get(var1) == null) {
                              var6 = new ArrayList();
                              var10.put(var1, var6);
                           }
                        }
                     } catch (Throwable var192) {
                        var10000 = var192;
                        var10001 = false;
                        break;
                     }
                  }
               }

               var197 = var10000;

               try {
                  var9.close();
                  var8.release();
                  throw var197;
               } catch (Throwable var182) {
                  var10000 = var182;
                  var10001 = false;
                  break label1802;
               }
            }

            label1740:
            try {
               var9.close();
               var8.release();
               break label1798;
            } catch (Throwable var183) {
               var10000 = var183;
               var10001 = false;
               break label1740;
            }
         }

         var197 = var10000;
         this.__db.endTransaction();
         throw var197;
      }

      this.__db.endTransaction();
      return var12;
   }

   public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForIds(List<String> var1) {
      StringBuilder var3 = StringUtil.newStringBuilder();
      var3.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
      int var2 = var1.size();
      StringUtil.appendPlaceholders(var3, var2);
      var3.append(")");
      RoomSQLiteQuery var7 = RoomSQLiteQuery.acquire(var3.toString(), var2 + 0);
      Iterator var5 = var1.iterator();

      for(var2 = 1; var5.hasNext(); ++var2) {
         String var4 = (String)var5.next();
         if (var4 == null) {
            var7.bindNull(var2);
         } else {
            var7.bindString(var2, var4);
         }
      }

      InvalidationTracker var6 = this.__db.getInvalidationTracker();
      Callable var8 = new Callable<List<WorkSpec.WorkInfoPojo>>(this, var7) {
         final WorkSpecDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public List<WorkSpec.WorkInfoPojo> call() throws Exception {
            this.this$0.__db.beginTransaction();

            ArrayList var11;
            label1723: {
               Throwable var197;
               Throwable var10000;
               label1727: {
                  Cursor var8;
                  boolean var10001;
                  try {
                     var8 = DBUtil.query(this.this$0.__db, this.val$_statement, true, (CancellationSignal)null);
                  } catch (Throwable var193) {
                     var10000 = var193;
                     var10001 = false;
                     break label1727;
                  }

                  label1728: {
                     label1729: {
                        int var1;
                        int var2;
                        int var3;
                        int var4;
                        ArrayMap var9;
                        ArrayMap var10;
                        try {
                           var1 = CursorUtil.getColumnIndexOrThrow(var8, "id");
                           var2 = CursorUtil.getColumnIndexOrThrow(var8, "state");
                           var4 = CursorUtil.getColumnIndexOrThrow(var8, "output");
                           var3 = CursorUtil.getColumnIndexOrThrow(var8, "run_attempt_count");
                           var9 = new ArrayMap();
                           var10 = new ArrayMap();
                        } catch (Throwable var190) {
                           var10000 = var190;
                           var10001 = false;
                           break label1729;
                        }

                        ArrayList var194;
                        ArrayList var6;
                        while(true) {
                           try {
                              if (!var8.moveToNext()) {
                                 break;
                              }

                              if (!var8.isNull(var1)) {
                                 String var5 = var8.getString(var1);
                                 if ((ArrayList)var9.get(var5) == null) {
                                    var6 = new ArrayList();
                                    var9.put(var5, var6);
                                 }
                              }
                           } catch (Throwable var192) {
                              var10000 = var192;
                              var10001 = false;
                              break label1729;
                           }

                           try {
                              if (!var8.isNull(var1)) {
                                 String var195 = var8.getString(var1);
                                 if ((ArrayList)var10.get(var195) == null) {
                                    var194 = new ArrayList();
                                    var10.put(var195, var194);
                                 }
                              }
                           } catch (Throwable var191) {
                              var10000 = var191;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        try {
                           var8.moveToPosition(-1);
                           this.this$0.__fetchRelationshipWorkTagAsjavaLangString(var9);
                           this.this$0.__fetchRelationshipWorkProgressAsandroidxWorkData(var10);
                           var11 = new ArrayList(var8.getCount());
                        } catch (Throwable var187) {
                           var10000 = var187;
                           var10001 = false;
                           break label1729;
                        }

                        while(true) {
                           label1696: {
                              try {
                                 if (!var8.moveToNext()) {
                                    break;
                                 }

                                 if (!var8.isNull(var1)) {
                                    var194 = (ArrayList)var9.get(var8.getString(var1));
                                    break label1696;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1729;
                              }

                              var194 = null;
                           }

                           var6 = var194;
                           if (var194 == null) {
                              try {
                                 var6 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           label1687: {
                              try {
                                 if (!var8.isNull(var1)) {
                                    var194 = (ArrayList)var10.get(var8.getString(var1));
                                    break label1687;
                                 }
                              } catch (Throwable var188) {
                                 var10000 = var188;
                                 var10001 = false;
                                 break label1729;
                              }

                              var194 = null;
                           }

                           ArrayList var7 = var194;
                           if (var194 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var196 = new WorkSpec.WorkInfoPojo();
                              var196.id = var8.getString(var1);
                              var196.state = WorkTypeConverters.intToState(var8.getInt(var2));
                              var196.output = Data.fromByteArray(var8.getBlob(var4));
                              var196.runAttemptCount = var8.getInt(var3);
                              var196.tags = var6;
                              var196.progress = var7;
                              var11.add(var196);
                           } catch (Throwable var184) {
                              var10000 = var184;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        label1670:
                        try {
                           this.this$0.__db.setTransactionSuccessful();
                           break label1728;
                        } catch (Throwable var183) {
                           var10000 = var183;
                           var10001 = false;
                           break label1670;
                        }
                     }

                     var197 = var10000;

                     try {
                        var8.close();
                        throw var197;
                     } catch (Throwable var181) {
                        var10000 = var181;
                        var10001 = false;
                        break label1727;
                     }
                  }

                  label1666:
                  try {
                     var8.close();
                     break label1723;
                  } catch (Throwable var182) {
                     var10000 = var182;
                     var10001 = false;
                     break label1666;
                  }
               }

               var197 = var10000;
               this.this$0.__db.endTransaction();
               throw var197;
            }

            this.this$0.__db.endTransaction();
            return var11;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var6.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, var8);
   }

   public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForName(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      InvalidationTracker var3 = this.__db.getInvalidationTracker();
      Callable var4 = new Callable<List<WorkSpec.WorkInfoPojo>>(this, var2) {
         final WorkSpecDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public List<WorkSpec.WorkInfoPojo> call() throws Exception {
            this.this$0.__db.beginTransaction();

            ArrayList var11;
            label1723: {
               Throwable var197;
               Throwable var10000;
               label1727: {
                  Cursor var8;
                  boolean var10001;
                  try {
                     var8 = DBUtil.query(this.this$0.__db, this.val$_statement, true, (CancellationSignal)null);
                  } catch (Throwable var193) {
                     var10000 = var193;
                     var10001 = false;
                     break label1727;
                  }

                  label1728: {
                     label1729: {
                        int var1;
                        int var2;
                        int var3;
                        int var4;
                        ArrayMap var9;
                        ArrayMap var10;
                        try {
                           var1 = CursorUtil.getColumnIndexOrThrow(var8, "id");
                           var4 = CursorUtil.getColumnIndexOrThrow(var8, "state");
                           var3 = CursorUtil.getColumnIndexOrThrow(var8, "output");
                           var2 = CursorUtil.getColumnIndexOrThrow(var8, "run_attempt_count");
                           var10 = new ArrayMap();
                           var9 = new ArrayMap();
                        } catch (Throwable var190) {
                           var10000 = var190;
                           var10001 = false;
                           break label1729;
                        }

                        ArrayList var194;
                        ArrayList var6;
                        while(true) {
                           try {
                              if (!var8.moveToNext()) {
                                 break;
                              }

                              if (!var8.isNull(var1)) {
                                 String var5 = var8.getString(var1);
                                 if ((ArrayList)var10.get(var5) == null) {
                                    var6 = new ArrayList();
                                    var10.put(var5, var6);
                                 }
                              }
                           } catch (Throwable var192) {
                              var10000 = var192;
                              var10001 = false;
                              break label1729;
                           }

                           try {
                              if (!var8.isNull(var1)) {
                                 String var195 = var8.getString(var1);
                                 if ((ArrayList)var9.get(var195) == null) {
                                    var194 = new ArrayList();
                                    var9.put(var195, var194);
                                 }
                              }
                           } catch (Throwable var191) {
                              var10000 = var191;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        try {
                           var8.moveToPosition(-1);
                           this.this$0.__fetchRelationshipWorkTagAsjavaLangString(var10);
                           this.this$0.__fetchRelationshipWorkProgressAsandroidxWorkData(var9);
                           var11 = new ArrayList(var8.getCount());
                        } catch (Throwable var187) {
                           var10000 = var187;
                           var10001 = false;
                           break label1729;
                        }

                        while(true) {
                           label1696: {
                              try {
                                 if (!var8.moveToNext()) {
                                    break;
                                 }

                                 if (!var8.isNull(var1)) {
                                    var194 = (ArrayList)var10.get(var8.getString(var1));
                                    break label1696;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1729;
                              }

                              var194 = null;
                           }

                           var6 = var194;
                           if (var194 == null) {
                              try {
                                 var6 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           label1687: {
                              try {
                                 if (!var8.isNull(var1)) {
                                    var194 = (ArrayList)var9.get(var8.getString(var1));
                                    break label1687;
                                 }
                              } catch (Throwable var188) {
                                 var10000 = var188;
                                 var10001 = false;
                                 break label1729;
                              }

                              var194 = null;
                           }

                           ArrayList var7 = var194;
                           if (var194 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var196 = new WorkSpec.WorkInfoPojo();
                              var196.id = var8.getString(var1);
                              var196.state = WorkTypeConverters.intToState(var8.getInt(var4));
                              var196.output = Data.fromByteArray(var8.getBlob(var3));
                              var196.runAttemptCount = var8.getInt(var2);
                              var196.tags = var6;
                              var196.progress = var7;
                              var11.add(var196);
                           } catch (Throwable var184) {
                              var10000 = var184;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        label1670:
                        try {
                           this.this$0.__db.setTransactionSuccessful();
                           break label1728;
                        } catch (Throwable var183) {
                           var10000 = var183;
                           var10001 = false;
                           break label1670;
                        }
                     }

                     var197 = var10000;

                     try {
                        var8.close();
                        throw var197;
                     } catch (Throwable var181) {
                        var10000 = var181;
                        var10001 = false;
                        break label1727;
                     }
                  }

                  label1666:
                  try {
                     var8.close();
                     break label1723;
                  } catch (Throwable var182) {
                     var10000 = var182;
                     var10001 = false;
                     break label1666;
                  }
               }

               var197 = var10000;
               this.this$0.__db.endTransaction();
               throw var197;
            }

            this.this$0.__db.endTransaction();
            return var11;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var3.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, var4);
   }

   public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForTag(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      InvalidationTracker var3 = this.__db.getInvalidationTracker();
      Callable var4 = new Callable<List<WorkSpec.WorkInfoPojo>>(this, var2) {
         final WorkSpecDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public List<WorkSpec.WorkInfoPojo> call() throws Exception {
            this.this$0.__db.beginTransaction();

            ArrayList var11;
            label1723: {
               Throwable var197;
               Throwable var10000;
               label1727: {
                  Cursor var8;
                  boolean var10001;
                  try {
                     var8 = DBUtil.query(this.this$0.__db, this.val$_statement, true, (CancellationSignal)null);
                  } catch (Throwable var193) {
                     var10000 = var193;
                     var10001 = false;
                     break label1727;
                  }

                  label1728: {
                     label1729: {
                        int var1;
                        int var2;
                        int var3;
                        int var4;
                        ArrayMap var9;
                        ArrayMap var10;
                        try {
                           var1 = CursorUtil.getColumnIndexOrThrow(var8, "id");
                           var2 = CursorUtil.getColumnIndexOrThrow(var8, "state");
                           var4 = CursorUtil.getColumnIndexOrThrow(var8, "output");
                           var3 = CursorUtil.getColumnIndexOrThrow(var8, "run_attempt_count");
                           var10 = new ArrayMap();
                           var9 = new ArrayMap();
                        } catch (Throwable var190) {
                           var10000 = var190;
                           var10001 = false;
                           break label1729;
                        }

                        ArrayList var195;
                        ArrayList var5;
                        while(true) {
                           try {
                              if (!var8.moveToNext()) {
                                 break;
                              }

                              if (!var8.isNull(var1)) {
                                 String var6 = var8.getString(var1);
                                 if ((ArrayList)var10.get(var6) == null) {
                                    var5 = new ArrayList();
                                    var10.put(var6, var5);
                                 }
                              }
                           } catch (Throwable var192) {
                              var10000 = var192;
                              var10001 = false;
                              break label1729;
                           }

                           try {
                              if (!var8.isNull(var1)) {
                                 String var194 = var8.getString(var1);
                                 if ((ArrayList)var9.get(var194) == null) {
                                    var195 = new ArrayList();
                                    var9.put(var194, var195);
                                 }
                              }
                           } catch (Throwable var191) {
                              var10000 = var191;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        try {
                           var8.moveToPosition(-1);
                           this.this$0.__fetchRelationshipWorkTagAsjavaLangString(var10);
                           this.this$0.__fetchRelationshipWorkProgressAsandroidxWorkData(var9);
                           var11 = new ArrayList(var8.getCount());
                        } catch (Throwable var187) {
                           var10000 = var187;
                           var10001 = false;
                           break label1729;
                        }

                        while(true) {
                           label1696: {
                              try {
                                 if (!var8.moveToNext()) {
                                    break;
                                 }

                                 if (!var8.isNull(var1)) {
                                    var5 = (ArrayList)var10.get(var8.getString(var1));
                                    break label1696;
                                 }
                              } catch (Throwable var189) {
                                 var10000 = var189;
                                 var10001 = false;
                                 break label1729;
                              }

                              var5 = null;
                           }

                           var195 = var5;
                           if (var5 == null) {
                              try {
                                 var195 = new ArrayList();
                              } catch (Throwable var186) {
                                 var10000 = var186;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           label1687: {
                              try {
                                 if (!var8.isNull(var1)) {
                                    var5 = (ArrayList)var9.get(var8.getString(var1));
                                    break label1687;
                                 }
                              } catch (Throwable var188) {
                                 var10000 = var188;
                                 var10001 = false;
                                 break label1729;
                              }

                              var5 = null;
                           }

                           ArrayList var7 = var5;
                           if (var5 == null) {
                              try {
                                 var7 = new ArrayList();
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 var10001 = false;
                                 break label1729;
                              }
                           }

                           try {
                              WorkSpec.WorkInfoPojo var196 = new WorkSpec.WorkInfoPojo();
                              var196.id = var8.getString(var1);
                              var196.state = WorkTypeConverters.intToState(var8.getInt(var2));
                              var196.output = Data.fromByteArray(var8.getBlob(var4));
                              var196.runAttemptCount = var8.getInt(var3);
                              var196.tags = var195;
                              var196.progress = var7;
                              var11.add(var196);
                           } catch (Throwable var184) {
                              var10000 = var184;
                              var10001 = false;
                              break label1729;
                           }
                        }

                        label1670:
                        try {
                           this.this$0.__db.setTransactionSuccessful();
                           break label1728;
                        } catch (Throwable var183) {
                           var10000 = var183;
                           var10001 = false;
                           break label1670;
                        }
                     }

                     var197 = var10000;

                     try {
                        var8.close();
                        throw var197;
                     } catch (Throwable var181) {
                        var10000 = var181;
                        var10001 = false;
                        break label1727;
                     }
                  }

                  label1666:
                  try {
                     var8.close();
                     break label1723;
                  } catch (Throwable var182) {
                     var10000 = var182;
                     var10001 = false;
                     break label1666;
                  }
               }

               var197 = var10000;
               this.this$0.__db.endTransaction();
               throw var197;
            }

            this.this$0.__db.endTransaction();
            return var11;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var3.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, var4);
   }

   public int incrementWorkSpecRunAttemptCount(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var3 = this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.acquire();
      if (var1 == null) {
         var3.bindNull(1);
      } else {
         var3.bindString(1, var1);
      }

      this.__db.beginTransaction();

      int var2;
      try {
         var2 = var3.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.release(var3);
      }

      return var2;
   }

   public void insertWorkSpec(WorkSpec var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfWorkSpec.insert((Object)var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public int markWorkSpecScheduled(String var1, long var2) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var5 = this.__preparedStmtOfMarkWorkSpecScheduled.acquire();
      var5.bindLong(1, var2);
      if (var1 == null) {
         var5.bindNull(2);
      } else {
         var5.bindString(2, var1);
      }

      this.__db.beginTransaction();

      int var4;
      try {
         var4 = var5.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfMarkWorkSpecScheduled.release(var5);
      }

      return var4;
   }

   public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.acquire();
      this.__db.beginTransaction();

      try {
         var2.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.release(var2);
      }

   }

   public int resetScheduledState() {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var3 = this.__preparedStmtOfResetScheduledState.acquire();
      this.__db.beginTransaction();

      int var1;
      try {
         var1 = var3.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfResetScheduledState.release(var3);
      }

      return var1;
   }

   public int resetWorkSpecRunAttemptCount(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var3 = this.__preparedStmtOfResetWorkSpecRunAttemptCount.acquire();
      if (var1 == null) {
         var3.bindNull(1);
      } else {
         var3.bindString(1, var1);
      }

      this.__db.beginTransaction();

      int var2;
      try {
         var2 = var3.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfResetWorkSpecRunAttemptCount.release(var3);
      }

      return var2;
   }

   public void setOutput(String var1, Data var2) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var3 = this.__preparedStmtOfSetOutput.acquire();
      byte[] var6 = Data.toByteArray(var2);
      if (var6 == null) {
         var3.bindNull(1);
      } else {
         var3.bindBlob(1, var6);
      }

      if (var1 == null) {
         var3.bindNull(2);
      } else {
         var3.bindString(2, var1);
      }

      this.__db.beginTransaction();

      try {
         var3.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfSetOutput.release(var3);
      }

   }

   public void setPeriodStartTime(String var1, long var2) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var4 = this.__preparedStmtOfSetPeriodStartTime.acquire();
      var4.bindLong(1, var2);
      if (var1 == null) {
         var4.bindNull(2);
      } else {
         var4.bindString(2, var1);
      }

      this.__db.beginTransaction();

      try {
         var4.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfSetPeriodStartTime.release(var4);
      }

   }

   public int setState(WorkInfo.State var1, String... var2) {
      this.__db.assertNotSuspendingTransaction();
      StringBuilder var6 = StringUtil.newStringBuilder();
      var6.append("UPDATE workspec SET state=");
      var6.append("?");
      var6.append(" WHERE id IN (");
      StringUtil.appendPlaceholders(var6, var2.length);
      var6.append(")");
      String var10 = var6.toString();
      SupportSQLiteStatement var11 = this.__db.compileStatement(var10);
      var11.bindLong(1, (long)WorkTypeConverters.stateToInt(var1));
      int var5 = var2.length;
      int var4 = 2;

      int var3;
      for(var3 = 0; var3 < var5; ++var3) {
         String var9 = var2[var3];
         if (var9 == null) {
            var11.bindNull(var4);
         } else {
            var11.bindString(var4, var9);
         }

         ++var4;
      }

      this.__db.beginTransaction();

      try {
         var3 = var11.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

      return var3;
   }
}
