package com.google.android.gms.common.util;

public final class HexDumpUtils {
   public static String dump(byte[] var0, int var1, int var2, boolean var3) {
      if (var0 != null && var0.length != 0 && var1 >= 0 && var2 > 0 && var1 + var2 <= var0.length) {
         int var5 = 57;
         if (var3) {
            var5 = 75;
         }

         StringBuilder var10 = new StringBuilder(var5 * ((var2 + 16 - 1) / 16));
         int var8 = var2;
         var5 = 0;

         int var6;
         for(int var7 = 0; var8 > 0; var7 = var6) {
            if (var5 == 0) {
               if (var2 < 65536) {
                  var10.append(String.format("%04X:", var1));
               } else {
                  var10.append(String.format("%08X:", var1));
               }

               var6 = var1;
            } else {
               var6 = var7;
               if (var5 == 8) {
                  var10.append(" -");
                  var6 = var7;
               }
            }

            var10.append(String.format(" %02X", var0[var1] & 255));
            --var8;
            var7 = var5 + 1;
            if (var3 && (var7 == 16 || var8 == 0)) {
               int var9 = 16 - var7;
               if (var9 > 0) {
                  for(var5 = 0; var5 < var9; ++var5) {
                     var10.append("   ");
                  }
               }

               if (var9 >= 8) {
                  var10.append("  ");
               }

               var10.append("  ");

               for(var5 = 0; var5 < var7; ++var5) {
                  char var4 = (char)var0[var6 + var5];
                  if (var4 < ' ' || var4 > '~') {
                     var4 = '.';
                  }

                  var10.append(var4);
               }
            }

            label79: {
               if (var7 != 16) {
                  var5 = var7;
                  if (var8 != 0) {
                     break label79;
                  }
               }

               var10.append('\n');
               var5 = 0;
            }

            ++var1;
         }

         return var10.toString();
      } else {
         return null;
      }
   }
}
