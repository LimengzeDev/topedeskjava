package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class Code39Writer extends OneDimensionalCodeWriter {
   private static void toIntArray(int var0, int[] var1) {
      for(int var2 = 0; var2 < 9; ++var2) {
         byte var3 = 1;
         if ((1 << 8 - var2 & var0) != 0) {
            var3 = 2;
         }

         var1[var2] = var3;
      }

   }

   private static String tryToConvertToExtendedMode(String var0) {
      int var3 = var0.length();
      StringBuilder var4 = new StringBuilder();

      for(int var2 = 0; var2 < var3; ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 != 0) {
            if (var1 != ' ') {
               if (var1 == '@') {
                  var4.append("%V");
                  continue;
               }

               if (var1 == '`') {
                  var4.append("%W");
                  continue;
               }

               if (var1 != '-' && var1 != '.') {
                  if (var1 <= 26) {
                     var4.append('$');
                     var4.append((char)(var1 - 1 + 65));
                     continue;
                  }

                  if (var1 < ' ') {
                     var4.append('%');
                     var4.append((char)(var1 - 27 + 65));
                     continue;
                  }

                  if (var1 > ',' && var1 != '/' && var1 != ':') {
                     if (var1 <= '9') {
                        var4.append((char)(var1 - 48 + 48));
                     } else if (var1 <= '?') {
                        var4.append('%');
                        var4.append((char)(var1 - 59 + 70));
                     } else if (var1 <= 'Z') {
                        var4.append((char)(var1 - 65 + 65));
                     } else if (var1 <= '_') {
                        var4.append('%');
                        var4.append((char)(var1 - 91 + 75));
                     } else if (var1 <= 'z') {
                        var4.append('+');
                        var4.append((char)(var1 - 97 + 65));
                     } else {
                        if (var1 > 127) {
                           var4 = new StringBuilder("Requested content contains a non-encodable character: '");
                           var4.append(var0.charAt(var2));
                           var4.append("'");
                           throw new IllegalArgumentException(var4.toString());
                        }

                        var4.append('%');
                        var4.append((char)(var1 - 123 + 80));
                     }
                     continue;
                  }

                  var4.append('/');
                  var4.append((char)(var1 - 33 + 65));
                  continue;
               }
            }

            var4.append(var1);
         } else {
            var4.append("%U");
         }
      }

      return var4.toString();
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.CODE_39) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var4 = var1.length();
      if (var4 > 80) {
         throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(var4)));
      } else {
         int var3 = 0;

         int var2;
         String var6;
         while(true) {
            var2 = var4;
            var6 = var1;
            if (var3 >= var4) {
               break;
            }

            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(var1.charAt(var3)) < 0) {
               var6 = tryToConvertToExtendedMode(var1);
               var2 = var6.length();
               if (var2 > 80) {
                  StringBuilder var9 = new StringBuilder("Requested contents should be less than 80 digits long, but got ");
                  var9.append(var2);
                  var9.append(" (extended full ASCII mode)");
                  throw new IllegalArgumentException(var9.toString());
               }
               break;
            }

            ++var3;
         }

         int[] var8 = new int[9];
         boolean[] var7 = new boolean[var2 * 13 + 25];
         toIntArray(148, var8);
         var3 = appendPattern(var7, 0, var8, true);
         int[] var10 = new int[]{1};
         var4 = var3 + appendPattern(var7, var3, var10, false);

         for(var3 = 0; var3 < var2; ++var3) {
            int var5 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(var6.charAt(var3));
            toIntArray(Code39Reader.CHARACTER_ENCODINGS[var5], var8);
            var4 += appendPattern(var7, var4, var8, true);
            var4 += appendPattern(var7, var4, var10, false);
         }

         toIntArray(148, var8);
         appendPattern(var7, var4, var8, true);
         return var7;
      }
   }
}
