package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

final class DecodedBitStreamParser {
   private static final char[] ALPHANUMERIC_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();
   private static final int GB2312_SUBSET = 1;

   private DecodedBitStreamParser() {
   }

   static DecoderResult decode(byte[] var0, Version var1, ErrorCorrectionLevel var2, Map<DecodeHintType, ?> var3) throws FormatException {
      BitSource var16 = new BitSource(var0);
      StringBuilder var15 = new StringBuilder(50);
      ArrayList var14 = new ArrayList(1);
      CharacterSetECI var11 = null;
      boolean var10 = false;
      int var5 = -1;
      int var4 = -1;

      while(true) {
         Mode var13;
         boolean var10001;
         label174: {
            try {
               if (var16.available() < 4) {
                  var13 = Mode.TERMINATOR;
                  break label174;
               }
            } catch (IllegalArgumentException var33) {
               var10001 = false;
               break;
            }

            try {
               var13 = Mode.forBits(var16.readBits(4));
            } catch (IllegalArgumentException var32) {
               var10001 = false;
               break;
            }
         }

         int var6 = var5;
         int var7 = var4;
         CharacterSetECI var12 = var11;

         label181: {
            label163: {
               label162: {
                  label182: {
                     label183: {
                        label184: {
                           label185: {
                              try {
                                 switch (var13) {
                                    case TERMINATOR:
                                       break label162;
                                    case FNC1_FIRST_POSITION:
                                    case FNC1_SECOND_POSITION:
                                       break label182;
                                    case STRUCTURED_APPEND:
                                       break label183;
                                    case ECI:
                                       break label184;
                                    case HANZI:
                                       break;
                                    default:
                                       break label185;
                                 }
                              } catch (IllegalArgumentException var31) {
                                 var10001 = false;
                                 break;
                              }

                              int var8;
                              int var9;
                              try {
                                 var9 = var16.readBits(4);
                                 var8 = var16.readBits(var13.getCharacterCountBits(var1));
                              } catch (IllegalArgumentException var29) {
                                 var10001 = false;
                                 break;
                              }

                              var6 = var5;
                              var7 = var4;
                              var12 = var11;
                              if (var9 == 1) {
                                 try {
                                    decodeHanziSegment(var16, var15, var8);
                                 } catch (IllegalArgumentException var28) {
                                    var10001 = false;
                                    break;
                                 }

                                 var6 = var5;
                                 var7 = var4;
                                 var12 = var11;
                              }
                              break label162;
                           }

                           try {
                              var6 = var13.getCharacterCountBits(var1);
                           } catch (IllegalArgumentException var26) {
                              var10001 = false;
                              break;
                           }

                           try {
                              var6 = var16.readBits(var6);
                              var7 = null.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[var13.ordinal()];
                           } catch (IllegalArgumentException var25) {
                              var10001 = false;
                              break;
                           }

                           if (var7 == 1) {
                              try {
                                 decodeNumericSegment(var16, var15, var6);
                                 break label163;
                              } catch (IllegalArgumentException var21) {
                                 var10001 = false;
                                 break;
                              }
                           }

                           if (var7 == 2) {
                              try {
                                 decodeAlphanumericSegment(var16, var15, var6, var10);
                                 break label163;
                              } catch (IllegalArgumentException var22) {
                                 var10001 = false;
                                 break;
                              }
                           }

                           if (var7 == 3) {
                              try {
                                 decodeByteSegment(var16, var15, var6, var11, var14, var3);
                                 break label163;
                              } catch (IllegalArgumentException var23) {
                                 var10001 = false;
                                 break;
                              }
                           }

                           if (var7 != 4) {
                              try {
                                 throw FormatException.getFormatInstance();
                              } catch (IllegalArgumentException var19) {
                                 var10001 = false;
                                 break;
                              }
                           }

                           try {
                              decodeKanjiSegment(var16, var15, var6);
                           } catch (IllegalArgumentException var24) {
                              var10001 = false;
                              break;
                           }

                           var6 = var5;
                           var7 = var4;
                           var12 = var11;
                           break label162;
                        }

                        try {
                           var12 = CharacterSetECI.getCharacterSetECIByValue(parseECIValue(var16));
                        } catch (IllegalArgumentException var27) {
                           var10001 = false;
                           break;
                        }

                        if (var12 == null) {
                           try {
                              throw FormatException.getFormatInstance();
                           } catch (IllegalArgumentException var17) {
                              var10001 = false;
                              break;
                           }
                        }

                        var7 = var4;
                        var6 = var5;
                        break label162;
                     }

                     try {
                        if (var16.available() < 16) {
                           break label181;
                        }

                        var6 = var16.readBits(8);
                        var7 = var16.readBits(8);
                     } catch (IllegalArgumentException var30) {
                        var10001 = false;
                        break;
                     }

                     var12 = var11;
                     break label162;
                  }

                  var10 = true;
                  break label163;
               }

               var5 = var6;
               var4 = var7;
               var11 = var12;
            }

            Mode var37;
            try {
               var37 = Mode.TERMINATOR;
            } catch (IllegalArgumentException var20) {
               var10001 = false;
               break;
            }

            if (var13 == var37) {
               String var36 = var15.toString();
               ArrayList var34;
               if (var14.isEmpty()) {
                  var34 = null;
               } else {
                  var34 = var14;
               }

               String var35;
               if (var2 == null) {
                  var35 = null;
               } else {
                  var35 = var2.toString();
               }

               return new DecoderResult(var0, var36, var34, var35, var5, var4);
            }
            continue;
         }

         try {
            throw FormatException.getFormatInstance();
         } catch (IllegalArgumentException var18) {
            var10001 = false;
            break;
         }
      }

      throw FormatException.getFormatInstance();
   }

   private static void decodeAlphanumericSegment(BitSource var0, StringBuilder var1, int var2, boolean var3) throws FormatException {
      int var4;
      for(var4 = var1.length(); var2 > 1; var2 -= 2) {
         if (var0.available() < 11) {
            throw FormatException.getFormatInstance();
         }

         int var5 = var0.readBits(11);
         var1.append(toAlphaNumericChar(var5 / 45));
         var1.append(toAlphaNumericChar(var5 % 45));
      }

      if (var2 == 1) {
         if (var0.available() < 6) {
            throw FormatException.getFormatInstance();
         }

         var1.append(toAlphaNumericChar(var0.readBits(6)));
      }

      if (var3) {
         for(var2 = var4; var2 < var1.length(); ++var2) {
            if (var1.charAt(var2) == '%') {
               if (var2 < var1.length() - 1) {
                  var4 = var2 + 1;
                  if (var1.charAt(var4) == '%') {
                     var1.deleteCharAt(var4);
                     continue;
                  }
               }

               var1.setCharAt(var2, '\u001d');
            }
         }
      }

   }

   private static void decodeByteSegment(BitSource var0, StringBuilder var1, int var2, CharacterSetECI var3, Collection<byte[]> var4, Map<DecodeHintType, ?> var5) throws FormatException {
      if (var2 << 3 > var0.available()) {
         throw FormatException.getFormatInstance();
      } else {
         byte[] var7 = new byte[var2];

         for(int var6 = 0; var6 < var2; ++var6) {
            var7[var6] = (byte)var0.readBits(8);
         }

         String var9;
         if (var3 == null) {
            var9 = StringUtils.guessEncoding(var7, var5);
         } else {
            var9 = var3.name();
         }

         try {
            String var10 = new String(var7, var9);
            var1.append(var10);
         } catch (UnsupportedEncodingException var8) {
            throw FormatException.getFormatInstance();
         }

         var4.add(var7);
      }
   }

   private static void decodeHanziSegment(BitSource var0, StringBuilder var1, int var2) throws FormatException {
      if (var2 * 13 <= var0.available()) {
         byte[] var6 = new byte[var2 * 2];

         for(int var3 = 0; var2 > 0; --var2) {
            int var4 = var0.readBits(13);
            int var5 = var4 % 96 | var4 / 96 << 8;
            char var9;
            if (var5 < 2560) {
               var9 = 'ꆡ';
            } else {
               var9 = 'ꚡ';
            }

            var4 = var5 + var9;
            var6[var3] = (byte)(var4 >> 8);
            var6[var3 + 1] = (byte)var4;
            var3 += 2;
         }

         try {
            String var8 = new String(var6, "GB2312");
            var1.append(var8);
         } catch (UnsupportedEncodingException var7) {
            throw FormatException.getFormatInstance();
         }
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static void decodeKanjiSegment(BitSource var0, StringBuilder var1, int var2) throws FormatException {
      if (var2 * 13 <= var0.available()) {
         byte[] var6 = new byte[var2 * 2];

         for(int var3 = 0; var2 > 0; --var2) {
            int var4 = var0.readBits(13);
            int var5 = var4 % 192 | var4 / 192 << 8;
            char var9;
            if (var5 < 7936) {
               var9 = '腀';
            } else {
               var9 = '셀';
            }

            var4 = var5 + var9;
            var6[var3] = (byte)(var4 >> 8);
            var6[var3 + 1] = (byte)var4;
            var3 += 2;
         }

         try {
            String var8 = new String(var6, "SJIS");
            var1.append(var8);
         } catch (UnsupportedEncodingException var7) {
            throw FormatException.getFormatInstance();
         }
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static void decodeNumericSegment(BitSource var0, StringBuilder var1, int var2) throws FormatException {
      while(true) {
         if (var2 >= 3) {
            if (var0.available() >= 10) {
               int var3 = var0.readBits(10);
               if (var3 < 1000) {
                  var1.append(toAlphaNumericChar(var3 / 100));
                  var1.append(toAlphaNumericChar(var3 / 10 % 10));
                  var1.append(toAlphaNumericChar(var3 % 10));
                  var2 -= 3;
                  continue;
               }

               throw FormatException.getFormatInstance();
            }

            throw FormatException.getFormatInstance();
         }

         if (var2 == 2) {
            if (var0.available() >= 7) {
               var2 = var0.readBits(7);
               if (var2 < 100) {
                  var1.append(toAlphaNumericChar(var2 / 10));
                  var1.append(toAlphaNumericChar(var2 % 10));
                  return;
               }

               throw FormatException.getFormatInstance();
            }

            throw FormatException.getFormatInstance();
         }

         if (var2 == 1) {
            if (var0.available() < 4) {
               throw FormatException.getFormatInstance();
            }

            var2 = var0.readBits(4);
            if (var2 >= 10) {
               throw FormatException.getFormatInstance();
            }

            var1.append(toAlphaNumericChar(var2));
         }

         return;
      }
   }

   private static int parseECIValue(BitSource var0) throws FormatException {
      int var1 = var0.readBits(8);
      if ((var1 & 128) == 0) {
         return var1 & 127;
      } else if ((var1 & 192) == 128) {
         return var0.readBits(8) | (var1 & 63) << 8;
      } else if ((var1 & 224) == 192) {
         return var0.readBits(16) | (var1 & 31) << 16;
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static char toAlphaNumericChar(int var0) throws FormatException {
      char[] var1 = ALPHANUMERIC_CHARS;
      if (var0 < var1.length) {
         return var1[var0];
      } else {
         throw FormatException.getFormatInstance();
      }
   }
}
