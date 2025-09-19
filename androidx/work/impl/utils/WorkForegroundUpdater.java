package androidx.work.impl.utils;

import android.content.Context;
import android.content.Intent;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

public class WorkForegroundUpdater implements ForegroundUpdater {
   final ForegroundProcessor mForegroundProcessor;
   private final TaskExecutor mTaskExecutor;

   public WorkForegroundUpdater(ForegroundProcessor var1, TaskExecutor var2) {
      this.mForegroundProcessor = var1;
      this.mTaskExecutor = var2;
   }

   public ListenableFuture<Void> setForegroundAsync(Context var1, UUID var2, ForegroundInfo var3) {
      SettableFuture var4 = SettableFuture.create();
      this.mTaskExecutor.executeOnBackgroundThread(new Runnable(this, var4, var2, var3, var1) {
         final WorkForegroundUpdater this$0;
         final Context val$context;
         final ForegroundInfo val$foregroundInfo;
         final SettableFuture val$future;
         final UUID val$id;

         {
            this.this$0 = var1;
            this.val$future = var2;
            this.val$id = var3;
            this.val$foregroundInfo = var4;
            this.val$context = var5;
         }

         public void run() {
            try {
               if (!this.val$future.isCancelled()) {
                  String var1 = this.val$id.toString();
                  this.this$0.mForegroundProcessor.startForeground(var1, this.val$foregroundInfo);
                  Intent var4 = SystemForegroundDispatcher.createNotifyIntent(this.val$context, var1, this.val$foregroundInfo);
                  this.val$context.startService(var4);
               }

               this.val$future.set((Object)null);
            } catch (Throwable var3) {
               this.val$future.setException(var3);
               return;
            }

         }
      });
      return var4;
   }
}
