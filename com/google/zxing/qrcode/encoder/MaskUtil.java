package com.google.zxing.qrcode.encoder;

final class MaskUtil {
   private static final int N1 = 3;
   private static final int N2 = 3;
   private static final int N3 = 40;
   private static final int N4 = 10;

   private MaskUtil() {
   }

   static int applyMaskPenaltyRule1(ByteMatrix var0) {
      return applyMaskPenaltyRule1Internal(var0, true) + applyMaskPenaltyRule1Internal(var0, false);
   }

   private static int applyMaskPenaltyRule1Internal(ByteMatrix var0, boolean var1) {
      int var5;
      if (var1) {
         var5 = var0.getHeight();
      } else {
         var5 = var0.getWidth();
      }

      int var6;
      if (var1) {
         var6 = var0.getWidth();
      } else {
         var6 = var0.getHeight();
      }

      byte[][] var10 = var0.getArray();
      int var7 = 0;

      int var2;
      int var3;
      for(var2 = 0; var7 < var5; var2 = var3) {
         int var4 = -1;
         int var8 = 0;

         int var9;
         for(var9 = 0; var8 < var6; var9 = var3) {
            if (var1) {
               var3 = var10[var7][var8];
            } else {
               var3 = var10[var8][var7];
            }

            byte var11;
            if (var3 == var4) {
               var3 = var9 + 1;
               var11 = (byte)var4;
            } else {
               var4 = var2;
               if (var9 >= 5) {
                  var4 = var2 + var9 - 5 + 3;
               }

               var11 = (byte)var3;
               var3 = 1;
               var2 = var4;
            }

            ++var8;
            var4 = var11;
         }

         var3 = var2;
         if (var9 >= 5) {
            var3 = var2 + var9 - 5 + 3;
         }

         ++var7;
      }

      return var2;
   }

   static int applyMaskPenaltyRule2(ByteMatrix var0) {
      byte[][] var10 = var0.getArray();
      int var7 = var0.getWidth();
      int var6 = var0.getHeight();
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < var6 - 1; ++var1) {
         byte[] var11 = var10[var1];

         int var3;
         for(int var4 = 0; var4 < var7 - 1; var2 = var3) {
            byte var9 = var11[var4];
            int var5 = var4 + 1;
            var3 = var2;
            if (var9 == var11[var5]) {
               int var8 = var1 + 1;
               var3 = var2;
               if (var9 == var10[var8][var4]) {
                  var3 = var2;
                  if (var9 == var10[var8][var5]) {
                     var3 = var2 + 1;
                  }
               }
            }

            var4 = var5;
         }
      }

      return var2 * 3;
   }

   static int applyMaskPenaltyRule3(ByteMatrix var0) {
      byte[][] var8 = var0.getArray();
      int var6 = var0.getWidth();
      int var5 = var0.getHeight();
      int var3 = 0;

      int var1;
      for(var1 = 0; var3 < var5; ++var3) {
         for(int var4 = 0; var4 < var6; ++var4) {
            byte[] var9 = var8[var3];
            int var7 = var4 + 6;
            int var2 = var1;
            if (var7 < var6) {
               var2 = var1;
               if (var9[var4] == 1) {
                  var2 = var1;
                  if (var9[var4 + 1] == 0) {
                     var2 = var1;
                     if (var9[var4 + 2] == 1) {
                        var2 = var1;
                        if (var9[var4 + 3] == 1) {
                           var2 = var1;
                           if (var9[var4 + 4] == 1) {
                              var2 = var1;
                              if (var9[var4 + 5] == 0) {
                                 var2 = var1;
                                 if (var9[var7] == 1) {
                                    label96: {
                                       if (!isWhiteHorizontal(var9, var4 - 4, var4)) {
                                          var2 = var1;
                                          if (!isWhiteHorizontal(var9, var4 + 7, var4 + 11)) {
                                             break label96;
                                          }
                                       }

                                       var2 = var1 + 1;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            var7 = var3 + 6;
            var1 = var2;
            if (var7 < var5) {
               var1 = var2;
               if (var8[var3][var4] == 1) {
                  var1 = var2;
                  if (var8[var3 + 1][var4] == 0) {
                     var1 = var2;
                     if (var8[var3 + 2][var4] == 1) {
                        var1 = var2;
                        if (var8[var3 + 3][var4] == 1) {
                           var1 = var2;
                           if (var8[var3 + 4][var4] == 1) {
                              var1 = var2;
                              if (var8[var3 + 5][var4] == 0) {
                                 var1 = var2;
                                 if (var8[var7][var4] == 1) {
                                    if (!isWhiteVertical(var8, var4, var3 - 4, var3)) {
                                       var1 = var2;
                                       if (!isWhiteVertical(var8, var4, var3 + 7, var3 + 11)) {
                                          continue;
                                       }
                                    }

                                    var1 = var2 + 1;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var1 * 40;
   }

   static int applyMaskPenaltyRule4(ByteMatrix var0) {
      byte[][] var7 = var0.getArray();
      int var5 = var0.getWidth();
      int var6 = var0.getHeight();
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < var6; ++var1) {
         byte[] var8 = var7[var1];

         int var4;
         for(int var3 = 0; var3 < var5; var2 = var4) {
            var4 = var2;
            if (var8[var3] == 1) {
               var4 = var2 + 1;
            }

            ++var3;
         }
      }

      var1 = var0.getHeight() * var0.getWidth();
      return Math.abs((var2 << 1) - var1) * 10 / var1 * 10;
   }

   static boolean getDataMaskBit(int var0, int var1, int var2) {
      label25: {
         int var3 = var1;
         int var5 = var2;
         int var4 = var2;
         switch (var0) {
            case 2:
               var0 = var1 % 3;
               break label25;
            case 3:
               var0 = (var2 + var1) % 3;
               break label25;
            case 4:
               var5 = var2 / 2;
               var3 = var1 / 3;
            case 0:
               var4 = var5 + var3;
            case 1:
               var0 = var4 & 1;
               break label25;
            case 5:
               var0 = var2 * var1;
               var0 = (var0 & 1) + var0 % 3;
               break label25;
            case 6:
               var0 = var2 * var1;
               var0 = (var0 & 1) + var0 % 3;
               break;
            case 7:
               var0 = var2 * var1 % 3 + (var2 + var1 & 1);
               break;
            default:
               throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(var0)));
         }

         var0 &= 1;
      }

      if (var0 == 0) {
         return true;
      } else {
         return false;
      }
   }

   private static boolean isWhiteHorizontal(byte[] var0, int var1, int var2) {
      var1 = Math.max(var1, 0);

      for(var2 = Math.min(var2, var0.length); var1 < var2; ++var1) {
         if (var0[var1] == 1) {
            return false;
         }
      }

      return true;
   }

   private static boolean isWhiteVertical(byte[][] var0, int var1, int var2, int var3) {
      var2 = Math.max(var2, 0);

      for(var3 = Math.min(var3, var0.length); var2 < var3; ++var2) {
         if (var0[var2][var1] == 1) {
            return false;
         }
      }

      return true;
   }
}
