package com.tpln.network.detection.service;

import android.os.Handler;
import android.os.Message;
import com.tpln.core.utils.L;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;

public abstract class LDNetAsyncTaskEx<Params, Progress, Result> {
   private static final int MESSAGE_POST_CANCEL = 3;
   private static final int MESSAGE_POST_PROGRESS = 2;
   private static final int MESSAGE_POST_RESULT = 1;
   private static final LDNetInternalHandler sHandler = new LDNetInternalHandler();
   private final FutureTask<Result> mFuture;
   private volatile Status mStatus;
   private final LDNetWorkerRunnable<Params, Result> mWorker;

   public LDNetAsyncTaskEx() {
      this.mStatus = LDNetAsyncTaskEx.Status.PENDING;
      LDNetWorkerRunnable var1 = new LDNetWorkerRunnable<Params, Result>(this) {
         final LDNetAsyncTaskEx this$0;

         {
            this.this$0 = var1;
         }

         public Result call() throws Exception {
            return this.this$0.doInBackground(this.mParams);
         }
      };
      this.mWorker = var1;
      this.mFuture = new FutureTask<Result>(this, var1) {
         final LDNetAsyncTaskEx this$0;

         {
            this.this$0 = var1;
         }

         protected void done() {
            Object var1 = null;

            label58: {
               Object var15;
               label57: {
                  label65: {
                     InterruptedException var14;
                     try {
                        try {
                           var15 = this.get();
                           break label57;
                        } catch (InterruptedException var8) {
                           var14 = var8;
                        } catch (ExecutionException var9) {
                           ExecutionException var13 = var9;
                           throw new RuntimeException("An error occured while executing doInBackground()", var13.getCause());
                        } catch (CancellationException var10) {
                           break label65;
                        }
                     } catch (Throwable var11) {
                        throw new RuntimeException("An error occured while executing doInBackground()", var11);
                     }

                     L.wl(this.getClass().getSimpleName(), String.valueOf(var14));
                     break label58;
                  }

                  LDNetInternalHandler var3 = LDNetAsyncTaskEx.sHandler;
                  LDNetAsyncTaskEx var2 = this.this$0;
                  Object[] var12 = (Object[])null;
                  var3.obtainMessage(3, new LDNetAsyncTaskResult(var2, (Object[])null)).sendToTarget();
                  return;
               }

               var1 = var15;
            }

            LDNetAsyncTaskEx.sHandler.obtainMessage(1, new LDNetAsyncTaskResult(this.this$0, new Object[]{var1})).sendToTarget();
         }
      };
   }

   public final boolean cancel(boolean var1) {
      return this.mFuture.cancel(var1);
   }

   protected abstract Result doInBackground(Params... var1);

   public final LDNetAsyncTaskEx<Params, Progress, Result> execute(Params... var1) {
      if (this.mStatus != LDNetAsyncTaskEx.Status.PENDING) {
         int var2 = null.$SwitchMap$com$tpln$network$detection$service$LDNetAsyncTaskEx$Status[this.mStatus.ordinal()];
         if (var2 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
         }

         if (var2 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
         }
      }

      this.mStatus = LDNetAsyncTaskEx.Status.RUNNING;
      this.onPreExecute();
      this.mWorker.mParams = var1;
      ThreadPoolExecutor var3 = this.getThreadPoolExecutor();
      if (var3 != null) {
         var3.execute(this.mFuture);
         return this;
      } else {
         return null;
      }
   }

   protected void finish(Result var1) {
      if (this.isCancelled()) {
         var1 = null;
      }

      this.onPostExecute(var1);
      this.mStatus = LDNetAsyncTaskEx.Status.FINISHED;
   }

   public final Status getStatus() {
      return this.mStatus;
   }

   protected abstract ThreadPoolExecutor getThreadPoolExecutor();

   public final boolean isCancelled() {
      return this.mFuture.isCancelled();
   }

   protected void onCancelled() {
   }

   protected void onPostExecute(Result var1) {
   }

   protected void onPreExecute() {
   }

   protected void onProgressUpdate(Progress... var1) {
   }

   protected final void publishProgress(Progress... var1) {
      sHandler.obtainMessage(2, new LDNetAsyncTaskResult(this, var1)).sendToTarget();
   }

   private static class LDNetAsyncTaskResult<Data> {
      final Data[] mData;
      final LDNetAsyncTaskEx mTask;

      LDNetAsyncTaskResult(LDNetAsyncTaskEx var1, Data... var2) {
         this.mTask = var1;
         this.mData = var2;
      }
   }

   private static class LDNetInternalHandler extends Handler {
      private LDNetInternalHandler() {
      }

      // $FF: synthetic method
      LDNetInternalHandler(Object var1) {
         this();
      }

      public void handleMessage(Message var1) {
         LDNetAsyncTaskResult var3 = (LDNetAsyncTaskResult)var1.obj;
         int var2 = var1.what;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  var3.mTask.onCancelled();
               }
            } else {
               var3.mTask.onProgressUpdate(var3.mData);
            }
         } else {
            var3.mTask.finish(var3.mData[0]);
         }

      }
   }

   private abstract static class LDNetWorkerRunnable<Params, Result> implements Callable<Result> {
      Params[] mParams;

      private LDNetWorkerRunnable() {
      }

      // $FF: synthetic method
      LDNetWorkerRunnable(Object var1) {
         this();
      }
   }

   public static enum Status {
      private static final Status[] $VALUES;
      FINISHED,
      PENDING,
      RUNNING;

      static {
         Status var1 = new Status("PENDING", 0);
         PENDING = var1;
         Status var0 = new Status("RUNNING", 1);
         RUNNING = var0;
         Status var2 = new Status("FINISHED", 2);
         FINISHED = var2;
         $VALUES = new Status[]{var1, var0, var2};
      }
   }
}
