package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.os.Build.VERSION;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ContentUriTriggers;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.model.WorkSpec;
import java.util.Iterator;

class SystemJobInfoConverter {
   static final String EXTRA_IS_PERIODIC = "EXTRA_IS_PERIODIC";
   static final String EXTRA_WORK_SPEC_ID = "EXTRA_WORK_SPEC_ID";
   private static final String TAG = Logger.tagWithPrefix("SystemJobInfoConverter");
   private final ComponentName mWorkServiceComponent;

   SystemJobInfoConverter(Context var1) {
      this.mWorkServiceComponent = new ComponentName(var1.getApplicationContext(), SystemJobService.class);
   }

   private static JobInfo.TriggerContentUri convertContentUriTrigger(ContentUriTriggers.Trigger var0) {
      byte var1 = var0.shouldTriggerForDescendants();
      return new JobInfo.TriggerContentUri(var0.getUri(), var1);
   }

   static int convertNetworkType(NetworkType var0) {
      int var1 = null.$SwitchMap$androidx$work$NetworkType[var0.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 5 && VERSION.SDK_INT >= 26) {
                     return 4;
                  }
               } else if (VERSION.SDK_INT >= 24) {
                  return 3;
               }

               Logger.get().debug(TAG, String.format("API version too low. Cannot convert network type value %s", var0));
               return 1;
            } else {
               return 2;
            }
         } else {
            return 1;
         }
      } else {
         return 0;
      }
   }

   JobInfo convert(WorkSpec var1, int var2) {
      Constraints var6 = var1.constraints;
      int var3 = convertNetworkType(var6.getRequiredNetworkType());
      PersistableBundle var7 = new PersistableBundle();
      var7.putString("EXTRA_WORK_SPEC_ID", var1.id);
      var7.putBoolean("EXTRA_IS_PERIODIC", var1.isPeriodic());
      JobInfo.Builder var10 = (new JobInfo.Builder(var2, this.mWorkServiceComponent)).setRequiredNetworkType(var3).setRequiresCharging(var6.requiresCharging()).setRequiresDeviceIdle(var6.requiresDeviceIdle()).setExtras(var7);
      if (!var6.requiresDeviceIdle()) {
         byte var9;
         if (var1.backoffPolicy == BackoffPolicy.LINEAR) {
            var9 = 0;
         } else {
            var9 = 1;
         }

         var10.setBackoffCriteria(var1.backoffDelayDuration, var9);
      }

      long var4 = Math.max(var1.calculateNextRunTime() - System.currentTimeMillis(), 0L);
      if (VERSION.SDK_INT <= 28) {
         var10.setMinimumLatency(var4);
      } else if (var4 > 0L) {
         var10.setMinimumLatency(var4);
      } else {
         var10.setImportantWhileForeground(true);
      }

      if (VERSION.SDK_INT >= 24 && var6.hasContentUriTriggers()) {
         Iterator var8 = var6.getContentUriTriggers().getTriggers().iterator();

         while(var8.hasNext()) {
            var10.addTriggerContentUri(convertContentUriTrigger((ContentUriTriggers.Trigger)var8.next()));
         }

         var10.setTriggerContentUpdateDelay(var6.getTriggerContentUpdateDelay());
         var10.setTriggerContentMaxDelay(var6.getTriggerMaxContentDelay());
      }

      var10.setPersisted(false);
      if (VERSION.SDK_INT >= 26) {
         var10.setRequiresBatteryNotLow(var6.requiresBatteryNotLow());
         var10.setRequiresStorageNotLow(var6.requiresStorageNotLow());
      }

      return var10.build();
   }
}
