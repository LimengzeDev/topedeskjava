package androidx.work.impl;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmScheduler;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.Iterator;
import java.util.List;

public class Schedulers {
   public static final String GCM_SCHEDULER = "androidx.work.impl.background.gcm.GcmScheduler";
   private static final String TAG = Logger.tagWithPrefix("Schedulers");

   private Schedulers() {
   }

   static Scheduler createBestAvailableBackgroundScheduler(Context var0, WorkManagerImpl var1) {
      Object var3;
      if (VERSION.SDK_INT >= 23) {
         var3 = new SystemJobScheduler(var0, var1);
         PackageManagerHelper.setComponentEnabled(var0, SystemJobService.class, true);
         Logger.get().debug(TAG, "Created SystemJobScheduler and enabled SystemJobService");
      } else {
         Scheduler var2 = tryCreateGcmBasedScheduler(var0);
         var3 = var2;
         if (var2 == null) {
            var3 = new SystemAlarmScheduler(var0);
            PackageManagerHelper.setComponentEnabled(var0, SystemAlarmService.class, true);
            Logger.get().debug(TAG, "Created SystemAlarmScheduler");
         }
      }

      return (Scheduler)var3;
   }

   public static void schedule(Configuration var0, WorkDatabase var1, List<Scheduler> var2) {
      if (var2 != null && var2.size() != 0) {
         WorkSpecDao var5 = var1.workSpecDao();
         var1.beginTransaction();

         List var6;
         label304: {
            Throwable var10000;
            label311: {
               boolean var10001;
               try {
                  var6 = var5.getEligibleWorkForScheduling(var0.getMaxSchedulerLimit());
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label311;
               }

               if (var6 != null) {
                  label298: {
                     long var3;
                     Iterator var27;
                     try {
                        if (var6.size() <= 0) {
                           break label298;
                        }

                        var3 = System.currentTimeMillis();
                        var27 = var6.iterator();
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label311;
                     }

                     while(true) {
                        try {
                           if (!var27.hasNext()) {
                              break;
                           }

                           var5.markWorkSpecScheduled(((WorkSpec)var27.next()).id, var3);
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break label311;
                        }
                     }
                  }
               }

               label287:
               try {
                  var1.setTransactionSuccessful();
                  break label304;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label287;
               }
            }

            Throwable var28 = var10000;
            var1.endTransaction();
            throw var28;
         }

         var1.endTransaction();
         if (var6 != null && var6.size() > 0) {
            WorkSpec[] var29 = (WorkSpec[])var6.toArray(new WorkSpec[0]);
            Iterator var30 = var2.iterator();

            while(var30.hasNext()) {
               ((Scheduler)var30.next()).schedule(var29);
            }
         }

      }
   }

   private static Scheduler tryCreateGcmBasedScheduler(Context var0) {
      try {
         Scheduler var3 = (Scheduler)Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(var0);
         Logger.get().debug(TAG, String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler"));
         return var3;
      } catch (Throwable var2) {
         Logger.get().debug(TAG, "Unable to create GCM Scheduler", var2);
         return null;
      }
   }
}
