package com.android.volley;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.os.Build.VERSION;
import java.util.concurrent.BlockingQueue;

public class NetworkDispatcher extends Thread {
   private final Cache mCache;
   private final ResponseDelivery mDelivery;
   private final Network mNetwork;
   private final BlockingQueue<Request<?>> mQueue;
   private volatile boolean mQuit = false;

   public NetworkDispatcher(BlockingQueue<Request<?>> var1, Network var2, Cache var3, ResponseDelivery var4) {
      this.mQueue = var1;
      this.mNetwork = var2;
      this.mCache = var3;
      this.mDelivery = var4;
   }

   private void addTrafficStatsTag(Request<?> var1) {
      if (VERSION.SDK_INT >= 14) {
         TrafficStats.setThreadStatsTag(var1.getTrafficStatsTag());
      }

   }

   private void parseAndDeliverNetworkError(Request<?> var1, VolleyError var2) {
      var2 = var1.parseNetworkError(var2);
      this.mDelivery.postError(var1, var2);
   }

   private void processRequest() throws InterruptedException {
      this.processRequest((Request)this.mQueue.take());
   }

   void processRequest(Request<?> var1) {
      long var2 = SystemClock.elapsedRealtime();
      var1.sendEvent(3);

      try {
         var1.addMarker("network-queue-take");
         if (var1.isCanceled()) {
            var1.finish("network-discard-cancelled");
            var1.notifyListenerResponseNotUsable();
            return;
         }

         this.addTrafficStatsTag(var1);
         NetworkResponse var12 = this.mNetwork.performRequest(var1);
         var1.addMarker("network-http-complete");
         if (var12.notModified && var1.hasHadResponseDelivered()) {
            var1.finish("not-modified");
            var1.notifyListenerResponseNotUsable();
            return;
         }

         Response var13 = var1.parseNetworkResponse(var12);
         var1.addMarker("network-parse-complete");
         if (var1.shouldCache() && var13.cacheEntry != null) {
            this.mCache.put(var1.getCacheKey(), var13.cacheEntry);
            var1.addMarker("network-cache-written");
         }

         var1.markDelivered();
         this.mDelivery.postResponse(var1, var13);
         var1.notifyListenerResponseReceived(var13);
      } catch (VolleyError var9) {
         var9.setNetworkTimeMs(SystemClock.elapsedRealtime() - var2);
         this.parseAndDeliverNetworkError(var1, var9);
         var1.notifyListenerResponseNotUsable();
      } catch (Exception var10) {
         VolleyLog.e(var10, "Unhandled exception %s", var10.toString());
         VolleyError var4 = new VolleyError(var10);
         var4.setNetworkTimeMs(SystemClock.elapsedRealtime() - var2);
         this.mDelivery.postError(var1, var4);
         var1.notifyListenerResponseNotUsable();
      } finally {
         var1.sendEvent(4);
      }

   }

   public void quit() {
      this.mQuit = true;
      this.interrupt();
   }

   public void run() {
      Process.setThreadPriority(10);

      while(true) {
         while(true) {
            try {
               this.processRequest();
            } catch (InterruptedException var2) {
               if (this.mQuit) {
                  Thread.currentThread().interrupt();
                  return;
               }

               VolleyLog.e("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it");
            }
         }
      }
   }
}
