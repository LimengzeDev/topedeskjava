package com.google.zxing.oned.rss.expanded;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.oned.rss.AbstractRSSReader;
import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import com.google.zxing.oned.rss.RSSUtils;
import com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class RSSExpandedReader extends AbstractRSSReader {
   private static final int[] EVEN_TOTAL_SUBSET = new int[]{4, 20, 52, 104, 204};
   private static final int[][] FINDER_PATTERNS;
   private static final int[][] FINDER_PATTERN_SEQUENCES;
   private static final int FINDER_PAT_A = 0;
   private static final int FINDER_PAT_B = 1;
   private static final int FINDER_PAT_C = 2;
   private static final int FINDER_PAT_D = 3;
   private static final int FINDER_PAT_E = 4;
   private static final int FINDER_PAT_F = 5;
   private static final int[] GSUM = new int[]{0, 348, 1388, 2948, 3988};
   private static final int MAX_PAIRS = 11;
   private static final int[] SYMBOL_WIDEST = new int[]{7, 5, 4, 3, 1};
   private static final int[][] WEIGHTS;
   private final List<ExpandedPair> pairs = new ArrayList(11);
   private final List<ExpandedRow> rows = new ArrayList();
   private final int[] startEnd = new int[2];
   private boolean startFromEven;

   static {
      int[] var0 = new int[]{3, 6, 4, 1};
      FINDER_PATTERNS = new int[][]{{1, 8, 4, 1}, var0, {3, 4, 6, 1}, {3, 2, 8, 1}, {2, 6, 5, 1}, {2, 2, 9, 1}};
      int[] var4 = new int[]{1, 3, 9, 27, 81, 32, 96, 77};
      int[] var7 = new int[]{20, 60, 180, 118, 143, 7, 21, 63};
      int[] var5 = new int[]{193, 157, 49, 147, 19, 57, 171, 91};
      int[] var2 = new int[]{113, 128, 173, 97, 80, 29, 87, 50};
      int[] var9 = new int[]{150, 28, 84, 41, 123, 158, 52, 156};
      var0 = new int[]{46, 138, 203, 187, 139, 206, 196, 166};
      int[] var8 = new int[]{16, 48, 144, 10, 30, 90, 59, 177};
      int[] var1 = new int[]{109, 116, 137, 200, 178, 112, 125, 164};
      int[] var10 = new int[]{134, 191, 151, 31, 93, 68, 204, 190};
      int[] var3 = new int[]{6, 18, 54, 162, 64, 192, 154, 40};
      int[] var6 = new int[]{103, 98, 83, 38, 114, 131, 182, 124};
      WEIGHTS = new int[][]{var4, var7, {189, 145, 13, 39, 117, 140, 209, 205}, var5, {62, 186, 136, 197, 169, 85, 44, 132}, {185, 133, 188, 142, 4, 12, 36, 108}, var2, var9, var0, {76, 17, 51, 153, 37, 111, 122, 155}, {43, 129, 176, 106, 107, 110, 119, 146}, var8, var1, {70, 210, 208, 202, 184, 130, 179, 115}, var10, {148, 22, 66, 198, 172, 94, 71, 2}, var3, {120, 149, 25, 75, 14, 42, 126, 167}, {79, 26, 78, 23, 69, 207, 199, 175}, var6, {161, 61, 183, 127, 170, 88, 53, 159}, {55, 165, 73, 8, 24, 72, 5, 15}, {45, 135, 194, 160, 58, 174, 100, 89}};
      var3 = new int[]{0, 0};
      var2 = new int[]{0, 4, 1, 3, 2};
      var0 = new int[]{0, 4, 1, 3, 3, 5};
      var1 = new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4};
      var4 = new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5};
      FINDER_PATTERN_SEQUENCES = new int[][]{var3, {0, 1, 1}, {0, 2, 1, 3}, var2, var0, {0, 4, 1, 3, 4, 5, 5}, {0, 0, 1, 1, 2, 2, 3, 3}, var1, {0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, var4};
   }

   private void adjustOddEvenCounts(int var1) throws NotFoundException {
      int var10 = MathUtils.sum(this.getOddCounts());
      int var9 = MathUtils.sum(this.getEvenCounts());
      boolean var6 = false;
      boolean var7 = true;
      boolean var8 = true;
      boolean var2;
      boolean var4;
      if (var10 > 13) {
         var2 = false;
         var4 = true;
      } else {
         if (var10 < 4) {
            var2 = true;
         } else {
            var2 = false;
         }

         var4 = false;
      }

      boolean var3;
      boolean var5;
      if (var9 > 13) {
         var3 = false;
         var5 = true;
      } else {
         if (var9 < 4) {
            var3 = true;
         } else {
            var3 = false;
         }

         var5 = false;
      }

      int var11 = var10 + var9 - var1;
      boolean var12;
      if ((var10 & 1) == 1) {
         var12 = true;
      } else {
         var12 = false;
      }

      if ((var9 & 1) == 0) {
         var6 = true;
      }

      if (var11 != -1) {
         label109: {
            label108: {
               if (var11 != 0) {
                  if (var11 != 1) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  if (var12) {
                     if (var6) {
                        throw NotFoundException.getNotFoundInstance();
                     }
                     break label108;
                  }

                  if (!var6) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  var12 = var2;
               } else {
                  if (!var12) {
                     if (var6) {
                        throw NotFoundException.getNotFoundInstance();
                     }

                     var12 = var2;
                     break label109;
                  }

                  if (!var6) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  if (var10 >= var9) {
                     var3 = true;
                     break label108;
                  }

                  var12 = var8;
               }

               var5 = true;
               break label109;
            }

            var12 = var2;
            var4 = true;
         }
      } else if (var12) {
         if (var6) {
            throw NotFoundException.getNotFoundInstance();
         }

         var12 = var7;
      } else {
         if (!var6) {
            throw NotFoundException.getNotFoundInstance();
         }

         var12 = var2;
         var3 = true;
      }

      if (var12) {
         if (var4) {
            throw NotFoundException.getNotFoundInstance();
         }

         increment(this.getOddCounts(), this.getOddRoundingErrors());
      }

      if (var4) {
         decrement(this.getOddCounts(), this.getOddRoundingErrors());
      }

      if (var3) {
         if (var5) {
            throw NotFoundException.getNotFoundInstance();
         }

         increment(this.getEvenCounts(), this.getOddRoundingErrors());
      }

      if (var5) {
         decrement(this.getEvenCounts(), this.getEvenRoundingErrors());
      }

   }

   private boolean checkChecksum() {
      ExpandedPair var7 = (ExpandedPair)this.pairs.get(0);
      DataCharacter var6 = var7.getLeftChar();
      DataCharacter var8 = var7.getRightChar();
      if (var8 == null) {
         return false;
      } else {
         int var2 = var8.getChecksumPortion();
         int var1 = 2;

         for(int var3 = 1; var3 < this.pairs.size(); ++var3) {
            var7 = (ExpandedPair)this.pairs.get(var3);
            int var4 = var2 + var7.getLeftChar().getChecksumPortion();
            int var5 = var1 + 1;
            var8 = var7.getRightChar();
            var2 = var4;
            var1 = var5;
            if (var8 != null) {
               var2 = var4 + var8.getChecksumPortion();
               var1 = var5 + 1;
            }
         }

         if ((var1 - 4) * 211 + var2 % 211 == var6.getValue()) {
            return true;
         } else {
            return false;
         }
      }
   }

   private List<ExpandedPair> checkRows(List<ExpandedRow> var1, int var2) throws NotFoundException {
      for(; var2 < this.rows.size(); ++var2) {
         ExpandedRow var3 = (ExpandedRow)this.rows.get(var2);
         this.pairs.clear();
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            ExpandedRow var4 = (ExpandedRow)var5.next();
            this.pairs.addAll(var4.getPairs());
         }

         this.pairs.addAll(var3.getPairs());
         if (isValidSequence(this.pairs)) {
            if (this.checkChecksum()) {
               return this.pairs;
            }

            ArrayList var8 = new ArrayList(var1);
            var8.add(var3);

            try {
               List var7 = this.checkRows(var8, var2 + 1);
               return var7;
            } catch (NotFoundException var6) {
            }
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private List<ExpandedPair> checkRows(boolean var1) {
      int var2 = this.rows.size();
      List var3 = null;
      if (var2 > 25) {
         this.rows.clear();
         return null;
      } else {
         this.pairs.clear();
         if (var1) {
            Collections.reverse(this.rows);
         }

         label21: {
            List var6;
            try {
               ArrayList var4 = new ArrayList();
               var6 = this.checkRows(var4, 0);
            } catch (NotFoundException var5) {
               break label21;
            }

            var3 = var6;
         }

         if (var1) {
            Collections.reverse(this.rows);
         }

         return var3;
      }
   }

   static Result constructResult(List<ExpandedPair> var0) throws NotFoundException, FormatException {
      String var1 = AbstractExpandedDecoder.createDecoder(BitArrayBuilder.buildBitArray(var0)).parseInformation();
      ResultPoint[] var2 = ((ExpandedPair)var0.get(0)).getFinderPattern().getResultPoints();
      ResultPoint[] var4 = ((ExpandedPair)var0.get(var0.size() - 1)).getFinderPattern().getResultPoints();
      ResultPoint var6 = var2[0];
      ResultPoint var7 = var2[1];
      ResultPoint var3 = var4[0];
      ResultPoint var8 = var4[1];
      BarcodeFormat var5 = BarcodeFormat.RSS_EXPANDED;
      return new Result(var1, (byte[])null, new ResultPoint[]{var6, var7, var3, var8}, var5);
   }

   private void findNextPair(BitArray var1, List<ExpandedPair> var2, int var3) throws NotFoundException {
      int[] var11 = this.getDecodeFinderCounters();
      var11[0] = 0;
      var11[1] = 0;
      var11[2] = 0;
      var11[3] = 0;
      int var8 = var1.getSize();
      if (var3 < 0) {
         if (var2.isEmpty()) {
            var3 = 0;
         } else {
            var3 = ((ExpandedPair)var2.get(var2.size() - 1)).getFinderPattern().getStartEnd()[1];
         }
      }

      boolean var4;
      if (var2.size() % 2 != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5 = var4;
      if (this.startFromEven) {
         var5 = var4 ^ true;
      }

      boolean var9;
      boolean var10;
      for(var9 = false; var3 < var8; var9 = var10) {
         var10 = var1.get(var3) ^ true;
         var9 = var10;
         if (!var10) {
            break;
         }

         ++var3;
      }

      int var13 = 0;
      int var6 = var3;

      for(var3 = var3; var6 < var8; ++var6) {
         if (var1.get(var6) != var9) {
            int var10002 = var11[var13]++;
         } else {
            if (var13 == 3) {
               if (var5) {
                  reverseCounters(var11);
               }

               if (isFinderPattern(var11)) {
                  int[] var12 = this.startEnd;
                  var12[0] = var3;
                  var12[1] = var6;
                  return;
               }

               if (var5) {
                  reverseCounters(var11);
               }

               var3 += var11[0] + var11[1];
               var11[0] = var11[2];
               var11[1] = var11[3];
               var11[2] = 0;
               var11[3] = 0;
               --var13;
            } else {
               ++var13;
            }

            var11[var13] = 1;
            var9 ^= true;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   private static int getNextSecondBar(BitArray var0, int var1) {
      if (var0.get(var1)) {
         var1 = var0.getNextSet(var0.getNextUnset(var1));
      } else {
         var1 = var0.getNextUnset(var0.getNextSet(var1));
      }

      return var1;
   }

   private static boolean isNotA1left(FinderPattern var0, boolean var1, boolean var2) {
      return var0.getValue() != 0 || !var1 || !var2;
   }

   private static boolean isPartialRow(Iterable<ExpandedPair> var0, Iterable<ExpandedRow> var1) {
      Iterator var9 = var1.iterator();

      boolean var2;
      label36:
      do {
         boolean var4 = var9.hasNext();
         boolean var3 = false;
         if (!var4) {
            return false;
         }

         ExpandedRow var5 = (ExpandedRow)var9.next();
         Iterator var6 = var0.iterator();

         label33:
         do {
            if (!var6.hasNext()) {
               var2 = true;
               continue label36;
            }

            ExpandedPair var8 = (ExpandedPair)var6.next();
            Iterator var7 = var5.getPairs().iterator();

            do {
               if (!var7.hasNext()) {
                  var2 = false;
                  continue label33;
               }
            } while(!var8.equals((ExpandedPair)var7.next()));

            var2 = true;
         } while(var2);

         var2 = var3;
      } while(!var2);

      return true;
   }

   private static boolean isValidSequence(List<ExpandedPair> var0) {
      int[][] var4 = FINDER_PATTERN_SEQUENCES;
      int var3 = var4.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         int[] var5 = var4[var1];
         if (var0.size() <= var5.length) {
            int var2 = 0;

            boolean var6;
            while(true) {
               if (var2 >= var0.size()) {
                  var6 = true;
                  break;
               }

               if (((ExpandedPair)var0.get(var2)).getFinderPattern().getValue() != var5[var2]) {
                  var6 = false;
                  break;
               }

               ++var2;
            }

            if (var6) {
               return true;
            }
         }
      }

      return false;
   }

   private FinderPattern parseFoundFinderPattern(BitArray var1, int var2, boolean var3) {
      int var4;
      int var5;
      int var6;
      int[] var10;
      if (var3) {
         for(var4 = this.startEnd[0] - 1; var4 >= 0 && !var1.get(var4); --var4) {
         }

         ++var4;
         var10 = this.startEnd;
         var6 = var10[0] - var4;
         var5 = var10[1];
      } else {
         int[] var8 = this.startEnd;
         var6 = var8[0];
         var5 = var1.getNextUnset(var8[1] + 1);
         int var7 = this.startEnd[1];
         var7 = var5 - var7;
         var5 = var5;
         var4 = var6;
         var6 = var7;
      }

      var10 = this.getDecodeFinderCounters();
      System.arraycopy(var10, 0, var10, 1, var10.length - 1);
      var10[0] = var6;

      try {
         var6 = parseFinderValue(var10, FINDER_PATTERNS);
      } catch (NotFoundException var9) {
         return null;
      }

      return new FinderPattern(var6, new int[]{var4, var5}, var4, var5, var2);
   }

   private static void removePartialRows(Collection<ExpandedPair> var0, Collection<ExpandedRow> var1) {
      Iterator var5 = var1.iterator();

      while(true) {
         ExpandedRow var4;
         do {
            if (!var5.hasNext()) {
               return;
            }

            var4 = (ExpandedRow)var5.next();
         } while(var4.getPairs().size() == var0.size());

         boolean var3 = true;
         Iterator var6 = var4.getPairs().iterator();

         boolean var2;
         while(true) {
            var2 = var3;
            if (!var6.hasNext()) {
               break;
            }

            if (!var0.contains((ExpandedPair)var6.next())) {
               var2 = false;
               break;
            }
         }

         if (var2) {
            var5.remove();
         }
      }
   }

   private static void reverseCounters(int[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2 / 2; ++var1) {
         int var4 = var0[var1];
         int var3 = var2 - var1 - 1;
         var0[var1] = var0[var3];
         var0[var3] = var4;
      }

   }

   private void storeRow(int var1, boolean var2) {
      boolean var6 = false;
      int var3 = 0;
      boolean var4 = false;

      boolean var5;
      while(true) {
         var5 = var6;
         if (var3 >= this.rows.size()) {
            break;
         }

         ExpandedRow var7 = (ExpandedRow)this.rows.get(var3);
         if (var7.getRowNumber() > var1) {
            var5 = var7.isEquivalent(this.pairs);
            break;
         }

         var4 = var7.isEquivalent(this.pairs);
         ++var3;
      }

      if (!var5 && !var4) {
         if (isPartialRow(this.pairs, this.rows)) {
            return;
         }

         this.rows.add(var3, new ExpandedRow(this.pairs, var1, var2));
         removePartialRows(this.pairs, this.rows);
      }

   }

   DataCharacter decodeDataCharacter(BitArray var1, FinderPattern var2, boolean var3, boolean var4) throws NotFoundException {
      int[] var13 = this.getDataCharacterCounters();

      int var7;
      for(var7 = 0; var7 < var13.length; ++var7) {
         var13[var7] = 0;
      }

      int var8;
      int var9;
      if (var4 != 0) {
         recordPatternInReverse(var1, var2.getStartEnd()[0], var13);
      } else {
         recordPattern(var1, var2.getStartEnd()[1], var13);
         var7 = var13.length - 1;

         for(var8 = 0; var8 < var7; --var7) {
            var9 = var13[var8];
            var13[var8] = var13[var7];
            var13[var7] = var9;
            ++var8;
         }
      }

      float var5 = (float)MathUtils.sum(var13) / 17.0F;
      float var6 = (float)(var2.getStartEnd()[1] - var2.getStartEnd()[0]) / 15.0F;
      if (!(Math.abs(var5 - var6) / var6 > 0.3F)) {
         int[] var16 = this.getOddCounts();
         int[] var14 = this.getEvenCounts();
         float[] var17 = this.getOddRoundingErrors();
         float[] var15 = this.getEvenRoundingErrors();

         for(var8 = 0; var8 < var13.length; ++var8) {
            var6 = (float)var13[var8] * 1.0F / var5;
            var9 = (int)(0.5F + var6);
            if (var9 <= 0) {
               if (var6 < 0.3F) {
                  throw NotFoundException.getNotFoundInstance();
               }

               var7 = 1;
            } else {
               var7 = var9;
               if (var9 > 8) {
                  if (var6 > 8.7F) {
                     throw NotFoundException.getNotFoundInstance();
                  }

                  var7 = 8;
               }
            }

            var9 = var8 / 2;
            if ((var8 & 1) == 0) {
               var16[var9] = var7;
               var17[var9] = var6 - (float)var7;
            } else {
               var14[var9] = var7;
               var15[var9] = var6 - (float)var7;
            }
         }

         this.adjustOddEvenCounts(17);
         var8 = var2.getValue();
         byte var18;
         if (var3) {
            var18 = 0;
         } else {
            var18 = 2;
         }

         int var12 = var8 * 4 + var18 + (var4 ^ 1) - 1;
         var9 = var16.length - 1;
         var7 = 0;

         int var10;
         for(var8 = 0; var9 >= 0; var7 = var10) {
            var10 = var7;
            if (isNotA1left(var2, var3, (boolean)var4)) {
               var10 = WEIGHTS[var12][var9 * 2];
               var10 = var7 + var16[var9] * var10;
            }

            var8 += var16[var9];
            --var9;
         }

         var10 = var14.length - 1;

         int var11;
         for(var9 = 0; var10 >= 0; var9 = var11) {
            var11 = var9;
            if (isNotA1left(var2, var3, (boolean)var4)) {
               var11 = WEIGHTS[var12][var10 * 2 + 1];
               var11 = var9 + var14[var10] * var11;
            }

            --var10;
         }

         if ((var8 & 1) == 0 && var8 <= 13 && var8 >= 4) {
            var8 = (13 - var8) / 2;
            var11 = SYMBOL_WIDEST[var8];
            var10 = RSSUtils.getRSSvalue(var16, var11, true);
            var11 = RSSUtils.getRSSvalue(var14, 9 - var11, false);
            return new DataCharacter(var10 * EVEN_TOTAL_SUBSET[var8] + var11 + GSUM[var8], var7 + var9);
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, FormatException {
      this.pairs.clear();
      this.startFromEven = false;

      try {
         Result var5 = constructResult(this.decodeRow2pairs(var1, var2));
         return var5;
      } catch (NotFoundException var4) {
         this.pairs.clear();
         this.startFromEven = true;
         return constructResult(this.decodeRow2pairs(var1, var2));
      }
   }

   List<ExpandedPair> decodeRow2pairs(int var1, BitArray var2) throws NotFoundException {
      boolean var3 = false;

      while(!var3) {
         try {
            List var5 = this.pairs;
            var5.add(this.retrieveNextPair(var2, var5, var1));
         } catch (NotFoundException var6) {
            if (this.pairs.isEmpty()) {
               throw var6;
            }

            var3 = true;
         }
      }

      if (this.checkChecksum()) {
         return this.pairs;
      } else {
         boolean var4 = this.rows.isEmpty();
         this.storeRow(var1, false);
         if (var4 ^ true) {
            List var7 = this.checkRows(false);
            if (var7 != null) {
               return var7;
            }

            var7 = this.checkRows(true);
            if (var7 != null) {
               return var7;
            }
         }

         throw NotFoundException.getNotFoundInstance();
      }
   }

   List<ExpandedRow> getRows() {
      return this.rows;
   }

   public void reset() {
      this.pairs.clear();
      this.rows.clear();
   }

   ExpandedPair retrieveNextPair(BitArray var1, List<ExpandedPair> var2, int var3) throws NotFoundException {
      boolean var7;
      if (var2.size() % 2 == 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var8 = var7;
      if (this.startFromEven) {
         var8 = var7 ^ true;
      }

      int var5 = -1;
      boolean var4 = true;

      boolean var6;
      FinderPattern var10;
      do {
         this.findNextPair(var1, var2, var5);
         var10 = this.parseFoundFinderPattern(var1, var3, var8);
         if (var10 == null) {
            var5 = getNextSecondBar(var1, this.startEnd[0]);
            var6 = var4;
         } else {
            var6 = false;
         }

         var4 = var6;
      } while(var6);

      DataCharacter var9 = this.decodeDataCharacter(var1, var10, var8, true);
      if (!var2.isEmpty() && ((ExpandedPair)var2.get(var2.size() - 1)).mustBeLast()) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         DataCharacter var12;
         try {
            var12 = this.decodeDataCharacter(var1, var10, var8, false);
         } catch (NotFoundException var11) {
            var12 = null;
         }

         return new ExpandedPair(var9, var12, var10);
      }
   }
}
