package com.google.zxing.oned.rss;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.detector.MathUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class RSS14Reader extends AbstractRSSReader {
   private static final int[][] FINDER_PATTERNS = new int[][]{{3, 8, 2, 1}, {3, 5, 5, 1}, {3, 3, 7, 1}, {3, 1, 9, 1}, {2, 7, 4, 1}, {2, 5, 6, 1}, {2, 3, 8, 1}, {1, 5, 7, 1}, {1, 3, 9, 1}};
   private static final int[] INSIDE_GSUM = new int[]{0, 336, 1036, 1516};
   private static final int[] INSIDE_ODD_TOTAL_SUBSET = new int[]{4, 20, 48, 81};
   private static final int[] INSIDE_ODD_WIDEST = new int[]{2, 4, 6, 8};
   private static final int[] OUTSIDE_EVEN_TOTAL_SUBSET = new int[]{1, 10, 34, 70, 126};
   private static final int[] OUTSIDE_GSUM = new int[]{0, 161, 961, 2015, 2715};
   private static final int[] OUTSIDE_ODD_WIDEST = new int[]{8, 6, 4, 3, 1};
   private final List<Pair> possibleLeftPairs = new ArrayList();
   private final List<Pair> possibleRightPairs = new ArrayList();

   private static void addOrTally(Collection<Pair> var0, Pair var1) {
      if (var1 != null) {
         boolean var3 = false;
         Iterator var4 = var0.iterator();

         boolean var2;
         while(true) {
            var2 = var3;
            if (!var4.hasNext()) {
               break;
            }

            Pair var5 = (Pair)var4.next();
            if (var5.getValue() == var1.getValue()) {
               var5.incrementCount();
               var2 = true;
               break;
            }
         }

         if (!var2) {
            var0.add(var1);
         }

      }
   }

   private void adjustOddEvenCounts(boolean var1, int var2) throws NotFoundException {
      boolean var3;
      boolean var4;
      boolean var5;
      boolean var6;
      boolean var7;
      boolean var8;
      boolean var9;
      boolean var10;
      int var11;
      int var12;
      label140: {
         label139: {
            label138: {
               label137: {
                  var11 = MathUtils.sum(this.getOddCounts());
                  var12 = MathUtils.sum(this.getEvenCounts());
                  var10 = false;
                  var8 = true;
                  var9 = true;
                  if (var1 != 0) {
                     if (var11 > 12) {
                        var4 = false;
                        var3 = true;
                     } else {
                        if (var11 < 4) {
                           var4 = true;
                        } else {
                           var4 = false;
                        }

                        var3 = false;
                     }

                     if (var12 > 12) {
                        var7 = var4;
                        var6 = var3;
                        break label139;
                     }

                     var5 = var4;
                     var6 = var3;
                     if (var12 < 4) {
                        var5 = var4;
                        var6 = var3;
                        break label137;
                     }
                  } else {
                     if (var11 > 11) {
                        var3 = false;
                        var4 = true;
                     } else {
                        if (var11 < 5) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        var4 = false;
                     }

                     if (var12 > 10) {
                        var6 = var4;
                        var7 = var3;
                        break label139;
                     }

                     var5 = var3;
                     var6 = var4;
                     if (var12 < 4) {
                        var6 = var4;
                        var5 = var3;
                        break label137;
                     }
                  }

                  var4 = false;
                  var3 = var5;
                  break label138;
               }

               var4 = true;
               var3 = var5;
            }

            var5 = false;
            break label140;
         }

         var4 = false;
         var5 = true;
         var3 = var7;
      }

      int var13 = var11 + var12 - var2;
      boolean var14;
      if ((var11 & 1) == var1) {
         var14 = true;
      } else {
         var14 = false;
      }

      var7 = var10;
      if ((var12 & 1) == 1) {
         var7 = true;
      }

      if (var13 != -1) {
         label120: {
            label119: {
               if (var13 != 0) {
                  if (var13 != 1) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  if (var14) {
                     if (var7) {
                        throw NotFoundException.getNotFoundInstance();
                     }
                     break label119;
                  }

                  if (!var7) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  var14 = var3;
               } else {
                  if (!var14) {
                     if (var7) {
                        throw NotFoundException.getNotFoundInstance();
                     }

                     var14 = var3;
                     break label120;
                  }

                  if (!var7) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  if (var11 >= var12) {
                     var4 = true;
                     break label119;
                  }

                  var14 = var9;
               }

               var5 = true;
               break label120;
            }

            var14 = var3;
            var6 = true;
         }
      } else if (var14) {
         if (var7) {
            throw NotFoundException.getNotFoundInstance();
         }

         var14 = var8;
      } else {
         if (!var7) {
            throw NotFoundException.getNotFoundInstance();
         }

         var14 = var3;
         var4 = true;
      }

      if (var14) {
         if (var6) {
            throw NotFoundException.getNotFoundInstance();
         }

         increment(this.getOddCounts(), this.getOddRoundingErrors());
      }

      if (var6) {
         decrement(this.getOddCounts(), this.getOddRoundingErrors());
      }

      if (var4) {
         if (var5) {
            throw NotFoundException.getNotFoundInstance();
         }

         increment(this.getEvenCounts(), this.getOddRoundingErrors());
      }

      if (var5) {
         decrement(this.getEvenCounts(), this.getEvenRoundingErrors());
      }

   }

   private static boolean checkChecksum(Pair var0, Pair var1) {
      int var4 = var0.getChecksumPortion();
      int var5 = var1.getChecksumPortion();
      int var3 = var0.getFinderPattern().getValue() * 9 + var1.getFinderPattern().getValue();
      int var2 = var3;
      if (var3 > 72) {
         var2 = var3 - 1;
      }

      var3 = var2;
      if (var2 > 8) {
         var3 = var2 - 1;
      }

      return (var4 + var5 * 16) % 79 == var3;
   }

   private static Result constructResult(Pair var0, Pair var1) {
      String var6 = String.valueOf((long)var0.getValue() * 4537077L + (long)var1.getValue());
      StringBuilder var8 = new StringBuilder(14);

      int var2;
      for(var2 = 13 - var6.length(); var2 > 0; --var2) {
         var8.append('0');
      }

      var8.append(var6);
      int var3 = 0;

      for(var2 = 0; var3 < 13; ++var3) {
         int var5 = var8.charAt(var3) - 48;
         int var4 = var5;
         if ((var3 & 1) == 0) {
            var4 = var5 * 3;
         }

         var2 += var4;
      }

      var3 = 10 - var2 % 10;
      var2 = var3;
      if (var3 == 10) {
         var2 = 0;
      }

      var8.append(var2);
      ResultPoint[] var12 = var0.getFinderPattern().getResultPoints();
      ResultPoint[] var7 = var1.getFinderPattern().getResultPoints();
      String var11 = var8.toString();
      ResultPoint var10 = var12[0];
      ResultPoint var15 = var12[1];
      ResultPoint var13 = var7[0];
      ResultPoint var14 = var7[1];
      BarcodeFormat var9 = BarcodeFormat.RSS_14;
      return new Result(var11, (byte[])null, new ResultPoint[]{var10, var15, var13, var14}, var9);
   }

   private DataCharacter decodeDataCharacter(BitArray var1, FinderPattern var2, boolean var3) throws NotFoundException {
      int[] var11 = this.getDataCharacterCounters();

      int var6;
      for(var6 = 0; var6 < var11.length; ++var6) {
         var11[var6] = 0;
      }

      int var7;
      int var8;
      if (var3) {
         recordPatternInReverse(var1, var2.getStartEnd()[0], var11);
      } else {
         recordPattern(var1, var2.getStartEnd()[1] + 1, var11);
         var7 = var11.length - 1;

         for(var6 = 0; var6 < var7; --var7) {
            var8 = var11[var6];
            var11[var6] = var11[var7];
            var11[var7] = var8;
            ++var6;
         }
      }

      byte var16;
      if (var3) {
         var16 = 16;
      } else {
         var16 = 15;
      }

      float var5 = (float)MathUtils.sum(var11) / (float)var16;
      int[] var14 = this.getOddCounts();
      int[] var12 = this.getEvenCounts();
      float[] var15 = this.getOddRoundingErrors();
      float[] var13 = this.getEvenRoundingErrors();

      int var9;
      for(var8 = 0; var8 < var11.length; ++var8) {
         float var4 = (float)var11[var8] / var5;
         var9 = (int)(0.5F + var4);
         if (var9 <= 0) {
            var6 = 1;
         } else {
            var6 = var9;
            if (var9 > 8) {
               var6 = 8;
            }
         }

         var9 = var8 / 2;
         if ((var8 & 1) == 0) {
            var14[var9] = var6;
            var15[var9] = var4 - (float)var6;
         } else {
            var12[var9] = var6;
            var13[var9] = var4 - (float)var6;
         }
      }

      this.adjustOddEvenCounts(var3, var16);
      var8 = var14.length - 1;
      var7 = 0;

      for(var6 = 0; var8 >= 0; --var8) {
         var7 = var7 * 9 + var14[var8];
         var6 += var14[var8];
      }

      var8 = var12.length - 1;
      int var10 = 0;

      for(var9 = 0; var8 >= 0; --var8) {
         var10 = var10 * 9 + var12[var8];
         var9 += var12[var8];
      }

      var7 += var10 * 3;
      if (var3) {
         if ((var6 & 1) == 0 && var6 <= 12 && var6 >= 4) {
            var8 = (12 - var6) / 2;
            var9 = OUTSIDE_ODD_WIDEST[var8];
            var6 = RSSUtils.getRSSvalue(var14, var9, false);
            var9 = RSSUtils.getRSSvalue(var12, 9 - var9, true);
            return new DataCharacter(var6 * OUTSIDE_EVEN_TOTAL_SUBSET[var8] + var9 + OUTSIDE_GSUM[var8], var7);
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else if ((var9 & 1) == 0 && var9 <= 10 && var9 >= 4) {
         var6 = (10 - var9) / 2;
         var9 = INSIDE_ODD_WIDEST[var6];
         var8 = RSSUtils.getRSSvalue(var14, var9, true);
         return new DataCharacter(RSSUtils.getRSSvalue(var12, 9 - var9, false) * INSIDE_ODD_TOTAL_SUBSET[var6] + var8 + INSIDE_GSUM[var6], var7);
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private Pair decodePair(BitArray var1, boolean var2, int var3, Map<DecodeHintType, ?> var4) {
      FinderPattern var7;
      int[] var8;
      boolean var10001;
      try {
         var8 = this.findFinderPattern(var1, var2);
         var7 = this.parseFoundFinderPattern(var1, var3, var2, var8);
      } catch (NotFoundException var13) {
         var10001 = false;
         return null;
      }

      ResultPointCallback var16;
      if (var4 == null) {
         var16 = null;
      } else {
         try {
            var16 = (ResultPointCallback)var4.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
         } catch (NotFoundException var12) {
            var10001 = false;
            return null;
         }
      }

      if (var16 != null) {
         float var6 = (float)(var8[0] + var8[1]) / 2.0F;
         float var5 = var6;
         if (var2) {
            try {
               var5 = (float)(var1.getSize() - 1) - var6;
            } catch (NotFoundException var11) {
               var10001 = false;
               return null;
            }
         }

         try {
            ResultPoint var18 = new ResultPoint(var5, (float)var3);
            var16.foundPossibleResultPoint(var18);
         } catch (NotFoundException var10) {
            var10001 = false;
            return null;
         }
      }

      try {
         DataCharacter var17 = this.decodeDataCharacter(var1, var7, true);
         DataCharacter var14 = this.decodeDataCharacter(var1, var7, false);
         Pair var15 = new Pair(var17.getValue() * 1597 + var14.getValue(), var17.getChecksumPortion() + var14.getChecksumPortion() * 4, var7);
         return var15;
      } catch (NotFoundException var9) {
         var10001 = false;
         return null;
      }
   }

   private int[] findFinderPattern(BitArray var1, boolean var2) throws NotFoundException {
      int[] var10 = this.getDecodeFinderCounters();
      var10[0] = 0;
      var10[1] = 0;
      var10[2] = 0;
      var10[3] = 0;
      int var7 = var1.getSize();
      int var3 = 0;

      boolean var8;
      boolean var9;
      for(var8 = false; var3 < var7; var8 = var9) {
         var9 = var1.get(var3) ^ true;
         var8 = var9;
         if (var2 == var9) {
            break;
         }

         ++var3;
      }

      int var4 = var3;
      int var6 = 0;
      var2 = var8;

      for(int var5 = var3; var5 < var7; var6 = var3) {
         if (var1.get(var5) != var2) {
            int var10002 = var10[var6]++;
            var3 = var6;
         } else {
            if (var6 == 3) {
               if (isFinderPattern(var10)) {
                  return new int[]{var4, var5};
               }

               var4 += var10[0] + var10[1];
               var10[0] = var10[2];
               var10[1] = var10[3];
               var10[2] = 0;
               var10[3] = 0;
               var3 = var6 - 1;
            } else {
               var3 = var6 + 1;
            }

            var10[var3] = 1;
            var2 ^= true;
         }

         ++var5;
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private FinderPattern parseFoundFinderPattern(BitArray var1, int var2, boolean var3, int[] var4) throws NotFoundException {
      boolean var9 = var1.get(var4[0]);

      int var5;
      for(var5 = var4[0] - 1; var5 >= 0 && var9 != var1.get(var5); --var5) {
      }

      int var7 = var5 + 1;
      var5 = var4[0];
      int[] var10 = this.getDecodeFinderCounters();
      System.arraycopy(var10, 0, var10, 1, var10.length - 1);
      var10[0] = var5 - var7;
      int var8 = parseFinderValue(var10, FINDER_PATTERNS);
      int var6 = var4[1];
      if (var3) {
         var5 = var1.getSize();
         var6 = var1.getSize() - 1 - var6;
         var5 = var5 - 1 - var7;
      } else {
         var5 = var7;
      }

      return new FinderPattern(var8, new int[]{var7, var4[1]}, var5, var6, var2);
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException {
      Pair var4 = this.decodePair(var2, false, var1, var3);
      addOrTally(this.possibleLeftPairs, var4);
      var2.reverse();
      Pair var7 = this.decodePair(var2, true, var1, var3);
      addOrTally(this.possibleRightPairs, var7);
      var2.reverse();
      Iterator var8 = this.possibleLeftPairs.iterator();

      while(true) {
         Pair var5;
         do {
            if (!var8.hasNext()) {
               throw NotFoundException.getNotFoundInstance();
            }

            var5 = (Pair)var8.next();
         } while(var5.getCount() <= 1);

         Iterator var6 = this.possibleRightPairs.iterator();

         while(var6.hasNext()) {
            var4 = (Pair)var6.next();
            if (var4.getCount() > 1 && checkChecksum(var5, var4)) {
               return constructResult(var5, var4);
            }
         }
      }
   }

   public void reset() {
      this.possibleLeftPairs.clear();
      this.possibleRightPairs.clear();
   }
}
