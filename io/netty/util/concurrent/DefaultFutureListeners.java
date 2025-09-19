package io.netty.util.concurrent;

import java.util.Arrays;

final class DefaultFutureListeners {
   private GenericFutureListener<? extends Future<?>>[] listeners;
   private int progressiveSize;
   private int size;

   DefaultFutureListeners(GenericFutureListener<? extends Future<?>> var1, GenericFutureListener<? extends Future<?>> var2) {
      GenericFutureListener[] var3 = new GenericFutureListener[2];
      this.listeners = var3;
      var3[0] = var1;
      var3[1] = var2;
      this.size = 2;
      if (var1 instanceof GenericProgressiveFutureListener) {
         ++this.progressiveSize;
      }

      if (var2 instanceof GenericProgressiveFutureListener) {
         ++this.progressiveSize;
      }

   }

   public void add(GenericFutureListener<? extends Future<?>> var1) {
      GenericFutureListener[] var4 = this.listeners;
      int var2 = this.size;
      GenericFutureListener[] var3 = var4;
      if (var2 == var4.length) {
         var3 = (GenericFutureListener[])Arrays.copyOf(var4, var2 << 1);
         this.listeners = var3;
      }

      var3[var2] = var1;
      this.size = var2 + 1;
      if (var1 instanceof GenericProgressiveFutureListener) {
         ++this.progressiveSize;
      }

   }

   public GenericFutureListener<? extends Future<?>>[] listeners() {
      return this.listeners;
   }

   public int progressiveSize() {
      return this.progressiveSize;
   }

   public void remove(GenericFutureListener<? extends Future<?>> var1) {
      GenericFutureListener[] var5 = this.listeners;
      int var3 = this.size;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var5[var2] == var1) {
            int var4 = var3 - var2 - 1;
            if (var4 > 0) {
               System.arraycopy(var5, var2 + 1, var5, var2, var4);
            }

            var2 = var3 - 1;
            var5[var2] = null;
            this.size = var2;
            if (var1 instanceof GenericProgressiveFutureListener) {
               --this.progressiveSize;
            }

            return;
         }
      }

   }

   public int size() {
      return this.size;
   }
}
