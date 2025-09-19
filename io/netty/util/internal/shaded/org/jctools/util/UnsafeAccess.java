package io.netty.util.internal.shaded.org.jctools.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

public class UnsafeAccess {
   public static final boolean SUPPORTS_GET_AND_SET;
   public static final Unsafe UNSAFE;

   static {
      boolean var0 = true;

      Unsafe var6;
      try {
         Field var7 = Unsafe.class.getDeclaredField("theUnsafe");
         var7.setAccessible(true);
         var6 = (Unsafe)var7.get((Object)null);
      } catch (Exception var5) {
         try {
            Constructor var1 = Unsafe.class.getDeclaredConstructor();
            var1.setAccessible(true);
            var6 = (Unsafe)var1.newInstance();
         } catch (Exception var4) {
            SUPPORTS_GET_AND_SET = false;
            throw new RuntimeException(var4);
         }
      }

      try {
         Unsafe.class.getMethod("getAndSetObject", Object.class, Long.TYPE, Object.class);
      } catch (Exception var3) {
         var0 = false;
      }

      UNSAFE = var6;
      SUPPORTS_GET_AND_SET = var0;
   }
}
