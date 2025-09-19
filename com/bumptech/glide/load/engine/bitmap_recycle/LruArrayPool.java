package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class LruArrayPool implements ArrayPool {
   private static final int DEFAULT_SIZE = 4194304;
   static final int MAX_OVER_SIZE_MULTIPLE = 8;
   private static final int SINGLE_ARRAY_MAX_SIZE_DIVISOR = 2;
   private final Map<Class<?>, ArrayAdapterInterface<?>> adapters = new HashMap();
   private int currentSize;
   private final GroupedLinkedMap<Key, Object> groupedMap = new GroupedLinkedMap();
   private final KeyPool keyPool = new KeyPool();
   private final int maxSize;
   private final Map<Class<?>, NavigableMap<Integer, Integer>> sortedSizes = new HashMap();

   public LruArrayPool() {
      this.maxSize = 4194304;
   }

   public LruArrayPool(int var1) {
      this.maxSize = var1;
   }

   private void decrementArrayOfSize(int var1, Class<?> var2) {
      NavigableMap var4 = this.getSizesForAdapter(var2);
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
         var5.append(", this: ");
         var5.append(this);
         throw new NullPointerException(var5.toString());
      }
   }

   private void evict() {
      this.evictToSize(this.maxSize);
   }

   private void evictToSize(int var1) {
      while(this.currentSize > var1) {
         Object var4 = this.groupedMap.removeLast();
         Preconditions.checkNotNull(var4);
         ArrayAdapterInterface var2 = this.getAdapterFromObject(var4);
         this.currentSize -= var2.getArrayLength(var4) * var2.getElementSizeInBytes();
         this.decrementArrayOfSize(var2.getArrayLength(var4), var4.getClass());
         if (Log.isLoggable(var2.getTag(), 2)) {
            String var3 = var2.getTag();
            StringBuilder var5 = new StringBuilder();
            var5.append("evicted: ");
            var5.append(var2.getArrayLength(var4));
            Log.v(var3, var5.toString());
         }
      }

   }

   private <T> ArrayAdapterInterface<T> getAdapterFromObject(T var1) {
      return this.getAdapterFromType(var1.getClass());
   }

   private <T> ArrayAdapterInterface<T> getAdapterFromType(Class<T> var1) {
      ArrayAdapterInterface var3 = (ArrayAdapterInterface)this.adapters.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         if (var1.equals(int[].class)) {
            var2 = new IntegerArrayAdapter();
         } else {
            if (!var1.equals(byte[].class)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("No array pool found for: ");
               var4.append(var1.getSimpleName());
               throw new IllegalArgumentException(var4.toString());
            }

            var2 = new ByteArrayAdapter();
         }

         this.adapters.put(var1, var2);
      }

      return (ArrayAdapterInterface)var2;
   }

   private <T> T getArrayForKey(Key var1) {
      return this.groupedMap.get(var1);
   }

   private <T> T getForKey(Key var1, Class<T> var2) {
      ArrayAdapterInterface var4 = this.getAdapterFromType(var2);
      Object var3 = this.getArrayForKey(var1);
      if (var3 != null) {
         this.currentSize -= var4.getArrayLength(var3) * var4.getElementSizeInBytes();
         this.decrementArrayOfSize(var4.getArrayLength(var3), var2);
      }

      Object var5 = var3;
      if (var3 == null) {
         if (Log.isLoggable(var4.getTag(), 2)) {
            String var6 = var4.getTag();
            StringBuilder var7 = new StringBuilder();
            var7.append("Allocated ");
            var7.append(var1.size);
            var7.append(" bytes");
            Log.v(var6, var7.toString());
         }

         var5 = var4.newArray(var1.size);
      }

      return var5;
   }

   private NavigableMap<Integer, Integer> getSizesForAdapter(Class<?> var1) {
      NavigableMap var3 = (NavigableMap)this.sortedSizes.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = new TreeMap();
         this.sortedSizes.put(var1, var2);
      }

      return (NavigableMap)var2;
   }

   private boolean isNoMoreThanHalfFull() {
      int var1 = this.currentSize;
      boolean var2;
      if (var1 != 0 && this.maxSize / var1 < 2) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isSmallEnoughForReuse(int var1) {
      boolean var2;
      if (var1 <= this.maxSize / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean mayFillRequest(int var1, Integer var2) {
      boolean var3;
      if (var2 == null || !this.isNoMoreThanHalfFull() && var2 > var1 * 8) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public void clearMemory() {
      synchronized(this){}

      try {
         this.evictToSize(0);
      } finally {
         ;
      }

   }

   public <T> T get(int var1, Class<T> var2) {
      synchronized(this){}

      Throwable var10000;
      label133: {
         boolean var10001;
         Key var18;
         label126: {
            try {
               Integer var3 = (Integer)this.getSizesForAdapter(var2).ceilingKey(var1);
               if (this.mayFillRequest(var1, var3)) {
                  var18 = this.keyPool.get(var3, var2);
                  break label126;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label133;
            }

            try {
               var18 = this.keyPool.get(var1, var2);
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label133;
            }
         }

         label117:
         try {
            Object var17 = this.getForKey(var18, var2);
            return var17;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label117;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }

   int getCurrentSize() {
      Iterator var3 = this.sortedSizes.keySet().iterator();
      int var2 = 0;

      while(var3.hasNext()) {
         Class var4 = (Class)var3.next();
         Iterator var7 = ((NavigableMap)this.sortedSizes.get(var4)).keySet().iterator();
         int var1 = var2;

         while(true) {
            var2 = var1;
            if (!var7.hasNext()) {
               break;
            }

            Integer var5 = (Integer)var7.next();
            ArrayAdapterInterface var6 = this.getAdapterFromType(var4);
            var1 += var5 * (Integer)((NavigableMap)this.sortedSizes.get(var4)).get(var5) * var6.getElementSizeInBytes();
         }
      }

      return var2;
   }

   public <T> T getExact(int var1, Class<T> var2) {
      synchronized(this){}

      Object var5;
      try {
         var5 = this.getForKey(this.keyPool.get(var1, var2), var2);
      } finally {
         ;
      }

      return var5;
   }

   public <T> void put(T var1) {
      synchronized(this){}

      Throwable var10000;
      label191: {
         int var2;
         int var3;
         boolean var5;
         Class var7;
         boolean var10001;
         try {
            var7 = var1.getClass();
            ArrayAdapterInterface var6 = this.getAdapterFromType(var7);
            var2 = var6.getArrayLength(var1);
            var3 = var6.getElementSizeInBytes() * var2;
            var5 = this.isSmallEnoughForReuse(var3);
         } catch (Throwable var27) {
            var10000 = var27;
            var10001 = false;
            break label191;
         }

         if (!var5) {
            return;
         }

         int var4;
         Integer var28;
         NavigableMap var31;
         try {
            Key var30 = this.keyPool.get(var2, var7);
            this.groupedMap.put(var30, var1);
            var31 = this.getSizesForAdapter(var7);
            var28 = (Integer)var31.get(var30.size);
            var4 = var30.size;
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label191;
         }

         var2 = 1;
         if (var28 != null) {
            try {
               var2 = 1 + var28;
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label191;
            }
         }

         try {
            var31.put(var4, var2);
            this.currentSize += var3;
            this.evict();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label191;
         }

         return;
      }

      Throwable var29 = var10000;
      throw var29;
   }

   @Deprecated
   public <T> void put(T var1, Class<T> var2) {
      this.put(var1);
   }

   public void trimMemory(int var1) {
      synchronized(this){}
      Throwable var10000;
      boolean var10001;
      if (var1 >= 40) {
         label67:
         try {
            this.clearMemory();
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label67;
         }
      } else {
         if (var1 < 20 && var1 != 15) {
            return;
         }

         label69:
         try {
            this.evictToSize(this.maxSize / 2);
            return;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label69;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   private static final class Key implements Poolable {
      private Class<?> arrayClass;
      private final KeyPool pool;
      int size;

      Key(KeyPool var1) {
         this.pool = var1;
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
               if (this.arrayClass == var5.arrayClass) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         int var2 = this.size;
         Class var3 = this.arrayClass;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 * 31 + var1;
      }

      void init(int var1, Class<?> var2) {
         this.size = var1;
         this.arrayClass = var2;
      }

      public void offer() {
         this.pool.offer(this);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Key{size=");
         var1.append(this.size);
         var1.append("array=");
         var1.append(this.arrayClass);
         var1.append('}');
         return var1.toString();
      }
   }

   private static final class KeyPool extends BaseKeyPool<Key> {
      KeyPool() {
      }

      protected Key create() {
         return new Key(this);
      }

      Key get(int var1, Class<?> var2) {
         Key var3 = (Key)this.get();
         var3.init(var1, var2);
         return var3;
      }
   }
}
