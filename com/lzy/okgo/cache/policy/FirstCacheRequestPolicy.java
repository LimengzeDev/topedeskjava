package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public class FirstCacheRequestPolicy<T> extends BaseCachePolicy<T> {
   public FirstCacheRequestPolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   public void onError(Response<T> var1) {
      this.runOnUiThread(new Runnable(this, var1) {
         final FirstCacheRequestPolicy this$0;
         final Response val$error;

         {
            this.this$0 = var1;
            this.val$error = var2;
         }

         public void run() {
            this.this$0.mCallback.onError(this.val$error);
            this.this$0.mCallback.onFinish();
         }
      });
   }

   public void onSuccess(Response<T> var1) {
      this.runOnUiThread(new Runnable(this, var1) {
         final FirstCacheRequestPolicy this$0;
         final Response val$success;

         {
            this.this$0 = var1;
            this.val$success = var2;
         }

         public void run() {
            this.this$0.mCallback.onSuccess(this.val$success);
            this.this$0.mCallback.onFinish();
         }
      });
   }

   public void requestAsync(CacheEntity<T> var1, Callback<T> var2) {
      this.mCallback = var2;
      this.runOnUiThread(new Runnable(this, var1) {
         final FirstCacheRequestPolicy this$0;
         final CacheEntity val$cacheEntity;

         {
            this.this$0 = var1;
            this.val$cacheEntity = var2;
         }

         public void run() {
            this.this$0.mCallback.onStart(this.this$0.request);

            Response var1;
            try {
               this.this$0.prepareRawCall();
            } catch (Throwable var3) {
               var1 = Response.error(false, this.this$0.rawCall, (okhttp3.Response)null, var3);
               this.this$0.mCallback.onError(var1);
               return;
            }

            CacheEntity var4 = this.val$cacheEntity;
            if (var4 != null) {
               var1 = Response.success(true, var4.getData(), this.this$0.rawCall, (okhttp3.Response)null);
               this.this$0.mCallback.onCacheSuccess(var1);
            }

            this.this$0.requestNetworkAsync();
         }
      });
   }

   public Response<T> requestSync(CacheEntity<T> var1) {
      try {
         this.prepareRawCall();
      } catch (Throwable var5) {
         return Response.error(false, this.rawCall, (okhttp3.Response)null, var5);
      }

      if (var1 != null) {
         Response.success(true, var1.getData(), this.rawCall, (okhttp3.Response)null);
      }

      Response var3 = this.requestNetworkSync();
      Response var2 = var3;
      if (!var3.isSuccessful()) {
         var2 = var3;
         if (var1 != null) {
            var2 = Response.success(true, var1.getData(), this.rawCall, var3.getRawResponse());
         }
      }

      return var2;
   }
}
