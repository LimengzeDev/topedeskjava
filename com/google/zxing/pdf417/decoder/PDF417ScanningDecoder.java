package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;
import com.google.zxing.pdf417.decoder.ec.ErrorCorrection;
import java.util.ArrayList;
import java.util.Formatter;

public final class PDF417ScanningDecoder {
   private static final int CODEWORD_SKEW_SIZE = 2;
   private static final int MAX_EC_CODEWORDS = 512;
   private static final int MAX_ERRORS = 3;
   private static final ErrorCorrection errorCorrection = new ErrorCorrection();

   private PDF417ScanningDecoder() {
   }

   private static BoundingBox adjustBoundingBox(DetectionResultRowIndicatorColumn var0) throws NotFoundException {
      if (var0 == null) {
         return null;
      } else {
         int[] var8 = var0.getRowHeights();
         if (var8 == null) {
            return null;
         } else {
            int var6 = getMax(var8);
            int var4 = var8.length;
            byte var5 = 0;
            int var3 = 0;
            int var2 = 0;

            int var1;
            while(true) {
               var1 = var2;
               if (var3 >= var4) {
                  break;
               }

               int var7 = var8[var3];
               var2 += var6 - var7;
               var1 = var2;
               if (var7 > 0) {
                  break;
               }

               ++var3;
            }

            Codeword[] var9 = var0.getCodewords();
            byte var10 = 0;
            var3 = var1;

            for(var1 = var10; var3 > 0 && var9[var1] == null; ++var1) {
               --var3;
            }

            var4 = var8.length - 1;
            var2 = var5;

            while(true) {
               var1 = var2;
               if (var4 < 0) {
                  break;
               }

               var2 += var6 - var8[var4];
               var1 = var2;
               if (var8[var4] > 0) {
                  break;
               }

               --var4;
            }

            var4 = var9.length - 1;
            var2 = var1;

            for(var1 = var4; var2 > 0 && var9[var1] == null; --var1) {
               --var2;
            }

            return var0.getBoundingBox().addMissingRows(var3, var2, var0.isLeft());
         }
      }
   }

   private static void adjustCodewordCount(DetectionResult var0, BarcodeValue[][] var1) throws NotFoundException {
      BarcodeValue var3 = var1[0][1];
      int[] var4 = var3.getValue();
      int var2 = var0.getBarcodeColumnCount() * var0.getBarcodeRowCount() - getNumberOfECCodeWords(var0.getBarcodeECLevel());
      if (var4.length == 0) {
         if (var2 > 0 && var2 <= 928) {
            var3.setValue(var2);
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         if (var4[0] != var2) {
            var3.setValue(var2);
         }

      }
   }

   private static int adjustCodewordStartColumn(BitMatrix var0, int var1, int var2, boolean var3, int var4, int var5) {
      int var6;
      if (var3) {
         var6 = -1;
      } else {
         var6 = 1;
      }

      int var7 = 0;

      int var8;
      for(var8 = var4; var7 < 2; ++var7) {
         while(true) {
            if (var3) {
               if (var8 < var1) {
                  break;
               }
            } else if (var8 >= var2) {
               break;
            }

            if (var3 != var0.get(var8, var5)) {
               break;
            }

            if (Math.abs(var4 - var8) > 2) {
               return var4;
            }

            var8 += var6;
         }

         var6 = -var6;
         var3 ^= true;
      }

      return var8;
   }

   private static boolean checkCodewordSkew(int var0, int var1, int var2) {
      return var1 - 2 <= var0 && var0 <= var2 + 2;
   }

   private static int correctErrors(int[] var0, int[] var1, int var2) throws ChecksumException {
      if ((var1 == null || var1.length <= var2 / 2 + 3) && var2 >= 0 && var2 <= 512) {
         return errorCorrection.decode(var0, var2, var1);
      } else {
         throw ChecksumException.getChecksumInstance();
      }
   }

   private static BarcodeValue[][] createBarcodeMatrix(DetectionResult var0) {
      BarcodeValue[][] var7 = new BarcodeValue[var0.getBarcodeRowCount()][var0.getBarcodeColumnCount() + 2];

      int var1;
      int var2;
      for(var1 = 0; var1 < var7.length; ++var1) {
         for(var2 = 0; var2 < var7[var1].length; ++var2) {
            var7[var1][var2] = new BarcodeValue();
         }
      }

      DetectionResultColumn[] var10 = var0.getDetectionResultColumns();
      int var4 = var10.length;
      var2 = 0;

      for(var1 = 0; var2 < var4; ++var2) {
         DetectionResultColumn var8 = var10[var2];
         if (var8 != null) {
            Codeword[] var11 = var8.getCodewords();
            int var5 = var11.length;

            for(int var3 = 0; var3 < var5; ++var3) {
               Codeword var9 = var11[var3];
               if (var9 != null) {
                  int var6 = var9.getRowNumber();
                  if (var6 >= 0 && var6 < var7.length) {
                     var7[var6][var1].setValue(var9.getValue());
                  }
               }
            }
         }

         ++var1;
      }

      return var7;
   }

   private static DecoderResult createDecoderResult(DetectionResult var0) throws FormatException, ChecksumException, NotFoundException {
      BarcodeValue[][] var9 = createBarcodeMatrix(var0);
      adjustCodewordCount(var0, var9);
      ArrayList var6 = new ArrayList();
      int[] var5 = new int[var0.getBarcodeRowCount() * var0.getBarcodeColumnCount()];
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();
      byte var3 = 0;

      int var1;
      int var2;
      int var4;
      for(var1 = 0; var1 < var0.getBarcodeRowCount(); ++var1) {
         for(var2 = 0; var2 < var0.getBarcodeColumnCount(); var2 = var4) {
            BarcodeValue[] var10 = var9[var1];
            var4 = var2 + 1;
            int[] var12 = var10[var4].getValue();
            var2 += var0.getBarcodeColumnCount() * var1;
            if (var12.length == 0) {
               var6.add(var2);
            } else if (var12.length == 1) {
               var5[var2] = var12[0];
            } else {
               var8.add(var2);
               var7.add(var12);
            }
         }
      }

      var2 = var7.size();
      int[][] var11 = new int[var2][];

      for(var1 = var3; var1 < var2; ++var1) {
         var11[var1] = (int[])var7.get(var1);
      }

      return createDecoderResultFromAmbiguousValues(var0.getBarcodeECLevel(), var5, PDF417Common.toIntArray(var6), PDF417Common.toIntArray(var8), var11);
   }

   private static DecoderResult createDecoderResultFromAmbiguousValues(int var0, int[] var1, int[] var2, int[] var3, int[][] var4) throws FormatException, ChecksumException {
      int var7 = var3.length;
      int[] var8 = new int[var7];
      int var5 = 100;

      while(var5 > 0) {
         int var6;
         for(var6 = 0; var6 < var7; ++var6) {
            var1[var3[var6]] = var4[var6][var8[var6]];
         }

         try {
            DecoderResult var9 = decodeCodewords(var1, var0, var2);
            return var9;
         } catch (ChecksumException var10) {
            if (var7 == 0) {
               throw ChecksumException.getChecksumInstance();
            }

            for(var6 = 0; var6 < var7; ++var6) {
               if (var8[var6] < var4[var6].length - 1) {
                  int var10002 = var8[var6]++;
                  break;
               }

               var8[var6] = 0;
               if (var6 == var7 - 1) {
                  throw ChecksumException.getChecksumInstance();
               }
            }

            --var5;
         }
      }

      throw ChecksumException.getChecksumInstance();
   }

   public static DecoderResult decode(BitMatrix var0, ResultPoint var1, ResultPoint var2, ResultPoint var3, ResultPoint var4, int var5, int var6) throws NotFoundException, FormatException, ChecksumException {
      BoundingBox var20 = new BoundingBox(var0, var1, var2, var3, var4);
      DetectionResultRowIndicatorColumn var22 = null;
      DetectionResultRowIndicatorColumn var16 = null;
      boolean var7 = true;

      while(true) {
         if (var1 != null) {
            var22 = getRowIndicatorColumn(var0, var20, var1, true, var5, var6);
         }

         if (var3 != null) {
            var16 = getRowIndicatorColumn(var0, var20, var3, false, var5, var6);
         }

         DetectionResult var18 = merge(var22, var16);
         if (var18 == null) {
            throw NotFoundException.getNotFoundInstance();
         }

         BoundingBox var17 = var18.getBoundingBox();
         if (!var7 || var17 == null || var17.getMinY() >= var20.getMinY() && var17.getMaxY() <= var20.getMaxY()) {
            var18.setBoundingBox(var20);
            int var13 = var18.getBarcodeColumnCount() + 1;
            var18.setDetectionResultColumn(0, var22);
            var18.setDetectionResultColumn(var13, var16);
            boolean var14;
            if (var22 != null) {
               var14 = true;
            } else {
               var14 = false;
            }

            int var23 = var6;
            var6 = 1;

            int var9;
            for(int var8 = var5; var6 <= var13; var23 = var9) {
               int var10;
               if (var14) {
                  var10 = var6;
               } else {
                  var10 = var13 - var6;
               }

               int var12 = var8;
               var9 = var23;
               if (var18.getDetectionResultColumn(var10) == null) {
                  Object var19;
                  if (var10 != 0 && var10 != var13) {
                     var19 = new DetectionResultColumn(var20);
                  } else {
                     boolean var15;
                     if (var10 == 0) {
                        var15 = true;
                     } else {
                        var15 = false;
                     }

                     var19 = new DetectionResultRowIndicatorColumn(var20, var15);
                  }

                  var18.setDetectionResultColumn(var10, (DetectionResultColumn)var19);
                  int var11 = var20.getMinY();
                  var5 = -1;

                  while(true) {
                     var12 = var8;
                     var9 = var23;
                     if (var11 > var20.getMaxY()) {
                        break;
                     }

                     label110: {
                        var9 = getStartColumn(var18, var10, var11, var14);
                        if (var9 < 0 || var9 > var20.getMaxX()) {
                           if (var5 == -1) {
                              break label110;
                           }

                           var9 = var5;
                        }

                        Codeword var21 = detectCodeword(var0, var20.getMinX(), var20.getMaxX(), var14, var9, var11, var8, var23);
                        if (var21 != null) {
                           ((DetectionResultColumn)var19).setCodeword(var11, var21);
                           var8 = Math.min(var8, var21.getWidth());
                           var23 = Math.max(var23, var21.getWidth());
                           var5 = var9;
                        }
                     }

                     ++var11;
                  }
               }

               ++var6;
               var8 = var12;
            }

            return createDecoderResult(var18);
         }

         var20 = var17;
         var7 = false;
      }
   }

   private static DecoderResult decodeCodewords(int[] var0, int var1, int[] var2) throws FormatException, ChecksumException {
      if (var0.length != 0) {
         int var4 = 1 << var1 + 1;
         int var3 = correctErrors(var0, var2, var4);
         verifyCodewordCount(var0, var4);
         DecoderResult var5 = DecodedBitStreamParser.decode(var0, String.valueOf(var1));
         var5.setErrorsCorrected(var3);
         var5.setErasures(var2.length);
         return var5;
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static Codeword detectCodeword(BitMatrix var0, int var1, int var2, boolean var3, int var4, int var5, int var6, int var7) {
      var4 = adjustCodewordStartColumn(var0, var1, var2, var3, var4, var5);
      int[] var8 = getModuleBitCount(var0, var1, var2, var3, var4, var5);
      if (var8 == null) {
         return null;
      } else {
         var5 = MathUtils.sum(var8);
         if (var3) {
            var1 = var4 + var5;
         } else {
            for(var1 = 0; var1 < var8.length / 2; ++var1) {
               var2 = var8[var1];
               var8[var1] = var8[var8.length - 1 - var1];
               var8[var8.length - 1 - var1] = var2;
            }

            var2 = var4 - var5;
            var1 = var4;
            var4 = var2;
         }

         if (!checkCodewordSkew(var5, var6, var7)) {
            return null;
         } else {
            var5 = PDF417CodewordDecoder.getDecodedValue(var8);
            var2 = PDF417Common.getCodeword(var5);
            return var2 == -1 ? null : new Codeword(var4, var1, getCodewordBucketNumber(var5), var2);
         }
      }
   }

   private static BarcodeMetadata getBarcodeMetadata(DetectionResultRowIndicatorColumn var0, DetectionResultRowIndicatorColumn var1) {
      if (var0 != null) {
         BarcodeMetadata var2 = var0.getBarcodeMetadata();
         if (var2 != null) {
            if (var1 != null) {
               BarcodeMetadata var3 = var1.getBarcodeMetadata();
               if (var3 != null && var2.getColumnCount() != var3.getColumnCount() && var2.getErrorCorrectionLevel() != var3.getErrorCorrectionLevel() && var2.getRowCount() != var3.getRowCount()) {
                  return null;
               }
            }

            return var2;
         }
      }

      return var1 == null ? null : var1.getBarcodeMetadata();
   }

   private static int[] getBitCountForCodeword(int var0) {
      int[] var6 = new int[8];
      int var4 = 0;
      int var2 = 7;

      while(true) {
         int var5 = var0 & 1;
         int var1 = var4;
         int var3 = var2;
         if (var5 != var4) {
            var3 = var2 - 1;
            if (var3 < 0) {
               return var6;
            }

            var1 = var5;
         }

         int var10002 = var6[var3]++;
         var0 >>= 1;
         var4 = var1;
         var2 = var3;
      }
   }

   private static int getCodewordBucketNumber(int var0) {
      return getCodewordBucketNumber(getBitCountForCodeword(var0));
   }

   private static int getCodewordBucketNumber(int[] var0) {
      return (var0[0] - var0[2] + var0[4] - var0[6] + 9) % 9;
   }

   private static int getMax(int[] var0) {
      int var3 = var0.length;
      int var2 = -1;

      for(int var1 = 0; var1 < var3; ++var1) {
         var2 = Math.max(var2, var0[var1]);
      }

      return var2;
   }

   private static int[] getModuleBitCount(BitMatrix var0, int var1, int var2, boolean var3, int var4, int var5) {
      int[] var9 = new int[8];
      byte var6;
      if (var3) {
         var6 = 1;
      } else {
         var6 = -1;
      }

      int var7 = 0;
      boolean var8 = var3;

      while(true) {
         if (var3) {
            if (var4 >= var2) {
               break;
            }
         } else if (var4 < var1) {
            break;
         }

         if (var7 >= 8) {
            break;
         }

         if (var0.get(var4, var5) == var8) {
            int var10002 = var9[var7]++;
            var4 += var6;
         } else {
            ++var7;
            var8 ^= true;
         }
      }

      if (var7 != 8) {
         if (var3) {
            var1 = var2;
         }

         if (var4 != var1 || var7 != 7) {
            return null;
         }
      }

      return var9;
   }

   private static int getNumberOfECCodeWords(int var0) {
      return 2 << var0;
   }

   private static DetectionResultRowIndicatorColumn getRowIndicatorColumn(BitMatrix var0, BoundingBox var1, ResultPoint var2, boolean var3, int var4, int var5) {
      DetectionResultRowIndicatorColumn var11 = new DetectionResultRowIndicatorColumn(var1, var3);

      for(int var7 = 0; var7 < 2; ++var7) {
         byte var8;
         if (var7 == 0) {
            var8 = 1;
         } else {
            var8 = -1;
         }

         int var6 = (int)var2.getX();

         for(int var9 = (int)var2.getY(); var9 <= var1.getMaxY() && var9 >= var1.getMinY(); var9 += var8) {
            Codeword var10 = detectCodeword(var0, 0, var0.getWidth(), var3, var6, var9, var4, var5);
            if (var10 != null) {
               var11.setCodeword(var9, var10);
               if (var3) {
                  var6 = var10.getStartX();
               } else {
                  var6 = var10.getEndX();
               }
            }
         }
      }

      return var11;
   }

   private static int getStartColumn(DetectionResult var0, int var1, int var2, boolean var3) {
      byte var4;
      if (var3) {
         var4 = 1;
      } else {
         var4 = -1;
      }

      Codeword var7 = null;
      int var5 = var1 - var4;
      if (isValidBarcodeColumn(var0, var5)) {
         var7 = var0.getDetectionResultColumn(var5).getCodeword(var2);
      }

      if (var7 != null) {
         return var3 ? var7.getEndX() : var7.getStartX();
      } else {
         var7 = var0.getDetectionResultColumn(var1).getCodewordNearby(var2);
         if (var7 != null) {
            return var3 ? var7.getStartX() : var7.getEndX();
         } else {
            if (isValidBarcodeColumn(var0, var5)) {
               var7 = var0.getDetectionResultColumn(var5).getCodewordNearby(var2);
            }

            if (var7 != null) {
               return var3 ? var7.getEndX() : var7.getStartX();
            } else {
               byte var10 = 0;
               var2 = var1;
               var1 = var10;

               while(true) {
                  var5 = var2 - var4;
                  if (!isValidBarcodeColumn(var0, var5)) {
                     BoundingBox var9 = var0.getBoundingBox();
                     if (var3) {
                        return var9.getMinX();
                     }

                     return var9.getMaxX();
                  }

                  Codeword[] var11 = var0.getDetectionResultColumn(var5).getCodewords();
                  int var6 = var11.length;

                  for(var2 = 0; var2 < var6; ++var2) {
                     Codeword var8 = var11[var2];
                     if (var8 != null) {
                        if (var3) {
                           var2 = var8.getEndX();
                        } else {
                           var2 = var8.getStartX();
                        }

                        return var2 + var4 * var1 * (var8.getEndX() - var8.getStartX());
                     }
                  }

                  ++var1;
                  var2 = var5;
               }
            }
         }
      }
   }

   private static boolean isValidBarcodeColumn(DetectionResult var0, int var1) {
      return var1 >= 0 && var1 <= var0.getBarcodeColumnCount() + 1;
   }

   private static DetectionResult merge(DetectionResultRowIndicatorColumn var0, DetectionResultRowIndicatorColumn var1) throws NotFoundException {
      if (var0 == null && var1 == null) {
         return null;
      } else {
         BarcodeMetadata var2 = getBarcodeMetadata(var0, var1);
         return var2 == null ? null : new DetectionResult(var2, BoundingBox.merge(adjustBoundingBox(var0), adjustBoundingBox(var1)));
      }
   }

   public static String toString(BarcodeValue[][] var0) {
      Formatter var3 = new Formatter();
      int var1 = 0;

      String var77;
      label680: {
         Throwable var10000;
         label675:
         while(true) {
            boolean var10001;
            label673: {
               try {
                  if (var1 < var0.length) {
                     var3.format("Row %2d: ", var1);
                     break label673;
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break;
               }

               try {
                  var77 = var3.toString();
                  break label680;
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break;
               }
            }

            int var2 = 0;

            while(true) {
               try {
                  if (var2 >= var0[var1].length) {
                     break;
                  }
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label675;
               }

               BarcodeValue var4 = var0[var1][var2];

               label659: {
                  try {
                     if (var4.getValue().length == 0) {
                        var3.format("        ", (Object[])null);
                        break label659;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label675;
                  }

                  try {
                     var3.format("%4d(%2d)", var4.getValue()[0], var4.getConfidence(var4.getValue()[0]));
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label675;
                  }
               }

               ++var2;
            }

            try {
               var3.format("%n");
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break;
            }

            ++var1;
         }

         Throwable var78 = var10000;

         try {
            throw var78;
         } finally {
            label639:
            try {
               var3.close();
            } catch (Throwable var69) {
               var78.addSuppressed(var69);
               break label639;
            }

         }
      }

      var3.close();
      return var77;
   }

   private static void verifyCodewordCount(int[] var0, int var1) throws FormatException {
      if (var0.length >= 4) {
         int var2 = var0[0];
         if (var2 <= var0.length) {
            if (var2 == 0) {
               if (var1 < var0.length) {
                  var0[0] = var0.length - var1;
               } else {
                  throw FormatException.getFormatInstance();
               }
            }
         } else {
            throw FormatException.getFormatInstance();
         }
      } else {
         throw FormatException.getFormatInstance();
      }
   }
}
