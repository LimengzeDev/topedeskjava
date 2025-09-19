package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.ListenableFuture;

public abstract class Worker extends ListenableWorker {
   SettableFuture<ListenableWorker.Result> mFuture;

   public Worker(Context var1, WorkerParameters var2) {
      super(var1, var2);
   }

   public abstract ListenableWorker.Result doWork();

   public final ListenableFuture<ListenableWorker.Result> startWork() {
      this.mFuture = SettableFuture.create();
      this.getBackgroundExecutor().execute(new Runnable(this) {
         final Worker this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            try {
               ListenableWorker.Result var1 = this.this$0.doWork();
               this.this$0.mFuture.set(var1);
            } catch (Throwable var3) {
               this.this$0.mFuture.setException(var3);
               return;
            }

         }
      });
      return this.mFuture;
   }
}
