package com.google.zxing.pdf417.decoder;

import com.google.zxing.ResultPoint;

final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {
   private final boolean isLeft;

   DetectionResultRowIndicatorColumn(BoundingBox var1, boolean var2) {
      super(var1);
      this.isLeft = var2;
   }

   private void adjustIncompleteIndicatorColumnRowNumbers(BarcodeMetadata var1) {
      BoundingBox var11 = this.getBoundingBox();
      ResultPoint var10;
      if (this.isLeft) {
         var10 = var11.getTopLeft();
      } else {
         var10 = var11.getTopRight();
      }

      ResultPoint var14;
      if (this.isLeft) {
         var14 = var11.getBottomLeft();
      } else {
         var14 = var11.getBottomRight();
      }

      int var4 = this.imageRowToCodewordIndex((int)var10.getY());
      int var9 = this.imageRowToCodewordIndex((int)var14.getY());
      Codeword[] var15 = this.getCodewords();
      int var7 = -1;
      int var6 = 0;

      int var8;
      for(int var2 = 1; var4 < var9; var2 = var8) {
         int var5 = var7;
         int var3 = var6;
         var8 = var2;
         if (var15[var4] != null) {
            Codeword var13 = var15[var4];
            var13.setRowNumberAsRowIndicatorColumn();
            var3 = var13.getRowNumber() - var7;
            if (var3 == 0) {
               var3 = var6 + 1;
               var5 = var7;
               var8 = var2;
            } else {
               label45: {
                  if (var3 == 1) {
                     var2 = Math.max(var2, var6);
                     var3 = var13.getRowNumber();
                  } else {
                     if (var13.getRowNumber() >= var1.getRowCount()) {
                        var15[var4] = null;
                        var5 = var7;
                        var3 = var6;
                        var8 = var2;
                        break label45;
                     }

                     var3 = var13.getRowNumber();
                  }

                  byte var12 = 1;
                  var5 = var3;
                  var3 = var12;
                  var8 = var2;
               }
            }
         }

         ++var4;
         var7 = var5;
         var6 = var3;
      }

   }

   private void removeIncorrectCodewords(Codeword[] var1, BarcodeMetadata var2) {
      for(int var3 = 0; var3 < var1.length; ++var3) {
         Codeword var7 = var1[var3];
         if (var1[var3] != null) {
            int var6 = var7.getValue() % 30;
            int var5 = var7.getRowNumber();
            if (var5 > var2.getRowCount()) {
               var1[var3] = null;
            } else {
               int var4 = var5;
               if (!this.isLeft) {
                  var4 = var5 + 2;
               }

               var4 %= 3;
               if (var4 != 0) {
                  if (var4 != 1) {
                     if (var4 == 2 && var6 + 1 != var2.getColumnCount()) {
                        var1[var3] = null;
                     }
                  } else if (var6 / 3 != var2.getErrorCorrectionLevel() || var6 % 3 != var2.getRowCountLowerPart()) {
                     var1[var3] = null;
                  }
               } else if (var6 * 3 + 1 != var2.getRowCountUpperPart()) {
                  var1[var3] = null;
               }
            }
         }
      }

   }

   private void setRowNumbers() {
      Codeword[] var3 = this.getCodewords();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Codeword var4 = var3[var1];
         if (var4 != null) {
            var4.setRowNumberAsRowIndicatorColumn();
         }
      }

   }

   void adjustCompleteIndicatorColumnRowNumbers(BarcodeMetadata var1) {
      Codeword[] var12 = this.getCodewords();
      this.setRowNumbers();
      this.removeIncorrectCodewords(var12, var1);
      BoundingBox var11 = this.getBoundingBox();
      ResultPoint var10;
      if (this.isLeft) {
         var10 = var11.getTopLeft();
      } else {
         var10 = var11.getTopRight();
      }

      ResultPoint var16;
      if (this.isLeft) {
         var16 = var11.getBottomLeft();
      } else {
         var16 = var11.getBottomRight();
      }

      int var4 = this.imageRowToCodewordIndex((int)var10.getY());
      int var9 = this.imageRowToCodewordIndex((int)var16.getY());
      int var5 = -1;
      int var6 = 0;

      int var8;
      for(int var2 = 1; var4 < var9; var2 = var8) {
         int var7 = var5;
         int var3 = var6;
         var8 = var2;
         if (var12[var4] != null) {
            Codeword var15 = var12[var4];
            var3 = var15.getRowNumber() - var5;
            if (var3 == 0) {
               var3 = var6 + 1;
               var7 = var5;
               var8 = var2;
            } else {
               label91: {
                  if (var3 == 1) {
                     var2 = Math.max(var2, var6);
                     var3 = var15.getRowNumber();
                  } else {
                     if (var3 < 0 || var15.getRowNumber() >= var1.getRowCount() || var3 > var4) {
                        var12[var4] = null;
                        var8 = var2;
                        var3 = var6;
                        var7 = var5;
                        break label91;
                     }

                     var7 = var3;
                     if (var2 > 2) {
                        var7 = var3 * (var2 - 2);
                     }

                     boolean var13;
                     if (var7 >= var4) {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     for(var8 = 1; var8 <= var7 && !var13; ++var8) {
                        if (var12[var4 - var8] != null) {
                           var13 = true;
                        } else {
                           var13 = false;
                        }
                     }

                     if (var13) {
                        var12[var4] = null;
                        var7 = var5;
                        var3 = var6;
                        var8 = var2;
                        break label91;
                     }

                     var3 = var15.getRowNumber();
                  }

                  byte var14 = 1;
                  var7 = var3;
                  var3 = var14;
                  var8 = var2;
               }
            }
         }

         ++var4;
         var5 = var7;
         var6 = var3;
      }

   }

   BarcodeMetadata getBarcodeMetadata() {
      Codeword[] var6 = this.getCodewords();
      BarcodeValue var9 = new BarcodeValue();
      BarcodeValue var10 = new BarcodeValue();
      BarcodeValue var8 = new BarcodeValue();
      BarcodeValue var11 = new BarcodeValue();
      int var4 = var6.length;

      for(int var1 = 0; var1 < var4; ++var1) {
         Codeword var7 = var6[var1];
         if (var7 != null) {
            var7.setRowNumberAsRowIndicatorColumn();
            int var5 = var7.getValue() % 30;
            int var3 = var7.getRowNumber();
            int var2 = var3;
            if (!this.isLeft) {
               var2 = var3 + 2;
            }

            var2 %= 3;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 == 2) {
                     var9.setValue(var5 + 1);
                  }
               } else {
                  var11.setValue(var5 / 3);
                  var8.setValue(var5 % 3);
               }
            } else {
               var10.setValue(var5 * 3 + 1);
            }
         }
      }

      if (var9.getValue().length != 0 && var10.getValue().length != 0 && var8.getValue().length != 0 && var11.getValue().length != 0 && var9.getValue()[0] > 0 && var10.getValue()[0] + var8.getValue()[0] >= 3 && var10.getValue()[0] + var8.getValue()[0] <= 90) {
         BarcodeMetadata var12 = new BarcodeMetadata(var9.getValue()[0], var10.getValue()[0], var8.getValue()[0], var11.getValue()[0]);
         this.removeIncorrectCodewords(var6, var12);
         return var12;
      } else {
         return null;
      }
   }

   int[] getRowHeights() {
      BarcodeMetadata var5 = this.getBarcodeMetadata();
      if (var5 == null) {
         return null;
      } else {
         this.adjustIncompleteIndicatorColumnRowNumbers(var5);
         int var2 = var5.getRowCount();
         int[] var8 = new int[var2];
         Codeword[] var6 = this.getCodewords();
         int var3 = var6.length;

         for(int var1 = 0; var1 < var3; ++var1) {
            Codeword var7 = var6[var1];
            if (var7 != null) {
               int var4 = var7.getRowNumber();
               if (var4 < var2) {
                  int var10002 = var8[var4]++;
               }
            }
         }

         return var8;
      }
   }

   boolean isLeft() {
      return this.isLeft;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("IsLeft: ");
      var1.append(this.isLeft);
      var1.append('\n');
      var1.append(super.toString());
      return var1.toString();
   }
}
