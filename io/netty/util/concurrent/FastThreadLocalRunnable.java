package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;

final class FastThreadLocalRunnable implements Runnable {
   private final Runnable runnable;

   private FastThreadLocalRunnable(Runnable var1) {
      this.runnable = (Runnable)ObjectUtil.checkNotNull(var1, "runnable");
   }

   static Runnable wrap(Runnable var0) {
      if (!(var0 instanceof FastThreadLocalRunnable)) {
         var0 = new FastThreadLocalRunnable((Runnable)var0);
      }

      return (Runnable)var0;
   }

   public void run() {
      try {
         this.runnable.run();
      } finally {
         FastThreadLocal.removeAll();
      }

   }
}
