package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

final class BitMatrixParser {
   private final BitMatrix mappingBitMatrix;
   private final BitMatrix readMappingMatrix;
   private final Version version;

   BitMatrixParser(BitMatrix var1) throws FormatException {
      int var2 = var1.getHeight();
      if (var2 >= 8 && var2 <= 144 && (var2 & 1) == 0) {
         this.version = readVersion(var1);
         var1 = this.extractDataRegion(var1);
         this.mappingBitMatrix = var1;
         this.readMappingMatrix = new BitMatrix(var1.getWidth(), var1.getHeight());
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private BitMatrix extractDataRegion(BitMatrix var1) {
      int var3 = this.version.getSymbolSizeRows();
      int var2 = this.version.getSymbolSizeColumns();
      if (var1.getHeight() != var3) {
         throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
      } else {
         int var7 = this.version.getDataRegionSizeRows();
         int var6 = this.version.getDataRegionSizeColumns();
         int var8 = var3 / var7;
         int var9 = var2 / var6;
         BitMatrix var10 = new BitMatrix(var9 * var6, var8 * var7);

         for(var2 = 0; var2 < var8; ++var2) {
            for(var3 = 0; var3 < var9; ++var3) {
               for(int var4 = 0; var4 < var7; ++var4) {
                  for(int var5 = 0; var5 < var6; ++var5) {
                     if (var1.get((var6 + 2) * var3 + 1 + var5, (var7 + 2) * var2 + 1 + var4)) {
                        var10.set(var3 * var6 + var5, var2 * var7 + var4);
                     }
                  }
               }
            }
         }

         return var10;
      }
   }

   private int readCorner1(int var1, int var2) {
      int var5 = var1 - 1;
      int var4 = this.readModule(var5, 0, var1, var2) << 1;
      int var3 = var4;
      if (this.readModule(var5, 1, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(var5, 2, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var2 - 2, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var5 = var2 - 1;
      var3 = var4;
      if (this.readModule(0, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(2, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(3, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      return var3;
   }

   private int readCorner2(int var1, int var2) {
      int var4 = this.readModule(var1 - 3, 0, var1, var2) << 1;
      int var3 = var4;
      if (this.readModule(var1 - 2, 0, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(var1 - 1, 0, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var2 - 4, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var2 - 3, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var2 - 2, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      int var5 = var2 - 1;
      var3 = var4;
      if (this.readModule(0, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      return var3;
   }

   private int readCorner3(int var1, int var2) {
      int var6 = var1 - 1;
      int var4 = this.readModule(var6, 0, var1, var2) << 1;
      int var5 = var2 - 1;
      int var3 = var4;
      if (this.readModule(var6, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      int var7 = var2 - 3;
      var3 = var4;
      if (this.readModule(0, var7, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var6 = var2 - 2;
      var3 = var4;
      if (this.readModule(0, var6, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var7, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var6, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      return var3;
   }

   private int readCorner4(int var1, int var2) {
      int var4 = this.readModule(var1 - 3, 0, var1, var2) << 1;
      int var3 = var4;
      if (this.readModule(var1 - 2, 0, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(var1 - 1, 0, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(0, var2 - 2, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      int var5 = var2 - 1;
      var3 = var4;
      if (this.readModule(0, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(1, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(2, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      var4 = var3 << 1;
      var3 = var4;
      if (this.readModule(3, var5, var1, var2)) {
         var3 = var4 | 1;
      }

      return var3;
   }

   private boolean readModule(int var1, int var2, int var3, int var4) {
      int var5 = var1;
      int var6 = var2;
      if (var1 < 0) {
         var5 = var1 + var3;
         var6 = var2 + (4 - (var3 + 4 & 7));
      }

      var2 = var5;
      var1 = var6;
      if (var6 < 0) {
         var1 = var6 + var4;
         var2 = var5 + (4 - (var4 + 4 & 7));
      }

      this.readMappingMatrix.set(var1, var2);
      return this.mappingBitMatrix.get(var1, var2);
   }

   private int readUtah(int var1, int var2, int var3, int var4) {
      int var9 = var1 - 2;
      int var8 = var2 - 2;
      int var6 = this.readModule(var9, var8, var3, var4) << 1;
      int var7 = var2 - 1;
      int var5 = var6;
      if (this.readModule(var9, var7, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var9 = var1 - 1;
      var5 = var6;
      if (this.readModule(var9, var8, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var5 = var6;
      if (this.readModule(var9, var7, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var5 = var6;
      if (this.readModule(var9, var2, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var5 = var6;
      if (this.readModule(var1, var8, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var5 = var6;
      if (this.readModule(var1, var7, var3, var4)) {
         var5 = var6 | 1;
      }

      var6 = var5 << 1;
      var5 = var6;
      if (this.readModule(var1, var2, var3, var4)) {
         var5 = var6 | 1;
      }

      return var5;
   }

   private static Version readVersion(BitMatrix var0) throws FormatException {
      return Version.getVersionForDimensions(var0.getHeight(), var0.getWidth());
   }

   Version getVersion() {
      return this.version;
   }

   byte[] readCodewords() throws FormatException {
      byte[] var17 = new byte[this.version.getTotalCodewords()];
      int var16 = this.mappingBitMatrix.getHeight();
      int var15 = this.mappingBitMatrix.getWidth();
      int var6 = 0;
      boolean var10 = false;
      int var4 = 0;
      boolean var9 = false;
      boolean var8 = false;
      boolean var7 = false;
      int var5 = 4;

      while(true) {
         int var1;
         int var2;
         int var3;
         boolean var12;
         boolean var13;
         boolean var14;
         boolean var18;
         if (var5 == var16 && var6 == 0 && !var10) {
            var17[var4] = (byte)this.readCorner1(var16, var15);
            var3 = var5 - 2;
            var1 = var6 + 2;
            var2 = var4 + 1;
            var18 = true;
            var12 = var9;
            var13 = var8;
            var14 = var7;
         } else {
            var1 = var16 - 2;
            if (var5 == var1 && var6 == 0 && (var15 & 3) != 0 && !var9) {
               var17[var4] = (byte)this.readCorner2(var16, var15);
               var3 = var5 - 2;
               var1 = var6 + 2;
               var2 = var4 + 1;
               var12 = true;
               var18 = var10;
               var13 = var8;
               var14 = var7;
            } else if (var5 == var16 + 4 && var6 == 2 && (var15 & 7) == 0 && !var8) {
               var17[var4] = (byte)this.readCorner3(var16, var15);
               var3 = var5 - 2;
               var1 = var6 + 2;
               var2 = var4 + 1;
               var13 = true;
               var18 = var10;
               var12 = var9;
               var14 = var7;
            } else {
               label96: {
                  var2 = var6;
                  int var11 = var4;
                  var3 = var5;
                  if (var5 == var1) {
                     var2 = var6;
                     var11 = var4;
                     var3 = var5;
                     if (var6 == 0) {
                        var2 = var6;
                        var11 = var4;
                        var3 = var5;
                        if ((var15 & 7) == 4) {
                           var2 = var6;
                           var11 = var4;
                           var3 = var5;
                           if (!var7) {
                              var17[var4] = (byte)this.readCorner4(var16, var15);
                              var3 = var5 - 2;
                              var1 = var6 + 2;
                              var2 = var4 + 1;
                              var14 = true;
                              var18 = var10;
                              var12 = var9;
                              var13 = var8;
                              break label96;
                           }
                        }
                     }
                  }

                  do {
                     var1 = var11;
                     if (var3 < var16) {
                        var1 = var11;
                        if (var2 >= 0) {
                           var1 = var11;
                           if (!this.readMappingMatrix.get(var2, var3)) {
                              var17[var11] = (byte)this.readUtah(var3, var2, var16, var15);
                              var1 = var11 + 1;
                           }
                        }
                     }

                     var5 = var3 - 2;
                     var4 = var2 + 2;
                     if (var5 < 0) {
                        break;
                     }

                     var2 = var4;
                     var11 = var1;
                     var3 = var5;
                  } while(var4 < var15);

                  var3 = var5 + 1;
                  var4 += 3;

                  do {
                     var2 = var1;
                     if (var3 >= 0) {
                        var2 = var1;
                        if (var4 < var15) {
                           var2 = var1;
                           if (!this.readMappingMatrix.get(var4, var3)) {
                              var17[var1] = (byte)this.readUtah(var3, var4, var16, var15);
                              var2 = var1 + 1;
                           }
                        }
                     }

                     var6 = var3 + 2;
                     var5 = var4 - 2;
                     if (var6 >= var16) {
                        break;
                     }

                     var4 = var5;
                     var1 = var2;
                     var3 = var6;
                  } while(var5 >= 0);

                  var3 = var6 + 3;
                  var1 = var5 + 1;
                  var14 = var7;
                  var13 = var8;
                  var12 = var9;
                  var18 = var10;
               }
            }
         }

         var6 = var1;
         var10 = var18;
         var4 = var2;
         var9 = var12;
         var8 = var13;
         var7 = var14;
         var5 = var3;
         if (var3 >= var16) {
            var6 = var1;
            var10 = var18;
            var4 = var2;
            var9 = var12;
            var8 = var13;
            var7 = var14;
            var5 = var3;
            if (var1 >= var15) {
               if (var2 == this.version.getTotalCodewords()) {
                  return var17;
               }

               throw FormatException.getFormatInstance();
            }
         }
      }
   }
}
