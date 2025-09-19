package androidx.work;

import android.os.Build.VERSION;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class Configuration {
   public static final int MIN_SCHEDULER_LIMIT = 20;
   final Executor mExecutor;
   final InputMergerFactory mInputMergerFactory;
   private final boolean mIsUsingDefaultTaskExecutor;
   final int mLoggingLevel;
   final int mMaxJobSchedulerId;
   final int mMaxSchedulerLimit;
   final int mMinJobSchedulerId;
   final Executor mTaskExecutor;
   final WorkerFactory mWorkerFactory;

   Configuration(Builder var1) {
      if (var1.mExecutor == null) {
         this.mExecutor = this.createDefaultExecutor();
      } else {
         this.mExecutor = var1.mExecutor;
      }

      if (var1.mTaskExecutor == null) {
         this.mIsUsingDefaultTaskExecutor = true;
         this.mTaskExecutor = this.createDefaultExecutor();
      } else {
         this.mIsUsingDefaultTaskExecutor = false;
         this.mTaskExecutor = var1.mTaskExecutor;
      }

      if (var1.mWorkerFactory == null) {
         this.mWorkerFactory = WorkerFactory.getDefaultWorkerFactory();
      } else {
         this.mWorkerFactory = var1.mWorkerFactory;
      }

      if (var1.mInputMergerFactory == null) {
         this.mInputMergerFactory = InputMergerFactory.getDefaultInputMergerFactory();
      } else {
         this.mInputMergerFactory = var1.mInputMergerFactory;
      }

      this.mLoggingLevel = var1.mLoggingLevel;
      this.mMinJobSchedulerId = var1.mMinJobSchedulerId;
      this.mMaxJobSchedulerId = var1.mMaxJobSchedulerId;
      this.mMaxSchedulerLimit = var1.mMaxSchedulerLimit;
   }

   private Executor createDefaultExecutor() {
      return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
   }

   public Executor getExecutor() {
      return this.mExecutor;
   }

   public InputMergerFactory getInputMergerFactory() {
      return this.mInputMergerFactory;
   }

   public int getMaxJobSchedulerId() {
      return this.mMaxJobSchedulerId;
   }

   public int getMaxSchedulerLimit() {
      return VERSION.SDK_INT == 23 ? this.mMaxSchedulerLimit / 2 : this.mMaxSchedulerLimit;
   }

   public int getMinJobSchedulerId() {
      return this.mMinJobSchedulerId;
   }

   public int getMinimumLoggingLevel() {
      return this.mLoggingLevel;
   }

   public Executor getTaskExecutor() {
      return this.mTaskExecutor;
   }

   public WorkerFactory getWorkerFactory() {
      return this.mWorkerFactory;
   }

   public boolean isUsingDefaultTaskExecutor() {
      return this.mIsUsingDefaultTaskExecutor;
   }

   public static final class Builder {
      Executor mExecutor;
      InputMergerFactory mInputMergerFactory;
      int mLoggingLevel;
      int mMaxJobSchedulerId;
      int mMaxSchedulerLimit;
      int mMinJobSchedulerId;
      Executor mTaskExecutor;
      WorkerFactory mWorkerFactory;

      public Builder() {
         this.mLoggingLevel = 4;
         this.mMinJobSchedulerId = 0;
         this.mMaxJobSchedulerId = Integer.MAX_VALUE;
         this.mMaxSchedulerLimit = 20;
      }

      public Builder(Configuration var1) {
         this.mExecutor = var1.mExecutor;
         this.mWorkerFactory = var1.mWorkerFactory;
         this.mInputMergerFactory = var1.mInputMergerFactory;
         this.mTaskExecutor = var1.mTaskExecutor;
         this.mLoggingLevel = var1.mLoggingLevel;
         this.mMinJobSchedulerId = var1.mMinJobSchedulerId;
         this.mMaxJobSchedulerId = var1.mMaxJobSchedulerId;
         this.mMaxSchedulerLimit = var1.mMaxSchedulerLimit;
      }

      public Configuration build() {
         return new Configuration(this);
      }

      public Builder setExecutor(Executor var1) {
         this.mExecutor = var1;
         return this;
      }

      public Builder setInputMergerFactory(InputMergerFactory var1) {
         this.mInputMergerFactory = var1;
         return this;
      }

      public Builder setJobSchedulerJobIdRange(int var1, int var2) {
         if (var2 - var1 >= 1000) {
            this.mMinJobSchedulerId = var1;
            this.mMaxJobSchedulerId = var2;
            return this;
         } else {
            throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
         }
      }

      public Builder setMaxSchedulerLimit(int var1) {
         if (var1 >= 20) {
            this.mMaxSchedulerLimit = Math.min(var1, 50);
            return this;
         } else {
            throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
         }
      }

      public Builder setMinimumLoggingLevel(int var1) {
         this.mLoggingLevel = var1;
         return this;
      }

      public Builder setTaskExecutor(Executor var1) {
         this.mTaskExecutor = var1;
         return this;
      }

      public Builder setWorkerFactory(WorkerFactory var1) {
         this.mWorkerFactory = var1;
         return this;
      }
   }

   public interface Provider {
      Configuration getWorkManagerConfiguration();
   }
}
