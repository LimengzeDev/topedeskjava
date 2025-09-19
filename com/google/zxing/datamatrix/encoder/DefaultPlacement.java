package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

public class DefaultPlacement {
   private final byte[] bits;
   private final CharSequence codewords;
   private final int numcols;
   private final int numrows;

   public DefaultPlacement(CharSequence var1, int var2, int var3) {
      this.codewords = var1;
      this.numcols = var2;
      this.numrows = var3;
      byte[] var4 = new byte[var2 * var3];
      this.bits = var4;
      Arrays.fill(var4, (byte)-1);
   }

   private void corner1(int var1) {
      this.module(this.numrows - 1, 0, var1, 1);
      this.module(this.numrows - 1, 1, var1, 2);
      this.module(this.numrows - 1, 2, var1, 3);
      this.module(0, this.numcols - 2, var1, 4);
      this.module(0, this.numcols - 1, var1, 5);
      this.module(1, this.numcols - 1, var1, 6);
      this.module(2, this.numcols - 1, var1, 7);
      this.module(3, this.numcols - 1, var1, 8);
   }

   private void corner2(int var1) {
      this.module(this.numrows - 3, 0, var1, 1);
      this.module(this.numrows - 2, 0, var1, 2);
      this.module(this.numrows - 1, 0, var1, 3);
      this.module(0, this.numcols - 4, var1, 4);
      this.module(0, this.numcols - 3, var1, 5);
      this.module(0, this.numcols - 2, var1, 6);
      this.module(0, this.numcols - 1, var1, 7);
      this.module(1, this.numcols - 1, var1, 8);
   }

   private void corner3(int var1) {
      this.module(this.numrows - 3, 0, var1, 1);
      this.module(this.numrows - 2, 0, var1, 2);
      this.module(this.numrows - 1, 0, var1, 3);
      this.module(0, this.numcols - 2, var1, 4);
      this.module(0, this.numcols - 1, var1, 5);
      this.module(1, this.numcols - 1, var1, 6);
      this.module(2, this.numcols - 1, var1, 7);
      this.module(3, this.numcols - 1, var1, 8);
   }

   private void corner4(int var1) {
      this.module(this.numrows - 1, 0, var1, 1);
      this.module(this.numrows - 1, this.numcols - 1, var1, 2);
      this.module(0, this.numcols - 3, var1, 3);
      this.module(0, this.numcols - 2, var1, 4);
      this.module(0, this.numcols - 1, var1, 5);
      this.module(1, this.numcols - 3, var1, 6);
      this.module(1, this.numcols - 2, var1, 7);
      this.module(1, this.numcols - 1, var1, 8);
   }

   private void module(int var1, int var2, int var3, int var4) {
      int var6 = var1;
      int var5 = var2;
      if (var1 < 0) {
         var5 = this.numrows;
         var6 = var1 + var5;
         var5 = var2 + (4 - (var5 + 4) % 8);
      }

      var2 = var6;
      var1 = var5;
      if (var5 < 0) {
         var2 = this.numcols;
         var1 = var5 + var2;
         var2 = var6 + (4 - (var2 + 4) % 8);
      }

      char var8 = this.codewords.charAt(var3);
      boolean var7 = true;
      if ((var8 & 1 << 8 - var4) == 0) {
         var7 = false;
      }

      this.setBit(var1, var2, var7);
   }

   private boolean noBit(int var1, int var2) {
      return this.bits[var2 * this.numcols + var1] < 0;
   }

   private void setBit(int var1, int var2, boolean var3) {
      this.bits[var2 * this.numcols + var1] = (byte)var3;
   }

   private void utah(int var1, int var2, int var3) {
      int var6 = var1 - 2;
      int var5 = var2 - 2;
      this.module(var6, var5, var3, 1);
      int var4 = var2 - 1;
      this.module(var6, var4, var3, 2);
      var6 = var1 - 1;
      this.module(var6, var5, var3, 3);
      this.module(var6, var4, var3, 4);
      this.module(var6, var2, var3, 5);
      this.module(var1, var5, var3, 6);
      this.module(var1, var4, var3, 7);
      this.module(var1, var2, var3, 8);
   }

   public final boolean getBit(int var1, int var2) {
      return this.bits[var2 * this.numcols + var1] == 1;
   }

   final byte[] getBits() {
      return this.bits;
   }

   final int getNumcols() {
      return this.numcols;
   }

   final int getNumrows() {
      return this.numrows;
   }

   public final void place() {
      int var2 = 0;
      int var4 = 0;
      int var1 = 4;

      while(true) {
         int var3 = var4;
         if (var1 == this.numrows) {
            var3 = var4;
            if (var2 == 0) {
               this.corner1(var4);
               var3 = var4 + 1;
            }
         }

         int var5 = var3;
         if (var1 == this.numrows - 2) {
            var5 = var3;
            if (var2 == 0) {
               var5 = var3;
               if (this.numcols % 4 != 0) {
                  this.corner2(var3);
                  var5 = var3 + 1;
               }
            }
         }

         var4 = var5;
         if (var1 == this.numrows - 2) {
            var4 = var5;
            if (var2 == 0) {
               var4 = var5;
               if (this.numcols % 8 == 4) {
                  this.corner3(var5);
                  var4 = var5 + 1;
               }
            }
         }

         int var6 = var2;
         var3 = var4;
         var5 = var1;
         if (var1 == this.numrows + 4) {
            var6 = var2;
            var3 = var4;
            var5 = var1;
            if (var2 == 2) {
               var6 = var2;
               var3 = var4;
               var5 = var1;
               if (this.numcols % 8 == 0) {
                  this.corner4(var4);
                  var3 = var4 + 1;
                  var5 = var1;
                  var6 = var2;
               }
            }
         }

         do {
            var1 = var3;
            if (var5 < this.numrows) {
               var1 = var3;
               if (var6 >= 0) {
                  var1 = var3;
                  if (this.noBit(var6, var5)) {
                     this.utah(var5, var6, var3);
                     var1 = var3 + 1;
                  }
               }
            }

            var4 = var5 - 2;
            var2 = var6 + 2;
            if (var4 < 0) {
               break;
            }

            var6 = var2;
            var3 = var1;
            var5 = var4;
         } while(var2 < this.numcols);

         var3 = var4 + 1;
         var4 = var2 + 3;
         var2 = var3;

         int var7;
         do {
            var3 = var1;
            if (var2 >= 0) {
               var3 = var1;
               if (var4 < this.numcols) {
                  var3 = var1;
                  if (this.noBit(var4, var2)) {
                     this.utah(var2, var4, var1);
                     var3 = var1 + 1;
                  }
               }
            }

            var5 = var2 + 2;
            var6 = var4 - 2;
            var7 = this.numrows;
            if (var5 >= var7) {
               break;
            }

            var4 = var6;
            var1 = var3;
            var2 = var5;
         } while(var6 >= 0);

         var5 += 3;
         ++var6;
         var2 = var6;
         var4 = var3;
         var1 = var5;
         if (var5 >= var7) {
            int var8 = this.numcols;
            var2 = var6;
            var4 = var3;
            var1 = var5;
            if (var6 >= var8) {
               if (this.noBit(var8 - 1, var7 - 1)) {
                  this.setBit(this.numcols - 1, this.numrows - 1, true);
                  this.setBit(this.numcols - 2, this.numrows - 2, true);
               }

               return;
            }
         }
      }
   }
}
