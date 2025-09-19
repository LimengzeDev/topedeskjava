package com.android.volley;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public abstract class AsyncNetwork implements Network {
   private ExecutorService mBlockingExecutor;
   private ExecutorService mNonBlockingExecutor;
   private ScheduledExecutorService mNonBlockingScheduledExecutor;

   protected AsyncNetwork() {
   }

   protected ExecutorService getBlockingExecutor() {
      return this.mBlockingExecutor;
   }

   protected ExecutorService getNonBlockingExecutor() {
      return this.mNonBlockingExecutor;
   }

   protected ScheduledExecutorService getNonBlockingScheduledExecutor() {
      return this.mNonBlockingScheduledExecutor;
   }

   public NetworkResponse performRequest(Request<?> var1) throws VolleyError {
      CountDownLatch var3 = new CountDownLatch(1);
      AtomicReference var2 = new AtomicReference();
      AtomicReference var4 = new AtomicReference();
      this.performRequest(var1, new OnRequestComplete(this, var2, var3, var4) {
         final AsyncNetwork this$0;
         final AtomicReference val$error;
         final CountDownLatch val$latch;
         final AtomicReference val$response;

         {
            this.this$0 = var1;
            this.val$response = var2;
            this.val$latch = var3;
            this.val$error = var4;
         }

         public void onError(VolleyError var1) {
            this.val$error.set(var1);
            this.val$latch.countDown();
         }

         public void onSuccess(NetworkResponse var1) {
            this.val$response.set(var1);
            this.val$latch.countDown();
         }
      });

      try {
         var3.await();
      } catch (InterruptedException var5) {
         VolleyLog.e(var5, "while waiting for CountDownLatch");
         Thread.currentThread().interrupt();
         throw new VolleyError(var5);
      }

      if (var2.get() != null) {
         return (NetworkResponse)var2.get();
      } else if (var4.get() != null) {
         throw (VolleyError)var4.get();
      } else {
         throw new VolleyError("Neither response entry was set");
      }
   }

   public abstract void performRequest(Request<?> var1, OnRequestComplete var2);

   public void setBlockingExecutor(ExecutorService var1) {
      this.mBlockingExecutor = var1;
   }

   public void setNonBlockingExecutor(ExecutorService var1) {
      this.mNonBlockingExecutor = var1;
   }

   public void setNonBlockingScheduledExecutor(ScheduledExecutorService var1) {
      this.mNonBlockingScheduledExecutor = var1;
   }

   public interface OnRequestComplete {
      void onError(VolleyError var1);

      void onSuccess(NetworkResponse var1);
   }
}
