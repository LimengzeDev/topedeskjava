package com.android.volley.toolbox;

import com.android.volley.AsyncCache;
import com.android.volley.Cache;

public class NoAsyncCache extends AsyncCache {
   public void clear(AsyncCache.OnWriteCompleteCallback var1) {
      var1.onWriteComplete();
   }

   public void get(String var1, AsyncCache.OnGetCompleteCallback var2) {
      var2.onGetComplete((Cache.Entry)null);
   }

   public void initialize(AsyncCache.OnWriteCompleteCallback var1) {
      var1.onWriteComplete();
   }

   public void invalidate(String var1, boolean var2, AsyncCache.OnWriteCompleteCallback var3) {
      var3.onWriteComplete();
   }

   public void put(String var1, Cache.Entry var2, AsyncCache.OnWriteCompleteCallback var3) {
      var3.onWriteComplete();
   }

   public void remove(String var1, AsyncCache.OnWriteCompleteCallback var2) {
      var2.onWriteComplete();
   }
}
