package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AsyncNetwork;
import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestTask;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class BasicAsyncNetwork extends AsyncNetwork {
   private final AsyncHttpStack mAsyncStack;
   private final ByteArrayPool mPool;

   private BasicAsyncNetwork(AsyncHttpStack var1, ByteArrayPool var2) {
      this.mAsyncStack = var1;
      this.mPool = var2;
   }

   // $FF: synthetic method
   BasicAsyncNetwork(AsyncHttpStack var1, ByteArrayPool var2, Object var3) {
      this(var1, var2);
   }

   private void onRequestFailed(Request<?> var1, AsyncNetwork.OnRequestComplete var2, IOException var3, long var4, HttpResponse var6, byte[] var7) {
      try {
         NetworkUtility.RetryInfo var10 = NetworkUtility.shouldRetryException(var1, var3, var4, var6, var7);
         ExecutorService var9 = this.getBlockingExecutor();
         InvokeRetryPolicyTask var11 = new InvokeRetryPolicyTask(this, var1, var10, var2);
         var9.execute(var11);
      } catch (VolleyError var8) {
         var2.onError(var8);
      }

   }

   private void onRequestSucceeded(Request<?> var1, long var2, HttpResponse var4, AsyncNetwork.OnRequestComplete var5) {
      int var6 = var4.getStatusCode();
      List var9 = var4.getHeaders();
      if (var6 == 304) {
         var5.onSuccess(NetworkUtility.getNotModifiedNetworkResponse(var1, SystemClock.elapsedRealtime() - var2, var9));
      } else {
         byte[] var8 = var4.getContentBytes();
         byte[] var7 = var8;
         if (var8 == null) {
            var7 = var8;
            if (var4.getContent() == null) {
               var7 = new byte[0];
            }
         }

         if (var7 != null) {
            this.onResponseRead(var2, var6, var4, var1, var5, var9, var7);
         } else {
            InputStream var10 = var4.getContent();
            this.getBlockingExecutor().execute(new ResponseParsingTask(this, var10, var4, var1, var5, var2, var9, var6));
         }
      }
   }

   private void onResponseRead(long var1, int var3, HttpResponse var4, Request<?> var5, AsyncNetwork.OnRequestComplete var6, List<Header> var7, byte[] var8) {
      NetworkUtility.logSlowRequests(SystemClock.elapsedRealtime() - var1, var5, var8, var3);
      if (var3 >= 200 && var3 <= 299) {
         var6.onSuccess(new NetworkResponse(var3, var8, false, SystemClock.elapsedRealtime() - var1, var7));
      } else {
         this.onRequestFailed(var5, var6, new IOException(), var1, var4, var8);
      }
   }

   public void performRequest(Request<?> var1, AsyncNetwork.OnRequestComplete var2) {
      if (this.getBlockingExecutor() != null) {
         long var3 = SystemClock.elapsedRealtime();
         Map var5 = HttpHeaderParser.getCacheHeaders(var1.getCacheEntry());
         this.mAsyncStack.executeRequest(var1, var5, new AsyncHttpStack.OnRequestComplete(this, var1, var3, var2) {
            final BasicAsyncNetwork this$0;
            final AsyncNetwork.OnRequestComplete val$callback;
            final Request val$request;
            final long val$requestStartMs;

            {
               this.this$0 = var1;
               this.val$request = var2;
               this.val$requestStartMs = var3;
               this.val$callback = var5;
            }

            public void onAuthError(AuthFailureError var1) {
               this.val$callback.onError(var1);
            }

            public void onError(IOException var1) {
               this.this$0.onRequestFailed(this.val$request, this.val$callback, var1, this.val$requestStartMs, (HttpResponse)null, (byte[])null);
            }

            public void onSuccess(HttpResponse var1) {
               this.this$0.onRequestSucceeded(this.val$request, this.val$requestStartMs, var1, this.val$callback);
            }
         });
      } else {
         throw new IllegalStateException("mBlockingExecuter must be set before making a request");
      }
   }

   public void setBlockingExecutor(ExecutorService var1) {
      super.setBlockingExecutor(var1);
      this.mAsyncStack.setBlockingExecutor(var1);
   }

   public void setNonBlockingExecutor(ExecutorService var1) {
      super.setNonBlockingExecutor(var1);
      this.mAsyncStack.setNonBlockingExecutor(var1);
   }

   public static class Builder {
      private static final int DEFAULT_POOL_SIZE = 4096;
      private AsyncHttpStack mAsyncStack;
      private ByteArrayPool mPool;

      public Builder(AsyncHttpStack var1) {
         this.mAsyncStack = var1;
         this.mPool = null;
      }

      public BasicAsyncNetwork build() {
         if (this.mPool == null) {
            this.mPool = new ByteArrayPool(4096);
         }

         return new BasicAsyncNetwork(this.mAsyncStack, this.mPool);
      }

      public Builder setPool(ByteArrayPool var1) {
         this.mPool = var1;
         return this;
      }
   }

   private class InvokeRetryPolicyTask<T> extends RequestTask<T> {
      final AsyncNetwork.OnRequestComplete callback;
      final Request<T> request;
      final NetworkUtility.RetryInfo retryInfo;
      final BasicAsyncNetwork this$0;

      InvokeRetryPolicyTask(BasicAsyncNetwork var1, Request var2, NetworkUtility.RetryInfo var3, AsyncNetwork.OnRequestComplete var4) {
         super(var2);
         this.this$0 = var1;
         this.request = var2;
         this.retryInfo = var3;
         this.callback = var4;
      }

      public void run() {
         try {
            NetworkUtility.attemptRetryOnException(this.request, this.retryInfo);
            this.this$0.performRequest(this.request, this.callback);
         } catch (VolleyError var2) {
            this.callback.onError(var2);
         }

      }
   }

   private class ResponseParsingTask<T> extends RequestTask<T> {
      AsyncNetwork.OnRequestComplete callback;
      HttpResponse httpResponse;
      InputStream inputStream;
      Request<T> request;
      long requestStartMs;
      List<Header> responseHeaders;
      int statusCode;
      final BasicAsyncNetwork this$0;

      ResponseParsingTask(BasicAsyncNetwork var1, InputStream var2, HttpResponse var3, Request var4, AsyncNetwork.OnRequestComplete var5, long var6, List var8, int var9) {
         super(var4);
         this.this$0 = var1;
         this.inputStream = var2;
         this.httpResponse = var3;
         this.request = var4;
         this.callback = var5;
         this.requestStartMs = var6;
         this.responseHeaders = var8;
         this.statusCode = var9;
      }

      public void run() {
         byte[] var1;
         try {
            var1 = NetworkUtility.inputStreamToBytes(this.inputStream, this.httpResponse.getContentLength(), this.this$0.mPool);
         } catch (IOException var2) {
            this.this$0.onRequestFailed(this.request, this.callback, var2, this.requestStartMs, this.httpResponse, (byte[])null);
            return;
         }

         this.this$0.onResponseRead(this.requestStartMs, this.statusCode, this.httpResponse, this.request, this.callback, this.responseHeaders, var1);
      }
   }
}
