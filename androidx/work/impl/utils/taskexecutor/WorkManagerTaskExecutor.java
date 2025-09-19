package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

public class WorkManagerTaskExecutor implements TaskExecutor {
   private final SerialExecutor mBackgroundExecutor;
   private final Executor mMainThreadExecutor = new Executor(this) {
      final WorkManagerTaskExecutor this$0;

      {
         this.this$0 = var1;
      }

      public void execute(Runnable var1) {
         this.this$0.postToMainThread(var1);
      }
   };
   private final Handler mMainThreadHandler = new Handler(Looper.getMainLooper());

   public WorkManagerTaskExecutor(Executor var1) {
      this.mBackgroundExecutor = new SerialExecutor(var1);
   }

   public void executeOnBackgroundThread(Runnable var1) {
      this.mBackgroundExecutor.execute(var1);
   }

   public SerialExecutor getBackgroundExecutor() {
      return this.mBackgroundExecutor;
   }

   public Executor getMainThreadExecutor() {
      return this.mMainThreadExecutor;
   }

   public void postToMainThread(Runnable var1) {
      this.mMainThreadHandler.post(var1);
   }
}
