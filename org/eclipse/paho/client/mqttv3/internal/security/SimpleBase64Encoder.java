package org.eclipse.paho.client.mqttv3.internal.security;

public class SimpleBase64Encoder {
   private static final char[] PWDCHARS_ARRAY = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
   private static final String PWDCHARS_STRING = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

   public static byte[] decode(String var0) {
      byte[] var8 = var0.getBytes();
      int var3 = var8.length;
      byte[] var9 = new byte[var3 * 3 / 4];
      int var2 = 0;
      int var1 = 0;

      while(true) {
         byte var5 = 2;
         int var4;
         long var6;
         if (var3 < 4) {
            if (var3 == 3) {
               var6 = from64(var8, var2, 3);

               for(var4 = 1; var4 >= 0; --var4) {
                  var9[var1 + var4] = (byte)((int)(var6 & 255L));
                  var6 >>= 8;
               }
            }

            if (var3 == 2) {
               var9[var1] = (byte)((int)(from64(var8, var2, 2) & 255L));
            }

            return var9;
         }

         var6 = from64(var8, var2, 4);
         var3 -= 4;
         var4 = var2 + 4;

         for(var2 = var5; var2 >= 0; --var2) {
            var9[var1 + var2] = (byte)((int)(var6 & 255L));
            var6 >>= 8;
         }

         var1 += 3;
         var2 = var4;
      }
   }

   public static String encode(byte[] var0) {
      int var2 = var0.length;
      StringBuffer var3 = new StringBuffer((var2 + 2) / 3 * 4);

      int var1;
      for(var1 = 0; var2 >= 3; var2 -= 3) {
         var3.append(to64((long)((var0[var1] & 255) << 16 | (var0[var1 + 1] & 255) << 8 | var0[var1 + 2] & 255), 4));
         var1 += 3;
      }

      if (var2 == 2) {
         var3.append(to64((long)((var0[var1] & 255) << 8 | var0[var1 + 1] & 255), 3));
      }

      if (var2 == 1) {
         var3.append(to64((long)(var0[var1] & 255), 2));
      }

      return var3.toString();
   }

   private static final long from64(byte[] var0, int var1, int var2) {
      byte var4 = 0;
      long var9 = 0L;
      int var3 = var2;

      for(var2 = var4; var3 > 0; ++var1) {
         --var3;
         byte var11 = var0[var1];
         long var5;
         if (var11 == 47) {
            var5 = 1L;
         } else {
            var5 = 0L;
         }

         long var7 = var5;
         if (var11 >= 48) {
            var7 = var5;
            if (var11 <= 57) {
               var7 = (long)(var11 + 2 - 48);
            }
         }

         var5 = var7;
         if (var11 >= 65) {
            var5 = var7;
            if (var11 <= 90) {
               var5 = (long)(var11 + 12 - 65);
            }
         }

         var7 = var5;
         if (var11 >= 97) {
            var7 = var5;
            if (var11 <= 122) {
               var7 = (long)(var11 + 38 - 97);
            }
         }

         var9 += var7 << var2;
         var2 += 6;
      }

      return var9;
   }

   private static final String to64(long var0, int var2) {
      StringBuffer var3;
      for(var3 = new StringBuffer(var2); var2 > 0; var0 >>= 6) {
         --var2;
         var3.append(PWDCHARS_ARRAY[(int)(63L & var0)]);
      }

      return var3.toString();
   }
}
