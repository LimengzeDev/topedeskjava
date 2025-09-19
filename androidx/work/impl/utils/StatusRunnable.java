package androidx.work.impl.utils;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.UUID;

public abstract class StatusRunnable<T> implements Runnable {
   private final SettableFuture<T> mFuture = SettableFuture.create();

   public static StatusRunnable<List<WorkInfo>> forStringIds(WorkManagerImpl var0, List<String> var1) {
      return new StatusRunnable<List<WorkInfo>>(var0, var1) {
         final List val$ids;
         final WorkManagerImpl val$workManager;

         {
            this.val$workManager = var1;
            this.val$ids = var2;
         }

         public List<WorkInfo> runInternal() {
            List var1 = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForIds(this.val$ids);
            return (List)WorkSpec.WORK_INFO_MAPPER.apply(var1);
         }
      };
   }

   public static StatusRunnable<List<WorkInfo>> forTag(WorkManagerImpl var0, String var1) {
      return new StatusRunnable<List<WorkInfo>>(var0, var1) {
         final String val$tag;
         final WorkManagerImpl val$workManager;

         {
            this.val$workManager = var1;
            this.val$tag = var2;
         }

         List<WorkInfo> runInternal() {
            List var1 = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForTag(this.val$tag);
            return (List)WorkSpec.WORK_INFO_MAPPER.apply(var1);
         }
      };
   }

   public static StatusRunnable<WorkInfo> forUUID(WorkManagerImpl var0, UUID var1) {
      return new StatusRunnable<WorkInfo>(var0, var1) {
         final UUID val$id;
         final WorkManagerImpl val$workManager;

         {
            this.val$workManager = var1;
            this.val$id = var2;
         }

         WorkInfo runInternal() {
            WorkSpec.WorkInfoPojo var1 = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForId(this.val$id.toString());
            WorkInfo var2;
            if (var1 != null) {
               var2 = var1.toWorkInfo();
            } else {
               var2 = null;
            }

            return var2;
         }
      };
   }

   public static StatusRunnable<List<WorkInfo>> forUniqueWork(WorkManagerImpl var0, String var1) {
      return new StatusRunnable<List<WorkInfo>>(var0, var1) {
         final String val$name;
         final WorkManagerImpl val$workManager;

         {
            this.val$workManager = var1;
            this.val$name = var2;
         }

         List<WorkInfo> runInternal() {
            List var1 = this.val$workManager.getWorkDatabase().workSpecDao().getWorkStatusPojoForName(this.val$name);
            return (List)WorkSpec.WORK_INFO_MAPPER.apply(var1);
         }
      };
   }

   public ListenableFuture<T> getFuture() {
      return this.mFuture;
   }

   public void run() {
      try {
         Object var1 = this.runInternal();
         this.mFuture.set(var1);
      } catch (Throwable var3) {
         this.mFuture.setException(var3);
         return;
      }

   }

   abstract T runInternal();
}
