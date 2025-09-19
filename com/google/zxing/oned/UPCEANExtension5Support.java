package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.EnumMap;
import java.util.Map;

final class UPCEANExtension5Support {
   private static final int[] CHECK_DIGIT_ENCODINGS = new int[]{24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
   private final int[] decodeMiddleCounters = new int[4];
   private final StringBuilder decodeRowStringBuffer = new StringBuilder();

   private int decodeMiddle(BitArray var1, int[] var2, StringBuilder var3) throws NotFoundException {
      int[] var11 = this.decodeMiddleCounters;
      var11[0] = 0;
      var11[1] = 0;
      var11[2] = 0;
      var11[3] = 0;
      int var9 = var1.getSize();
      int var4 = var2[1];
      int var6 = 0;

      int var5;
      int var7;
      for(var7 = 0; var6 < 5 && var4 < var9; var4 = var5) {
         int var10 = UPCEANReader.decodeDigit(var1, var11, var4, UPCEANReader.L_AND_G_PATTERNS);
         var3.append((char)(var10 % 10 + 48));
         int var8 = var11.length;

         for(var5 = 0; var5 < var8; ++var5) {
            var4 += var11[var5];
         }

         var8 = var7;
         if (var10 >= 10) {
            var8 = var7 | 1 << 4 - var6;
         }

         var5 = var4;
         if (var6 != 4) {
            var5 = var1.getNextUnset(var1.getNextSet(var4));
         }

         ++var6;
         var7 = var8;
      }

      if (var3.length() == 5) {
         var5 = determineCheckDigit(var7);
         if (extensionChecksum(var3.toString()) == var5) {
            return var4;
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private static int determineCheckDigit(int var0) throws NotFoundException {
      for(int var1 = 0; var1 < 10; ++var1) {
         if (var0 == CHECK_DIGIT_ENCODINGS[var1]) {
            return var1;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private static int extensionChecksum(CharSequence var0) {
      int var3 = var0.length();
      int var2 = var3 - 2;

      int var1;
      for(var1 = 0; var2 >= 0; var2 -= 2) {
         var1 += var0.charAt(var2) - 48;
      }

      var2 = var1 * 3;

      for(var1 = var3 - 1; var1 >= 0; var1 -= 2) {
         var2 += var0.charAt(var1) - 48;
      }

      return var2 * 3 % 10;
   }

   private static String parseExtension5String(String var0) {
      int var1 = 0;
      int var2 = var0.charAt(0);
      String var3 = "";
      if (var2 != 48) {
         if (var2 != 53) {
            if (var2 == 57) {
               label41: {
                  var0.hashCode();
                  switch (var0) {
                     case "90000":
                     case "99990":
                        var1 = 1;
                        break label41;
                     case "99991":
                        var1 = 2;
                        break label41;
                  }

                  var1 = -1;
               }

               switch (var1) {
                  case 0:
                     return null;
                  case 1:
                     return "Used";
                  case 2:
                     return "0.00";
               }
            }
         } else {
            var3 = "$";
         }
      } else {
         var3 = "£";
      }

      var2 = Integer.parseInt(var0.substring(1));
      var1 = var2 / 100;
      var2 %= 100;
      if (var2 < 10) {
         var0 = "0".concat(String.valueOf(var2));
      } else {
         var0 = String.valueOf(var2);
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var3);
      var4.append(String.valueOf(var1));
      var4.append('.');
      var4.append(var0);
      return var4.toString();
   }

   private static Map<ResultMetadataType, Object> parseExtensionString(String var0) {
      if (var0.length() != 5) {
         return null;
      } else {
         var0 = parseExtension5String(var0);
         if (var0 == null) {
            return null;
         } else {
            EnumMap var1 = new EnumMap(ResultMetadataType.class);
            var1.put(ResultMetadataType.SUGGESTED_PRICE, var0);
            return var1;
         }
      }
   }

   Result decodeRow(int var1, BitArray var2, int[] var3) throws NotFoundException {
      StringBuilder var7 = this.decodeRowStringBuffer;
      var7.setLength(0);
      int var6 = this.decodeMiddle(var2, var3, var7);
      String var13 = var7.toString();
      Map var10 = parseExtensionString(var13);
      float var5 = (float)(var3[0] + var3[1]) / 2.0F;
      float var4 = (float)var1;
      ResultPoint var9 = new ResultPoint(var5, var4);
      ResultPoint var11 = new ResultPoint((float)var6, var4);
      BarcodeFormat var8 = BarcodeFormat.UPC_EAN_EXTENSION;
      Result var12 = new Result(var13, (byte[])null, new ResultPoint[]{var9, var11}, var8);
      if (var10 != null) {
         var12.putAllMetadata(var10);
      }

      return var12;
   }
}
