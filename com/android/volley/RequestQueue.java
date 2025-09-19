package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class RequestQueue {
   private static final int DEFAULT_NETWORK_THREAD_POOL_SIZE = 4;
   private final Cache mCache;
   private CacheDispatcher mCacheDispatcher;
   private final PriorityBlockingQueue<Request<?>> mCacheQueue;
   private final Set<Request<?>> mCurrentRequests;
   private final ResponseDelivery mDelivery;
   private final NetworkDispatcher[] mDispatchers;
   private final List<RequestEventListener> mEventListeners;
   private final List<RequestFinishedListener> mFinishedListeners;
   private final Network mNetwork;
   private final PriorityBlockingQueue<Request<?>> mNetworkQueue;
   private final AtomicInteger mSequenceGenerator;

   public RequestQueue(Cache var1, Network var2) {
      this(var1, var2, 4);
   }

   public RequestQueue(Cache var1, Network var2, int var3) {
      this(var1, var2, var3, new ExecutorDelivery(new Handler(Looper.getMainLooper())));
   }

   public RequestQueue(Cache var1, Network var2, int var3, ResponseDelivery var4) {
      this.mSequenceGenerator = new AtomicInteger();
      this.mCurrentRequests = new HashSet();
      this.mCacheQueue = new PriorityBlockingQueue();
      this.mNetworkQueue = new PriorityBlockingQueue();
      this.mFinishedListeners = new ArrayList();
      this.mEventListeners = new ArrayList();
      this.mCache = var1;
      this.mNetwork = var2;
      this.mDispatchers = new NetworkDispatcher[var3];
      this.mDelivery = var4;
   }

   public <T> Request<T> add(Request<T> param1) {
      // $FF: Couldn't be decompiled
   }

   public void addRequestEventListener(RequestEventListener param1) {
      // $FF: Couldn't be decompiled
   }

   @Deprecated
   public <T> void addRequestFinishedListener(RequestFinishedListener<T> param1) {
      // $FF: Couldn't be decompiled
   }

   <T> void beginRequest(Request<T> var1) {
      if (!var1.shouldCache()) {
         this.sendRequestOverNetwork(var1);
      } else {
         this.mCacheQueue.add(var1);
      }

   }

   public void cancelAll(RequestFilter var1) {
      Set var2 = this.mCurrentRequests;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var3;
         try {
            var3 = this.mCurrentRequests.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Request var4 = (Request)var3.next();
                  if (var1.apply(var4)) {
                     var4.cancel();
                  }
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public void cancelAll(Object var1) {
      if (var1 != null) {
         this.cancelAll(new RequestFilter(this, var1) {
            final RequestQueue this$0;
            final Object val$tag;

            {
               this.this$0 = var1;
               this.val$tag = var2;
            }

            public boolean apply(Request<?> var1) {
               boolean var2;
               if (var1.getTag() == this.val$tag) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return var2;
            }
         });
      } else {
         throw new IllegalArgumentException("Cannot cancelAll with a null tag");
      }
   }

   <T> void finish(Request<T> param1) {
      // $FF: Couldn't be decompiled
   }

   public Cache getCache() {
      return this.mCache;
   }

   public ResponseDelivery getResponseDelivery() {
      return this.mDelivery;
   }

   public int getSequenceNumber() {
      return this.mSequenceGenerator.incrementAndGet();
   }

   public void removeRequestEventListener(RequestEventListener param1) {
      // $FF: Couldn't be decompiled
   }

   @Deprecated
   public <T> void removeRequestFinishedListener(RequestFinishedListener<T> param1) {
      // $FF: Couldn't be decompiled
   }

   void sendRequestEvent(Request<?> var1, int var2) {
      List var3 = this.mEventListeners;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label198: {
         Iterator var4;
         try {
            var4 = this.mEventListeners.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label198;
         }

         while(true) {
            try {
               if (var4.hasNext()) {
                  ((RequestEventListener)var4.next()).onRequestEvent(var1, var2);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   <T> void sendRequestOverNetwork(Request<T> var1) {
      this.mNetworkQueue.add(var1);
   }

   public void start() {
      this.stop();
      CacheDispatcher var2 = new CacheDispatcher(this.mCacheQueue, this.mNetworkQueue, this.mCache, this.mDelivery);
      this.mCacheDispatcher = var2;
      var2.start();

      for(int var1 = 0; var1 < this.mDispatchers.length; ++var1) {
         NetworkDispatcher var3 = new NetworkDispatcher(this.mNetworkQueue, this.mNetwork, this.mCache, this.mDelivery);
         this.mDispatchers[var1] = var3;
         var3.start();
      }

   }

   public void stop() {
      CacheDispatcher var3 = this.mCacheDispatcher;
      if (var3 != null) {
         var3.quit();
      }

      NetworkDispatcher[] var4 = this.mDispatchers;
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         NetworkDispatcher var5 = var4[var1];
         if (var5 != null) {
            var5.quit();
         }
      }

   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface RequestEvent {
      int REQUEST_CACHE_LOOKUP_FINISHED = 2;
      int REQUEST_CACHE_LOOKUP_STARTED = 1;
      int REQUEST_FINISHED = 5;
      int REQUEST_NETWORK_DISPATCH_FINISHED = 4;
      int REQUEST_NETWORK_DISPATCH_STARTED = 3;
      int REQUEST_QUEUED = 0;
   }

   public interface RequestEventListener {
      void onRequestEvent(Request<?> var1, int var2);
   }

   public interface RequestFilter {
      boolean apply(Request<?> var1);
   }

   @Deprecated
   public interface RequestFinishedListener<T> {
      void onRequestFinished(Request<T> var1);
   }
}
