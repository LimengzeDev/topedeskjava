package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

class DetectionResultColumn {
   private static final int MAX_NEARBY_DISTANCE = 5;
   private final BoundingBox boundingBox;
   private final Codeword[] codewords;

   DetectionResultColumn(BoundingBox var1) {
      this.boundingBox = new BoundingBox(var1);
      this.codewords = new Codeword[var1.getMaxY() - var1.getMinY() + 1];
   }

   final BoundingBox getBoundingBox() {
      return this.boundingBox;
   }

   final Codeword getCodeword(int var1) {
      return this.codewords[this.imageRowToCodewordIndex(var1)];
   }

   final Codeword getCodewordNearby(int var1) {
      Codeword var4 = this.getCodeword(var1);
      if (var4 != null) {
         return var4;
      } else {
         for(int var2 = 1; var2 < 5; ++var2) {
            int var3 = this.imageRowToCodewordIndex(var1) - var2;
            if (var3 >= 0) {
               var4 = this.codewords[var3];
               if (var4 != null) {
                  return var4;
               }
            }

            var3 = this.imageRowToCodewordIndex(var1) + var2;
            Codeword[] var5 = this.codewords;
            if (var3 < var5.length) {
               var4 = var5[var3];
               if (var4 != null) {
                  return var4;
               }
            }
         }

         return null;
      }
   }

   final Codeword[] getCodewords() {
      return this.codewords;
   }

   final int imageRowToCodewordIndex(int var1) {
      return var1 - this.boundingBox.getMinY();
   }

   final void setCodeword(int var1, Codeword var2) {
      this.codewords[this.imageRowToCodewordIndex(var1)] = var2;
   }

   public String toString() {
      Formatter var4 = new Formatter();

      String var50;
      label397: {
         Throwable var10000;
         label398: {
            int var3;
            Codeword[] var5;
            boolean var10001;
            try {
               var5 = this.codewords;
               var3 = var5.length;
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label398;
            }

            int var2 = 0;
            int var1 = 0;

            while(true) {
               if (var2 >= var3) {
                  try {
                     var50 = var4.toString();
                     break label397;
                  } catch (Throwable var45) {
                     var10000 = var45;
                     var10001 = false;
                     break;
                  }
               }

               Codeword var6 = var5[var2];
               if (var6 == null) {
                  try {
                     var4.format("%3d:    |   %n", var1);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break;
                  }

                  ++var1;
               } else {
                  try {
                     var4.format("%3d: %3d|%3d%n", var1, var6.getRowNumber(), var6.getValue());
                  } catch (Throwable var47) {
                     var10000 = var47;
                     var10001 = false;
                     break;
                  }

                  ++var1;
               }

               ++var2;
            }
         }

         Throwable var49 = var10000;

         try {
            throw var49;
         } finally {
            label371:
            try {
               var4.close();
            } catch (Throwable var43) {
               var49.addSuppressed(var43);
               break label371;
            }

         }
      }

      var4.close();
      return var50;
   }
}
