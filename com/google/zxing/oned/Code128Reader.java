package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Map;

public final class Code128Reader extends OneDReader {
   private static final int CODE_CODE_A = 101;
   private static final int CODE_CODE_B = 100;
   private static final int CODE_CODE_C = 99;
   private static final int CODE_FNC_1 = 102;
   private static final int CODE_FNC_2 = 97;
   private static final int CODE_FNC_3 = 96;
   private static final int CODE_FNC_4_A = 101;
   private static final int CODE_FNC_4_B = 100;
   static final int[][] CODE_PATTERNS;
   private static final int CODE_SHIFT = 98;
   private static final int CODE_START_A = 103;
   private static final int CODE_START_B = 104;
   private static final int CODE_START_C = 105;
   private static final int CODE_STOP = 106;
   private static final float MAX_AVG_VARIANCE = 0.25F;
   private static final float MAX_INDIVIDUAL_VARIANCE = 0.7F;

   static {
      int[] var69 = new int[]{2, 1, 2, 2, 2, 2};
      int[] var90 = new int[]{2, 2, 2, 1, 2, 2};
      int[] var74 = new int[]{2, 2, 2, 2, 2, 1};
      int[] var64 = new int[]{1, 2, 1, 2, 2, 3};
      int[] var50 = new int[]{1, 2, 1, 3, 2, 2};
      int[] var33 = new int[]{1, 3, 1, 2, 2, 2};
      int[] var47 = new int[]{1, 2, 2, 2, 1, 3};
      int[] var68 = new int[]{1, 2, 2, 3, 1, 2};
      int[] var14 = new int[]{1, 3, 2, 2, 1, 2};
      int[] var45 = new int[]{2, 2, 1, 2, 1, 3};
      int[] var13 = new int[]{2, 2, 1, 3, 1, 2};
      int[] var63 = new int[]{2, 3, 1, 2, 1, 2};
      int[] var46 = new int[]{1, 1, 2, 2, 3, 2};
      int[] var101 = new int[]{1, 2, 2, 1, 3, 2};
      int[] var7 = new int[]{1, 2, 2, 2, 3, 1};
      int[] var65 = new int[]{1, 1, 3, 2, 2, 2};
      int[] var78 = new int[]{1, 2, 3, 1, 2, 2};
      int[] var9 = new int[]{1, 2, 3, 2, 2, 1};
      int[] var77 = new int[]{2, 2, 3, 2, 1, 1};
      int[] var26 = new int[]{2, 2, 1, 1, 3, 2};
      int[] var5 = new int[]{2, 2, 1, 2, 3, 1};
      int[] var87 = new int[]{2, 1, 3, 2, 1, 2};
      int[] var32 = new int[]{2, 2, 3, 1, 1, 2};
      int[] var52 = new int[]{3, 1, 2, 1, 3, 1};
      int[] var39 = new int[]{3, 1, 1, 2, 2, 2};
      int[] var70 = new int[]{3, 2, 1, 1, 2, 2};
      int[] var48 = new int[]{3, 2, 1, 2, 2, 1};
      int[] var81 = new int[]{3, 1, 2, 2, 1, 2};
      int[] var75 = new int[]{3, 2, 2, 1, 1, 2};
      int[] var34 = new int[]{3, 2, 2, 2, 1, 1};
      int[] var19 = new int[]{2, 1, 2, 1, 2, 3};
      int[] var1 = new int[]{2, 1, 2, 3, 2, 1};
      int[] var6 = new int[]{2, 3, 2, 1, 2, 1};
      int[] var82 = new int[]{1, 1, 1, 3, 2, 3};
      int[] var88 = new int[]{1, 3, 1, 1, 2, 3};
      int[] var60 = new int[]{1, 3, 1, 3, 2, 1};
      int[] var29 = new int[]{1, 1, 2, 3, 1, 3};
      int[] var97 = new int[]{1, 3, 2, 1, 1, 3};
      int[] var62 = new int[]{1, 3, 2, 3, 1, 1};
      int[] var43 = new int[]{2, 1, 1, 3, 1, 3};
      int[] var38 = new int[]{2, 3, 1, 1, 1, 3};
      int[] var36 = new int[]{2, 3, 1, 3, 1, 1};
      int[] var93 = new int[]{1, 1, 2, 1, 3, 3};
      int[] var30 = new int[]{1, 1, 2, 3, 3, 1};
      int[] var61 = new int[]{1, 3, 2, 1, 3, 1};
      int[] var73 = new int[]{1, 1, 3, 1, 2, 3};
      int[] var66 = new int[]{1, 1, 3, 3, 2, 1};
      int[] var99 = new int[]{1, 3, 3, 1, 2, 1};
      int[] var12 = new int[]{3, 1, 3, 1, 2, 1};
      int[] var11 = new int[]{2, 1, 1, 3, 3, 1};
      int[] var2 = new int[]{2, 3, 1, 1, 3, 1};
      int[] var37 = new int[]{2, 1, 3, 1, 1, 3};
      int[] var17 = new int[]{2, 1, 3, 3, 1, 1};
      int[] var24 = new int[]{2, 1, 3, 1, 3, 1};
      int[] var95 = new int[]{3, 1, 1, 1, 2, 3};
      int[] var91 = new int[]{3, 1, 1, 3, 2, 1};
      int[] var28 = new int[]{3, 3, 1, 1, 2, 1};
      int[] var89 = new int[]{3, 1, 2, 1, 1, 3};
      int[] var103 = new int[]{3, 1, 2, 3, 1, 1};
      int[] var20 = new int[]{3, 3, 2, 1, 1, 1};
      int[] var84 = new int[]{3, 1, 4, 1, 1, 1};
      int[] var76 = new int[]{2, 2, 1, 4, 1, 1};
      int[] var16 = new int[]{4, 3, 1, 1, 1, 1};
      int[] var55 = new int[]{1, 1, 1, 2, 2, 4};
      int[] var71 = new int[]{1, 2, 1, 4, 2, 1};
      int[] var27 = new int[]{1, 4, 1, 1, 2, 2};
      int[] var96 = new int[]{1, 4, 1, 2, 2, 1};
      int[] var31 = new int[]{1, 1, 2, 2, 1, 4};
      int[] var51 = new int[]{1, 1, 2, 4, 1, 2};
      int[] var57 = new int[]{1, 2, 2, 1, 1, 4};
      int[] var53 = new int[]{1, 2, 2, 4, 1, 1};
      int[] var79 = new int[]{1, 4, 2, 1, 1, 2};
      int[] var59 = new int[]{1, 4, 2, 2, 1, 1};
      int[] var41 = new int[]{2, 4, 1, 2, 1, 1};
      int[] var80 = new int[]{4, 1, 3, 1, 1, 1};
      int[] var21 = new int[]{2, 4, 1, 1, 1, 2};
      int[] var94 = new int[]{1, 3, 4, 1, 1, 1};
      int[] var100 = new int[]{1, 1, 1, 2, 4, 2};
      int[] var25 = new int[]{1, 2, 1, 1, 4, 2};
      int[] var92 = new int[]{1, 2, 1, 2, 4, 1};
      int[] var35 = new int[]{1, 1, 4, 2, 1, 2};
      int[] var56 = new int[]{1, 2, 4, 1, 1, 2};
      int[] var23 = new int[]{1, 2, 4, 2, 1, 1};
      int[] var49 = new int[]{4, 1, 1, 2, 1, 2};
      int[] var85 = new int[]{4, 2, 1, 1, 1, 2};
      int[] var42 = new int[]{4, 2, 1, 2, 1, 1};
      int[] var98 = new int[]{2, 1, 2, 1, 4, 1};
      int[] var10 = new int[]{2, 1, 4, 1, 2, 1};
      int[] var3 = new int[]{4, 1, 2, 1, 2, 1};
      int[] var102 = new int[]{1, 1, 1, 1, 4, 3};
      int[] var86 = new int[]{1, 1, 1, 3, 4, 1};
      int[] var72 = new int[]{1, 3, 1, 1, 4, 1};
      int[] var58 = new int[]{1, 1, 4, 1, 1, 3};
      int[] var44 = new int[]{1, 1, 4, 3, 1, 1};
      int[] var0 = new int[]{4, 1, 1, 1, 1, 3};
      int[] var67 = new int[]{4, 1, 1, 3, 1, 1};
      int[] var18 = new int[]{1, 1, 3, 1, 4, 1};
      int[] var8 = new int[]{1, 1, 4, 1, 3, 1};
      int[] var83 = new int[]{3, 1, 1, 1, 4, 1};
      int[] var54 = new int[]{4, 1, 1, 1, 3, 1};
      int[] var40 = new int[]{2, 1, 1, 4, 1, 2};
      int[] var4 = new int[]{2, 1, 1, 2, 1, 4};
      int[] var22 = new int[]{2, 1, 1, 2, 3, 2};
      int[] var15 = new int[]{2, 3, 3, 1, 1, 1, 2};
      CODE_PATTERNS = new int[][]{var69, var90, var74, var64, var50, var33, var47, var68, var14, var45, var13, var63, var46, var101, var7, var65, var78, var9, var77, var26, var5, var87, var32, var52, var39, var70, var48, var81, var75, var34, var19, var1, var6, var82, var88, var60, var29, var97, var62, var43, var38, var36, var93, var30, var61, var73, var66, var99, var12, var11, var2, var37, var17, var24, var95, var91, var28, var89, var103, var20, var84, var76, var16, var55, {1, 1, 1, 4, 2, 2}, {1, 2, 1, 1, 2, 4}, var71, var27, var96, var31, var51, var57, var53, var79, var59, var41, {2, 2, 1, 1, 1, 4}, var80, var21, var94, var100, var25, var92, var35, var56, var23, var49, var85, var42, var98, var10, var3, var102, var86, var72, var58, var44, var0, var67, var18, var8, var83, var54, var40, var4, var22, var15};
   }

   private static int decodeCode(BitArray var0, int[] var1, int var2) throws NotFoundException {
      recordPattern(var0, var2, var1);
      float var3 = 0.25F;
      int var6 = -1;
      var2 = 0;

      while(true) {
         int[][] var7 = CODE_PATTERNS;
         if (var2 >= var7.length) {
            if (var6 >= 0) {
               return var6;
            }

            throw NotFoundException.getNotFoundInstance();
         }

         float var5 = patternMatchVariance(var1, var7[var2], 0.7F);
         float var4 = var3;
         if (var5 < var3) {
            var6 = var2;
            var4 = var5;
         }

         ++var2;
         var3 = var4;
      }
   }

   private static int[] findStartPattern(BitArray var0) throws NotFoundException {
      int var9 = var0.getSize();
      int var6 = var0.getNextSet(0);
      int[] var11 = new int[6];
      int var4 = var6;
      boolean var10 = false;

      int var5;
      for(int var7 = 0; var6 < var9; var7 = var5) {
         if (var0.get(var6) != var10) {
            int var10002 = var11[var7]++;
            var5 = var7;
         } else {
            if (var7 == 5) {
               float var1 = 0.25F;
               var5 = 103;

               float var2;
               int var8;
               for(var8 = -1; var5 <= 105; var1 = var2) {
                  float var3 = patternMatchVariance(var11, CODE_PATTERNS[var5], 0.7F);
                  var2 = var1;
                  if (var3 < var1) {
                     var8 = var5;
                     var2 = var3;
                  }

                  ++var5;
               }

               if (var8 >= 0 && var0.isRange(Math.max(0, var4 - (var6 - var4) / 2), var4, false)) {
                  return new int[]{var4, var6, var8};
               }

               var4 += var11[0] + var11[1];
               var5 = var7 - 1;
               System.arraycopy(var11, 2, var11, 0, var5);
               var11[var5] = 0;
               var11[var7] = 0;
               var5 = var7 - 1;
            } else {
               var5 = var7 + 1;
            }

            var11[var5] = 1;
            var10 ^= true;
         }

         ++var6;
      }

      throw NotFoundException.getNotFoundInstance();
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException, FormatException, ChecksumException {
      boolean var13 = false;
      boolean var20;
      if (var3 != null && var3.containsKey(DecodeHintType.ASSUME_GS1)) {
         var20 = true;
      } else {
         var20 = false;
      }

      int[] var27 = findStartPattern(var2);
      int var10 = var27[2];
      ArrayList var25 = new ArrayList(20);
      var25.add((byte)var10);
      int var8;
      switch (var10) {
         case 103:
            var8 = 101;
            break;
         case 104:
            var8 = 100;
            break;
         case 105:
            var8 = 99;
            break;
         default:
            throw FormatException.getFormatInstance();
      }

      StringBuilder var29 = new StringBuilder(20);
      int var16 = var27[0];
      int var11 = var27[1];
      int[] var26 = new int[6];
      boolean var15 = false;
      boolean var12 = false;
      boolean var19 = true;
      boolean var21 = false;
      int var14 = 0;
      int var9 = 0;
      int var18 = 0;
      byte var17 = (byte)var8;

      boolean var31;
      int var34;
      int var37;
      for(var31 = var19; !var12; var18 = var37) {
         int var24 = decodeCode(var2, var26, var11);
         var25.add((byte)var24);
         if (var24 != 106) {
            var31 = true;
         }

         int var23 = var10;
         int var22 = var9;
         if (var24 != 106) {
            var22 = var9 + 1;
            var23 = var10 + var22 * var24;
         }

         var16 = var11;

         for(var9 = 0; var9 < 6; ++var9) {
            var16 += var26[var9];
         }

         switch (var24) {
            case 103:
            case 104:
            case 105:
               throw FormatException.getFormatInstance();
            default:
               boolean var32;
               byte var35;
               boolean var36;
               label245: {
                  label244: {
                     boolean var33;
                     label243: {
                        label242: {
                           label241: {
                              label272: {
                                 label238: {
                                    label237: {
                                       label236: {
                                          label235: {
                                             label234: {
                                                label233: {
                                                   label232: {
                                                      switch (var17) {
                                                         case 99:
                                                            if (var24 < 100) {
                                                               if (var24 < 10) {
                                                                  var29.append('0');
                                                               }

                                                               var29.append(var24);
                                                            } else {
                                                               var32 = var31;
                                                               if (var24 != 106) {
                                                                  var32 = false;
                                                               }

                                                               if (var24 == 106) {
                                                                  var31 = false;
                                                                  var36 = true;
                                                                  var35 = var17;
                                                                  break label245;
                                                               }

                                                               switch (var24) {
                                                                  case 100:
                                                                     var33 = false;
                                                                     break label241;
                                                                  case 101:
                                                                     var33 = false;
                                                                     break label243;
                                                                  case 102:
                                                                     var31 = var32;
                                                                     if (var20) {
                                                                        if (var29.length() == 0) {
                                                                           var29.append("]C1");
                                                                           var31 = var32;
                                                                        } else {
                                                                           var29.append('\u001d');
                                                                           var31 = var32;
                                                                        }
                                                                     }
                                                                     break label272;
                                                                  default:
                                                                     var31 = var32;
                                                               }
                                                            }
                                                            break label272;
                                                         case 100:
                                                            if (var24 < 96) {
                                                               if (var15 == var13) {
                                                                  var29.append((char)(var24 + 32));
                                                               } else {
                                                                  var29.append((char)(var24 + 32 + 128));
                                                               }
                                                               break label237;
                                                            }

                                                            if (var24 != 106) {
                                                               var31 = false;
                                                            }

                                                            var32 = var31;
                                                            if (var24 != 106) {
                                                               var19 = var31;
                                                               var33 = var12;
                                                               var32 = var31;
                                                               switch (var24) {
                                                                  case 96:
                                                                  case 97:
                                                                     break label234;
                                                                  case 98:
                                                                     var33 = true;
                                                                     break label235;
                                                                  case 99:
                                                                     break label244;
                                                                  case 100:
                                                                     if (!var13 && var15) {
                                                                        break label233;
                                                                     }

                                                                     var32 = var31;
                                                                     if (!var13) {
                                                                        break label236;
                                                                     }

                                                                     var32 = var31;
                                                                     if (!var15) {
                                                                        break label236;
                                                                     }
                                                                     break label232;
                                                                  case 101:
                                                                     var33 = false;
                                                                     break label235;
                                                                  case 102:
                                                                     var33 = var12;
                                                                     var32 = var31;
                                                                     if (var20) {
                                                                        if (var29.length() == 0) {
                                                                           var29.append("]C1");
                                                                           var33 = var12;
                                                                           var32 = var31;
                                                                        } else {
                                                                           var29.append('\u001d');
                                                                           var33 = var12;
                                                                           var32 = var31;
                                                                        }
                                                                     }
                                                                     break label234;
                                                                  default:
                                                                     var33 = var12;
                                                                     var32 = var31;
                                                                     break label234;
                                                               }
                                                            }
                                                            break;
                                                         case 101:
                                                            if (var24 < 64) {
                                                               if (var15 == var13) {
                                                                  var29.append((char)(var24 + 32));
                                                               } else {
                                                                  var29.append((char)(var24 + 32 + 128));
                                                               }
                                                               break label237;
                                                            }

                                                            if (var24 < 96) {
                                                               if (var15 == var13) {
                                                                  var29.append((char)(var24 - 64));
                                                               } else {
                                                                  var29.append((char)(var24 + 64));
                                                               }
                                                               break label237;
                                                            }

                                                            if (var24 != 106) {
                                                               var31 = false;
                                                            }

                                                            var32 = var31;
                                                            if (var24 != 106) {
                                                               var19 = var31;
                                                               var33 = var12;
                                                               var32 = var31;
                                                               switch (var24) {
                                                                  case 96:
                                                                  case 97:
                                                                     break label234;
                                                                  case 98:
                                                                     var33 = true;
                                                                     break label238;
                                                                  case 99:
                                                                     break label244;
                                                                  case 100:
                                                                     var33 = false;
                                                                     break label238;
                                                                  case 101:
                                                                     if (!var13 && var15) {
                                                                        break label233;
                                                                     }

                                                                     var32 = var31;
                                                                     if (!var13) {
                                                                        break label236;
                                                                     }

                                                                     var32 = var31;
                                                                     if (!var15) {
                                                                        break label236;
                                                                     }
                                                                     break label232;
                                                                  case 102:
                                                                     var33 = var12;
                                                                     var32 = var31;
                                                                     if (var20) {
                                                                        if (var29.length() == 0) {
                                                                           var29.append("]C1");
                                                                           var33 = var12;
                                                                           var32 = var31;
                                                                        } else {
                                                                           var29.append('\u001d');
                                                                           var33 = var12;
                                                                           var32 = var31;
                                                                        }
                                                                     }
                                                                     break label234;
                                                                  default:
                                                                     var33 = var12;
                                                                     var32 = var31;
                                                                     break label234;
                                                               }
                                                            }
                                                            break;
                                                         default:
                                                            break label272;
                                                      }

                                                      var33 = true;
                                                      break label234;
                                                   }

                                                   var13 = false;
                                                   break label237;
                                                }

                                                var13 = true;
                                                break label237;
                                             }

                                             var12 = var33;
                                             var33 = var15;
                                             break label242;
                                          }

                                          var32 = var31;
                                          break label243;
                                       }

                                       var33 = true;
                                       break label242;
                                    }

                                    var33 = false;
                                    var32 = var31;
                                    break label242;
                                 }

                                 var32 = var31;
                                 break label241;
                              }

                              var19 = false;
                              var32 = var31;
                              var36 = var12;
                              var35 = var17;
                              var31 = var19;
                              break label245;
                           }

                           var17 = 100;
                           var31 = var33;
                           var35 = var17;
                           var36 = var12;
                           break label245;
                        }

                        var31 = false;
                        var15 = var33;
                        var35 = var17;
                        var36 = var12;
                        break label245;
                     }

                     var17 = 101;
                     var31 = var33;
                     var35 = var17;
                     var36 = var12;
                     break label245;
                  }

                  var31 = false;
                  var35 = 99;
                  var36 = var12;
                  var32 = var19;
               }

               var34 = var35;
               if (var21) {
                  if (var35 == 101) {
                     var34 = 100;
                  } else {
                     var34 = 101;
                  }
               }

               var21 = var31;
               var8 = var11;
               var11 = var16;
               var37 = var14;
               var14 = var24;
               var10 = var23;
               var16 = var8;
               var17 = (byte)var34;
               var12 = var36;
               var31 = var32;
               var9 = var22;
         }
      }

      var34 = var2.getNextUnset(var11);
      if (!var2.isRange(var34, Math.min(var2.getSize(), (var34 - var16) / 2 + var34), false)) {
         throw NotFoundException.getNotFoundInstance();
      } else if ((var10 - var9 * var18) % 103 != var18) {
         throw ChecksumException.getChecksumInstance();
      } else {
         var9 = var29.length();
         if (var9 == 0) {
            throw NotFoundException.getNotFoundInstance();
         } else {
            if (var9 > 0 && var31) {
               if (var17 == 99) {
                  var29.delete(var9 - 2, var9);
               } else {
                  var29.delete(var9 - 1, var9);
               }
            }

            float var4 = (float)(var27[1] + var27[0]) / 2.0F;
            float var5 = (float)var16;
            float var6 = (float)(var11 - var16) / 2.0F;
            var9 = var25.size();
            byte[] var28 = new byte[var9];

            for(var8 = 0; var8 < var9; ++var8) {
               var28[var8] = (Byte)var25.get(var8);
            }

            String var40 = var29.toString();
            float var7 = (float)var1;
            ResultPoint var39 = new ResultPoint(var4, var7);
            ResultPoint var38 = new ResultPoint(var5 + var6, var7);
            BarcodeFormat var30 = BarcodeFormat.CODE_128;
            return new Result(var40, var28, new ResultPoint[]{var39, var38}, var30);
         }
      }
   }
}
