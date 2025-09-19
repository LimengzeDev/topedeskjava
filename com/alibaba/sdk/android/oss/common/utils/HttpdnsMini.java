package com.alibaba.sdk.android.oss.common.utils;

import com.alibaba.sdk.android.oss.common.OSSLog;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpdnsMini {
   private static final String ACCOUNT_ID = "181345";
   private static final int EMPTY_RESULT_HOST_TTL = 30;
   private static final int MAX_HOLD_HOST_NUM = 100;
   private static final int MAX_THREAD_NUM = 5;
   private static final int RESOLVE_TIMEOUT_IN_SEC = 10;
   private static final String SERVER_IP = "203.107.1.1";
   private static final String TAG = "HttpDnsMini";
   private static HttpdnsMini instance;
   private ConcurrentMap<String, HostObject> hostManager = new ConcurrentHashMap();
   private ExecutorService pool = Executors.newFixedThreadPool(5);

   private HttpdnsMini() {
   }

   // $FF: synthetic method
   static ConcurrentMap access$000(HttpdnsMini var0) {
      return var0.hostManager;
   }

   public static HttpdnsMini getInstance() {
      if (instance == null) {
         Class var0 = HttpdnsMini.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  HttpdnsMini var1 = new HttpdnsMini();
                  instance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   public String getIpByHostAsync(String var1) {
      HostObject var3 = (HostObject)this.hostManager.get(var1);
      StringBuilder var2;
      if (var3 == null || var3.isExpired()) {
         var2 = new StringBuilder();
         var2.append("[httpdnsmini] - refresh host: ");
         var2.append(var1);
         OSSLog.logDebug(var2.toString());
         this.pool.submit(new QueryHostTask(this, var1));
      }

      var2 = null;
      var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isStillAvailable()) {
            var1 = var3.getIp();
         }
      }

      return var1;
   }

   class HostObject {
      private String hostName;
      private String ip;
      private long queryTime;
      final HttpdnsMini this$0;
      private long ttl;

      HostObject(HttpdnsMini var1) {
         this.this$0 = var1;
      }

      public String getHostName() {
         return this.hostName;
      }

      public String getIp() {
         return this.ip;
      }

      public long getQueryTime() {
         return this.queryTime;
      }

      public long getTtl() {
         return this.ttl;
      }

      public boolean isExpired() {
         boolean var1;
         if (this.getQueryTime() + this.ttl < System.currentTimeMillis() / 1000L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isStillAvailable() {
         boolean var1;
         if (this.getQueryTime() + this.ttl + 600L > System.currentTimeMillis() / 1000L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void setHostName(String var1) {
         this.hostName = var1;
      }

      public void setIp(String var1) {
         this.ip = var1;
      }

      public void setQueryTime(long var1) {
         this.queryTime = var1;
      }

      public void setTtl(long var1) {
         this.ttl = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("[hostName=");
         var1.append(this.getHostName());
         var1.append(", ip=");
         var1.append(this.ip);
         var1.append(", ttl=");
         var1.append(this.getTtl());
         var1.append(", queryTime=");
         var1.append(this.queryTime);
         var1.append("]");
         return var1.toString();
      }
   }

   class QueryHostTask implements Callable<String> {
      private boolean hasRetryed;
      private String hostName;
      final HttpdnsMini this$0;

      public QueryHostTask(HttpdnsMini var1, String var2) {
         this.this$0 = var1;
         this.hasRetryed = false;
         this.hostName = var2;
      }

      public String call() {
         // $FF: Couldn't be decompiled
      }
   }
}
