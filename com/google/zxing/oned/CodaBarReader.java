package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

public final class CodaBarReader extends OneDReader {
   static final char[] ALPHABET = "0123456789-$:/.+ABCD".toCharArray();
   private static final String ALPHABET_STRING = "0123456789-$:/.+ABCD";
   static final int[] CHARACTER_ENCODINGS = new int[]{3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
   private static final float MAX_ACCEPTABLE = 2.0F;
   private static final int MIN_CHARACTER_LENGTH = 3;
   private static final float PADDING = 1.5F;
   private static final char[] STARTEND_ENCODING = new char[]{'A', 'B', 'C', 'D'};
   private int counterLength = 0;
   private int[] counters = new int[80];
   private final StringBuilder decodeRowResult = new StringBuilder(20);

   static boolean arrayContains(char[] var0, char var1) {
      if (var0 != null) {
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (var0[var2] == var1) {
               return true;
            }
         }
      }

      return false;
   }

   private void counterAppend(int var1) {
      int[] var3 = this.counters;
      int var2 = this.counterLength;
      var3[var2] = var1;
      var1 = var2 + 1;
      this.counterLength = var1;
      if (var1 >= var3.length) {
         int[] var4 = new int[var1 << 1];
         System.arraycopy(var3, 0, var4, 0, var1);
         this.counters = var4;
      }

   }

   private int findStartPattern() throws NotFoundException {
      for(int var1 = 1; var1 < this.counterLength; var1 += 2) {
         int var2 = this.toNarrowWidePattern(var1);
         if (var2 != -1 && arrayContains(STARTEND_ENCODING, ALPHABET[var2])) {
            int var3 = 0;

            for(var2 = var1; var2 < var1 + 7; ++var2) {
               var3 += this.counters[var2];
            }

            if (var1 == 1 || this.counters[var1 - 1] >= var3 / 2) {
               return var1;
            }
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private void setCounters(BitArray var1) throws NotFoundException {
      int var2 = 0;
      this.counterLength = 0;
      int var3 = var1.getNextUnset(0);
      int var4 = var1.getSize();
      if (var3 < var4) {
         for(boolean var5 = true; var3 < var4; ++var3) {
            if (var1.get(var3) != var5) {
               ++var2;
            } else {
               this.counterAppend(var2);
               var5 ^= true;
               var2 = 1;
            }
         }

         this.counterAppend(var2);
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private int toNarrowWidePattern(int var1) {
      int var11 = var1 + 7;
      if (var11 >= this.counterLength) {
         return -1;
      } else {
         int[] var12 = this.counters;
         int var10 = Integer.MAX_VALUE;
         byte var8 = 0;
         int var3 = var1;
         int var5 = Integer.MAX_VALUE;

         int var2;
         int var4;
         int var6;
         int var7;
         for(var2 = 0; var3 < var11; var2 = var7) {
            var6 = var12[var3];
            var4 = var5;
            if (var6 < var5) {
               var4 = var6;
            }

            var7 = var2;
            if (var6 > var2) {
               var7 = var6;
            }

            var3 += 2;
            var5 = var4;
         }

         int var9 = (var5 + var2) / 2;
         var2 = var1 + 1;
         var3 = 0;

         for(var6 = var10; var2 < var11; var3 = var7) {
            var5 = var12[var2];
            var4 = var6;
            if (var5 < var6) {
               var4 = var5;
            }

            var7 = var3;
            if (var5 > var3) {
               var7 = var5;
            }

            var2 += 2;
            var6 = var4;
         }

         var7 = (var6 + var3) / 2;
         var4 = 128;
         var3 = 0;
         var2 = 0;

         while(true) {
            var5 = var8;
            if (var3 >= 7) {
               while(true) {
                  var12 = CHARACTER_ENCODINGS;
                  if (var5 >= var12.length) {
                     return -1;
                  }

                  if (var12[var5] == var2) {
                     return var5;
                  }

                  ++var5;
               }
            }

            if ((var3 & 1) == 0) {
               var6 = var9;
            } else {
               var6 = var7;
            }

            var4 >>= 1;
            var5 = var2;
            if (var12[var1 + var3] > var6) {
               var5 = var2 | var4;
            }

            ++var3;
            var2 = var5;
         }
      }
   }

   private void validatePattern(int var1) throws NotFoundException {
      int[] var10 = new int[]{0, 0, 0, 0};
      int[] var13 = new int[]{0, 0, 0, 0};
      int var8 = this.decodeRowResult.length() - 1;
      byte var7 = 0;
      int var4 = var1;
      int var3 = 0;

      while(true) {
         int var6 = CHARACTER_ENCODINGS[this.decodeRowResult.charAt(var3)];

         int var5;
         for(var5 = 6; var5 >= 0; --var5) {
            int var9 = (var5 & 1) + ((var6 & 1) << 1);
            var10[var9] += this.counters[var4 + var5];
            int var10002 = var13[var9]++;
            var6 >>= 1;
         }

         if (var3 >= var8) {
            float[] var12 = new float[4];
            float[] var11 = new float[4];
            var5 = 0;

            while(true) {
               var3 = var7;
               var4 = var1;
               if (var5 >= 2) {
                  while(true) {
                     var5 = CHARACTER_ENCODINGS[this.decodeRowResult.charAt(var3)];

                     for(var1 = 6; var1 >= 0; --var1) {
                        var6 = (var1 & 1) + ((var5 & 1) << 1);
                        float var2 = (float)this.counters[var4 + var1];
                        if (var2 < var11[var6] || var2 > var12[var6]) {
                           throw NotFoundException.getNotFoundInstance();
                        }

                        var5 >>= 1;
                     }

                     if (var3 >= var8) {
                        return;
                     }

                     var4 += 8;
                     ++var3;
                  }
               }

               var11[var5] = 0.0F;
               var3 = var5 + 2;
               var11[var3] = ((float)var10[var5] / (float)var13[var5] + (float)var10[var3] / (float)var13[var3]) / 2.0F;
               var12[var5] = var11[var3];
               var12[var3] = ((float)var10[var3] * 2.0F + 1.5F) / (float)var13[var3];
               ++var5;
            }
         }

         var4 += 8;
         ++var3;
      }
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException {
      Arrays.fill(this.counters, 0);
      this.setCounters(var2);
      int var9 = this.findStartPattern();
      this.decodeRowResult.setLength(0);
      int var8 = var9;

      int var10;
      int var11;
      do {
         var10 = this.toNarrowWidePattern(var8);
         if (var10 == -1) {
            throw NotFoundException.getNotFoundInstance();
         }

         this.decodeRowResult.append((char)var10);
         var11 = var8 + 8;
         if (this.decodeRowResult.length() > 1 && arrayContains(STARTEND_ENCODING, ALPHABET[var10])) {
            break;
         }

         var8 = var11;
      } while(var11 < this.counterLength);

      int[] var16 = this.counters;
      int var12 = var11 - 1;
      int var13 = var16[var12];
      var10 = -8;

      for(var8 = 0; var10 < -1; ++var10) {
         var8 += this.counters[var11 + var10];
      }

      if (var11 < this.counterLength && var13 < var8 / 2) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         this.validatePattern(var9);

         StringBuilder var17;
         for(var8 = 0; var8 < this.decodeRowResult.length(); ++var8) {
            var17 = this.decodeRowResult;
            var17.setCharAt(var8, ALPHABET[var17.charAt(var8)]);
         }

         char var4 = this.decodeRowResult.charAt(0);
         char[] var18 = STARTEND_ENCODING;
         if (!arrayContains(var18, var4)) {
            throw NotFoundException.getNotFoundInstance();
         } else {
            StringBuilder var14 = this.decodeRowResult;
            if (arrayContains(var18, var14.charAt(var14.length() - 1))) {
               if (this.decodeRowResult.length() <= 3) {
                  throw NotFoundException.getNotFoundInstance();
               } else {
                  if (var3 == null || !var3.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                     var17 = this.decodeRowResult;
                     var17.deleteCharAt(var17.length() - 1);
                     this.decodeRowResult.deleteCharAt(0);
                  }

                  var10 = 0;

                  for(var8 = 0; var10 < var9; ++var10) {
                     var8 += this.counters[var10];
                  }

                  float var6;
                  for(var6 = (float)var8; var9 < var12; ++var9) {
                     var8 += this.counters[var9];
                  }

                  float var5 = (float)var8;
                  String var20 = this.decodeRowResult.toString();
                  float var7 = (float)var1;
                  ResultPoint var19 = new ResultPoint(var6, var7);
                  ResultPoint var15 = new ResultPoint(var5, var7);
                  BarcodeFormat var21 = BarcodeFormat.CODABAR;
                  return new Result(var20, (byte[])null, new ResultPoint[]{var19, var15}, var21);
               }
            } else {
               throw NotFoundException.getNotFoundInstance();
            }
         }
      }
   }
}
