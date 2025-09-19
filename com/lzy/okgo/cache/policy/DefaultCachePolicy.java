package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.request.base.Request;
import okhttp3.Call;
import okhttp3.Response;

public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
   public DefaultCachePolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   public boolean onAnalysisResponse(Call var1, Response var2) {
      if (var2.code() != 304) {
         return false;
      } else {
         if (this.cacheEntity == null) {
            this.runOnUiThread(new Runnable(this, com.lzy.okgo.model.Response.error(true, var1, var2, CacheException.NON_AND_304(this.request.getCacheKey()))) {
               final DefaultCachePolicy this$0;
               final com.lzy.okgo.model.Response val$error;

               {
                  this.this$0 = var1;
                  this.val$error = var2;
               }

               public void run() {
                  this.this$0.mCallback.onError(this.val$error);
                  this.this$0.mCallback.onFinish();
               }
            });
         } else {
            this.runOnUiThread(new Runnable(this, com.lzy.okgo.model.Response.success(true, this.cacheEntity.getData(), var1, var2)) {
               final DefaultCachePolicy this$0;
               final com.lzy.okgo.model.Response val$success;

               {
                  this.this$0 = var1;
                  this.val$success = var2;
               }

               public void run() {
                  this.this$0.mCallback.onCacheSuccess(this.val$success);
                  this.this$0.mCallback.onFinish();
               }
            });
         }

         return true;
      }
   }

   public void onError(com.lzy.okgo.model.Response<T> var1) {
      this.runOnUiThread(new Runnable(this, var1) {
         final DefaultCachePolicy this$0;
         final com.lzy.okgo.model.Response val$error;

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

   public void onSuccess(com.lzy.okgo.model.Response<T> var1) {
      this.runOnUiThread(new Runnable(this, var1) {
         final DefaultCachePolicy this$0;
         final com.lzy.okgo.model.Response val$success;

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
      this.runOnUiThread(new Runnable(this) {
         final DefaultCachePolicy this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mCallback.onStart(this.this$0.request);

            try {
               this.this$0.prepareRawCall();
            } catch (Throwable var3) {
               com.lzy.okgo.model.Response var1 = com.lzy.okgo.model.Response.error(false, this.this$0.rawCall, (Response)null, var3);
               this.this$0.mCallback.onError(var1);
               return;
            }

            this.this$0.requestNetworkAsync();
         }
      });
   }

   public com.lzy.okgo.model.Response<T> requestSync(CacheEntity<T> var1) {
      try {
         this.prepareRawCall();
      } catch (Throwable var5) {
         return com.lzy.okgo.model.Response.error(false, this.rawCall, (Response)null, var5);
      }

      com.lzy.okgo.model.Response var3 = this.requestNetworkSync();
      com.lzy.okgo.model.Response var2 = var3;
      if (var3.isSuccessful()) {
         var2 = var3;
         if (var3.code() == 304) {
            if (var1 == null) {
               var2 = com.lzy.okgo.model.Response.error(true, this.rawCall, var3.getRawResponse(), CacheException.NON_AND_304(this.request.getCacheKey()));
            } else {
               var2 = com.lzy.okgo.model.Response.success(true, var1.getData(), this.rawCall, var3.getRawResponse());
            }
         }
      }

      return var2;
   }
}
