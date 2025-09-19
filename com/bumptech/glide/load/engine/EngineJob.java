package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {
   private static final EngineResourceFactory DEFAULT_FACTORY = new EngineResourceFactory();
   private final GlideExecutor animationExecutor;
   final ResourceCallbacksAndExecutors cbs;
   DataSource dataSource;
   private DecodeJob<R> decodeJob;
   private final GlideExecutor diskCacheExecutor;
   private final EngineJobListener engineJobListener;
   EngineResource<?> engineResource;
   private final EngineResourceFactory engineResourceFactory;
   GlideException exception;
   private boolean hasLoadFailed;
   private boolean hasResource;
   private boolean isCacheable;
   private volatile boolean isCancelled;
   private boolean isLoadedFromAlternateCacheKey;
   private Key key;
   private boolean onlyRetrieveFromCache;
   private final AtomicInteger pendingCallbacks;
   private final Pools.Pool<EngineJob<?>> pool;
   private Resource<?> resource;
   private final EngineResource.ResourceListener resourceListener;
   private final GlideExecutor sourceExecutor;
   private final GlideExecutor sourceUnlimitedExecutor;
   private final StateVerifier stateVerifier;
   private boolean useAnimationPool;
   private boolean useUnlimitedSourceGeneratorPool;

   EngineJob(GlideExecutor var1, GlideExecutor var2, GlideExecutor var3, GlideExecutor var4, EngineJobListener var5, EngineResource.ResourceListener var6, Pools.Pool<EngineJob<?>> var7) {
      this(var1, var2, var3, var4, var5, var6, var7, DEFAULT_FACTORY);
   }

   EngineJob(GlideExecutor var1, GlideExecutor var2, GlideExecutor var3, GlideExecutor var4, EngineJobListener var5, EngineResource.ResourceListener var6, Pools.Pool<EngineJob<?>> var7, EngineResourceFactory var8) {
      this.cbs = new ResourceCallbacksAndExecutors();
      this.stateVerifier = StateVerifier.newInstance();
      this.pendingCallbacks = new AtomicInteger();
      this.diskCacheExecutor = var1;
      this.sourceExecutor = var2;
      this.sourceUnlimitedExecutor = var3;
      this.animationExecutor = var4;
      this.engineJobListener = var5;
      this.resourceListener = var6;
      this.pool = var7;
      this.engineResourceFactory = var8;
   }

   private GlideExecutor getActiveSourceExecutor() {
      GlideExecutor var1;
      if (this.useUnlimitedSourceGeneratorPool) {
         var1 = this.sourceUnlimitedExecutor;
      } else if (this.useAnimationPool) {
         var1 = this.animationExecutor;
      } else {
         var1 = this.sourceExecutor;
      }

      return var1;
   }

   private boolean isDone() {
      boolean var1;
      if (!this.hasLoadFailed && !this.hasResource && !this.isCancelled) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void release() {
      synchronized(this){}

      try {
         if (this.key == null) {
            IllegalArgumentException var1 = new IllegalArgumentException();
            throw var1;
         }

         this.cbs.clear();
         this.key = null;
         this.engineResource = null;
         this.resource = null;
         this.hasLoadFailed = false;
         this.isCancelled = false;
         this.hasResource = false;
         this.isLoadedFromAlternateCacheKey = false;
         this.decodeJob.release(false);
         this.decodeJob = null;
         this.exception = null;
         this.dataSource = null;
         this.pool.release(this);
      } finally {
         ;
      }

   }

   void addCallback(ResourceCallback var1, Executor var2) {
      synchronized(this){}

      Throwable var10000;
      label292: {
         boolean var4;
         boolean var10001;
         try {
            this.stateVerifier.throwIfRecycled();
            this.cbs.add(var1, var2);
            var4 = this.hasResource;
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label292;
         }

         boolean var3 = true;
         if (var4) {
            try {
               this.incrementPendingCallbacks(1);
               CallResourceReady var5 = new CallResourceReady(this, var1);
               var2.execute(var5);
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label292;
            }
         } else {
            try {
               if (this.hasLoadFailed) {
                  this.incrementPendingCallbacks(1);
                  CallLoadFailed var37 = new CallLoadFailed(this, var1);
                  var2.execute(var37);
                  return;
               }
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label292;
            }

            label270: {
               try {
                  if (!this.isCancelled) {
                     break label270;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label292;
               }

               var3 = false;
            }

            try {
               Preconditions.checkArgument(var3, "Cannot add callbacks to a cancelled EngineJob");
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label292;
            }
         }

         return;
      }

      Throwable var36 = var10000;
      throw var36;
   }

   void callCallbackOnLoadFailed(ResourceCallback var1) {
      try {
         var1.onLoadFailed(this.exception);
      } catch (Throwable var3) {
         throw new CallbackException(var3);
      }
   }

   void callCallbackOnResourceReady(ResourceCallback var1) {
      try {
         var1.onResourceReady(this.engineResource, this.dataSource, this.isLoadedFromAlternateCacheKey);
      } catch (Throwable var3) {
         throw new CallbackException(var3);
      }
   }

   void cancel() {
      if (!this.isDone()) {
         this.isCancelled = true;
         this.decodeJob.cancel();
         this.engineJobListener.onEngineJobCancelled(this, this.key);
      }
   }

   void decrementPendingCallbacks() {
      synchronized(this){}

      EngineResource var3;
      label329: {
         Throwable var10000;
         boolean var10001;
         label330: {
            int var1;
            try {
               this.stateVerifier.throwIfRecycled();
               Preconditions.checkArgument(this.isDone(), "Not yet complete!");
               var1 = this.pendingCallbacks.decrementAndGet();
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label330;
            }

            boolean var2;
            if (var1 >= 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            try {
               Preconditions.checkArgument(var2, "Can't decrement below 0");
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label330;
            }

            if (var1 == 0) {
               try {
                  var3 = this.engineResource;
                  this.release();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label330;
               }
            } else {
               var3 = null;
            }

            label312:
            try {
               break label329;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label312;
            }
         }

         while(true) {
            Throwable var34 = var10000;

            try {
               throw var34;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               continue;
            }
         }
      }

      if (var3 != null) {
         var3.release();
      }

   }

   public StateVerifier getVerifier() {
      return this.stateVerifier;
   }

   void incrementPendingCallbacks(int var1) {
      synchronized(this){}

      Throwable var10000;
      label84: {
         boolean var10001;
         EngineResource var2;
         try {
            Preconditions.checkArgument(this.isDone(), "Not yet complete!");
            if (this.pendingCallbacks.getAndAdd(var1) != 0) {
               return;
            }

            var2 = this.engineResource;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label84;
         }

         if (var2 == null) {
            return;
         }

         label75:
         try {
            var2.acquire();
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label75;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   EngineJob<R> init(Key var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      synchronized(this){}

      try {
         this.key = var1;
         this.isCacheable = var2;
         this.useUnlimitedSourceGeneratorPool = var3;
         this.useAnimationPool = var4;
         this.onlyRetrieveFromCache = var5;
      } finally {
         ;
      }

      return this;
   }

   boolean isCancelled() {
      synchronized(this){}

      boolean var1;
      try {
         var1 = this.isCancelled;
      } finally {
         ;
      }

      return var1;
   }

   void notifyCallbacksOfException() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label371: {
         try {
            this.stateVerifier.throwIfRecycled();
            if (this.isCancelled) {
               this.release();
               return;
            }
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label371;
         }

         Key var33;
         ResourceCallbacksAndExecutors var2;
         label365: {
            IllegalStateException var1;
            label364: {
               try {
                  if (!this.cbs.isEmpty()) {
                     if (this.hasLoadFailed) {
                        break label364;
                     }

                     this.hasLoadFailed = true;
                     var33 = this.key;
                     var2 = this.cbs.copy();
                     this.incrementPendingCallbacks(var2.size() + 1);
                     break label365;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label371;
               }

               try {
                  var1 = new IllegalStateException("Received an exception without any callbacks to notify");
                  throw var1;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label371;
               }
            }

            try {
               var1 = new IllegalStateException("Already failed once");
               throw var1;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               break label371;
            }
         }

         this.engineJobListener.onEngineJobComplete(this, var33, (EngineResource)null);
         Iterator var34 = var2.iterator();

         while(var34.hasNext()) {
            ResourceCallbackAndExecutor var36 = (ResourceCallbackAndExecutor)var34.next();
            var36.executor.execute(new CallLoadFailed(this, var36.cb));
         }

         this.decrementPendingCallbacks();
         return;
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   void notifyCallbacksOfResult() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label371: {
         try {
            this.stateVerifier.throwIfRecycled();
            if (this.isCancelled) {
               this.resource.recycle();
               this.release();
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label371;
         }

         ResourceCallbacksAndExecutors var2;
         EngineResource var34;
         Key var3;
         label365: {
            IllegalStateException var1;
            label364: {
               try {
                  if (!this.cbs.isEmpty()) {
                     if (this.hasResource) {
                        break label364;
                     }

                     this.engineResource = this.engineResourceFactory.build(this.resource, this.isCacheable, this.key, this.resourceListener);
                     this.hasResource = true;
                     var2 = this.cbs.copy();
                     this.incrementPendingCallbacks(var2.size() + 1);
                     var3 = this.key;
                     var34 = this.engineResource;
                     break label365;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label371;
               }

               try {
                  var1 = new IllegalStateException("Received a resource without any callbacks to notify");
                  throw var1;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label371;
               }
            }

            try {
               var1 = new IllegalStateException("Already have resource");
               throw var1;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label371;
            }
         }

         this.engineJobListener.onEngineJobComplete(this, var3, var34);
         Iterator var37 = var2.iterator();

         while(var37.hasNext()) {
            ResourceCallbackAndExecutor var35 = (ResourceCallbackAndExecutor)var37.next();
            var35.executor.execute(new CallResourceReady(this, var35.cb));
         }

         this.decrementPendingCallbacks();
         return;
      }

      while(true) {
         Throwable var36 = var10000;

         try {
            throw var36;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   public void onLoadFailed(GlideException param1) {
      // $FF: Couldn't be decompiled
   }

   public void onResourceReady(Resource<R> param1, DataSource param2, boolean param3) {
      // $FF: Couldn't be decompiled
   }

   boolean onlyRetrieveFromCache() {
      return this.onlyRetrieveFromCache;
   }

   void removeCallback(ResourceCallback var1) {
      synchronized(this){}

      Throwable var10000;
      label126: {
         boolean var10001;
         boolean var2;
         label120: {
            label119: {
               try {
                  this.stateVerifier.throwIfRecycled();
                  this.cbs.remove(var1);
                  if (!this.cbs.isEmpty()) {
                     return;
                  }

                  this.cancel();
                  if (!this.hasResource && !this.hasLoadFailed) {
                     break label119;
                  }
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label126;
               }

               var2 = true;
               break label120;
            }

            var2 = false;
         }

         if (!var2) {
            return;
         }

         label108:
         try {
            if (this.pendingCallbacks.get() == 0) {
               this.release();
            }

            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label108;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public void reschedule(DecodeJob<?> var1) {
      this.getActiveSourceExecutor().execute(var1);
   }

   public void start(DecodeJob<R> var1) {
      synchronized(this){}

      Throwable var10000;
      label133: {
         boolean var10001;
         GlideExecutor var2;
         label126: {
            try {
               this.decodeJob = var1;
               if (var1.willDecodeFromCache()) {
                  var2 = this.diskCacheExecutor;
                  break label126;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label133;
            }

            try {
               var2 = this.getActiveSourceExecutor();
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label133;
            }
         }

         label117:
         try {
            var2.execute(var1);
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label117;
         }
      }

      Throwable var15 = var10000;
      throw var15;
   }

   private class CallLoadFailed implements Runnable {
      private final ResourceCallback cb;
      final EngineJob this$0;

      CallLoadFailed(EngineJob var1, ResourceCallback var2) {
         this.this$0 = var1;
         this.cb = var2;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }

   private class CallResourceReady implements Runnable {
      private final ResourceCallback cb;
      final EngineJob this$0;

      CallResourceReady(EngineJob var1, ResourceCallback var2) {
         this.this$0 = var1;
         this.cb = var2;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }

   static class EngineResourceFactory {
      public <R> EngineResource<R> build(Resource<R> var1, boolean var2, Key var3, EngineResource.ResourceListener var4) {
         return new EngineResource(var1, var2, true, var3, var4);
      }
   }

   static final class ResourceCallbackAndExecutor {
      final ResourceCallback cb;
      final Executor executor;

      ResourceCallbackAndExecutor(ResourceCallback var1, Executor var2) {
         this.cb = var1;
         this.executor = var2;
      }

      public boolean equals(Object var1) {
         if (var1 instanceof ResourceCallbackAndExecutor) {
            ResourceCallbackAndExecutor var2 = (ResourceCallbackAndExecutor)var1;
            return this.cb.equals(var2.cb);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.cb.hashCode();
      }
   }

   static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {
      private final List<ResourceCallbackAndExecutor> callbacksAndExecutors;

      ResourceCallbacksAndExecutors() {
         this(new ArrayList(2));
      }

      ResourceCallbacksAndExecutors(List<ResourceCallbackAndExecutor> var1) {
         this.callbacksAndExecutors = var1;
      }

      private static ResourceCallbackAndExecutor defaultCallbackAndExecutor(ResourceCallback var0) {
         return new ResourceCallbackAndExecutor(var0, Executors.directExecutor());
      }

      void add(ResourceCallback var1, Executor var2) {
         this.callbacksAndExecutors.add(new ResourceCallbackAndExecutor(var1, var2));
      }

      void clear() {
         this.callbacksAndExecutors.clear();
      }

      boolean contains(ResourceCallback var1) {
         return this.callbacksAndExecutors.contains(defaultCallbackAndExecutor(var1));
      }

      ResourceCallbacksAndExecutors copy() {
         return new ResourceCallbacksAndExecutors(new ArrayList(this.callbacksAndExecutors));
      }

      boolean isEmpty() {
         return this.callbacksAndExecutors.isEmpty();
      }

      public Iterator<ResourceCallbackAndExecutor> iterator() {
         return this.callbacksAndExecutors.iterator();
      }

      void remove(ResourceCallback var1) {
         this.callbacksAndExecutors.remove(defaultCallbackAndExecutor(var1));
      }

      int size() {
         return this.callbacksAndExecutors.size();
      }
   }
}
