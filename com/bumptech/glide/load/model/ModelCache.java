package com.bumptech.glide.load.model;

import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.util.Queue;

public class ModelCache<A, B> {
   private static final int DEFAULT_SIZE = 250;
   private final LruCache<ModelKey<A>, B> cache;

   public ModelCache() {
      this(250L);
   }

   public ModelCache(long var1) {
      this.cache = new LruCache<ModelKey<A>, B>(this, var1) {
         final ModelCache this$0;

         {
            this.this$0 = var1;
         }

         protected void onItemEvicted(ModelKey<A> var1, B var2) {
            var1.release();
         }
      };
   }

   public void clear() {
      this.cache.clearMemory();
   }

   public B get(A var1, int var2, int var3) {
      ModelKey var4 = ModelCache.ModelKey.get(var1, var2, var3);
      var1 = this.cache.get(var4);
      var4.release();
      return var1;
   }

   public void put(A var1, int var2, int var3, B var4) {
      ModelKey var5 = ModelCache.ModelKey.get(var1, var2, var3);
      this.cache.put(var5, var4);
   }

   static final class ModelKey<A> {
      private static final Queue<ModelKey<?>> KEY_QUEUE = Util.createQueue(0);
      private int height;
      private A model;
      private int width;

      private ModelKey() {
      }

      static <A> ModelKey<A> get(A param0, int param1, int param2) {
         // $FF: Couldn't be decompiled
      }

      private void init(A var1, int var2, int var3) {
         this.model = var1;
         this.width = var2;
         this.height = var3;
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof ModelKey;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            ModelKey var5 = (ModelKey)var1;
            var2 = var3;
            if (this.width == var5.width) {
               var2 = var3;
               if (this.height == var5.height) {
                  var2 = var3;
                  if (this.model.equals(var5.model)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return (this.height * 31 + this.width) * 31 + this.model.hashCode();
      }

      public void release() {
         // $FF: Couldn't be decompiled
      }
   }
}
