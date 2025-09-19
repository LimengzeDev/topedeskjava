package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

public class IdGenerator {
   public static final int INITIAL_ID = 0;
   public static final String NEXT_ALARM_MANAGER_ID_KEY = "next_alarm_manager_id";
   public static final String NEXT_JOB_SCHEDULER_ID_KEY = "next_job_scheduler_id";
   public static final String PREFERENCE_FILE_KEY = "androidx.work.util.id";
   private final WorkDatabase mWorkDatabase;

   public IdGenerator(WorkDatabase var1) {
      this.mWorkDatabase = var1;
   }

   public static void migrateLegacyIdGenerator(Context var0, SupportSQLiteDatabase var1) {
      SharedPreferences var6 = var0.getSharedPreferences("androidx.work.util.id", 0);
      if (var6.contains("next_job_scheduler_id") || var6.contains("next_job_scheduler_id")) {
         int var2 = var6.getInt("next_job_scheduler_id", 0);
         int var3 = var6.getInt("next_alarm_manager_id", 0);
         var1.beginTransaction();

         try {
            var1.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", var2});
            var1.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", var3});
            var6.edit().clear().apply();
            var1.setTransactionSuccessful();
         } finally {
            var1.endTransaction();
         }
      }

   }

   private int nextId(String var1) {
      this.mWorkDatabase.beginTransaction();

      int var2;
      label142: {
         Throwable var10000;
         label147: {
            boolean var10001;
            Long var4;
            try {
               var4 = this.mWorkDatabase.preferenceDao().getLongValue(var1);
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label147;
            }

            int var3 = 0;
            if (var4 != null) {
               try {
                  var2 = var4.intValue();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label147;
               }
            } else {
               var2 = 0;
            }

            if (var2 != Integer.MAX_VALUE) {
               var3 = var2 + 1;
            }

            label133:
            try {
               this.update(var1, var3);
               this.mWorkDatabase.setTransactionSuccessful();
               break label142;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label133;
            }
         }

         Throwable var17 = var10000;
         this.mWorkDatabase.endTransaction();
         throw var17;
      }

      this.mWorkDatabase.endTransaction();
      return var2;
   }

   private void update(String var1, int var2) {
      this.mWorkDatabase.preferenceDao().insertPreference(new Preference(var1, (long)var2));
   }

   public int nextAlarmManagerId() {
      // $FF: Couldn't be decompiled
   }

   public int nextJobSchedulerIdWithRange(int var1, int var2) {
      Class var4 = IdGenerator.class;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label203: {
         int var3;
         try {
            var3 = this.nextId("next_job_scheduler_id");
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label203;
         }

         if (var3 >= var1 && var3 <= var2) {
            var1 = var3;
         } else {
            try {
               this.update("next_job_scheduler_id", var1 + 1);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label203;
            }
         }

         label188:
         try {
            return var1;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label188;
         }
      }

      while(true) {
         Throwable var5 = var10000;

         try {
            throw var5;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            continue;
         }
      }
   }
}
