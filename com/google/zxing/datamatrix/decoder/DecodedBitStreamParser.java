package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.DecoderResult;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

final class DecodedBitStreamParser {
   private static final char[] C40_BASIC_SET_CHARS = new char[]{'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
   private static final char[] C40_SHIFT2_SET_CHARS;
   private static final char[] TEXT_BASIC_SET_CHARS;
   private static final char[] TEXT_SHIFT2_SET_CHARS;
   private static final char[] TEXT_SHIFT3_SET_CHARS;

   static {
      char[] var0 = new char[]{'!', '"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
      C40_SHIFT2_SET_CHARS = var0;
      TEXT_BASIC_SET_CHARS = new char[]{'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
      TEXT_SHIFT2_SET_CHARS = var0;
      TEXT_SHIFT3_SET_CHARS = new char[]{'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', '\u007f'};
   }

   private DecodedBitStreamParser() {
   }

   static DecoderResult decode(byte[] var0) throws FormatException {
      BitSource var4 = new BitSource(var0);
      StringBuilder var6 = new StringBuilder(100);
      StringBuilder var5 = new StringBuilder(0);
      ArrayList var3 = new ArrayList(1);
      Mode var2 = DecodedBitStreamParser.Mode.ASCII_ENCODE;

      do {
         if (var2 == DecodedBitStreamParser.Mode.ASCII_ENCODE) {
            var2 = decodeAsciiSegment(var4, var6, var5);
         } else {
            int var1 = null.$SwitchMap$com$google$zxing$datamatrix$decoder$DecodedBitStreamParser$Mode[var2.ordinal()];
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 != 4) {
                        if (var1 != 5) {
                           throw FormatException.getFormatInstance();
                        }

                        decodeBase256Segment(var4, var6, var3);
                     } else {
                        decodeEdifactSegment(var4, var6);
                     }
                  } else {
                     decodeAnsiX12Segment(var4, var6);
                  }
               } else {
                  decodeTextSegment(var4, var6);
               }
            } else {
               decodeC40Segment(var4, var6);
            }

            var2 = DecodedBitStreamParser.Mode.ASCII_ENCODE;
         }
      } while(var2 != DecodedBitStreamParser.Mode.PAD_ENCODE && var4.available() > 0);

      if (var5.length() > 0) {
         var6.append(var5);
      }

      String var8 = var6.toString();
      ArrayList var7 = var3;
      if (var3.isEmpty()) {
         var7 = null;
      }

      return new DecoderResult(var0, var8, var7, (String)null);
   }

   private static void decodeAnsiX12Segment(BitSource var0, StringBuilder var1) throws FormatException {
      int[] var4 = new int[3];

      do {
         if (var0.available() == 8) {
            return;
         }

         int var2 = var0.readBits(8);
         if (var2 == 254) {
            return;
         }

         parseTwoBytes(var2, var0.readBits(8), var4);

         for(var2 = 0; var2 < 3; ++var2) {
            int var3 = var4[var2];
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 != 3) {
                        if (var3 < 14) {
                           var1.append((char)(var3 + 44));
                        } else {
                           if (var3 >= 40) {
                              throw FormatException.getFormatInstance();
                           }

                           var1.append((char)(var3 + 51));
                        }
                     } else {
                        var1.append(' ');
                     }
                  } else {
                     var1.append('>');
                  }
               } else {
                  var1.append('*');
               }
            } else {
               var1.append('\r');
            }
         }
      } while(var0.available() > 0);

   }

   private static Mode decodeAsciiSegment(BitSource var0, StringBuilder var1, StringBuilder var2) throws FormatException {
      boolean var3 = false;

      do {
         int var5 = var0.readBits(8);
         if (var5 == 0) {
            throw FormatException.getFormatInstance();
         }

         int var6;
         if (var5 <= 128) {
            var6 = var5;
            if (var3) {
               var6 = var5 + 128;
            }

            var1.append((char)(var6 - 1));
            return DecodedBitStreamParser.Mode.ASCII_ENCODE;
         }

         if (var5 == 129) {
            return DecodedBitStreamParser.Mode.PAD_ENCODE;
         }

         boolean var4;
         if (var5 <= 229) {
            var6 = var5 - 130;
            if (var6 < 10) {
               var1.append('0');
            }

            var1.append(var6);
            var4 = var3;
         } else {
            var4 = var3;
            switch (var5) {
               case 230:
                  return DecodedBitStreamParser.Mode.C40_ENCODE;
               case 231:
                  return DecodedBitStreamParser.Mode.BASE256_ENCODE;
               case 232:
                  var1.append('\u001d');
                  var4 = var3;
               case 233:
               case 234:
               case 241:
                  break;
               case 235:
                  var4 = true;
                  break;
               case 236:
                  var1.append("[)>\u001e05\u001d");
                  var2.insert(0, "\u001e\u0004");
                  var4 = var3;
                  break;
               case 237:
                  var1.append("[)>\u001e06\u001d");
                  var2.insert(0, "\u001e\u0004");
                  var4 = var3;
                  break;
               case 238:
                  return DecodedBitStreamParser.Mode.ANSIX12_ENCODE;
               case 239:
                  return DecodedBitStreamParser.Mode.TEXT_ENCODE;
               case 240:
                  return DecodedBitStreamParser.Mode.EDIFACT_ENCODE;
               default:
                  if (var5 != 254 || var0.available() != 0) {
                     throw FormatException.getFormatInstance();
                  }

                  var4 = var3;
            }
         }

         var3 = var4;
      } while(var0.available() > 0);

      return DecodedBitStreamParser.Mode.ASCII_ENCODE;
   }

   private static void decodeBase256Segment(BitSource var0, StringBuilder var1, Collection<byte[]> var2) throws FormatException {
      int var5 = var0.getByteOffset() + 1;
      int var3 = var0.readBits(8);
      int var4 = var5 + 1;
      var3 = unrandomize255State(var3, var5);
      if (var3 == 0) {
         var3 = var0.available() / 8;
      } else if (var3 >= 250) {
         var3 = (var3 - 249) * 250 + unrandomize255State(var0.readBits(8), var4);
         ++var4;
      }

      if (var3 >= 0) {
         byte[] var6 = new byte[var3];

         for(var5 = 0; var5 < var3; ++var4) {
            if (var0.available() < 8) {
               throw FormatException.getFormatInstance();
            }

            var6[var5] = (byte)unrandomize255State(var0.readBits(8), var4);
            ++var5;
         }

         var2.add(var6);

         try {
            String var8 = new String(var6, "ISO8859_1");
            var1.append(var8);
         } catch (UnsupportedEncodingException var7) {
            throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(var7)));
         }
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static void decodeC40Segment(BitSource var0, StringBuilder var1) throws FormatException {
      int[] var7 = new int[3];
      boolean var3 = false;
      int var4 = 0;

      do {
         if (var0.available() == 8) {
            return;
         }

         int var5 = var0.readBits(8);
         if (var5 == 254) {
            return;
         }

         parseTwoBytes(var5, var0.readBits(8), var7);

         for(var5 = 0; var5 < 3; ++var5) {
            int var6 = var7[var5];
            char var2;
            char[] var8;
            if (var4 == 0) {
               if (var6 < 3) {
                  var4 = var6 + 1;
               } else {
                  var8 = C40_BASIC_SET_CHARS;
                  if (var6 >= var8.length) {
                     throw FormatException.getFormatInstance();
                  }

                  var2 = var8[var6];
                  if (var3) {
                     var1.append((char)(var2 + 128));
                     var3 = false;
                  } else {
                     var1.append(var2);
                  }
               }
            } else {
               label73: {
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3) {
                           throw FormatException.getFormatInstance();
                        }

                        if (!var3) {
                           var1.append((char)(var6 + 96));
                           break label73;
                        }

                        var1.append((char)(var6 + 224));
                     } else {
                        var8 = C40_SHIFT2_SET_CHARS;
                        if (var6 >= var8.length) {
                           if (var6 != 27) {
                              if (var6 != 30) {
                                 throw FormatException.getFormatInstance();
                              }

                              var3 = true;
                           } else {
                              var1.append('\u001d');
                           }
                           break label73;
                        }

                        var2 = var8[var6];
                        if (!var3) {
                           var1.append(var2);
                           break label73;
                        }

                        var1.append((char)(var2 + 128));
                     }
                  } else {
                     if (!var3) {
                        var1.append((char)var6);
                        break label73;
                     }

                     var1.append((char)(var6 + 128));
                  }

                  var3 = false;
               }

               var4 = 0;
            }
         }
      } while(var0.available() > 0);

   }

   private static void decodeEdifactSegment(BitSource var0, StringBuilder var1) {
      while(var0.available() > 16) {
         for(int var2 = 0; var2 < 4; ++var2) {
            int var4 = var0.readBits(6);
            if (var4 == 31) {
               var2 = 8 - var0.getBitOffset();
               if (var2 != 8) {
                  var0.readBits(var2);
               }

               return;
            }

            int var3 = var4;
            if ((var4 & 32) == 0) {
               var3 = var4 | 64;
            }

            var1.append((char)var3);
         }

         if (var0.available() <= 0) {
            return;
         }
      }

   }

   private static void decodeTextSegment(BitSource var0, StringBuilder var1) throws FormatException {
      int[] var7 = new int[3];
      boolean var3 = false;
      int var4 = 0;

      do {
         if (var0.available() == 8) {
            return;
         }

         int var5 = var0.readBits(8);
         if (var5 == 254) {
            return;
         }

         parseTwoBytes(var5, var0.readBits(8), var7);

         for(var5 = 0; var5 < 3; ++var5) {
            int var6 = var7[var5];
            char var2;
            char[] var8;
            if (var4 == 0) {
               if (var6 < 3) {
                  var4 = var6 + 1;
               } else {
                  var8 = TEXT_BASIC_SET_CHARS;
                  if (var6 >= var8.length) {
                     throw FormatException.getFormatInstance();
                  }

                  var2 = var8[var6];
                  if (var3) {
                     var1.append((char)(var2 + 128));
                     var3 = false;
                  } else {
                     var1.append(var2);
                  }
               }
            } else {
               label77: {
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3) {
                           throw FormatException.getFormatInstance();
                        }

                        var8 = TEXT_SHIFT3_SET_CHARS;
                        if (var6 >= var8.length) {
                           throw FormatException.getFormatInstance();
                        }

                        var2 = var8[var6];
                        if (!var3) {
                           var1.append(var2);
                           break label77;
                        }

                        var1.append((char)(var2 + 128));
                     } else {
                        var8 = TEXT_SHIFT2_SET_CHARS;
                        if (var6 >= var8.length) {
                           if (var6 != 27) {
                              if (var6 != 30) {
                                 throw FormatException.getFormatInstance();
                              }

                              var3 = true;
                           } else {
                              var1.append('\u001d');
                           }
                           break label77;
                        }

                        var2 = var8[var6];
                        if (!var3) {
                           var1.append(var2);
                           break label77;
                        }

                        var1.append((char)(var2 + 128));
                     }
                  } else {
                     if (!var3) {
                        var1.append((char)var6);
                        break label77;
                     }

                     var1.append((char)(var6 + 128));
                  }

                  var3 = false;
               }

               var4 = 0;
            }
         }
      } while(var0.available() > 0);

   }

   private static void parseTwoBytes(int var0, int var1, int[] var2) {
      var1 = (var0 << 8) + var1 - 1;
      var0 = var1 / 1600;
      var2[0] = var0;
      var1 -= var0 * 1600;
      var0 = var1 / 40;
      var2[1] = var0;
      var2[2] = var1 - var0 * 40;
   }

   private static int unrandomize255State(int var0, int var1) {
      var0 -= var1 * 149 % 255 + 1;
      return var0 >= 0 ? var0 : var0 + 256;
   }

   private static enum Mode {
      private static final Mode[] $VALUES;
      ANSIX12_ENCODE,
      ASCII_ENCODE,
      BASE256_ENCODE,
      C40_ENCODE,
      EDIFACT_ENCODE,
      PAD_ENCODE,
      TEXT_ENCODE;

      static {
         Mode var1 = new Mode("PAD_ENCODE", 0);
         PAD_ENCODE = var1;
         Mode var5 = new Mode("ASCII_ENCODE", 1);
         ASCII_ENCODE = var5;
         Mode var2 = new Mode("C40_ENCODE", 2);
         C40_ENCODE = var2;
         Mode var0 = new Mode("TEXT_ENCODE", 3);
         TEXT_ENCODE = var0;
         Mode var3 = new Mode("ANSIX12_ENCODE", 4);
         ANSIX12_ENCODE = var3;
         Mode var6 = new Mode("EDIFACT_ENCODE", 5);
         EDIFACT_ENCODE = var6;
         Mode var4 = new Mode("BASE256_ENCODE", 6);
         BASE256_ENCODE = var4;
         $VALUES = new Mode[]{var1, var5, var2, var0, var3, var6, var4};
      }
   }
}
