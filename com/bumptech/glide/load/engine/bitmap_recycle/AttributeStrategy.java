package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;

class AttributeStrategy implements LruPoolStrategy {
   private final GroupedLinkedMap<Key, Bitmap> groupedMap = new GroupedLinkedMap();
   private final KeyPool keyPool = new KeyPool();

   static String getBitmapString(int var0, int var1, Bitmap.Config var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("[");
      var3.append(var0);
      var3.append("x");
      var3.append(var1);
      var3.append("], ");
      var3.append(var2);
      return var3.toString();
   }

   private static String getBitmapString(Bitmap var0) {
      return getBitmapString(var0.getWidth(), var0.getHeight(), var0.getConfig());
   }

   public Bitmap get(int var1, int var2, Bitmap.Config var3) {
      Key var4 = this.keyPool.get(var1, var2, var3);
      return (Bitmap)this.groupedMap.get(var4);
   }

   public int getSize(Bitmap var1) {
      return Util.getBitmapByteSize(var1);
   }

   public String logBitmap(int var1, int var2, Bitmap.Config var3) {
      return getBitmapString(var1, var2, var3);
   }

   public String logBitmap(Bitmap var1) {
      return getBitmapString(var1);
   }

   public void put(Bitmap var1) {
      Key var2 = this.keyPool.get(var1.getWidth(), var1.getHeight(), var1.getConfig());
      this.groupedMap.put(var2, var1);
   }

   public Bitmap removeLast() {
      return (Bitmap)this.groupedMap.removeLast();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AttributeStrategy:\n  ");
      var1.append(this.groupedMap);
      return var1.toString();
   }

   static class Key implements Poolable {
      private Bitmap.Config config;
      private int height;
      private final KeyPool pool;
      private int width;

      public Key(KeyPool var1) {
         this.pool = var1;
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof Key;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Key var5 = (Key)var1;
            var2 = var3;
            if (this.width == var5.width) {
               var2 = var3;
               if (this.height == var5.height) {
                  var2 = var3;
                  if (this.config == var5.config) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         int var3 = this.width;
         int var2 = this.height;
         Bitmap.Config var4 = this.config;
         int var1;
         if (var4 != null) {
            var1 = var4.hashCode();
         } else {
            var1 = 0;
         }

         return (var3 * 31 + var2) * 31 + var1;
      }

      public void init(int var1, int var2, Bitmap.Config var3) {
         this.width = var1;
         this.height = var2;
         this.config = var3;
      }

      public void offer() {
         this.pool.offer(this);
      }

      public String toString() {
         return AttributeStrategy.getBitmapString(this.width, this.height, this.config);
      }
   }

   static class KeyPool extends BaseKeyPool<Key> {
      protected Key create() {
         return new Key(this);
      }

      Key get(int var1, int var2, Bitmap.Config var3) {
         Key var4 = (Key)this.get();
         var4.init(var1, var2, var3);
         return var4;
      }
   }
}
