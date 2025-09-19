package androidx.work.impl.utils.taskexecutor;

import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

public interface TaskExecutor {
   void executeOnBackgroundThread(Runnable var1);

   SerialExecutor getBackgroundExecutor();

   Executor getMainThreadExecutor();

   void postToMainThread(Runnable var1);
}
