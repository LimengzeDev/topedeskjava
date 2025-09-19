package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

public final class FactoryPools {
   private static final int DEFAULT_POOL_SIZE = 20;
   private static final Resetter<Object> EMPTY_RESETTER = new Resetter<Object>() {
      public void reset(Object var1) {
      }
   };
   private static final String TAG = "FactoryPools";

   private FactoryPools() {
   }

   private static <T extends Poolable> Pools.Pool<T> build(Pools.Pool<T> var0, Factory<T> var1) {
      return build(var0, var1, emptyResetter());
   }

   private static <T> Pools.Pool<T> build(Pools.Pool<T> var0, Factory<T> var1, Resetter<T> var2) {
      return new FactoryPool(var0, var1, var2);
   }

   private static <T> Resetter<T> emptyResetter() {
      return EMPTY_RESETTER;
   }

   public static <T extends Poolable> Pools.Pool<T> simple(int var0, Factory<T> var1) {
      return build(new Pools.SimplePool(var0), var1);
   }

   public static <T extends Poolable> Pools.Pool<T> threadSafe(int var0, Factory<T> var1) {
      return build(new Pools.SynchronizedPool(var0), var1);
   }

   public static <T extends Poolable> Pools.Pool<T> threadSafe(int var0, Factory<T> var1, Resetter<T> var2) {
      return build(new Pools.SynchronizedPool(var0), var1, var2);
   }

   public static <T> Pools.Pool<List<T>> threadSafeList() {
      return threadSafeList(20);
   }

   public static <T> Pools.Pool<List<T>> threadSafeList(int var0) {
      return build(new Pools.SynchronizedPool(var0), new Factory<List<T>>() {
         public List<T> create() {
            return new ArrayList();
         }
      }, new Resetter<List<T>>() {
         public void reset(List<T> var1) {
            var1.clear();
         }
      });
   }

   public interface Factory<T> {
      T create();
   }

   private static final class FactoryPool<T> implements Pools.Pool<T> {
      private final Factory<T> factory;
      private final Pools.Pool<T> pool;
      private final Resetter<T> resetter;

      FactoryPool(Pools.Pool<T> var1, Factory<T> var2, Resetter<T> var3) {
         this.pool = var1;
         this.factory = var2;
         this.resetter = var3;
      }

      public T acquire() {
         Object var2 = this.pool.acquire();
         Object var1 = var2;
         if (var2 == null) {
            var2 = this.factory.create();
            var1 = var2;
            if (Log.isLoggable("FactoryPools", 2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Created new ");
               var3.append(var2.getClass());
               Log.v("FactoryPools", var3.toString());
               var1 = var2;
            }
         }

         if (var1 instanceof Poolable) {
            ((Poolable)var1).getVerifier().setRecycled(false);
         }

         return var1;
      }

      public boolean release(T var1) {
         if (var1 instanceof Poolable) {
            ((Poolable)var1).getVerifier().setRecycled(true);
         }

         this.resetter.reset(var1);
         return this.pool.release(var1);
      }
   }

   public interface Poolable {
      StateVerifier getVerifier();
   }

   public interface Resetter<T> {
      void reset(T var1);
   }
}
