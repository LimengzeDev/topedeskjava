package com.android.volley;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

public class CacheDispatcher extends Thread {
   private static final boolean DEBUG;
   private final Cache mCache;
   private final BlockingQueue<Request<?>> mCacheQueue;
   private final ResponseDelivery mDelivery;
   private final BlockingQueue<Request<?>> mNetworkQueue;
   private volatile boolean mQuit = false;
   private final WaitingRequestManager mWaitingRequestManager;

   static {
      DEBUG = VolleyLog.DEBUG;
   }

   public CacheDispatcher(BlockingQueue<Request<?>> var1, BlockingQueue<Request<?>> var2, Cache var3, ResponseDelivery var4) {
      this.mCacheQueue = var1;
      this.mNetworkQueue = var2;
      this.mCache = var3;
      this.mDelivery = var4;
      this.mWaitingRequestManager = new WaitingRequestManager(this, var2, var4);
   }

   private void processRequest() throws InterruptedException {
      this.processRequest((Request)this.mCacheQueue.take());
   }

   void processRequest(Request<?> var1) throws InterruptedException {
      var1.addMarker("cache-queue-take");
      var1.sendEvent(1);

      label871: {
         Throwable var10000;
         label875: {
            boolean var10001;
            label869: {
               try {
                  if (!var1.isCanceled()) {
                     break label869;
                  }

                  var1.finish("cache-discard-canceled");
               } catch (Throwable var78) {
                  var10000 = var78;
                  var10001 = false;
                  break label875;
               }

               var1.sendEvent(2);
               return;
            }

            Cache.Entry var5;
            try {
               var5 = this.mCache.get(var1.getCacheKey());
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label875;
            }

            if (var5 == null) {
               label830: {
                  try {
                     var1.addMarker("cache-miss");
                     if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var1)) {
                        this.mNetworkQueue.put(var1);
                     }
                  } catch (Throwable var71) {
                     var10000 = var71;
                     var10001 = false;
                     break label830;
                  }

                  var1.sendEvent(2);
                  return;
               }
            } else {
               label879: {
                  long var2;
                  label862: {
                     try {
                        var2 = System.currentTimeMillis();
                        if (!var5.isExpired(var2)) {
                           break label862;
                        }

                        var1.addMarker("cache-hit-expired");
                        var1.setCacheEntry(var5);
                        if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var1)) {
                           this.mNetworkQueue.put(var1);
                        }
                     } catch (Throwable var77) {
                        var10000 = var77;
                        var10001 = false;
                        break label879;
                     }

                     var1.sendEvent(2);
                     return;
                  }

                  Response var79;
                  try {
                     var1.addMarker("cache-hit");
                     NetworkResponse var4 = new NetworkResponse(var5.data, var5.responseHeaders);
                     var79 = var1.parseNetworkResponse(var4);
                     var1.addMarker("cache-hit-parsed");
                     if (!var79.isSuccess()) {
                        var1.addMarker("cache-parsing-failed");
                        this.mCache.invalidate(var1.getCacheKey(), true);
                        var1.setCacheEntry((Cache.Entry)null);
                        if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var1)) {
                           this.mNetworkQueue.put(var1);
                        }
                        break label871;
                     }
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label879;
                  }

                  label878: {
                     try {
                        if (!var5.refreshNeeded(var2)) {
                           this.mDelivery.postResponse(var1, var79);
                           break label878;
                        }
                     } catch (Throwable var74) {
                        var10000 = var74;
                        var10001 = false;
                        break label879;
                     }

                     try {
                        var1.addMarker("cache-hit-refresh-needed");
                        var1.setCacheEntry(var5);
                        var79.intermediate = true;
                        if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var1)) {
                           ResponseDelivery var81 = this.mDelivery;
                           Runnable var6 = new Runnable(this, var1) {
                              final CacheDispatcher this$0;
                              final Request val$request;

                              {
                                 this.this$0 = var1;
                                 this.val$request = var2;
                              }

                              public void run() {
                                 try {
                                    this.this$0.mNetworkQueue.put(this.val$request);
                                 } catch (InterruptedException var2) {
                                    Thread.currentThread().interrupt();
                                 }

                              }
                           };
                           var81.postResponse(var1, var79, var6);
                           break label878;
                        }
                     } catch (Throwable var73) {
                        var10000 = var73;
                        var10001 = false;
                        break label879;
                     }

                     try {
                        this.mDelivery.postResponse(var1, var79);
                     } catch (Throwable var72) {
                        var10000 = var72;
                        var10001 = false;
                        break label879;
                     }
                  }

                  var1.sendEvent(2);
                  return;
               }
            }
         }

         Throwable var80 = var10000;
         var1.sendEvent(2);
         throw var80;
      }

      var1.sendEvent(2);
   }

   public void quit() {
      this.mQuit = true;
      this.interrupt();
   }

   public void run() {
      if (DEBUG) {
         VolleyLog.v("start new dispatcher");
      }

      Process.setThreadPriority(10);
      this.mCache.initialize();

      while(true) {
         while(true) {
            try {
               this.processRequest();
            } catch (InterruptedException var2) {
               if (this.mQuit) {
                  Thread.currentThread().interrupt();
                  return;
               }

               VolleyLog.e("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it");
            }
         }
      }
   }
}
