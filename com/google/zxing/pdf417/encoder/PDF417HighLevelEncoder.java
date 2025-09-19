package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

final class PDF417HighLevelEncoder {
   private static final int BYTE_COMPACTION = 1;
   private static final Charset DEFAULT_ENCODING;
   private static final int ECI_CHARSET = 927;
   private static final int ECI_GENERAL_PURPOSE = 926;
   private static final int ECI_USER_DEFINED = 925;
   private static final int LATCH_TO_BYTE = 924;
   private static final int LATCH_TO_BYTE_PADDED = 901;
   private static final int LATCH_TO_NUMERIC = 902;
   private static final int LATCH_TO_TEXT = 900;
   private static final byte[] MIXED;
   private static final int NUMERIC_COMPACTION = 2;
   private static final byte[] PUNCTUATION;
   private static final int SHIFT_TO_BYTE = 913;
   private static final int SUBMODE_ALPHA = 0;
   private static final int SUBMODE_LOWER = 1;
   private static final int SUBMODE_MIXED = 2;
   private static final int SUBMODE_PUNCTUATION = 3;
   private static final int TEXT_COMPACTION = 0;
   private static final byte[] TEXT_MIXED_RAW = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
   private static final byte[] TEXT_PUNCTUATION_RAW = new byte[]{59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

   static {
      byte[] var3 = new byte[128];
      MIXED = var3;
      PUNCTUATION = new byte[128];
      DEFAULT_ENCODING = StandardCharsets.ISO_8859_1;
      Arrays.fill(var3, (byte)-1);
      byte var1 = 0;
      int var0 = 0;

      while(true) {
         var3 = TEXT_MIXED_RAW;
         if (var0 >= var3.length) {
            Arrays.fill(PUNCTUATION, (byte)-1);
            var0 = var1;

            while(true) {
               var3 = TEXT_PUNCTUATION_RAW;
               if (var0 >= var3.length) {
                  return;
               }

               byte var4 = var3[var0];
               if (var4 > 0) {
                  PUNCTUATION[var4] = (byte)var0;
               }

               ++var0;
            }
         }

         byte var2 = var3[var0];
         if (var2 > 0) {
            MIXED[var2] = (byte)var0;
         }

         ++var0;
      }
   }

   private PDF417HighLevelEncoder() {
   }

   private static int determineConsecutiveBinaryCount(String var0, int var1, Charset var2) throws WriterException {
      CharsetEncoder var10 = var2.newEncoder();
      int var7 = var0.length();

      int var5;
      for(var5 = var1; var5 < var7; ++var5) {
         char var3 = var0.charAt(var5);
         int var4 = 0;

         int var6;
         while(true) {
            var6 = var4;
            if (var4 >= 13) {
               break;
            }

            var6 = var4;
            if (!isDigit(var3)) {
               break;
            }

            ++var4;
            int var8 = var5 + var4;
            var6 = var4;
            if (var8 >= var7) {
               break;
            }

            var3 = var0.charAt(var8);
         }

         if (var6 >= 13) {
            return var5 - var1;
         }

         var3 = var0.charAt(var5);
         if (!var10.canEncode(var3)) {
            StringBuilder var9 = new StringBuilder("Non-encodable character detected: ");
            var9.append(var3);
            var9.append(" (Unicode: ");
            var9.append(var3);
            var9.append(')');
            throw new WriterException(var9.toString());
         }
      }

      return var5 - var1;
   }

   private static int determineConsecutiveDigitCount(CharSequence var0, int var1) {
      int var6 = var0.length();
      int var4 = 0;
      int var5 = 0;
      if (var1 < var6) {
         char var2 = var0.charAt(var1);
         int var3 = var1;
         var1 = var5;

         while(true) {
            var4 = var1;
            if (!isDigit(var2)) {
               break;
            }

            var4 = var1;
            if (var3 >= var6) {
               break;
            }

            var4 = var1 + 1;
            var5 = var3 + 1;
            var1 = var4;
            var3 = var5;
            if (var5 < var6) {
               var2 = var0.charAt(var5);
               var1 = var4;
               var3 = var5;
            }
         }
      }

      return var4;
   }

   private static int determineConsecutiveTextCount(CharSequence var0, int var1) {
      int var7 = var0.length();
      int var3 = var1;

      int var5;
      while(true) {
         var5 = var3;
         if (var3 >= var7) {
            break;
         }

         char var2 = var0.charAt(var3);
         var5 = 0;
         int var4 = var3;

         while(var5 < 13 && isDigit(var2) && var4 < var7) {
            var3 = var5 + 1;
            int var6 = var4 + 1;
            var4 = var6;
            var5 = var3;
            if (var6 < var7) {
               var2 = var0.charAt(var6);
               var4 = var6;
               var5 = var3;
            }
         }

         if (var5 >= 13) {
            return var4 - var1 - var5;
         }

         var3 = var4;
         if (var5 <= 0) {
            var5 = var4;
            if (!isText(var0.charAt(var4))) {
               break;
            }

            var3 = var4 + 1;
         }
      }

      return var5 - var1;
   }

   private static void encodeBinary(byte[] var0, int var1, int var2, int var3, StringBuilder var4) {
      if (var2 == 1 && var3 == 0) {
         var4.append('Α');
      } else if (var2 % 6 == 0) {
         var4.append('Μ');
      } else {
         var4.append('΅');
      }

      int var5;
      if (var2 >= 6) {
         char[] var12 = new char[5];
         var3 = var1;

         while(true) {
            var5 = var3;
            if (var1 + var2 - var3 < 6) {
               break;
            }

            long var8 = 0L;
            byte var7 = 0;
            int var6 = 0;

            while(true) {
               long var10 = var8;
               var5 = var7;
               if (var6 >= 6) {
                  while(var5 < 5) {
                     var12[var5] = (char)((int)(var10 % 900L));
                     var10 /= 900L;
                     ++var5;
                  }

                  for(var5 = 4; var5 >= 0; --var5) {
                     var4.append(var12[var5]);
                  }

                  var3 += 6;
                  break;
               }

               var8 = (var8 << 8) + (long)(var0[var3 + var6] & 255);
               ++var6;
            }
         }
      } else {
         var5 = var1;
      }

      while(var5 < var1 + var2) {
         var4.append((char)(var0[var5] & 255));
         ++var5;
      }

   }

   static String encodeHighLevel(String var0, Compaction var1, Charset var2) throws WriterException {
      StringBuilder var10 = new StringBuilder(var0.length());
      Charset var9;
      if (var2 == null) {
         var9 = DEFAULT_ENCODING;
      } else {
         var9 = var2;
         if (!DEFAULT_ENCODING.equals(var2)) {
            CharacterSetECI var11 = CharacterSetECI.getCharacterSetECIByName(var2.name());
            var9 = var2;
            if (var11 != null) {
               encodingECI(var11.getValue(), var10);
               var9 = var2;
            }
         }
      }

      int var8 = var0.length();
      int var3 = null.$SwitchMap$com$google$zxing$pdf417$encoder$Compaction[var1.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               int var5 = 0;
               var3 = 0;
               byte var4 = 0;

               while(true) {
                  while(var5 < var8) {
                     int var6 = determineConsecutiveDigitCount(var0, var5);
                     if (var6 >= 13) {
                        var10.append('Ά');
                        encodeNumeric(var0, var5, var6, var10);
                        var5 += var6;
                        var3 = 0;
                        var4 = 2;
                     } else {
                        int var7 = determineConsecutiveTextCount(var0, var5);
                        if (var7 < 5 && var6 != var8) {
                           var7 = determineConsecutiveBinaryCount(var0, var5, var9);
                           var6 = var7;
                           if (var7 == 0) {
                              var6 = 1;
                           }

                           var6 += var5;
                           byte[] var13 = var0.substring(var5, var6).getBytes(var9);
                           if (var13.length == 1 && var4 == 0) {
                              encodeBinary(var13, 0, 1, 0, var10);
                           } else {
                              encodeBinary(var13, 0, var13.length, var4, var10);
                              var3 = 0;
                              var4 = 1;
                           }

                           var5 = var6;
                        } else {
                           byte var14 = var4;
                           if (var4 != 0) {
                              var10.append('΄');
                              var3 = 0;
                              var14 = 0;
                           }

                           var3 = encodeText(var0, var5, var7, var10, var3);
                           var5 += var7;
                           var4 = var14;
                        }
                     }
                  }

                  return var10.toString();
               }
            } else {
               var10.append('Ά');
               encodeNumeric(var0, 0, var8, var10);
            }
         } else {
            byte[] var12 = var0.getBytes(var9);
            encodeBinary(var12, 0, var12.length, 1, var10);
         }
      } else {
         encodeText(var0, 0, var8, var10, 0);
      }

      return var10.toString();
   }

   private static void encodeNumeric(String var0, int var1, int var2, StringBuilder var3) {
      StringBuilder var9 = new StringBuilder(var2 / 3 + 1);
      BigInteger var11 = BigInteger.valueOf(900L);
      BigInteger var10 = BigInteger.valueOf(0L);

      int var6;
      for(int var4 = 0; var4 < var2; var4 += var6) {
         var9.setLength(0);
         var6 = Math.min(44, var2 - var4);
         StringBuilder var7 = new StringBuilder("1");
         int var5 = var1 + var4;
         var7.append(var0.substring(var5, var5 + var6));
         BigInteger var12 = new BigInteger(var7.toString());

         BigInteger var8;
         do {
            var9.append((char)var12.mod(var11).intValue());
            var8 = var12.divide(var11);
            var12 = var8;
         } while(!var8.equals(var10));

         for(var5 = var9.length() - 1; var5 >= 0; --var5) {
            var3.append(var9.charAt(var5));
         }
      }

   }

   private static int encodeText(CharSequence var0, int var1, int var2, StringBuilder var3, int var4) {
      StringBuilder var8 = new StringBuilder(var2);
      int var6 = 0;

      while(true) {
         label104:
         while(true) {
            char var5;
            int var7;
            label102:
            while(true) {
               while(true) {
                  var7 = var1 + var6;
                  var5 = var0.charAt(var7);
                  if (var4 != 0) {
                     if (var4 != 1) {
                        if (var4 != 2) {
                           if (!isPunctuation(var5)) {
                              var8.append('\u001d');
                              break label104;
                           }

                           var8.append((char)PUNCTUATION[var5]);
                           break label102;
                        }

                        if (isMixed(var5)) {
                           var8.append((char)MIXED[var5]);
                           break label102;
                        }

                        if (isAlphaUpper(var5)) {
                           var8.append('\u001c');
                           break label104;
                        }

                        if (!isAlphaLower(var5)) {
                           ++var7;
                           if (var7 < var2 && isPunctuation(var0.charAt(var7))) {
                              var4 = 3;
                              var8.append('\u0019');
                              continue;
                           }

                           var8.append('\u001d');
                           var8.append((char)PUNCTUATION[var5]);
                           break label102;
                        }

                        var8.append('\u001b');
                        break;
                     }

                     if (isAlphaLower(var5)) {
                        if (var5 == ' ') {
                           var8.append('\u001a');
                        } else {
                           var8.append((char)(var5 - 97));
                        }
                        break label102;
                     }

                     if (isAlphaUpper(var5)) {
                        var8.append('\u001b');
                        var8.append((char)(var5 - 65));
                        break label102;
                     }

                     if (!isMixed(var5)) {
                        var8.append('\u001d');
                        var8.append((char)PUNCTUATION[var5]);
                        break label102;
                     }

                     var8.append('\u001c');
                  } else {
                     if (isAlphaUpper(var5)) {
                        if (var5 == ' ') {
                           var8.append('\u001a');
                        } else {
                           var8.append((char)(var5 - 65));
                        }
                        break label102;
                     }

                     if (isAlphaLower(var5)) {
                        var8.append('\u001b');
                        break;
                     }

                     if (!isMixed(var5)) {
                        var8.append('\u001d');
                        var8.append((char)PUNCTUATION[var5]);
                        break label102;
                     }

                     var8.append('\u001c');
                  }

                  var4 = 2;
               }

               var4 = 1;
            }

            var7 = var6 + 1;
            var6 = var7;
            if (var7 >= var2) {
               var7 = var8.length();
               var1 = 0;

               char var9;
               for(var9 = 0; var1 < var7; ++var1) {
                  boolean var10;
                  if (var1 % 2 != 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  if (var10) {
                     var5 = (char)(var9 * 30 + var8.charAt(var1));
                     var3.append(var5);
                     var9 = var5;
                  } else {
                     var9 = var8.charAt(var1);
                  }
               }

               if (var7 % 2 != 0) {
                  var3.append((char)(var9 * 30 + 29));
               }

               return var4;
            }
         }

         var4 = 0;
      }
   }

   private static void encodingECI(int var0, StringBuilder var1) throws WriterException {
      if (var0 >= 0 && var0 < 900) {
         var1.append('Ο');
         var1.append((char)var0);
      } else if (var0 < 810900) {
         var1.append('Ξ');
         var1.append((char)(var0 / 900 - 1));
         var1.append((char)(var0 % 900));
      } else if (var0 < 811800) {
         var1.append('Ν');
         var1.append((char)(810900 - var0));
      } else {
         throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(var0)));
      }
   }

   private static boolean isAlphaLower(char var0) {
      return var0 == ' ' || var0 >= 'a' && var0 <= 'z';
   }

   private static boolean isAlphaUpper(char var0) {
      return var0 == ' ' || var0 >= 'A' && var0 <= 'Z';
   }

   private static boolean isDigit(char var0) {
      return var0 >= '0' && var0 <= '9';
   }

   private static boolean isMixed(char var0) {
      return MIXED[var0] != -1;
   }

   private static boolean isPunctuation(char var0) {
      return PUNCTUATION[var0] != -1;
   }

   private static boolean isText(char var0) {
      return var0 == '\t' || var0 == '\n' || var0 == '\r' || var0 >= ' ' && var0 <= '~';
   }
}
