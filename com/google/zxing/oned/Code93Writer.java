package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public class Code93Writer extends OneDimensionalCodeWriter {
   private static int appendPattern(boolean[] var0, int var1, int var2) {
      for(int var3 = 0; var3 < 9; ++var3) {
         boolean var4 = true;
         if ((1 << 8 - var3 & var2) == 0) {
            var4 = false;
         }

         var0[var1 + var3] = var4;
      }

      return 9;
   }

   @Deprecated
   protected static int appendPattern(boolean[] var0, int var1, int[] var2, boolean var3) {
      int var5 = var2.length;

      for(int var4 = 0; var4 < var5; ++var1) {
         if (var2[var4] != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         var0[var1] = var3;
         ++var4;
      }

      return 9;
   }

   private static int computeChecksumIndex(String var0, int var1) {
      int var3 = var0.length() - 1;
      int var4 = 0;

      for(int var2 = 1; var3 >= 0; --var3) {
         var4 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(var0.charAt(var3)) * var2;
         int var5 = var2 + 1;
         var2 = var5;
         if (var5 > var1) {
            var2 = 1;
         }
      }

      return var4 % 47;
   }

   static String convertToExtended(String var0) {
      int var3 = var0.length();
      StringBuilder var4 = new StringBuilder(var3 << 1);

      for(int var2 = 0; var2 < var3; ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 == 0) {
            var4.append("bU");
         } else if (var1 <= 26) {
            var4.append('a');
            var4.append((char)(var1 + 65 - 1));
         } else if (var1 <= 31) {
            var4.append('b');
            var4.append((char)(var1 + 65 - 27));
         } else if (var1 != ' ' && var1 != '$' && var1 != '%' && var1 != '+') {
            if (var1 <= ',') {
               var4.append('c');
               var4.append((char)(var1 + 65 - 33));
            } else if (var1 <= '9') {
               var4.append(var1);
            } else if (var1 == ':') {
               var4.append("cZ");
            } else if (var1 <= '?') {
               var4.append('b');
               var4.append((char)(var1 + 70 - 59));
            } else if (var1 == '@') {
               var4.append("bV");
            } else if (var1 <= 'Z') {
               var4.append(var1);
            } else if (var1 <= '_') {
               var4.append('b');
               var4.append((char)(var1 + 75 - 91));
            } else if (var1 == '`') {
               var4.append("bW");
            } else if (var1 <= 'z') {
               var4.append('d');
               var4.append((char)(var1 + 65 - 97));
            } else {
               if (var1 > 127) {
                  StringBuilder var5 = new StringBuilder("Requested content contains a non-encodable character: '");
                  var5.append(var1);
                  var5.append("'");
                  throw new IllegalArgumentException(var5.toString());
               }

               var4.append('b');
               var4.append((char)(var1 + 80 - 123));
            }
         } else {
            var4.append(var1);
         }
      }

      return var4.toString();
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.CODE_93) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      var1 = convertToExtended(var1);
      int var4 = var1.length();
      if (var4 > 80) {
         throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got ".concat(String.valueOf(var4)));
      } else {
         boolean[] var6 = new boolean[(var1.length() + 2 + 2) * 9 + 1];
         int var3 = Code93Reader.ASTERISK_ENCODING;
         int var2 = 0;

         for(var3 = appendPattern(var6, 0, var3); var2 < var4; ++var2) {
            int var5 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(var1.charAt(var2));
            var3 += appendPattern(var6, var3, Code93Reader.CHARACTER_ENCODINGS[var5]);
         }

         var4 = computeChecksumIndex(var1, 20);
         var2 = var3 + appendPattern(var6, var3, Code93Reader.CHARACTER_ENCODINGS[var4]);
         StringBuilder var7 = new StringBuilder();
         var7.append(var1);
         var7.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(var4));
         var3 = computeChecksumIndex(var7.toString(), 15);
         var2 += appendPattern(var6, var2, Code93Reader.CHARACTER_ENCODINGS[var3]);
         var6[var2 + appendPattern(var6, var2, Code93Reader.ASTERISK_ENCODING)] = true;
         return var6;
      }
   }
}
