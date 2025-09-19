package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class ActiveResources {
   final Map<Key, ResourceWeakReference> activeEngineResources;
   private volatile DequeuedResourceCallback cb;
   private final boolean isActiveResourceRetentionAllowed;
   private volatile boolean isShutdown;
   private EngineResource.ResourceListener listener;
   private final Executor monitorClearedResourcesExecutor;
   private final ReferenceQueue<EngineResource<?>> resourceReferenceQueue;

   ActiveResources(boolean var1) {
      this(var1, Executors.newSingleThreadExecutor(new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            return new Thread(new Runnable(this, var1) {
               final <undefinedtype> this$1;
               final Runnable val$r;

               {
                  this.this$1 = var1;
                  this.val$r = var2;
               }

               public void run() {
                  Process.setThreadPriority(10);
                  this.val$r.run();
               }
            }, "glide-active-resources");
         }
      }));
   }

   ActiveResources(boolean var1, Executor var2) {
      this.activeEngineResources = new HashMap();
      this.resourceReferenceQueue = new ReferenceQueue();
      this.isActiveResourceRetentionAllowed = var1;
      this.monitorClearedResourcesExecutor = var2;
      var2.execute(new Runnable(this) {
         final ActiveResources this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.cleanReferenceQueue();
         }
      });
   }

   void activate(Key var1, EngineResource<?> var2) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         ResourceWeakReference var10;
         try {
            ResourceWeakReference var3 = new ResourceWeakReference(var1, var2, this.resourceReferenceQueue, this.isActiveResourceRetentionAllowed);
            var10 = (ResourceWeakReference)this.activeEngineResources.put(var1, var3);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label75;
         }

         if (var10 == null) {
            return;
         }

         label66:
         try {
            var10.reset();
            return;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label66;
         }
      }

      Throwable var11 = var10000;
      throw var11;
   }

   void cleanReferenceQueue() {
      while(!this.isShutdown) {
         label28: {
            DequeuedResourceCallback var1;
            boolean var10001;
            try {
               this.cleanupActiveReference((ResourceWeakReference)this.resourceReferenceQueue.remove());
               var1 = this.cb;
            } catch (InterruptedException var3) {
               var10001 = false;
               break label28;
            }

            if (var1 == null) {
               continue;
            }

            try {
               var1.onResourceDequeued();
               continue;
            } catch (InterruptedException var2) {
               var10001 = false;
            }
         }

         Thread.currentThread().interrupt();
      }

   }

   void cleanupActiveReference(ResourceWeakReference var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label216: {
         label217: {
            try {
               this.activeEngineResources.remove(var1.key);
               if (var1.isCacheable && var1.resource != null) {
                  break label217;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label216;
            }

            try {
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label216;
            }
         }

         try {
            ;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label216;
         }

         EngineResource var2 = new EngineResource(var1.resource, true, false, var1.key, this.listener);
         this.listener.onResourceReleased(var1.key, var2);
         return;
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   void deactivate(Key var1) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         ResourceWeakReference var8;
         try {
            var8 = (ResourceWeakReference)this.activeEngineResources.remove(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label75;
         }

         if (var8 == null) {
            return;
         }

         label66:
         try {
            var8.reset();
            return;
         } catch (Throwable var6) {
            var10000 = var6;
            var10001 = false;
            break label66;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   EngineResource<?> get(Key var1) {
      synchronized(this){}

      Throwable var10000;
      label132: {
         boolean var10001;
         ResourceWeakReference var2;
         try {
            var2 = (ResourceWeakReference)this.activeEngineResources.get(var1);
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label132;
         }

         if (var2 == null) {
            return null;
         }

         EngineResource var15;
         try {
            var15 = (EngineResource)var2.get();
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label132;
         }

         if (var15 == null) {
            try {
               this.cleanupActiveReference(var2);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label132;
            }
         }

         return var15;
      }

      Throwable var16 = var10000;
      throw var16;
   }

   void setDequeuedResourceCallback(DequeuedResourceCallback var1) {
      this.cb = var1;
   }

   void setListener(EngineResource.ResourceListener param1) {
      // $FF: Couldn't be decompiled
   }

   void shutdown() {
      this.isShutdown = true;
      Executor var1 = this.monitorClearedResourcesExecutor;
      if (var1 instanceof ExecutorService) {
         com.bumptech.glide.util.Executors.shutdownAndAwaitTermination((ExecutorService)var1);
      }

   }

   interface DequeuedResourceCallback {
      void onResourceDequeued();
   }

   static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
      final boolean isCacheable;
      final Key key;
      Resource<?> resource;

      ResourceWeakReference(Key var1, EngineResource<?> var2, ReferenceQueue<? super EngineResource<?>> var3, boolean var4) {
         super(var2, var3);
         this.key = (Key)Preconditions.checkNotNull(var1);
         Resource var5;
         if (var2.isMemoryCacheable() && var4) {
            var5 = (Resource)Preconditions.checkNotNull(var2.getResource());
         } else {
            var5 = null;
         }

         this.resource = var5;
         this.isCacheable = var2.isMemoryCacheable();
      }

      void reset() {
         this.resource = null;
         this.clear();
      }
   }
}
