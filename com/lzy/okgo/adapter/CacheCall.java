package com.lzy.okgo.adapter;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.policy.CachePolicy;
import com.lzy.okgo.cache.policy.DefaultCachePolicy;
import com.lzy.okgo.cache.policy.FirstCacheRequestPolicy;
import com.lzy.okgo.cache.policy.NoCachePolicy;
import com.lzy.okgo.cache.policy.NoneCacheRequestPolicy;
import com.lzy.okgo.cache.policy.RequestFailedCachePolicy;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;
import com.lzy.okgo.utils.HttpUtils;

public class CacheCall<T> implements Call<T> {
   private CachePolicy<T> policy = null;
   private Request<T, ? extends Request> request;

   public CacheCall(Request<T, ? extends Request> var1) {
      this.request = var1;
      this.policy = this.preparePolicy();
   }

   private CachePolicy<T> preparePolicy() {
      int var1 = null.$SwitchMap$com$lzy$okgo$cache$CacheMode[this.request.getCacheMode().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 5) {
                     this.policy = new RequestFailedCachePolicy(this.request);
                  }
               } else {
                  this.policy = new FirstCacheRequestPolicy(this.request);
               }
            } else {
               this.policy = new NoneCacheRequestPolicy(this.request);
            }
         } else {
            this.policy = new NoCachePolicy(this.request);
         }
      } else {
         this.policy = new DefaultCachePolicy(this.request);
      }

      if (this.request.getCachePolicy() != null) {
         this.policy = this.request.getCachePolicy();
      }

      HttpUtils.checkNotNull(this.policy, "policy == null");
      return this.policy;
   }

   public void cancel() {
      this.policy.cancel();
   }

   public Call<T> clone() {
      return new CacheCall(this.request);
   }

   public Response<T> execute() {
      CacheEntity var1 = this.policy.prepareCache();
      return this.policy.requestSync(var1);
   }

   public void execute(Callback<T> var1) {
      HttpUtils.checkNotNull(var1, "callback == null");
      CacheEntity var2 = this.policy.prepareCache();
      this.policy.requestAsync(var2, var1);
   }

   public Request getRequest() {
      return this.request;
   }

   public boolean isCanceled() {
      return this.policy.isCanceled();
   }

   public boolean isExecuted() {
      return this.policy.isExecuted();
   }
}
