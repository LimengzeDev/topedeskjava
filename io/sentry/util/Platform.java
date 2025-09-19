package io.sentry.util;

public final class Platform {
   private static boolean isAndroid;

   static {
      try {
         isAndroid = "The Android Project".equals(System.getProperty("java.vendor"));
      } finally {
         ;
      }

   }

   public static boolean isAndroid() {
      return isAndroid;
   }

   public static boolean isJvm() {
      return isAndroid ^ true;
   }
}
