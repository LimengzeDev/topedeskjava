package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import com.bumptech.glide.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class SizeConfigStrategy implements LruPoolStrategy {
   private static final Bitmap.Config[] ALPHA_8_IN_CONFIGS;
   private static final Bitmap.Config[] ARGB_4444_IN_CONFIGS;
   private static final Bitmap.Config[] ARGB_8888_IN_CONFIGS;
   private static final int MAX_SIZE_MULTIPLE = 8;
   private static final Bitmap.Config[] RGBA_F16_IN_CONFIGS;
   private static final Bitmap.Config[] RGB_565_IN_CONFIGS;
   private final GroupedLinkedMap<Key, Bitmap> groupedMap = new GroupedLinkedMap();
   private final KeyPool keyPool = new KeyPool();
   private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> sortedSizes = new HashMap();

   static {
      Bitmap.Config[] var1 = new Bitmap.Config[]{Config.ARGB_8888, null};
      Bitmap.Config[] var0 = var1;
      if (VERSION.SDK_INT >= 26) {
         var0 = (Bitmap.Config[])Arrays.copyOf(var1, 3);
         var0[var0.length - 1] = Config.RGBA_F16;
      }

      ARGB_8888_IN_CONFIGS = var0;
      RGBA_F16_IN_CONFIGS = var0;
      RGB_565_IN_CONFIGS = new Bitmap.Config[]{Config.RGB_565};
      ARGB_4444_IN_CONFIGS = new Bitmap.Config[]{Config.ARGB_4444};
      ALPHA_8_IN_CONFIGS = new Bitmap.Config[]{Config.ALPHA_8};
   }

   private void decrementBitmapOfSize(Integer var1, Bitmap var2) {
      NavigableMap var4 = this.getSizesForConfig(var2.getConfig());
      Integer var3 = (Integer)var4.get(var1);
      if (var3 != null) {
         if (var3 == 1) {
            var4.remove(var1);
         } else {
            var4.put(var1, var3 - 1);
         }

      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Tried to decrement empty size, size: ");
         var5.append(var1);
         var5.append(", removed: ");
         var5.append(this.logBitmap(var2));
         var5.append(", this: ");
         var5.append(this);
         throw new NullPointerException(var5.toString());
      }
   }

   private Key findBestKey(int var1, Bitmap.Config var2) {
      Key var6 = this.keyPool.get(var1, var2);
      Bitmap.Config[] var7 = getInConfigs(var2);
      int var4 = var7.length;
      int var3 = 0;

      Key var5;
      while(true) {
         var5 = var6;
         if (var3 >= var4) {
            break;
         }

         Bitmap.Config var8 = var7[var3];
         Integer var9 = (Integer)this.getSizesForConfig(var8).ceilingKey(var1);
         if (var9 != null && var9 <= var1 * 8) {
            if (var9 == var1) {
               if (var8 == null) {
                  var5 = var6;
                  if (var2 == null) {
                     break;
                  }
               } else {
                  var5 = var6;
                  if (var8.equals(var2)) {
                     break;
                  }
               }
            }

            this.keyPool.offer(var6);
            var5 = this.keyPool.get(var9, var8);
            break;
         }

         ++var3;
      }

      return var5;
   }

   static String getBitmapString(int var0, Bitmap.Config var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("[");
      var2.append(var0);
      var2.append("](");
      var2.append(var1);
      var2.append(")");
      return var2.toString();
   }

   private static Bitmap.Config[] getInConfigs(Bitmap.Config var0) {
      if (VERSION.SDK_INT >= 26 && Config.RGBA_F16.equals(var0)) {
         return RGBA_F16_IN_CONFIGS;
      } else {
         int var1 = null.$SwitchMap$android$graphics$Bitmap$Config[var0.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  return var1 != 4 ? new Bitmap.Config[]{var0} : ALPHA_8_IN_CONFIGS;
               } else {
                  return ARGB_4444_IN_CONFIGS;
               }
            } else {
               return RGB_565_IN_CONFIGS;
            }
         } else {
            return ARGB_8888_IN_CONFIGS;
         }
      }
   }

   private NavigableMap<Integer, Integer> getSizesForConfig(Bitmap.Config var1) {
      NavigableMap var3 = (NavigableMap)this.sortedSizes.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = new TreeMap();
         this.sortedSizes.put(var1, var2);
      }

      return (NavigableMap)var2;
   }

   public Bitmap get(int var1, int var2, Bitmap.Config var3) {
      Key var4 = this.findBestKey(Util.getBitmapByteSize(var1, var2, var3), var3);
      Bitmap var5 = (Bitmap)this.groupedMap.get(var4);
      if (var5 != null) {
         this.decrementBitmapOfSize(var4.size, var5);
         var5.reconfigure(var1, var2, var3);
      }

      return var5;
   }

   public int getSize(Bitmap var1) {
      return Util.getBitmapByteSize(var1);
   }

   public String logBitmap(int var1, int var2, Bitmap.Config var3) {
      return getBitmapString(Util.getBitmapByteSize(var1, var2, var3), var3);
   }

   public String logBitmap(Bitmap var1) {
      return getBitmapString(Util.getBitmapByteSize(var1), var1.getConfig());
   }

   public void put(Bitmap var1) {
      int var2 = Util.getBitmapByteSize(var1);
      Key var4 = this.keyPool.get(var2, var1.getConfig());
      this.groupedMap.put(var4, var1);
      NavigableMap var6 = this.getSizesForConfig(var1.getConfig());
      Integer var5 = (Integer)var6.get(var4.size);
      int var3 = var4.size;
      var2 = 1;
      if (var5 != null) {
         var2 = 1 + var5;
      }

      var6.put(var3, var2);
   }

   public Bitmap removeLast() {
      Bitmap var1 = (Bitmap)this.groupedMap.removeLast();
      if (var1 != null) {
         this.decrementBitmapOfSize(Util.getBitmapByteSize(var1), var1);
      }

      return var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("SizeConfigStrategy{groupedMap=");
      var2.append(this.groupedMap);
      var2.append(", sortedSizes=(");
      Iterator var1 = this.sortedSizes.entrySet().iterator();

      while(var1.hasNext()) {
         Map.Entry var3 = (Map.Entry)var1.next();
         var2.append(var3.getKey());
         var2.append('[');
         var2.append(var3.getValue());
         var2.append("], ");
      }

      if (!this.sortedSizes.isEmpty()) {
         var2.replace(var2.length() - 2, var2.length(), "");
      }

      var2.append(")}");
      return var2.toString();
   }

   static final class Key implements Poolable {
      private Bitmap.Config config;
      private final KeyPool pool;
      int size;

      public Key(KeyPool var1) {
         this.pool = var1;
      }

      Key(KeyPool var1, int var2, Bitmap.Config var3) {
         this(var1);
         this.init(var2, var3);
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof Key;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Key var5 = (Key)var1;
            var2 = var3;
            if (this.size == var5.size) {
               var2 = var3;
               if (Util.bothNullOrEqual(this.config, var5.config)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         int var2 = this.size;
         Bitmap.Config var3 = this.config;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 * 31 + var1;
      }

      public void init(int var1, Bitmap.Config var2) {
         this.size = var1;
         this.config = var2;
      }

      public void offer() {
         this.pool.offer(this);
      }

      public String toString() {
         return SizeConfigStrategy.getBitmapString(this.size, this.config);
      }
   }

   static class KeyPool extends BaseKeyPool<Key> {
      protected Key create() {
         return new Key(this);
      }

      public Key get(int var1, Bitmap.Config var2) {
         Key var3 = (Key)this.get();
         var3.init(var1, var2);
         return var3;
      }
   }
}
