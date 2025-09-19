package io.sentry.android.core.internal.util;

import android.os.Looper;
import io.sentry.protocol.SentryThread;

public final class MainThreadChecker {
   private MainThreadChecker() {
   }

   public static boolean isMainThread() {
      return isMainThread(Thread.currentThread());
   }

   private static boolean isMainThread(long var0) {
      boolean var2;
      if (Looper.getMainLooper().getThread().getId() == var0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isMainThread(SentryThread var0) {
      Long var2 = var0.getId();
      boolean var1;
      if (var2 != null && isMainThread(var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isMainThread(Thread var0) {
      return isMainThread(var0.getId());
   }
}
