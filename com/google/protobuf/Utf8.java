package com.google.protobuf;

import java.nio.ByteBuffer;

final class Utf8 {
   private static final long ASCII_MASK_LONG = -9187201950435737472L;
   public static final int COMPLETE = 0;
   public static final int MALFORMED = -1;
   static final int MAX_BYTES_PER_CHAR = 3;
   private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
   private static final Processor processor;

   static {
      Object var0;
      if (Utf8.UnsafeProcessor.isAvailable() && !Android.isOnAndroidDevice()) {
         var0 = new UnsafeProcessor();
      } else {
         var0 = new SafeProcessor();
      }

      processor = (Processor)var0;
   }

   private Utf8() {
   }

   static String decodeUtf8(ByteBuffer var0, int var1, int var2) throws InvalidProtocolBufferException {
      return processor.decodeUtf8(var0, var1, var2);
   }

   static String decodeUtf8(byte[] var0, int var1, int var2) throws InvalidProtocolBufferException {
      return processor.decodeUtf8(var0, var1, var2);
   }

   static int encode(CharSequence var0, byte[] var1, int var2, int var3) {
      return processor.encodeUtf8(var0, var1, var2, var3);
   }

   static void encodeUtf8(CharSequence var0, ByteBuffer var1) {
      processor.encodeUtf8(var0, var1);
   }

   static int encodedLength(CharSequence var0) {
      int var4 = var0.length();

      int var2;
      for(var2 = 0; var2 < var4 && var0.charAt(var2) < 128; ++var2) {
      }

      int var1 = var4;

      int var3;
      while(true) {
         var3 = var1;
         if (var2 >= var4) {
            break;
         }

         char var6 = var0.charAt(var2);
         if (var6 >= 2048) {
            var3 = var1 + encodedLengthGeneral(var0, var2);
            break;
         }

         var1 += 127 - var6 >>> 31;
         ++var2;
      }

      if (var3 >= var4) {
         return var3;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("UTF-8 length does not fit in int: ");
         var5.append((long)var3 + 4294967296L);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private static int encodedLengthGeneral(CharSequence var0, int var1) {
      int var5 = var0.length();

      int var2;
      int var3;
      for(var2 = 0; var1 < var5; var1 = var3 + 1) {
         char var6 = var0.charAt(var1);
         if (var6 < 2048) {
            var2 += 127 - var6 >>> 31;
            var3 = var1;
         } else {
            int var4 = var2 + 2;
            var2 = var4;
            var3 = var1;
            if ('\ud800' <= var6) {
               var2 = var4;
               var3 = var1;
               if (var6 <= '\udfff') {
                  if (Character.codePointAt(var0, var1) < 65536) {
                     throw new UnpairedSurrogateException(var1, var5);
                  }

                  var3 = var1 + 1;
                  var2 = var4;
               }
            }
         }
      }

      return var2;
   }

   private static int estimateConsecutiveAscii(ByteBuffer var0, int var1, int var2) {
      int var3;
      for(var3 = var1; var3 < var2 - 7 && (var0.getLong(var3) & -9187201950435737472L) == 0L; var3 += 8) {
      }

      return var3 - var1;
   }

   private static int incompleteStateFor(int var0) {
      int var1 = var0;
      if (var0 > -12) {
         var1 = -1;
      }

      return var1;
   }

   private static int incompleteStateFor(int var0, int var1) {
      if (var0 <= -12 && var1 <= -65) {
         var0 ^= var1 << 8;
      } else {
         var0 = -1;
      }

      return var0;
   }

   private static int incompleteStateFor(int var0, int var1, int var2) {
      if (var0 <= -12 && var1 <= -65 && var2 <= -65) {
         var0 = var0 ^ var1 << 8 ^ var2 << 16;
      } else {
         var0 = -1;
      }

      return var0;
   }

   private static int incompleteStateFor(ByteBuffer var0, int var1, int var2, int var3) {
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               return incompleteStateFor(var1, var0.get(var2), var0.get(var2 + 1));
            } else {
               throw new AssertionError();
            }
         } else {
            return incompleteStateFor(var1, var0.get(var2));
         }
      } else {
         return incompleteStateFor(var1);
      }
   }

   private static int incompleteStateFor(byte[] var0, int var1, int var2) {
      byte var3 = var0[var1 - 1];
      var2 -= var1;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               return incompleteStateFor(var3, var0[var1], var0[var1 + 1]);
            } else {
               throw new AssertionError();
            }
         } else {
            return incompleteStateFor(var3, var0[var1]);
         }
      } else {
         return incompleteStateFor(var3);
      }
   }

   static boolean isValidUtf8(ByteBuffer var0) {
      return processor.isValidUtf8(var0, var0.position(), var0.remaining());
   }

   public static boolean isValidUtf8(byte[] var0) {
      return processor.isValidUtf8((byte[])var0, 0, var0.length);
   }

   public static boolean isValidUtf8(byte[] var0, int var1, int var2) {
      return processor.isValidUtf8(var0, var1, var2);
   }

   static int partialIsValidUtf8(int var0, ByteBuffer var1, int var2, int var3) {
      return processor.partialIsValidUtf8(var0, var1, var2, var3);
   }

   public static int partialIsValidUtf8(int var0, byte[] var1, int var2, int var3) {
      return processor.partialIsValidUtf8(var0, var1, var2, var3);
   }

   private static class DecodeUtil {
      private static void handleFourBytes(byte var0, byte var1, byte var2, byte var3, char[] var4, int var5) throws InvalidProtocolBufferException {
         if (!isNotTrailingByte(var1) && (var0 << 28) + var1 + 112 >> 30 == 0 && !isNotTrailingByte(var2) && !isNotTrailingByte(var3)) {
            var0 = (var0 & 7) << 18 | trailingByteValue(var1) << 12 | trailingByteValue(var2) << 6 | trailingByteValue(var3);
            var4[var5] = highSurrogate(var0);
            var4[var5 + 1] = lowSurrogate(var0);
         } else {
            throw InvalidProtocolBufferException.invalidUtf8();
         }
      }

      private static void handleOneByte(byte var0, char[] var1, int var2) {
         var1[var2] = (char)var0;
      }

      private static void handleThreeBytes(byte var0, byte var1, byte var2, char[] var3, int var4) throws InvalidProtocolBufferException {
         if (!isNotTrailingByte(var1) && (var0 != -32 || var1 >= -96) && (var0 != -19 || var1 < -96) && !isNotTrailingByte(var2)) {
            var3[var4] = (char)((var0 & 15) << 12 | trailingByteValue(var1) << 6 | trailingByteValue(var2));
         } else {
            throw InvalidProtocolBufferException.invalidUtf8();
         }
      }

      private static void handleTwoBytes(byte var0, byte var1, char[] var2, int var3) throws InvalidProtocolBufferException {
         if (var0 >= -62 && !isNotTrailingByte(var1)) {
            var2[var3] = (char)((var0 & 31) << 6 | trailingByteValue(var1));
         } else {
            throw InvalidProtocolBufferException.invalidUtf8();
         }
      }

      private static char highSurrogate(int var0) {
         return (char)((var0 >>> 10) + 'ퟀ');
      }

      private static boolean isNotTrailingByte(byte var0) {
         boolean var1;
         if (var0 > -65) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static boolean isOneByte(byte var0) {
         boolean var1;
         if (var0 >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static boolean isThreeBytes(byte var0) {
         boolean var1;
         if (var0 < -16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static boolean isTwoBytes(byte var0) {
         boolean var1;
         if (var0 < -32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static char lowSurrogate(int var0) {
         return (char)((var0 & 1023) + '\udc00');
      }

      private static int trailingByteValue(byte var0) {
         return var0 & 63;
      }
   }

   abstract static class Processor {
      private static int partialIsValidUtf8(ByteBuffer var0, int var1, int var2) {
         var1 += Utf8.estimateConsecutiveAscii(var0, var1, var2);

         while(true) {
            int var3;
            byte var4;
            do {
               if (var1 >= var2) {
                  return 0;
               }

               var3 = var1 + 1;
               var4 = var0.get(var1);
               var1 = var3;
            } while(var4 >= 0);

            if (var4 < -32) {
               if (var3 >= var2) {
                  return var4;
               }

               if (var4 < -62 || var0.get(var3) > -65) {
                  return -1;
               }

               var1 = var3 + 1;
            } else {
               byte var5;
               if (var4 < -16) {
                  if (var3 >= var2 - 1) {
                     return Utf8.incompleteStateFor(var0, var4, var3, var2 - var3);
                  }

                  var1 = var3 + 1;
                  var5 = var0.get(var3);
                  if (var5 > -65 || var4 == -32 && var5 < -96 || var4 == -19 && var5 >= -96 || var0.get(var1) > -65) {
                     return -1;
                  }

                  ++var1;
               } else {
                  if (var3 >= var2 - 2) {
                     return Utf8.incompleteStateFor(var0, var4, var3, var2 - var3);
                  }

                  var1 = var3 + 1;
                  var5 = var0.get(var3);
                  if (var5 <= -65 && (var4 << 28) + var5 + 112 >> 30 == 0) {
                     var3 = var1 + 1;
                     if (var0.get(var1) <= -65) {
                        var1 = var3 + 1;
                        if (var0.get(var3) <= -65) {
                           continue;
                        }
                     }
                  }

                  return -1;
               }
            }
         }
      }

      final String decodeUtf8(ByteBuffer var1, int var2, int var3) throws InvalidProtocolBufferException {
         if (var1.hasArray()) {
            int var4 = var1.arrayOffset();
            return this.decodeUtf8(var1.array(), var4 + var2, var3);
         } else {
            return var1.isDirect() ? this.decodeUtf8Direct(var1, var2, var3) : this.decodeUtf8Default(var1, var2, var3);
         }
      }

      abstract String decodeUtf8(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException;

      final String decodeUtf8Default(ByteBuffer var1, int var2, int var3) throws InvalidProtocolBufferException {
         if ((var2 | var3 | var1.limit() - var2 - var3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", var1.limit(), var2, var3));
         } else {
            int var7 = var2 + var3;
            char[] var8 = new char[var3];

            byte var4;
            for(var3 = 0; var2 < var7; ++var3) {
               var4 = var1.get(var2);
               if (!Utf8.DecodeUtil.isOneByte(var4)) {
                  break;
               }

               ++var2;
               Utf8.DecodeUtil.handleOneByte(var4, var8, var3);
            }

            int var6 = var3;
            var3 = var2;
            var2 = var6;

            while(true) {
               while(var3 < var7) {
                  var6 = var3 + 1;
                  var4 = var1.get(var3);
                  if (Utf8.DecodeUtil.isOneByte(var4)) {
                     var3 = var2 + 1;
                     Utf8.DecodeUtil.handleOneByte(var4, var8, var2);
                     var2 = var3;

                     for(var3 = var6; var3 < var7; ++var2) {
                        var4 = var1.get(var3);
                        if (!Utf8.DecodeUtil.isOneByte(var4)) {
                           break;
                        }

                        ++var3;
                        Utf8.DecodeUtil.handleOneByte(var4, var8, var2);
                     }
                  } else if (Utf8.DecodeUtil.isTwoBytes(var4)) {
                     if (var6 >= var7) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     Utf8.DecodeUtil.handleTwoBytes(var4, var1.get(var6), var8, var2);
                     var3 = var6 + 1;
                     ++var2;
                  } else if (Utf8.DecodeUtil.isThreeBytes(var4)) {
                     if (var6 >= var7 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     Utf8.DecodeUtil.handleThreeBytes(var4, var1.get(var6), var1.get(var3), var8, var2);
                     ++var3;
                     ++var2;
                  } else {
                     if (var6 >= var7 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     byte var5 = var1.get(var6);
                     var6 = var3 + 1;
                     Utf8.DecodeUtil.handleFourBytes(var4, var5, var1.get(var3), var1.get(var6), var8, var2);
                     var3 = var6 + 1;
                     var2 = var2 + 1 + 1;
                  }
               }

               return new String(var8, 0, var2);
            }
         }
      }

      abstract String decodeUtf8Direct(ByteBuffer var1, int var2, int var3) throws InvalidProtocolBufferException;

      abstract int encodeUtf8(CharSequence var1, byte[] var2, int var3, int var4);

      final void encodeUtf8(CharSequence var1, ByteBuffer var2) {
         if (var2.hasArray()) {
            int var3 = var2.arrayOffset();
            var2.position(Utf8.encode(var1, var2.array(), var2.position() + var3, var2.remaining()) - var3);
         } else if (var2.isDirect()) {
            this.encodeUtf8Direct(var1, var2);
         } else {
            this.encodeUtf8Default(var1, var2);
         }

      }

      final void encodeUtf8Default(CharSequence var1, ByteBuffer var2) {
         int var11 = var1.length();
         int var7 = var2.position();
         int var6 = 0;

         int var8;
         int var9;
         label217: {
            label216:
            while(true) {
               int var10;
               boolean var10001;
               if (var6 < var11) {
                  var9 = var7;
                  var8 = var6;

                  try {
                     var10 = var1.charAt(var6);
                  } catch (IndexOutOfBoundsException var24) {
                     var10001 = false;
                     break;
                  }

                  if (var10 < 128) {
                     var9 = var7;
                     var8 = var6;

                     try {
                        var2.put(var7 + var6, (byte)var10);
                     } catch (IndexOutOfBoundsException var14) {
                        var10001 = false;
                        break;
                     }

                     ++var6;
                     continue;
                  }
               }

               if (var6 == var11) {
                  var9 = var7;
                  var8 = var6;

                  try {
                     var2.position(var7 + var6);
                     return;
                  } catch (IndexOutOfBoundsException var15) {
                     var10001 = false;
                     break;
                  }
               }

               var7 += var6;

               while(true) {
                  if (var6 < var11) {
                     var9 = var7;
                     var8 = var6;

                     char var5;
                     try {
                        var5 = var1.charAt(var6);
                     } catch (IndexOutOfBoundsException var23) {
                        var10001 = false;
                        break label216;
                     }

                     label207: {
                        label226: {
                           label232: {
                              if (var5 < 128) {
                                 var9 = var7;
                                 var8 = var6;

                                 try {
                                    var2.put(var7, (byte)var5);
                                 } catch (IndexOutOfBoundsException var22) {
                                    var10001 = false;
                                    break label216;
                                 }
                              } else {
                                 byte var3;
                                 if (var5 < 2048) {
                                    var9 = var7 + 1;
                                    var3 = (byte)(var5 >>> 6 | 192);
                                    var8 = var9;

                                    try {
                                       var2.put(var7, var3);
                                    } catch (IndexOutOfBoundsException var33) {
                                       var10001 = false;
                                       break label226;
                                    }

                                    var8 = var9;

                                    try {
                                       var2.put(var9, (byte)(var5 & 63 | 128));
                                    } catch (IndexOutOfBoundsException var32) {
                                       var10001 = false;
                                       break label226;
                                    }

                                    var7 = var9;
                                 } else if (var5 >= '\ud800' && '\udfff' >= var5) {
                                    var8 = var6 + 1;
                                    if (var8 == var11) {
                                       break label232;
                                    }

                                    var6 = var7;

                                    char var4;
                                    try {
                                       var4 = var1.charAt(var8);
                                    } catch (IndexOutOfBoundsException var27) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var6 = var7;

                                    label196: {
                                       try {
                                          if (Character.isSurrogatePair(var5, var4)) {
                                             break label196;
                                          }
                                       } catch (IndexOutOfBoundsException var34) {
                                          var10001 = false;
                                          break label207;
                                       }

                                       var6 = var8;
                                       break label232;
                                    }

                                    var6 = var7;

                                    int var12;
                                    try {
                                       var12 = Character.toCodePoint(var5, var4);
                                    } catch (IndexOutOfBoundsException var26) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var9 = var7 + 1;
                                    var3 = (byte)(var12 >>> 18 | 240);
                                    var6 = var9;

                                    try {
                                       var2.put(var7, var3);
                                    } catch (IndexOutOfBoundsException var30) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var10 = var9 + 1;
                                    var3 = (byte)(var12 >>> 12 & 63 | 128);
                                    var6 = var10;

                                    try {
                                       var2.put(var9, var3);
                                    } catch (IndexOutOfBoundsException var25) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var7 = var10 + 1;
                                    var3 = (byte)(var12 >>> 6 & 63 | 128);
                                    var6 = var7;

                                    try {
                                       var2.put(var10, var3);
                                    } catch (IndexOutOfBoundsException var29) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var6 = var7;

                                    try {
                                       var2.put(var7, (byte)(var12 & 63 | 128));
                                    } catch (IndexOutOfBoundsException var28) {
                                       var10001 = false;
                                       break label207;
                                    }

                                    var6 = var8;
                                 } else {
                                    var10 = var7 + 1;
                                    var3 = (byte)(var5 >>> 12 | 224);
                                    var8 = var10;

                                    try {
                                       var2.put(var7, var3);
                                    } catch (IndexOutOfBoundsException var31) {
                                       var10001 = false;
                                       break label226;
                                    }

                                    var7 = var10 + 1;
                                    var3 = (byte)(var5 >>> 6 & 63 | 128);
                                    var9 = var7;
                                    var8 = var6;

                                    try {
                                       var2.put(var10, var3);
                                    } catch (IndexOutOfBoundsException var21) {
                                       var10001 = false;
                                       break label216;
                                    }

                                    var9 = var7;
                                    var8 = var6;

                                    try {
                                       var2.put(var7, (byte)(var5 & 63 | 128));
                                    } catch (IndexOutOfBoundsException var20) {
                                       var10001 = false;
                                       break label216;
                                    }
                                 }
                              }

                              ++var6;
                              ++var7;
                              continue;
                           }

                           var9 = var7;
                           var8 = var6;

                           UnpairedSurrogateException var13;
                           try {
                              var13 = new UnpairedSurrogateException;
                           } catch (IndexOutOfBoundsException var19) {
                              var10001 = false;
                              break label216;
                           }

                           var9 = var7;
                           var8 = var6;

                           try {
                              var13.<init>(var6, var11);
                           } catch (IndexOutOfBoundsException var18) {
                              var10001 = false;
                              break label216;
                           }

                           var9 = var7;
                           var8 = var6;

                           try {
                              throw var13;
                           } catch (IndexOutOfBoundsException var16) {
                              var10001 = false;
                              break label216;
                           }
                        }

                        var9 = var8;
                        break label217;
                     }

                     var9 = var6;
                     var6 = var8;
                     break label217;
                  }

                  var9 = var7;
                  var8 = var6;

                  try {
                     var2.position(var7);
                     return;
                  } catch (IndexOutOfBoundsException var17) {
                     var10001 = false;
                     break label216;
                  }
               }
            }

            var6 = var8;
         }

         var7 = var2.position();
         var8 = Math.max(var6, var9 - var2.position() + 1);
         StringBuilder var35 = new StringBuilder();
         var35.append("Failed writing ");
         var35.append(var1.charAt(var6));
         var35.append(" at index ");
         var35.append(var7 + var8);
         throw new ArrayIndexOutOfBoundsException(var35.toString());
      }

      abstract void encodeUtf8Direct(CharSequence var1, ByteBuffer var2);

      final boolean isValidUtf8(ByteBuffer var1, int var2, int var3) {
         boolean var4 = false;
         if (this.partialIsValidUtf8(0, (ByteBuffer)var1, var2, var3) == 0) {
            var4 = true;
         }

         return var4;
      }

      final boolean isValidUtf8(byte[] var1, int var2, int var3) {
         boolean var4 = false;
         if (this.partialIsValidUtf8(0, (byte[])var1, var2, var3) == 0) {
            var4 = true;
         }

         return var4;
      }

      final int partialIsValidUtf8(int var1, ByteBuffer var2, int var3, int var4) {
         if (var2.hasArray()) {
            int var5 = var2.arrayOffset();
            return this.partialIsValidUtf8(var1, var2.array(), var3 + var5, var5 + var4);
         } else {
            return var2.isDirect() ? this.partialIsValidUtf8Direct(var1, var2, var3, var4) : this.partialIsValidUtf8Default(var1, var2, var3, var4);
         }
      }

      abstract int partialIsValidUtf8(int var1, byte[] var2, int var3, int var4);

      final int partialIsValidUtf8Default(int var1, ByteBuffer var2, int var3, int var4) {
         int var5 = var3;
         if (var1 != 0) {
            if (var3 >= var4) {
               return var1;
            } else {
               byte var8 = (byte)var1;
               if (var8 < -32) {
                  label75: {
                     if (var8 >= -62) {
                        var1 = var3 + 1;
                        if (var2.get(var3) <= -65) {
                           break label75;
                        }
                     }

                     return -1;
                  }
               } else {
                  int var6;
                  byte var9;
                  if (var8 < -16) {
                     var6 = (byte)(~(var1 >> 8));
                     var9 = (byte)var6;
                     var5 = var3;
                     if (var6 == 0) {
                        var5 = var3 + 1;
                        var9 = var2.get(var3);
                        if (var5 >= var4) {
                           return Utf8.incompleteStateFor(var8, var9);
                        }
                     }

                     if (var9 > -65 || var8 == -32 && var9 < -96 || var8 == -19 && var9 >= -96) {
                        return -1;
                     }

                     var1 = var5 + 1;
                     if (var2.get(var5) > -65) {
                        return -1;
                     }
                  } else {
                     byte var10 = (byte)(~(var1 >> 8));
                     var6 = 0;
                     if (var10 == 0) {
                        var1 = var3 + 1;
                        var10 = var2.get(var3);
                        if (var1 >= var4) {
                           return Utf8.incompleteStateFor(var8, var10);
                        }

                        var3 = var1;
                        var9 = (byte)var6;
                     } else {
                        var9 = (byte)(var1 >> 16);
                     }

                     byte var7 = var9;
                     var6 = var3;
                     if (var9 == 0) {
                        var6 = var3 + 1;
                        var7 = var2.get(var3);
                        if (var6 >= var4) {
                           return Utf8.incompleteStateFor(var8, var10, var7);
                        }
                     }

                     if (var10 > -65 || (var8 << 28) + var10 + 112 >> 30 != 0 || var7 > -65) {
                        return -1;
                     }

                     var1 = var6 + 1;
                     if (var2.get(var6) > -65) {
                        return -1;
                     }
                  }
               }

               var5 = var1;
               return partialIsValidUtf8(var2, var5, var4);
            }
         } else {
            return partialIsValidUtf8(var2, var5, var4);
         }
      }

      abstract int partialIsValidUtf8Direct(int var1, ByteBuffer var2, int var3, int var4);
   }

   static final class SafeProcessor extends Processor {
      private static int partialIsValidUtf8(byte[] var0, int var1, int var2) {
         while(var1 < var2 && var0[var1] >= 0) {
            ++var1;
         }

         if (var1 >= var2) {
            var1 = 0;
         } else {
            var1 = partialIsValidUtf8NonAscii(var0, var1, var2);
         }

         return var1;
      }

      private static int partialIsValidUtf8NonAscii(byte[] var0, int var1, int var2) {
         while(var1 < var2) {
            int var3 = var1 + 1;
            byte var4 = var0[var1];
            var1 = var3;
            if (var4 < 0) {
               if (var4 < -32) {
                  if (var3 >= var2) {
                     return var4;
                  }

                  if (var4 >= -62) {
                     var1 = var3 + 1;
                     if (var0[var3] <= -65) {
                        continue;
                     }
                  }

                  return -1;
               } else if (var4 < -16) {
                  if (var3 >= var2 - 1) {
                     return Utf8.incompleteStateFor(var0, var3, var2);
                  }

                  int var5 = var3 + 1;
                  byte var6 = var0[var3];
                  if (var6 <= -65 && (var4 != -32 || var6 >= -96) && (var4 != -19 || var6 < -96)) {
                     var1 = var5 + 1;
                     if (var0[var5] <= -65) {
                        continue;
                     }
                  }

                  return -1;
               } else {
                  if (var3 >= var2 - 2) {
                     return Utf8.incompleteStateFor(var0, var3, var2);
                  }

                  var1 = var3 + 1;
                  byte var7 = var0[var3];
                  if (var7 <= -65 && (var4 << 28) + var7 + 112 >> 30 == 0) {
                     var3 = var1 + 1;
                     if (var0[var1] <= -65) {
                        var1 = var3 + 1;
                        if (var0[var3] <= -65) {
                           continue;
                        }
                     }
                  }

                  return -1;
               }
            }
         }

         return 0;
      }

      String decodeUtf8(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
         if ((var2 | var3 | var1.length - var2 - var3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", var1.length, var2, var3));
         } else {
            int var7 = var2 + var3;
            char[] var8 = new char[var3];

            byte var4;
            for(var3 = 0; var2 < var7; ++var3) {
               var4 = var1[var2];
               if (!Utf8.DecodeUtil.isOneByte(var4)) {
                  break;
               }

               ++var2;
               Utf8.DecodeUtil.handleOneByte(var4, var8, var3);
            }

            int var6 = var3;
            var3 = var2;
            var2 = var6;

            while(true) {
               while(var3 < var7) {
                  var6 = var3 + 1;
                  var4 = var1[var3];
                  if (Utf8.DecodeUtil.isOneByte(var4)) {
                     var3 = var2 + 1;
                     Utf8.DecodeUtil.handleOneByte(var4, var8, var2);
                     var2 = var3;

                     for(var3 = var6; var3 < var7; ++var2) {
                        var4 = var1[var3];
                        if (!Utf8.DecodeUtil.isOneByte(var4)) {
                           break;
                        }

                        ++var3;
                        Utf8.DecodeUtil.handleOneByte(var4, var8, var2);
                     }
                  } else if (Utf8.DecodeUtil.isTwoBytes(var4)) {
                     if (var6 >= var7) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     Utf8.DecodeUtil.handleTwoBytes(var4, var1[var6], var8, var2);
                     var3 = var6 + 1;
                     ++var2;
                  } else if (Utf8.DecodeUtil.isThreeBytes(var4)) {
                     if (var6 >= var7 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     Utf8.DecodeUtil.handleThreeBytes(var4, var1[var6], var1[var3], var8, var2);
                     ++var3;
                     ++var2;
                  } else {
                     if (var6 >= var7 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     byte var5 = var1[var6];
                     var6 = var3 + 1;
                     Utf8.DecodeUtil.handleFourBytes(var4, var5, var1[var3], var1[var6], var8, var2);
                     var3 = var6 + 1;
                     var2 = var2 + 1 + 1;
                  }
               }

               return new String(var8, 0, var2);
            }
         }
      }

      String decodeUtf8Direct(ByteBuffer var1, int var2, int var3) throws InvalidProtocolBufferException {
         return this.decodeUtf8Default(var1, var2, var3);
      }

      int encodeUtf8(CharSequence var1, byte[] var2, int var3, int var4) {
         int var8 = var1.length();
         int var9 = var4 + var3;

         int var7;
         int var10;
         for(var4 = 0; var4 < var8; ++var4) {
            var10 = var4 + var3;
            if (var10 >= var9) {
               break;
            }

            var7 = var1.charAt(var4);
            if (var7 >= 128) {
               break;
            }

            var2[var10] = (byte)var7;
         }

         if (var4 == var8) {
            return var3 + var8;
         } else {
            var7 = var3 + var4;
            var3 = var4;

            while(true) {
               if (var3 >= var8) {
                  return var7;
               }

               char var5 = var1.charAt(var3);
               if (var5 < 128 && var7 < var9) {
                  var4 = var7 + 1;
                  var2[var7] = (byte)var5;
               } else if (var5 < 2048 && var7 <= var9 - 2) {
                  var10 = var7 + 1;
                  var2[var7] = (byte)(var5 >>> 6 | 960);
                  var4 = var10 + 1;
                  var2[var10] = (byte)(var5 & 63 | 128);
               } else if ((var5 < '\ud800' || '\udfff' < var5) && var7 <= var9 - 3) {
                  var4 = var7 + 1;
                  var2[var7] = (byte)(var5 >>> 12 | 480);
                  var7 = var4 + 1;
                  var2[var4] = (byte)(var5 >>> 6 & 63 | 128);
                  var4 = var7 + 1;
                  var2[var7] = (byte)(var5 & 63 | 128);
               } else {
                  if (var7 > var9 - 4) {
                     if ('\ud800' <= var5 && var5 <= '\udfff') {
                        var4 = var3 + 1;
                        if (var4 == var1.length() || !Character.isSurrogatePair(var5, var1.charAt(var4))) {
                           throw new UnpairedSurrogateException(var3, var8);
                        }
                     }

                     StringBuilder var11 = new StringBuilder();
                     var11.append("Failed writing ");
                     var11.append(var5);
                     var11.append(" at index ");
                     var11.append(var7);
                     throw new ArrayIndexOutOfBoundsException(var11.toString());
                  }

                  var4 = var3 + 1;
                  if (var4 == var1.length()) {
                     break;
                  }

                  char var6 = var1.charAt(var4);
                  if (!Character.isSurrogatePair(var5, var6)) {
                     var3 = var4;
                     break;
                  }

                  var3 = Character.toCodePoint(var5, var6);
                  var10 = var7 + 1;
                  var2[var7] = (byte)(var3 >>> 18 | 240);
                  var7 = var10 + 1;
                  var2[var10] = (byte)(var3 >>> 12 & 63 | 128);
                  var10 = var7 + 1;
                  var2[var7] = (byte)(var3 >>> 6 & 63 | 128);
                  var7 = var10 + 1;
                  var2[var10] = (byte)(var3 & 63 | 128);
                  var3 = var4;
                  var4 = var7;
               }

               ++var3;
               var7 = var4;
            }

            throw new UnpairedSurrogateException(var3 - 1, var8);
         }
      }

      void encodeUtf8Direct(CharSequence var1, ByteBuffer var2) {
         this.encodeUtf8Default(var1, var2);
      }

      int partialIsValidUtf8(int var1, byte[] var2, int var3, int var4) {
         int var5 = var3;
         if (var1 != 0) {
            if (var3 >= var4) {
               return var1;
            } else {
               byte var8 = (byte)var1;
               if (var8 < -32) {
                  label75: {
                     if (var8 >= -62) {
                        var1 = var3 + 1;
                        if (var2[var3] <= -65) {
                           break label75;
                        }
                     }

                     return -1;
                  }
               } else {
                  int var6;
                  byte var9;
                  if (var8 < -16) {
                     var6 = (byte)(~(var1 >> 8));
                     var9 = (byte)var6;
                     var5 = var3;
                     if (var6 == 0) {
                        var5 = var3 + 1;
                        var9 = var2[var3];
                        if (var5 >= var4) {
                           return Utf8.incompleteStateFor(var8, var9);
                        }
                     }

                     if (var9 > -65 || var8 == -32 && var9 < -96 || var8 == -19 && var9 >= -96) {
                        return -1;
                     }

                     var1 = var5 + 1;
                     if (var2[var5] > -65) {
                        return -1;
                     }
                  } else {
                     byte var10 = (byte)(~(var1 >> 8));
                     var6 = 0;
                     if (var10 == 0) {
                        var1 = var3 + 1;
                        var10 = var2[var3];
                        if (var1 >= var4) {
                           return Utf8.incompleteStateFor(var8, var10);
                        }

                        var3 = var1;
                        var9 = (byte)var6;
                     } else {
                        var9 = (byte)(var1 >> 16);
                     }

                     byte var7 = var9;
                     var6 = var3;
                     if (var9 == 0) {
                        var6 = var3 + 1;
                        var7 = var2[var3];
                        if (var6 >= var4) {
                           return Utf8.incompleteStateFor(var8, var10, var7);
                        }
                     }

                     if (var10 > -65 || (var8 << 28) + var10 + 112 >> 30 != 0 || var7 > -65) {
                        return -1;
                     }

                     var1 = var6 + 1;
                     if (var2[var6] > -65) {
                        return -1;
                     }
                  }
               }

               var5 = var1;
               return partialIsValidUtf8(var2, var5, var4);
            }
         } else {
            return partialIsValidUtf8(var2, var5, var4);
         }
      }

      int partialIsValidUtf8Direct(int var1, ByteBuffer var2, int var3, int var4) {
         return this.partialIsValidUtf8Default(var1, var2, var3, var4);
      }
   }

   static class UnpairedSurrogateException extends IllegalArgumentException {
      UnpairedSurrogateException(int var1, int var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unpaired surrogate at index ");
         var3.append(var1);
         var3.append(" of ");
         var3.append(var2);
         super(var3.toString());
      }
   }

   static final class UnsafeProcessor extends Processor {
      static boolean isAvailable() {
         boolean var0;
         if (UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations()) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      private static int partialIsValidUtf8(long var0, int var2) {
         int var3 = unsafeEstimateConsecutiveAscii(var0, var2);
         var0 += (long)var3;
         var2 -= var3;

         while(true) {
            byte var4 = 0;
            var3 = var2;
            byte var9 = var4;

            long var5;
            while(true) {
               var5 = var0;
               if (var3 <= 0) {
                  break;
               }

               var5 = var0 + 1L;
               var9 = UnsafeUtil.getByte(var0);
               if (var9 < 0) {
                  break;
               }

               --var3;
               var0 = var5;
            }

            if (var3 == 0) {
               return 0;
            }

            --var3;
            if (var9 < -32) {
               if (var3 == 0) {
                  return var9;
               }

               --var3;
               if (var9 >= -62) {
                  var0 = 1L + var5;
                  var2 = var3;
                  if (UnsafeUtil.getByte(var5) <= -65) {
                     continue;
                  }
               }

               return -1;
            } else {
               byte var10;
               if (var9 < -16) {
                  if (var3 < 2) {
                     return unsafeIncompleteStateFor(var5, var9, var3);
                  }

                  var3 -= 2;
                  long var7 = var5 + 1L;
                  var10 = UnsafeUtil.getByte(var5);
                  if (var10 <= -65 && (var9 != -32 || var10 >= -96) && (var9 != -19 || var10 < -96)) {
                     var0 = 1L + var7;
                     var2 = var3;
                     if (UnsafeUtil.getByte(var7) <= -65) {
                        continue;
                     }
                  }

                  return -1;
               } else {
                  if (var3 < 3) {
                     return unsafeIncompleteStateFor(var5, var9, var3);
                  }

                  var3 -= 3;
                  var0 = var5 + 1L;
                  var10 = UnsafeUtil.getByte(var5);
                  if (var10 <= -65 && (var9 << 28) + var10 + 112 >> 30 == 0) {
                     var5 = var0 + 1L;
                     if (UnsafeUtil.getByte(var0) <= -65) {
                        var0 = 1L + var5;
                        var2 = var3;
                        if (UnsafeUtil.getByte(var5) <= -65) {
                           continue;
                        }
                     }
                  }

                  return -1;
               }
            }
         }
      }

      private static int partialIsValidUtf8(byte[] var0, long var1, int var3) {
         int var4 = unsafeEstimateConsecutiveAscii(var0, var1, var3);
         var3 -= var4;
         var1 += (long)var4;

         while(true) {
            byte var5 = 0;
            var4 = var3;
            byte var10 = var5;

            long var6;
            while(true) {
               var6 = var1;
               if (var4 <= 0) {
                  break;
               }

               var6 = var1 + 1L;
               var10 = UnsafeUtil.getByte(var0, var1);
               if (var10 < 0) {
                  break;
               }

               --var4;
               var1 = var6;
            }

            if (var4 == 0) {
               return 0;
            }

            --var4;
            if (var10 < -32) {
               if (var4 == 0) {
                  return var10;
               }

               --var4;
               if (var10 >= -62) {
                  var1 = 1L + var6;
                  var3 = var4;
                  if (UnsafeUtil.getByte(var0, var6) <= -65) {
                     continue;
                  }
               }

               return -1;
            } else {
               byte var11;
               if (var10 < -16) {
                  if (var4 < 2) {
                     return unsafeIncompleteStateFor(var0, var10, var6, var4);
                  }

                  var4 -= 2;
                  long var8 = var6 + 1L;
                  var11 = UnsafeUtil.getByte(var0, var6);
                  if (var11 <= -65 && (var10 != -32 || var11 >= -96) && (var10 != -19 || var11 < -96)) {
                     var1 = 1L + var8;
                     var3 = var4;
                     if (UnsafeUtil.getByte(var0, var8) <= -65) {
                        continue;
                     }
                  }

                  return -1;
               } else {
                  if (var4 < 3) {
                     return unsafeIncompleteStateFor(var0, var10, var6, var4);
                  }

                  var4 -= 3;
                  var1 = var6 + 1L;
                  var11 = UnsafeUtil.getByte(var0, var6);
                  if (var11 <= -65 && (var10 << 28) + var11 + 112 >> 30 == 0) {
                     var6 = var1 + 1L;
                     if (UnsafeUtil.getByte(var0, var1) <= -65) {
                        var1 = 1L + var6;
                        var3 = var4;
                        if (UnsafeUtil.getByte(var0, var6) <= -65) {
                           continue;
                        }
                     }
                  }

                  return -1;
               }
            }
         }
      }

      private static int unsafeEstimateConsecutiveAscii(long var0, int var2) {
         if (var2 < 16) {
            return 0;
         } else {
            int var4 = 8 - ((int)var0 & 7);

            int var3;
            for(var3 = var4; var3 > 0; ++var0) {
               if (UnsafeUtil.getByte(var0) < 0) {
                  return var4 - var3;
               }

               --var3;
            }

            for(var3 = var2 - var4; var3 >= 8 && (UnsafeUtil.getLong(var0) & -9187201950435737472L) == 0L; var3 -= 8) {
               var0 += 8L;
            }

            return var2 - var3;
         }
      }

      private static int unsafeEstimateConsecutiveAscii(byte[] var0, long var1, int var3) {
         int var4 = 0;
         if (var3 < 16) {
            return 0;
         } else {
            while(var4 < var3) {
               if (UnsafeUtil.getByte(var0, var1) < 0) {
                  return var4;
               }

               ++var4;
               ++var1;
            }

            return var3;
         }
      }

      private static int unsafeIncompleteStateFor(long var0, int var2, int var3) {
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  return Utf8.incompleteStateFor(var2, UnsafeUtil.getByte(var0), UnsafeUtil.getByte(var0 + 1L));
               } else {
                  throw new AssertionError();
               }
            } else {
               return Utf8.incompleteStateFor(var2, UnsafeUtil.getByte(var0));
            }
         } else {
            return Utf8.incompleteStateFor(var2);
         }
      }

      private static int unsafeIncompleteStateFor(byte[] var0, int var1, long var2, int var4) {
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 == 2) {
                  return Utf8.incompleteStateFor(var1, UnsafeUtil.getByte(var0, var2), UnsafeUtil.getByte(var0, var2 + 1L));
               } else {
                  throw new AssertionError();
               }
            } else {
               return Utf8.incompleteStateFor(var1, UnsafeUtil.getByte(var0, var2));
            }
         } else {
            return Utf8.incompleteStateFor(var1);
         }
      }

      String decodeUtf8(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
         if ((var2 | var3 | var1.length - var2 - var3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", var1.length, var2, var3));
         } else {
            int var7 = var2 + var3;
            char[] var8 = new char[var3];

            byte var4;
            for(var3 = 0; var2 < var7; ++var3) {
               var4 = UnsafeUtil.getByte(var1, (long)var2);
               if (!Utf8.DecodeUtil.isOneByte(var4)) {
                  break;
               }

               ++var2;
               Utf8.DecodeUtil.handleOneByte(var4, var8, var3);
            }

            int var6 = var3;
            var3 = var2;
            var2 = var6;

            while(true) {
               while(var3 < var7) {
                  var6 = var3 + 1;
                  byte var5 = UnsafeUtil.getByte(var1, (long)var3);
                  if (Utf8.DecodeUtil.isOneByte(var5)) {
                     var3 = var2 + 1;
                     Utf8.DecodeUtil.handleOneByte(var5, var8, var2);
                     var2 = var3;

                     for(var3 = var6; var3 < var7; ++var2) {
                        var4 = UnsafeUtil.getByte(var1, (long)var3);
                        if (!Utf8.DecodeUtil.isOneByte(var4)) {
                           break;
                        }

                        ++var3;
                        Utf8.DecodeUtil.handleOneByte(var4, var8, var2);
                     }
                  } else if (Utf8.DecodeUtil.isTwoBytes(var5)) {
                     if (var6 >= var7) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     Utf8.DecodeUtil.handleTwoBytes(var5, UnsafeUtil.getByte(var1, (long)var6), var8, var2);
                     var3 = var6 + 1;
                     ++var2;
                  } else if (Utf8.DecodeUtil.isThreeBytes(var5)) {
                     if (var6 >= var7 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     Utf8.DecodeUtil.handleThreeBytes(var5, UnsafeUtil.getByte(var1, (long)var6), UnsafeUtil.getByte(var1, (long)var3), var8, var2);
                     ++var3;
                     ++var2;
                  } else {
                     if (var6 >= var7 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var3 = var6 + 1;
                     var4 = UnsafeUtil.getByte(var1, (long)var6);
                     var6 = var3 + 1;
                     Utf8.DecodeUtil.handleFourBytes(var5, var4, UnsafeUtil.getByte(var1, (long)var3), UnsafeUtil.getByte(var1, (long)var6), var8, var2);
                     var3 = var6 + 1;
                     var2 = var2 + 1 + 1;
                  }
               }

               return new String(var8, 0, var2);
            }
         }
      }

      String decodeUtf8Direct(ByteBuffer var1, int var2, int var3) throws InvalidProtocolBufferException {
         if ((var2 | var3 | var1.limit() - var2 - var3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", var1.limit(), var2, var3));
         } else {
            long var9 = UnsafeUtil.addressOffset(var1) + (long)var2;
            long var11 = (long)var3 + var9;
            char[] var13 = new char[var3];
            var3 = 0;

            byte var4;
            long var7;
            while(true) {
               var2 = var3;
               var7 = var9;
               if (var9 >= var11) {
                  break;
               }

               var4 = UnsafeUtil.getByte(var9);
               if (!Utf8.DecodeUtil.isOneByte(var4)) {
                  var2 = var3;
                  var7 = var9;
                  break;
               }

               ++var9;
               Utf8.DecodeUtil.handleOneByte(var4, var13, var3);
               ++var3;
            }

            while(true) {
               while(var7 < var11) {
                  var9 = var7 + 1L;
                  var4 = UnsafeUtil.getByte(var7);
                  if (Utf8.DecodeUtil.isOneByte(var4)) {
                     var3 = var2 + 1;
                     Utf8.DecodeUtil.handleOneByte(var4, var13, var2);
                     var2 = var3;

                     for(var7 = var9; var7 < var11; ++var2) {
                        var4 = UnsafeUtil.getByte(var7);
                        if (!Utf8.DecodeUtil.isOneByte(var4)) {
                           break;
                        }

                        ++var7;
                        Utf8.DecodeUtil.handleOneByte(var4, var13, var2);
                     }
                  } else if (Utf8.DecodeUtil.isTwoBytes(var4)) {
                     if (var9 >= var11) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var7 = var9 + 1L;
                     Utf8.DecodeUtil.handleTwoBytes(var4, UnsafeUtil.getByte(var9), var13, var2);
                     ++var2;
                  } else if (Utf8.DecodeUtil.isThreeBytes(var4)) {
                     if (var9 >= var11 - 1L) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var7 = var9 + 1L;
                     Utf8.DecodeUtil.handleThreeBytes(var4, UnsafeUtil.getByte(var9), UnsafeUtil.getByte(var7), var13, var2);
                     ++var2;
                     ++var7;
                  } else {
                     if (var9 >= var11 - 2L) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                     }

                     var7 = var9 + 1L;
                     byte var5 = UnsafeUtil.getByte(var9);
                     var9 = var7 + 1L;
                     byte var6 = UnsafeUtil.getByte(var7);
                     var7 = var9 + 1L;
                     Utf8.DecodeUtil.handleFourBytes(var4, var5, var6, UnsafeUtil.getByte(var9), var13, var2);
                     var2 = var2 + 1 + 1;
                  }
               }

               return new String(var13, 0, var2);
            }
         }
      }

      int encodeUtf8(CharSequence var1, byte[] var2, int var3, int var4) {
         long var10 = (long)var3;
         long var16 = (long)var4 + var10;
         int var7 = var1.length();
         if (var7 <= var4 && var2.length - var4 >= var3) {
            var4 = 0;

            long var8;
            while(true) {
               var8 = 1L;
               if (var4 >= var7) {
                  break;
               }

               char var20 = var1.charAt(var4);
               if (var20 >= 128) {
                  break;
               }

               UnsafeUtil.putByte(var2, var10, (byte)var20);
               ++var4;
               ++var10;
            }

            var3 = var4;
            long var12 = var10;
            if (var4 == var7) {
               return (int)var10;
            } else {
               while(true) {
                  if (var3 >= var7) {
                     return (int)var12;
                  }

                  char var5 = var1.charAt(var3);
                  if (var5 < 128 && var12 < var16) {
                     UnsafeUtil.putByte(var2, var12, (byte)var5);
                     var10 = var12 + var8;
                     var8 = var8;
                  } else if (var5 < 2048 && var12 <= var16 - 2L) {
                     var10 = var12 + var8;
                     UnsafeUtil.putByte(var2, var12, (byte)(var5 >>> 6 | 960));
                     UnsafeUtil.putByte(var2, var10, (byte)(var5 & 63 | 128));
                     var10 += var8;
                  } else if ((var5 < '\ud800' || '\udfff' < var5) && var12 <= var16 - 3L) {
                     var10 = var12 + var8;
                     UnsafeUtil.putByte(var2, var12, (byte)(var5 >>> 12 | 480));
                     var8 += var10;
                     UnsafeUtil.putByte(var2, var10, (byte)(var5 >>> 6 & 63 | 128));
                     UnsafeUtil.putByte(var2, var8, (byte)(var5 & 63 | 128));
                     var10 = var8 + 1L;
                     var8 = 1L;
                  } else {
                     if (var12 > var16 - 4L) {
                        if ('\ud800' <= var5 && var5 <= '\udfff') {
                           var4 = var3 + 1;
                           if (var4 == var7 || !Character.isSurrogatePair(var5, var1.charAt(var4))) {
                              throw new UnpairedSurrogateException(var3, var7);
                           }
                        }

                        StringBuilder var18 = new StringBuilder();
                        var18.append("Failed writing ");
                        var18.append(var5);
                        var18.append(" at index ");
                        var18.append(var12);
                        throw new ArrayIndexOutOfBoundsException(var18.toString());
                     }

                     var4 = var3 + 1;
                     if (var4 == var7) {
                        break;
                     }

                     char var6 = var1.charAt(var4);
                     if (!Character.isSurrogatePair(var5, var6)) {
                        var3 = var4;
                        break;
                     }

                     var3 = Character.toCodePoint(var5, var6);
                     var10 = var12 + 1L;
                     UnsafeUtil.putByte(var2, var12, (byte)(var3 >>> 18 | 240));
                     var8 = var10 + 1L;
                     UnsafeUtil.putByte(var2, var10, (byte)(var3 >>> 12 & 63 | 128));
                     var12 = var8 + 1L;
                     UnsafeUtil.putByte(var2, var8, (byte)(var3 >>> 6 & 63 | 128));
                     var8 = 1L;
                     var10 = var12 + 1L;
                     UnsafeUtil.putByte(var2, var12, (byte)(var3 & 63 | 128));
                     var3 = var4;
                  }

                  ++var3;
                  var12 = var10;
               }

               throw new UnpairedSurrogateException(var3 - 1, var7);
            }
         } else {
            StringBuilder var19 = new StringBuilder();
            var19.append("Failed writing ");
            var19.append(var1.charAt(var7 - 1));
            var19.append(" at index ");
            var19.append(var3 + var4);
            throw new ArrayIndexOutOfBoundsException(var19.toString());
         }
      }

      void encodeUtf8Direct(CharSequence var1, ByteBuffer var2) {
         long var14 = UnsafeUtil.addressOffset(var2);
         long var8 = (long)var2.position() + var14;
         long var16 = (long)var2.limit() + var14;
         int var7 = var1.length();
         if ((long)var7 > var16 - var8) {
            StringBuilder var18 = new StringBuilder();
            var18.append("Failed writing ");
            var18.append(var1.charAt(var7 - 1));
            var18.append(" at index ");
            var18.append(var2.limit());
            throw new ArrayIndexOutOfBoundsException(var18.toString());
         } else {
            int var5;
            int var6;
            for(var6 = 0; var6 < var7; ++var8) {
               var5 = var1.charAt(var6);
               if (var5 >= 128) {
                  break;
               }

               UnsafeUtil.putByte(var8, (byte)var5);
               ++var6;
            }

            long var12 = var8;
            var5 = var6;
            if (var6 == var7) {
               var2.position((int)(var8 - var14));
            } else {
               while(true) {
                  if (var5 >= var7) {
                     var2.position((int)(var12 - var14));
                     return;
                  }

                  char var3 = var1.charAt(var5);
                  if (var3 < 128 && var12 < var16) {
                     UnsafeUtil.putByte(var12, (byte)var3);
                     var8 = var12 + 1L;
                  } else if (var3 < 2048 && var12 <= var16 - 2L) {
                     var8 = var12 + 1L;
                     UnsafeUtil.putByte(var12, (byte)(var3 >>> 6 | 960));
                     UnsafeUtil.putByte(var8, (byte)(var3 & 63 | 128));
                     ++var8;
                  } else if ((var3 < '\ud800' || '\udfff' < var3) && var12 <= var16 - 3L) {
                     var8 = var12 + 1L;
                     UnsafeUtil.putByte(var12, (byte)(var3 >>> 12 | 480));
                     var12 = var8 + 1L;
                     UnsafeUtil.putByte(var8, (byte)(var3 >>> 6 & 63 | 128));
                     UnsafeUtil.putByte(var12, (byte)(var3 & 63 | 128));
                     var8 = var12 + 1L;
                  } else {
                     if (var12 > var16 - 4L) {
                        if ('\ud800' <= var3 && var3 <= '\udfff') {
                           var6 = var5 + 1;
                           if (var6 == var7 || !Character.isSurrogatePair(var3, var1.charAt(var6))) {
                              throw new UnpairedSurrogateException(var5, var7);
                           }
                        }

                        StringBuilder var19 = new StringBuilder();
                        var19.append("Failed writing ");
                        var19.append(var3);
                        var19.append(" at index ");
                        var19.append(var12);
                        throw new ArrayIndexOutOfBoundsException(var19.toString());
                     }

                     var6 = var5 + 1;
                     if (var6 == var7) {
                        break;
                     }

                     char var4 = var1.charAt(var6);
                     if (!Character.isSurrogatePair(var3, var4)) {
                        var5 = var6;
                        break;
                     }

                     var5 = Character.toCodePoint(var3, var4);
                     var14 = var12 + 1L;
                     UnsafeUtil.putByte(var12, (byte)(var5 >>> 18 | 240));
                     var8 = var14 + 1L;
                     UnsafeUtil.putByte(var14, (byte)(var5 >>> 12 & 63 | 128));
                     var12 = var8 + 1L;
                     UnsafeUtil.putByte(var8, (byte)(var5 >>> 6 & 63 | 128));
                     UnsafeUtil.putByte(var12, (byte)(var5 & 63 | 128));
                     var5 = var6;
                     var8 = var12 + 1L;
                  }

                  ++var5;
                  var12 = var8;
               }

               throw new UnpairedSurrogateException(var5 - 1, var7);
            }
         }
      }

      int partialIsValidUtf8(int var1, byte[] var2, int var3, int var4) {
         int var6 = var2.length;
         byte var5 = 0;
         if ((var3 | var4 | var6 - var4) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", var2.length, var3, var4));
         } else {
            long var7 = (long)var3;
            long var11 = (long)var4;
            long var9 = var7;
            if (var1 != 0) {
               if (var7 >= var11) {
                  return var1;
               }

               byte var16 = (byte)var1;
               if (var16 < -32) {
                  if (var16 < -62 || UnsafeUtil.getByte(var2, var7) > -65) {
                     return -1;
                  }

                  var9 = 1L + var7;
               } else {
                  byte var13;
                  byte var14;
                  if (var16 < -16) {
                     label94: {
                        var14 = (byte)(~(var1 >> 8));
                        var9 = var7;
                        var13 = var14;
                        if (var14 == 0) {
                           var9 = var7 + 1L;
                           var13 = UnsafeUtil.getByte(var2, var7);
                           if (var9 >= var11) {
                              return Utf8.incompleteStateFor(var16, var13);
                           }
                        }

                        if (var13 <= -65 && (var16 != -32 || var13 >= -96) && (var16 != -19 || var13 < -96)) {
                           var7 = var9 + 1L;
                           if (UnsafeUtil.getByte(var2, var9) <= -65) {
                              break label94;
                           }
                        }

                        return -1;
                     }
                  } else {
                     var14 = (byte)(~(var1 >> 8));
                     if (var14 == 0) {
                        var9 = var7 + 1L;
                        var14 = UnsafeUtil.getByte(var2, var7);
                        if (var9 >= var11) {
                           return Utf8.incompleteStateFor(var16, var14);
                        }

                        var7 = var9;
                        var13 = var5;
                     } else {
                        var13 = (byte)(var1 >> 16);
                     }

                     byte var15 = var13;
                     var9 = var7;
                     if (var13 == 0) {
                        var9 = var7 + 1L;
                        var15 = UnsafeUtil.getByte(var2, var7);
                        if (var9 >= var11) {
                           return Utf8.incompleteStateFor(var16, var14, var15);
                        }
                     }

                     if (var14 > -65 || (var16 << 28) + var14 + 112 >> 30 != 0 || var15 > -65) {
                        return -1;
                     }

                     var7 = var9 + 1L;
                     if (UnsafeUtil.getByte(var2, var9) > -65) {
                        return -1;
                     }
                  }

                  var9 = var7;
               }
            }

            return partialIsValidUtf8(var2, var9, (int)(var11 - var9));
         }
      }

      int partialIsValidUtf8Direct(int var1, ByteBuffer var2, int var3, int var4) {
         int var6 = var2.limit();
         byte var5 = 0;
         if ((var3 | var4 | var6 - var4) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", var2.limit(), var3, var4));
         } else {
            long var7 = UnsafeUtil.addressOffset(var2) + (long)var3;
            long var11 = (long)(var4 - var3) + var7;
            long var9 = var7;
            if (var1 != 0) {
               if (var7 >= var11) {
                  return var1;
               }

               byte var16 = (byte)var1;
               if (var16 < -32) {
                  if (var16 < -62 || UnsafeUtil.getByte(var7) > -65) {
                     return -1;
                  }

                  var9 = 1L + var7;
               } else {
                  byte var13;
                  byte var14;
                  if (var16 < -16) {
                     label94: {
                        var14 = (byte)(~(var1 >> 8));
                        var9 = var7;
                        var13 = var14;
                        if (var14 == 0) {
                           var9 = var7 + 1L;
                           var13 = UnsafeUtil.getByte(var7);
                           if (var9 >= var11) {
                              return Utf8.incompleteStateFor(var16, var13);
                           }
                        }

                        if (var13 <= -65 && (var16 != -32 || var13 >= -96) && (var16 != -19 || var13 < -96)) {
                           var7 = var9 + 1L;
                           if (UnsafeUtil.getByte(var9) <= -65) {
                              break label94;
                           }
                        }

                        return -1;
                     }
                  } else {
                     var14 = (byte)(~(var1 >> 8));
                     if (var14 == 0) {
                        var9 = var7 + 1L;
                        var14 = UnsafeUtil.getByte(var7);
                        if (var9 >= var11) {
                           return Utf8.incompleteStateFor(var16, var14);
                        }

                        var7 = var9;
                        var13 = var5;
                     } else {
                        var13 = (byte)(var1 >> 16);
                     }

                     byte var15 = var13;
                     var9 = var7;
                     if (var13 == 0) {
                        var9 = var7 + 1L;
                        var15 = UnsafeUtil.getByte(var7);
                        if (var9 >= var11) {
                           return Utf8.incompleteStateFor(var16, var14, var15);
                        }
                     }

                     if (var14 > -65 || (var16 << 28) + var14 + 112 >> 30 != 0 || var15 > -65) {
                        return -1;
                     }

                     var7 = var9 + 1L;
                     if (UnsafeUtil.getByte(var9) > -65) {
                        return -1;
                     }
                  }

                  var9 = var7;
               }
            }

            return partialIsValidUtf8(var9, (int)(var11 - var9));
         }
      }
   }
}
