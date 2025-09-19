package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FinderPatternFinder {
   private static final int CENTER_QUORUM = 2;
   protected static final int MAX_MODULES = 97;
   protected static final int MIN_SKIP = 3;
   private static final EstimatedModuleComparator moduleComparator = new EstimatedModuleComparator();
   private final int[] crossCheckStateCount;
   private boolean hasSkipped;
   private final BitMatrix image;
   private final List<FinderPattern> possibleCenters;
   private final ResultPointCallback resultPointCallback;

   public FinderPatternFinder(BitMatrix var1) {
      this(var1, (ResultPointCallback)null);
   }

   public FinderPatternFinder(BitMatrix var1, ResultPointCallback var2) {
      this.image = var1;
      this.possibleCenters = new ArrayList();
      this.crossCheckStateCount = new int[5];
      this.resultPointCallback = var2;
   }

   private static float centerFromEnd(int[] var0, int var1) {
      return (float)(var1 - var0[4] - var0[3]) - (float)var0[2] / 2.0F;
   }

   private boolean crossCheckDiagonal(int var1, int var2) {
      int[] var9 = this.getCrossCheckStateCount();

      int var10002;
      int var3;
      for(var3 = 0; var1 >= var3 && var2 >= var3 && this.image.get(var2 - var3, var1 - var3); ++var3) {
         var10002 = var9[2]++;
      }

      if (var9[2] == 0) {
         return false;
      } else {
         while(var1 >= var3 && var2 >= var3 && !this.image.get(var2 - var3, var1 - var3)) {
            var10002 = var9[1]++;
            ++var3;
         }

         if (var9[1] == 0) {
            return false;
         } else {
            while(var1 >= var3 && var2 >= var3 && this.image.get(var2 - var3, var1 - var3)) {
               var10002 = var9[0]++;
               ++var3;
            }

            if (var9[0] == 0) {
               return false;
            } else {
               int var5 = this.image.getHeight();
               int var6 = this.image.getWidth();
               int var4 = 1;

               int var7;
               while(true) {
                  var7 = var1 + var4;
                  var3 = var4;
                  if (var7 >= var5) {
                     break;
                  }

                  int var8 = var2 + var4;
                  var3 = var4;
                  if (var8 >= var6) {
                     break;
                  }

                  var3 = var4;
                  if (!this.image.get(var8, var7)) {
                     break;
                  }

                  var10002 = var9[2]++;
                  ++var4;
               }

               while(true) {
                  var4 = var1 + var3;
                  if (var4 >= var5) {
                     break;
                  }

                  var7 = var2 + var3;
                  if (var7 >= var6 || this.image.get(var7, var4)) {
                     break;
                  }

                  var10002 = var9[3]++;
                  ++var3;
               }

               if (var9[3] == 0) {
                  return false;
               } else {
                  while(true) {
                     var4 = var1 + var3;
                     if (var4 >= var5) {
                        break;
                     }

                     var7 = var2 + var3;
                     if (var7 >= var6 || !this.image.get(var7, var4)) {
                        break;
                     }

                     var10002 = var9[4]++;
                     ++var3;
                  }

                  return var9[4] == 0 ? false : foundPatternDiagonal(var9);
               }
            }
         }
      }
   }

   private float crossCheckHorizontal(int var1, int var2, int var3, int var4) {
      BitMatrix var9 = this.image;
      int var7 = var9.getWidth();
      int[] var8 = this.getCrossCheckStateCount();

      int var10002;
      int var6;
      for(var6 = var1; var6 >= 0 && var9.get(var6, var2); --var6) {
         var10002 = var8[2]++;
      }

      int var5 = var6;
      if (var6 < 0) {
         return Float.NaN;
      } else {
         while(var5 >= 0 && !var9.get(var5, var2) && var8[1] <= var3) {
            var10002 = var8[1]++;
            --var5;
         }

         if (var5 >= 0 && var8[1] <= var3) {
            while(var5 >= 0 && var9.get(var5, var2) && var8[0] <= var3) {
               var10002 = var8[0]++;
               --var5;
            }

            if (var8[0] > var3) {
               return Float.NaN;
            }

            for(var5 = var1 + 1; var5 < var7 && var9.get(var5, var2); ++var5) {
               var10002 = var8[2]++;
            }

            var1 = var5;
            if (var5 == var7) {
               return Float.NaN;
            }

            while(var1 < var7 && !var9.get(var1, var2) && var8[3] < var3) {
               var10002 = var8[3]++;
               ++var1;
            }

            if (var1 != var7 && var8[3] < var3) {
               while(var1 < var7 && var9.get(var1, var2) && var8[4] < var3) {
                  var10002 = var8[4]++;
                  ++var1;
               }

               if (var8[4] >= var3) {
                  return Float.NaN;
               }

               if (Math.abs(var8[0] + var8[1] + var8[2] + var8[3] + var8[4] - var4) * 5 >= var4) {
                  return Float.NaN;
               }

               if (foundPatternCross(var8)) {
                  return centerFromEnd(var8, var1);
               }
            }
         }

         return Float.NaN;
      }
   }

   private float crossCheckVertical(int var1, int var2, int var3, int var4) {
      BitMatrix var8 = this.image;
      int var7 = var8.getHeight();
      int[] var9 = this.getCrossCheckStateCount();

      int var10002;
      int var5;
      for(var5 = var1; var5 >= 0 && var8.get(var2, var5); --var5) {
         var10002 = var9[2]++;
      }

      int var6 = var5;
      if (var5 < 0) {
         return Float.NaN;
      } else {
         while(var6 >= 0 && !var8.get(var2, var6) && var9[1] <= var3) {
            var10002 = var9[1]++;
            --var6;
         }

         if (var6 >= 0 && var9[1] <= var3) {
            while(var6 >= 0 && var8.get(var2, var6) && var9[0] <= var3) {
               var10002 = var9[0]++;
               --var6;
            }

            if (var9[0] > var3) {
               return Float.NaN;
            }

            ++var1;

            while(var1 < var7 && var8.get(var2, var1)) {
               var10002 = var9[2]++;
               ++var1;
            }

            var5 = var1;
            if (var1 == var7) {
               return Float.NaN;
            }

            while(var5 < var7 && !var8.get(var2, var5) && var9[3] < var3) {
               var10002 = var9[3]++;
               ++var5;
            }

            if (var5 != var7 && var9[3] < var3) {
               while(var5 < var7 && var8.get(var2, var5) && var9[4] < var3) {
                  var10002 = var9[4]++;
                  ++var5;
               }

               if (var9[4] >= var3) {
                  return Float.NaN;
               }

               if (Math.abs(var9[0] + var9[1] + var9[2] + var9[3] + var9[4] - var4) * 5 >= var4 * 2) {
                  return Float.NaN;
               }

               if (foundPatternCross(var9)) {
                  return centerFromEnd(var9, var5);
               }
            }
         }

         return Float.NaN;
      }
   }

   private int findRowSkip() {
      if (this.possibleCenters.size() <= 1) {
         return 0;
      } else {
         FinderPattern var1 = null;
         Iterator var3 = this.possibleCenters.iterator();

         while(var3.hasNext()) {
            FinderPattern var2 = (FinderPattern)var3.next();
            if (var2.getCount() >= 2) {
               if (var1 != null) {
                  this.hasSkipped = true;
                  return (int)(Math.abs(var1.getX() - var2.getX()) - Math.abs(var1.getY() - var2.getY())) / 2;
               }

               var1 = var2;
            }
         }

         return 0;
      }
   }

   protected static boolean foundPatternCross(int[] var0) {
      int var3 = 0;

      int var4;
      for(var4 = 0; var3 < 5; ++var3) {
         int var5 = var0[var3];
         if (var5 == 0) {
            return false;
         }

         var4 += var5;
      }

      if (var4 < 7) {
         return false;
      } else {
         float var1 = (float)var4 / 7.0F;
         float var2 = var1 / 2.0F;
         if (Math.abs(var1 - (float)var0[0]) < var2 && Math.abs(var1 - (float)var0[1]) < var2 && Math.abs(var1 * 3.0F - (float)var0[2]) < 3.0F * var2 && Math.abs(var1 - (float)var0[3]) < var2 && Math.abs(var1 - (float)var0[4]) < var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   protected static boolean foundPatternDiagonal(int[] var0) {
      int var3 = 0;

      int var4;
      for(var4 = 0; var3 < 5; ++var3) {
         int var5 = var0[var3];
         if (var5 == 0) {
            return false;
         }

         var4 += var5;
      }

      if (var4 < 7) {
         return false;
      } else {
         float var1 = (float)var4 / 7.0F;
         float var2 = var1 / 1.333F;
         if (Math.abs(var1 - (float)var0[0]) < var2 && Math.abs(var1 - (float)var0[1]) < var2 && Math.abs(var1 * 3.0F - (float)var0[2]) < 3.0F * var2 && Math.abs(var1 - (float)var0[3]) < var2 && Math.abs(var1 - (float)var0[4]) < var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   private int[] getCrossCheckStateCount() {
      this.clearCounts(this.crossCheckStateCount);
      return this.crossCheckStateCount;
   }

   private boolean haveMultiplyConfirmedCenters() {
      int var5 = this.possibleCenters.size();
      Iterator var7 = this.possibleCenters.iterator();
      float var2 = 0.0F;
      int var4 = 0;
      float var1 = 0.0F;

      while(var7.hasNext()) {
         FinderPattern var6 = (FinderPattern)var7.next();
         if (var6.getCount() >= 2) {
            ++var4;
            var1 += var6.getEstimatedModuleSize();
         }
      }

      if (var4 < 3) {
         return false;
      } else {
         float var3 = var1 / (float)var5;

         for(Iterator var8 = this.possibleCenters.iterator(); var8.hasNext(); var2 += Math.abs(((FinderPattern)var8.next()).getEstimatedModuleSize() - var3)) {
         }

         return var2 <= var1 * 0.05F;
      }
   }

   private FinderPattern[] selectBestPatterns() throws NotFoundException {
      if (this.possibleCenters.size() < 3) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         this.possibleCenters.sort(moduleComparator);
         double[] var18 = new double[3];
         FinderPattern[] var16 = new FinderPattern[3];
         int var11 = 0;
         double var1 = Double.MAX_VALUE;

         while(var11 < this.possibleCenters.size() - 2) {
            FinderPattern var15 = (FinderPattern)this.possibleCenters.get(var11);
            float var9 = var15.getEstimatedModuleSize();
            int var10 = var11 + 1;
            int var12 = var10;
            double var3 = var1;

            while(true) {
               var11 = var10;
               var1 = var3;
               if (var12 >= this.possibleCenters.size() - 1) {
                  break;
               }

               FinderPattern var17 = (FinderPattern)this.possibleCenters.get(var12);
               double var7 = squaredDistance(var15, var17);
               var11 = var12 + 1;
               int var13 = var11;
               var1 = var3;

               while(true) {
                  var3 = var1;
                  var12 = var11;
                  if (var13 >= this.possibleCenters.size()) {
                     break;
                  }

                  FinderPattern var14 = (FinderPattern)this.possibleCenters.get(var13);
                  var3 = var1;
                  if (!(var14.getEstimatedModuleSize() > 1.4F * var9)) {
                     var18[0] = var7;
                     var18[1] = squaredDistance(var17, var14);
                     var18[2] = squaredDistance(var15, var14);
                     Arrays.sort(var18);
                     double var5 = Math.abs(var18[2] - var18[1] * 2.0) + Math.abs(var18[2] - var18[0] * 2.0);
                     var3 = var1;
                     if (var5 < var1) {
                        var16[0] = var15;
                        var16[1] = var17;
                        var16[2] = var14;
                        var3 = var5;
                     }
                  }

                  ++var13;
                  var1 = var3;
               }
            }
         }

         if (var1 != Double.MAX_VALUE) {
            return var16;
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      }
   }

   private static double squaredDistance(FinderPattern var0, FinderPattern var1) {
      double var2 = (double)(var0.getX() - var1.getX());
      double var4 = (double)(var0.getY() - var1.getY());
      return var2 * var2 + var4 * var4;
   }

   protected final void clearCounts(int[] var1) {
      for(int var2 = 0; var2 < var1.length; ++var2) {
         var1[var2] = 0;
      }

   }

   final FinderPatternInfo find(Map<DecodeHintType, ?> var1) throws NotFoundException {
      boolean var2;
      if (var1 != null && var1.containsKey(DecodeHintType.TRY_HARDER)) {
         var2 = true;
      } else {
         var2 = false;
      }

      int var7 = this.image.getHeight();
      int var8 = this.image.getWidth();
      int var5 = var7 * 3 / 388;
      if (var5 < 3 || var2) {
         var5 = 3;
      }

      int[] var11 = new int[5];
      int var4 = var5 - 1;

      boolean var10;
      for(boolean var9 = false; var4 < var7 && !var9; var9 = var10) {
         this.clearCounts(var11);
         int var3 = 0;

         int var13;
         for(var13 = 0; var3 < var8; ++var3) {
            int var6;
            int var10002;
            if (this.image.get(var3, var4)) {
               var6 = var13;
               if ((var13 & 1) == 1) {
                  var6 = var13 + 1;
               }

               var10002 = var11[var6]++;
               var13 = var6;
            } else if ((var13 & 1) == 0) {
               if (var13 == 4) {
                  if (foundPatternCross(var11)) {
                     if (this.handlePossibleCenter(var11, var4, var3)) {
                        if (this.hasSkipped) {
                           var10 = this.haveMultiplyConfirmedCenters();
                           var13 = var4;
                        } else {
                           var5 = this.findRowSkip();
                           var13 = var4;
                           var10 = var9;
                           if (var5 > var11[2]) {
                              var13 = var4 + (var5 - var11[2] - 2);
                              var3 = var8 - 1;
                              var10 = var9;
                           }
                        }

                        this.clearCounts(var11);
                        var5 = 2;
                        var6 = 0;
                        var4 = var13;
                        var9 = var10;
                        var13 = var6;
                        continue;
                     }

                     this.shiftCounts2(var11);
                  } else {
                     this.shiftCounts2(var11);
                  }

                  var13 = 3;
               } else {
                  ++var13;
                  var10002 = var11[var13]++;
               }
            } else {
               var10002 = var11[var13]++;
            }
         }

         var13 = var5;
         var10 = var9;
         if (foundPatternCross(var11)) {
            var13 = var5;
            var10 = var9;
            if (this.handlePossibleCenter(var11, var4, var8)) {
               var3 = var11[0];
               var13 = var3;
               var10 = var9;
               if (this.hasSkipped) {
                  var10 = this.haveMultiplyConfirmedCenters();
                  var13 = var3;
               }
            }
         }

         var4 += var13;
         var5 = var13;
      }

      FinderPattern[] var12 = this.selectBestPatterns();
      ResultPoint.orderBestPatterns(var12);
      return new FinderPatternInfo(var12);
   }

   protected final BitMatrix getImage() {
      return this.image;
   }

   protected final List<FinderPattern> getPossibleCenters() {
      return this.possibleCenters;
   }

   protected final boolean handlePossibleCenter(int[] var1, int var2, int var3) {
      boolean var7 = false;
      int var8 = var1[0] + var1[1] + var1[2] + var1[3] + var1[4];
      var3 = (int)centerFromEnd(var1, var3);
      float var4 = this.crossCheckVertical(var2, var3, var1[2], var8);
      if (!Float.isNaN(var4)) {
         var2 = (int)var4;
         float var6 = this.crossCheckHorizontal(var3, var2, var1[2], var8);
         if (!Float.isNaN(var6) && this.crossCheckDiagonal(var2, (int)var6)) {
            float var5 = (float)var8 / 7.0F;
            var2 = 0;

            FinderPattern var10;
            boolean var11;
            while(true) {
               var11 = var7;
               if (var2 >= this.possibleCenters.size()) {
                  break;
               }

               var10 = (FinderPattern)this.possibleCenters.get(var2);
               if (var10.aboutEquals(var5, var4, var6)) {
                  this.possibleCenters.set(var2, var10.combineEstimate(var4, var6, var5));
                  var11 = true;
                  break;
               }

               ++var2;
            }

            if (!var11) {
               var10 = new FinderPattern(var6, var4, var5);
               this.possibleCenters.add(var10);
               ResultPointCallback var9 = this.resultPointCallback;
               if (var9 != null) {
                  var9.foundPossibleResultPoint(var10);
               }
            }

            return true;
         }
      }

      return false;
   }

   @Deprecated
   protected final boolean handlePossibleCenter(int[] var1, int var2, int var3, boolean var4) {
      return this.handlePossibleCenter(var1, var2, var3);
   }

   protected final void shiftCounts2(int[] var1) {
      var1[0] = var1[2];
      var1[1] = var1[3];
      var1[2] = var1[4];
      var1[3] = 1;
      var1[4] = 0;
   }

   private static final class EstimatedModuleComparator implements Serializable, Comparator<FinderPattern> {
      private EstimatedModuleComparator() {
      }

      // $FF: synthetic method
      EstimatedModuleComparator(Object var1) {
         this();
      }

      public int compare(FinderPattern var1, FinderPattern var2) {
         return Float.compare(var1.getEstimatedModuleSize(), var2.getEstimatedModuleSize());
      }
   }
}
