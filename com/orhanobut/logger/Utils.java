package com.orhanobut.logger;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Objects;

final class Utils {
   private Utils() {
   }

   static <T> T checkNotNull(T var0) {
      Objects.requireNonNull(var0);
      return var0;
   }

   static boolean equals(CharSequence var0, CharSequence var1) {
      if (var0 == var1) {
         return true;
      } else {
         if (var0 != null && var1 != null) {
            int var3 = var0.length();
            if (var3 == var1.length()) {
               if (var0 instanceof String && var1 instanceof String) {
                  return var0.equals(var1);
               }

               for(int var2 = 0; var2 < var3; ++var2) {
                  if (var0.charAt(var2) != var1.charAt(var2)) {
                     return false;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   static String getStackTraceString(Throwable var0) {
      if (var0 == null) {
         return "";
      } else {
         for(Throwable var1 = var0; var1 != null; var1 = var1.getCause()) {
            if (var1 instanceof UnknownHostException) {
               return "";
            }
         }

         StringWriter var2 = new StringWriter();
         PrintWriter var3 = new PrintWriter(var2);
         var0.printStackTrace(var3);
         var3.flush();
         return var2.toString();
      }
   }

   static boolean isEmpty(CharSequence var0) {
      boolean var1;
      if (var0 != null && var0.length() != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static String logLevel(int var0) {
      switch (var0) {
         case 2:
            return "VERBOSE";
         case 3:
            return "DEBUG";
         case 4:
            return "INFO";
         case 5:
            return "WARN";
         case 6:
            return "ERROR";
         case 7:
            return "ASSERT";
         default:
            return "UNKNOWN";
      }
   }

   public static String toString(Object var0) {
      if (var0 == null) {
         return "null";
      } else if (!var0.getClass().isArray()) {
         return var0.toString();
      } else if (var0 instanceof boolean[]) {
         return Arrays.toString((boolean[])var0);
      } else if (var0 instanceof byte[]) {
         return Arrays.toString((byte[])var0);
      } else if (var0 instanceof char[]) {
         return Arrays.toString((char[])var0);
      } else if (var0 instanceof short[]) {
         return Arrays.toString((short[])var0);
      } else if (var0 instanceof int[]) {
         return Arrays.toString((int[])var0);
      } else if (var0 instanceof long[]) {
         return Arrays.toString((long[])var0);
      } else if (var0 instanceof float[]) {
         return Arrays.toString((float[])var0);
      } else if (var0 instanceof double[]) {
         return Arrays.toString((double[])var0);
      } else {
         return var0 instanceof Object[] ? Arrays.deepToString((Object[])var0) : "Couldn't find a correct type for the object";
      }
   }
}
