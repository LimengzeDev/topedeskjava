package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;

public final class Encoder {
   public static final int DEFAULT_AZTEC_LAYERS = 0;
   public static final int DEFAULT_EC_PERCENT = 33;
   private static final int MAX_NB_BITS = 32;
   private static final int MAX_NB_BITS_COMPACT = 4;
   private static final int[] WORD_SIZE = new int[]{4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

   private Encoder() {
   }

   private static int[] bitsToWords(BitArray var0, int var1, int var2) {
      int[] var7 = new int[var2];
      int var6 = var0.getSize() / var1;

      for(var2 = 0; var2 < var6; ++var2) {
         int var3 = 0;

         int var4;
         for(var4 = 0; var3 < var1; ++var3) {
            int var5;
            if (var0.get(var2 * var1 + var3)) {
               var5 = 1 << var1 - var3 - 1;
            } else {
               var5 = 0;
            }

            var4 |= var5;
         }

         var7[var2] = var4;
      }

      return var7;
   }

   private static void drawBullsEye(BitMatrix var0, int var1, int var2) {
      int var3;
      int var4;
      for(var3 = 0; var3 < var2; var3 += 2) {
         int var5 = var1 - var3;
         var4 = var5;

         while(true) {
            int var6 = var1 + var3;
            if (var4 > var6) {
               break;
            }

            var0.set(var4, var5);
            var0.set(var4, var6);
            var0.set(var5, var4);
            var0.set(var6, var4);
            ++var4;
         }
      }

      var3 = var1 - var2;
      var0.set(var3, var3);
      var4 = var3 + 1;
      var0.set(var4, var3);
      var0.set(var3, var4);
      var1 += var2;
      var0.set(var1, var3);
      var0.set(var1, var4);
      var0.set(var1, var1 - 1);
   }

   private static void drawModeMessage(BitMatrix var0, boolean var1, int var2, BitArray var3) {
      int var5 = var2 / 2;
      var2 = 0;
      int var4 = 0;
      if (var1) {
         for(var2 = var4; var2 < 7; ++var2) {
            var4 = var5 - 3 + var2;
            if (var3.get(var2)) {
               var0.set(var4, var5 - 5);
            }

            if (var3.get(var2 + 7)) {
               var0.set(var5 + 5, var4);
            }

            if (var3.get(20 - var2)) {
               var0.set(var4, var5 + 5);
            }

            if (var3.get(27 - var2)) {
               var0.set(var5 - 5, var4);
            }
         }

      } else {
         for(; var2 < 10; ++var2) {
            var4 = var5 - 5 + var2 + var2 / 5;
            if (var3.get(var2)) {
               var0.set(var4, var5 - 7);
            }

            if (var3.get(var2 + 10)) {
               var0.set(var5 + 7, var4);
            }

            if (var3.get(29 - var2)) {
               var0.set(var4, var5 + 7);
            }

            if (var3.get(39 - var2)) {
               var0.set(var5 - 7, var4);
            }
         }

      }
   }

   public static AztecCode encode(byte[] var0) {
      return encode(var0, 33, 0);
   }

   public static AztecCode encode(byte[] var0, int var1, int var2) {
      BitArray var15 = (new HighLevelEncoder(var0)).encode();
      var1 = var15.getSize() * var1 / 100;
      int var6 = 11;
      int var8 = var1 + 11;
      int var9 = var15.getSize();
      byte var18 = 32;
      int var3;
      int var4;
      int var5;
      int var7;
      boolean var12;
      boolean var13;
      BitArray var14;
      BitArray var17;
      if (var2 != 0) {
         if (var2 < 0) {
            var12 = true;
         } else {
            var12 = false;
         }

         var4 = Math.abs(var2);
         if (var12) {
            var18 = 4;
         }

         if (var4 > var18) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", var2));
         }

         var5 = totalBitsInLayer(var4, var12);
         var7 = WORD_SIZE[var4];
         var14 = stuffBits(var15, var7);
         if (var14.getSize() + var8 > var5 - var5 % var7) {
            throw new IllegalArgumentException("Data to large for user specified layer");
         }

         var17 = var14;
         var13 = var12;
         var3 = var5;
         var1 = var4;
         var2 = var7;
         if (var12) {
            if (var14.getSize() > var7 << 6) {
               throw new IllegalArgumentException("Data to large for user specified layer");
            }

            var17 = var14;
            var13 = var12;
            var3 = var5;
            var1 = var4;
            var2 = var7;
         }
      } else {
         var17 = null;
         var2 = 0;
         var3 = 0;

         while(true) {
            if (var2 > 32) {
               throw new IllegalArgumentException("Data too large for an Aztec code");
            }

            if (var2 <= 3) {
               var12 = true;
            } else {
               var12 = false;
            }

            if (var12) {
               var4 = var2 + 1;
            } else {
               var4 = var2;
            }

            var7 = totalBitsInLayer(var4, var12);
            var14 = var17;
            var5 = var3;
            if (var9 + var8 <= var7) {
               label177: {
                  label159: {
                     if (var17 != null) {
                        var1 = var3;
                        if (var3 == WORD_SIZE[var4]) {
                           break label159;
                        }
                     }

                     var1 = WORD_SIZE[var4];
                     var17 = stuffBits(var15, var1);
                  }

                  if (var12) {
                     var14 = var17;
                     var5 = var1;
                     if (var17.getSize() > var1 << 6) {
                        break label177;
                     }
                  }

                  if (var17.getSize() + var8 <= var7 - var7 % var1) {
                     var3 = var7;
                     var2 = var1;
                     var1 = var4;
                     var13 = var12;
                     break;
                  }

                  var14 = var17;
                  var5 = var1;
               }
            }

            ++var2;
            var17 = var14;
            var3 = var5;
         }
      }

      var14 = generateCheckWords(var17, var3, var2);
      var8 = var17.getSize() / var2;
      BitArray var16 = generateModeMessage(var13, var1, var8);
      byte var20;
      if (var13) {
         var20 = (byte)var6;
      } else {
         var20 = 14;
      }

      var7 = var20 + (var1 << 2);
      int[] var22 = new int[var7];
      if (var13) {
         for(var2 = 0; var2 < var7; var22[var2] = var2++) {
         }

         var2 = var7;
      } else {
         var5 = var7 / 2;
         var4 = var7 + 1 + (var5 - 1) / 15 * 2;
         var6 = var4 / 2;
         var3 = 0;

         while(true) {
            var2 = var4;
            if (var3 >= var5) {
               break;
            }

            var2 = var3 / 15 + var3;
            var22[var5 - var3 - 1] = var6 - var2 - 1;
            var22[var5 + var3] = var2 + var6 + 1;
            ++var3;
         }
      }

      BitMatrix var19 = new BitMatrix(var2);
      var4 = 0;

      int var10;
      for(var3 = 0; var4 < var1; ++var4) {
         byte var21;
         if (var13) {
            var21 = 9;
         } else {
            var21 = 12;
         }

         var9 = (var1 - var4 << 2) + var21;
         var5 = 0;

         while(true) {
            var6 = 0;
            if (var5 >= var9) {
               var3 += var9 << 3;
               break;
            }

            for(var10 = var5 << 1; var6 < 2; ++var6) {
               int var11;
               if (var14.get(var3 + var10 + var6)) {
                  var11 = var4 << 1;
                  var19.set(var22[var11 + var6], var22[var11 + var5]);
               }

               if (var14.get((var9 << 1) + var3 + var10 + var6)) {
                  var11 = var4 << 1;
                  var19.set(var22[var11 + var5], var22[var7 - 1 - var11 - var6]);
               }

               if (var14.get((var9 << 2) + var3 + var10 + var6)) {
                  var11 = var7 - 1 - (var4 << 1);
                  var19.set(var22[var11 - var6], var22[var11 - var5]);
               }

               if (var14.get(var9 * 6 + var3 + var10 + var6)) {
                  var11 = var4 << 1;
                  var19.set(var22[var7 - 1 - var11 - var5], var22[var11 + var6]);
               }
            }

            ++var5;
         }
      }

      drawModeMessage(var19, var13, var2, var16);
      if (var13) {
         drawBullsEye(var19, var2 / 2, 5);
      } else {
         var6 = var2 / 2;
         drawBullsEye(var19, var6, 7);
         var4 = 0;

         for(var3 = 0; var3 < var7 / 2 - 1; var4 += 16) {
            for(var5 = var6 & 1; var5 < var2; var5 += 2) {
               var9 = var6 - var4;
               var19.set(var9, var5);
               var10 = var6 + var4;
               var19.set(var10, var5);
               var19.set(var5, var9);
               var19.set(var5, var10);
            }

            var3 += 15;
         }
      }

      AztecCode var23 = new AztecCode();
      var23.setCompact(var13);
      var23.setSize(var2);
      var23.setLayers(var1);
      var23.setCodeWords(var8);
      var23.setMatrix(var19);
      return var23;
   }

   private static BitArray generateCheckWords(BitArray var0, int var1, int var2) {
      int var3 = var0.getSize() / var2;
      ReedSolomonEncoder var5 = new ReedSolomonEncoder(getGF(var2));
      int var4 = var1 / var2;
      int[] var6 = bitsToWords(var0, var2, var4);
      var5.encode(var6, var4 - var3);
      BitArray var8 = new BitArray();
      byte var7 = 0;
      var8.appendBits(0, var1 % var2);
      var4 = var6.length;

      for(var1 = var7; var1 < var4; ++var1) {
         var8.appendBits(var6[var1], var2);
      }

      return var8;
   }

   static BitArray generateModeMessage(boolean var0, int var1, int var2) {
      BitArray var3 = new BitArray();
      if (var0) {
         var3.appendBits(var1 - 1, 2);
         var3.appendBits(var2 - 1, 6);
         var3 = generateCheckWords(var3, 28, 4);
      } else {
         var3.appendBits(var1 - 1, 5);
         var3.appendBits(var2 - 1, 11);
         var3 = generateCheckWords(var3, 40, 4);
      }

      return var3;
   }

   private static GenericGF getGF(int var0) {
      if (var0 != 4) {
         if (var0 != 6) {
            if (var0 != 8) {
               if (var0 != 10) {
                  if (var0 == 12) {
                     return GenericGF.AZTEC_DATA_12;
                  } else {
                     throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(var0)));
                  }
               } else {
                  return GenericGF.AZTEC_DATA_10;
               }
            } else {
               return GenericGF.AZTEC_DATA_8;
            }
         } else {
            return GenericGF.AZTEC_DATA_6;
         }
      } else {
         return GenericGF.AZTEC_PARAM;
      }
   }

   static BitArray stuffBits(BitArray var0, int var1) {
      BitArray var9 = new BitArray();
      int var7 = var0.getSize();
      int var6 = (1 << var1) - 2;

      for(int var2 = 0; var2 < var7; var2 += var1) {
         int var5 = 0;

         int var3;
         int var4;
         for(var3 = 0; var5 < var1; var3 = var4) {
            label27: {
               int var8 = var2 + var5;
               if (var8 < var7) {
                  var4 = var3;
                  if (!var0.get(var8)) {
                     break label27;
                  }
               }

               var4 = var3 | 1 << var1 - 1 - var5;
            }

            ++var5;
         }

         var4 = var3 & var6;
         if (var4 == var6) {
            var9.appendBits(var4, var1);
         } else {
            if (var4 != 0) {
               var9.appendBits(var3, var1);
               continue;
            }

            var9.appendBits(var3 | 1, var1);
         }

         --var2;
      }

      return var9;
   }

   private static int totalBitsInLayer(int var0, boolean var1) {
      byte var2;
      if (var1) {
         var2 = 88;
      } else {
         var2 = 112;
      }

      return (var2 + (var0 << 4)) * var0;
   }
}
