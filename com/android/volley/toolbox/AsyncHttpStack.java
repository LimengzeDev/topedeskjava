package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.VolleyLog;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public abstract class AsyncHttpStack extends BaseHttpStack {
   private ExecutorService mBlockingExecutor;
   private ExecutorService mNonBlockingExecutor;

   public final HttpResponse executeRequest(Request<?> var1, Map<String, String> var2) throws IOException, AuthFailureError {
      CountDownLatch var3 = new CountDownLatch(1);
      AtomicReference var4 = new AtomicReference();
      this.executeRequest(var1, var2, new OnRequestComplete(this, var4, var3) {
         final AsyncHttpStack this$0;
         final AtomicReference val$entry;
         final CountDownLatch val$latch;

         {
            this.this$0 = var1;
            this.val$entry = var2;
            this.val$latch = var3;
         }

         public void onAuthError(AuthFailureError var1) {
            Response var2 = new Response((HttpResponse)null, (IOException)null, var1);
            this.val$entry.set(var2);
            this.val$latch.countDown();
         }

         public void onError(IOException var1) {
            Response var2 = new Response((HttpResponse)null, var1, (AuthFailureError)null);
            this.val$entry.set(var2);
            this.val$latch.countDown();
         }

         public void onSuccess(HttpResponse var1) {
            Response var2 = new Response(var1, (IOException)null, (AuthFailureError)null);
            this.val$entry.set(var2);
            this.val$latch.countDown();
         }
      });

      try {
         var3.await();
      } catch (InterruptedException var5) {
         VolleyLog.e(var5, "while waiting for CountDownLatch");
         Thread.currentThread().interrupt();
         throw new InterruptedIOException(var5.toString());
      }

      Response var6 = (Response)var4.get();
      if (var6.httpResponse != null) {
         return var6.httpResponse;
      } else if (var6.ioException != null) {
         throw var6.ioException;
      } else {
         throw var6.authFailureError;
      }
   }

   public abstract void executeRequest(Request<?> var1, Map<String, String> var2, OnRequestComplete var3);

   protected ExecutorService getBlockingExecutor() {
      return this.mBlockingExecutor;
   }

   protected ExecutorService getNonBlockingExecutor() {
      return this.mNonBlockingExecutor;
   }

   public void setBlockingExecutor(ExecutorService var1) {
      this.mBlockingExecutor = var1;
   }

   public void setNonBlockingExecutor(ExecutorService var1) {
      this.mNonBlockingExecutor = var1;
   }

   public interface OnRequestComplete {
      void onAuthError(AuthFailureError var1);

      void onError(IOException var1);

      void onSuccess(HttpResponse var1);
   }

   private static class Response {
      AuthFailureError authFailureError;
      HttpResponse httpResponse;
      IOException ioException;

      private Response(HttpResponse var1, IOException var2, AuthFailureError var3) {
         this.httpResponse = var1;
         this.ioException = var2;
         this.authFailureError = var3;
      }

      // $FF: synthetic method
      Response(HttpResponse var1, IOException var2, AuthFailureError var3, Object var4) {
         this(var1, var2, var3);
      }
   }
}
