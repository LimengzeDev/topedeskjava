package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryLevel;

public final class LogUtils {
   public static void logNotInstanceOf(Class<?> var0, Object var1, ILogger var2) {
      SentryLevel var3 = SentryLevel.DEBUG;
      String var4;
      if (var1 != null) {
         var4 = var1.getClass().getCanonicalName();
      } else {
         var4 = "Hint";
      }

      var2.log(var3, "%s is not %s", var4, var0.getCanonicalName());
   }
}
