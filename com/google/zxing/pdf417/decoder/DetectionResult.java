package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

final class DetectionResult {
   private static final int ADJUST_ROW_NUMBER_SKIP = 2;
   private final int barcodeColumnCount;
   private final BarcodeMetadata barcodeMetadata;
   private BoundingBox boundingBox;
   private final DetectionResultColumn[] detectionResultColumns;

   DetectionResult(BarcodeMetadata var1, BoundingBox var2) {
      this.barcodeMetadata = var1;
      int var3 = var1.getColumnCount();
      this.barcodeColumnCount = var3;
      this.boundingBox = var2;
      this.detectionResultColumns = new DetectionResultColumn[var3 + 2];
   }

   private void adjustIndicatorColumnRowNumbers(DetectionResultColumn var1) {
      if (var1 != null) {
         ((DetectionResultRowIndicatorColumn)var1).adjustCompleteIndicatorColumnRowNumbers(this.barcodeMetadata);
      }

   }

   private static boolean adjustRowNumber(Codeword var0, Codeword var1) {
      if (var1 == null) {
         return false;
      } else if (var1.hasValidRowNumber() && var1.getBucket() == var0.getBucket()) {
         var0.setRowNumber(var1.getRowNumber());
         return true;
      } else {
         return false;
      }
   }

   private static int adjustRowNumberIfValid(int var0, int var1, Codeword var2) {
      if (var2 == null) {
         return var1;
      } else {
         int var3 = var1;
         if (!var2.hasValidRowNumber()) {
            if (var2.isValidRowNumber(var0)) {
               var2.setRowNumber(var0);
               var3 = 0;
            } else {
               var3 = var1 + 1;
            }
         }

         return var3;
      }
   }

   private int adjustRowNumbers() {
      int var3 = this.adjustRowNumbersByRow();
      if (var3 == 0) {
         return 0;
      } else {
         for(int var1 = 1; var1 < this.barcodeColumnCount + 1; ++var1) {
            Codeword[] var4 = this.detectionResultColumns[var1].getCodewords();

            for(int var2 = 0; var2 < var4.length; ++var2) {
               if (var4[var2] != null && !var4[var2].hasValidRowNumber()) {
                  this.adjustRowNumbers(var1, var2, var4);
               }
            }
         }

         return var3;
      }
   }

   private void adjustRowNumbers(int var1, int var2, Codeword[] var3) {
      Codeword var7 = var3[var2];
      Codeword[] var6 = this.detectionResultColumns[var1 - 1].getCodewords();
      DetectionResultColumn[] var5 = this.detectionResultColumns;
      ++var1;
      Codeword[] var9;
      if (var5[var1] != null) {
         var9 = var5[var1].getCodewords();
      } else {
         var9 = var6;
      }

      Codeword[] var8 = new Codeword[14];
      var8[2] = var6[var2];
      var8[3] = var9[var2];
      byte var4 = 0;
      if (var2 > 0) {
         var1 = var2 - 1;
         var8[0] = var3[var1];
         var8[4] = var6[var1];
         var8[5] = var9[var1];
      }

      if (var2 > 1) {
         var1 = var2 - 2;
         var8[8] = var3[var1];
         var8[10] = var6[var1];
         var8[11] = var9[var1];
      }

      if (var2 < var3.length - 1) {
         var1 = var2 + 1;
         var8[1] = var3[var1];
         var8[6] = var6[var1];
         var8[7] = var9[var1];
      }

      var1 = var4;
      if (var2 < var3.length - 2) {
         var1 = var2 + 2;
         var8[9] = var3[var1];
         var8[12] = var6[var1];
         var8[13] = var9[var1];
         var1 = var4;
      }

      while(var1 < 14) {
         if (adjustRowNumber(var7, var8[var1])) {
            return;
         }

         ++var1;
      }

   }

   private int adjustRowNumbersByRow() {
      this.adjustRowNumbersFromBothRI();
      return this.adjustRowNumbersFromLRI() + this.adjustRowNumbersFromRRI();
   }

   private void adjustRowNumbersFromBothRI() {
      DetectionResultColumn[] var3 = this.detectionResultColumns;
      int var1 = 0;
      if (var3[0] != null && var3[this.barcodeColumnCount + 1] != null) {
         Codeword[] var5 = var3[0].getCodewords();

         for(Codeword[] var4 = this.detectionResultColumns[this.barcodeColumnCount + 1].getCodewords(); var1 < var5.length; ++var1) {
            if (var5[var1] != null && var4[var1] != null && var5[var1].getRowNumber() == var4[var1].getRowNumber()) {
               for(int var2 = 1; var2 <= this.barcodeColumnCount; ++var2) {
                  Codeword var6 = this.detectionResultColumns[var2].getCodewords()[var1];
                  if (var6 != null) {
                     var6.setRowNumber(var5[var1].getRowNumber());
                     if (!var6.hasValidRowNumber()) {
                        this.detectionResultColumns[var2].getCodewords()[var1] = null;
                     }
                  }
               }
            }
         }
      }

   }

   private int adjustRowNumbersFromLRI() {
      DetectionResultColumn[] var8 = this.detectionResultColumns;
      if (var8[0] == null) {
         return 0;
      } else {
         Codeword[] var10 = var8[0].getCodewords();
         int var2 = 0;

         int var1;
         int var4;
         for(var1 = 0; var2 < var10.length; var1 = var4) {
            var4 = var1;
            if (var10[var2] != null) {
               int var7 = var10[var2].getRowNumber();
               int var3 = 1;
               int var5 = 0;

               while(true) {
                  var4 = var1;
                  if (var3 >= this.barcodeColumnCount + 1) {
                     break;
                  }

                  var4 = var1;
                  if (var5 >= 2) {
                     break;
                  }

                  Codeword var9 = this.detectionResultColumns[var3].getCodewords()[var2];
                  int var6 = var1;
                  var4 = var5;
                  if (var9 != null) {
                     var5 = adjustRowNumberIfValid(var7, var5, var9);
                     var6 = var1;
                     var4 = var5;
                     if (!var9.hasValidRowNumber()) {
                        var6 = var1 + 1;
                        var4 = var5;
                     }
                  }

                  ++var3;
                  var1 = var6;
                  var5 = var4;
               }
            }

            ++var2;
         }

         return var1;
      }
   }

   private int adjustRowNumbersFromRRI() {
      DetectionResultColumn[] var8 = this.detectionResultColumns;
      int var1 = this.barcodeColumnCount;
      if (var8[var1 + 1] == null) {
         return 0;
      } else {
         Codeword[] var9 = var8[var1 + 1].getCodewords();
         int var2 = 0;

         int var4;
         for(var1 = 0; var2 < var9.length; var1 = var4) {
            var4 = var1;
            if (var9[var2] != null) {
               int var7 = var9[var2].getRowNumber();
               int var3 = this.barcodeColumnCount + 1;
               int var5 = 0;

               while(true) {
                  var4 = var1;
                  if (var3 <= 0) {
                     break;
                  }

                  var4 = var1;
                  if (var5 >= 2) {
                     break;
                  }

                  Codeword var10 = this.detectionResultColumns[var3].getCodewords()[var2];
                  int var6 = var1;
                  var4 = var5;
                  if (var10 != null) {
                     var5 = adjustRowNumberIfValid(var7, var5, var10);
                     var6 = var1;
                     var4 = var5;
                     if (!var10.hasValidRowNumber()) {
                        var6 = var1 + 1;
                        var4 = var5;
                     }
                  }

                  --var3;
                  var1 = var6;
                  var5 = var4;
               }
            }

            ++var2;
         }

         return var1;
      }
   }

   int getBarcodeColumnCount() {
      return this.barcodeColumnCount;
   }

   int getBarcodeECLevel() {
      return this.barcodeMetadata.getErrorCorrectionLevel();
   }

   int getBarcodeRowCount() {
      return this.barcodeMetadata.getRowCount();
   }

   BoundingBox getBoundingBox() {
      return this.boundingBox;
   }

   DetectionResultColumn getDetectionResultColumn(int var1) {
      return this.detectionResultColumns[var1];
   }

   DetectionResultColumn[] getDetectionResultColumns() {
      this.adjustIndicatorColumnRowNumbers(this.detectionResultColumns[0]);
      this.adjustIndicatorColumnRowNumbers(this.detectionResultColumns[this.barcodeColumnCount + 1]);
      int var1 = 928;

      while(true) {
         int var2 = this.adjustRowNumbers();
         if (var2 <= 0 || var2 >= var1) {
            return this.detectionResultColumns;
         }

         var1 = var2;
      }
   }

   void setBoundingBox(BoundingBox var1) {
      this.boundingBox = var1;
   }

   void setDetectionResultColumn(int var1, DetectionResultColumn var2) {
      this.detectionResultColumns[var1] = var2;
   }

   public String toString() {
      DetectionResultColumn[] var5 = this.detectionResultColumns;
      DetectionResultColumn var4 = var5[0];
      DetectionResultColumn var3 = var4;
      if (var4 == null) {
         var3 = var5[this.barcodeColumnCount + 1];
      }

      Formatter var118 = new Formatter();
      int var1 = 0;

      String var117;
      label933: {
         Throwable var10000;
         label928:
         while(true) {
            boolean var10001;
            label926: {
               try {
                  if (var1 < var3.getCodewords().length) {
                     var118.format("CW %3d:", var1);
                     break label926;
                  }
               } catch (Throwable var116) {
                  var10000 = var116;
                  var10001 = false;
                  break;
               }

               try {
                  var117 = var118.toString();
                  break label933;
               } catch (Throwable var115) {
                  var10000 = var115;
                  var10001 = false;
                  break;
               }
            }

            int var2 = 0;

            while(true) {
               try {
                  if (var2 >= this.barcodeColumnCount + 2) {
                     break;
                  }

                  var5 = this.detectionResultColumns;
               } catch (Throwable var114) {
                  var10000 = var114;
                  var10001 = false;
                  break label928;
               }

               DetectionResultColumn var6 = var5[var2];
               if (var6 == null) {
                  try {
                     var118.format("    |   ");
                  } catch (Throwable var113) {
                     var10000 = var113;
                     var10001 = false;
                     break label928;
                  }
               } else {
                  Codeword var120;
                  try {
                     var120 = var5[var2].getCodewords()[var1];
                  } catch (Throwable var112) {
                     var10000 = var112;
                     var10001 = false;
                     break label928;
                  }

                  if (var120 == null) {
                     try {
                        var118.format("    |   ");
                     } catch (Throwable var111) {
                        var10000 = var111;
                        var10001 = false;
                        break label928;
                     }
                  } else {
                     try {
                        var118.format(" %3d|%3d", var120.getRowNumber(), var120.getValue());
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label928;
                     }
                  }
               }

               ++var2;
            }

            try {
               var118.format("%n");
            } catch (Throwable var109) {
               var10000 = var109;
               var10001 = false;
               break;
            }

            ++var1;
         }

         Throwable var119 = var10000;

         try {
            throw var119;
         } finally {
            label892:
            try {
               var118.close();
            } catch (Throwable var107) {
               var119.addSuppressed(var107);
               break label892;
            }

         }
      }

      var118.close();
      return var117;
   }
}
