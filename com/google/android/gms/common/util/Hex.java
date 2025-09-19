package com.google.android.gms.common.util;

public class Hex {
   private static final char[] zzgy = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   private static final char[] zzgz = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

   public static String bytesToStringLowercase(byte[] var0) {
      char[] var5 = new char[var0.length << 1];
      int var2 = 0;

      for(int var1 = 0; var2 < var0.length; ++var2) {
         int var3 = var0[var2] & 255;
         int var4 = var1 + 1;
         char[] var6 = zzgz;
         var5[var1] = var6[var3 >>> 4];
         var1 = var4 + 1;
         var5[var4] = var6[var3 & 15];
      }

      return new String(var5);
   }

   public static String bytesToStringUppercase(byte[] var0) {
      return bytesToStringUppercase(var0, false);
   }

   public static String bytesToStringUppercase(byte[] var0, boolean var1) {
      int var3 = var0.length;
      StringBuilder var4 = new StringBuilder(var3 << 1);

      for(int var2 = 0; var2 < var3 && (!var1 || var2 != var3 - 1 || (var0[var2] & 255) != 0); ++var2) {
         char[] var5 = zzgy;
         var4.append(var5[(var0[var2] & 240) >>> 4]);
         var4.append(var5[var0[var2] & 15]);
      }

      return var4.toString();
   }

   public static byte[] stringToBytes(String var0) throws IllegalArgumentException {
      int var3 = var0.length();
      if (var3 % 2 != 0) {
         throw new IllegalArgumentException("Hex string has odd number of characters");
      } else {
         byte[] var5 = new byte[var3 / 2];

         int var2;
         for(int var1 = 0; var1 < var3; var1 = var2) {
            int var4 = var1 / 2;
            var2 = var1 + 2;
            var5[var4] = (byte)Integer.parseInt(var0.substring(var1, var2), 16);
         }

         return var5;
      }
   }
}
