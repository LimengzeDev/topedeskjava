package com.sensorsdata.analytics.android.sdk.util;

import com.sensorsdata.analytics.android.sdk.SALog;
import java.io.UnsupportedEncodingException;

public class Base64Coder {
   public static final String CHARSET_UTF8 = "UTF-8";
   private static char[] map1 = new char[64];
   private static byte[] map2 = new byte[128];

   static {
      byte var3 = 0;
      char var0 = 'A';

      int var1;
      for(var1 = 0; var0 <= 'Z'; ++var1) {
         map1[var1] = var0++;
      }

      for(var0 = 'a'; var0 <= 'z'; ++var1) {
         map1[var1] = var0++;
      }

      for(var0 = '0'; var0 <= '9'; ++var1) {
         map1[var1] = var0++;
      }

      char[] var4 = map1;
      var4[var1] = '+';
      var4[var1 + 1] = '/';
      int var2 = 0;

      while(true) {
         byte[] var5 = map2;
         var1 = var3;
         if (var2 >= var5.length) {
            while(var1 < 64) {
               map2[map1[var1]] = (byte)var1;
               ++var1;
            }

            return;
         }

         var5[var2] = -1;
         ++var2;
      }
   }

   public static byte[] decode(String var0) {
      return decode(var0.toCharArray());
   }

   public static byte[] decode(char[] var0) {
      int var3 = var0.length;
      if (var3 % 4 != 0) {
         throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
      } else {
         while(var3 > 0 && var0[var3 - 1] == '=') {
            --var3;
         }

         int var7 = var3 * 3 / 4;
         byte[] var10 = new byte[var7];
         int var1 = 0;
         int var2 = 0;

         while(var1 < var3) {
            int var5 = var1 + 1;
            char var9 = var0[var1];
            int var4 = var5 + 1;
            char var8 = var0[var5];
            char var12;
            if (var4 < var3) {
               var1 = var4 + 1;
               var12 = var0[var4];
            } else {
               var1 = var4;
               var12 = 'A';
            }

            char var13;
            if (var1 < var3) {
               var5 = var1 + 1;
               char var6 = var0[var1];
               var1 = var5;
               var13 = var6;
            } else {
               var13 = 'A';
            }

            if (var9 <= 127 && var8 <= 127 && var12 <= 127 && var13 <= 127) {
               byte[] var11 = map2;
               byte var17 = var11[var9];
               byte var14 = var11[var8];
               byte var16 = var11[var12];
               byte var15 = var11[var13];
               if (var17 >= 0 && var14 >= 0 && var16 >= 0 && var15 >= 0) {
                  var4 = var2 + 1;
                  var10[var2] = (byte)(var17 << 2 | var14 >>> 4);
                  var2 = var4;
                  if (var4 < var7) {
                     var10[var4] = (byte)((var14 & 15) << 4 | var16 >>> 2);
                     var2 = var4 + 1;
                  }

                  if (var2 < var7) {
                     var10[var2] = (byte)((var16 & 3) << 6 | var15);
                     ++var2;
                  }
                  continue;
               }

               throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }

            throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
         }

         return var10;
      }
   }

   public static String decodeString(String var0) {
      return new String(decode(var0));
   }

   public static char[] encode(byte[] var0) {
      return encode(var0, var0.length);
   }

   public static char[] encode(byte[] var0, int var1) {
      int var8 = (var1 * 4 + 2) / 3;
      char[] var12 = new char[(var1 + 2) / 3 * 4];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var4 + 1;
         int var9 = var0[var4] & 255;
         if (var6 < var1) {
            var4 = var6 + 1;
            var6 = var0[var6] & 255;
         } else {
            var4 = var6;
            var6 = 0;
         }

         int var7;
         if (var4 < var1) {
            var7 = var0[var4] & 255;
            ++var4;
         } else {
            var7 = 0;
         }

         int var10 = var5 + 1;
         char[] var11 = map1;
         var12[var5] = var11[var9 >>> 2];
         var5 = var10 + 1;
         var12[var10] = var11[(var9 & 3) << 4 | var6 >>> 4];
         byte var3 = 61;
         char var2;
         if (var5 < var8) {
            var2 = var11[(var6 & 15) << 2 | var7 >>> 6];
         } else {
            var2 = '=';
         }

         var12[var5] = var2;
         ++var5;
         var2 = (char)var3;
         if (var5 < var8) {
            var2 = var11[var7 & 63];
         }

         var12[var5] = var2;
      }

      return var12;
   }

   public static String encodeString(String var0) {
      try {
         var0 = new String(encode(var0.getBytes("UTF-8")));
         return var0;
      } catch (UnsupportedEncodingException var1) {
         SALog.printStackTrace(var1);
         return "";
      }
   }
}
