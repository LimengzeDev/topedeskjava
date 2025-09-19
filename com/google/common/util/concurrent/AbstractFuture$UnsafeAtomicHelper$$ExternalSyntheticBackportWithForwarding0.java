package com.google.common.util.concurrent;

import sun.misc.Unsafe;

// $FF: synthetic class
public final class AbstractFuture$UnsafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0 {
   // $FF: synthetic method
   public static boolean m(Unsafe var0, Object var1, long var2, Object var4, Object var5) {
      do {
         if (var0.compareAndSwapObject(var1, var2, var4, var5)) {
            return true;
         }
      } while(var0.getObject(var1, var2) == var4);

      return false;
   }
}
