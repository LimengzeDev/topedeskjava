package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;

public class CommandHandler implements ExecutionListener {
   static final String ACTION_CONSTRAINTS_CHANGED = "ACTION_CONSTRAINTS_CHANGED";
   static final String ACTION_DELAY_MET = "ACTION_DELAY_MET";
   static final String ACTION_EXECUTION_COMPLETED = "ACTION_EXECUTION_COMPLETED";
   static final String ACTION_RESCHEDULE = "ACTION_RESCHEDULE";
   static final String ACTION_SCHEDULE_WORK = "ACTION_SCHEDULE_WORK";
   static final String ACTION_STOP_WORK = "ACTION_STOP_WORK";
   private static final String KEY_NEEDS_RESCHEDULE = "KEY_NEEDS_RESCHEDULE";
   private static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
   private static final String TAG = Logger.tagWithPrefix("CommandHandler");
   static final long WORK_PROCESSING_TIME_IN_MS = 600000L;
   private final Context mContext;
   private final Object mLock;
   private final Map<String, ExecutionListener> mPendingDelayMet;

   CommandHandler(Context var1) {
      this.mContext = var1;
      this.mPendingDelayMet = new HashMap();
      this.mLock = new Object();
   }

   static Intent createConstraintsChangedIntent(Context var0) {
      Intent var1 = new Intent(var0, SystemAlarmService.class);
      var1.setAction("ACTION_CONSTRAINTS_CHANGED");
      return var1;
   }

   static Intent createDelayMetIntent(Context var0, String var1) {
      Intent var2 = new Intent(var0, SystemAlarmService.class);
      var2.setAction("ACTION_DELAY_MET");
      var2.putExtra("KEY_WORKSPEC_ID", var1);
      return var2;
   }

   static Intent createExecutionCompletedIntent(Context var0, String var1, boolean var2) {
      Intent var3 = new Intent(var0, SystemAlarmService.class);
      var3.setAction("ACTION_EXECUTION_COMPLETED");
      var3.putExtra("KEY_WORKSPEC_ID", var1);
      var3.putExtra("KEY_NEEDS_RESCHEDULE", var2);
      return var3;
   }

   static Intent createRescheduleIntent(Context var0) {
      Intent var1 = new Intent(var0, SystemAlarmService.class);
      var1.setAction("ACTION_RESCHEDULE");
      return var1;
   }

   static Intent createScheduleWorkIntent(Context var0, String var1) {
      Intent var2 = new Intent(var0, SystemAlarmService.class);
      var2.setAction("ACTION_SCHEDULE_WORK");
      var2.putExtra("KEY_WORKSPEC_ID", var1);
      return var2;
   }

   static Intent createStopWorkIntent(Context var0, String var1) {
      Intent var2 = new Intent(var0, SystemAlarmService.class);
      var2.setAction("ACTION_STOP_WORK");
      var2.putExtra("KEY_WORKSPEC_ID", var1);
      return var2;
   }

   private void handleConstraintsChanged(Intent var1, int var2, SystemAlarmDispatcher var3) {
      Logger.get().debug(TAG, String.format("Handling constraints changed %s", var1));
      (new ConstraintsCommandHandler(this.mContext, var2, var3)).handleConstraintsChanged();
   }

   private void handleDelayMet(Intent var1, int var2, SystemAlarmDispatcher var3) {
      Bundle var4 = var1.getExtras();
      Object var27 = this.mLock;
      synchronized(var27){}

      Throwable var10000;
      boolean var10001;
      label195: {
         label189: {
            String var5;
            String var29;
            try {
               var29 = var4.getString("KEY_WORKSPEC_ID");
               Logger var6 = Logger.get();
               var5 = TAG;
               var6.debug(var5, String.format("Handing delay met for %s", var29));
               if (!this.mPendingDelayMet.containsKey(var29)) {
                  DelayMetCommandHandler var30 = new DelayMetCommandHandler(this.mContext, var2, var29, var3);
                  this.mPendingDelayMet.put(var29, var30);
                  var30.handleProcessWork();
                  break label189;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label195;
            }

            try {
               Logger.get().debug(var5, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", var29));
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label195;
            }
         }

         label180:
         try {
            return;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label180;
         }
      }

      while(true) {
         Throwable var28 = var10000;

         try {
            throw var28;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            continue;
         }
      }
   }

   private void handleExecutionCompleted(Intent var1, int var2) {
      Bundle var4 = var1.getExtras();
      String var5 = var4.getString("KEY_WORKSPEC_ID");
      boolean var3 = var4.getBoolean("KEY_NEEDS_RESCHEDULE");
      Logger.get().debug(TAG, String.format("Handling onExecutionCompleted %s, %s", var1, var2));
      this.onExecuted(var5, var3);
   }

   private void handleReschedule(Intent var1, int var2, SystemAlarmDispatcher var3) {
      Logger.get().debug(TAG, String.format("Handling reschedule %s, %s", var1, var2));
      var3.getWorkManager().rescheduleEligibleWork();
   }

   private void handleScheduleWorkIntent(Intent var1, int var2, SystemAlarmDispatcher var3) {
      String var6 = var1.getExtras().getString("KEY_WORKSPEC_ID");
      Logger var51 = Logger.get();
      String var7 = TAG;
      var51.debug(var7, String.format("Handling schedule work for %s", var6));
      WorkDatabase var52 = var3.getWorkManager().getWorkDatabase();
      var52.beginTransaction();

      Throwable var10000;
      label415: {
         WorkSpec var8;
         boolean var10001;
         try {
            var8 = var52.workSpecDao().getWorkSpec(var6);
         } catch (Throwable var49) {
            var10000 = var49;
            var10001 = false;
            break label415;
         }

         if (var8 == null) {
            label385: {
               try {
                  Logger var55 = Logger.get();
                  StringBuilder var59 = new StringBuilder();
                  var59.append("Skipping scheduling ");
                  var59.append(var6);
                  var59.append(" because it's no longer in the DB");
                  var55.warning(var7, var59.toString());
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label385;
               }

               var52.endTransaction();
               return;
            }
         } else {
            label417: {
               label416: {
                  try {
                     if (var8.state.isFinished()) {
                        Logger var58 = Logger.get();
                        StringBuilder var53 = new StringBuilder();
                        var53.append("Skipping scheduling ");
                        var53.append(var6);
                        var53.append("because it is finished.");
                        var58.warning(var7, var53.toString());
                        break label416;
                     }
                  } catch (Throwable var50) {
                     var10000 = var50;
                     var10001 = false;
                     break label417;
                  }

                  label418: {
                     long var4;
                     try {
                        var4 = var8.calculateNextRunTime();
                        if (!var8.hasConstraints()) {
                           Logger.get().debug(var7, String.format("Setting up Alarms for %s at %s", var6, var4));
                           Alarms.setAlarm(this.mContext, var3.getWorkManager(), var6, var4);
                           break label418;
                        }
                     } catch (Throwable var48) {
                        var10000 = var48;
                        var10001 = false;
                        break label417;
                     }

                     try {
                        Logger.get().debug(var7, String.format("Opportunistically setting an alarm for %s at %s", var6, var4));
                        Alarms.setAlarm(this.mContext, var3.getWorkManager(), var6, var4);
                        Intent var56 = createConstraintsChangedIntent(this.mContext);
                        SystemAlarmDispatcher.AddRunnable var57 = new SystemAlarmDispatcher.AddRunnable(var3, var56, var2);
                        var3.postOnMainThread(var57);
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label417;
                     }
                  }

                  try {
                     var52.setTransactionSuccessful();
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label417;
                  }

                  var52.endTransaction();
                  return;
               }

               var52.endTransaction();
               return;
            }
         }
      }

      Throwable var54 = var10000;
      var52.endTransaction();
      throw var54;
   }

   private void handleStopWork(Intent var1, SystemAlarmDispatcher var2) {
      String var3 = var1.getExtras().getString("KEY_WORKSPEC_ID");
      Logger.get().debug(TAG, String.format("Handing stopWork work for %s", var3));
      var2.getWorkManager().stopWork(var3);
      Alarms.cancelAlarm(this.mContext, var2.getWorkManager(), var3);
      var2.onExecuted(var3, false);
   }

   private static boolean hasKeys(Bundle var0, String... var1) {
      if (var0 != null && !var0.isEmpty()) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (var0.get(var1[var2]) == null) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   boolean hasPendingCommands() {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (!this.mPendingDelayMet.isEmpty()) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void onExecuted(String var1, boolean var2) {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label176: {
         ExecutionListener var4;
         try {
            var4 = (ExecutionListener)this.mPendingDelayMet.remove(var1);
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label176;
         }

         if (var4 != null) {
            try {
               var4.onExecuted(var1, var2);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   void onHandleIntent(Intent var1, int var2, SystemAlarmDispatcher var3) {
      String var4 = var1.getAction();
      if ("ACTION_CONSTRAINTS_CHANGED".equals(var4)) {
         this.handleConstraintsChanged(var1, var2, var3);
      } else if ("ACTION_RESCHEDULE".equals(var4)) {
         this.handleReschedule(var1, var2, var3);
      } else if (!hasKeys(var1.getExtras(), "KEY_WORKSPEC_ID")) {
         Logger.get().error(TAG, String.format("Invalid request for %s, requires %s.", var4, "KEY_WORKSPEC_ID"));
      } else if ("ACTION_SCHEDULE_WORK".equals(var4)) {
         this.handleScheduleWorkIntent(var1, var2, var3);
      } else if ("ACTION_DELAY_MET".equals(var4)) {
         this.handleDelayMet(var1, var2, var3);
      } else if ("ACTION_STOP_WORK".equals(var4)) {
         this.handleStopWork(var1, var3);
      } else if ("ACTION_EXECUTION_COMPLETED".equals(var4)) {
         this.handleExecutionCompleted(var1, var2);
      } else {
         Logger.get().warning(TAG, String.format("Ignoring intent %s", var1));
      }

   }
}
