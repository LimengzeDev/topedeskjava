package com.lzy.okgo.cache.policy;

import android.graphics.Bitmap;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.db.CacheManager;
import com.lzy.okgo.exception.HttpException;
import com.lzy.okgo.request.base.Request;
import com.lzy.okgo.utils.HeaderParser;
import com.lzy.okgo.utils.HttpUtils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.Response;

public abstract class BaseCachePolicy<T> implements CachePolicy<T> {
   protected CacheEntity<T> cacheEntity;
   protected volatile boolean canceled;
   protected volatile int currentRetryCount = 0;
   protected boolean executed;
   protected Callback<T> mCallback;
   protected Call rawCall;
   protected Request<T, ? extends Request> request;

   public BaseCachePolicy(Request<T, ? extends Request> var1) {
      this.request = var1;
   }

   private void saveCache(Headers var1, T var2) {
      if (this.request.getCacheMode() != CacheMode.NO_CACHE) {
         if (!(var2 instanceof Bitmap)) {
            CacheEntity var3 = HeaderParser.createCacheEntity(var1, var2, this.request.getCacheMode(), this.request.getCacheKey());
            if (var3 == null) {
               CacheManager.getInstance().remove(this.request.getCacheKey());
            } else {
               CacheManager.getInstance().replace(this.request.getCacheKey(), var3);
            }

         }
      }
   }

   public void cancel() {
      this.canceled = true;
      Call var1 = this.rawCall;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public boolean isCanceled() {
      boolean var2 = this.canceled;
      boolean var1 = true;
      if (var2) {
         return true;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label232: {
            Call var3;
            try {
               var3 = this.rawCall;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label232;
            }

            label220: {
               if (var3 != null) {
                  try {
                     if (var3.isCanceled()) {
                        break label220;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label232;
                  }
               }

               var1 = false;
            }

            label213:
            try {
               return var1;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label213;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public boolean isExecuted() {
      return this.executed;
   }

   public boolean onAnalysisResponse(Call var1, Response var2) {
      return false;
   }

   public CacheEntity<T> prepareCache() {
      if (this.request.getCacheKey() == null) {
         Request var1 = this.request;
         var1.cacheKey(HttpUtils.createUrlFromParams(var1.getBaseUrl(), this.request.getParams().urlParamsMap));
      }

      if (this.request.getCacheMode() == null) {
         this.request.cacheMode(CacheMode.NO_CACHE);
      }

      CacheMode var3 = this.request.getCacheMode();
      if (var3 != CacheMode.NO_CACHE) {
         CacheEntity var2 = CacheManager.getInstance().get(this.request.getCacheKey());
         this.cacheEntity = var2;
         HeaderParser.addCacheHeaders(this.request, var2, var3);
         var2 = this.cacheEntity;
         if (var2 != null && var2.checkExpire(var3, this.request.getCacheTime(), System.currentTimeMillis())) {
            this.cacheEntity.setExpire(true);
         }
      }

      CacheEntity var4 = this.cacheEntity;
      if (var4 == null || var4.isExpire() || this.cacheEntity.getData() == null || this.cacheEntity.getResponseHeaders() == null) {
         this.cacheEntity = null;
      }

      return this.cacheEntity;
   }

   public Call prepareRawCall() throws Throwable {
      synchronized(this){}

      Call var1;
      try {
         if (this.executed) {
            throw HttpException.COMMON("Already executed!");
         }

         this.executed = true;
         this.rawCall = this.request.getRawCall();
         if (this.canceled) {
            this.rawCall.cancel();
         }

         var1 = this.rawCall;
      } finally {
         ;
      }

      return var1;
   }

   protected void requestNetworkAsync() {
      this.rawCall.enqueue(new okhttp3.Callback(this) {
         final BaseCachePolicy this$0;

         {
            this.this$0 = var1;
         }

         public void onFailure(Call var1, IOException var2) {
            if (var2 instanceof SocketTimeoutException && this.this$0.currentRetryCount < this.this$0.request.getRetryCount()) {
               BaseCachePolicy var4 = this.this$0;
               ++var4.currentRetryCount;
               var4 = this.this$0;
               var4.rawCall = var4.request.getRawCall();
               if (this.this$0.canceled) {
                  this.this$0.rawCall.cancel();
               } else {
                  this.this$0.rawCall.enqueue(this);
               }
            } else if (!var1.isCanceled()) {
               com.lzy.okgo.model.Response var3 = com.lzy.okgo.model.Response.error(false, var1, (Response)null, var2);
               this.this$0.onError(var3);
            }

         }

         public void onResponse(Call var1, Response var2) throws IOException {
            int var3 = var2.code();
            com.lzy.okgo.model.Response var7;
            if (var3 != 404 && var3 < 500) {
               if (!this.this$0.onAnalysisResponse(var1, var2)) {
                  try {
                     Object var4 = this.this$0.request.getConverter().convertResponse(var2);
                     this.this$0.saveCache(var2.headers(), var4);
                     com.lzy.okgo.model.Response var8 = com.lzy.okgo.model.Response.success(false, var4, var1, var2);
                     this.this$0.onSuccess(var8);
                  } catch (Throwable var6) {
                     var7 = com.lzy.okgo.model.Response.error(false, var1, var2, var6);
                     this.this$0.onError(var7);
                     return;
                  }

               }
            } else {
               var7 = com.lzy.okgo.model.Response.error(false, var1, var2, HttpException.NET_ERROR());
               this.this$0.onError(var7);
            }
         }
      });
   }

   protected com.lzy.okgo.model.Response<T> requestNetworkSync() {
      Throwable var10000;
      label146: {
         int var1;
         boolean var10001;
         Response var3;
         try {
            var3 = this.rawCall.execute();
            var1 = var3.code();
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label146;
         }

         if (var1 != 404 && var1 < 500) {
            label134:
            try {
               Object var17 = this.request.getConverter().convertResponse(var3);
               this.saveCache(var3.headers(), var17);
               return com.lzy.okgo.model.Response.success(false, var17, this.rawCall, var3);
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label134;
            }
         } else {
            label136:
            try {
               com.lzy.okgo.model.Response var2 = com.lzy.okgo.model.Response.error(false, this.rawCall, var3, HttpException.NET_ERROR());
               return var2;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label136;
            }
         }
      }

      Throwable var16 = var10000;
      if (var16 instanceof SocketTimeoutException && this.currentRetryCount < this.request.getRetryCount()) {
         ++this.currentRetryCount;
         this.rawCall = this.request.getRawCall();
         if (this.canceled) {
            this.rawCall.cancel();
         } else {
            this.requestNetworkSync();
         }
      }

      return com.lzy.okgo.model.Response.error(false, this.rawCall, (Response)null, var16);
   }

   protected void runOnUiThread(Runnable var1) {
      OkGo.getInstance().getDelivery().post(var1);
   }
}
