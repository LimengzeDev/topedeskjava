package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

public final class Code93Reader extends OneDReader {
   private static final char[] ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
   static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";
   static final int ASTERISK_ENCODING;
   static final int[] CHARACTER_ENCODINGS;
   private final int[] counters = new int[6];
   private final StringBuilder decodeRowResult = new StringBuilder(20);

   static {
      int[] var0 = new int[]{276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
      CHARACTER_ENCODINGS = var0;
      ASTERISK_ENCODING = var0[47];
   }

   private static void checkChecksums(CharSequence var0) throws ChecksumException {
      int var1 = var0.length();
      checkOneChecksum(var0, var1 - 2, 20);
      checkOneChecksum(var0, var1 - 1, 15);
   }

   private static void checkOneChecksum(CharSequence var0, int var1, int var2) throws ChecksumException {
      int var4 = var1 - 1;
      int var5 = 0;

      for(int var3 = 1; var4 >= 0; --var4) {
         var5 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(var0.charAt(var4)) * var3;
         int var6 = var3 + 1;
         var3 = var6;
         if (var6 > var2) {
            var3 = 1;
         }
      }

      if (var0.charAt(var1) != ALPHABET[var5 % 47]) {
         throw ChecksumException.getChecksumInstance();
      }
   }

   private static String decodeExtended(CharSequence var0) throws FormatException {
      int var4 = var0.length();
      StringBuilder var5 = new StringBuilder(var4);

      for(int var2 = 0; var2 < var4; ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 >= 'a' && var1 <= 'd') {
            if (var2 >= var4 - 1) {
               throw FormatException.getFormatInstance();
            }

            int var3;
            label139: {
               label105: {
                  var3 = var2 + 1;
                  char var6 = var0.charAt(var3);
                  switch (var1) {
                     case 'a':
                        if (var6 < 'A' || var6 > 'Z') {
                           throw FormatException.getFormatInstance();
                        }

                        var2 = var6 - 64;
                        break;
                     case 'b':
                        if (var6 >= 'A' && var6 <= 'E') {
                           var2 = var6 - 38;
                        } else if (var6 >= 'F' && var6 <= 'J') {
                           var2 = var6 - 11;
                        } else if (var6 >= 'K' && var6 <= 'O') {
                           var2 = var6 + 16;
                        } else {
                           if (var6 < 'P' || var6 > 'T') {
                              if (var6 != 'U') {
                                 if (var6 == 'V') {
                                    var1 = '@';
                                 } else if (var6 == 'W') {
                                    var1 = '`';
                                 } else {
                                    if (var6 < 'X' || var6 > 'Z') {
                                       throw FormatException.getFormatInstance();
                                    }

                                    var1 = 127;
                                 }
                                 break label139;
                              }
                              break label105;
                           }

                           var2 = var6 + 43;
                        }
                        break;
                     case 'c':
                        if (var6 < 'A' || var6 > 'O') {
                           if (var6 != 'Z') {
                              throw FormatException.getFormatInstance();
                           }

                           var1 = ':';
                           break label139;
                        }

                        var2 = var6 - 32;
                        break;
                     case 'd':
                        if (var6 < 'A' || var6 > 'Z') {
                           throw FormatException.getFormatInstance();
                        }

                        var2 = var6 + 32;
                        break;
                     default:
                        break label105;
                  }

                  var1 = (char)var2;
                  break label139;
               }

               var1 = 0;
            }

            var5.append(var1);
            var2 = var3;
         } else {
            var5.append(var1);
         }
      }

      return var5.toString();
   }

   private int[] findAsteriskPattern(BitArray var1) throws NotFoundException {
      int var5 = var1.getSize();
      int var4 = var1.getNextSet(0);
      Arrays.fill(this.counters, 0);
      int[] var9 = this.counters;
      int var6 = var9.length;
      int var2 = var4;
      boolean var8 = false;

      for(int var3 = 0; var4 < var5; ++var4) {
         if (var1.get(var4) != var8) {
            int var10002 = var9[var3]++;
         } else {
            if (var3 == var6 - 1) {
               if (toPattern(var9) == ASTERISK_ENCODING) {
                  return new int[]{var2, var4};
               }

               var2 += var9[0] + var9[1];
               int var7 = var3 - 1;
               System.arraycopy(var9, 2, var9, 0, var7);
               var9[var7] = 0;
               var9[var3] = 0;
               --var3;
            } else {
               ++var3;
            }

            var9[var3] = 1;
            var8 ^= true;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private static char patternToChar(int var0) throws NotFoundException {
      int var1 = 0;

      while(true) {
         int[] var2 = CHARACTER_ENCODINGS;
         if (var1 >= var2.length) {
            throw NotFoundException.getNotFoundInstance();
         }

         if (var2[var1] == var0) {
            return ALPHABET[var1];
         }

         ++var1;
      }
   }

   private static int toPattern(int[] var0) {
      int var2 = var0.length;
      int var1 = 0;

      int var3;
      for(var3 = 0; var1 < var2; ++var1) {
         var3 += var0[var1];
      }

      int var6 = var0.length;
      int var4 = 0;

      for(var1 = 0; var4 < var6; var1 = var2) {
         int var7 = Math.round((float)var0[var4] * 9.0F / (float)var3);
         if (var7 <= 0 || var7 > 4) {
            return -1;
         }

         if ((var4 & 1) == 0) {
            int var5 = 0;

            while(true) {
               var2 = var1;
               if (var5 >= var7) {
                  break;
               }

               var1 = var1 << 1 | 1;
               ++var5;
            }
         } else {
            var2 = var1 << var7;
         }

         ++var4;
      }

      return var1;
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, ChecksumException, FormatException {
      int[] var18 = this.findAsteriskPattern(var2);
      int var9 = var2.getNextSet(var18[1]);
      int var13 = var2.getSize();
      int[] var15 = this.counters;
      Arrays.fill(var15, 0);
      StringBuilder var16 = this.decodeRowResult;
      var16.setLength(0);

      while(true) {
         recordPattern(var2, var9, var15);
         int var10 = toPattern(var15);
         if (var10 < 0) {
            throw NotFoundException.getNotFoundInstance();
         }

         char var4 = patternToChar(var10);
         var16.append(var4);
         int var12 = var15.length;
         int var11 = var9;

         for(var10 = 0; var10 < var12; ++var10) {
            var11 += var15[var10];
         }

         var12 = var2.getNextSet(var11);
         if (var4 == '*') {
            var16.deleteCharAt(var16.length() - 1);
            int var14 = var15.length;
            var10 = 0;

            for(var11 = 0; var10 < var14; ++var10) {
               var11 += var15[var10];
            }

            if (var12 != var13 && var2.get(var12)) {
               if (var16.length() >= 2) {
                  checkChecksums(var16);
                  var16.setLength(var16.length() - 2);
                  String var17 = decodeExtended(var16);
                  float var8 = (float)(var18[1] + var18[0]) / 2.0F;
                  float var5 = (float)var9;
                  float var6 = (float)var11 / 2.0F;
                  float var7 = (float)var1;
                  ResultPoint var19 = new ResultPoint(var8, var7);
                  ResultPoint var21 = new ResultPoint(var5 + var6, var7);
                  BarcodeFormat var20 = BarcodeFormat.CODE_93;
                  return new Result(var17, (byte[])null, new ResultPoint[]{var19, var21}, var20);
               }

               throw NotFoundException.getNotFoundInstance();
            }

            throw NotFoundException.getNotFoundInstance();
         }

         var9 = var12;
      }
   }
}
