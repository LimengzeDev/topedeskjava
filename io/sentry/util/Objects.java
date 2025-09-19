package io.sentry.util;

public final class Objects {
   private Objects() {
   }

   public static <T> T requireNonNull(T var0, String var1) {
      if (var0 != null) {
         return var0;
      } else {
         throw new IllegalArgumentException(var1);
      }
   }
}
