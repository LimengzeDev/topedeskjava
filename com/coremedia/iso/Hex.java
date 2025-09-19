package com.coremedia.iso;

import java.io.ByteArrayOutputStream;

public class Hex {
   private static final char[] DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

   public static byte[] decodeHex(String var0) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      int var2;
      for(int var1 = 0; var1 < var0.length(); var1 = var2) {
         var2 = var1 + 2;
         var3.write(Integer.parseInt(var0.substring(var1, var2), 16));
      }

      return var3.toByteArray();
   }

   public static String encodeHex(byte[] var0) {
      return encodeHex(var0, 0);
   }

   public static String encodeHex(byte[] var0, int var1) {
      int var5 = var0.length;
      int var3 = 0;
      int var2;
      if (var1 > 0) {
         var2 = var5 / var1;
      } else {
         var2 = 0;
      }

      char[] var7 = new char[(var5 << 1) + var2];

      for(var2 = 0; var3 < var5; ++var3) {
         int var4 = var2;
         if (var1 > 0) {
            var4 = var2;
            if (var3 % var1 == 0) {
               var4 = var2;
               if (var2 > 0) {
                  var7[var2] = '-';
                  var4 = var2 + 1;
               }
            }
         }

         int var6 = var4 + 1;
         char[] var8 = DIGITS;
         var7[var4] = var8[(var0[var3] & 240) >>> 4];
         var2 = var6 + 1;
         var7[var6] = var8[var0[var3] & 15];
      }

      return new String(var7);
   }
}
