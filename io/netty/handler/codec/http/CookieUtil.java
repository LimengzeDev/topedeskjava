package io.netty.handler.codec.http;

import java.util.BitSet;

@Deprecated
final class CookieUtil {
   private static final BitSet VALID_COOKIE_NAME_OCTETS;
   private static final BitSet VALID_COOKIE_VALUE_OCTETS;

   static {
      BitSet var0 = validCookieValueOctets();
      VALID_COOKIE_VALUE_OCTETS = var0;
      VALID_COOKIE_NAME_OCTETS = validCookieNameOctets(var0);
   }

   private CookieUtil() {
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

   private static BitSet validCookieNameOctets(BitSet var0) {
      BitSet var1 = new BitSet(8);
      var1.or(var0);
      var1.set(40, false);
      var1.set(41, false);
      var1.set(60, false);
      var1.set(62, false);
      var1.set(64, false);
      var1.set(58, false);
      var1.set(47, false);
      var1.set(91, false);
      var1.set(93, false);
      var1.set(63, false);
      var1.set(61, false);
      var1.set(123, false);
      var1.set(125, false);
      var1.set(32, false);
      var1.set(9, false);
      return var1;
   }

   private static BitSet validCookieValueOctets() {
      BitSet var1 = new BitSet(8);

      for(int var0 = 35; var0 < 127; ++var0) {
         var1.set(var0);
      }

      var1.set(34, false);
      var1.set(44, false);
      var1.set(59, false);
      var1.set(92, false);
      return var1;
   }
}
