package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

final class CleanerJava6 implements Cleaner {
   private static final long CLEANER_FIELD_OFFSET;
   private static final Method CLEAN_METHOD;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(CleanerJava6.class);

   static {
      boolean var4 = PlatformDependent0.hasUnsafe();
      long var0 = -1L;
      Object var6 = null;
      Object var5;
      if (var4) {
         label48: {
            var5 = ByteBuffer.allocateDirect(1);

            try {
               long var2 = PlatformDependent0.objectFieldOffset(var5.getClass().getDeclaredField("cleaner"));
               Object var7 = PlatformDependent0.getObject(var5, var2);
               var5 = var7.getClass().getDeclaredMethod("clean");
               ((Method)var5).invoke(var7);
            } finally {
               break label48;
            }

         }
      } else {
         var5 = new UnsupportedOperationException("sun.misc.Unsafe unavailable");
      }

      if (var5 == null) {
         logger.debug("java.nio.ByteBuffer.cleaner(): available");
      } else {
         logger.debug("java.nio.ByteBuffer.cleaner(): unavailable", (Throwable)var5);
      }

      CLEANER_FIELD_OFFSET = var0;
      CLEAN_METHOD = (Method)var6;
   }

   static boolean isSupported() {
      boolean var0;
      if (CLEANER_FIELD_OFFSET != -1L) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public void freeDirectBuffer(ByteBuffer var1) {
      if (var1.isDirect()) {
         Throwable var10000;
         label82: {
            boolean var10001;
            Object var8;
            try {
               var8 = PlatformDependent0.getObject(var1, CLEANER_FIELD_OFFSET);
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label82;
            }

            if (var8 == null) {
               return;
            }

            label72:
            try {
               CLEAN_METHOD.invoke(var8);
               return;
            } catch (Throwable var6) {
               var10000 = var6;
               var10001 = false;
               break label72;
            }
         }

         Throwable var9 = var10000;
         PlatformDependent0.throwException(var9);
      }
   }
}
