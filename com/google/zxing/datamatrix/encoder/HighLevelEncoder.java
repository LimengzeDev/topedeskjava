package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.util.Arrays;

public final class HighLevelEncoder {
   static final int ASCII_ENCODATION = 0;
   static final int BASE256_ENCODATION = 5;
   static final int C40_ENCODATION = 1;
   static final char C40_UNLATCH = 'þ';
   static final int EDIFACT_ENCODATION = 4;
   static final char LATCH_TO_ANSIX12 = 'î';
   static final char LATCH_TO_BASE256 = 'ç';
   static final char LATCH_TO_C40 = 'æ';
   static final char LATCH_TO_EDIFACT = 'ð';
   static final char LATCH_TO_TEXT = 'ï';
   private static final char MACRO_05 = 'ì';
   private static final String MACRO_05_HEADER = "[)>\u001e05\u001d";
   private static final char MACRO_06 = 'í';
   private static final String MACRO_06_HEADER = "[)>\u001e06\u001d";
   private static final String MACRO_TRAILER = "\u001e\u0004";
   private static final char PAD = '\u0081';
   static final int TEXT_ENCODATION = 2;
   static final char UPPER_SHIFT = 'ë';
   static final int X12_ENCODATION = 3;
   static final char X12_UNLATCH = 'þ';

   private HighLevelEncoder() {
   }

   public static int determineConsecutiveDigitCount(CharSequence var0, int var1) {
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

            var5 = var1 + 1;
            var4 = var3 + 1;
            var1 = var5;
            var3 = var4;
            if (var4 < var6) {
               var2 = var0.charAt(var4);
               var1 = var5;
               var3 = var4;
            }
         }
      }

      return var4;
   }

   public static String encodeHighLevel(String var0) {
      return encodeHighLevel(var0, SymbolShapeHint.FORCE_NONE, (Dimension)null, (Dimension)null);
   }

   public static String encodeHighLevel(String var0, SymbolShapeHint var1, Dimension var2, Dimension var3) {
      ASCIIEncoder var8 = new ASCIIEncoder();
      int var5 = 0;
      C40Encoder var12 = new C40Encoder();
      TextEncoder var11 = new TextEncoder();
      X12Encoder var10 = new X12Encoder();
      EdifactEncoder var13 = new EdifactEncoder();
      Base256Encoder var9 = new Base256Encoder();
      EncoderContext var7 = new EncoderContext(var0);
      var7.setSymbolShape(var1);
      var7.setSizeConstraints(var2, var3);
      int var4;
      if (var0.startsWith("[)>\u001e05\u001d") && var0.endsWith("\u001e\u0004")) {
         var7.writeCodeword('ì');
         var7.setSkipAtEnd(2);
         var7.pos += 7;
         var4 = var5;
      } else {
         var4 = var5;
         if (var0.startsWith("[)>\u001e06\u001d")) {
            var4 = var5;
            if (var0.endsWith("\u001e\u0004")) {
               var7.writeCodeword('í');
               var7.setSkipAtEnd(2);
               var7.pos += 7;
               var4 = var5;
            }
         }
      }

      while(var7.hasMoreCharacters()) {
         (new Encoder[]{var8, var12, var11, var10, var13, var9})[var4].encode(var7);
         if (var7.getNewEncoding() >= 0) {
            var4 = var7.getNewEncoding();
            var7.resetEncoderSignal();
         }
      }

      int var6 = var7.getCodewordCount();
      var7.updateSymbolInfo();
      var5 = var7.getSymbolInfo().getDataCapacity();
      if (var6 < var5 && var4 != 0 && var4 != 5 && var4 != 4) {
         var7.writeCodeword('þ');
      }

      StringBuilder var14 = var7.getCodewords();
      if (var14.length() < var5) {
         var14.append('\u0081');
      }

      while(var14.length() < var5) {
         var14.append(randomize253State('\u0081', var14.length() + 1));
      }

      return var7.getCodewords().toString();
   }

   private static int findMinimums(float[] var0, int[] var1, int var2, byte[] var3) {
      Arrays.fill(var3, (byte)0);
      int var4 = 0;

      int var5;
      for(var5 = var2; var4 < 6; var5 = var2) {
         var1[var4] = (int)Math.ceil((double)var0[var4]);
         int var6 = var1[var4];
         var2 = var5;
         if (var5 > var6) {
            Arrays.fill(var3, (byte)0);
            var2 = var6;
         }

         if (var2 == var6) {
            ++var3[var4];
         }

         ++var4;
      }

      return var5;
   }

   private static int getMinimumCount(byte[] var0) {
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < 6; ++var1) {
         var2 += var0[var1];
      }

      return var2;
   }

   static void illegalCharacter(char var0) {
      String var1 = Integer.toHexString(var0);
      StringBuilder var2 = new StringBuilder();
      var2.append("0000".substring(0, 4 - var1.length()));
      var2.append(var1);
      var1 = var2.toString();
      var2 = new StringBuilder("Illegal character: ");
      var2.append(var0);
      var2.append(" (0x");
      var2.append(var1);
      var2.append(')');
      throw new IllegalArgumentException(var2.toString());
   }

   static boolean isDigit(char var0) {
      return var0 >= '0' && var0 <= '9';
   }

   static boolean isExtendedASCII(char var0) {
      return var0 >= 128 && var0 <= 255;
   }

   private static boolean isNativeC40(char var0) {
      return var0 == ' ' || var0 >= '0' && var0 <= '9' || var0 >= 'A' && var0 <= 'Z';
   }

   private static boolean isNativeEDIFACT(char var0) {
      return var0 >= ' ' && var0 <= '^';
   }

   private static boolean isNativeText(char var0) {
      return var0 == ' ' || var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'z';
   }

   private static boolean isNativeX12(char var0) {
      return isX12TermSep(var0) || var0 == ' ' || var0 >= '0' && var0 <= '9' || var0 >= 'A' && var0 <= 'Z';
   }

   private static boolean isSpecialB256(char var0) {
      return false;
   }

   private static boolean isX12TermSep(char var0) {
      return var0 == '\r' || var0 == '*' || var0 == '>';
   }

   static int lookAheadTest(CharSequence var0, int var1, int var2) {
      if (var1 >= var0.length()) {
         return var2;
      } else {
         float[] var5;
         if (var2 == 0) {
            var5 = new float[]{0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.25F};
         } else {
            var5 = new float[]{1.0F, 2.0F, 2.0F, 2.0F, 2.0F, 2.25F};
            var5[var2] = 0.0F;
         }

         var2 = 0;

         while(true) {
            int var4 = var1 + var2;
            if (var4 == var0.length()) {
               byte[] var8 = new byte[6];
               int[] var9 = new int[6];
               var1 = findMinimums(var5, var9, Integer.MAX_VALUE, var8);
               var2 = getMinimumCount(var8);
               if (var9[0] == var1) {
                  return 0;
               }

               if (var2 == 1 && var8[5] > 0) {
                  return 5;
               }

               if (var2 == 1 && var8[4] > 0) {
                  return 4;
               }

               if (var2 == 1 && var8[2] > 0) {
                  return 2;
               }

               if (var2 == 1 && var8[3] > 0) {
                  return 3;
               }

               return 1;
            }

            char var3 = var0.charAt(var4);
            var4 = var2 + 1;
            int var10002;
            if (isDigit(var3)) {
               var5[0] += 0.5F;
            } else if (isExtendedASCII(var3)) {
               var5[0] = (float)Math.ceil((double)var5[0]);
               var5[0] += 2.0F;
            } else {
               var5[0] = (float)Math.ceil((double)var5[0]);
               var10002 = var5[0]++;
            }

            if (isNativeC40(var3)) {
               var5[1] += 0.6666667F;
            } else if (isExtendedASCII(var3)) {
               var5[1] += 2.6666667F;
            } else {
               var10002 = var5[1]++;
            }

            if (isNativeText(var3)) {
               var5[2] += 0.6666667F;
            } else if (isExtendedASCII(var3)) {
               var5[2] += 2.6666667F;
            } else {
               var10002 = var5[2]++;
            }

            if (isNativeX12(var3)) {
               var5[3] += 0.6666667F;
            } else if (isExtendedASCII(var3)) {
               var5[3] += 4.3333335F;
            } else {
               var5[3] += 3.3333333F;
            }

            if (isNativeEDIFACT(var3)) {
               var5[4] += 0.75F;
            } else if (isExtendedASCII(var3)) {
               var5[4] += 4.25F;
            } else {
               var5[4] += 3.25F;
            }

            if (isSpecialB256(var3)) {
               var5[5] += 4.0F;
            } else {
               var10002 = var5[5]++;
            }

            var2 = var4;
            if (var4 >= 4) {
               int[] var7 = new int[6];
               byte[] var6 = new byte[6];
               findMinimums(var5, var7, Integer.MAX_VALUE, var6);
               var2 = getMinimumCount(var6);
               if (var7[0] < var7[5] && var7[0] < var7[1] && var7[0] < var7[2] && var7[0] < var7[3] && var7[0] < var7[4]) {
                  return 0;
               }

               if (var7[5] < var7[0] || var6[1] + var6[2] + var6[3] + var6[4] == 0) {
                  return 5;
               }

               if (var2 == 1 && var6[4] > 0) {
                  return 4;
               }

               if (var2 == 1 && var6[2] > 0) {
                  return 2;
               }

               if (var2 == 1 && var6[3] > 0) {
                  return 3;
               }

               var2 = var4;
               if (var7[1] + 1 < var7[0]) {
                  var2 = var4;
                  if (var7[1] + 1 < var7[5]) {
                     var2 = var4;
                     if (var7[1] + 1 < var7[4]) {
                        var2 = var4;
                        if (var7[1] + 1 < var7[2]) {
                           if (var7[1] < var7[3]) {
                              return 1;
                           }

                           var2 = var4;
                           if (var7[1] == var7[3]) {
                              for(var1 = var1 + var4 + 1; var1 < var0.length(); ++var1) {
                                 var3 = var0.charAt(var1);
                                 if (isX12TermSep(var3)) {
                                    return 3;
                                 }

                                 if (!isNativeX12(var3)) {
                                    break;
                                 }
                              }

                              return 1;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static char randomize253State(char var0, int var1) {
      var0 += var1 * 149 % 253 + 1;
      if (var0 > 254) {
         var0 -= 254;
      }

      return (char)var0;
   }
}
