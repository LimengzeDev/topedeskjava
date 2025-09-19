package com.google.zxing.oned;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public abstract class OneDReader implements Reader {
   private Result doDecode(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException {
      int var8 = var1.getWidth();
      int var9 = var1.getHeight();
      BitArray var14 = new BitArray(var8);
      boolean var5;
      if (var2 != null && ((Map)var2).containsKey(DecodeHintType.TRY_HARDER)) {
         var5 = true;
      } else {
         var5 = false;
      }

      int var6;
      if (var5) {
         var6 = 8;
      } else {
         var6 = 5;
      }

      int var11 = Math.max(1, var9 >> var6);
      int var7;
      if (var5) {
         var7 = var9;
      } else {
         var7 = 15;
      }

      int var12 = var9 / 2;
      var6 = 0;
      int var26 = var8;

      while(true) {
         if (var6 < var7) {
            int var10 = var6 + 1;
            var8 = var10 / 2;
            boolean var27;
            if ((var6 & 1) == 0) {
               var27 = true;
            } else {
               var27 = false;
            }

            if (var27) {
               var6 = var8;
            } else {
               var6 = -var8;
            }

            int var13 = var6 * var11 + var12;
            if (var13 >= 0 && var13 < var9) {
               Object var15;
               label129: {
                  BitArray var16;
                  try {
                     var16 = var1.getBlackRow(var13, var14);
                  } catch (NotFoundException var18) {
                     var15 = var2;
                     break label129;
                  }

                  var8 = 0;
                  var6 = var26;

                  while(true) {
                     var15 = var2;
                     var26 = var6;
                     var14 = var16;
                     if (var8 >= 2) {
                        break;
                     }

                     Object var28 = var2;
                     if (var8 == 1) {
                        var16.reverse();
                        var28 = var2;
                        if (var2 != null) {
                           var28 = var2;
                           if (((Map)var2).containsKey(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) {
                              var28 = new EnumMap(DecodeHintType.class);
                              ((Map)var28).putAll((Map)var2);
                              ((Map)var28).remove(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                           }
                        }
                     }

                     label136: {
                        boolean var10001;
                        Result var25;
                        try {
                           var25 = this.decodeRow(var13, var16, (Map)var28);
                        } catch (ReaderException var24) {
                           var10001 = false;
                           break label136;
                        }

                        if (var8 != 1) {
                           return var25;
                        }

                        ResultPoint[] var29;
                        try {
                           var25.putMetadata(ResultMetadataType.ORIENTATION, 180);
                           var29 = var25.getResultPoints();
                        } catch (ReaderException var23) {
                           var10001 = false;
                           break label136;
                        }

                        if (var29 == null) {
                           return var25;
                        }

                        ResultPoint var17;
                        try {
                           var17 = new ResultPoint;
                        } catch (ReaderException var22) {
                           var10001 = false;
                           break label136;
                        }

                        float var4 = (float)var6;

                        float var3;
                        try {
                           var3 = var29[0].getX();
                        } catch (ReaderException var21) {
                           break label136;
                        }

                        try {
                           var17.<init>(var4 - var3 - 1.0F, var29[0].getY());
                        } catch (ReaderException var20) {
                           break label136;
                        }

                        var29[0] = var17;

                        try {
                           var29[1] = new ResultPoint(var4 - var29[1].getX() - 1.0F, var29[1].getY());
                           return var25;
                        } catch (ReaderException var19) {
                        }
                     }

                     ++var8;
                     var2 = var28;
                  }
               }

               var6 = var10;
               var2 = var15;
               continue;
            }
         }

         throw NotFoundException.getNotFoundInstance();
      }
   }

   protected static float patternMatchVariance(int[] var0, int[] var1, float var2) {
      int var12 = var0.length;
      byte var11 = 0;
      int var10 = 0;
      int var9 = 0;

      int var8;
      for(var8 = 0; var10 < var12; ++var10) {
         var9 += var0[var10];
         var8 += var1[var10];
      }

      if (var9 < var8) {
         return Float.POSITIVE_INFINITY;
      } else {
         float var5 = (float)var9;
         float var6 = var5 / (float)var8;
         float var3 = 0.0F;

         for(var8 = var11; var8 < var12; ++var8) {
            var9 = var0[var8];
            float var4 = (float)var1[var8] * var6;
            float var7 = (float)var9;
            if (var7 > var4) {
               var4 = var7 - var4;
            } else {
               var4 -= var7;
            }

            if (var4 > var2 * var6) {
               return Float.POSITIVE_INFINITY;
            }

            var3 += var4;
         }

         return var3 / var5;
      }
   }

   protected static void recordPattern(BitArray var0, int var1, int[] var2) throws NotFoundException {
      int var6 = var2.length;
      int var4 = 0;
      Arrays.fill(var2, 0, var6, 0);
      int var5 = var0.getSize();
      if (var1 >= var5) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         boolean var7 = var0.get(var1) ^ true;
         int var3 = var1;
         var1 = var4;

         while(true) {
            var4 = var1;
            if (var3 >= var5) {
               break;
            }

            if (var0.get(var3) != var7) {
               int var10002 = var2[var1]++;
            } else {
               ++var1;
               var4 = var1;
               if (var1 == var6) {
                  break;
               }

               var2[var1] = 1;
               var7 ^= true;
            }

            ++var3;
         }

         if (var4 != var6 && (var4 != var6 - 1 || var3 != var5)) {
            throw NotFoundException.getNotFoundInstance();
         }
      }
   }

   protected static void recordPatternInReverse(BitArray var0, int var1, int[] var2) throws NotFoundException {
      int var3 = var2.length;
      boolean var5 = var0.get(var1);

      while(var1 > 0 && var3 >= 0) {
         int var4 = var1 - 1;
         var1 = var4;
         if (var0.get(var4) != var5) {
            --var3;
            var5 ^= true;
            var1 = var4;
         }
      }

      if (var3 < 0) {
         recordPattern(var0, var1 + 1, var2);
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   public Result decode(BinaryBitmap var1) throws NotFoundException, FormatException {
      return this.decode(var1, (Map)null);
   }

   public Result decode(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException, FormatException {
      try {
         Result var11 = this.doDecode(var1, var2);
         return var11;
      } catch (NotFoundException var7) {
         byte var4 = 0;
         boolean var3;
         if (var2 != null && var2.containsKey(DecodeHintType.TRY_HARDER)) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 && var1.isRotateSupported()) {
            var1 = var1.rotateCounterClockwise();
            Result var8 = this.doDecode(var1, var2);
            Map var6 = var8.getResultMetadata();
            int var5 = 270;
            int var9 = var5;
            if (var6 != null) {
               var9 = var5;
               if (var6.containsKey(ResultMetadataType.ORIENTATION)) {
                  var9 = ((Integer)var6.get(ResultMetadataType.ORIENTATION) + 270) % 360;
               }
            }

            var8.putMetadata(ResultMetadataType.ORIENTATION, var9);
            ResultPoint[] var10 = var8.getResultPoints();
            if (var10 != null) {
               var5 = var1.getHeight();

               for(var9 = var4; var9 < var10.length; ++var9) {
                  var10[var9] = new ResultPoint((float)var5 - var10[var9].getY() - 1.0F, var10[var9].getX());
               }
            }

            return var8;
         } else {
            throw var7;
         }
      }
   }

   public abstract Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, ChecksumException, FormatException;

   public void reset() {
   }
}
