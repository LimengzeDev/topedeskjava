package io.netty.handler.codec.compression;

final class FastLz {
   static final byte BLOCK_TYPE_COMPRESSED = 1;
   static final byte BLOCK_TYPE_NON_COMPRESSED = 0;
   static final byte BLOCK_WITHOUT_CHECKSUM = 0;
   static final byte BLOCK_WITH_CHECKSUM = 16;
   static final int CHECKSUM_OFFSET = 4;
   private static final int HASH_LOG = 13;
   private static final int HASH_MASK = 8191;
   private static final int HASH_SIZE = 8192;
   static final int LEVEL_1 = 1;
   static final int LEVEL_2 = 2;
   static final int LEVEL_AUTO = 0;
   static final int MAGIC_NUMBER = 4607066;
   static final int MAX_CHUNK_LENGTH = 65535;
   private static final int MAX_COPY = 32;
   private static final int MAX_DISTANCE = 8191;
   private static final int MAX_FARDISTANCE = 73725;
   private static final int MAX_LEN = 264;
   static final int MIN_LENGTH_TO_COMPRESSION = 32;
   private static final int MIN_RECOMENDED_LENGTH_FOR_LEVEL_2 = 65536;
   static final int OPTIONS_OFFSET = 3;

   private FastLz() {
   }

   static int calculateOutputBufferLength(int var0) {
      return Math.max((int)((double)var0 * 1.06), 66);
   }

   static int compress(byte[] var0, int var1, int var2, byte[] var3, int var4, int var5) {
      int var8;
      if (var5 == 0) {
         if (var2 < 65536) {
            var8 = 1;
         } else {
            var8 = 2;
         }
      } else {
         var8 = var5;
      }

      int var12 = var2 + 0;
      int var11 = var12 - 2;
      int[] var17 = new int[8192];
      var5 = 0;
      int var6;
      if (var2 < 4) {
         if (var2 == 0) {
            return 0;
         } else {
            var3[var4 + 0] = (byte)(var2 - 1);

            for(var6 = 1; var5 <= var11 + 1; ++var5) {
               var3[var4 + var6] = var0[var1 + var5];
               ++var6;
            }

            return var2 + 1;
         }
      } else {
         for(var2 = 0; var2 < 8192; ++var2) {
            var17[var2] = 0;
         }

         var3[var4 + 0] = 31;
         var3[var4 + 1] = var0[var1 + 0];
         var3[var4 + 2] = var0[var1 + 1];
         var5 = 2;
         var6 = 3;
         int var7 = 2;

         while(true) {
            while(true) {
               int var9;
               if (var5 >= var12 - 12) {
                  while(var5 <= var11 + 1) {
                     var9 = var6 + 1;
                     var2 = var5 + 1;
                     var3[var4 + var6] = var0[var1 + var5];
                     ++var7;
                     if (var7 == 32) {
                        var6 = var9 + 1;
                        var3[var4 + var9] = 31;
                        var7 = 0;
                        var5 = var2;
                     } else {
                        var6 = var9;
                        var5 = var2;
                     }
                  }

                  if (var7 != 0) {
                     var3[var4 + var6 - var7 - 1] = (byte)(var7 - 1);
                  } else {
                     --var6;
                  }

                  if (var8 == 2) {
                     var3[var4] = (byte)(var3[var4] | 32);
                  }

                  return var6;
               }

               int var10;
               long var15;
               boolean var19;
               label141: {
                  if (var8 == 2) {
                     var2 = var1 + var5;
                     var10 = var0[var2];
                     var9 = var2 - 1;
                     if (var10 == var0[var9] && readU16(var0, var9) == readU16(var0, var2 + 1)) {
                        var9 = var5 + 3;
                        var2 = var5 + 2;
                        var19 = true;
                        var15 = 1L;
                        break label141;
                     }
                  }

                  var9 = var5;
                  var15 = 0L;
                  var2 = 0;
                  var19 = false;
               }

               label277: {
                  int var13;
                  int var14;
                  byte var20;
                  byte var21;
                  byte var22;
                  label234: {
                     label253: {
                        label232: {
                           if (!var19) {
                              var2 = var1 + var9;
                              var13 = hashFunction(var0, var2);
                              var10 = var17[var13];
                              var15 = (long)(var5 - var10);
                              var17[var13] = var5;
                              if (var15 == 0L) {
                                 break label232;
                              }

                              if (var8 == 1) {
                                 if (var15 >= 8191L) {
                                    break label232;
                                 }
                              } else if (var15 >= 73725L) {
                                 break label232;
                              }

                              var13 = var10 + 1;
                              var14 = var0[var1 + var10];
                              var10 = var9 + 1;
                              if (var14 != var0[var2]) {
                                 break label232;
                              }

                              var14 = var13 + 1;
                              byte var18 = var0[var1 + var13];
                              var9 = var10 + 1;
                              if (var18 != var0[var1 + var10]) {
                                 break label232;
                              }

                              var2 = var14 + 1;
                              var22 = var0[var1 + var14];
                              var10 = var9 + 1;
                              if (var22 != var0[var1 + var9]) {
                                 break label232;
                              }

                              if (var8 == 2 && var15 >= 8191L) {
                                 var22 = var0[var1 + var10];
                                 var9 = var2 + 1;
                                 if (var22 == var0[var1 + var2]) {
                                    var21 = var0[var1 + var10 + 1];
                                    var2 = var9 + 1;
                                    if (var21 == var0[var1 + var9]) {
                                       var20 = 5;
                                       break label234;
                                    }
                                 }

                                 var10 = var6 + 1;
                                 var9 = var5 + 1;
                                 var3[var4 + var6] = var0[var1 + var5];
                                 var6 = var7 + 1;
                                 var5 = var10;
                                 var2 = var9;
                                 var7 = var6;
                                 if (var6 != 32) {
                                    break;
                                 }

                                 var6 = var10 + 1;
                                 var3[var4 + var10] = 31;
                                 var2 = var9;
                                 break label253;
                              }
                           }

                           var20 = 3;
                           break label234;
                        }

                        var10 = var6 + 1;
                        var9 = var5 + 1;
                        var3[var4 + var6] = var0[var1 + var5];
                        var6 = var7 + 1;
                        var5 = var10;
                        var2 = var9;
                        var7 = var6;
                        if (var6 != 32) {
                           break;
                        }

                        var6 = var10 + 1;
                        var3[var4 + var10] = 31;
                        var2 = var9;
                     }

                     var5 = var2;
                     break label277;
                  }

                  var9 = var20 + var5;
                  --var15;
                  if (var15 == 0L) {
                     var22 = var0[var1 + var9 - 1];
                     var10 = var2;

                     while(true) {
                        var2 = var9;
                        if (var9 >= var11) {
                           break;
                        }

                        if (var0[var1 + var10] != var22) {
                           var2 = var9;
                           break;
                        }

                        ++var9;
                        ++var10;
                     }
                  } else {
                     var10 = var2 + 1;
                     var22 = var0[var1 + var2];
                     var2 = var9 + 1;
                     if (var22 == var0[var1 + var9]) {
                        var9 = var10 + 1;
                        var22 = var0[var1 + var10];
                        var10 = var2 + 1;
                        if (var22 != var0[var1 + var2]) {
                           var2 = var10;
                        } else {
                           var2 = var9 + 1;
                           var22 = var0[var1 + var9];
                           var9 = var10 + 1;
                           if (var22 != var0[var1 + var10]) {
                              var2 = var9;
                           } else {
                              var10 = var2 + 1;
                              var22 = var0[var1 + var2];
                              var2 = var9 + 1;
                              if (var22 == var0[var1 + var9]) {
                                 var14 = var10 + 1;
                                 var21 = var0[var1 + var10];
                                 var9 = var2 + 1;
                                 if (var21 != var0[var1 + var2]) {
                                    var2 = var9;
                                 } else {
                                    var13 = var14 + 1;
                                    var21 = var0[var1 + var14];
                                    var2 = var9 + 1;
                                    if (var21 == var0[var1 + var9]) {
                                       var10 = var13 + 1;
                                       var22 = var0[var1 + var13];
                                       var9 = var2 + 1;
                                       if (var22 != var0[var1 + var2]) {
                                          var2 = var9;
                                       } else {
                                          var22 = var0[var1 + var10];
                                          var2 = var9 + 1;
                                          if (var22 == var0[var1 + var9]) {
                                             ++var10;
                                             var9 = var2;

                                             while(true) {
                                                var2 = var9;
                                                if (var9 >= var11) {
                                                   break;
                                                }

                                                var22 = var0[var1 + var10];
                                                var2 = var9 + 1;
                                                if (var22 != var0[var1 + var9]) {
                                                   break;
                                                }

                                                ++var10;
                                                var9 = var2;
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

                  if (var7 != 0) {
                     var3[var4 + var6 - var7 - 1] = (byte)(var7 - 1);
                  } else {
                     --var6;
                  }

                  var9 = var2 - 3;
                  var2 = var9 - var5;
                  if (var8 == 2) {
                     if (var15 < 8191L) {
                        if (var2 < 7) {
                           var5 = var6 + 1;
                           var3[var4 + var6] = (byte)((int)((long)(var2 << 5) + (var15 >>> 8)));
                           var2 = var5 + 1;
                           var3[var4 + var5] = (byte)((int)(var15 & 255L));
                        } else {
                           var5 = var6 + 1;
                           var3[var4 + var6] = (byte)((int)((var15 >>> 8) + 224L));
                           var6 = var2 - 7;
                           var2 = var5;

                           for(var5 = var6; var5 >= 255; ++var2) {
                              var3[var4 + var2] = -1;
                              var5 -= 255;
                           }

                           var6 = var2 + 1;
                           var3[var4 + var2] = (byte)var5;
                           var2 = var6 + 1;
                           var3[var4 + var6] = (byte)((int)(var15 & 255L));
                        }
                     } else if (var2 < 7) {
                        var15 -= 8191L;
                        var5 = var6 + 1;
                        var3[var4 + var6] = (byte)((var2 << 5) + 31);
                        var2 = var5 + 1;
                        var3[var4 + var5] = -1;
                        var5 = var2 + 1;
                        var3[var4 + var2] = (byte)((int)(var15 >>> 8));
                        var2 = var5 + 1;
                        var3[var4 + var5] = (byte)((int)(var15 & 255L));
                     } else {
                        var15 -= 8191L;
                        var5 = var6 + 1;
                        var3[var4 + var6] = -1;
                        var6 = var2 - 7;
                        var2 = var5;

                        for(var5 = var6; var5 >= 255; ++var2) {
                           var3[var4 + var2] = -1;
                           var5 -= 255;
                        }

                        var6 = var2 + 1;
                        var3[var4 + var2] = (byte)var5;
                        var2 = var6 + 1;
                        var3[var4 + var6] = -1;
                        var5 = var2 + 1;
                        var3[var4 + var2] = (byte)((int)(var15 >>> 8));
                        var2 = var5 + 1;
                        var3[var4 + var5] = (byte)((int)(var15 & 255L));
                     }
                  } else {
                     var5 = var2;
                     var7 = var6;
                     if (var2 > 262) {
                        while(true) {
                           var5 = var2;
                           var7 = var6;
                           if (var2 <= 262) {
                              break;
                           }

                           var5 = var6 + 1;
                           var3[var4 + var6] = (byte)((int)((var15 >>> 8) + 224L));
                           var6 = var5 + 1;
                           var3[var4 + var5] = -3;
                           var3[var4 + var6] = (byte)((int)(var15 & 255L));
                           var2 -= 262;
                           ++var6;
                        }
                     }

                     if (var5 < 7) {
                        var6 = var7 + 1;
                        var3[var4 + var7] = (byte)((int)((long)(var5 << 5) + (var15 >>> 8)));
                        var2 = var6 + 1;
                        var3[var4 + var6] = (byte)((int)(var15 & 255L));
                     } else {
                        var2 = var7 + 1;
                        var3[var4 + var7] = (byte)((int)((var15 >>> 8) + 224L));
                        var6 = var2 + 1;
                        var3[var4 + var2] = (byte)(var5 - 7);
                        var2 = var6 + 1;
                        var3[var4 + var6] = (byte)((int)(var15 & 255L));
                     }
                  }

                  var5 = hashFunction(var0, var1 + var9);
                  var6 = var9 + 1;
                  var17[var5] = var9;
                  var7 = hashFunction(var0, var1 + var6);
                  var5 = var6 + 1;
                  var17[var7] = var6;
                  var6 = var2 + 1;
                  var3[var4 + var2] = 31;
               }

               var7 = 0;
            }

            var6 = var5;
            var5 = var2;
         }
      }
   }

   static int decompress(byte[] var0, int var1, int var2, byte[] var3, int var4, int var5) {
      int var13 = (var0[var1] >> 5) + 1;
      if (var13 != 1 && var13 != 2) {
         throw new DecompressionException(String.format("invalid level: %d (expected: %d or %d)", var13, 1, 2));
      } else {
         long var17 = (long)(var0[var1 + 0] & 31);
         int var11 = 0;
         int var8 = 1;
         boolean var7 = true;

         while(true) {
            long var21 = (31L & var17) << 8;
            int var9;
            int var10;
            long var15;
            int var23;
            boolean var24;
            boolean var25;
            if (var17 >= 32L) {
               long var19;
               label105: {
                  var15 = (var17 >> 5) - 1L;
                  var19 = (long)var11;
                  var10 = (int)(var19 - var21);
                  if (var15 == 6L) {
                     if (var13 == 1) {
                        var15 += (long)(var0[var1 + var8] & 255);
                        var9 = var8 + 1;
                        var24 = var7;
                        break label105;
                     }

                     do {
                        var9 = var0[var1 + var8] & 255;
                        var15 += (long)var9;
                        ++var8;
                     } while(var9 == 255);

                     var9 = var8;
                  } else {
                     var9 = var8;
                  }

                  var24 = var7;
               }

               int var12;
               if (var13 == 1) {
                  var23 = var9 + 1;
                  var10 -= var0[var1 + var9] & 255;
               } else {
                  var12 = var9 + 1;
                  int var14 = var0[var1 + var9] & 255;
                  var9 = var10 - var14;
                  var10 = var9;
                  var23 = var12;
                  if (var14 == 255) {
                     var10 = var9;
                     var23 = var12;
                     if (var21 == 7936L) {
                        var9 = var12 + 1;
                        var21 = (long)((var0[var1 + var12] & 255) << 8);
                        var23 = var9 + 1;
                        var10 = (int)(var19 - (var21 + (long)(var0[var1 + var9] & 255)) - 8191L);
                     }
                  }
               }

               if (var19 + var15 + 3L > (long)var5) {
                  return 0;
               }

               if (var10 - 1 < 0) {
                  return 0;
               }

               if (var23 < var2) {
                  var9 = var23 + 1;
                  var17 = (long)(var0[var1 + var23] & 255);
                  var23 = var9;
                  var25 = var24;
               } else {
                  var25 = false;
               }

               if (var10 == var11) {
                  byte var6 = var3[var4 + var10 - 1];
                  var8 = var11 + 1;
                  var3[var4 + var11] = var6;
                  var10 = var8 + 1;
                  var3[var4 + var8] = var6;
                  var8 = var10 + 1;

                  for(var3[var4 + var10] = var6; var15 != 0L; ++var8) {
                     var3[var4 + var8] = var6;
                     --var15;
                  }

                  var10 = var8;
                  var8 = var23;
                  var15 = var17;
                  var23 = var10;
               } else {
                  var12 = var10 - 1;
                  var10 = var11 + 1;
                  var8 = var12 + 1;
                  var3[var4 + var11] = var3[var4 + var12];
                  var12 = var10 + 1;
                  var11 = var8 + 1;
                  var3[var4 + var10] = var3[var4 + var8];
                  var8 = var12 + 1;
                  var10 = var11 + 1;

                  for(var3[var4 + var12] = var3[var4 + var11]; var15 != 0L; ++var10) {
                     var3[var4 + var8] = var3[var4 + var10];
                     --var15;
                     ++var8;
                  }

                  var10 = var23;
                  var15 = var17;
                  var23 = var8;
                  var8 = var10;
               }
            } else {
               var15 = var17 + 1L;
               if ((long)var11 + var15 > (long)var5) {
                  return 0;
               }

               if ((long)var8 + var15 > (long)var2) {
                  return 0;
               }

               var23 = var11 + 1;
               var9 = var8 + 1;
               var3[var4 + var11] = var0[var1 + var8];
               --var15;

               while(var15 != 0L) {
                  var3[var4 + var23] = var0[var1 + var9];
                  --var15;
                  ++var23;
                  ++var9;
               }

               if (var9 < var2) {
                  var24 = true;
               } else {
                  var24 = false;
               }

               if (var24) {
                  var15 = (long)(var0[var1 + var9] & 255);
                  var10 = var9 + 1;
                  var25 = var24;
                  var8 = var10;
               } else {
                  var25 = var24;
                  var8 = var9;
               }
            }

            if (!var25) {
               return var23;
            }

            var17 = var15;
            var11 = var23;
            var7 = var25;
         }
      }
   }

   private static int hashFunction(byte[] var0, int var1) {
      int var2 = readU16(var0, var1);
      return (readU16(var0, var1 + 1) ^ var2 >> 3 ^ var2) & 8191;
   }

   private static int readU16(byte[] var0, int var1) {
      int var2 = var1 + 1;
      if (var2 >= var0.length) {
         return var0[var1] & 255;
      } else {
         byte var3 = var0[var2];
         return var0[var1] & 255 | (var3 & 255) << 8;
      }
   }
}
