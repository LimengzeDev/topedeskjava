package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

@Deprecated
public final class MonochromeRectangleDetector {
   private static final int MAX_MODULES = 32;
   private final BitMatrix image;

   public MonochromeRectangleDetector(BitMatrix var1) {
      this.image = var1;
   }

   private int[] blackWhiteRange(int var1, int var2, int var3, int var4, boolean var5) {
      int var7 = (var3 + var4) / 2;
      int var6 = var7;

      int var8;
      BitMatrix var10;
      while(var6 >= var3) {
         label91: {
            var10 = this.image;
            if (var5) {
               if (!var10.get(var6, var1)) {
                  break label91;
               }
            } else if (!var10.get(var1, var6)) {
               break label91;
            }

            --var6;
            continue;
         }

         var8 = var6;

         int var9;
         while(true) {
            var9 = var8 - 1;
            if (var9 < var3) {
               break;
            }

            var10 = this.image;
            if (var5) {
               var8 = var9;
               if (var10.get(var9, var1)) {
                  break;
               }
            } else {
               var8 = var9;
               if (var10.get(var1, var9)) {
                  break;
               }
            }
         }

         if (var9 < var3 || var6 - var9 > var2) {
            break;
         }

         var6 = var9;
      }

      var8 = var6 + 1;
      var3 = var7;

      while(var3 < var4) {
         label101: {
            var10 = this.image;
            if (var5) {
               if (var10.get(var3, var1)) {
                  break label101;
               }
            } else if (var10.get(var1, var3)) {
               break label101;
            }

            var7 = var3;

            while(true) {
               var6 = var7 + 1;
               if (var6 >= var4) {
                  break;
               }

               var10 = this.image;
               if (var5) {
                  var7 = var6;
                  if (var10.get(var6, var1)) {
                     break;
                  }
               } else {
                  var7 = var6;
                  if (var10.get(var1, var6)) {
                     break;
                  }
               }
            }

            if (var6 >= var4 || var6 - var3 > var2) {
               break;
            }

            var3 = var6;
            continue;
         }

         ++var3;
      }

      var1 = var3 - 1;
      return var1 > var8 ? new int[]{var8, var1} : null;
   }

   private ResultPoint findCornerFromCenter(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) throws NotFoundException {
      int[] var14 = null;
      int var11 = var1;

      int[] var13;
      for(int var12 = var5; var12 < var8 && var12 >= var7 && var11 < var4 && var11 >= var3; var14 = var13) {
         if (var2 == 0) {
            var13 = this.blackWhiteRange(var12, var9, var3, var4, true);
         } else {
            var13 = this.blackWhiteRange(var11, var9, var7, var8, false);
         }

         if (var13 == null) {
            if (var14 != null) {
               byte var17 = 1;
               byte var16 = 1;
               byte var15;
               if (var2 == 0) {
                  var2 = var12 - var6;
                  if (var14[0] < var1) {
                     if (var14[1] > var1) {
                        var15 = var16;
                        if (var6 > 0) {
                           var15 = 0;
                        }

                        return new ResultPoint((float)var14[var15], (float)var2);
                     }

                     return new ResultPoint((float)var14[0], (float)var2);
                  }

                  return new ResultPoint((float)var14[1], (float)var2);
               }

               var1 = var11 - var2;
               if (var14[0] < var5) {
                  if (var14[1] > var5) {
                     float var10 = (float)var1;
                     var15 = var17;
                     if (var2 < 0) {
                        var15 = 0;
                     }

                     return new ResultPoint(var10, (float)var14[var15]);
                  }

                  return new ResultPoint((float)var1, (float)var14[0]);
               }

               return new ResultPoint((float)var1, (float)var14[1]);
            }

            throw NotFoundException.getNotFoundInstance();
         }

         var12 += var6;
         var11 += var2;
      }

      throw NotFoundException.getNotFoundInstance();
   }

   public ResultPoint[] detect() throws NotFoundException {
      int var5 = this.image.getHeight();
      int var11 = this.image.getWidth();
      int var4 = var5 / 2;
      int var2 = var11 / 2;
      int var6 = Math.max(1, var5 / 256);
      int var8 = Math.max(1, var11 / 256);
      int var3 = -var6;
      int var1 = var2 / 2;
      int var7 = (int)this.findCornerFromCenter(var2, 0, 0, var11, var4, var3, 0, var5, var1).getY() - 1;
      int var10 = -var8;
      int var9 = var4 / 2;
      ResultPoint var14 = this.findCornerFromCenter(var2, var10, 0, var11, var4, 0, var7, var5, var9);
      var10 = (int)var14.getX() - 1;
      ResultPoint var13 = this.findCornerFromCenter(var2, var8, var10, var11, var4, 0, var7, var5, var9);
      var8 = (int)var13.getX() + 1;
      ResultPoint var12 = this.findCornerFromCenter(var2, 0, var10, var8, var4, var6, var7, var5, var1);
      return new ResultPoint[]{this.findCornerFromCenter(var2, 0, var10, var8, var4, var3, var7, (int)var12.getY() + 1, var2 / 4), var14, var13, var12};
   }
}
