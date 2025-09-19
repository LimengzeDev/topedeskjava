package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

final class CleanerJava9 implements Cleaner {
   private static final Method INVOKE_CLEANER;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(CleanerJava9.class);

   static {
      boolean var0 = PlatformDependent0.hasUnsafe();
      Method var2 = null;
      Object var1;
      if (var0) {
         ByteBuffer var3 = ByteBuffer.allocateDirect(1);

         try {
            var1 = PlatformDependent0.UNSAFE.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
            ((Method)var1).invoke(PlatformDependent0.UNSAFE, var3);
         } catch (NoSuchMethodException var4) {
            var1 = var4;
         } catch (InvocationTargetException var5) {
            var1 = var5;
         } catch (IllegalAccessException var6) {
            var1 = var6;
         }

         if (var1 instanceof Throwable) {
            var1 = (Throwable)var1;
         } else {
            var2 = (Method)var1;
            var1 = null;
         }
      } else {
         var1 = new UnsupportedOperationException("sun.misc.Unsafe unavailable");
      }

      if (var1 == null) {
         logger.debug("java.nio.ByteBuffer.cleaner(): available");
      } else {
         logger.debug("java.nio.ByteBuffer.cleaner(): unavailable", (Throwable)var1);
      }

      INVOKE_CLEANER = var2;
   }

   static boolean isSupported() {
      boolean var0;
      if (INVOKE_CLEANER != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public void freeDirectBuffer(ByteBuffer var1) {
      try {
         INVOKE_CLEANER.invoke(PlatformDependent0.UNSAFE, var1);
      } catch (Throwable var3) {
         PlatformDependent0.throwException(var3);
         return;
      }

   }
}
