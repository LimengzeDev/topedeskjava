package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

final class BitMatrixParser {
   private final BitMatrix bitMatrix;
   private boolean mirror;
   private FormatInformation parsedFormatInfo;
   private Version parsedVersion;

   BitMatrixParser(BitMatrix var1) throws FormatException {
      int var2 = var1.getHeight();
      if (var2 >= 21 && (var2 & 3) == 1) {
         this.bitMatrix = var1;
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private int copyBit(int var1, int var2, int var3) {
      boolean var4;
      if (this.mirror) {
         var4 = this.bitMatrix.get(var2, var1);
      } else {
         var4 = this.bitMatrix.get(var1, var2);
      }

      return var4 ? var3 << 1 | 1 : var3 << 1;
   }

   void mirror() {
      int var2;
      for(int var1 = 0; var1 < this.bitMatrix.getWidth(); var1 = var2) {
         var2 = var1 + 1;

         for(int var3 = var2; var3 < this.bitMatrix.getHeight(); ++var3) {
            if (this.bitMatrix.get(var1, var3) != this.bitMatrix.get(var3, var1)) {
               this.bitMatrix.flip(var3, var1);
               this.bitMatrix.flip(var1, var3);
            }
         }
      }

   }

   byte[] readCodewords() throws FormatException {
      FormatInformation var16 = this.readFormatInformation();
      Version var15 = this.readVersion();
      DataMask var18 = DataMask.values()[var16.getDataMask()];
      int var13 = this.bitMatrix.getHeight();
      var18.unmaskBitMatrix(this.bitMatrix, var13);
      BitMatrix var19 = var15.buildFunctionPattern();
      byte[] var17 = new byte[var15.getTotalCodewords()];
      int var12 = var13 - 1;
      boolean var5 = true;
      int var1 = var12;
      int var9 = 0;
      int var3 = 0;

      int var6;
      for(int var2 = 0; var1 > 0; var1 = var6 - 2) {
         var6 = var1;
         if (var1 == 6) {
            var6 = var1 - 1;
         }

         int var4;
         for(var1 = 0; var1 < var13; var2 = var4) {
            int var7;
            if (var5) {
               var7 = var12 - var1;
            } else {
               var7 = var1;
            }

            int var8 = 0;
            var4 = var2;

            int var11;
            for(var11 = var3; var8 < 2; var4 = var2) {
               int var14 = var6 - var8;
               int var10 = var9;
               var3 = var11;
               var2 = var4;
               if (!var19.get(var14, var7)) {
                  ++var11;
                  var2 = var4 << 1;
                  var4 = var2;
                  if (this.bitMatrix.get(var14, var7)) {
                     var4 = var2 | 1;
                  }

                  var10 = var9;
                  var3 = var11;
                  var2 = var4;
                  if (var11 == 8) {
                     var17[var9] = (byte)var4;
                     var10 = var9 + 1;
                     var3 = 0;
                     var2 = 0;
                  }
               }

               ++var8;
               var9 = var10;
               var11 = var3;
            }

            ++var1;
            var3 = var11;
         }

         var5 ^= true;
      }

      if (var9 == var15.getTotalCodewords()) {
         return var17;
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   FormatInformation readFormatInformation() throws FormatException {
      FormatInformation var6 = this.parsedFormatInfo;
      if (var6 != null) {
         return var6;
      } else {
         byte var4 = 0;
         int var1 = 0;

         int var2;
         for(var2 = 0; var1 < 6; ++var1) {
            var2 = this.copyBit(var1, 8, var2);
         }

         var2 = this.copyBit(8, 7, this.copyBit(8, 8, this.copyBit(7, 8, var2)));

         for(var1 = 5; var1 >= 0; --var1) {
            var2 = this.copyBit(8, var1, var2);
         }

         int var5 = this.bitMatrix.getHeight();
         int var3 = var5 - 1;

         for(var1 = var4; var3 >= var5 - 7; --var3) {
            var1 = this.copyBit(8, var3, var1);
         }

         for(var3 = var5 - 8; var3 < var5; ++var3) {
            var1 = this.copyBit(var3, 8, var1);
         }

         var6 = FormatInformation.decodeFormatInformation(var2, var1);
         this.parsedFormatInfo = var6;
         if (var6 != null) {
            return var6;
         } else {
            throw FormatException.getFormatInstance();
         }
      }
   }

   Version readVersion() throws FormatException {
      Version var8 = this.parsedVersion;
      if (var8 != null) {
         return var8;
      } else {
         int var6 = this.bitMatrix.getHeight();
         int var1 = (var6 - 17) / 4;
         if (var1 <= 6) {
            return Version.getVersionForNumber(var1);
         } else {
            int var7 = var6 - 11;
            byte var5 = 5;
            byte var4 = 0;
            var1 = 5;

            int var2;
            int var3;
            for(var3 = 0; var1 >= 0; --var1) {
               for(var2 = var6 - 9; var2 >= var7; --var2) {
                  var3 = this.copyBit(var2, var1, var3);
               }
            }

            var8 = Version.decodeVersionInformation(var3);
            var1 = var5;
            var2 = var4;
            if (var8 != null) {
               var1 = var5;
               var2 = var4;
               if (var8.getDimensionForVersion() == var6) {
                  this.parsedVersion = var8;
                  return var8;
               }
            }

            while(var1 >= 0) {
               for(var3 = var6 - 9; var3 >= var7; --var3) {
                  var2 = this.copyBit(var1, var3, var2);
               }

               --var1;
            }

            var8 = Version.decodeVersionInformation(var2);
            if (var8 != null && var8.getDimensionForVersion() == var6) {
               this.parsedVersion = var8;
               return var8;
            } else {
               throw FormatException.getFormatInstance();
            }
         }
      }
   }

   void remask() {
      if (this.parsedFormatInfo != null) {
         DataMask var2 = DataMask.values()[this.parsedFormatInfo.getDataMask()];
         int var1 = this.bitMatrix.getHeight();
         var2.unmaskBitMatrix(this.bitMatrix, var1);
      }
   }

   void setMirror(boolean var1) {
      this.parsedVersion = null;
      this.parsedFormatInfo = null;
      this.mirror = var1;
   }
}
