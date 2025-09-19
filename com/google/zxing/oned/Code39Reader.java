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

public final class Code39Reader extends OneDReader {
   static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";
   static final int ASTERISK_ENCODING = 148;
   static final int[] CHARACTER_ENCODINGS = new int[]{52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};
   private final int[] counters;
   private final StringBuilder decodeRowResult;
   private final boolean extendedMode;
   private final boolean usingCheckDigit;

   public Code39Reader() {
      this(false);
   }

   public Code39Reader(boolean var1) {
      this(var1, false);
   }

   public Code39Reader(boolean var1, boolean var2) {
      this.usingCheckDigit = var1;
      this.extendedMode = var2;
      this.decodeRowResult = new StringBuilder(20);
      this.counters = new int[9];
   }

   private static String decodeExtended(CharSequence var0) throws FormatException {
      int var4 = var0.length();
      StringBuilder var5 = new StringBuilder(var4);

      for(int var2 = 0; var2 < var4; ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 != '+' && var1 != '$' && var1 != '%' && var1 != '/') {
            var5.append(var1);
         } else {
            int var3;
            label131: {
               var3 = var2 + 1;
               char var6 = var0.charAt(var3);
               if (var1 != '$') {
                  label110: {
                     if (var1 != '%') {
                        if (var1 == '+') {
                           if (var6 < 'A' || var6 > 'Z') {
                              throw FormatException.getFormatInstance();
                           }

                           var2 = var6 + 32;
                           break label110;
                        }

                        if (var1 == '/') {
                           if (var6 < 'A' || var6 > 'O') {
                              if (var6 != 'Z') {
                                 throw FormatException.getFormatInstance();
                              }

                              var1 = ':';
                              break label131;
                           }

                           var2 = var6 - 32;
                           break label110;
                        }
                     } else {
                        if (var6 >= 'A' && var6 <= 'E') {
                           var2 = var6 - 38;
                           break label110;
                        }

                        if (var6 >= 'F' && var6 <= 'J') {
                           var2 = var6 - 11;
                           break label110;
                        }

                        if (var6 >= 'K' && var6 <= 'O') {
                           var2 = var6 + 16;
                           break label110;
                        }

                        if (var6 >= 'P' && var6 <= 'T') {
                           var2 = var6 + 43;
                           break label110;
                        }

                        if (var6 != 'U') {
                           if (var6 == 'V') {
                              var1 = '@';
                           } else if (var6 == 'W') {
                              var1 = '`';
                           } else {
                              if (var6 != 'X' && var6 != 'Y' && var6 != 'Z') {
                                 throw FormatException.getFormatInstance();
                              }

                              var1 = 127;
                           }
                           break label131;
                        }
                     }

                     var1 = 0;
                     break label131;
                  }
               } else {
                  if (var6 < 'A' || var6 > 'Z') {
                     throw FormatException.getFormatInstance();
                  }

                  var2 = var6 - 64;
               }

               var1 = (char)var2;
            }

            var5.append(var1);
            var2 = var3;
         }
      }

      return var5.toString();
   }

   private static int[] findAsteriskPattern(BitArray var0, int[] var1) throws NotFoundException {
      int var5 = var0.getSize();
      int var4 = var0.getNextSet(0);
      int var6 = var1.length;
      int var2 = var4;
      boolean var8 = false;

      for(int var3 = 0; var4 < var5; ++var4) {
         if (var0.get(var4) != var8) {
            int var10002 = var1[var3]++;
         } else {
            if (var3 == var6 - 1) {
               if (toNarrowWidePattern(var1) == 148 && var0.isRange(Math.max(0, var2 - (var4 - var2) / 2), var2, false)) {
                  return new int[]{var2, var4};
               }

               var2 += var1[0] + var1[1];
               int var7 = var3 - 1;
               System.arraycopy(var1, 2, var1, 0, var7);
               var1[var7] = 0;
               var1[var3] = 0;
               --var3;
            } else {
               ++var3;
            }

            var1[var3] = 1;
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
            if (var0 == 148) {
               return '*';
            }

            throw NotFoundException.getNotFoundInstance();
         }

         if (var2[var1] == var0) {
            return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(var1);
         }

         ++var1;
      }
   }

   private static int toNarrowWidePattern(int[] var0) {
      int var10 = var0.length;
      byte var9 = 0;
      int var2 = 0;

      while(true) {
         int var1 = Integer.MAX_VALUE;
         int var6 = var0.length;

         int var3;
         int var4;
         int var5;
         for(var3 = 0; var3 < var6; var1 = var4) {
            var5 = var0[var3];
            var4 = var1;
            if (var5 < var1) {
               var4 = var1;
               if (var5 > var2) {
                  var4 = var5;
               }
            }

            ++var3;
         }

         var6 = 0;
         var2 = 0;
         var4 = 0;

         int var7;
         for(var3 = 0; var6 < var10; var3 = var5) {
            int var11 = var0[var6];
            int var8 = var2;
            var7 = var4;
            var5 = var3;
            if (var11 > var1) {
               var7 = var4 | 1 << var10 - 1 - var6;
               var8 = var2 + 1;
               var5 = var3 + var11;
            }

            ++var6;
            var2 = var8;
            var4 = var7;
         }

         if (var2 == 3) {
            var5 = var2;

            for(var2 = var9; var2 < var10 && var5 > 0; var5 = var6) {
               var7 = var0[var2];
               var6 = var5;
               if (var7 > var1) {
                  var6 = var5 - 1;
                  if (var7 << 1 >= var3) {
                     return -1;
                  }
               }

               ++var2;
            }

            return var4;
         }

         if (var2 <= 3) {
            return -1;
         }

         var2 = var1;
      }
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, ChecksumException, FormatException {
      int[] var15 = this.counters;
      Arrays.fill(var15, 0);
      StringBuilder var16 = this.decodeRowResult;
      var16.setLength(0);
      int[] var18 = findAsteriskPattern(var2, var15);
      int var9 = var2.getNextSet(var18[1]);
      int var13 = var2.getSize();

      while(true) {
         recordPattern(var2, var9, var15);
         int var10 = toNarrowWidePattern(var15);
         if (var10 < 0) {
            throw NotFoundException.getNotFoundInstance();
         }

         char var4 = patternToChar(var10);
         var16.append(var4);
         int var12 = var15.length;
         var10 = var9;

         int var11;
         for(var11 = 0; var11 < var12; ++var11) {
            var10 += var15[var11];
         }

         var12 = var2.getNextSet(var10);
         if (var4 == '*') {
            var16.setLength(var16.length() - 1);
            int var14 = var15.length;
            var11 = 0;

            for(var10 = 0; var11 < var14; ++var11) {
               var10 += var15[var11];
            }

            if (var12 != var13 && var12 - var9 - var10 << 1 < var10) {
               throw NotFoundException.getNotFoundInstance();
            }

            if (this.usingCheckDigit) {
               var13 = var16.length() - 1;
               var11 = 0;

               for(var12 = 0; var11 < var13; ++var11) {
                  var12 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.decodeRowResult.charAt(var11));
               }

               if (var16.charAt(var13) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(var12 % 43)) {
                  throw ChecksumException.getChecksumInstance();
               }

               var16.setLength(var13);
            }

            if (var16.length() != 0) {
               String var17;
               if (this.extendedMode) {
                  var17 = decodeExtended(var16);
               } else {
                  var17 = var16.toString();
               }

               float var5 = (float)(var18[1] + var18[0]) / 2.0F;
               float var8 = (float)var9;
               float var6 = (float)var10 / 2.0F;
               float var7 = (float)var1;
               ResultPoint var21 = new ResultPoint(var5, var7);
               ResultPoint var20 = new ResultPoint(var8 + var6, var7);
               BarcodeFormat var19 = BarcodeFormat.CODE_39;
               return new Result(var17, (byte[])null, new ResultPoint[]{var21, var20}, var19);
            }

            throw NotFoundException.getNotFoundInstance();
         }

         var9 = var12;
      }
   }
}
