package com.google.zxing.aztec.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Arrays;
import java.util.List;

public final class Decoder {
   private static final String[] DIGIT_TABLE = new String[]{"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
   private static final String[] LOWER_TABLE = new String[]{"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
   private static final String[] MIXED_TABLE = new String[]{"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
   private static final String[] PUNCT_TABLE = new String[]{"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
   private static final String[] UPPER_TABLE = new String[]{"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
   private AztecDetectorResult ddata;

   static byte[] convertBoolArrayToByteArray(boolean[] var0) {
      int var2 = (var0.length + 7) / 8;
      byte[] var3 = new byte[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = readByte(var0, var1 << 3);
      }

      return var3;
   }

   private boolean[] correctBits(boolean[] var1) throws FormatException {
      int var3 = this.ddata.getNbLayers();
      byte var2 = 8;
      GenericGF var11;
      if (var3 <= 2) {
         var2 = 6;
         var11 = GenericGF.AZTEC_DATA_6;
      } else if (this.ddata.getNbLayers() <= 8) {
         var11 = GenericGF.AZTEC_DATA_8;
      } else if (this.ddata.getNbLayers() <= 22) {
         var2 = 10;
         var11 = GenericGF.AZTEC_DATA_10;
      } else {
         var2 = 12;
         var11 = GenericGF.AZTEC_DATA_12;
      }

      int var7 = this.ddata.getNbDatablocks();
      int var5 = var1.length / var2;
      if (var5 < var7) {
         throw FormatException.getFormatInstance();
      } else {
         var3 = var1.length % var2;
         int[] var12 = new int[var5];

         int var4;
         for(var4 = 0; var4 < var5; var3 += var2) {
            var12[var4] = readCode(var1, var3, var2);
            ++var4;
         }

         try {
            ReedSolomonDecoder var14 = new ReedSolomonDecoder(var11);
            var14.decode(var12, var5 - var7);
         } catch (ReedSolomonException var13) {
            throw FormatException.getFormatInstance(var13);
         }

         int var8 = (1 << var2) - 1;
         var5 = 0;

         int var6;
         for(var4 = 0; var5 < var7; var4 = var3) {
            var6 = var12[var5];
            if (var6 == 0 || var6 == var8) {
               throw FormatException.getFormatInstance();
            }

            label80: {
               if (var6 != 1) {
                  var3 = var4;
                  if (var6 != var8 - 1) {
                     break label80;
                  }
               }

               var3 = var4 + 1;
            }

            ++var5;
         }

         var1 = new boolean[var7 * var2 - var4];
         var5 = 0;

         for(var3 = 0; var5 < var7; ++var5) {
            int var9 = var12[var5];
            boolean var10;
            if (var9 != 1 && var9 != var8 - 1) {
               var6 = var2 - 1;
               var4 = var3;

               while(true) {
                  var3 = var4;
                  if (var6 < 0) {
                     break;
                  }

                  if ((1 << var6 & var9) != 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  var1[var4] = var10;
                  --var6;
                  ++var4;
               }
            } else {
               if (var9 > 1) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               Arrays.fill(var1, var3, var3 + var2 - 1, var10);
               var3 += var2 - 1;
            }
         }

         return var1;
      }
   }

   private boolean[] extractBits(BitMatrix var1) {
      boolean var15 = this.ddata.isCompact();
      int var5 = this.ddata.getNbLayers();
      int var2;
      if (var15) {
         var2 = 11;
      } else {
         var2 = 14;
      }

      int var7 = var2 + (var5 << 2);
      int[] var16 = new int[var7];
      boolean[] var17 = new boolean[totalBitsInLayer(var5, var15)];
      int var3;
      int var4;
      int var6;
      if (var15) {
         for(var2 = 0; var2 < var7; var16[var2] = var2++) {
         }
      } else {
         var3 = var7 / 2;
         var4 = (var7 + 1 + (var3 - 1) / 15 * 2) / 2;

         for(var2 = 0; var2 < var3; ++var2) {
            var6 = var2 / 15 + var2;
            var16[var3 - var2 - 1] = var4 - var6 - 1;
            var16[var3 + var2] = var6 + var4 + 1;
         }
      }

      var3 = 0;

      for(var2 = 0; var3 < var5; ++var3) {
         byte var18;
         if (var15) {
            var18 = 9;
         } else {
            var18 = 12;
         }

         int var8 = (var5 - var3 << 2) + var18;
         int var10 = var3 << 1;
         int var9 = var7 - 1 - var10;

         for(var4 = 0; var4 < var8; ++var4) {
            int var11 = var4 << 1;

            for(var6 = 0; var6 < 2; ++var6) {
               int var12 = var10 + var6;
               int var14 = var16[var12];
               int var13 = var10 + var4;
               var17[var2 + var11 + var6] = var1.get(var14, var16[var13]);
               var13 = var16[var13];
               var14 = var9 - var6;
               var17[var8 * 2 + var2 + var11 + var6] = var1.get(var13, var16[var14]);
               var13 = var16[var14];
               var14 = var9 - var4;
               var17[var8 * 4 + var2 + var11 + var6] = var1.get(var13, var16[var14]);
               var17[var8 * 6 + var2 + var11 + var6] = var1.get(var16[var14], var16[var12]);
            }
         }

         var2 += var8 << 3;
      }

      return var17;
   }

   private static String getCharacter(Table var0, int var1) {
      int var2 = null.$SwitchMap$com$google$zxing$aztec$decoder$Decoder$Table[var0.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 == 5) {
                     return DIGIT_TABLE[var1];
                  } else {
                     throw new IllegalStateException("Bad table");
                  }
               } else {
                  return PUNCT_TABLE[var1];
               }
            } else {
               return MIXED_TABLE[var1];
            }
         } else {
            return LOWER_TABLE[var1];
         }
      } else {
         return UPPER_TABLE[var1];
      }
   }

   private static String getEncodedData(boolean[] var0) {
      int var5 = var0.length;
      Table var7 = Decoder.Table.UPPER;
      Table var6 = Decoder.Table.UPPER;
      StringBuilder var9 = new StringBuilder(20);
      int var1 = 0;

      while(var1 < var5) {
         int var3;
         if (var6 == Decoder.Table.BINARY) {
            if (var5 - var1 < 5) {
               break;
            }

            int var2 = readCode(var0, var1, 5);
            int var4 = var1 + 5;
            var3 = var2;
            var1 = var4;
            if (var2 == 0) {
               if (var5 - var4 < 11) {
                  break;
               }

               var3 = readCode(var0, var4, 11) + 31;
               var1 = var4 + 11;
            }

            var4 = 0;
            var2 = var1;

            while(true) {
               var6 = var7;
               var1 = var2;
               if (var4 >= var3) {
                  break;
               }

               if (var5 - var2 < 8) {
                  var1 = var5;
                  var6 = var7;
                  break;
               }

               var9.append((char)readCode(var0, var2, 8));
               var2 += 8;
               ++var4;
            }
         } else {
            byte var11;
            if (var6 == Decoder.Table.DIGIT) {
               var11 = 4;
            } else {
               var11 = 5;
            }

            if (var5 - var1 < var11) {
               break;
            }

            var3 = readCode(var0, var1, var11);
            var1 += var11;
            String var10 = getCharacter(var6, var3);
            if (var10.startsWith("CTRL_")) {
               Table var8 = getTable(var10.charAt(5));
               if (var10.charAt(6) != 'L') {
                  var7 = var6;
                  var6 = var8;
                  continue;
               }

               var6 = var8;
            } else {
               var9.append(var10);
               var6 = var7;
            }
         }

         var7 = var6;
         var6 = var6;
      }

      return var9.toString();
   }

   private static Table getTable(char var0) {
      if (var0 != 'B') {
         if (var0 != 'D') {
            if (var0 != 'P') {
               if (var0 != 'L') {
                  return var0 != 'M' ? Decoder.Table.UPPER : Decoder.Table.MIXED;
               } else {
                  return Decoder.Table.LOWER;
               }
            } else {
               return Decoder.Table.PUNCT;
            }
         } else {
            return Decoder.Table.DIGIT;
         }
      } else {
         return Decoder.Table.BINARY;
      }
   }

   public static String highLevelDecode(boolean[] var0) {
      return getEncodedData(var0);
   }

   private static byte readByte(boolean[] var0, int var1) {
      int var2 = var0.length - var1;
      if (var2 >= 8) {
         var1 = readCode(var0, var1, 8);
      } else {
         var1 = readCode(var0, var1, var2) << 8 - var2;
      }

      return (byte)var1;
   }

   private static int readCode(boolean[] var0, int var1, int var2) {
      int var3 = 0;

      for(int var4 = var1; var4 < var1 + var2; ++var4) {
         int var5 = var3 << 1;
         var3 = var5;
         if (var0[var4]) {
            var3 = var5 | 1;
         }
      }

      return var3;
   }

   private static int totalBitsInLayer(int var0, boolean var1) {
      byte var2;
      if (var1) {
         var2 = 88;
      } else {
         var2 = 112;
      }

      return (var2 + (var0 << 4)) * var0;
   }

   public DecoderResult decode(AztecDetectorResult var1) throws FormatException {
      this.ddata = var1;
      boolean[] var3 = this.correctBits(this.extractBits(var1.getBits()));
      DecoderResult var2 = new DecoderResult(convertBoolArrayToByteArray(var3), getEncodedData(var3), (List)null, (String)null);
      var2.setNumBits(var3.length);
      return var2;
   }

   private static enum Table {
      private static final Table[] $VALUES;
      BINARY,
      DIGIT,
      LOWER,
      MIXED,
      PUNCT,
      UPPER;

      static {
         Table var1 = new Table("UPPER", 0);
         UPPER = var1;
         Table var2 = new Table("LOWER", 1);
         LOWER = var2;
         Table var3 = new Table("MIXED", 2);
         MIXED = var3;
         Table var5 = new Table("DIGIT", 3);
         DIGIT = var5;
         Table var0 = new Table("PUNCT", 4);
         PUNCT = var0;
         Table var4 = new Table("BINARY", 5);
         BINARY = var4;
         $VALUES = new Table[]{var1, var2, var3, var5, var0, var4};
      }
   }
}
