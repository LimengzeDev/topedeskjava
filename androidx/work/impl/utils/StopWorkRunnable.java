package androidx.work.impl.utils;

import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpecDao;

public class StopWorkRunnable implements Runnable {
   private static final String TAG = Logger.tagWithPrefix("StopWorkRunnable");
   private final boolean mStopInForeground;
   private final WorkManagerImpl mWorkManagerImpl;
   private final String mWorkSpecId;

   public StopWorkRunnable(WorkManagerImpl var1, String var2, boolean var3) {
      this.mWorkManagerImpl = var1;
      this.mWorkSpecId = var2;
      this.mStopInForeground = var3;
   }

   public void run() {
      WorkDatabase var2 = this.mWorkManagerImpl.getWorkDatabase();
      Processor var4 = this.mWorkManagerImpl.getProcessor();
      WorkSpecDao var3 = var2.workSpecDao();
      var2.beginTransaction();

      label203: {
         Throwable var10000;
         label202: {
            boolean var1;
            boolean var10001;
            label208: {
               try {
                  var1 = var4.isEnqueuedInForeground(this.mWorkSpecId);
                  if (this.mStopInForeground) {
                     var1 = this.mWorkManagerImpl.getProcessor().stopForegroundWork(this.mWorkSpecId);
                     break label208;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label202;
               }

               if (!var1) {
                  try {
                     if (var3.getState(this.mWorkSpecId) == WorkInfo.State.RUNNING) {
                        var3.setState(WorkInfo.State.ENQUEUED, this.mWorkSpecId);
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label202;
                  }
               }

               try {
                  var1 = this.mWorkManagerImpl.getProcessor().stopWork(this.mWorkSpecId);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label202;
               }
            }

            label189:
            try {
               Logger.get().debug(TAG, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.mWorkSpecId, var1));
               var2.setTransactionSuccessful();
               break label203;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label189;
            }
         }

         Throwable var25 = var10000;
         var2.endTransaction();
         throw var25;
      }

      var2.endTransaction();
   }
}
