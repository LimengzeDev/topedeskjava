package io.netty.handler.codec.compression;

final class Bzip2DivSufSort {
   private static final int BUCKET_A_SIZE = 256;
   private static final int BUCKET_B_SIZE = 65536;
   private static final int INSERTIONSORT_THRESHOLD = 8;
   private static final int[] LOG_2_TABLE = new int[]{-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
   private static final int SS_BLOCKSIZE = 1024;
   private static final int STACK_SIZE = 64;
   private final int[] SA;
   private final byte[] T;
   private final int n;

   Bzip2DivSufSort(byte[] var1, int[] var2, int var3) {
      this.T = var1;
      this.SA = var2;
      this.n = var3;
   }

   private static int BUCKET_B(int var0, int var1) {
      return var0 | var1 << 8;
   }

   private static int BUCKET_BSTAR(int var0, int var1) {
      return var0 << 8 | var1;
   }

   private int constructBWT(int[] var1, int[] var2) {
      byte[] var15 = this.T;
      int[] var16 = this.SA;
      int var13 = this.n;
      int var10 = 0;
      int var7 = 254;
      int var3 = 0;

      int var4;
      int var5;
      int var6;
      int var8;
      int var9;
      int var11;
      int var12;
      for(var4 = 0; var7 >= 0; var3 = var5) {
         var3 = var7 + 1;
         var12 = var2[BUCKET_BSTAR(var7, var3)];
         var8 = var1[var3];
         var4 = 0;

         for(var3 = -1; var12 <= var8; var3 = var9) {
            int var14 = var16[var8];
            if (var14 >= 0) {
               var5 = var14 - 1;
               var6 = var5;
               if (var5 < 0) {
                  var6 = var13 - 1;
               }

               var11 = var15[var6] & 255;
               var5 = var4;
               var9 = var3;
               if (var11 <= var7) {
                  var16[var8] = ~var14;
                  var5 = var6;
                  if (var6 > 0) {
                     var5 = var6;
                     if ((var15[var6 - 1] & 255) > var11) {
                        var5 = ~var6;
                     }
                  }

                  if (var3 == var11) {
                     --var4;
                     var16[var4] = var5;
                     var5 = var4;
                     var9 = var3;
                  } else {
                     if (var3 >= 0) {
                        var2[BUCKET_B(var3, var7)] = var4;
                     }

                     var3 = var2[BUCKET_B(var11, var7)] - 1;
                     var16[var3] = var5;
                     var9 = var11;
                     var5 = var3;
                  }
               }
            } else {
               var16[var8] = ~var14;
               var9 = var3;
               var5 = var4;
            }

            --var8;
            var4 = var5;
         }

         --var7;
         var5 = var4;
         var4 = var3;
      }

      var6 = -1;
      var7 = var4;
      var8 = var3;

      for(var3 = var10; var3 < var13; var7 = var9) {
         var11 = var16[var3];
         if (var11 >= 0) {
            var4 = var11 - 1;
            var5 = var4;
            if (var4 < 0) {
               var5 = var13 - 1;
            }

            var12 = var15[var5] & 255;
            var10 = var11;
            var4 = var8;
            var9 = var7;
            if (var12 >= (var15[var5 + 1] & 255)) {
               var4 = var5;
               if (var5 > 0) {
                  var4 = var5;
                  if ((var15[var5 - 1] & 255) < var12) {
                     var4 = ~var5;
                  }
               }

               if (var12 == var7) {
                  var5 = var8 + 1;
                  var16[var5] = var4;
                  var10 = var11;
                  var4 = var5;
                  var9 = var7;
               } else {
                  if (var7 != -1) {
                     var1[var7] = var8;
                  }

                  var5 = var1[var12] + 1;
                  var16[var5] = var4;
                  var9 = var12;
                  var10 = var11;
                  var4 = var5;
               }
            }
         } else {
            var10 = ~var11;
            var9 = var7;
            var4 = var8;
         }

         if (var10 == 0) {
            var16[var3] = var15[var13 - 1];
            var6 = var3;
         } else {
            var16[var3] = var15[var10 - 1];
         }

         ++var3;
         var8 = var4;
      }

      return var6;
   }

   private static int getIDX(int var0) {
      if (var0 < 0) {
         var0 = ~var0;
      }

      return var0;
   }

   private void lsIntroSort(int var1, int var2, int var3, int var4, int var5) {
      int[] var26 = this.SA;
      StackEntry[] var27 = new StackEntry[64];
      int var7 = trLog(var5 - var4);
      int var6 = 0;
      int var8 = 0;

      while(true) {
         while(true) {
            int var9 = var5 - var4;
            StackEntry var28;
            if (var9 <= 8) {
               if (1 < var9) {
                  this.trInsertionSort(var1, var2, var3, var4, var5);
                  this.lsUpdateGroup(var1, var4, var5);
               } else if (var9 == 1) {
                  var26[var4] = -1;
               }

               if (var6 == 0) {
                  return;
               }

               --var6;
               var28 = var27[var6];
               var4 = var28.a;
               var5 = var28.b;
               var7 = var28.c;
            } else {
               int var24 = var7 - 1;
               if (var7 == 0) {
                  this.trHeapSort(var1, var2, var3, var4, var9);
                  var7 = var5 - 1;

                  while(var4 < var7) {
                     var8 = this.trGetC(var1, var2, var3, var26[var7]);
                     --var7;

                     while(var4 <= var7 && this.trGetC(var1, var2, var3, var26[var7]) == var8) {
                        var26[var7] = ~var26[var7];
                        --var7;
                     }
                  }

                  this.lsUpdateGroup(var1, var4, var5);
                  if (var6 == 0) {
                     return;
                  }

                  --var6;
                  var28 = var27[var6];
                  var4 = var28.a;
                  var5 = var28.b;
                  var7 = var28.c;
               } else {
                  swapElements(var26, var4, var26, this.trPivot(var1, var2, var3, var4, var5));
                  int var25 = this.trGetC(var1, var2, var3, var26[var4]);

                  for(var7 = var4 + 1; var7 < var5; var8 = var9) {
                     var9 = this.trGetC(var1, var2, var3, var26[var7]);
                     var8 = var9;
                     if (var9 != var25) {
                        break;
                     }

                     ++var7;
                  }

                  int var10;
                  int var11;
                  int var12;
                  if (var7 < var5 && var8 < var25) {
                     var9 = var7;
                     var11 = var7;

                     while(true) {
                        var7 = var11 + 1;
                        var11 = var7;
                        var12 = var9;
                        if (var7 >= var5) {
                           break;
                        }

                        var10 = this.trGetC(var1, var2, var3, var26[var7]);
                        var11 = var7;
                        var12 = var9;
                        var8 = var10;
                        if (var10 > var25) {
                           break;
                        }

                        var11 = var7;
                        var8 = var10;
                        if (var10 == var25) {
                           swapElements(var26, var7, var26, var9);
                           ++var9;
                           var11 = var7;
                           var8 = var10;
                        }
                     }
                  } else {
                     var12 = var7;
                     var11 = var7;
                  }

                  for(var7 = var5 - 1; var11 < var7; var8 = var9) {
                     var9 = this.trGetC(var1, var2, var3, var26[var7]);
                     var8 = var9;
                     if (var9 != var25) {
                        break;
                     }

                     --var7;
                  }

                  int var13;
                  int var14;
                  int var15;
                  int var19;
                  int var20;
                  int var21;
                  int var22;
                  if (var11 < var7) {
                     if (var8 > var25) {
                        var13 = var7;
                        var9 = var7;
                        var7 = var8;

                        while(true) {
                           var15 = var9 - 1;
                           var22 = var11;
                           var9 = var12;
                           var21 = var15;
                           var10 = var13;
                           var20 = var4;
                           var19 = var5;
                           var8 = var6;
                           if (var11 >= var15) {
                              break;
                           }

                           var14 = this.trGetC(var1, var2, var3, var26[var15]);
                           var22 = var11;
                           var9 = var12;
                           var7 = var14;
                           var21 = var15;
                           var10 = var13;
                           var20 = var4;
                           var19 = var5;
                           var8 = var6;
                           if (var14 < var25) {
                              break;
                           }

                           var7 = var14;
                           var9 = var15;
                           if (var14 == var25) {
                              swapElements(var26, var15, var26, var13);
                              --var13;
                              var7 = var14;
                              var9 = var15;
                           }
                        }

                        var11 = var7;
                        var7 = var22;
                        var12 = var9;
                        var9 = var21;
                        var4 = var20;
                        var5 = var19;
                        var6 = var8;
                        var8 = var11;
                     } else {
                        var10 = var7;
                        var9 = var7;
                        var7 = var11;
                     }
                  } else {
                     var10 = var7;
                     var9 = var7;
                     var7 = var11;
                  }

                  while(true) {
                     while(var7 < var9) {
                        swapElements(var26, var7, var26, var9);
                        var19 = var8;
                        var8 = var12;
                        var13 = var7;

                        int var16;
                        int var17;
                        while(true) {
                           ++var13;
                           var11 = var8;
                           var7 = var9;
                           var17 = var10;
                           var14 = var4;
                           var16 = var5;
                           var15 = var6;
                           if (var13 >= var9) {
                              break;
                           }

                           var11 = this.trGetC(var1, var2, var3, var26[var13]);
                           var19 = var11;
                           var7 = var9;
                           if (var11 > var25) {
                              var15 = var6;
                              var16 = var5;
                              var14 = var4;
                              var17 = var10;
                              var11 = var8;
                              break;
                           }

                           var7 = var8;
                           if (var11 == var25) {
                              swapElements(var26, var13, var26, var8);
                              var7 = var8 + 1;
                           }

                           var8 = var7;
                           var19 = var11;
                        }

                        while(true) {
                           int var18 = var7 - 1;
                           var7 = var13;
                           var12 = var11;
                           var9 = var18;
                           var10 = var17;
                           var4 = var14;
                           var5 = var16;
                           var6 = var15;
                           var8 = var19;
                           if (var13 >= var18) {
                              break;
                           }

                           var4 = this.trGetC(var1, var2, var3, var26[var18]);
                           var9 = var11;
                           var10 = var17;
                           if (var4 < var25) {
                              var11 = var4;
                              var7 = var13;
                              var12 = var9;
                              var9 = var18;
                              var4 = var14;
                              var5 = var16;
                              var6 = var15;
                              var8 = var11;
                              break;
                           }

                           var20 = var11;
                           var19 = var4;
                           var7 = var18;
                           var12 = var17;
                           int var23 = var14;
                           var22 = var16;
                           var21 = var15;
                           if (var4 == var25) {
                              swapElements(var26, var18, var26, var17);
                              var12 = var17 - 1;
                              var20 = var11;
                              var19 = var4;
                              var7 = var18;
                              var23 = var14;
                              var22 = var16;
                              var21 = var15;
                           }

                           var15 = var21;
                           var16 = var22;
                           var14 = var23;
                           var17 = var12;
                           var11 = var20;
                        }
                     }

                     if (var12 > var10) {
                        if (var6 == 0) {
                           return;
                        }

                        --var6;
                        var28 = var27[var6];
                        var4 = var28.a;
                        var5 = var28.b;
                        var7 = var28.c;
                        break;
                     }

                     var11 = var12 - var4;
                     var13 = var7 - var12;
                     var9 = var11;
                     if (var11 > var13) {
                        var9 = var13;
                     }

                     var12 = var7 - var9;

                     for(var11 = var4; var9 > 0; ++var12) {
                        swapElements(var26, var11, var26, var12);
                        --var9;
                        ++var11;
                     }

                     var11 = var10 - (var7 - 1);
                     var9 = var5 - var10 - 1;
                     if (var11 <= var9) {
                        var9 = var11;
                     }

                     for(var10 = var5 - var9; var9 > 0; ++var10) {
                        swapElements(var26, var7, var26, var10);
                        --var9;
                        ++var7;
                     }

                     var7 = var4 + var13;
                     var9 = var5 - var11;

                     for(var10 = var4; var10 < var7; ++var10) {
                        var26[var26[var10] + var1] = var7 - 1;
                     }

                     if (var9 < var5) {
                        for(var10 = var7; var10 < var9; ++var10) {
                           var26[var26[var10] + var1] = var9 - 1;
                        }
                     }

                     if (var9 - var7 == 1) {
                        var26[var7] = -1;
                     }

                     if (var7 - var4 <= var5 - var9) {
                        if (var4 < var7) {
                           var10 = var6 + 1;
                           var27[var6] = new StackEntry(var9, var5, var24, 0);
                           var5 = var7;
                           var6 = var10;
                        } else {
                           var4 = var9;
                        }
                     } else if (var9 < var5) {
                        var10 = var6 + 1;
                        var27[var6] = new StackEntry(var4, var7, var24, 0);
                        var4 = var9;
                        var6 = var10;
                     } else {
                        var5 = var7;
                     }

                     var7 = var24;
                     break;
                  }
               }
            }
         }
      }
   }

   private void lsSort(int var1, int var2, int var3) {
      int[] var9 = this.SA;
      int var6 = var3 + var1;

      while(true) {
         var3 = -var2;
         byte var8 = 0;
         if (var3 >= var9[0]) {
            return;
         }

         var3 = 0;
         int var7 = 0;

         int var4;
         int var5;
         do {
            var4 = var9[var7];
            if (var4 < 0) {
               var5 = var7 - var4;
               var4 += var3;
            } else {
               if (var3 != 0) {
                  var9[var7 + var3] = var3;
                  var3 = 0;
               }

               var5 = var9[var4 + var1] + 1;
               this.lsIntroSort(var1, var6, var1 + var2, var7, var5);
               var4 = var3;
            }

            var3 = var4;
            var7 = var5;
         } while(var5 < var2);

         if (var4 != 0) {
            var9[var5 + var4] = var4;
         }

         var3 = var6 - var1;
         if (var2 < var3) {
            var3 = var8;

            do {
               var4 = var9[var3];
               if (var4 < 0) {
                  var4 = var3 - var4;
               } else {
                  for(var4 = var9[var4 + var1] + 1; var3 < var4; var9[var9[var3] + var1] = var3++) {
                  }
               }

               var3 = var4;
            } while(var4 < var2);

            return;
         }

         var6 += var3;
      }
   }

   private void lsUpdateGroup(int var1, int var2, int var3) {
      int[] var6 = this.SA;

      int var5;
      for(int var4 = var2; var4 < var3; var4 = var5 + 1) {
         var2 = var4;
         if (var6[var4] >= 0) {
            var5 = var4;

            do {
               var6[var6[var5] + var1] = var5;
               var2 = var5 + 1;
               if (var2 >= var3) {
                  break;
               }

               var5 = var2;
            } while(var6[var2] >= 0);

            var6[var4] = var4 - var2;
            if (var3 <= var2) {
               break;
            }
         }

         var4 = var2;

         do {
            var6[var4] = ~var6[var4];
            var5 = var4 + 1;
            var4 = var5;
         } while(var6[var5] < 0);

         do {
            var6[var6[var2] + var1] = var5;
            var4 = var2 + 1;
            var2 = var4;
         } while(var4 <= var5);
      }

   }

   private int sortTypeBstar(int[] var1, int[] var2) {
      byte[] var18 = this.T;
      int[] var17 = this.SA;
      int var9 = this.n;
      int[] var16 = new int[256];
      int var3 = 1;

      int var4;
      boolean var8;
      while(true) {
         if (var3 < var9) {
            var4 = var3 - 1;
            if (var18[var4] == var18[var3]) {
               ++var3;
               continue;
            }

            if ((var18[var4] & 255) > (var18[var3] & 255)) {
               var8 = false;
               break;
            }
         }

         var8 = true;
         break;
      }

      int var6 = var9 - 1;
      var4 = var18[var6] & 255;
      var3 = var18[0] & 255;
      int var5;
      int var7;
      int var10;
      int var11;
      int var10002;
      if (var4 >= var3 && (var18[var6] != var18[0] || !var8)) {
         var4 = var9;
         var3 = var6;
      } else {
         if (!var8) {
            var3 = BUCKET_BSTAR(var4, var3);
            var10002 = var2[var3]++;
            var5 = var9 - 1;
            var17[var5] = var6;
         } else {
            var3 = BUCKET_B(var4, var3);
            var10002 = var2[var3]++;
            var5 = var9;
         }

         var7 = var6 - 1;

         while(true) {
            var4 = var5;
            var3 = var7;
            if (var7 < 0) {
               break;
            }

            var10 = var18[var7] & 255;
            var11 = var18[var7 + 1] & 255;
            var4 = var5;
            var3 = var7;
            if (var10 > var11) {
               break;
            }

            var3 = BUCKET_B(var10, var11);
            var10002 = var2[var3]++;
            --var7;
         }
      }

      while(true) {
         do {
            if (var3 < 0) {
               var4 = var9 - var4;
               if (var4 == 0) {
                  for(var3 = 0; var3 < var9; var17[var3] = var3++) {
                  }

                  return 0;
               }

               var5 = 0;
               var3 = -1;

               for(var10 = 0; var5 < 256; var5 = var7) {
                  var7 = var1[var5];
                  var1[var5] = var3 + var10;
                  var3 = var7 + var3 + var2[BUCKET_B(var5, var5)];
                  var7 = var5 + 1;

                  for(var11 = var7; var11 < 256; ++var11) {
                     var10 += var2[BUCKET_BSTAR(var5, var11)];
                     var2[var5 << 8 | var11] = var10;
                     var3 += var2[BUCKET_B(var5, var11)];
                  }
               }

               int var14 = var9 - var4;

               for(var3 = var4 - 2; var3 >= 0; var17[var5] = var3--) {
                  var5 = var17[var14 + var3];
                  var7 = BUCKET_BSTAR(var18[var5] & 255, var18[var5 + 1] & 255);
                  var5 = var2[var7] - 1;
                  var2[var7] = var5;
               }

               var3 = var17[var14 + var4 - 1];
               var5 = BUCKET_BSTAR(var18[var3] & 255, var18[var3 + 1] & 255);
               var3 = var2[var5] - 1;
               var2[var5] = var3;
               var5 = var4 - 1;
               var17[var3] = var5;
               var11 = var9 - var4 * 2;
               if (var11 <= 256) {
                  var11 = 256;
                  var10 = 0;
               } else {
                  var10 = var4;
                  var16 = var17;
               }

               var7 = var4;

               int var12;
               for(var3 = 255; var7 > 0; var3 = var12) {
                  int var13 = var7;
                  var12 = 255;
                  var7 = var3;

                  for(var3 = var13; var7 < var12; var3 = var13) {
                     var13 = var2[BUCKET_BSTAR(var7, var12)];
                     if (1 < var3 - var13) {
                        boolean var15;
                        if (var17[var13] == var5) {
                           var15 = true;
                        } else {
                           var15 = false;
                        }

                        this.subStringSort(var14, var13, var3, var16, var10, var11, 2, var15, var9);
                     }

                     --var12;
                  }

                  var12 = var7 - 1;
                  var7 = var3;
               }

               for(var7 = var5; var7 >= 0; var7 = var9 - 1) {
                  var3 = var7;
                  if (var17[var7] >= 0) {
                     var9 = var7;

                     do {
                        var17[var4 + var17[var9]] = var9;
                        var3 = var9 - 1;
                        if (var3 < 0) {
                           break;
                        }

                        var9 = var3;
                     } while(var17[var3] >= 0);

                     var17[var3 + 1] = var3 - var7;
                     if (var3 <= 0) {
                        break;
                     }
                  }

                  var7 = var3;

                  do {
                     var9 = ~var17[var7];
                     var17[var7] = var9;
                     var17[var4 + var9] = var3;
                     var9 = var7 - 1;
                     var7 = var9;
                  } while(var17[var9] < 0);

                  var17[var4 + var17[var9]] = var3;
               }

               this.trSort(var4, var4, 1);
               int var19;
               if ((var18[var6] & 255) >= (var18[0] & 255) && (var18[var6] != var18[0] || !var8)) {
                  var7 = var4;
                  var3 = var6;
               } else {
                  if (!var8) {
                     var19 = var4 - 1;
                     var17[var17[var4 + var19]] = var6;
                  } else {
                     var19 = var4;
                  }

                  var9 = var6 - 1;

                  while(true) {
                     var3 = var9;
                     var7 = var19;
                     if (var9 < 0) {
                        break;
                     }

                     var3 = var9;
                     var7 = var19;
                     if ((var18[var9] & 255) > (var18[var9 + 1] & 255)) {
                        break;
                     }

                     --var9;
                  }
               }

               while(true) {
                  do {
                     if (var3 < 0) {
                        var7 = var5;

                        for(var5 = 255; var5 >= 0; var6 = var3) {
                           short var20 = 255;
                           var3 = var6;
                           var6 = var7;

                           for(var7 = var20; var5 < var7; --var7) {
                              var9 = var2[BUCKET_B(var5, var7)];
                              var2[BUCKET_B(var5, var7)] = var3 + 1;
                              var19 = var2[BUCKET_BSTAR(var5, var7)];

                              for(var3 -= var9; var19 <= var6; --var6) {
                                 var17[var3] = var17[var6];
                                 --var3;
                              }
                           }

                           var7 = var2[BUCKET_B(var5, var5)];
                           var2[BUCKET_B(var5, var5)] = var3 + 1;
                           if (var5 < 255) {
                              var2[BUCKET_BSTAR(var5, var5 + 1)] = var3 - var7 + 1;
                           }

                           var3 = var1[var5];
                           --var5;
                           var7 = var6;
                        }

                        return var4;
                     }

                     while(true) {
                        var19 = var3 - 1;
                        if (var19 < 0 || (var18[var19] & 255) < (var18[var19 + 1] & 255)) {
                           var3 = var19;
                           break;
                        }

                        var3 = var19;
                     }
                  } while(var19 < 0);

                  var9 = var7 - 1;
                  var17[var17[var4 + var9]] = var19;

                  while(true) {
                     --var19;
                     var3 = var19;
                     var7 = var9;
                     if (var19 < 0) {
                        break;
                     }

                     var3 = var19;
                     var7 = var9;
                     if ((var18[var19] & 255) > (var18[var19 + 1] & 255)) {
                        break;
                     }
                  }
               }
            }

            do {
               var5 = var18[var3] & 255;
               var10002 = var1[var5]++;
               var5 = var3 - 1;
               if (var5 < 0) {
                  break;
               }

               var3 = var5;
            } while((var18[var5] & 255) >= (var18[var5 + 1] & 255));

            var3 = var5;
         } while(var5 < 0);

         var3 = BUCKET_BSTAR(var18[var5] & 255, var18[var5 + 1] & 255);
         var10002 = var2[var3]++;
         var7 = var4 - 1;
         var17[var7] = var5;

         while(true) {
            --var5;
            var4 = var7;
            var3 = var5;
            if (var5 < 0) {
               break;
            }

            var10 = var18[var5] & 255;
            var11 = var18[var5 + 1] & 255;
            var4 = var7;
            var3 = var5;
            if (var10 > var11) {
               break;
            }

            var3 = BUCKET_B(var10, var11);
            var10002 = var2[var3]++;
         }
      }
   }

   private static void ssBlockSwap(int[] var0, int var1, int[] var2, int var3, int var4) {
      while(var4 > 0) {
         swapElements(var0, var1, var2, var3);
         --var4;
         ++var1;
         ++var3;
      }

   }

   private int ssCompare(int var1, int var2, int var3) {
      int[] var8 = this.SA;
      byte[] var7 = this.T;
      int var6 = var8[var1 + 1] + 2;
      int var5 = var8[var2 + 1] + 2;
      int var4 = var8[var1] + var3;
      var1 = var3 + var8[var2];

      for(var2 = var4; var2 < var6 && var1 < var5 && var7[var2] == var7[var1]; ++var1) {
         ++var2;
      }

      if (var2 < var6) {
         if (var1 < var5) {
            var1 = (var7[var2] & 255) - (var7[var1] & 255);
         } else {
            var1 = 1;
         }
      } else if (var1 < var5) {
         var1 = -1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   private int ssCompareLast(int var1, int var2, int var3, int var4, int var5) {
      int[] var9 = this.SA;
      byte[] var10 = this.T;
      int var7 = var9[var2] + var4;
      var2 = var4 + var9[var3];
      byte var11 = 1;
      byte var6 = 1;
      int var8 = var9[var3 + 1] + 2;

      for(var3 = var7; var3 < var5 && var2 < var8 && var10[var3] == var10[var2]; ++var2) {
         ++var3;
      }

      if (var3 < var5) {
         var1 = var6;
         if (var2 < var8) {
            var1 = (var10[var3] & 255) - (var10[var2] & 255);
         }

         return var1;
      } else if (var2 == var8) {
         return 1;
      } else {
         var3 %= var5;

         for(var1 = var9[var1] + 2; var3 < var1 && var2 < var8 && var10[var3] == var10[var2]; ++var2) {
            ++var3;
         }

         if (var3 < var1) {
            var1 = var11;
            if (var2 < var8) {
               var1 = (var10[var3] & 255) - (var10[var2] & 255);
            }
         } else if (var2 < var8) {
            var1 = -1;
         } else {
            var1 = 0;
         }

         return var1;
      }
   }

   private void ssFixdown(int var1, int var2, int var3, int var4, int var5) {
      int[] var14 = this.SA;
      byte[] var13 = this.T;
      int var12 = var14[var3 + var4];
      byte var11 = var13[var14[var2 + var12] + var1];
      int var6 = var4;

      while(true) {
         var4 = var6 * 2 + 1;
         if (var4 >= var5) {
            break;
         }

         int var10 = var4 + 1;
         int var9 = var13[var14[var14[var3 + var4] + var2] + var1] & 255;
         int var8 = var13[var14[var14[var3 + var10] + var2] + var1] & 255;
         int var7 = var9;
         if (var9 < var8) {
            var4 = var10;
            var7 = var8;
         }

         if (var7 <= (var11 & 255)) {
            break;
         }

         var14[var6 + var3] = var14[var3 + var4];
         var6 = var4;
      }

      var14[var3 + var6] = var12;
   }

   private void ssHeapSort(int var1, int var2, int var3, int var4) {
      int[] var9 = this.SA;
      byte[] var10 = this.T;
      int var6 = var4 % 2;
      int var5;
      if (var6 == 0) {
         --var4;
         var5 = var4 / 2 + var3;
         byte var7 = var10[var9[var9[var5] + var2] + var1];
         int var8 = var3 + var4;
         if ((var7 & 255) < (var10[var9[var9[var8] + var2] + var1] & 255)) {
            swapElements(var9, var8, var9, var5);
         }
      }

      for(var5 = var4 / 2 - 1; var5 >= 0; --var5) {
         this.ssFixdown(var1, var2, var3, var5, var4);
      }

      if (var6 == 0) {
         swapElements(var9, var3, var9, var3 + var4);
         this.ssFixdown(var1, var2, var3, 0, var4);
      }

      --var4;

      while(var4 > 0) {
         var6 = var9[var3];
         var5 = var3 + var4;
         var9[var3] = var9[var5];
         this.ssFixdown(var1, var2, var3, 0, var4);
         var9[var5] = var6;
         --var4;
      }

   }

   private void ssInsertionSort(int var1, int var2, int var3, int var4) {
      int[] var10 = this.SA;

      for(int var7 = var3 - 2; var2 <= var7; --var7) {
         int var8 = var10[var7];
         int var5 = var7 + 1;

         int var6;
         int var9;
         do {
            var9 = this.ssCompare(var1 + var8, var10[var5] + var1, var4);
            var6 = var5;
            if (var9 <= 0) {
               break;
            }

            do {
               var10[var5 - 1] = var10[var5];
               var6 = var5 + 1;
               if (var6 >= var3) {
                  break;
               }

               var5 = var6;
            } while(var10[var6] < 0);

            var5 = var6;
         } while(var3 > var6);

         if (var9 == 0) {
            var10[var6] = ~var10[var6];
         }

         var10[var6 - 1] = var8;
      }

   }

   private static int ssLog(int var0) {
      if (('\uff00' & var0) != 0) {
         var0 = LOG_2_TABLE[var0 >> 8 & 255] + 8;
      } else {
         var0 = LOG_2_TABLE[var0 & 255];
      }

      return var0;
   }

   private int ssMedian3(int var1, int var2, int var3, int var4, int var5) {
      int[] var10 = this.SA;
      byte[] var9 = this.T;
      int var7 = var9[var10[var10[var3] + var2] + var1] & 255;
      int var6 = var9[var10[var10[var4] + var2] + var1] & 255;
      int var8 = var9[var1 + var10[var2 + var10[var5]]] & 255;
      if (var7 > var6) {
         var2 = var7;
      } else {
         var1 = var4;
         var2 = var6;
         var4 = var3;
         var3 = var1;
         var6 = var7;
      }

      if (var2 > var8) {
         return var6 > var8 ? var4 : var5;
      } else {
         return var3;
      }
   }

   private int ssMedian5(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var14 = this.SA;
      byte[] var13 = this.T;
      int var10 = var13[var14[var14[var3] + var2] + var1] & 255;
      int var9 = var13[var14[var14[var4] + var2] + var1] & 255;
      int var8 = var13[var14[var14[var5] + var2] + var1] & 255;
      int var11 = var13[var14[var14[var6] + var2] + var1] & 255;
      int var12 = var13[var14[var14[var7] + var2] + var1] & 255;
      if (var9 > var8) {
         var2 = var9;
         var1 = var4;
         var9 = var5;
      } else {
         var2 = var8;
         var8 = var9;
         var1 = var5;
         var9 = var4;
      }

      if (var11 > var12) {
         var5 = var11;
         var4 = var6;
         var6 = var12;
      } else {
         var5 = var12;
         var12 = var6;
         var4 = var7;
         var6 = var11;
         var7 = var12;
      }

      if (var8 > var6) {
         var7 = var4;
         var6 = var2;
         var2 = var5;
         var4 = var1;
         var1 = var7;
         var5 = var6;
      } else {
         var8 = var6;
         var9 = var7;
      }

      if (var10 > var2) {
         var6 = var1;
         var1 = var10;
      } else {
         var6 = var2;
         var2 = var10;
         var7 = var1;
         var1 = var6;
         var6 = var3;
         var3 = var7;
      }

      if (var2 > var8) {
         var3 = var4;
         var9 = var6;
         var8 = var2;
      } else {
         var5 = var1;
      }

      return var5 > var8 ? var9 : var3;
   }

   private void ssMerge(int var1, int var2, int var3, int var4, int[] var5, int var6, int var7, int var8) {
      int[] var18 = this.SA;
      StackEntry[] var17 = new StackEntry[64];
      int var10 = var2;
      var2 = var3;
      var3 = var4;
      int var9 = 0;
      var4 = 0;

      while(true) {
         while(true) {
            int var13 = var3;
            var3 -= var2;
            int var11;
            StackEntry var19;
            if (var3 <= var7) {
               if (var10 < var2 && var2 < var13) {
                  this.ssMergeBackward(var1, var5, var6, var10, var2, var13, var8);
               }

               if ((var9 & 1) != 0) {
                  this.ssMergeCheckEqual(var1, var8, var10);
               }

               if ((var9 & 2) != 0) {
                  this.ssMergeCheckEqual(var1, var8, var13);
               }

               if (var4 == 0) {
                  return;
               }

               --var4;
               var19 = var17[var4];
               var9 = var19.a;
               var2 = var19.b;
               var3 = var19.c;
               var10 = var19.d;
            } else {
               var11 = var2 - var10;
               if (var11 <= var7) {
                  if (var10 < var2) {
                     this.ssMergeForward(var1, var5, var6, var10, var2, var13, var8);
                  }

                  if ((var9 & 1) != 0) {
                     this.ssMergeCheckEqual(var1, var8, var10);
                  }

                  if ((var9 & 2) != 0) {
                     this.ssMergeCheckEqual(var1, var8, var13);
                  }

                  if (var4 == 0) {
                     return;
                  }

                  --var4;
                  var19 = var17[var4];
                  var9 = var19.a;
                  var2 = var19.b;
                  var3 = var19.c;
                  var10 = var19.d;
               } else {
                  int var15 = Math.min(var11, var3);
                  var3 = var15 >> 1;

                  int var12;
                  int var14;
                  for(var12 = 0; var15 > 0; var12 = var14) {
                     var11 = var3;
                     var14 = var12;
                     if (this.ssCompare(getIDX(var18[var2 + var12 + var3]) + var1, getIDX(var18[var2 - var12 - var3 - 1]) + var1, var8) < 0) {
                        var14 = var12 + var3 + 1;
                        var11 = var3 - (var15 & 1 ^ 1);
                     }

                     var3 = var11 >> 1;
                     var15 = var11;
                  }

                  if (var12 > 0) {
                     var15 = var2 - var12;
                     ssBlockSwap(var18, var15, var18, var2, var12);
                     int var16 = var2 + var12;
                     byte var20;
                     if (var16 >= var13) {
                        var11 = var2;
                        var3 = var2;
                        var20 = 0;
                     } else {
                        if (var18[var16] < 0) {
                           for(var3 = var2; var18[var3 - 1] < 0; --var3) {
                           }

                           var18[var16] = ~var18[var16];
                        } else {
                           var3 = var2;
                        }

                        for(var11 = var2; var18[var11] < 0; ++var11) {
                        }

                        var20 = 1;
                     }

                     if (var3 - var10 <= var13 - var11) {
                        var17[var4] = new StackEntry(var11, var16, var13, var20 & 1 | var9 & 2);
                        var9 &= 1;
                        var2 = var15;
                        ++var4;
                     } else {
                        var14 = var20;
                        if (var3 == var2) {
                           var14 = var20;
                           if (var2 == var11) {
                              var14 = var20 << 1;
                           }
                        }

                        var17[var4] = new StackEntry(var10, var15, var3, var9 & 1 | var14 & 2);
                        var9 = var9 & 2 | var14 & 1;
                        var2 = var16;
                        ++var4;
                        var10 = var11;
                        var3 = var13;
                     }
                     continue;
                  }

                  if ((var9 & 1) != 0) {
                     this.ssMergeCheckEqual(var1, var8, var10);
                  }

                  this.ssMergeCheckEqual(var1, var8, var2);
                  if ((var9 & 2) != 0) {
                     this.ssMergeCheckEqual(var1, var8, var13);
                  }

                  if (var4 == 0) {
                     return;
                  }

                  --var4;
                  var19 = var17[var4];
                  var9 = var19.a;
                  var2 = var19.b;
                  var3 = var19.c;
                  var10 = var19.d;
               }
            }

            var11 = var10;
            var10 = var9;
            var9 = var11;
         }
      }
   }

   private void ssMergeBackward(int var1, int[] var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var16 = this.SA;
      int var8 = var6 - var5;
      ssBlockSwap(var2, var3, var16, var5, var8);
      var8 = var3 + var8 - 1;
      int var9;
      int var10;
      if (var2[var8] < 0) {
         var10 = var1 + ~var2[var8];
         var9 = 1;
      } else {
         var10 = var1 + var2[var8];
         var9 = 0;
      }

      int var12 = var5 - 1;
      if (var16[var12] < 0) {
         var9 |= 2;
         var5 = ~var16[var12];
      } else {
         var5 = var16[var12];
      }

      int var11 = var1 + var5;
      var5 = var6 - 1;
      int var15 = var16[var5];
      var6 = var8;
      var8 = var12;

      while(true) {
         while(true) {
            var12 = this.ssCompare(var10, var11, var7);
            int var13;
            if (var12 > 0) {
               var13 = var5;
               var12 = var6;
               var10 = var9;
               if ((var9 & 1) != 0) {
                  var10 = var5;

                  while(true) {
                     var5 = var10 - 1;
                     var16[var10] = var2[var6];
                     var10 = var6 - 1;
                     var2[var6] = var16[var5];
                     if (var2[var10] >= 0) {
                        var6 = var9 ^ 1;
                        var13 = var5;
                        var12 = var10;
                        var10 = var6;
                        break;
                     }

                     var6 = var10;
                     var10 = var5;
                  }
               }

               int var14 = var13 - 1;
               var16[var13] = var2[var12];
               if (var12 <= var3) {
                  var2[var12] = var15;
                  return;
               }

               var6 = var12 - 1;
               var2[var12] = var16[var14];
               if (var2[var6] < 0) {
                  var9 = var10 | 1;
                  var5 = ~var2[var6];
               } else {
                  var5 = var2[var6];
                  var9 = var10;
               }

               var12 = var1 + var5;
               var5 = var14;
               var10 = var12;
            } else if (var12 < 0) {
               var12 = var8;
               var13 = var5;
               var11 = var9;
               if ((var9 & 2) != 0) {
                  var11 = var5;

                  while(true) {
                     var5 = var11 - 1;
                     var16[var11] = var16[var8];
                     var11 = var8 - 1;
                     var16[var8] = var16[var5];
                     if (var16[var11] >= 0) {
                        var8 = var9 ^ 2;
                        var12 = var11;
                        var13 = var5;
                        var11 = var8;
                        break;
                     }

                     var8 = var11;
                     var11 = var5;
                  }
               }

               var5 = var13 - 1;
               var16[var13] = var16[var12];
               var13 = var12 - 1;
               var16[var12] = var16[var5];
               if (var13 < var4) {
                  while(var3 < var6) {
                     var1 = var5 - 1;
                     var16[var5] = var2[var6];
                     var2[var6] = var16[var1];
                     var5 = var1;
                     --var6;
                  }

                  var16[var5] = var2[var6];
                  var2[var6] = var15;
                  return;
               }

               if (var16[var13] < 0) {
                  var9 = var11 | 2;
                  var8 = ~var16[var13];
               } else {
                  var8 = var16[var13];
                  var9 = var11;
               }

               var11 = var1 + var8;
               var8 = var13;
            } else {
               var11 = var5;
               var12 = var6;
               var10 = var9;
               if ((var9 & 1) != 0) {
                  var10 = var5;

                  while(true) {
                     var5 = var10 - 1;
                     var16[var10] = var2[var6];
                     var12 = var6 - 1;
                     var2[var6] = var16[var5];
                     if (var2[var12] >= 0) {
                        var10 = var9 ^ 1;
                        var11 = var5;
                        break;
                     }

                     var6 = var12;
                     var10 = var5;
                  }
               }

               var13 = var11 - 1;
               var16[var11] = ~var2[var12];
               if (var12 <= var3) {
                  var2[var12] = var15;
                  return;
               }

               var9 = var12 - 1;
               var2[var12] = var16[var13];
               var6 = var8;
               var11 = var13;
               var5 = var10;
               if ((var10 & 2) != 0) {
                  while(true) {
                     var5 = var13 - 1;
                     var16[var13] = var16[var8];
                     var6 = var8 - 1;
                     var16[var8] = var16[var5];
                     if (var16[var6] >= 0) {
                        var8 = var10 ^ 2;
                        var11 = var5;
                        var5 = var8;
                        break;
                     }

                     var8 = var6;
                     var13 = var5;
                  }
               }

               var8 = var11 - 1;
               var16[var11] = var16[var6];
               var12 = var6 - 1;
               var16[var6] = var16[var8];
               if (var12 < var4) {
                  while(var3 < var9) {
                     var1 = var8 - 1;
                     var16[var8] = var2[var9];
                     var2[var9] = var16[var1];
                     var8 = var1;
                     --var9;
                  }

                  var16[var8] = var2[var9];
                  var2[var9] = var15;
                  return;
               }

               if (var2[var9] < 0) {
                  var6 = var5 | 1;
                  var5 = var1 + ~var2[var9];
               } else {
                  var10 = var1 + var2[var9];
                  var6 = var5;
                  var5 = var10;
               }

               if (var16[var12] < 0) {
                  var6 |= 2;
                  var10 = ~var16[var12];
               } else {
                  var10 = var16[var12];
               }

               var13 = var1 + var10;
               var11 = var6;
               var10 = var5;
               var5 = var8;
               var8 = var12;
               var6 = var9;
               var9 = var11;
               var11 = var13;
            }
         }
      }
   }

   private void ssMergeCheckEqual(int var1, int var2, int var3) {
      int[] var4 = this.SA;
      if (var4[var3] >= 0 && this.ssCompare(getIDX(var4[var3 - 1]) + var1, var1 + var4[var3], var2) == 0) {
         var4[var3] = ~var4[var3];
      }

   }

   private void ssMergeForward(int var1, int[] var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var12 = this.SA;
      int var8 = var5 - var4;
      int var10 = var3 + var8 - 1;
      ssBlockSwap(var2, var3, var12, var4, var8);
      int var11 = var12[var4];

      while(true) {
         label69:
         while(true) {
            var8 = this.ssCompare(var2[var3] + var1, var12[var5] + var1, var7);
            if (var8 < 0) {
               var8 = var4;

               while(true) {
                  var4 = var8 + 1;
                  var12[var8] = var2[var3];
                  if (var10 <= var3) {
                     var2[var3] = var11;
                     return;
                  }

                  var8 = var3 + 1;
                  var2[var3] = var12[var4];
                  if (var2[var8] >= 0) {
                     var3 = var8;
                     break;
                  }

                  var3 = var8;
                  var8 = var4;
               }
            } else if (var8 > 0) {
               var8 = var4;

               while(true) {
                  var4 = var8 + 1;
                  var12[var8] = var12[var5];
                  var8 = var5 + 1;
                  var12[var5] = var12[var4];
                  if (var6 <= var8) {
                     while(var3 < var10) {
                        var1 = var4 + 1;
                        var12[var4] = var2[var3];
                        var2[var3] = var12[var1];
                        var4 = var1;
                        ++var3;
                     }

                     var12[var4] = var2[var3];
                     var2[var3] = var11;
                     return;
                  }

                  if (var12[var8] >= 0) {
                     var5 = var8;
                     break;
                  }

                  var5 = var8;
                  var8 = var4;
               }
            } else {
               var12[var5] = ~var12[var5];
               int var9 = var4;
               var8 = var3;

               while(true) {
                  var4 = var9 + 1;
                  var12[var9] = var2[var8];
                  if (var10 <= var8) {
                     var2[var8] = var11;
                     return;
                  }

                  var3 = var8 + 1;
                  var2[var8] = var12[var4];
                  if (var2[var3] >= 0) {
                     var8 = var4;

                     while(true) {
                        var4 = var8 + 1;
                        var12[var8] = var12[var5];
                        var8 = var5 + 1;
                        var12[var5] = var12[var4];
                        if (var6 <= var8) {
                           while(var3 < var10) {
                              var1 = var4 + 1;
                              var12[var4] = var2[var3];
                              var2[var3] = var12[var1];
                              ++var3;
                              var4 = var1;
                           }

                           var12[var4] = var2[var3];
                           var2[var3] = var11;
                           return;
                        }

                        if (var12[var8] >= 0) {
                           var5 = var8;
                           continue label69;
                        }

                        var5 = var8;
                        var8 = var4;
                     }
                  }

                  var8 = var3;
                  var9 = var4;
               }
            }
         }
      }
   }

   private void ssMultiKeyIntroSort(int var1, int var2, int var3, int var4) {
      Bzip2DivSufSort var18 = this;
      int[] var19 = this.SA;
      byte[] var21 = this.T;
      StackEntry[] var20 = new StackEntry[64];
      int var5 = ssLog(var3 - var2);
      int var7 = var3;
      int var6 = var4;
      var4 = 0;
      var3 = 0;

      while(true) {
         while(true) {
            int var8 = var7 - var2;
            if (var8 <= 8) {
               if (1 < var8) {
                  var18.ssInsertionSort(var1, var2, var7, var6);
               }

               if (var4 == 0) {
                  return;
               }

               --var4;
               StackEntry var22 = var20[var4];
               var2 = var22.a;
               var7 = var22.b;
               var6 = var22.c;
               var5 = var22.d;
            } else {
               int var11 = var5 - 1;
               if (var5 == 0) {
                  var18.ssHeapSort(var6, var1, var2, var8);
               }

               int var9;
               int var10;
               if (var11 < 0) {
                  var9 = var21[var19[var19[var2] + var1] + var6] & 255;

                  for(var8 = var2++; var2 < var7; var9 = var5) {
                     var3 = var21[var19[var19[var2] + var1] + var6] & 255;
                     var10 = var8;
                     var5 = var9;
                     if (var3 != var9) {
                        if (1 < var2 - var8) {
                           break;
                        }

                        var10 = var2;
                        var5 = var3;
                     }

                     ++var2;
                     var8 = var10;
                  }

                  var5 = var8;
                  if ((var21[var19[var19[var8] + var1] + var6 - 1] & 255) < var9) {
                     var5 = var18.ssSubstringPartition(var1, var8, var2, var6);
                  }

                  label142: {
                     var9 = var2 - var5;
                     var8 = var7 - var2;
                     if (var9 <= var8) {
                        var8 = var4;
                        if (1 >= var9) {
                           break label142;
                        }

                        var20[var4] = new StackEntry(var2, var7, var6, -1);
                        ++var6;
                        var7 = ssLog(var9);
                        var8 = var4 + 1;
                        var4 = var7;
                     } else {
                        if (1 < var8) {
                           var20[var4] = new StackEntry(var5, var2, var6 + 1, ssLog(var9));
                           var8 = var4 + 1;
                           break label142;
                        }

                        ++var6;
                        var7 = ssLog(var9);
                        var8 = var4;
                        var4 = var7;
                     }

                     var7 = var2;
                     var2 = var5;
                     var5 = var4;
                     var4 = var8;
                     continue;
                  }

                  var5 = -1;
                  var4 = var8;
               } else {
                  var5 = var18.ssPivot(var6, var1, var2, var7);
                  int var17 = var21[var19[var19[var5] + var1] + var6] & 255;
                  swapElements(var19, var2, var19, var5);
                  var8 = var2 + 1;
                  var5 = var3;

                  for(var3 = var8; var3 < var7; var5 = var8) {
                     var8 = var21[var19[var19[var3] + var1] + var6] & 255;
                     var5 = var8;
                     if (var8 != var17) {
                        break;
                     }

                     ++var3;
                  }

                  int var12;
                  if (var3 < var7 && var5 < var17) {
                     var9 = var3;
                     var8 = var3;

                     while(true) {
                        var3 = var8 + 1;
                        var8 = var3;
                        var10 = var9;
                        if (var3 >= var7) {
                           break;
                        }

                        var12 = var21[var19[var19[var3] + var1] + var6] & 255;
                        var8 = var3;
                        var10 = var9;
                        var5 = var12;
                        if (var12 > var17) {
                           break;
                        }

                        var8 = var3;
                        var5 = var12;
                        if (var12 == var17) {
                           swapElements(var19, var3, var19, var9);
                           ++var9;
                           var8 = var3;
                           var5 = var12;
                        }
                     }
                  } else {
                     var10 = var3;
                     var8 = var3;
                  }

                  var9 = var7 - 1;
                  var3 = var5;

                  for(var5 = var9; var8 < var5; var3 = var9) {
                     var9 = var21[var19[var19[var5] + var1] + var6] & 255;
                     var3 = var9;
                     if (var9 != var17) {
                        break;
                     }

                     --var5;
                  }

                  int var13;
                  if (var8 < var5 && var3 > var17) {
                     var9 = var3;
                     var3 = var5;
                     var12 = var5;

                     while(true) {
                        --var12;
                        if (var8 >= var12) {
                           var5 = var3;
                           var3 = var9;
                           var9 = var12;
                           break;
                        }

                        var9 = var21[var6 + var19[var1 + var19[var12]]] & 255;
                        if (var9 < var17) {
                           var13 = var9;
                           var5 = var3;
                           var9 = var12;
                           var3 = var13;
                           break;
                        }

                        var5 = var3;
                        if (var9 == var17) {
                           swapElements(var19, var12, var19, var3);
                           var5 = var3 - 1;
                        }

                        var3 = var5;
                     }
                  } else {
                     var9 = var5;
                     var5 = var5;
                  }

                  int var14;
                  while(var8 < var9) {
                     swapElements(var19, var8, var19, var9);
                     var13 = var10;
                     var10 = var8;

                     while(true) {
                        var12 = var10 + 1;
                        if (var12 >= var9) {
                           break;
                        }

                        var8 = var21[var19[var19[var12] + var1] + var6] & 255;
                        var3 = var8;
                        if (var8 > var17) {
                           break;
                        }

                        var10 = var12;
                        var3 = var8;
                        if (var8 == var17) {
                           swapElements(var19, var12, var19, var13);
                           ++var13;
                           var10 = var12;
                           var3 = var8;
                        }
                     }

                     int var16 = var5;

                     while(true) {
                        var14 = var9 - 1;
                        var5 = var16;
                        var8 = var12;
                        var10 = var13;
                        var9 = var14;
                        if (var12 >= var14) {
                           break;
                        }

                        int var15 = var21[var19[var19[var14] + var1] + var6] & 255;
                        var5 = var16;
                        var8 = var12;
                        var10 = var13;
                        var9 = var14;
                        var3 = var15;
                        if (var15 < var17) {
                           break;
                        }

                        var9 = var14;
                        var3 = var15;
                        if (var15 == var17) {
                           swapElements(var19, var14, var19, var16);
                           --var16;
                           var9 = var14;
                           var3 = var15;
                        }
                     }
                  }

                  if (var10 > var5) {
                     if ((var21[var19[var19[var2] + var1] + var6 - 1] & 255) < var17) {
                        var2 = this.ssSubstringPartition(var1, var2, var7, var6);
                        var5 = ssLog(var7 - var2);
                     } else {
                        var5 = var11 + 1;
                     }

                     var18 = this;
                     ++var6;
                  } else {
                     var12 = var10 - var2;
                     var13 = var8 - var10;
                     var9 = var12;
                     if (var12 > var13) {
                        var9 = var13;
                     }

                     var12 = var2;
                     var14 = var8 - var9;
                     var10 = var9;

                     for(var9 = var14; var10 > 0; ++var9) {
                        swapElements(var19, var12, var19, var9);
                        --var10;
                        ++var12;
                     }

                     var10 = var5 - (var8 - 1);
                     var5 = var7 - var5 - 1;
                     if (var10 <= var5) {
                        var5 = var10;
                     }

                     var12 = var7 - var5;
                     var9 = var8;

                     for(var8 = var12; var5 > 0; ++var8) {
                        swapElements(var19, var9, var19, var8);
                        --var5;
                        ++var9;
                     }

                     var9 = var2 + var13;
                     var8 = var7 - var10;
                     if (var17 <= (var21[var19[var19[var9] + var1] + var6 - 1] & 255)) {
                        var5 = var9;
                     } else {
                        var5 = var18.ssSubstringPartition(var1, var9, var8, var6);
                     }

                     var14 = var9 - var2;
                     var13 = var7 - var8;
                     if (var14 <= var13) {
                        var12 = var8 - var5;
                        if (var13 <= var12) {
                           var10 = var4 + 1;
                           var20[var4] = new StackEntry(var5, var8, var6 + 1, ssLog(var12));
                           var4 = var10 + 1;
                           var20[var10] = new StackEntry(var8, var7, var6, var11);
                        } else {
                           if (var14 > var12) {
                              var13 = var4 + 1;
                              var20[var4] = new StackEntry(var8, var7, var6, var11);
                              var10 = var13 + 1;
                              var20[var13] = new StackEntry(var2, var9, var6, var11);
                              ++var6;
                              var4 = ssLog(var12);
                              var7 = var8;
                              var2 = var5;
                              var5 = var4;
                              var4 = var10;
                              continue;
                           }

                           var10 = var4 + 1;
                           var20[var4] = new StackEntry(var8, var7, var6, var11);
                           var4 = var10 + 1;
                           var20[var10] = new StackEntry(var5, var8, var6 + 1, ssLog(var12));
                        }

                        var7 = var9;
                        var5 = var11;
                     } else {
                        var10 = var8 - var5;
                        if (var14 <= var10) {
                           var12 = var4 + 1;
                           var20[var4] = new StackEntry(var5, var8, var6 + 1, ssLog(var10));
                           var4 = var12 + 1;
                           var20[var12] = new StackEntry(var2, var9, var6, var11);
                        } else {
                           if (var13 > var10) {
                              var12 = var4 + 1;
                              var20[var4] = new StackEntry(var2, var9, var6, var11);
                              var4 = var12 + 1;
                              var20[var12] = new StackEntry(var8, var7, var6, var11);
                              ++var6;
                              var9 = ssLog(var10);
                              var7 = var8;
                              var2 = var5;
                              var5 = var9;
                              var18 = this;
                              continue;
                           }

                           var12 = var4 + 1;
                           var20[var4] = new StackEntry(var2, var9, var6, var11);
                           var4 = var12 + 1;
                           var20[var12] = new StackEntry(var5, var8, var6 + 1, ssLog(var10));
                        }

                        var18 = this;
                        var2 = var8;
                        var5 = var11;
                     }
                  }
               }
            }
         }
      }
   }

   private int ssPivot(int var1, int var2, int var3, int var4) {
      int var6 = var4 - var3;
      int var5 = var3 + var6 / 2;
      if (var6 <= 512) {
         if (var6 <= 32) {
            return this.ssMedian3(var1, var2, var3, var5, var4 - 1);
         } else {
            var6 >>= 2;
            --var4;
            return this.ssMedian5(var1, var2, var3, var3 + var6, var5, var4 - var6, var4);
         }
      } else {
         var6 >>= 3;
         int var7 = var6 << 1;
         var3 = this.ssMedian3(var1, var2, var3, var3 + var6, var3 + var7);
         var5 = this.ssMedian3(var1, var2, var5 - var6, var5, var5 + var6);
         --var4;
         return this.ssMedian3(var1, var2, var3, var5, this.ssMedian3(var1, var2, var4 - var7, var4 - var6, var4));
      }
   }

   private int ssSubstringPartition(int var1, int var2, int var3, int var4) {
      int[] var7 = this.SA;
      int var5 = var2 - 1;

      while(true) {
         while(true) {
            int var6 = var5 + 1;
            var5 = var3;
            if (var6 < var3) {
               var5 = var3;
               if (var7[var7[var6] + var1] + var4 >= var7[var7[var6] + var1 + 1] + 1) {
                  var7[var6] = ~var7[var6];
                  var5 = var6;
                  continue;
               }
            }

            while(true) {
               var3 = var5 - 1;
               if (var6 >= var3 || var7[var7[var3] + var1] + var4 >= var7[var7[var3] + var1 + 1] + 1) {
                  if (var3 <= var6) {
                     if (var2 < var6) {
                        var7[var2] = ~var7[var2];
                     }

                     return var6;
                  }

                  var5 = var7[var3];
                  var7[var3] = var7[var6];
                  var7[var6] = ~var5;
                  var5 = var6;
                  break;
               }

               var5 = var3;
            }
         }
      }
   }

   private void subStringSort(int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, boolean var8, int var9) {
      int[] var19 = this.SA;
      if (var8) {
         ++var2;
      }

      int var11 = var2;
      int var10 = 0;

      while(true) {
         int var14 = var11 + 1024;
         int var12;
         int var13;
         if (var14 >= var3) {
            this.ssMultiKeyIntroSort(var1, var11, var3, var7);
            var12 = var11;

            for(var11 = 1024; var10 != 0; var12 = var13) {
               var13 = var12;
               if ((var10 & 1) != 0) {
                  var13 = var12 - var11;
                  this.ssMerge(var1, var13, var12, var3, var4, var5, var6, var7);
               }

               var11 <<= 1;
               var10 >>= 1;
            }

            if (var8) {
               var10 = var19[var2 - 1];
               byte var20 = 1;
               var5 = var2;
               var2 = var20;

               while(true) {
                  var6 = var2;
                  if (var5 >= var3) {
                     break;
                  }

                  if (var19[var5] >= 0) {
                     var2 = this.ssCompareLast(var1, var1 + var10, var1 + var19[var5], var7, var9);
                     var6 = var2;
                     if (var2 <= 0) {
                        break;
                     }
                  }

                  var19[var5 - 1] = var19[var5];
                  ++var5;
               }

               if (var6 == 0) {
                  var19[var5] = ~var19[var5];
               }

               var19[var5 - 1] = var10;
            }

            return;
         }

         this.ssMultiKeyIntroSort(var1, var11, var14, var7);
         var13 = var3 - var14;
         int[] var18;
         if (var13 <= var6) {
            var18 = var4;
            var12 = var5;
            var13 = var6;
         } else {
            var12 = var14;
            var18 = var19;
         }

         int var17 = var11;
         int var15 = var10;
         int var16 = 1024;
         var11 = var14;

         for(var14 = var17; (var15 & 1) != 0; var14 = var17) {
            var17 = var14 - var16;
            this.ssMerge(var1, var17, var14, var14 + var16, var18, var12, var13, var7);
            var16 <<= 1;
            var15 >>>= 1;
         }

         ++var10;
      }
   }

   private static void swapElements(int[] var0, int var1, int[] var2, int var3) {
      int var4 = var0[var1];
      var0[var1] = var2[var3];
      var2[var3] = var4;
   }

   private void trCopy(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var12 = this.SA;
      int var10 = var5 - 1;
      --var4;

      int var8;
      int var9;
      while(var3 <= var4) {
         var9 = var12[var3] - var7;
         var8 = var9;
         if (var9 < 0) {
            var8 = var9 + (var2 - var1);
         }

         int var11 = var1 + var8;
         var9 = var4;
         if (var12[var11] == var10) {
            var9 = var4 + 1;
            var12[var9] = var8;
            var12[var11] = var9;
         }

         ++var3;
         var4 = var9;
      }

      for(var3 = var6 - 1; var4 + 1 < var5; var5 = var8) {
         var8 = var12[var3] - var7;
         var6 = var8;
         if (var8 < 0) {
            var6 = var8 + (var2 - var1);
         }

         var9 = var1 + var6;
         var8 = var5;
         if (var12[var9] == var10) {
            var8 = var5 - 1;
            var12[var8] = var6;
            var12[var9] = var8;
         }

         --var3;
      }

   }

   private void trFixdown(int var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var14 = this.SA;
      int var12 = var14[var4 + var5];
      int var13 = this.trGetC(var1, var2, var3, var12);
      int var7 = var5;

      while(true) {
         var5 = var7 * 2 + 1;
         if (var5 >= var6) {
            break;
         }

         int var10 = var5 + 1;
         int var11 = this.trGetC(var1, var2, var3, var14[var4 + var5]);
         int var9 = this.trGetC(var1, var2, var3, var14[var4 + var10]);
         int var8 = var11;
         if (var11 < var9) {
            var5 = var10;
            var8 = var9;
         }

         if (var8 <= var13) {
            break;
         }

         var14[var7 + var4] = var14[var4 + var5];
         var7 = var5;
      }

      var14[var4 + var7] = var12;
   }

   private int trGetC(int var1, int var2, int var3, int var4) {
      int var5 = var2 + var4;
      if (var5 < var3) {
         var1 = this.SA[var5];
      } else {
         var1 = this.SA[var1 + (var2 - var1 + var4) % (var3 - var1)];
      }

      return var1;
   }

   private void trHeapSort(int var1, int var2, int var3, int var4, int var5) {
      int[] var10 = this.SA;
      int var7 = var5 % 2;
      int var6;
      if (var7 == 0) {
         --var5;
         var6 = var5 / 2 + var4;
         int var8 = this.trGetC(var1, var2, var3, var10[var6]);
         int var9 = var4 + var5;
         if (var8 < this.trGetC(var1, var2, var3, var10[var9])) {
            swapElements(var10, var9, var10, var6);
         }
      }

      for(var6 = var5 / 2 - 1; var6 >= 0; --var6) {
         this.trFixdown(var1, var2, var3, var4, var6, var5);
      }

      if (var7 == 0) {
         swapElements(var10, var4, var10, var4 + var5);
         this.trFixdown(var1, var2, var3, var4, 0, var5);
      }

      --var5;

      while(var5 > 0) {
         var6 = var10[var4];
         var7 = var4 + var5;
         var10[var4] = var10[var7];
         this.trFixdown(var1, var2, var3, var4, 0, var5);
         var10[var7] = var6;
         --var5;
      }

   }

   private void trInsertionSort(int var1, int var2, int var3, int var4, int var5) {
      int[] var11 = this.SA;

      for(int var8 = var4 + 1; var8 < var5; ++var8) {
         int var9 = var11[var8];
         int var6 = var8 - 1;

         int var7;
         int var10;
         do {
            var10 = this.trGetC(var1, var2, var3, var9) - this.trGetC(var1, var2, var3, var11[var6]);
            var7 = var6;
            if (var10 >= 0) {
               break;
            }

            do {
               var11[var6 + 1] = var11[var6];
               var7 = var6 - 1;
               if (var4 > var7) {
                  break;
               }

               var6 = var7;
            } while(var11[var7] < 0);

            var6 = var7;
         } while(var7 >= var4);

         if (var10 == 0) {
            var11[var7] = ~var11[var7];
         }

         var11[var7 + 1] = var9;
      }

   }

   private void trIntroSort(int var1, int var2, int var3, int var4, int var5, TRBudget var6, int var7) {
      int var8 = var3;
      TRBudget var27 = var6;
      int var12 = var7;
      int[] var29 = this.SA;
      StackEntry[] var28 = new StackEntry[64];
      int var13 = trLog(var5 - var4);
      int var9 = var2;
      var2 = var4;
      int var14 = 0;
      int var11 = 0;
      var4 = var9;
      int var10 = var5;
      var5 = var14;
      var9 = var13;

      label462:
      while(true) {
         int var15;
         if (var9 < 0) {
            StackEntry var30;
            if (var9 == -1) {
               if (!var27.update(var12, var10 - var2)) {
                  break;
               }

               var15 = var4 - 1;
               PartitionResult var32 = this.trPartition(var1, var15, var3, var2, var10, var10 - 1);
               var13 = var32.first;
               var9 = var32.last;
               if (var2 >= var13 && var9 >= var10) {
                  while(var2 < var10) {
                     var29[var29[var2] + var1] = var2++;
                  }

                  if (var5 == 0) {
                     return;
                  }

                  --var5;
                  var30 = var28[var5];
                  var4 = var30.a;
                  var2 = var30.b;
                  var10 = var30.c;
                  var9 = var30.d;
               } else {
                  if (var13 < var10) {
                     for(var14 = var2; var14 < var13; ++var14) {
                        var29[var29[var14] + var1] = var13 - 1;
                     }
                  }

                  if (var9 < var10) {
                     for(var14 = var13; var14 < var9; ++var14) {
                        var29[var29[var14] + var1] = var9 - 1;
                     }
                  }

                  label263: {
                     var14 = var5 + 1;
                     var28[var5] = new StackEntry(0, var13, var9, 0);
                     var5 = var14 + 1;
                     var28[var14] = new StackEntry(var15, var2, var10, -2);
                     var14 = var13 - var2;
                     var15 = var10 - var9;
                     if (var14 <= var15) {
                        if (1 >= var14) {
                           if (1 < var15) {
                              var13 = trLog(var15);
                              var2 = var9;
                              var9 = var13;
                              continue;
                           }

                           if (var5 == 0) {
                              return;
                           }

                           var2 = var5 - 1;
                           var30 = var28[var2];
                           var5 = var30.a;
                           var4 = var30.b;
                           var10 = var30.c;
                           var9 = var30.d;
                           break label263;
                        }

                        var28[var5] = new StackEntry(var4, var9, var10, trLog(var15));
                        var9 = trLog(var14);
                        ++var5;
                     } else {
                        if (1 < var15) {
                           var28[var5] = new StackEntry(var4, var2, var13, trLog(var14));
                           var13 = trLog(var15);
                           ++var5;
                           var2 = var9;
                           var9 = var13;
                           continue;
                        }

                        if (1 >= var14) {
                           if (var5 == 0) {
                              return;
                           }

                           var2 = var5 - 1;
                           var30 = var28[var2];
                           var5 = var30.a;
                           var4 = var30.b;
                           var10 = var30.c;
                           var9 = var30.d;
                           break label263;
                        }

                        var9 = trLog(var14);
                     }

                     var10 = var13;
                     continue;
                  }

                  var13 = var5;
                  var5 = var2;
                  var2 = var4;
                  var4 = var13;
               }
            } else {
               var13 = var2;
               if (var9 == -2) {
                  var2 = var5 - 1;
                  this.trCopy(var1, var3, var13, var28[var2].b, var28[var2].c, var10, var4 - var1);
                  if (var2 == 0) {
                     return;
                  }

                  var5 = var2 - 1;
                  var30 = var28[var5];
                  var4 = var30.a;
                  var2 = var30.b;
                  var10 = var30.c;
                  var9 = var30.d;
               } else {
                  var2 = var2;
                  if (var29[var13] >= 0) {
                     while(true) {
                        var29[var29[var13] + var1] = var13;
                        var9 = var13 + 1;
                        var2 = var9;
                        if (var9 >= var10) {
                           break;
                        }

                        var13 = var9;
                        if (var29[var9] < 0) {
                           var2 = var9;
                           break;
                        }
                     }
                  }

                  if (var2 >= var10) {
                     if (var5 == 0) {
                        return;
                     }

                     --var5;
                     var30 = var28[var5];
                     var4 = var30.a;
                     var2 = var30.b;
                     var10 = var30.c;
                     var9 = var30.d;
                  } else {
                     var9 = var2;

                     do {
                        var29[var9] = ~var29[var9];
                        var13 = var9 + 1;
                        var9 = var13;
                     } while(var29[var13] < 0);

                     if (var29[var29[var13] + var1] != var29[var29[var13] + var4]) {
                        var9 = trLog(var13 - var2 + 1);
                     } else {
                        var9 = -1;
                     }

                     ++var13;
                     if (var13 < var10) {
                        for(var14 = var2; var14 < var13; ++var14) {
                           var29[var29[var14] + var1] = var13 - 1;
                        }
                     }

                     var14 = var10 - var13;
                     if (var13 - var2 <= var14) {
                        var14 = var5 + 1;
                        var28[var5] = new StackEntry(var4, var13, var10, -3);
                        ++var4;
                        var5 = var14;
                        var10 = var13;
                     } else if (1 < var14) {
                        var14 = var5 + 1;
                        var28[var5] = new StackEntry(var4 + 1, var2, var13, var9);
                        var9 = -3;
                        var2 = var13;
                        var5 = var14;
                     } else {
                        ++var4;
                        var10 = var13;
                     }
                  }
               }
            }
         } else {
            var13 = var4;
            int var26 = var10 - var2;
            if (var26 <= 8) {
               if (!var27.update(var12, var26)) {
                  break;
               }

               this.trInsertionSort(var1, var4, var3, var2, var10);
               var9 = -3;
               var4 = var4;
            } else {
               int var16;
               label499: {
                  var16 = var9 - 1;
                  if (var9 == 0) {
                     if (!var27.update(var12, var26)) {
                        break;
                     }

                     this.trHeapSort(var1, var4, var3, var2, var26);
                     var4 = var10 - 1;

                     while(var2 < var4) {
                        var11 = this.trGetC(var1, var13, var8, var29[var4]);
                        --var4;

                        while(var2 <= var4 && this.trGetC(var1, var13, var8, var29[var4]) == var11) {
                           var29[var4] = ~var29[var4];
                           --var4;
                        }
                     }

                     var9 = var13;
                     var4 = -3;
                  } else {
                     swapElements(var29, var2, var29, this.trPivot(var1, var4, var3, var2, var10));
                     var9 = var29[var2];
                     int var17 = var4;
                     int var25 = this.trGetC(var1, var4, var8, var9);

                     for(var9 = var2 + 1; var9 < var10; var11 = var12) {
                        var12 = this.trGetC(var1, var17, var8, var29[var9]);
                        var11 = var12;
                        if (var12 != var25) {
                           break;
                        }

                        ++var9;
                     }

                     if (var9 < var10 && var11 < var25) {
                        var13 = var9;
                        var9 = var9;

                        while(true) {
                           var12 = var13 + 1;
                           var13 = var9;
                           var14 = var12;
                           if (var12 >= var10) {
                              break;
                           }

                           var15 = this.trGetC(var1, var17, var8, var29[var12]);
                           var11 = var15;
                           var13 = var9;
                           var14 = var12;
                           if (var15 > var25) {
                              break;
                           }

                           var11 = var15;
                           var13 = var12;
                           if (var15 == var25) {
                              swapElements(var29, var12, var29, var9);
                              ++var9;
                              var11 = var15;
                              var13 = var12;
                           }
                        }
                     } else {
                        var13 = var9;
                        var14 = var9;
                     }

                     for(var9 = var10 - 1; var14 < var9; var11 = var12) {
                        var12 = this.trGetC(var1, var17, var8, var29[var9]);
                        var11 = var12;
                        if (var12 != var25) {
                           break;
                        }

                        --var9;
                     }

                     int var18;
                     int var19;
                     int var20;
                     int var22;
                     int var23;
                     if (var14 < var9) {
                        if (var11 > var25) {
                           var18 = var9;
                           var12 = var9;
                           var9 = var11;

                           while(true) {
                              var19 = var12 - 1;
                              var23 = var13;
                              var22 = var19;
                              var11 = var14;
                              var15 = var8;
                              var12 = var18;
                              if (var14 >= var19) {
                                 break;
                              }

                              var20 = this.trGetC(var1, var17, var8, var29[var19]);
                              var9 = var20;
                              var23 = var13;
                              var22 = var19;
                              var11 = var14;
                              var15 = var8;
                              var12 = var18;
                              if (var20 < var25) {
                                 break;
                              }

                              var9 = var20;
                              var12 = var19;
                              if (var20 == var25) {
                                 swapElements(var29, var19, var29, var18);
                                 --var18;
                                 var9 = var20;
                                 var12 = var19;
                              }
                           }

                           var13 = var9;
                           var14 = var23;
                           var9 = var22;
                           var8 = var11;
                           var11 = var13;
                        } else {
                           var12 = var9;
                           var15 = var8;
                           var8 = var14;
                           var14 = var13;
                        }
                     } else {
                        var12 = var9;
                        var15 = var8;
                        var8 = var14;
                        var14 = var13;
                     }

                     while(true) {
                        while(var8 < var9) {
                           swapElements(var29, var8, var29, var9);

                           while(true) {
                              var18 = var8 + 1;
                              var13 = var14;
                              var8 = var9;
                              var19 = var15;
                              var20 = var12;
                              var22 = var11;
                              if (var18 >= var9) {
                                 break;
                              }

                              var13 = this.trGetC(var1, var17, var15, var29[var18]);
                              var22 = var13;
                              var8 = var9;
                              if (var13 > var25) {
                                 var20 = var12;
                                 var19 = var15;
                                 var13 = var14;
                                 break;
                              }

                              var8 = var14;
                              if (var13 == var25) {
                                 swapElements(var29, var18, var29, var14);
                                 var8 = var14 + 1;
                              }

                              var11 = var13;
                              var14 = var8;
                              var8 = var18;
                           }

                           while(true) {
                              int var21 = var8 - 1;
                              var14 = var13;
                              var9 = var21;
                              var8 = var18;
                              var15 = var19;
                              var12 = var20;
                              var11 = var22;
                              if (var18 >= var21) {
                                 break;
                              }

                              var14 = this.trGetC(var1, var17, var19, var29[var21]);
                              var23 = var13;
                              var15 = var19;
                              var12 = var20;
                              if (var14 < var25) {
                                 var13 = var14;
                                 var14 = var23;
                                 var9 = var21;
                                 var8 = var18;
                                 var11 = var13;
                                 break;
                              }

                              var22 = var14;
                              var23 = var13;
                              var8 = var21;
                              int var24 = var19;
                              var11 = var20;
                              if (var14 == var25) {
                                 swapElements(var29, var21, var29, var20);
                                 var11 = var20 - 1;
                                 var22 = var14;
                                 var23 = var13;
                                 var8 = var21;
                                 var24 = var19;
                              }

                              var20 = var11;
                              var19 = var24;
                              var13 = var23;
                           }
                        }

                        if (var14 > var12) {
                           if (!var6.update(var7, var26)) {
                              break label462;
                           }

                           var9 = var17 + 1;
                           var8 = var3;
                           var27 = var6;
                           var12 = var7;
                           var4 = var16 + 1;
                           break;
                        }

                        var13 = var14 - var2;
                        var15 = var8 - var14;
                        var9 = var13;
                        if (var13 > var15) {
                           var9 = var15;
                        }

                        var13 = var8 - var9;

                        for(var14 = var2; var9 > 0; ++var13) {
                           swapElements(var29, var14, var29, var13);
                           --var9;
                           ++var14;
                        }

                        var13 = var12 - (var8 - 1);
                        var9 = var10 - var12 - 1;
                        if (var13 <= var9) {
                           var9 = var13;
                        }

                        var14 = var10 - var9;
                        var12 = var8;

                        for(var8 = var14; var9 > 0; ++var8) {
                           swapElements(var29, var12, var29, var8);
                           --var9;
                           ++var12;
                        }

                        var12 = var2 + var15;
                        var8 = var10 - var13;
                        if (var29[var29[var12] + var1] != var25) {
                           var9 = trLog(var8 - var12);
                        } else {
                           var9 = -1;
                        }

                        for(var13 = var2; var13 < var12; ++var13) {
                           var29[var29[var13] + var1] = var12 - 1;
                        }

                        if (var8 < var10) {
                           for(var13 = var12; var13 < var8; ++var13) {
                              var29[var29[var13] + var1] = var8 - 1;
                           }
                        }

                        label363: {
                           label362: {
                              label361: {
                                 label360: {
                                    label359: {
                                       var13 = var12 - var2;
                                       var14 = var10 - var8;
                                       if (var13 <= var14) {
                                          var15 = var8 - var12;
                                          if (var14 > var15) {
                                             if (var13 <= var15) {
                                                if (1 < var13) {
                                                   var13 = var5 + 1;
                                                   var28[var5] = new StackEntry(var17, var8, var10, var16);
                                                   var28[var13] = new StackEntry(var17 + 1, var12, var8, var9);
                                                   var5 = var13 + 1;
                                                   break label499;
                                                }

                                                if (1 >= var15) {
                                                   var2 = var8;
                                                   break label363;
                                                }

                                                var2 = var5 + 1;
                                                var28[var5] = new StackEntry(var17, var8, var10, var16);
                                                var5 = var2;
                                                break label361;
                                             }

                                             if (1 >= var15) {
                                                var9 = var5 + 1;
                                                var28[var5] = new StackEntry(var17, var8, var10, var16);
                                                var5 = var9;
                                                break label499;
                                             }

                                             var13 = var5 + 1;
                                             var28[var5] = new StackEntry(var17, var8, var10, var16);
                                             var4 = var13 + 1;
                                             var28[var13] = new StackEntry(var17, var2, var12, var16);
                                             var2 = var4;
                                             break label359;
                                          }

                                          if (1 < var13) {
                                             var13 = var5 + 1;
                                             var28[var5] = new StackEntry(var17 + 1, var12, var8, var9);
                                             var28[var13] = new StackEntry(var17, var8, var10, var16);
                                             var5 = var13 + 1;
                                             break label499;
                                          }

                                          if (1 < var14) {
                                             var2 = var5 + 1;
                                             var28[var5] = new StackEntry(var17 + 1, var12, var8, var9);
                                             var5 = var2;
                                             break label360;
                                          }

                                          if (1 >= var15) {
                                             if (var5 == 0) {
                                                return;
                                             }

                                             --var5;
                                             StackEntry var31 = var28[var5];
                                             var4 = var31.a;
                                             var2 = var31.b;
                                             var10 = var31.c;
                                             var9 = var31.d;
                                             var8 = var3;
                                             var27 = var6;
                                             var12 = var7;
                                             continue label462;
                                          }
                                       } else {
                                          var15 = var8 - var12;
                                          if (var13 > var15) {
                                             if (var14 <= var15) {
                                                if (1 < var14) {
                                                   var4 = var5 + 1;
                                                   var28[var5] = new StackEntry(var17, var2, var12, var16);
                                                   var28[var4] = new StackEntry(var17 + 1, var12, var8, var9);
                                                   var12 = var7;
                                                   var5 = var4 + 1;
                                                   var9 = var16;
                                                   var27 = var6;
                                                   var4 = var17;
                                                   var2 = var8;
                                                   var8 = var3;
                                                   continue label462;
                                                }

                                                if (1 >= var15) {
                                                   break label499;
                                                }

                                                var4 = var5 + 1;
                                                var28[var5] = new StackEntry(var17, var2, var12, var16);
                                                var5 = var4;
                                                break label361;
                                             }

                                             if (1 >= var15) {
                                                var4 = var5 + 1;
                                                var28[var5] = new StackEntry(var17, var2, var12, var16);
                                                var5 = var4;
                                                break label360;
                                             }

                                             var4 = var5 + 1;
                                             var28[var5] = new StackEntry(var17, var2, var12, var16);
                                             var2 = var4 + 1;
                                             var28[var4] = new StackEntry(var17, var8, var10, var16);
                                             break label359;
                                          }

                                          if (1 < var14) {
                                             var4 = var5 + 1;
                                             var28[var5] = new StackEntry(var17 + 1, var12, var8, var9);
                                             var28[var4] = new StackEntry(var17, var2, var12, var16);
                                             var5 = var4 + 1;
                                             break label360;
                                          }

                                          if (1 < var13) {
                                             var10 = var5 + 1;
                                             var28[var5] = new StackEntry(var17 + 1, var12, var8, var9);
                                             var5 = var10;
                                             break label499;
                                          }

                                          if (1 >= var15) {
                                             var4 = var5 + 1;
                                             var28[var5] = new StackEntry(var17, var2, var10, var16);
                                             var5 = var4;
                                             break label363;
                                          }
                                       }

                                       var4 = var17 + 1;
                                       break label362;
                                    }

                                    var4 = var17 + 1;
                                    var5 = var2;
                                    break label362;
                                 }

                                 var2 = var8;
                                 break label363;
                              }

                              var4 = var17 + 1;
                           }

                           var27 = var6;
                           var2 = var12;
                           var10 = var8;
                           var8 = var3;
                           var12 = var7;
                           continue label462;
                        }

                        var12 = var7;
                        var8 = var3;
                        var4 = var16;
                        var27 = var6;
                        var9 = var17;
                        break;
                     }
                  }

                  var13 = var9;
                  var9 = var4;
                  var4 = var13;
                  continue;
               }

               var8 = var3;
               var9 = var16;
               var27 = var6;
               var10 = var12;
               var12 = var7;
            }
         }
      }

      for(var2 = 0; var2 < var5; ++var2) {
         if (var28[var2].d == -3) {
            this.lsUpdateGroup(var1, var28[var2].b, var28[var2].c);
         }
      }

   }

   private static int trLog(int var0) {
      if ((-65536 & var0) != 0) {
         if ((-16777216 & var0) != 0) {
            var0 = LOG_2_TABLE[var0 >> 24 & 255] + 24;
         } else {
            var0 = LOG_2_TABLE[var0 >> 16 & 271];
         }
      } else if (('\uff00' & var0) != 0) {
         var0 = LOG_2_TABLE[var0 >> 8 & 255] + 8;
      } else {
         var0 = LOG_2_TABLE[var0 & 255];
      }

      return var0;
   }

   private int trMedian3(int var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var9 = this.SA;
      int var8 = this.trGetC(var1, var2, var3, var9[var4]);
      int var7 = this.trGetC(var1, var2, var3, var9[var5]);
      var2 = this.trGetC(var1, var2, var3, var9[var6]);
      if (var8 > var7) {
         var1 = var8;
         var8 = var7;
      } else {
         var1 = var4;
         var4 = var5;
         var5 = var1;
         var1 = var7;
      }

      if (var1 > var2) {
         return var8 > var2 ? var5 : var6;
      } else {
         return var4;
      }
   }

   private int trMedian5(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int[] var15 = this.SA;
      int var12 = this.trGetC(var1, var2, var3, var15[var4]);
      int var14 = this.trGetC(var1, var2, var3, var15[var5]);
      int var13 = this.trGetC(var1, var2, var3, var15[var6]);
      int var11 = this.trGetC(var1, var2, var3, var15[var7]);
      var3 = this.trGetC(var1, var2, var3, var15[var8]);
      int var10 = var14;
      var2 = var13;
      int var9 = var5;
      var1 = var6;
      if (var14 > var13) {
         var1 = var5;
         var2 = var14;
         var10 = var13;
         var9 = var6;
      }

      if (var11 > var3) {
         var5 = var3;
         var3 = var11;
      } else {
         var5 = var7;
         var7 = var8;
         var8 = var5;
         var5 = var11;
      }

      if (var10 > var5) {
         var5 = var3;
         var8 = var2;
         var6 = var1;
         var1 = var7;
         var3 = var10;
         var2 = var5;
         var5 = var8;
         var7 = var6;
      } else {
         var6 = var5;
         var9 = var8;
         var5 = var3;
         var3 = var6;
      }

      var11 = var12;
      var8 = var2;
      var10 = var4;
      var6 = var1;
      if (var12 > var2) {
         var8 = var12;
         var6 = var4;
         var10 = var1;
         var11 = var2;
      }

      if (var11 > var3) {
         var3 = var11;
         var9 = var10;
      } else {
         var5 = var8;
         var7 = var6;
      }

      return var5 > var3 ? var9 : var7;
   }

   private PartitionResult trPartition(int var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var16 = this.SA;
      int var8 = 0;

      int var7;
      int var9;
      for(var7 = var4; var7 < var5; var8 = var9) {
         var9 = this.trGetC(var1, var2, var3, var16[var7]);
         var8 = var9;
         if (var9 != var6) {
            break;
         }

         ++var7;
      }

      int var10;
      int var11;
      int var12;
      if (var7 < var5 && var8 < var6) {
         var9 = var7;
         var10 = var7;

         while(true) {
            var12 = var10 + 1;
            var11 = var12;
            var10 = var9;
            if (var12 >= var5) {
               break;
            }

            var7 = this.trGetC(var1, var2, var3, var16[var12]);
            var8 = var7;
            var11 = var12;
            var10 = var9;
            if (var7 > var6) {
               break;
            }

            var8 = var7;
            var10 = var12;
            if (var7 == var6) {
               swapElements(var16, var12, var16, var9);
               ++var9;
               var8 = var7;
               var10 = var12;
            }
         }
      } else {
         var10 = var7;
         var11 = var7;
      }

      var7 = var5 - 1;

      while(true) {
         var9 = var8;
         if (var11 >= var7) {
            break;
         }

         var8 = this.trGetC(var1, var2, var3, var16[var7]);
         var9 = var8;
         if (var8 != var6) {
            break;
         }

         --var7;
      }

      int var13;
      int var14;
      int var15;
      if (var11 < var7 && var9 > var6) {
         var12 = var7;

         while(true) {
            var14 = var7 - 1;
            var9 = var12;
            var7 = var11;
            var13 = var10;
            var8 = var14;
            if (var11 >= var14) {
               break;
            }

            var15 = this.trGetC(var1, var2, var3, var16[var14]);
            var9 = var12;
            var7 = var11;
            var13 = var10;
            var8 = var14;
            if (var15 < var6) {
               break;
            }

            var7 = var14;
            if (var15 == var6) {
               swapElements(var16, var14, var16, var12);
               --var12;
               var7 = var14;
            }
         }
      } else {
         var9 = var7;
         var8 = var7;
         var13 = var10;
         var7 = var11;
      }

      while(var7 < var8) {
         swapElements(var16, var7, var16, var8);
         var11 = var13;

         while(true) {
            var10 = var7 + 1;
            var12 = var9;
            var7 = var8;
            if (var10 >= var8) {
               break;
            }

            var13 = this.trGetC(var1, var2, var3, var16[var10]);
            var12 = var9;
            var7 = var8;
            if (var13 > var6) {
               break;
            }

            var7 = var10;
            if (var13 == var6) {
               swapElements(var16, var10, var16, var11);
               ++var11;
               var7 = var10;
            }
         }

         while(true) {
            var14 = var7 - 1;
            var9 = var12;
            var7 = var10;
            var13 = var11;
            var8 = var14;
            if (var10 >= var14) {
               break;
            }

            var15 = this.trGetC(var1, var2, var3, var16[var14]);
            var9 = var12;
            var7 = var10;
            var13 = var11;
            var8 = var14;
            if (var15 < var6) {
               break;
            }

            var7 = var14;
            if (var15 == var6) {
               swapElements(var16, var14, var16, var12);
               --var12;
               var7 = var14;
            }
         }
      }

      var2 = var4;
      var1 = var5;
      if (var13 <= var9) {
         var2 = var13 - var4;
         var6 = var7 - var13;
         var1 = var2;
         if (var2 > var6) {
            var1 = var6;
         }

         var2 = var7 - var1;

         for(var3 = var4; var1 > 0; ++var2) {
            swapElements(var16, var3, var16, var2);
            --var1;
            ++var3;
         }

         var3 = var9 - (var7 - 1);
         var1 = var5 - var9 - 1;
         if (var3 <= var1) {
            var1 = var3;
         }

         for(var2 = var5 - var1; var1 > 0; ++var2) {
            swapElements(var16, var7, var16, var2);
            --var1;
            ++var7;
         }

         var2 = var4 + var6;
         var1 = var5 - var3;
      }

      return new PartitionResult(var2, var1);
   }

   private int trPivot(int var1, int var2, int var3, int var4, int var5) {
      int var7 = var5 - var4;
      int var6 = var4 + var7 / 2;
      if (var7 <= 512) {
         if (var7 <= 32) {
            return this.trMedian3(var1, var2, var3, var4, var6, var5 - 1);
         } else {
            var7 >>= 2;
            --var5;
            return this.trMedian5(var1, var2, var3, var4, var4 + var7, var6, var5 - var7, var5);
         }
      } else {
         int var8 = var7 >> 3;
         var7 = var8 << 1;
         var4 = this.trMedian3(var1, var2, var3, var4, var4 + var8, var4 + var7);
         var6 = this.trMedian3(var1, var2, var3, var6 - var8, var6, var6 + var8);
         --var5;
         return this.trMedian3(var1, var2, var3, var4, var6, this.trMedian3(var1, var2, var3, var5 - var7, var5 - var8, var5));
      }
   }

   private void trSort(int var1, int var2, int var3) {
      int[] var6 = this.SA;
      if (-var2 < var6[0]) {
         TRBudget var7 = new TRBudget(var2, trLog(var2) * 2 / 3 + 1);
         int var5 = 0;

         int var4;
         do {
            var4 = var6[var5];
            if (var4 < 0) {
               var4 = var5 - var4;
            } else {
               var4 = var6[var1 + var4] + 1;
               if (1 < var4 - var5) {
                  this.trIntroSort(var1, var1 + var3, var1 + var2, var5, var4, var7, var2);
                  if (var7.chance == 0) {
                     if (var5 > 0) {
                        var6[0] = -var5;
                     }

                     this.lsSort(var1, var2, var3);
                     break;
                  }
               }
            }

            var5 = var4;
         } while(var4 < var2);
      }

   }

   public int bwt() {
      int[] var4 = this.SA;
      byte[] var3 = this.T;
      int var1 = this.n;
      int[] var5 = new int[256];
      int[] var2 = new int[65536];
      if (var1 == 0) {
         return 0;
      } else if (var1 == 1) {
         var4[0] = var3[0];
         return 0;
      } else {
         return this.sortTypeBstar(var5, var2) > 0 ? this.constructBWT(var5, var2) : 0;
      }
   }

   private static class PartitionResult {
      final int first;
      final int last;

      PartitionResult(int var1, int var2) {
         this.first = var1;
         this.last = var2;
      }
   }

   private static class StackEntry {
      final int a;
      final int b;
      final int c;
      final int d;

      StackEntry(int var1, int var2, int var3, int var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }
   }

   private static class TRBudget {
      int budget;
      int chance;

      TRBudget(int var1, int var2) {
         this.budget = var1;
         this.chance = var2;
      }

      boolean update(int var1, int var2) {
         var2 = this.budget - var2;
         this.budget = var2;
         if (var2 <= 0) {
            int var3 = this.chance - 1;
            this.chance = var3;
            if (var3 == 0) {
               return false;
            }

            this.budget = var2 + var1;
         }

         return true;
      }
   }
}
