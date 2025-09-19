package androidx.work;

import android.app.PendingIntent;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.work.impl.WorkManagerImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public abstract class WorkManager {
   protected WorkManager() {
   }

   @Deprecated
   public static WorkManager getInstance() {
      WorkManagerImpl var0 = WorkManagerImpl.getInstance();
      if (var0 != null) {
         return var0;
      } else {
         throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
      }
   }

   public static WorkManager getInstance(Context var0) {
      return WorkManagerImpl.getInstance(var0);
   }

   public static void initialize(Context var0, Configuration var1) {
      WorkManagerImpl.initialize(var0, var1);
   }

   public final WorkContinuation beginUniqueWork(String var1, ExistingWorkPolicy var2, OneTimeWorkRequest var3) {
      return this.beginUniqueWork(var1, var2, Collections.singletonList(var3));
   }

   public abstract WorkContinuation beginUniqueWork(String var1, ExistingWorkPolicy var2, List<OneTimeWorkRequest> var3);

   public final WorkContinuation beginWith(OneTimeWorkRequest var1) {
      return this.beginWith(Collections.singletonList(var1));
   }

   public abstract WorkContinuation beginWith(List<OneTimeWorkRequest> var1);

   public abstract Operation cancelAllWork();

   public abstract Operation cancelAllWorkByTag(String var1);

   public abstract Operation cancelUniqueWork(String var1);

   public abstract Operation cancelWorkById(UUID var1);

   public abstract PendingIntent createCancelPendingIntent(UUID var1);

   public final Operation enqueue(WorkRequest var1) {
      return this.enqueue(Collections.singletonList(var1));
   }

   public abstract Operation enqueue(List<? extends WorkRequest> var1);

   public abstract Operation enqueueUniquePeriodicWork(String var1, ExistingPeriodicWorkPolicy var2, PeriodicWorkRequest var3);

   public Operation enqueueUniqueWork(String var1, ExistingWorkPolicy var2, OneTimeWorkRequest var3) {
      return this.enqueueUniqueWork(var1, var2, Collections.singletonList(var3));
   }

   public abstract Operation enqueueUniqueWork(String var1, ExistingWorkPolicy var2, List<OneTimeWorkRequest> var3);

   public abstract ListenableFuture<Long> getLastCancelAllTimeMillis();

   public abstract LiveData<Long> getLastCancelAllTimeMillisLiveData();

   public abstract ListenableFuture<WorkInfo> getWorkInfoById(UUID var1);

   public abstract LiveData<WorkInfo> getWorkInfoByIdLiveData(UUID var1);

   public abstract ListenableFuture<List<WorkInfo>> getWorkInfosByTag(String var1);

   public abstract LiveData<List<WorkInfo>> getWorkInfosByTagLiveData(String var1);

   public abstract ListenableFuture<List<WorkInfo>> getWorkInfosForUniqueWork(String var1);

   public abstract LiveData<List<WorkInfo>> getWorkInfosForUniqueWorkLiveData(String var1);

   public abstract Operation pruneWork();
}
