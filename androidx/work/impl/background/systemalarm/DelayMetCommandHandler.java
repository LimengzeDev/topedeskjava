package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import java.util.Collections;
import java.util.List;

public class DelayMetCommandHandler implements WorkConstraintsCallback, ExecutionListener, WorkTimer.TimeLimitExceededListener {
   private static final int STATE_INITIAL = 0;
   private static final int STATE_START_REQUESTED = 1;
   private static final int STATE_STOP_REQUESTED = 2;
   private static final String TAG = Logger.tagWithPrefix("DelayMetCommandHandler");
   private final Context mContext;
   private int mCurrentState;
   private final SystemAlarmDispatcher mDispatcher;
   private boolean mHasConstraints;
   private final Object mLock;
   private final int mStartId;
   private PowerManager.WakeLock mWakeLock;
   private final WorkConstraintsTracker mWorkConstraintsTracker;
   private final String mWorkSpecId;

   DelayMetCommandHandler(Context var1, int var2, String var3, SystemAlarmDispatcher var4) {
      this.mContext = var1;
      this.mStartId = var2;
      this.mDispatcher = var4;
      this.mWorkSpecId = var3;
      this.mWorkConstraintsTracker = new WorkConstraintsTracker(var1, var4.getTaskExecutor(), this);
      this.mHasConstraints = false;
      this.mCurrentState = 0;
      this.mLock = new Object();
   }

   private void cleanUp() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label186: {
         PowerManager.WakeLock var2;
         try {
            this.mWorkConstraintsTracker.reset();
            this.mDispatcher.getWorkTimer().stopTimer(this.mWorkSpecId);
            var2 = this.mWakeLock;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label186;
         }

         if (var2 != null) {
            try {
               if (var2.isHeld()) {
                  Logger.get().debug(TAG, String.format("Releasing wakelock %s for WorkSpec %s", this.mWakeLock, this.mWorkSpecId));
                  this.mWakeLock.release();
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label186;
            }
         }

         label175:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label175;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   private void stopWork() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label302: {
         label306: {
            String var2;
            label308: {
               try {
                  if (this.mCurrentState < 2) {
                     this.mCurrentState = 2;
                     Logger var3 = Logger.get();
                     var2 = TAG;
                     var3.debug(var2, String.format("Stopping work for WorkSpec %s", this.mWorkSpecId));
                     Intent var38 = CommandHandler.createStopWorkIntent(this.mContext, this.mWorkSpecId);
                     SystemAlarmDispatcher var4 = this.mDispatcher;
                     SystemAlarmDispatcher.AddRunnable var5 = new SystemAlarmDispatcher.AddRunnable(var4, var38, this.mStartId);
                     var4.postOnMainThread(var5);
                     if (!this.mDispatcher.getProcessor().isEnqueued(this.mWorkSpecId)) {
                        break label308;
                     }

                     Logger.get().debug(var2, String.format("WorkSpec %s needs to be rescheduled", this.mWorkSpecId));
                     Intent var40 = CommandHandler.createScheduleWorkIntent(this.mContext, this.mWorkSpecId);
                     SystemAlarmDispatcher var39 = this.mDispatcher;
                     SystemAlarmDispatcher.AddRunnable var36 = new SystemAlarmDispatcher.AddRunnable(var39, var40, this.mStartId);
                     var39.postOnMainThread(var36);
                     break label306;
                  }
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label302;
               }

               try {
                  Logger.get().debug(TAG, String.format("Already stopped work for %s", this.mWorkSpecId));
                  break label306;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label302;
               }
            }

            try {
               Logger.get().debug(var2, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.mWorkSpecId));
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label302;
            }
         }

         label285:
         try {
            return;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label285;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            continue;
         }
      }
   }

   void handleProcessWork() {
      this.mWakeLock = WakeLocks.newWakeLock(this.mContext, String.format("%s (%s)", this.mWorkSpecId, this.mStartId));
      Logger var3 = Logger.get();
      String var2 = TAG;
      var3.debug(var2, String.format("Acquiring wakelock %s for WorkSpec %s", this.mWakeLock, this.mWorkSpecId));
      this.mWakeLock.acquire();
      WorkSpec var4 = this.mDispatcher.getWorkManager().getWorkDatabase().workSpecDao().getWorkSpec(this.mWorkSpecId);
      if (var4 == null) {
         this.stopWork();
      } else {
         boolean var1 = var4.hasConstraints();
         this.mHasConstraints = var1;
         if (!var1) {
            Logger.get().debug(var2, String.format("No constraints for %s", this.mWorkSpecId));
            this.onAllConstraintsMet(Collections.singletonList(this.mWorkSpecId));
         } else {
            this.mWorkConstraintsTracker.replace(Collections.singletonList(var4));
         }

      }
   }

   public void onAllConstraintsMet(List<String> var1) {
      if (var1.contains(this.mWorkSpecId)) {
         Object var2 = this.mLock;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label322: {
            label321: {
               label331: {
                  try {
                     if (this.mCurrentState != 0) {
                        break label331;
                     }

                     this.mCurrentState = 1;
                     Logger.get().debug(TAG, String.format("onAllConstraintsMet for %s", this.mWorkSpecId));
                     if (this.mDispatcher.getProcessor().startWork(this.mWorkSpecId)) {
                        this.mDispatcher.getWorkTimer().startTimer(this.mWorkSpecId, 600000L, this);
                        break label321;
                     }
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label322;
                  }

                  try {
                     this.cleanUp();
                     break label321;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label322;
                  }
               }

               try {
                  Logger.get().debug(TAG, String.format("Already started work for %s", this.mWorkSpecId));
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label322;
               }
            }

            label306:
            try {
               return;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               break label306;
            }
         }

         while(true) {
            Throwable var33 = var10000;

            try {
               throw var33;
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void onAllConstraintsNotMet(List<String> var1) {
      this.stopWork();
   }

   public void onExecuted(String var1, boolean var2) {
      Logger.get().debug(TAG, String.format("onExecuted %s, %s", var1, var2));
      this.cleanUp();
      Intent var3;
      SystemAlarmDispatcher var4;
      if (var2) {
         var3 = CommandHandler.createScheduleWorkIntent(this.mContext, this.mWorkSpecId);
         var4 = this.mDispatcher;
         var4.postOnMainThread(new SystemAlarmDispatcher.AddRunnable(var4, var3, this.mStartId));
      }

      if (this.mHasConstraints) {
         var3 = CommandHandler.createConstraintsChangedIntent(this.mContext);
         var4 = this.mDispatcher;
         var4.postOnMainThread(new SystemAlarmDispatcher.AddRunnable(var4, var3, this.mStartId));
      }

   }

   public void onTimeLimitExceeded(String var1) {
      Logger.get().debug(TAG, String.format("Exceeded time limits on execution for %s", var1));
      this.stopWork();
   }
}
