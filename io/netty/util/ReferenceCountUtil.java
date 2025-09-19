package io.netty.util;

import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public final class ReferenceCountUtil {
   private static final InternalLogger logger;

   static {
      Class var0 = ReferenceCountUtil.class;
      logger = InternalLoggerFactory.getInstance(var0);
      ResourceLeakDetector.addExclusions(var0, "touch");
   }

   private ReferenceCountUtil() {
   }

   public static int refCnt(Object var0) {
      int var1;
      if (var0 instanceof ReferenceCounted) {
         var1 = ((ReferenceCounted)var0).refCnt();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public static boolean release(Object var0) {
      return var0 instanceof ReferenceCounted ? ((ReferenceCounted)var0).release() : false;
   }

   public static boolean release(Object var0, int var1) {
      return var0 instanceof ReferenceCounted ? ((ReferenceCounted)var0).release(var1) : false;
   }

   @Deprecated
   public static <T> T releaseLater(T var0) {
      return releaseLater(var0, 1);
   }

   @Deprecated
   public static <T> T releaseLater(T var0, int var1) {
      if (var0 instanceof ReferenceCounted) {
         ThreadDeathWatcher.watch(Thread.currentThread(), new ReleasingTask((ReferenceCounted)var0, var1));
      }

      return var0;
   }

   public static <T> T retain(T var0) {
      Object var1 = var0;
      if (var0 instanceof ReferenceCounted) {
         var1 = ((ReferenceCounted)var0).retain();
      }

      return var1;
   }

   public static <T> T retain(T var0, int var1) {
      Object var2 = var0;
      if (var0 instanceof ReferenceCounted) {
         var2 = ((ReferenceCounted)var0).retain(var1);
      }

      return var2;
   }

   public static void safeRelease(Object var0) {
      try {
         release(var0);
      } catch (Throwable var3) {
         logger.warn("Failed to release a message: {}", var0, var3);
         return;
      }

   }

   public static void safeRelease(Object var0, int var1) {
      label28:
      try {
         release(var0, var1);
      } catch (Throwable var4) {
         if (logger.isWarnEnabled()) {
            logger.warn("Failed to release a message: {} (decrement: {})", var0, var1, var4);
         }
         break label28;
      }

   }

   public static <T> T touch(T var0) {
      Object var1 = var0;
      if (var0 instanceof ReferenceCounted) {
         var1 = ((ReferenceCounted)var0).touch();
      }

      return var1;
   }

   public static <T> T touch(T var0, Object var1) {
      Object var2 = var0;
      if (var0 instanceof ReferenceCounted) {
         var2 = ((ReferenceCounted)var0).touch(var1);
      }

      return var2;
   }

   private static final class ReleasingTask implements Runnable {
      private final int decrement;
      private final ReferenceCounted obj;

      ReleasingTask(ReferenceCounted var1, int var2) {
         this.obj = var1;
         this.decrement = var2;
      }

      public void run() {
         try {
            if (!this.obj.release(this.decrement)) {
               ReferenceCountUtil.logger.warn("Non-zero refCnt: {}", (Object)this);
            } else {
               ReferenceCountUtil.logger.debug("Released: {}", (Object)this);
            }
         } catch (Exception var2) {
            ReferenceCountUtil.logger.warn("Failed to release an object: {}", this.obj, var2);
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(StringUtil.simpleClassName((Object)this.obj));
         var1.append(".release(");
         var1.append(this.decrement);
         var1.append(") refCnt: ");
         var1.append(this.obj.refCnt());
         return var1.toString();
      }
   }
}
