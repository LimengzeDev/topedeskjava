package androidx.work.impl.background.greedy;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GreedyScheduler implements Scheduler, WorkConstraintsCallback, ExecutionListener {
   private static final String TAG = Logger.tagWithPrefix("GreedyScheduler");
   private List<WorkSpec> mConstrainedWorkSpecs = new ArrayList();
   private final Context mContext;
   private Boolean mIsMainProcess;
   private final Object mLock;
   private boolean mRegisteredExecutionListener;
   private final WorkConstraintsTracker mWorkConstraintsTracker;
   private final WorkManagerImpl mWorkManagerImpl;

   public GreedyScheduler(Context var1, WorkManagerImpl var2, WorkConstraintsTracker var3) {
      this.mContext = var1;
      this.mWorkManagerImpl = var2;
      this.mWorkConstraintsTracker = var3;
      this.mLock = new Object();
   }

   public GreedyScheduler(Context var1, TaskExecutor var2, WorkManagerImpl var3) {
      this.mContext = var1;
      this.mWorkManagerImpl = var3;
      this.mWorkConstraintsTracker = new WorkConstraintsTracker(var1, var2, this);
      this.mLock = new Object();
   }

   private String getProcessName() {
      int var1 = Process.myPid();
      ActivityManager var2 = (ActivityManager)this.mContext.getSystemService("activity");
      if (var2 != null) {
         List var4 = var2.getRunningAppProcesses();
         if (var4 != null && !var4.isEmpty()) {
            Iterator var5 = var4.iterator();

            while(var5.hasNext()) {
               ActivityManager.RunningAppProcessInfo var3 = (ActivityManager.RunningAppProcessInfo)var5.next();
               if (var3.pid == var1) {
                  return var3.processName;
               }
            }
         }
      }

      return null;
   }

   private void registerExecutionListenerIfNeeded() {
      if (!this.mRegisteredExecutionListener) {
         this.mWorkManagerImpl.getProcessor().addExecutionListener(this);
         this.mRegisteredExecutionListener = true;
      }

   }

   private void removeConstraintTrackingFor(String var1) {
      Object var4 = this.mLock;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label255: {
         int var3;
         try {
            var3 = this.mConstrainedWorkSpecs.size();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label255;
         }

         for(int var2 = 0; var2 < var3; ++var2) {
            try {
               if (((WorkSpec)this.mConstrainedWorkSpecs.get(var2)).id.equals(var1)) {
                  Logger.get().debug(TAG, String.format("Stopping tracking for %s", var1));
                  this.mConstrainedWorkSpecs.remove(var2);
                  this.mWorkConstraintsTracker.replace(this.mConstrainedWorkSpecs);
                  break;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label255;
            }
         }

         label233:
         try {
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label233;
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

   public void cancel(String var1) {
      if (this.mIsMainProcess == null) {
         this.mIsMainProcess = TextUtils.equals(this.mContext.getPackageName(), this.getProcessName());
      }

      if (!this.mIsMainProcess) {
         Logger.get().info(TAG, "Ignoring schedule request in non-main process");
      } else {
         this.registerExecutionListenerIfNeeded();
         Logger.get().debug(TAG, String.format("Cancelling work ID %s", var1));
         this.mWorkManagerImpl.stopWork(var1);
      }
   }

   public void onAllConstraintsMet(List<String> var1) {
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         String var2 = (String)var3.next();
         Logger.get().debug(TAG, String.format("Constraints met: Scheduling work ID %s", var2));
         this.mWorkManagerImpl.startWork(var2);
      }

   }

   public void onAllConstraintsNotMet(List<String> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         String var3 = (String)var2.next();
         Logger.get().debug(TAG, String.format("Constraints not met: Cancelling work ID %s", var3));
         this.mWorkManagerImpl.stopWork(var3);
      }

   }

   public void onExecuted(String var1, boolean var2) {
      this.removeConstraintTrackingFor(var1);
   }

   public void schedule(WorkSpec... var1) {
      if (this.mIsMainProcess == null) {
         this.mIsMainProcess = TextUtils.equals(this.mContext.getPackageName(), this.getProcessName());
      }

      if (!this.mIsMainProcess) {
         Logger.get().info(TAG, "Ignoring schedule request in non-main process");
      } else {
         this.registerExecutionListenerIfNeeded();
         ArrayList var5 = new ArrayList();
         ArrayList var4 = new ArrayList();
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            WorkSpec var6 = var1[var2];
            if (var6.state == WorkInfo.State.ENQUEUED && !var6.isPeriodic() && var6.initialDelay == 0L && !var6.isBackedOff()) {
               if (var6.hasConstraints()) {
                  if (VERSION.SDK_INT >= 23 && var6.constraints.requiresDeviceIdle()) {
                     Logger.get().debug(TAG, String.format("Ignoring WorkSpec %s, Requires device idle.", var6));
                  } else if (VERSION.SDK_INT >= 24 && var6.constraints.hasContentUriTriggers()) {
                     Logger.get().debug(TAG, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", var6));
                  } else {
                     var5.add(var6);
                     var4.add(var6.id);
                  }
               } else {
                  Logger.get().debug(TAG, String.format("Starting work for %s", var6.id));
                  this.mWorkManagerImpl.startWork(var6.id);
               }
            }
         }

         Object var19 = this.mLock;
         synchronized(var19){}

         Throwable var10000;
         boolean var10001;
         label296: {
            try {
               if (!var5.isEmpty()) {
                  Logger.get().debug(TAG, String.format("Starting tracking for [%s]", TextUtils.join(",", var4)));
                  this.mConstrainedWorkSpecs.addAll(var5);
                  this.mWorkConstraintsTracker.replace(this.mConstrainedWorkSpecs);
               }
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label296;
            }

            label293:
            try {
               return;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label293;
            }
         }

         while(true) {
            Throwable var20 = var10000;

            try {
               throw var20;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
