package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class AsyncRequestQueue extends RequestQueue {
   private static final int DEFAULT_BLOCKING_THREAD_POOL_SIZE = 4;
   private final AsyncCache mAsyncCache;
   private ExecutorService mBlockingExecutor;
   private final Object mCacheInitializationLock;
   private ExecutorFactory mExecutorFactory;
   private volatile boolean mIsCacheInitialized;
   private final AsyncNetwork mNetwork;
   private ExecutorService mNonBlockingExecutor;
   private ScheduledExecutorService mNonBlockingScheduledExecutor;
   private final List<Request<?>> mRequestsAwaitingCacheInitialization;
   private final WaitingRequestManager mWaitingRequestManager;

   private AsyncRequestQueue(Cache var1, AsyncNetwork var2, AsyncCache var3, ResponseDelivery var4, ExecutorFactory var5) {
      super(var1, var2, 0, var4);
      this.mWaitingRequestManager = new WaitingRequestManager(this);
      this.mRequestsAwaitingCacheInitialization = new ArrayList();
      this.mIsCacheInitialized = false;
      this.mCacheInitializationLock = new Object[0];
      this.mAsyncCache = var3;
      this.mNetwork = var2;
      this.mExecutorFactory = var5;
   }

   // $FF: synthetic method
   AsyncRequestQueue(Cache var1, AsyncNetwork var2, AsyncCache var3, ResponseDelivery var4, ExecutorFactory var5, Object var6) {
      this(var1, var2, var3, var4, var5);
   }

   private void finishRequest(Request<?> var1, Response<?> var2, boolean var3) {
      if (var3) {
         var1.addMarker("network-cache-written");
      }

      var1.markDelivered();
      this.getResponseDelivery().postResponse(var1, var2);
      var1.notifyListenerResponseReceived(var2);
   }

   private static PriorityBlockingQueue<Runnable> getBlockingQueue() {
      return new PriorityBlockingQueue(11, new Comparator<Runnable>() {
         public int compare(Runnable var1, Runnable var2) {
            if (var1 instanceof RequestTask) {
               return var2 instanceof RequestTask ? ((RequestTask)var1).compareTo((RequestTask)var2) : 1;
            } else {
               byte var3;
               if (var2 instanceof RequestTask) {
                  var3 = -1;
               } else {
                  var3 = 0;
               }

               return var3;
            }
         }
      });
   }

   private void handleEntry(Cache.Entry var1, Request<?> var2) {
      if (var1 == null) {
         var2.addMarker("cache-miss");
         if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var2)) {
            this.sendRequestOverNetwork(var2);
         }

      } else {
         long var3 = System.currentTimeMillis();
         if (var1.isExpired(var3)) {
            var2.addMarker("cache-hit-expired");
            var2.setCacheEntry(var1);
            if (!this.mWaitingRequestManager.maybeAddToWaitingRequests(var2)) {
               this.sendRequestOverNetwork(var2);
            }

         } else {
            this.mBlockingExecutor.execute(new CacheParseTask(this, var2, var1, var3));
         }
      }
   }

   private void onCacheInitializationComplete() {
      // $FF: Couldn't be decompiled
   }

   <T> void beginRequest(Request<T> var1) {
      if (!this.mIsCacheInitialized) {
         label187: {
            Object var2 = this.mCacheInitializationLock;
            synchronized(var2){}

            Throwable var10000;
            boolean var10001;
            label180: {
               try {
                  if (!this.mIsCacheInitialized) {
                     this.mRequestsAwaitingCacheInitialization.add(var1);
                     return;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label180;
               }

               label174:
               try {
                  break label187;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label174;
               }
            }

            while(true) {
               Throwable var15 = var10000;

               try {
                  throw var15;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      if (var1.shouldCache()) {
         if (this.mAsyncCache != null) {
            this.mNonBlockingExecutor.execute(new CacheTask(this, var1));
         } else {
            this.mBlockingExecutor.execute(new CacheTask(this, var1));
         }
      } else {
         this.sendRequestOverNetwork(var1);
      }

   }

   <T> void sendRequestOverNetwork(Request<T> var1) {
      this.mNonBlockingExecutor.execute(new NetworkTask(this, var1));
   }

   public void start() {
      this.stop();
      this.mNonBlockingExecutor = this.mExecutorFactory.createNonBlockingExecutor(getBlockingQueue());
      this.mBlockingExecutor = this.mExecutorFactory.createBlockingExecutor(getBlockingQueue());
      this.mNonBlockingScheduledExecutor = this.mExecutorFactory.createNonBlockingScheduledExecutor();
      this.mNetwork.setBlockingExecutor(this.mBlockingExecutor);
      this.mNetwork.setNonBlockingExecutor(this.mNonBlockingExecutor);
      this.mNetwork.setNonBlockingScheduledExecutor(this.mNonBlockingScheduledExecutor);
      if (this.mAsyncCache != null) {
         this.mNonBlockingExecutor.execute(new Runnable(this) {
            final AsyncRequestQueue this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.mAsyncCache.initialize(new AsyncCache.OnWriteCompleteCallback(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onWriteComplete() {
                     this.this$1.this$0.onCacheInitializationComplete();
                  }
               });
            }
         });
      } else {
         this.mBlockingExecutor.execute(new Runnable(this) {
            final AsyncRequestQueue this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.getCache().initialize();
               this.this$0.mNonBlockingExecutor.execute(new Runnable(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void run() {
                     this.this$1.this$0.onCacheInitializationComplete();
                  }
               });
            }
         });
      }

   }

   public void stop() {
      ExecutorService var1 = this.mNonBlockingExecutor;
      if (var1 != null) {
         var1.shutdownNow();
         this.mNonBlockingExecutor = null;
      }

      var1 = this.mBlockingExecutor;
      if (var1 != null) {
         var1.shutdownNow();
         this.mBlockingExecutor = null;
      }

      ScheduledExecutorService var2 = this.mNonBlockingScheduledExecutor;
      if (var2 != null) {
         var2.shutdownNow();
         this.mNonBlockingScheduledExecutor = null;
      }

   }

   public static class Builder {
      private AsyncCache mAsyncCache = null;
      private Cache mCache = null;
      private ExecutorFactory mExecutorFactory = null;
      private final AsyncNetwork mNetwork;
      private ResponseDelivery mResponseDelivery = null;

      public Builder(AsyncNetwork var1) {
         if (var1 != null) {
            this.mNetwork = var1;
         } else {
            throw new IllegalArgumentException("Network cannot be null");
         }
      }

      private ExecutorFactory getDefaultExecutorFactory() {
         return new ExecutorFactory(this) {
            final Builder this$0;

            {
               this.this$0 = var1;
            }

            private ThreadPoolExecutor getNewThreadPoolExecutor(int var1, String var2, BlockingQueue<Runnable> var3) {
               return new ThreadPoolExecutor(0, var1, 60L, TimeUnit.SECONDS, var3, this.getThreadFactory(var2));
            }

            private ThreadFactory getThreadFactory(String var1) {
               return new ThreadFactory(this, var1) {
                  final <undefinedtype> this$1;
                  final String val$threadNameSuffix;

                  {
                     this.this$1 = var1;
                     this.val$threadNameSuffix = var2;
                  }

                  public Thread newThread(Runnable var1) {
                     Thread var2 = Executors.defaultThreadFactory().newThread(var1);
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Volley-");
                     var3.append(this.val$threadNameSuffix);
                     var2.setName(var3.toString());
                     return var2;
                  }
               };
            }

            public ExecutorService createBlockingExecutor(BlockingQueue<Runnable> var1) {
               return this.getNewThreadPoolExecutor(4, "BlockingExecutor", var1);
            }

            public ExecutorService createNonBlockingExecutor(BlockingQueue<Runnable> var1) {
               return this.getNewThreadPoolExecutor(1, "Non-BlockingExecutor", var1);
            }

            public ScheduledExecutorService createNonBlockingScheduledExecutor() {
               return new ScheduledThreadPoolExecutor(0, this.getThreadFactory("ScheduledExecutor"));
            }
         };
      }

      public AsyncRequestQueue build() {
         Cache var1 = this.mCache;
         if (var1 == null && this.mAsyncCache == null) {
            throw new IllegalArgumentException("You must set one of the cache objects");
         } else {
            if (var1 == null) {
               this.mCache = new ThrowingCache();
            }

            if (this.mResponseDelivery == null) {
               this.mResponseDelivery = new ExecutorDelivery(new Handler(Looper.getMainLooper()));
            }

            if (this.mExecutorFactory == null) {
               this.mExecutorFactory = this.getDefaultExecutorFactory();
            }

            return new AsyncRequestQueue(this.mCache, this.mNetwork, this.mAsyncCache, this.mResponseDelivery, this.mExecutorFactory);
         }
      }

      public Builder setAsyncCache(AsyncCache var1) {
         this.mAsyncCache = var1;
         return this;
      }

      public Builder setCache(Cache var1) {
         this.mCache = var1;
         return this;
      }

      public Builder setExecutorFactory(ExecutorFactory var1) {
         this.mExecutorFactory = var1;
         return this;
      }

      public Builder setResponseDelivery(ResponseDelivery var1) {
         this.mResponseDelivery = var1;
         return this;
      }
   }

   private class CacheParseTask<T> extends RequestTask<T> {
      Cache.Entry entry;
      long startTimeMillis;
      final AsyncRequestQueue this$0;

      CacheParseTask(AsyncRequestQueue var1, Request var2, Cache.Entry var3, long var4) {
         super(var2);
         this.this$0 = var1;
         this.entry = var3;
         this.startTimeMillis = var4;
      }

      public void run() {
         this.mRequest.addMarker("cache-hit");
         Response var1 = this.mRequest.parseNetworkResponse(new NetworkResponse(200, this.entry.data, false, 0L, this.entry.allResponseHeaders));
         this.mRequest.addMarker("cache-hit-parsed");
         if (!this.entry.refreshNeeded(this.startTimeMillis)) {
            this.this$0.getResponseDelivery().postResponse(this.mRequest, var1);
         } else {
            this.mRequest.addMarker("cache-hit-refresh-needed");
            this.mRequest.setCacheEntry(this.entry);
            var1.intermediate = true;
            if (!this.this$0.mWaitingRequestManager.maybeAddToWaitingRequests(this.mRequest)) {
               this.this$0.getResponseDelivery().postResponse(this.mRequest, var1, new Runnable(this) {
                  final CacheParseTask this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void run() {
                     this.this$1.this$0.sendRequestOverNetwork(this.this$1.mRequest);
                  }
               });
            } else {
               this.this$0.getResponseDelivery().postResponse(this.mRequest, var1);
            }
         }

      }
   }

   private class CachePutTask<T> extends RequestTask<T> {
      Response<?> response;
      final AsyncRequestQueue this$0;

      CachePutTask(AsyncRequestQueue var1, Request var2, Response var3) {
         super(var2);
         this.this$0 = var1;
         this.response = var3;
      }

      public void run() {
         if (this.this$0.mAsyncCache != null) {
            this.this$0.mAsyncCache.put(this.mRequest.getCacheKey(), this.response.cacheEntry, new AsyncCache.OnWriteCompleteCallback(this) {
               final CachePutTask this$1;

               {
                  this.this$1 = var1;
               }

               public void onWriteComplete() {
                  this.this$1.this$0.finishRequest(this.this$1.mRequest, this.this$1.response, true);
               }
            });
         } else {
            this.this$0.getCache().put(this.mRequest.getCacheKey(), this.response.cacheEntry);
            this.this$0.finishRequest(this.mRequest, this.response, true);
         }

      }
   }

   private class CacheTask<T> extends RequestTask<T> {
      final AsyncRequestQueue this$0;

      CacheTask(AsyncRequestQueue var1, Request var2) {
         super(var2);
         this.this$0 = var1;
      }

      public void run() {
         if (this.mRequest.isCanceled()) {
            this.mRequest.finish("cache-discard-canceled");
         } else {
            this.mRequest.addMarker("cache-queue-take");
            if (this.this$0.mAsyncCache != null) {
               this.this$0.mAsyncCache.get(this.mRequest.getCacheKey(), new AsyncCache.OnGetCompleteCallback(this) {
                  final CacheTask this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onGetComplete(Cache.Entry var1) {
                     this.this$1.this$0.handleEntry(var1, this.this$1.mRequest);
                  }
               });
            } else {
               Cache.Entry var1 = this.this$0.getCache().get(this.mRequest.getCacheKey());
               this.this$0.handleEntry(var1, this.mRequest);
            }

         }
      }
   }

   public abstract static class ExecutorFactory {
      public abstract ExecutorService createBlockingExecutor(BlockingQueue<Runnable> var1);

      public abstract ExecutorService createNonBlockingExecutor(BlockingQueue<Runnable> var1);

      public abstract ScheduledExecutorService createNonBlockingScheduledExecutor();
   }

   private class NetworkParseTask<T> extends RequestTask<T> {
      NetworkResponse networkResponse;
      final AsyncRequestQueue this$0;

      NetworkParseTask(AsyncRequestQueue var1, Request var2, NetworkResponse var3) {
         super(var2);
         this.this$0 = var1;
         this.networkResponse = var3;
      }

      public void run() {
         Response var1 = this.mRequest.parseNetworkResponse(this.networkResponse);
         this.mRequest.addMarker("network-parse-complete");
         if (this.mRequest.shouldCache() && var1.cacheEntry != null) {
            if (this.this$0.mAsyncCache != null) {
               this.this$0.mNonBlockingExecutor.execute(this.this$0.new CachePutTask(this.this$0, this.mRequest, var1));
            } else {
               this.this$0.mBlockingExecutor.execute(this.this$0.new CachePutTask(this.this$0, this.mRequest, var1));
            }
         } else {
            this.this$0.finishRequest(this.mRequest, var1, false);
         }

      }
   }

   private class NetworkTask<T> extends RequestTask<T> {
      final AsyncRequestQueue this$0;

      NetworkTask(AsyncRequestQueue var1, Request var2) {
         super(var2);
         this.this$0 = var1;
      }

      public void run() {
         if (this.mRequest.isCanceled()) {
            this.mRequest.finish("network-discard-cancelled");
            this.mRequest.notifyListenerResponseNotUsable();
         } else {
            long var1 = SystemClock.elapsedRealtime();
            this.mRequest.addMarker("network-queue-take");
            this.this$0.mNetwork.performRequest(this.mRequest, new AsyncNetwork.OnRequestComplete(this, var1) {
               final NetworkTask this$1;
               final long val$startTimeMs;

               {
                  this.this$1 = var1;
                  this.val$startTimeMs = var2;
               }

               public void onError(VolleyError var1) {
                  var1.setNetworkTimeMs(SystemClock.elapsedRealtime() - this.val$startTimeMs);
                  this.this$1.this$0.mBlockingExecutor.execute(this.this$1.this$0.new ParseErrorTask(this.this$1.this$0, this.this$1.mRequest, var1));
               }

               public void onSuccess(NetworkResponse var1) {
                  this.this$1.mRequest.addMarker("network-http-complete");
                  if (var1.notModified && this.this$1.mRequest.hasHadResponseDelivered()) {
                     this.this$1.mRequest.finish("not-modified");
                     this.this$1.mRequest.notifyListenerResponseNotUsable();
                  } else {
                     this.this$1.this$0.mBlockingExecutor.execute(this.this$1.this$0.new NetworkParseTask(this.this$1.this$0, this.this$1.mRequest, var1));
                  }
               }
            });
         }
      }
   }

   private class ParseErrorTask<T> extends RequestTask<T> {
      final AsyncRequestQueue this$0;
      VolleyError volleyError;

      ParseErrorTask(AsyncRequestQueue var1, Request var2, VolleyError var3) {
         super(var2);
         this.this$0 = var1;
         this.volleyError = var3;
      }

      public void run() {
         VolleyError var1 = this.mRequest.parseNetworkError(this.volleyError);
         this.this$0.getResponseDelivery().postError(this.mRequest, var1);
         this.mRequest.notifyListenerResponseNotUsable();
      }
   }

   private static class ThrowingCache implements Cache {
      private ThrowingCache() {
      }

      // $FF: synthetic method
      ThrowingCache(Object var1) {
         this();
      }

      public void clear() {
         throw new UnsupportedOperationException();
      }

      public Cache.Entry get(String var1) {
         throw new UnsupportedOperationException();
      }

      public void initialize() {
         throw new UnsupportedOperationException();
      }

      public void invalidate(String var1, boolean var2) {
         throw new UnsupportedOperationException();
      }

      public void put(String var1, Cache.Entry var2) {
         throw new UnsupportedOperationException();
      }

      public void remove(String var1) {
         throw new UnsupportedOperationException();
      }
   }
}
