package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public class PromiseNotifier<V, F extends Future<V>> implements GenericFutureListener<F> {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(PromiseNotifier.class);
   private final boolean logNotifyFailure;
   private final Promise<? super V>[] promises;

   @SafeVarargs
   public PromiseNotifier(boolean var1, Promise<? super V>... var2) {
      ObjectUtil.checkNotNull(var2, "promises");
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         if (var2[var3] == null) {
            throw new IllegalArgumentException("promises contains null Promise");
         }
      }

      this.promises = (Promise[])var2.clone();
      this.logNotifyFailure = var1;
   }

   @SafeVarargs
   public PromiseNotifier(Promise<? super V>... var1) {
      this(true, var1);
   }

   public void operationComplete(F var1) throws Exception {
      InternalLogger var6;
      if (this.logNotifyFailure) {
         var6 = logger;
      } else {
         var6 = null;
      }

      boolean var5 = var1.isSuccess();
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      Promise[] var7;
      if (var5) {
         Object var8 = var1.get();
         var7 = this.promises;
         var3 = var7.length;

         for(var2 = var4; var2 < var3; ++var2) {
            PromiseNotificationUtil.trySuccess(var7[var2], var8, var6);
         }
      } else if (var1.isCancelled()) {
         Promise[] var9 = this.promises;

         for(var3 = var9.length; var2 < var3; ++var2) {
            PromiseNotificationUtil.tryCancel(var9[var2], var6);
         }
      } else {
         Throwable var10 = var1.cause();
         var7 = this.promises;
         var4 = var7.length;

         for(var2 = var3; var2 < var4; ++var2) {
            PromiseNotificationUtil.tryFailure(var7[var2], var10, var6);
         }
      }

   }
}
