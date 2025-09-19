package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.InternalThreadLocalMap;
import java.util.BitSet;

final class CookieUtil {
   private static final BitSet VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS = validCookieAttributeValueOctets();
   private static final BitSet VALID_COOKIE_NAME_OCTETS = validCookieNameOctets();
   private static final BitSet VALID_COOKIE_VALUE_OCTETS = validCookieValueOctets();

   private CookieUtil() {
   }

   static void add(StringBuilder var0, String var1) {
      var0.append(var1);
      var0.append(';');
      var0.append(' ');
   }

   static void add(StringBuilder var0, String var1, long var2) {
      var0.append(var1);
      var0.append('=');
      var0.append(var2);
      var0.append(';');
      var0.append(' ');
   }

   static void add(StringBuilder var0, String var1, String var2) {
      var0.append(var1);
      var0.append('=');
      var0.append(var2);
      var0.append(';');
      var0.append(' ');
   }

   static void addQuoted(StringBuilder var0, String var1, String var2) {
      String var3 = var2;
      if (var2 == null) {
         var3 = "";
      }

      var0.append(var1);
      var0.append('=');
      var0.append('"');
      var0.append(var3);
      var0.append('"');
      var0.append(';');
      var0.append(' ');
   }

   static int firstInvalidCookieNameOctet(CharSequence var0) {
      return firstInvalidOctet(var0, VALID_COOKIE_NAME_OCTETS);
   }

   static int firstInvalidCookieValueOctet(CharSequence var0) {
      return firstInvalidOctet(var0, VALID_COOKIE_VALUE_OCTETS);
   }

   static int firstInvalidOctet(CharSequence var0, BitSet var1) {
      for(int var2 = 0; var2 < var0.length(); ++var2) {
         if (!var1.get(var0.charAt(var2))) {
            return var2;
         }
      }

      return -1;
   }

   static StringBuilder stringBuilder() {
      return InternalThreadLocalMap.get().stringBuilder();
   }

   static String stripTrailingSeparator(StringBuilder var0) {
      if (var0.length() > 0) {
         var0.setLength(var0.length() - 2);
      }

      return var0.toString();
   }

   static String stripTrailingSeparatorOrNull(StringBuilder var0) {
      String var1;
      if (var0.length() == 0) {
         var1 = null;
      } else {
         var1 = stripTrailingSeparator(var0);
      }

      return var1;
   }

   static CharSequence unwrapValue(CharSequence var0) {
      int var1 = var0.length();
      CharSequence var3 = var0;
      if (var1 > 0) {
         var3 = var0;
         if (var0.charAt(0) == '"') {
            if (var1 >= 2) {
               int var2 = var1 - 1;
               if (var0.charAt(var2) == '"') {
                  Object var4;
                  if (var1 == 2) {
                     var4 = "";
                  } else {
                     var4 = var0.subSequence(1, var2);
                  }

                  return (CharSequence)var4;
               }
            }

            var3 = null;
         }
      }

      return var3;
   }

   private static BitSet validCookieAttributeValueOctets() {
      BitSet var1 = new BitSet();

      for(int var0 = 32; var0 < 127; ++var0) {
         var1.set(var0);
      }

      var1.set(59, false);
      return var1;
   }

   private static BitSet validCookieNameOctets() {
      BitSet var1 = new BitSet();

      int var0;
      for(var0 = 32; var0 < 127; ++var0) {
         var1.set(var0);
      }

      for(var0 = 0; var0 < 19; ++var0) {
         var1.set((new int[]{40, 41, 60, 62, 64, 44, 59, 58, 92, 34, 47, 91, 93, 63, 61, 123, 125, 32, 9})[var0], false);
      }

      return var1;
   }

   private static BitSet validCookieValueOctets() {
      BitSet var1 = new BitSet();
      var1.set(33);

      int var0;
      for(var0 = 35; var0 <= 43; ++var0) {
         var1.set(var0);
      }

      for(var0 = 45; var0 <= 58; ++var0) {
         var1.set(var0);
      }

      for(var0 = 60; var0 <= 91; ++var0) {
         var1.set(var0);
      }

      for(var0 = 93; var0 <= 126; ++var0) {
         var1.set(var0);
      }

      return var1;
   }

   static String validateAttributeValue(String var0, String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var3 = var1.trim();
         if (var3.isEmpty()) {
            return null;
         } else {
            int var2 = firstInvalidOctet(var3, VALID_COOKIE_ATTRIBUTE_VALUE_OCTETS);
            if (var2 == -1) {
               return var3;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append(var0);
               var4.append(" contains the prohibited characters: ");
               var4.append(var3.charAt(var2));
               throw new IllegalArgumentException(var4.toString());
            }
         }
      }
   }
}
