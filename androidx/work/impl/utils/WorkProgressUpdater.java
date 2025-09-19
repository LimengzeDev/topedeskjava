package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.ProgressUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

public class WorkProgressUpdater implements ProgressUpdater {
   static final String TAG = Logger.tagWithPrefix("WorkProgressUpdater");
   final TaskExecutor mTaskExecutor;
   final WorkDatabase mWorkDatabase;

   public WorkProgressUpdater(WorkDatabase var1, TaskExecutor var2) {
      this.mWorkDatabase = var1;
      this.mTaskExecutor = var2;
   }

   public ListenableFuture<Void> updateProgress(Context var1, UUID var2, Data var3) {
      SettableFuture var4 = SettableFuture.create();
      this.mTaskExecutor.executeOnBackgroundThread(new Runnable(this, var2, var3, var4) {
         final WorkProgressUpdater this$0;
         final Data val$data;
         final SettableFuture val$future;
         final UUID val$id;

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$data = var3;
            this.val$future = var4;
         }

         public void run() {
            String var1 = this.val$id.toString();
            Logger.get().debug(WorkProgressUpdater.TAG, String.format("Updating progress for %s (%s)", this.val$id, this.val$data));
            this.this$0.mWorkDatabase.beginTransaction();

            Throwable var10000;
            label329: {
               boolean var10001;
               WorkSpec var2;
               try {
                  var2 = this.this$0.mWorkDatabase.workSpecDao().getWorkSpec(var1);
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label329;
               }

               if (var2 != null) {
                  label318: {
                     try {
                        if (var2.state == WorkInfo.State.RUNNING) {
                           WorkProgress var46 = new WorkProgress(var1, this.val$data);
                           this.this$0.mWorkDatabase.workProgressDao().insert(var46);
                           break label318;
                        }
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label329;
                     }

                     try {
                        Logger.get().warning(WorkProgressUpdater.TAG, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", var1));
                     } catch (Throwable var42) {
                        var10000 = var42;
                        var10001 = false;
                        break label329;
                     }
                  }
               } else {
                  try {
                     Logger.get().warning(WorkProgressUpdater.TAG, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) does not exist.", var1));
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label329;
                  }
               }

               label309:
               try {
                  this.val$future.set((Object)null);
                  this.this$0.mWorkDatabase.setTransactionSuccessful();
                  return;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label309;
               }
            }

            Throwable var45 = var10000;

            try {
               Logger.get().error(WorkProgressUpdater.TAG, "Error updating Worker progress", var45);
               this.val$future.setException(var45);
            } finally {
               this.this$0.mWorkDatabase.endTransaction();
            }

         }
      });
      return var4;
   }
}
