package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.StringCharacterIterator;
import java.util.Locale;

public final class StringUtils {
   private static final Charset UTF_8 = Charset.forName("UTF-8");

   private StringUtils() {
   }

   public static String byteCountToString(long var0) {
      if (-1000L < var0 && var0 < 1000L) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var0);
         var3.append(" B");
         return var3.toString();
      } else {
         StringCharacterIterator var2 = new StringCharacterIterator("kMGTPE");

         while(var0 <= -999950L || var0 >= 999950L) {
            var0 /= 1000L;
            var2.next();
         }

         return String.format(Locale.ROOT, "%.1f %cB", (double)var0 / 1000.0, var2.current());
      }
   }

   public static String calculateStringHash(String var0, ILogger var1) {
      if (var0 != null && !var0.isEmpty()) {
         NoSuchAlgorithmException var8;
         try {
            try {
               byte[] var3 = MessageDigest.getInstance("SHA-1").digest(var0.getBytes(UTF_8));
               BigInteger var2 = new BigInteger(1, var3);
               StringBuilder var10 = new StringBuilder(var2.toString(16));
               String var9 = var10.toString();
               return var9;
            } catch (NoSuchAlgorithmException var6) {
               var8 = var6;
            }
         } catch (Throwable var7) {
            var1.log(SentryLevel.INFO, "string: %s could not calculate its hash", var7, var0);
            return null;
         }

         var1.log(SentryLevel.INFO, "SHA-1 isn't available to calculate the hash.", (Throwable)var8);
      }

      return null;
   }

   public static String capitalize(String var0) {
      String var1 = var0;
      if (var0 != null) {
         if (var0.isEmpty()) {
            var1 = var0;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(var0.substring(0, 1).toUpperCase(Locale.ROOT));
            var2.append(var0.substring(1).toLowerCase(Locale.ROOT));
            var1 = var2.toString();
         }
      }

      return var1;
   }

   public static int countOf(String var0, char var1) {
      int var3 = 0;

      int var2;
      int var4;
      for(var2 = 0; var3 < var0.length(); var2 = var4) {
         var4 = var2;
         if (var0.charAt(var3) == var1) {
            var4 = var2 + 1;
         }

         ++var3;
      }

      return var2;
   }

   public static String getStringAfterDot(String var0) {
      if (var0 != null) {
         int var2 = var0.lastIndexOf(".");
         String var3 = var0;
         if (var2 >= 0) {
            int var1 = var0.length();
            ++var2;
            var3 = var0;
            if (var1 > var2) {
               var3 = var0.substring(var2);
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public static String removeSurrounding(String var0, String var1) {
      String var2 = var0;
      if (var0 != null) {
         var2 = var0;
         if (var1 != null) {
            var2 = var0;
            if (var0.startsWith(var1)) {
               var2 = var0;
               if (var0.endsWith(var1)) {
                  var2 = var0.substring(var1.length(), var0.length() - var1.length());
               }
            }
         }
      }

      return var2;
   }
}
