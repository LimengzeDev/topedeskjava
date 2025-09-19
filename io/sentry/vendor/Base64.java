package io.sentry.vendor;

import java.io.UnsupportedEncodingException;

public class Base64 {
   static final boolean $assertionsDisabled = false;
   public static final int CRLF = 4;
   public static final int DEFAULT = 0;
   public static final int NO_CLOSE = 16;
   public static final int NO_PADDING = 1;
   public static final int NO_WRAP = 2;
   public static final int URL_SAFE = 8;

   private Base64() {
   }

   public static byte[] decode(String var0, int var1) {
      return decode(var0.getBytes(), var1);
   }

   public static byte[] decode(byte[] var0, int var1) {
      return decode(var0, 0, var0.length, var1);
   }

   public static byte[] decode(byte[] var0, int var1, int var2, int var3) {
      Decoder var4 = new Decoder(var3, new byte[var2 * 3 / 4]);
      if (var4.process(var0, var1, var2, true)) {
         if (var4.op == var4.output.length) {
            return var4.output;
         } else {
            var0 = new byte[var4.op];
            System.arraycopy(var4.output, 0, var0, 0, var4.op);
            return var0;
         }
      } else {
         throw new IllegalArgumentException("bad base-64");
      }
   }

   public static byte[] encode(byte[] var0, int var1) {
      return encode(var0, 0, var0.length, var1);
   }

   public static byte[] encode(byte[] var0, int var1, int var2, int var3) {
      Encoder var8 = new Encoder(var3, (byte[])null);
      int var4 = var2 / 3 * 4;
      boolean var7 = var8.do_padding;
      byte var5 = 2;
      if (var7) {
         var3 = var4;
         if (var2 % 3 > 0) {
            var3 = var4 + 4;
         }
      } else {
         var3 = var2 % 3;
         if (var3 != 1) {
            if (var3 != 2) {
               var3 = var4;
            } else {
               var3 = var4 + 3;
            }
         } else {
            var3 = var4 + 2;
         }
      }

      var4 = var3;
      if (var8.do_newline) {
         var4 = var3;
         if (var2 > 0) {
            int var6 = (var2 - 1) / 57;
            byte var9;
            if (var8.do_cr) {
               var9 = var5;
            } else {
               var9 = 1;
            }

            var4 = var3 + (var6 + 1) * var9;
         }
      }

      var8.output = new byte[var4];
      var8.process(var0, var1, var2, true);
      return var8.output;
   }

   public static String encodeToString(byte[] var0, int var1) {
      try {
         String var3 = new String(encode(var0, var1), "US-ASCII");
         return var3;
      } catch (UnsupportedEncodingException var2) {
         throw new AssertionError(var2);
      }
   }

   public static String encodeToString(byte[] var0, int var1, int var2, int var3) {
      try {
         String var5 = new String(encode(var0, var1, var2, var3), "US-ASCII");
         return var5;
      } catch (UnsupportedEncodingException var4) {
         throw new AssertionError(var4);
      }
   }

   abstract static class Coder {
      public int op;
      public byte[] output;

      public abstract int maxOutputSize(int var1);

      public abstract boolean process(byte[] var1, int var2, int var3, boolean var4);
   }

   static class Decoder extends Coder {
      private static final int[] DECODE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
      private static final int[] DECODE_WEBSAFE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
      private static final int EQUALS = -2;
      private static final int SKIP = -1;
      private final int[] alphabet;
      private int state;
      private int value;

      public Decoder(int var1, byte[] var2) {
         this.output = var2;
         int[] var3;
         if ((var1 & 8) == 0) {
            var3 = DECODE;
         } else {
            var3 = DECODE_WEBSAFE;
         }

         this.alphabet = var3;
         this.state = 0;
         this.value = 0;
      }

      public int maxOutputSize(int var1) {
         return var1 * 3 / 4 + 10;
      }

      public boolean process(byte[] var1, int var2, int var3, boolean var4) {
         int var9 = this.state;
         if (var9 == 6) {
            return false;
         } else {
            int var10 = var3 + var2;
            int var5 = this.value;
            byte[] var12 = this.output;
            int[] var11 = this.alphabet;
            var3 = 0;
            int var6 = var2;
            var2 = var5;
            var5 = var6;

            label142: {
               int var7;
               while(true) {
                  var7 = var2;
                  var6 = var3;
                  if (var5 >= var10) {
                     break;
                  }

                  int var8 = var5;
                  var6 = var2;
                  var7 = var3;
                  if (var9 == 0) {
                     while(true) {
                        var7 = var5 + 4;
                        if (var7 > var10) {
                           break;
                        }

                        var6 = var11[var1[var5] & 255] << 18 | var11[var1[var5 + 1] & 255] << 12 | var11[var1[var5 + 2] & 255] << 6 | var11[var1[var5 + 3] & 255];
                        var2 = var6;
                        if (var6 < 0) {
                           break;
                        }

                        var12[var3 + 2] = (byte)var6;
                        var12[var3 + 1] = (byte)(var6 >> 8);
                        var12[var3] = (byte)(var6 >> 16);
                        var3 += 3;
                        var5 = var7;
                        var2 = var6;
                     }

                     var8 = var5;
                     var6 = var2;
                     var7 = var3;
                     if (var5 >= var10) {
                        var7 = var2;
                        var6 = var3;
                        break;
                     }
                  }

                  label101: {
                     var5 = var11[var1[var8] & 255];
                     if (var9 != 0) {
                        if (var9 != 1) {
                           if (var9 != 2) {
                              if (var9 != 3) {
                                 if (var9 != 4) {
                                    if (var9 != 5) {
                                       var2 = var9;
                                       var3 = var7;
                                    } else {
                                       var2 = var9;
                                       var3 = var7;
                                       if (var5 != -1) {
                                          this.state = 6;
                                          return false;
                                       }
                                    }
                                 } else if (var5 == -2) {
                                    var2 = var9 + 1;
                                    var3 = var7;
                                 } else {
                                    var2 = var9;
                                    var3 = var7;
                                    if (var5 != -1) {
                                       this.state = 6;
                                       return false;
                                    }
                                 }
                              } else if (var5 >= 0) {
                                 var6 = var5 | var6 << 6;
                                 var12[var7 + 2] = (byte)var6;
                                 var12[var7 + 1] = (byte)(var6 >> 8);
                                 var12[var7] = (byte)(var6 >> 16);
                                 var3 = var7 + 3;
                                 var2 = 0;
                              } else if (var5 == -2) {
                                 var12[var7 + 1] = (byte)(var6 >> 2);
                                 var12[var7] = (byte)(var6 >> 10);
                                 var3 = var7 + 2;
                                 var2 = 5;
                              } else {
                                 var2 = var9;
                                 var3 = var7;
                                 if (var5 != -1) {
                                    this.state = 6;
                                    return false;
                                 }
                              }
                              break label101;
                           }

                           if (var5 < 0) {
                              if (var5 == -2) {
                                 var12[var7] = (byte)(var6 >> 4);
                                 var3 = var7 + 1;
                                 var2 = 4;
                              } else {
                                 var2 = var9;
                                 var3 = var7;
                                 if (var5 != -1) {
                                    this.state = 6;
                                    return false;
                                 }
                              }
                              break label101;
                           }
                        } else if (var5 < 0) {
                           var2 = var9;
                           var3 = var7;
                           if (var5 != -1) {
                              this.state = 6;
                              return false;
                           }
                           break label101;
                        }

                        var2 = var5 | var6 << 6;
                     } else {
                        if (var5 < 0) {
                           var2 = var9;
                           var3 = var7;
                           if (var5 != -1) {
                              this.state = 6;
                              return false;
                           }
                           break label101;
                        }

                        var2 = var5;
                     }

                     var3 = var9 + 1;
                     var6 = var2;
                     var2 = var3;
                     var3 = var7;
                  }

                  var5 = var8 + 1;
                  var9 = var2;
                  var2 = var6;
               }

               if (!var4) {
                  this.state = var9;
                  this.value = var7;
                  this.op = var6;
                  return true;
               }

               if (var9 != 1) {
                  if (var9 == 2) {
                     var12[var6] = (byte)(var7 >> 4);
                     ++var6;
                     break label142;
                  }

                  if (var9 == 3) {
                     var2 = var6 + 1;
                     var12[var6] = (byte)(var7 >> 10);
                     var6 = var2 + 1;
                     var12[var2] = (byte)(var7 >> 2);
                     break label142;
                  }

                  if (var9 != 4) {
                     break label142;
                  }

                  this.state = 6;
               } else {
                  this.state = 6;
               }

               return false;
            }

            this.state = var9;
            this.op = var6;
            return true;
         }
      }
   }

   static class Encoder extends Coder {
      static final boolean $assertionsDisabled = false;
      private static final byte[] ENCODE = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
      private static final byte[] ENCODE_WEBSAFE = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
      public static final int LINE_GROUPS = 19;
      private final byte[] alphabet;
      private int count;
      public final boolean do_cr;
      public final boolean do_newline;
      public final boolean do_padding;
      private final byte[] tail;
      int tailLen;

      public Encoder(int var1, byte[] var2) {
         this.output = var2;
         boolean var4 = true;
         boolean var3;
         if ((var1 & 1) == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.do_padding = var3;
         if ((var1 & 2) == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.do_newline = var3;
         if ((var1 & 4) == 0) {
            var4 = false;
         }

         this.do_cr = var4;
         if ((var1 & 8) == 0) {
            var2 = ENCODE;
         } else {
            var2 = ENCODE_WEBSAFE;
         }

         this.alphabet = var2;
         this.tail = new byte[2];
         this.tailLen = 0;
         byte var5;
         if (var3) {
            var5 = 19;
         } else {
            var5 = -1;
         }

         this.count = var5;
      }

      public int maxOutputSize(int var1) {
         return var1 * 8 / 5 + 10;
      }

      public boolean process(byte[] var1, int var2, int var3, boolean var4) {
         int var5;
         int var6;
         int var7;
         byte var8;
         int var9;
         int var10;
         byte[] var11;
         byte[] var12;
         byte var14;
         label109: {
            var11 = this.alphabet;
            var12 = this.output;
            var5 = this.count;
            var9 = var3 + var2;
            var3 = this.tailLen;
            var8 = 0;
            var7 = 0;
            if (var3 != 1) {
               if (var3 == 2) {
                  var3 = var2 + 1;
                  if (var3 <= var9) {
                     byte[] var13 = this.tail;
                     var6 = var13[0];
                     var2 = (var13[1] & 255) << 8 | (var6 & 255) << 16 | var1[var2] & 255;
                     this.tailLen = 0;
                     break label109;
                  }
               }
            } else if (var2 + 2 <= var9) {
               var10 = this.tail[0];
               var6 = var2 + 1;
               var14 = var1[var2];
               var3 = var6 + 1;
               var2 = var1[var6] & 255 | (var10 & 255) << 16 | (var14 & 255) << 8;
               this.tailLen = 0;
               break label109;
            }

            var6 = -1;
            var3 = var2;
            var2 = var6;
         }

         if (var2 != -1) {
            var12[0] = var11[var2 >> 18 & 63];
            var12[1] = var11[var2 >> 12 & 63];
            var12[2] = var11[var2 >> 6 & 63];
            var12[3] = var11[var2 & 63];
            --var5;
            if (var5 == 0) {
               if (this.do_cr) {
                  var14 = 5;
                  var12[4] = 13;
               } else {
                  var14 = 4;
               }

               var5 = var14 + 1;
               var12[var14] = 10;
               var2 = var5;
               var5 = 19;
            } else {
               var2 = 4;
            }
         } else {
            var2 = 0;
         }

         while(true) {
            var6 = var3 + 3;
            if (var6 > var9) {
               if (var4) {
                  label100: {
                     var10 = this.tailLen;
                     byte var16;
                     if (var3 - var10 == var9 - 1) {
                        byte var15;
                        if (var10 > 0) {
                           var16 = this.tail[0];
                           var15 = 1;
                        } else {
                           var16 = var1[var3];
                           var15 = (byte)var7;
                        }

                        var6 = (var16 & 255) << 4;
                        this.tailLen = var10 - var15;
                        var7 = var2 + 1;
                        var12[var2] = var11[var6 >> 6 & 63];
                        var3 = var7 + 1;
                        var12[var7] = var11[var6 & 63];
                        var2 = var3;
                        if (this.do_padding) {
                           var6 = var3 + 1;
                           var12[var3] = 61;
                           var2 = var6 + 1;
                           var12[var6] = 61;
                        }

                        var6 = var2;
                        if (!this.do_newline) {
                           break label100;
                        }

                        var3 = var2;
                        if (this.do_cr) {
                           var12[var2] = 13;
                           var3 = var2 + 1;
                        }

                        var2 = var3 + 1;
                        var12[var3] = 10;
                     } else {
                        if (var3 - var10 == var9 - 2) {
                           byte var17;
                           if (var10 > 1) {
                              var17 = this.tail[0];
                              var16 = 1;
                           } else {
                              var17 = var1[var3];
                              ++var3;
                              var16 = var8;
                           }

                           byte var19;
                           if (var10 > 0) {
                              var1 = this.tail;
                              var3 = var16 + 1;
                              var19 = var1[var16];
                           } else {
                              byte var18 = var1[var3];
                              var3 = var16;
                              var19 = var18;
                           }

                           var6 = (var17 & 255) << 10 | (var19 & 255) << 2;
                           this.tailLen = var10 - var3;
                           var3 = var2 + 1;
                           var12[var2] = var11[var6 >> 12 & 63];
                           var2 = var3 + 1;
                           var12[var3] = var11[var6 >> 6 & 63];
                           var3 = var2 + 1;
                           var12[var2] = var11[var6 & 63];
                           var2 = var3;
                           if (this.do_padding) {
                              var12[var3] = 61;
                              var2 = var3 + 1;
                           }

                           var3 = var2;
                           if (this.do_newline) {
                              var3 = var2;
                              if (this.do_cr) {
                                 var12[var2] = 13;
                                 var3 = var2 + 1;
                              }

                              var12[var3] = 10;
                              ++var3;
                           }

                           var6 = var3;
                           break label100;
                        }

                        var6 = var2;
                        if (!this.do_newline) {
                           break label100;
                        }

                        var6 = var2;
                        if (var2 <= 0) {
                           break label100;
                        }

                        var6 = var2;
                        if (var5 == 19) {
                           break label100;
                        }

                        var3 = var2;
                        if (this.do_cr) {
                           var12[var2] = 13;
                           var3 = var2 + 1;
                        }

                        var2 = var3 + 1;
                        var12[var3] = 10;
                     }

                     var6 = var2;
                  }
               } else if (var3 == var9 - 1) {
                  var11 = this.tail;
                  var6 = this.tailLen++;
                  var11[var6] = var1[var3];
                  var6 = var2;
               } else {
                  var6 = var2;
                  if (var3 == var9 - 2) {
                     var11 = this.tail;
                     var6 = this.tailLen;
                     var7 = var6 + 1;
                     this.tailLen = var7;
                     var11[var6] = var1[var3];
                     this.tailLen = var7 + 1;
                     var11[var7] = var1[var3 + 1];
                     var6 = var2;
                  }
               }

               this.op = var6;
               this.count = var5;
               return true;
            }

            var10 = var1[var3];
            var3 = (var1[var3 + 1] & 255) << 8 | (var10 & 255) << 16 | var1[var3 + 2] & 255;
            var12[var2] = var11[var3 >> 18 & 63];
            var12[var2 + 1] = var11[var3 >> 12 & 63];
            var12[var2 + 2] = var11[var3 >> 6 & 63];
            var12[var2 + 3] = var11[var3 & 63];
            var2 += 4;
            --var5;
            if (var5 == 0) {
               var3 = var2;
               if (this.do_cr) {
                  var12[var2] = 13;
                  var3 = var2 + 1;
               }

               var12[var3] = 10;
               var2 = var3 + 1;
               var3 = var6;
               var5 = 19;
            } else {
               var3 = var6;
            }
         }
      }
   }
}
