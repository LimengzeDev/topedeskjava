package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.detector.FinderPattern;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.google.zxing.qrcode.detector.FinderPatternInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

final class MultiFinderPatternFinder extends FinderPatternFinder {
   private static final float DIFF_MODSIZE_CUTOFF = 0.5F;
   private static final float DIFF_MODSIZE_CUTOFF_PERCENT = 0.05F;
   private static final FinderPattern[][] EMPTY_FP_2D_ARRAY = new FinderPattern[0][];
   private static final FinderPattern[] EMPTY_FP_ARRAY = new FinderPattern[0];
   private static final FinderPatternInfo[] EMPTY_RESULT_ARRAY = new FinderPatternInfo[0];
   private static final float MAX_MODULE_COUNT_PER_EDGE = 180.0F;
   private static final float MIN_MODULE_COUNT_PER_EDGE = 9.0F;

   MultiFinderPatternFinder(BitMatrix var1, ResultPointCallback var2) {
      super(var1, var2);
   }

   private FinderPattern[][] selectMultipleBestPatterns() throws NotFoundException {
      List var16 = this.getPossibleCenters();
      int var12 = var16.size();
      if (var12 < 3) {
         throw NotFoundException.getNotFoundInstance();
      } else if (var12 == 3) {
         return new FinderPattern[][]{(FinderPattern[])var16.toArray(EMPTY_FP_ARRAY)};
      } else {
         Collections.sort(var16, new ModuleSizeComparator());
         ArrayList var13 = new ArrayList();

         for(int var9 = 0; var9 < var12 - 2; ++var9) {
            FinderPattern var17 = (FinderPattern)var16.get(var9);
            if (var17 != null) {
               for(int var10 = var9 + 1; var10 < var12 - 1; ++var10) {
                  FinderPattern var15 = (FinderPattern)var16.get(var10);
                  if (var15 != null) {
                     float var5 = (var17.getEstimatedModuleSize() - var15.getEstimatedModuleSize()) / Math.min(var17.getEstimatedModuleSize(), var15.getEstimatedModuleSize());
                     if (Math.abs(var17.getEstimatedModuleSize() - var15.getEstimatedModuleSize()) > 0.5F && var5 >= 0.05F) {
                        break;
                     }

                     for(int var11 = var10 + 1; var11 < var12; ++var11) {
                        FinderPattern var18 = (FinderPattern)var16.get(var11);
                        if (var18 != null) {
                           var5 = (var15.getEstimatedModuleSize() - var18.getEstimatedModuleSize()) / Math.min(var15.getEstimatedModuleSize(), var18.getEstimatedModuleSize());
                           if (Math.abs(var15.getEstimatedModuleSize() - var18.getEstimatedModuleSize()) > 0.5F && var5 >= 0.05F) {
                              break;
                           }

                           FinderPattern[] var14 = new FinderPattern[]{var17, var15, var18};
                           ResultPoint.orderBestPatterns(var14);
                           FinderPatternInfo var19 = new FinderPatternInfo(var14);
                           float var7 = ResultPoint.distance(var19.getTopLeft(), var19.getBottomLeft());
                           var5 = ResultPoint.distance(var19.getTopRight(), var19.getBottomLeft());
                           float var8 = ResultPoint.distance(var19.getTopLeft(), var19.getTopRight());
                           float var6 = (var7 + var8) / (var17.getEstimatedModuleSize() * 2.0F);
                           if (!(var6 > 180.0F) && !(var6 < 9.0F) && !(Math.abs((var7 - var8) / Math.min(var7, var8)) >= 0.1F)) {
                              double var3 = (double)var7;
                              double var1 = (double)var8;
                              var6 = (float)Math.sqrt(var3 * var3 + var1 * var1);
                              if (!(Math.abs((var5 - var6) / Math.min(var5, var6)) >= 0.1F)) {
                                 var13.add(var14);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (!var13.isEmpty()) {
            return (FinderPattern[][])var13.toArray(EMPTY_FP_2D_ARRAY);
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      }
   }

   public FinderPatternInfo[] findMulti(Map<DecodeHintType, ?> var1) throws NotFoundException {
      byte var7 = 0;
      boolean var2;
      if (var1 != null && var1.containsKey(DecodeHintType.TRY_HARDER)) {
         var2 = true;
      } else {
         var2 = false;
      }

      BitMatrix var12 = this.getImage();
      int var9 = var12.getHeight();
      int var8 = var12.getWidth();
      int var4 = var9 * 3 / 388;
      if (var4 < 3 || var2) {
         var4 = 3;
      }

      int[] var10 = new int[5];

      int var3;
      int var14;
      for(int var5 = var4 - 1; var5 < var9; var5 += var4) {
         this.clearCounts(var10);
         int var6 = 0;

         for(var14 = 0; var6 < var8; ++var6) {
            int var10002;
            if (var12.get(var6, var5)) {
               var3 = var14;
               if ((var14 & 1) == 1) {
                  var3 = var14 + 1;
               }

               var10002 = var10[var3]++;
               var14 = var3;
            } else if ((var14 & 1) == 0) {
               if (var14 == 4) {
                  if (foundPatternCross(var10) && this.handlePossibleCenter(var10, var5, var6)) {
                     this.clearCounts(var10);
                     var14 = 0;
                  } else {
                     this.shiftCounts2(var10);
                     var14 = 3;
                  }
               } else {
                  ++var14;
                  var10002 = var10[var14]++;
               }
            } else {
               var10002 = var10[var14]++;
            }
         }

         if (foundPatternCross(var10)) {
            this.handlePossibleCenter(var10, var5, var8);
         }
      }

      FinderPattern[][] var15 = this.selectMultipleBestPatterns();
      ArrayList var11 = new ArrayList();
      var3 = var15.length;

      for(var14 = var7; var14 < var3; ++var14) {
         FinderPattern[] var13 = var15[var14];
         ResultPoint.orderBestPatterns(var13);
         var11.add(new FinderPatternInfo(var13));
      }

      if (var11.isEmpty()) {
         return EMPTY_RESULT_ARRAY;
      } else {
         return (FinderPatternInfo[])var11.toArray(EMPTY_RESULT_ARRAY);
      }
   }

   private static final class ModuleSizeComparator implements Serializable, Comparator<FinderPattern> {
      private ModuleSizeComparator() {
      }

      // $FF: synthetic method
      ModuleSizeComparator(Object var1) {
         this();
      }

      public int compare(FinderPattern var1, FinderPattern var2) {
         double var3 = (double)(var2.getEstimatedModuleSize() - var1.getEstimatedModuleSize());
         if (var3 < 0.0) {
            return -1;
         } else {
            return var3 > 0.0 ? 1 : 0;
         }
      }
   }
}
