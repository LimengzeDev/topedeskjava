package com.opensource.svgaplayer.utils;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"},
   d2 = {"Lcom/opensource/svgaplayer/utils/Pools;", "", "()V", "Pool", "SimplePool", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Pools {
   private Pools() {
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\t"},
      d2 = {"Lcom/opensource/svgaplayer/utils/Pools$Pool;", "T", "", "acquire", "()Ljava/lang/Object;", "release", "", "instance", "(Ljava/lang/Object;)Z", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface Pool<T> {
      T acquire();

      boolean release(T var1);
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000f\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/opensource/svgaplayer/utils/Pools$SimplePool;", "T", "Lcom/opensource/svgaplayer/utils/Pools$Pool;", "maxPoolSize", "", "(I)V", "mPool", "", "", "[Ljava/lang/Object;", "mPoolSize", "acquire", "()Ljava/lang/Object;", "isInPool", "", "instance", "(Ljava/lang/Object;)Z", "release", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static class SimplePool<T> implements Pool<T> {
      private final Object[] mPool;
      private int mPoolSize;

      public SimplePool(int var1) {
         boolean var2;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.mPool = new Object[var1];
         } else {
            throw new IllegalArgumentException("The max pool size must be > 0".toString());
         }
      }

      private final boolean isInPool(T var1) {
         int var3 = this.mPoolSize;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (this.mPool[var2] == var1) {
               return true;
            }
         }

         return false;
      }

      public T acquire() {
         int var2 = this.mPoolSize;
         if (var2 > 0) {
            int var1 = var2 - 1;
            Object[] var4 = this.mPool;
            Object var3 = var4[var1];
            var4[var1] = null;
            this.mPoolSize = var2 - 1;
            return var3;
         } else {
            return null;
         }
      }

      public boolean release(T var1) {
         if (this.isInPool(var1) ^ true) {
            int var2 = this.mPoolSize;
            Object[] var3 = this.mPool;
            if (var2 < var3.length) {
               var3[var2] = var1;
               this.mPoolSize = var2 + 1;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("Already in the pool!".toString());
         }
      }
   }
}
