package androidx.work.impl.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build.VERSION;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabasePathHelper;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ForceStopRunnable implements Runnable {
   static final String ACTION_FORCE_STOP_RESCHEDULE = "ACTION_FORCE_STOP_RESCHEDULE";
   private static final int ALARM_ID = -1;
   private static final String TAG = Logger.tagWithPrefix("ForceStopRunnable");
   private static final long TEN_YEARS;
   private final Context mContext;
   private final WorkManagerImpl mWorkManager;

   static {
      TEN_YEARS = TimeUnit.DAYS.toMillis(3650L);
   }

   public ForceStopRunnable(Context var1, WorkManagerImpl var2) {
      this.mContext = var1.getApplicationContext();
      this.mWorkManager = var2;
   }

   static Intent getIntent(Context var0) {
      Intent var1 = new Intent();
      var1.setComponent(new ComponentName(var0, BroadcastReceiver.class));
      var1.setAction("ACTION_FORCE_STOP_RESCHEDULE");
      return var1;
   }

   private static PendingIntent getPendingIntent(Context var0, int var1) {
      return PendingIntent.getBroadcast(var0, -1, getIntent(var0), var1);
   }

   static void setAlarm(Context var0) {
      AlarmManager var3 = (AlarmManager)var0.getSystemService("alarm");
      PendingIntent var4 = getPendingIntent(var0, 134217728);
      long var1 = System.currentTimeMillis() + TEN_YEARS;
      if (var3 != null) {
         if (VERSION.SDK_INT >= 19) {
            var3.setExact(0, var1, var4);
         } else {
            var3.set(0, var1, var4);
         }
      }

   }

   public boolean cleanUp() {
      if (VERSION.SDK_INT >= 23) {
         SystemJobScheduler.cancelInvalidJobs(this.mContext);
      }

      WorkDatabase var2 = this.mWorkManager.getWorkDatabase();
      WorkSpecDao var4 = var2.workSpecDao();
      WorkProgressDao var3 = var2.workProgressDao();
      var2.beginTransaction();

      boolean var1;
      label342: {
         Throwable var10000;
         label348: {
            List var5;
            boolean var10001;
            try {
               var5 = var4.getRunningWork();
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label348;
            }

            label337: {
               label336: {
                  if (var5 != null) {
                     try {
                        if (!var5.isEmpty()) {
                           break label336;
                        }
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label348;
                     }
                  }

                  var1 = false;
                  break label337;
               }

               var1 = true;
            }

            if (var1) {
               Iterator var6;
               try {
                  var6 = var5.iterator();
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label348;
               }

               while(true) {
                  try {
                     if (!var6.hasNext()) {
                        break;
                     }

                     WorkSpec var38 = (WorkSpec)var6.next();
                     var4.setState(WorkInfo.State.ENQUEUED, var38.id);
                     var4.markWorkSpecScheduled(var38.id, -1L);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label348;
                  }
               }
            }

            label318:
            try {
               var3.deleteAll();
               var2.setTransactionSuccessful();
               break label342;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label318;
            }
         }

         Throwable var37 = var10000;
         var2.endTransaction();
         throw var37;
      }

      var2.endTransaction();
      return var1;
   }

   public boolean isForceStopped() {
      if (getPendingIntent(this.mContext, 536870912) == null) {
         setAlarm(this.mContext);
         return true;
      } else {
         return false;
      }
   }

   public void run() {
      WorkDatabasePathHelper.migrateDatabase(this.mContext);
      Logger var2 = Logger.get();
      String var3 = TAG;
      var2.debug(var3, "Performing cleanup operations.");

      Object var16;
      label71: {
         SQLiteCantOpenDatabaseException var18;
         label70: {
            SQLiteDatabaseCorruptException var17;
            label69: {
               SQLiteAccessPermException var10000;
               label76: {
                  boolean var10001;
                  label77: {
                     boolean var1;
                     try {
                        var1 = this.cleanUp();
                        if (this.shouldRescheduleWorkers()) {
                           Logger.get().debug(var3, "Rescheduling Workers.");
                           this.mWorkManager.rescheduleEligibleWork();
                           this.mWorkManager.getPreferenceUtils().setNeedsReschedule(false);
                           break label77;
                        }
                     } catch (SQLiteCantOpenDatabaseException var13) {
                        var18 = var13;
                        var10001 = false;
                        break label70;
                     } catch (SQLiteDatabaseCorruptException var14) {
                        var17 = var14;
                        var10001 = false;
                        break label69;
                     } catch (SQLiteAccessPermException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label76;
                     }

                     try {
                        if (this.isForceStopped()) {
                           Logger.get().debug(var3, "Application was force-stopped, rescheduling.");
                           this.mWorkManager.rescheduleEligibleWork();
                           break label77;
                        }
                     } catch (SQLiteCantOpenDatabaseException var10) {
                        var18 = var10;
                        var10001 = false;
                        break label70;
                     } catch (SQLiteDatabaseCorruptException var11) {
                        var17 = var11;
                        var10001 = false;
                        break label69;
                     } catch (SQLiteAccessPermException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label76;
                     }

                     if (var1) {
                        try {
                           Logger.get().debug(var3, "Found unfinished work, scheduling it.");
                           Schedulers.schedule(this.mWorkManager.getConfiguration(), this.mWorkManager.getWorkDatabase(), this.mWorkManager.getSchedulers());
                        } catch (SQLiteCantOpenDatabaseException var7) {
                           var18 = var7;
                           var10001 = false;
                           break label70;
                        } catch (SQLiteDatabaseCorruptException var8) {
                           var17 = var8;
                           var10001 = false;
                           break label69;
                        } catch (SQLiteAccessPermException var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label76;
                        }
                     }
                  }

                  try {
                     this.mWorkManager.onForceStopRunnableCompleted();
                     return;
                  } catch (SQLiteCantOpenDatabaseException var4) {
                     var18 = var4;
                     var10001 = false;
                     break label70;
                  } catch (SQLiteDatabaseCorruptException var5) {
                     var17 = var5;
                     var10001 = false;
                     break label69;
                  } catch (SQLiteAccessPermException var6) {
                     var10000 = var6;
                     var10001 = false;
                  }
               }

               var16 = var10000;
               break label71;
            }

            var16 = var17;
            break label71;
         }

         var16 = var18;
      }

      Logger.get().error(TAG, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", (Throwable)var16);
      throw new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", (Throwable)var16);
   }

   boolean shouldRescheduleWorkers() {
      return this.mWorkManager.getPreferenceUtils().getNeedsReschedule();
   }

   public static class BroadcastReceiver extends android.content.BroadcastReceiver {
      private static final String TAG = Logger.tagWithPrefix("ForceStopRunnable$Rcvr");

      public void onReceive(Context var1, Intent var2) {
         if (var2 != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(var2.getAction())) {
            Logger.get().verbose(TAG, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.setAlarm(var1);
         }

      }
   }
}
