package androidx.work;

import androidx.lifecycle.LiveData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

public abstract class WorkContinuation {
   public static WorkContinuation combine(List<WorkContinuation> var0) {
      return ((WorkContinuation)var0.get(0)).combineInternal(var0);
   }

   protected abstract WorkContinuation combineInternal(List<WorkContinuation> var1);

   public abstract Operation enqueue();

   public abstract ListenableFuture<List<WorkInfo>> getWorkInfos();

   public abstract LiveData<List<WorkInfo>> getWorkInfosLiveData();

   public final WorkContinuation then(OneTimeWorkRequest var1) {
      return this.then(Collections.singletonList(var1));
   }

   public abstract WorkContinuation then(List<OneTimeWorkRequest> var1);
}
