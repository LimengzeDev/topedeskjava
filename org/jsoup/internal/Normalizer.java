package org.jsoup.internal;

import java.util.Locale;

public final class Normalizer {
   public static String lowerCase(String var0) {
      if (var0 != null) {
         var0 = var0.toLowerCase(Locale.ENGLISH);
      } else {
         var0 = "";
      }

      return var0;
   }

   public static String normalize(String var0) {
      return lowerCase(var0).trim();
   }
}
