package io.netty.util.internal;

public final class ConstantTimeUtils {
   private ConstantTimeUtils() {
   }

   public static int equalsConstantTime(int var0, int var1) {
      var0 = ~(var0 ^ var1);
      var0 &= var0 >> 16;
      var0 &= var0 >> 8;
      var0 &= var0 >> 4;
      var0 &= var0 >> 2;
      return var0 & var0 >> 1 & 1;
   }

   public static int equalsConstantTime(long var0, long var2) {
      var0 = ~(var0 ^ var2);
      var0 &= var0 >> 32;
      var0 &= var0 >> 16;
      var0 &= var0 >> 8;
      var0 &= var0 >> 4;
      var0 &= var0 >> 2;
      return (int)(var0 & var0 >> 1 & 1L);
   }

   public static int equalsConstantTime(CharSequence var0, CharSequence var1) {
      if (var0.length() != var1.length()) {
         return 0;
      } else {
         int var2 = 0;

         int var3;
         for(var3 = 0; var2 < var0.length(); ++var2) {
            var3 |= var0.charAt(var2) ^ var1.charAt(var2);
         }

         return equalsConstantTime(var3, 0);
      }
   }

   public static int equalsConstantTime(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      int var6 = 0;
      int var5 = var3;

      for(var3 = var1; var3 < var4 + var1; ++var5) {
         var6 |= var0[var3] ^ var2[var5];
         ++var3;
      }

      return equalsConstantTime(var6, 0);
   }
}
