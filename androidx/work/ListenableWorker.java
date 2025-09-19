package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

public abstract class ListenableWorker {
   private Context mAppContext;
   private boolean mRunInForeground;
   private volatile boolean mStopped;
   private boolean mUsed;
   private WorkerParameters mWorkerParams;

   public ListenableWorker(Context var1, WorkerParameters var2) {
      if (var1 != null) {
         if (var2 != null) {
            this.mAppContext = var1;
            this.mWorkerParams = var2;
         } else {
            throw new IllegalArgumentException("WorkerParameters is null");
         }
      } else {
         throw new IllegalArgumentException("Application Context is null");
      }
   }

   public final Context getApplicationContext() {
      return this.mAppContext;
   }

   public Executor getBackgroundExecutor() {
      return this.mWorkerParams.getBackgroundExecutor();
   }

   public final UUID getId() {
      return this.mWorkerParams.getId();
   }

   public final Data getInputData() {
      return this.mWorkerParams.getInputData();
   }

   public final Network getNetwork() {
      return this.mWorkerParams.getNetwork();
   }

   public final int getRunAttemptCount() {
      return this.mWorkerParams.getRunAttemptCount();
   }

   public final Set<String> getTags() {
      return this.mWorkerParams.getTags();
   }

   public TaskExecutor getTaskExecutor() {
      return this.mWorkerParams.getTaskExecutor();
   }

   public final List<String> getTriggeredContentAuthorities() {
      return this.mWorkerParams.getTriggeredContentAuthorities();
   }

   public final List<Uri> getTriggeredContentUris() {
      return this.mWorkerParams.getTriggeredContentUris();
   }

   public WorkerFactory getWorkerFactory() {
      return this.mWorkerParams.getWorkerFactory();
   }

   public final boolean isRunInForeground() {
      return this.mRunInForeground;
   }

   public final boolean isStopped() {
      return this.mStopped;
   }

   public final boolean isUsed() {
      return this.mUsed;
   }

   public void onStopped() {
   }

   public final ListenableFuture<Void> setForegroundAsync(ForegroundInfo var1) {
      this.mRunInForeground = true;
      return this.mWorkerParams.getForegroundUpdater().setForegroundAsync(this.getApplicationContext(), this.getId(), var1);
   }

   public final ListenableFuture<Void> setProgressAsync(Data var1) {
      return this.mWorkerParams.getProgressUpdater().updateProgress(this.getApplicationContext(), this.getId(), var1);
   }

   public final void setUsed() {
      this.mUsed = true;
   }

   public abstract ListenableFuture<Result> startWork();

   public final void stop() {
      this.mStopped = true;
      this.onStopped();
   }

   public abstract static class Result {
      Result() {
      }

      public static Result failure() {
         return new Failure();
      }

      public static Result failure(Data var0) {
         return new Failure(var0);
      }

      public static Result retry() {
         return new Retry();
      }

      public static Result success() {
         return new Success();
      }

      public static Result success(Data var0) {
         return new Success(var0);
      }

      public static final class Failure extends Result {
         private final Data mOutputData;

         public Failure() {
            this(Data.EMPTY);
         }

         public Failure(Data var1) {
            this.mOutputData = var1;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               Failure var2 = (Failure)var1;
               return this.mOutputData.equals(var2.mOutputData);
            } else {
               return false;
            }
         }

         public Data getOutputData() {
            return this.mOutputData;
         }

         public int hashCode() {
            return 846803280 + this.mOutputData.hashCode();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("Failure {mOutputData=");
            var1.append(this.mOutputData);
            var1.append('}');
            return var1.toString();
         }
      }

      public static final class Retry extends Result {
         public boolean equals(Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else {
               if (var1 == null || this.getClass() != var1.getClass()) {
                  var2 = false;
               }

               return var2;
            }
         }

         public int hashCode() {
            return 25945934;
         }

         public String toString() {
            return "Retry";
         }
      }

      public static final class Success extends Result {
         private final Data mOutputData;

         public Success() {
            this(Data.EMPTY);
         }

         public Success(Data var1) {
            this.mOutputData = var1;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               Success var2 = (Success)var1;
               return this.mOutputData.equals(var2.mOutputData);
            } else {
               return false;
            }
         }

         public Data getOutputData() {
            return this.mOutputData;
         }

         public int hashCode() {
            return -1876823561 + this.mOutputData.hashCode();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("Success {mOutputData=");
            var1.append(this.mOutputData);
            var1.append('}');
            return var1.toString();
         }
      }
   }
}
