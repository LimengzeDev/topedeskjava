package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.PDF417ResultMetadata;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

final class DecodedBitStreamParser {
   private static final int AL = 28;
   private static final int AS = 27;
   private static final int BEGIN_MACRO_PDF417_CONTROL_BLOCK = 928;
   private static final int BEGIN_MACRO_PDF417_OPTIONAL_FIELD = 923;
   private static final int BYTE_COMPACTION_MODE_LATCH = 901;
   private static final int BYTE_COMPACTION_MODE_LATCH_6 = 924;
   private static final int ECI_CHARSET = 927;
   private static final int ECI_GENERAL_PURPOSE = 926;
   private static final int ECI_USER_DEFINED = 925;
   private static final BigInteger[] EXP900;
   private static final int LL = 27;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_ADDRESSEE = 4;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_CHECKSUM = 6;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_FILE_NAME = 0;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_FILE_SIZE = 5;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_SEGMENT_COUNT = 1;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_SENDER = 3;
   private static final int MACRO_PDF417_OPTIONAL_FIELD_TIME_STAMP = 2;
   private static final int MACRO_PDF417_TERMINATOR = 922;
   private static final int MAX_NUMERIC_CODEWORDS = 15;
   private static final char[] MIXED_CHARS = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
   private static final int ML = 28;
   private static final int MODE_SHIFT_TO_BYTE_COMPACTION_MODE = 913;
   private static final int NUMBER_OF_SEQUENCE_CODEWORDS = 2;
   private static final int NUMERIC_COMPACTION_MODE_LATCH = 902;
   private static final int PAL = 29;
   private static final int PL = 25;
   private static final int PS = 29;
   private static final char[] PUNCT_CHARS = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
   private static final int TEXT_COMPACTION_MODE_LATCH = 900;

   static {
      BigInteger[] var2 = new BigInteger[16];
      EXP900 = var2;
      var2[0] = BigInteger.ONE;
      BigInteger var1 = BigInteger.valueOf(900L);
      var2[1] = var1;
      int var0 = 2;

      while(true) {
         var2 = EXP900;
         if (var0 >= var2.length) {
            return;
         }

         var2[var0] = var2[var0 - 1].multiply(var1);
         ++var0;
      }
   }

   private DecodedBitStreamParser() {
   }

   private static int byteCompaction(int var0, int[] var1, Charset var2, int var3, StringBuilder var4) {
      ByteArrayOutputStream var15 = new ByteArrayOutputStream();
      int var5 = 6;
      byte var9 = 0;
      int var6;
      boolean var7;
      int var8;
      long var10;
      if (var0 != 901) {
         if (var0 != 924) {
            var0 = var3;
         } else {
            var7 = false;
            var6 = var3;

            label118:
            while(true) {
               var5 = 0;
               var10 = 0L;

               while(true) {
                  var0 = var6;
                  if (var6 >= var1[0]) {
                     break label118;
                  }

                  var0 = var6;
                  if (var7) {
                     break label118;
                  }

                  long var12;
                  boolean var16;
                  label131: {
                     var0 = var6 + 1;
                     var3 = var1[var6];
                     if (var3 < 900) {
                        ++var5;
                        var10 = var10 * 900L + (long)var3;
                     } else {
                        label130: {
                           if (var3 != 928) {
                              switch (var3) {
                                 case 900:
                                 case 901:
                                 case 902:
                                    break;
                                 default:
                                    switch (var3) {
                                       case 922:
                                       case 923:
                                       case 924:
                                          break;
                                       default:
                                          break label130;
                                    }
                              }
                           }

                           --var0;
                           var16 = true;
                           var12 = var10;
                           var8 = var5;
                           break label131;
                        }
                     }

                     var16 = var7;
                     var8 = var5;
                     var12 = var10;
                  }

                  var6 = var0;
                  var7 = var16;
                  var5 = var8;
                  var10 = var12;
                  if (var8 % 5 == 0) {
                     var6 = var0;
                     var7 = var16;
                     var5 = var8;
                     var10 = var12;
                     if (var8 > 0) {
                        var5 = 0;

                        while(true) {
                           var6 = var0;
                           var7 = var16;
                           if (var5 >= 6) {
                              continue label118;
                           }

                           var15.write((byte)((int)(var12 >> (5 - var5) * 8)));
                           ++var5;
                        }
                     }
                  }
               }
            }
         }
      } else {
         int[] var14 = new int[6];
         var0 = var3 + 1;
         var6 = var1[var3];
         var7 = false;
         byte var17 = (byte)var5;

         label82:
         while(true) {
            var5 = 0;
            var10 = 0L;

            while(true) {
               while(var0 < var1[0] && !var7) {
                  var8 = var5 + 1;
                  var14[var5] = var6;
                  var10 = var10 * 900L + (long)var6;
                  var6 = var0 + 1;
                  var5 = var1[var0];
                  if (var5 != 928) {
                     switch (var5) {
                        case 900:
                        case 901:
                        case 902:
                           break;
                        default:
                           switch (var5) {
                              case 922:
                              case 923:
                              case 924:
                                 break;
                              default:
                                 if (var8 % 5 == 0 && var8 > 0) {
                                    for(var0 = 0; var0 < var17; var17 = 6) {
                                       var15.write((byte)((int)(var10 >> (5 - var0) * 8)));
                                       ++var0;
                                    }

                                    var0 = var6;
                                    var6 = var5;
                                    continue label82;
                                 }

                                 var0 = var6;
                                 var17 = 6;
                                 var6 = var5;
                                 var5 = var8;
                                 continue;
                           }
                     }
                  }

                  var0 = var6 - 1;
                  var6 = var5;
                  var5 = var8;
                  var17 = 6;
                  var7 = true;
               }

               int var18 = var9;
               var3 = var5;
               if (var0 == var1[0]) {
                  var18 = var9;
                  var3 = var5;
                  if (var6 < 900) {
                     var14[var5] = var6;
                     var3 = var5 + 1;
                     var18 = var9;
                  }
               }

               while(var18 < var3) {
                  var15.write((byte)var14[var18]);
                  ++var18;
               }
               break label82;
            }
         }
      }

      var4.append(new String(var15.toByteArray(), var2));
      return var0;
   }

   static DecoderResult decode(int[] var0, String var1) throws FormatException {
      StringBuilder var7 = new StringBuilder(var0.length << 1);
      Charset var5 = StandardCharsets.ISO_8859_1;
      int var3 = var0[1];
      PDF417ResultMetadata var6 = new PDF417ResultMetadata();

      int var4;
      for(int var2 = 2; var2 < var0[0]; var2 = var4) {
         if (var3 != 913) {
            label37:
            switch (var3) {
               case 900:
                  var2 = textCompaction(var0, var2, var7);
                  break;
               case 902:
                  var2 = numericCompaction(var0, var2, var7);
                  break;
               default:
                  switch (var3) {
                     case 922:
                     case 923:
                        throw FormatException.getFormatInstance();
                     case 924:
                        break;
                     case 925:
                        ++var2;
                        break label37;
                     case 926:
                        var2 += 2;
                        break label37;
                     case 927:
                        var3 = var2 + 1;
                        var5 = Charset.forName(CharacterSetECI.getCharacterSetECIByValue(var0[var2]).name());
                        var2 = var3;
                        break label37;
                     case 928:
                        var2 = decodeMacroBlock(var0, var2, var6);
                        break label37;
                     default:
                        var2 = textCompaction(var0, var2 - 1, var7);
                        break label37;
                  }
               case 901:
                  var2 = byteCompaction(var3, var0, var5, var2, var7);
            }
         } else {
            var3 = var2 + 1;
            var7.append((char)var0[var2]);
            var2 = var3;
         }

         if (var2 >= var0.length) {
            throw FormatException.getFormatInstance();
         }

         var4 = var2 + 1;
         var3 = var0[var2];
      }

      if (var7.length() != 0) {
         DecoderResult var8 = new DecoderResult((byte[])null, var7.toString(), (List)null, var1);
         var8.setOther(var6);
         return var8;
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   private static String decodeBase900toBase10(int[] var0, int var1) throws FormatException {
      BigInteger var3 = BigInteger.ZERO;

      for(int var2 = 0; var2 < var1; ++var2) {
         var3 = var3.add(EXP900[var1 - var2 - 1].multiply(BigInteger.valueOf((long)var0[var2])));
      }

      String var4 = var3.toString();
      if (var4.charAt(0) == '1') {
         return var4.substring(1);
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   static int decodeMacroBlock(int[] var0, int var1, PDF417ResultMetadata var2) throws FormatException {
      if (var1 + 2 > var0[0]) {
         throw FormatException.getFormatInstance();
      } else {
         int[] var6 = new int[2];

         int var3;
         for(var3 = 0; var3 < 2; ++var1) {
            var6[var3] = var0[var1];
            ++var3;
         }

         var2.setSegmentIndex(Integer.parseInt(decodeBase900toBase10(var6, 2)));
         StringBuilder var7 = new StringBuilder();
         var1 = textCompaction(var0, var1, var7);
         var2.setFileId(var7.toString());
         if (var0[var1] == 923) {
            var3 = var1 + 1;
         } else {
            var3 = -1;
         }

         int var4;
         while(var1 < var0[0]) {
            var4 = var0[var1];
            if (var4 != 922) {
               if (var4 != 923) {
                  throw FormatException.getFormatInstance();
               }

               ++var1;
               switch (var0[var1]) {
                  case 0:
                     var7 = new StringBuilder();
                     var1 = textCompaction(var0, var1 + 1, var7);
                     var2.setFileName(var7.toString());
                     break;
                  case 1:
                     var7 = new StringBuilder();
                     var1 = numericCompaction(var0, var1 + 1, var7);
                     var2.setSegmentCount(Integer.parseInt(var7.toString()));
                     break;
                  case 2:
                     var7 = new StringBuilder();
                     var1 = numericCompaction(var0, var1 + 1, var7);
                     var2.setTimestamp(Long.parseLong(var7.toString()));
                     break;
                  case 3:
                     var7 = new StringBuilder();
                     var1 = textCompaction(var0, var1 + 1, var7);
                     var2.setSender(var7.toString());
                     break;
                  case 4:
                     var7 = new StringBuilder();
                     var1 = textCompaction(var0, var1 + 1, var7);
                     var2.setAddressee(var7.toString());
                     break;
                  case 5:
                     var7 = new StringBuilder();
                     var1 = numericCompaction(var0, var1 + 1, var7);
                     var2.setFileSize(Long.parseLong(var7.toString()));
                     break;
                  case 6:
                     var7 = new StringBuilder();
                     var1 = numericCompaction(var0, var1 + 1, var7);
                     var2.setChecksum(Integer.parseInt(var7.toString()));
                     break;
                  default:
                     throw FormatException.getFormatInstance();
               }
            } else {
               ++var1;
               var2.setLastSegment(true);
            }
         }

         if (var3 != -1) {
            int var5 = var1 - var3;
            var4 = var5;
            if (var2.isLastSegment()) {
               var4 = var5 - 1;
            }

            var2.setOptionalData(Arrays.copyOfRange(var0, var3, var4 + var3));
         }

         return var1;
      }
   }

   private static void decodeTextCompaction(int[] var0, int[] var1, int var2, StringBuilder var3) {
      Mode var10 = DecodedBitStreamParser.Mode.ALPHA;
      Mode var9 = DecodedBitStreamParser.Mode.ALPHA;

      Mode var11;
      for(int var5 = 0; var5 < var2; var9 = var11) {
         char var4;
         Mode var8;
         label146: {
            label163: {
               label142: {
                  int var6;
                  label141: {
                     label140: {
                        int var7 = var0[var5];
                        var6 = null.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[var10.ordinal()];
                        var4 = ' ';
                        switch (var6) {
                           case 1:
                              if (var7 < 26) {
                                 var6 = var7 + 65;
                                 break label141;
                              }

                              if (var7 == 900) {
                                 var8 = DecodedBitStreamParser.Mode.ALPHA;
                                 break label142;
                              }

                              if (var7 == 913) {
                                 var3.append((char)var1[var5]);
                                 var8 = var10;
                                 break label142;
                              }

                              var8 = var10;
                              var11 = var9;
                              switch (var7) {
                                 case 26:
                                    break label146;
                                 case 27:
                                    var8 = DecodedBitStreamParser.Mode.LOWER;
                                    break label142;
                                 case 28:
                                    var8 = DecodedBitStreamParser.Mode.MIXED;
                                    break label142;
                                 case 29:
                                    var8 = DecodedBitStreamParser.Mode.PUNCT_SHIFT;
                                    break label140;
                                 default:
                                    var8 = var10;
                                    break label142;
                              }
                           case 2:
                              if (var7 < 26) {
                                 var6 = var7 + 97;
                                 break label141;
                              }

                              if (var7 == 900) {
                                 var8 = DecodedBitStreamParser.Mode.ALPHA;
                                 break label142;
                              }

                              if (var7 == 913) {
                                 var3.append((char)var1[var5]);
                                 var8 = var10;
                                 break label142;
                              }

                              var8 = var10;
                              var11 = var9;
                              switch (var7) {
                                 case 26:
                                    break label146;
                                 case 27:
                                    var8 = DecodedBitStreamParser.Mode.ALPHA_SHIFT;
                                    break label140;
                                 case 28:
                                    var8 = DecodedBitStreamParser.Mode.MIXED;
                                    break label142;
                                 case 29:
                                    var8 = DecodedBitStreamParser.Mode.PUNCT_SHIFT;
                                    break label140;
                                 default:
                                    var8 = var10;
                                    break label142;
                              }
                           case 3:
                              if (var7 < 25) {
                                 var4 = MIXED_CHARS[var7];
                                 var8 = var10;
                                 var11 = var9;
                                 break label146;
                              }

                              if (var7 != 900) {
                                 if (var7 == 913) {
                                    var3.append((char)var1[var5]);
                                    var8 = var10;
                                    break label142;
                                 }

                                 var8 = var10;
                                 var11 = var9;
                                 switch (var7) {
                                    case 25:
                                       var8 = DecodedBitStreamParser.Mode.PUNCT;
                                       break label142;
                                    case 26:
                                       break label146;
                                    case 27:
                                       var8 = DecodedBitStreamParser.Mode.LOWER;
                                       break label142;
                                    case 28:
                                       break;
                                    case 29:
                                       var8 = DecodedBitStreamParser.Mode.PUNCT_SHIFT;
                                       break label140;
                                    default:
                                       var8 = var10;
                                       break label142;
                                 }
                              }

                              var8 = DecodedBitStreamParser.Mode.ALPHA;
                              break label142;
                           case 4:
                              if (var7 < 29) {
                                 var4 = PUNCT_CHARS[var7];
                                 var8 = var10;
                                 var11 = var9;
                                 break label146;
                              }

                              if (var7 != 29 && var7 != 900) {
                                 if (var7 != 913) {
                                    var8 = var10;
                                 } else {
                                    var3.append((char)var1[var5]);
                                    var8 = var10;
                                 }
                                 break label142;
                              }

                              var8 = DecodedBitStreamParser.Mode.ALPHA;
                              break label142;
                           case 5:
                              if (var7 < 26) {
                                 var4 = (char)(var7 + 65);
                                 break label163;
                              }

                              if (var7 == 26) {
                                 break label163;
                              }

                              if (var7 == 900) {
                                 var8 = DecodedBitStreamParser.Mode.ALPHA;
                                 break label142;
                              }
                              break;
                           case 6:
                              if (var7 < 29) {
                                 var4 = PUNCT_CHARS[var7];
                                 break label163;
                              }

                              if (var7 != 29 && var7 != 900) {
                                 if (var7 == 913) {
                                    var3.append((char)var1[var5]);
                                 }
                                 break;
                              }

                              var8 = DecodedBitStreamParser.Mode.ALPHA;
                              break label142;
                           default:
                              var8 = var10;
                              break label142;
                        }

                        var8 = var9;
                        break label142;
                     }

                     var4 = 0;
                     var11 = var10;
                     break label146;
                  }

                  var4 = (char)var6;
                  var8 = var10;
                  var11 = var9;
                  break label146;
               }

               var4 = 0;
               var11 = var9;
               break label146;
            }

            var8 = var9;
            var11 = var9;
         }

         if (var4 != 0) {
            var3.append(var4);
         }

         ++var5;
         var10 = var8;
      }

   }

   private static int numericCompaction(int[] var0, int var1, StringBuilder var2) throws FormatException {
      int[] var7 = new int[15];
      boolean var3 = false;
      int var5 = 0;
      int var4 = var1;

      for(var1 = var5; var4 < var0[0] && !var3; var1 = var5) {
         var5 = var4 + 1;
         int var6 = var0[var4];
         if (var5 == var0[0]) {
            var3 = true;
         }

         if (var6 < 900) {
            var7[var1] = var6;
            ++var1;
            var4 = var5;
         } else {
            label44: {
               if (var6 != 900 && var6 != 901 && var6 != 928) {
                  switch (var6) {
                     case 922:
                     case 923:
                     case 924:
                        break;
                     default:
                        var4 = var5;
                        break label44;
                  }
               }

               var4 = var5 - 1;
               var3 = true;
            }
         }

         if (var1 % 15 != 0 && var6 != 902) {
            var5 = var1;
            if (!var3) {
               continue;
            }
         }

         var5 = var1;
         if (var1 > 0) {
            var2.append(decodeBase900toBase10(var7, var1));
            var5 = 0;
         }
      }

      return var4;
   }

   private static int textCompaction(int[] var0, int var1, StringBuilder var2) {
      int[] var6 = new int[var0[0] - var1 << 1];
      int[] var7 = new int[var0[0] - var1 << 1];
      boolean var4 = false;
      int var3 = 0;

      while(var1 < var0[0] && !var4) {
         int var5 = var1 + 1;
         var1 = var0[var1];
         if (var1 < 900) {
            var6[var3] = var1 / 30;
            var6[var3 + 1] = var1 % 30;
            var3 += 2;
         } else {
            label47: {
               if (var1 == 913) {
                  var6[var3] = 913;
                  var1 = var5 + 1;
                  var7[var3] = var0[var5];
                  ++var3;
                  continue;
               }

               if (var1 != 928) {
                  switch (var1) {
                     case 900:
                        var6[var3] = 900;
                        ++var3;
                        break label47;
                     case 901:
                     case 902:
                        break;
                     default:
                        switch (var1) {
                           case 922:
                           case 923:
                           case 924:
                              break;
                           default:
                              break label47;
                        }
                  }
               }

               var1 = var5 - 1;
               var4 = true;
               continue;
            }
         }

         var1 = var5;
      }

      decodeTextCompaction(var6, var7, var3, var2);
      return var1;
   }

   private static enum Mode {
      private static final Mode[] $VALUES;
      ALPHA,
      ALPHA_SHIFT,
      LOWER,
      MIXED,
      PUNCT,
      PUNCT_SHIFT;

      static {
         Mode var5 = new Mode("ALPHA", 0);
         ALPHA = var5;
         Mode var1 = new Mode("LOWER", 1);
         LOWER = var1;
         Mode var2 = new Mode("MIXED", 2);
         MIXED = var2;
         Mode var3 = new Mode("PUNCT", 3);
         PUNCT = var3;
         Mode var4 = new Mode("ALPHA_SHIFT", 4);
         ALPHA_SHIFT = var4;
         Mode var0 = new Mode("PUNCT_SHIFT", 5);
         PUNCT_SHIFT = var0;
         $VALUES = new Mode[]{var5, var1, var2, var3, var4, var0};
      }
   }
}
