package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

public final class WhiteRectangleDetector {
   private static final int CORR = 1;
   private static final int INIT_SIZE = 10;
   private final int downInit;
   private final int height;
   private final BitMatrix image;
   private final int leftInit;
   private final int rightInit;
   private final int upInit;
   private final int width;

   public WhiteRectangleDetector(BitMatrix var1) throws NotFoundException {
      this(var1, 10, var1.getWidth() / 2, var1.getHeight() / 2);
   }

   public WhiteRectangleDetector(BitMatrix var1, int var2, int var3, int var4) throws NotFoundException {
      this.image = var1;
      int var5 = var1.getHeight();
      this.height = var5;
      int var6 = var1.getWidth();
      this.width = var6;
      int var7 = var2 / 2;
      var2 = var3 - var7;
      this.leftInit = var2;
      int var8 = var3 + var7;
      this.rightInit = var8;
      var3 = var4 - var7;
      this.upInit = var3;
      var4 += var7;
      this.downInit = var4;
      if (var3 < 0 || var2 < 0 || var4 >= var5 || var8 >= var6) {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private ResultPoint[] centerEdges(ResultPoint var1, ResultPoint var2, ResultPoint var3, ResultPoint var4) {
      float var9 = var1.getX();
      float var12 = var1.getY();
      float var10 = var2.getX();
      float var11 = var2.getY();
      float var8 = var3.getX();
      float var5 = var3.getY();
      float var6 = var4.getX();
      float var7 = var4.getY();
      return var9 < (float)this.width / 2.0F ? new ResultPoint[]{new ResultPoint(var6 - 1.0F, var7 + 1.0F), new ResultPoint(var10 + 1.0F, var11 + 1.0F), new ResultPoint(var8 - 1.0F, var5 - 1.0F), new ResultPoint(var9 + 1.0F, var12 - 1.0F)} : new ResultPoint[]{new ResultPoint(var6 + 1.0F, var7 + 1.0F), new ResultPoint(var10 + 1.0F, var11 - 1.0F), new ResultPoint(var8 - 1.0F, var5 + 1.0F), new ResultPoint(var9 - 1.0F, var12 - 1.0F)};
   }

   private boolean containsBlackPoint(int var1, int var2, int var3, boolean var4) {
      int var5 = var1;
      if (var4) {
         while(var1 <= var2) {
            if (this.image.get(var1, var3)) {
               return true;
            }

            ++var1;
         }
      } else {
         while(var5 <= var2) {
            if (this.image.get(var3, var5)) {
               return true;
            }

            ++var5;
         }
      }

      return false;
   }

   private ResultPoint getBlackPointOnSegment(float var1, float var2, float var3, float var4) {
      int var7 = MathUtils.round(MathUtils.distance(var1, var2, var3, var4));
      float var5 = (float)var7;
      var3 = (var3 - var1) / var5;
      var5 = (var4 - var2) / var5;

      for(int var6 = 0; var6 < var7; ++var6) {
         var4 = (float)var6;
         int var9 = MathUtils.round(var4 * var3 + var1);
         int var8 = MathUtils.round(var4 * var5 + var2);
         if (this.image.get(var9, var8)) {
            return new ResultPoint((float)var9, (float)var8);
         }
      }

      return null;
   }

   public ResultPoint[] detect() throws NotFoundException {
      int var3 = this.leftInit;
      int var8 = this.rightInit;
      int var1 = this.upInit;
      int var5 = this.downInit;
      boolean var16 = false;
      byte var15 = 1;
      boolean var13 = true;
      boolean var11 = false;
      boolean var12 = false;
      boolean var10 = false;
      boolean var9 = false;

      int var2;
      int var4;
      int var6;
      int var7;
      boolean var14;
      while(true) {
         var7 = var3;
         var2 = var8;
         var6 = var1;
         var4 = var5;
         var14 = var16;
         if (!var13) {
            break;
         }

         boolean var17 = true;
         boolean var24 = false;
         var2 = var8;

         boolean var18;
         while((var17 || !var11) && var2 < this.width) {
            var18 = this.containsBlackPoint(var1, var5, var2, false);
            if (var18) {
               ++var2;
               var11 = true;
               var24 = true;
               var17 = var18;
            } else {
               var17 = var18;
               if (!var11) {
                  ++var2;
                  var17 = var18;
               }
            }
         }

         if (var2 >= this.width) {
            var4 = var5;
         } else {
            var17 = true;
            var4 = var5;

            while((var17 || !var12) && var4 < this.height) {
               var18 = this.containsBlackPoint(var3, var2, var4, true);
               if (var18) {
                  ++var4;
                  var12 = true;
                  var24 = true;
                  var17 = var18;
               } else {
                  var17 = var18;
                  if (!var12) {
                     ++var4;
                     var17 = var18;
                  }
               }
            }

            if (var4 < this.height) {
               var17 = true;
               boolean var23 = var24;
               var6 = var3;

               while((var17 || !var10) && var6 >= 0) {
                  var18 = this.containsBlackPoint(var1, var4, var6, false);
                  if (var18) {
                     --var6;
                     var10 = true;
                     var23 = true;
                     var17 = var18;
                  } else {
                     var17 = var18;
                     if (!var10) {
                        --var6;
                        var17 = var18;
                     }
                  }
               }

               if (var6 < 0) {
                  var3 = var6;
               } else {
                  var17 = true;
                  var14 = var9;
                  var9 = var23;
                  var7 = var1;

                  while((var17 || !var14) && var7 >= 0) {
                     var18 = this.containsBlackPoint(var6, var2, var7, true);
                     if (var18) {
                        --var7;
                        var9 = true;
                        var14 = true;
                        var17 = var18;
                     } else {
                        var17 = var18;
                        if (!var14) {
                           --var7;
                           var17 = var18;
                        }
                     }
                  }

                  var3 = var6;
                  var8 = var2;
                  var1 = var7;
                  var5 = var4;
                  var13 = var9;
                  var9 = var14;
                  if (var7 >= 0) {
                     continue;
                  }

                  var3 = var6;
                  var1 = var7;
               }
            }
         }

         var14 = true;
         var7 = var3;
         var6 = var1;
         break;
      }

      if (var14) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         var3 = var2 - var7;
         ResultPoint var22 = null;
         ResultPoint var19 = null;

         for(var1 = 1; var19 == null && var1 < var3; ++var1) {
            var19 = this.getBlackPointOnSegment((float)var7, (float)(var4 - var1), (float)(var7 + var1), (float)var4);
         }

         if (var19 == null) {
            throw NotFoundException.getNotFoundInstance();
         } else {
            ResultPoint var20 = null;

            for(var1 = 1; var20 == null && var1 < var3; ++var1) {
               var20 = this.getBlackPointOnSegment((float)var7, (float)(var6 + var1), (float)(var7 + var1), (float)var6);
            }

            if (var20 == null) {
               throw NotFoundException.getNotFoundInstance();
            } else {
               ResultPoint var21 = null;

               for(var1 = 1; var21 == null && var1 < var3; ++var1) {
                  var21 = this.getBlackPointOnSegment((float)var2, (float)(var6 + var1), (float)(var2 - var1), (float)var6);
               }

               if (var21 == null) {
                  throw NotFoundException.getNotFoundInstance();
               } else {
                  for(var1 = var15; var22 == null && var1 < var3; ++var1) {
                     var22 = this.getBlackPointOnSegment((float)var2, (float)(var4 - var1), (float)(var2 - var1), (float)var4);
                  }

                  if (var22 != null) {
                     return this.centerEdges(var22, var19, var21, var20);
                  } else {
                     throw NotFoundException.getNotFoundInstance();
                  }
               }
            }
         }
      }
   }
}
