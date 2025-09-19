package com.tpln.webview.utils;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class HttpDnsCacheManager {
   private long defaultTtl;
   private final ConcurrentHashMap<String, CacheEntry> httpDnsCacheMap;

   private HttpDnsCacheManager() {
      this.httpDnsCacheMap = new ConcurrentHashMap();
      this.defaultTtl = TimeUnit.HOURS.toMillis(12L);
   }

   // $FF: synthetic method
   HttpDnsCacheManager(Object var1) {
      this();
   }

   public static HttpDnsCacheManager getInstance() {
      return HttpDnsCacheManager.SingletonHolder.INSTANCE;
   }

   public void cacheHttpDnsIp(String var1, String var2) {
      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         long var3 = System.currentTimeMillis();
         long var5 = this.defaultTtl;
         this.httpDnsCacheMap.put(var1, new CacheEntry(var2, var3 + var5));
      }

   }

   public void clearCache() {
      this.httpDnsCacheMap.clear();
   }

   public void clearCache(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         if (this.httpDnsCacheMap.containsKey(var1)) {
            this.httpDnsCacheMap.remove(var1);
         }

      }
   }

   public int getCacheSize() {
      return this.httpDnsCacheMap.size();
   }

   public String getCachedIp(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         CacheEntry var2 = (CacheEntry)this.httpDnsCacheMap.get(var1);
         if (var2 != null) {
            if (var2.isExpired()) {
               this.httpDnsCacheMap.remove(var1);
               return null;
            } else {
               return var2.getIp();
            }
         } else {
            return null;
         }
      }
   }

   public void setDefaultTtl(long var1) {
      this.defaultTtl = var1;
   }

   private static class CacheEntry {
      private final long expireTime;
      private final String ip;

      CacheEntry(String var1, long var2) {
         this.ip = var1;
         this.expireTime = var2;
      }

      String getIp() {
         return this.ip;
      }

      boolean isExpired() {
         boolean var1;
         if (System.currentTimeMillis() > this.expireTime) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private static class SingletonHolder {
      private static final HttpDnsCacheManager INSTANCE = new HttpDnsCacheManager();
   }
}
