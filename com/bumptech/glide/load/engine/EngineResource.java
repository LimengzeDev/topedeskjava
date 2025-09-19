package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

class EngineResource<Z> implements Resource<Z> {
   private int acquired;
   private final boolean isMemoryCacheable;
   private final boolean isRecyclable;
   private boolean isRecycled;
   private final Key key;
   private final ResourceListener listener;
   private final Resource<Z> resource;

   EngineResource(Resource<Z> var1, boolean var2, boolean var3, Key var4, ResourceListener var5) {
      this.resource = (Resource)Preconditions.checkNotNull(var1);
      this.isMemoryCacheable = var2;
      this.isRecyclable = var3;
      this.key = var4;
      this.listener = (ResourceListener)Preconditions.checkNotNull(var5);
   }

   void acquire() {
      synchronized(this){}

      try {
         if (this.isRecycled) {
            IllegalStateException var1 = new IllegalStateException("Cannot acquire a recycled resource");
            throw var1;
         }

         ++this.acquired;
      } finally {
         ;
      }

   }

   public Z get() {
      return this.resource.get();
   }

   Resource<Z> getResource() {
      return this.resource;
   }

   public Class<Z> getResourceClass() {
      return this.resource.getResourceClass();
   }

   public int getSize() {
      return this.resource.getSize();
   }

   boolean isMemoryCacheable() {
      return this.isMemoryCacheable;
   }

   public void recycle() {
      synchronized(this){}

      try {
         IllegalStateException var1;
         if (this.acquired > 0) {
            var1 = new IllegalStateException("Cannot recycle a resource while it is still acquired");
            throw var1;
         }

         if (this.isRecycled) {
            var1 = new IllegalStateException("Cannot recycle a resource that has already been recycled");
            throw var1;
         }

         this.isRecycled = true;
         if (this.isRecyclable) {
            this.resource.recycle();
         }
      } finally {
         ;
      }

   }

   void release() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label315: {
         int var2;
         try {
            var2 = this.acquired;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label315;
         }

         if (var2 > 0) {
            label320: {
               boolean var1 = true;
               --var2;

               try {
                  this.acquired = var2;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label320;
               }

               if (var2 != 0) {
                  var1 = false;
               }

               try {
                  ;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label320;
               }

               if (var1) {
                  this.listener.onResourceReleased(this.key, this);
               }

               return;
            }
         } else {
            label311:
            try {
               IllegalStateException var34 = new IllegalStateException("Cannot release a recycled or not yet acquired resource");
               throw var34;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label311;
            }
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   public String toString() {
      synchronized(this){}

      String var4;
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append("EngineResource{isMemoryCacheable=");
         var1.append(this.isMemoryCacheable);
         var1.append(", listener=");
         var1.append(this.listener);
         var1.append(", key=");
         var1.append(this.key);
         var1.append(", acquired=");
         var1.append(this.acquired);
         var1.append(", isRecycled=");
         var1.append(this.isRecycled);
         var1.append(", resource=");
         var1.append(this.resource);
         var1.append('}');
         var4 = var1.toString();
      } finally {
         ;
      }

      return var4;
   }

   interface ResourceListener {
      void onResourceReleased(Key var1, EngineResource<?> var2);
   }
}
