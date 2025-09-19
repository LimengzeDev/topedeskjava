package org.objenesis.instantiator.util;

import java.lang.reflect.Field;
import org.objenesis.ObjenesisException;
import sun.misc.Unsafe;

public final class UnsafeUtils {
   private static final Unsafe unsafe;

   static {
      Field var0;
      try {
         var0 = Unsafe.class.getDeclaredField("theUnsafe");
      } catch (NoSuchFieldException var2) {
         throw new ObjenesisException(var2);
      }

      var0.setAccessible(true);

      try {
         unsafe = (Unsafe)var0.get((Object)null);
      } catch (IllegalAccessException var1) {
         throw new ObjenesisException(var1);
      }
   }

   private UnsafeUtils() {
   }

   public static Unsafe getUnsafe() {
      return unsafe;
   }
}
