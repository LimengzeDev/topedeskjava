package com.google.zxing.qrcode.encoder;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class Encoder {
   private static final int[] ALPHANUMERIC_TABLE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
   static final String DEFAULT_BYTE_MODE_ENCODING = "ISO-8859-1";

   private Encoder() {
   }

   static void append8BitBytes(String var0, BitArray var1, String var2) throws WriterException {
      byte[] var6;
      try {
         var6 = var0.getBytes(var2);
      } catch (UnsupportedEncodingException var5) {
         throw new WriterException(var5);
      }

      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var1.appendBits(var6[var3], 8);
      }

   }

   static void appendAlphanumericBytes(CharSequence var0, BitArray var1) throws WriterException {
      int var4 = var0.length();
      int var2 = 0;

      while(var2 < var4) {
         int var5 = getAlphanumericCode(var0.charAt(var2));
         if (var5 == -1) {
            throw new WriterException();
         }

         int var3 = var2 + 1;
         if (var3 < var4) {
            var3 = getAlphanumericCode(var0.charAt(var3));
            if (var3 == -1) {
               throw new WriterException();
            }

            var1.appendBits(var5 * 45 + var3, 11);
            var2 += 2;
         } else {
            var1.appendBits(var5, 6);
            var2 = var3;
         }
      }

   }

   static void appendBytes(String var0, Mode var1, BitArray var2, String var3) throws WriterException {
      int var4 = null.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 == 4) {
                  appendKanjiBytes(var0, var2);
               } else {
                  throw new WriterException("Invalid mode: ".concat(String.valueOf(var1)));
               }
            } else {
               append8BitBytes(var0, var2, var3);
            }
         } else {
            appendAlphanumericBytes(var0, var2);
         }
      } else {
         appendNumericBytes(var0, var2);
      }
   }

   private static void appendECI(CharacterSetECI var0, BitArray var1) {
      var1.appendBits(Mode.ECI.getBits(), 4);
      var1.appendBits(var0.getValue(), 8);
   }

   static void appendKanjiBytes(String var0, BitArray var1) throws WriterException {
      byte[] var7;
      try {
         var7 = var0.getBytes("Shift_JIS");
      } catch (UnsupportedEncodingException var6) {
         throw new WriterException(var6);
      }

      if (var7.length % 2 != 0) {
         throw new WriterException("Kanji byte size not even");
      } else {
         int var4 = var7.length;

         for(int var2 = 0; var2 < var4 - 1; var2 += 2) {
            int var3;
            label49: {
               int var5 = (var7[var2] & 255) << 8 | var7[var2 + 1] & 255;
               var3 = 33088;
               if (var5 < 33088 || var5 > 40956) {
                  if (var5 < 57408 || var5 > 60351) {
                     var3 = -1;
                     break label49;
                  }

                  var3 = 49472;
               }

               var3 = var5 - var3;
            }

            if (var3 == -1) {
               throw new WriterException("Invalid byte sequence");
            }

            var1.appendBits((var3 >> 8) * 192 + (var3 & 255), 13);
         }

      }
   }

   static void appendLengthInfo(int var0, Version var1, Mode var2, BitArray var3) throws WriterException {
      int var5 = var2.getCharacterCountBits(var1);
      int var4 = 1 << var5;
      if (var0 < var4) {
         var3.appendBits(var0, var5);
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append(var0);
         var6.append(" is bigger than ");
         var6.append(var4 - 1);
         throw new WriterException(var6.toString());
      }
   }

   static void appendModeInfo(Mode var0, BitArray var1) {
      var1.appendBits(var0.getBits(), 4);
   }

   static void appendNumericBytes(CharSequence var0, BitArray var1) {
      int var4 = var0.length();
      int var2 = 0;

      while(var2 < var4) {
         int var5 = var0.charAt(var2) - 48;
         int var3 = var2 + 2;
         if (var3 < var4) {
            var1.appendBits(var5 * 100 + (var0.charAt(var2 + 1) - 48) * 10 + (var0.charAt(var3) - 48), 10);
            var2 += 3;
         } else {
            ++var2;
            if (var2 < var4) {
               var1.appendBits(var5 * 10 + (var0.charAt(var2) - 48), 7);
               var2 = var3;
            } else {
               var1.appendBits(var5, 4);
            }
         }
      }

   }

   private static int calculateBitsNeeded(Mode var0, BitArray var1, BitArray var2, Version var3) {
      return var1.getSize() + var0.getCharacterCountBits(var3) + var2.getSize();
   }

   private static int calculateMaskPenalty(ByteMatrix var0) {
      return MaskUtil.applyMaskPenaltyRule1(var0) + MaskUtil.applyMaskPenaltyRule2(var0) + MaskUtil.applyMaskPenaltyRule3(var0) + MaskUtil.applyMaskPenaltyRule4(var0);
   }

   private static int chooseMaskPattern(BitArray var0, ErrorCorrectionLevel var1, Version var2, ByteMatrix var3) throws WriterException {
      int var6 = Integer.MAX_VALUE;
      int var5 = -1;

      int var7;
      for(int var4 = 0; var4 < 8; var6 = var7) {
         MatrixUtil.buildMatrix(var0, var1, var2, var4, var3);
         int var8 = calculateMaskPenalty(var3);
         var7 = var6;
         if (var8 < var6) {
            var5 = var4;
            var7 = var8;
         }

         ++var4;
      }

      return var5;
   }

   public static Mode chooseMode(String var0) {
      return chooseMode(var0, (String)null);
   }

   private static Mode chooseMode(String var0, String var1) {
      if ("Shift_JIS".equals(var1) && isOnlyDoubleByteKanji(var0)) {
         return Mode.KANJI;
      } else {
         int var2 = 0;
         boolean var4 = false;

         boolean var3;
         for(var3 = false; var2 < var0.length(); ++var2) {
            char var5 = var0.charAt(var2);
            if (var5 >= '0' && var5 <= '9') {
               var3 = true;
            } else {
               if (getAlphanumericCode(var5) == -1) {
                  return Mode.BYTE;
               }

               var4 = true;
            }
         }

         if (var4) {
            return Mode.ALPHANUMERIC;
         } else if (var3) {
            return Mode.NUMERIC;
         } else {
            return Mode.BYTE;
         }
      }
   }

   private static Version chooseVersion(int var0, ErrorCorrectionLevel var1) throws WriterException {
      for(int var2 = 1; var2 <= 40; ++var2) {
         Version var3 = Version.getVersionForNumber(var2);
         if (willFit(var0, var3, var1)) {
            return var3;
         }
      }

      throw new WriterException("Data too big");
   }

   public static QRCode encode(String var0, ErrorCorrectionLevel var1) throws WriterException {
      return encode(var0, var1, (Map)null);
   }

   public static QRCode encode(String var0, ErrorCorrectionLevel var1, Map<EncodeHintType, ?> var2) throws WriterException {
      boolean var4 = true;
      boolean var3;
      if (var2 != null && var2.containsKey(EncodeHintType.CHARACTER_SET)) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var5;
      if (var3) {
         var5 = var2.get(EncodeHintType.CHARACTER_SET).toString();
      } else {
         var5 = "ISO-8859-1";
      }

      Mode var6 = chooseMode(var0, var5);
      BitArray var7 = new BitArray();
      if (var6 == Mode.BYTE && var3) {
         CharacterSetECI var8 = CharacterSetECI.getCharacterSetECIByName(var5);
         if (var8 != null) {
            appendECI(var8, var7);
         }
      }

      if (var2 != null && var2.containsKey(EncodeHintType.GS1_FORMAT)) {
         var3 = var4;
      } else {
         var3 = false;
      }

      if (var3 && Boolean.valueOf(var2.get(EncodeHintType.GS1_FORMAT).toString())) {
         appendModeInfo(Mode.FNC1_FIRST_POSITION, var7);
      }

      appendModeInfo(var6, var7);
      BitArray var15 = new BitArray();
      appendBytes(var0, var6, var15, var5);
      Version var11;
      if (var2 != null && var2.containsKey(EncodeHintType.QR_VERSION)) {
         var11 = Version.getVersionForNumber(Integer.parseInt(var2.get(EncodeHintType.QR_VERSION).toString()));
         if (!willFit(calculateBitsNeeded(var6, var7, var15, var11), var11, var1)) {
            throw new WriterException("Data too big for requested version");
         }
      } else {
         var11 = recommendVersion(var1, var6, var7, var15);
      }

      BitArray var13 = new BitArray();
      var13.appendBitArray(var7);
      int var12;
      if (var6 == Mode.BYTE) {
         var12 = var15.getSizeInBytes();
      } else {
         var12 = var0.length();
      }

      appendLengthInfo(var12, var11, var6, var13);
      var13.appendBitArray(var15);
      Version.ECBlocks var9 = var11.getECBlocksForLevel(var1);
      var12 = var11.getTotalCodewords() - var9.getTotalECCodewords();
      terminateBits(var12, var13);
      var13 = interleaveWithECBytes(var13, var11.getTotalCodewords(), var12, var9.getNumBlocks());
      QRCode var10 = new QRCode();
      var10.setECLevel(var1);
      var10.setMode(var6);
      var10.setVersion(var11);
      var12 = var11.getDimensionForVersion();
      ByteMatrix var14 = new ByteMatrix(var12, var12);
      var12 = chooseMaskPattern(var13, var1, var11, var14);
      var10.setMaskPattern(var12);
      MatrixUtil.buildMatrix(var13, var1, var11, var12, var14);
      var10.setMatrix(var14);
      return var10;
   }

   static byte[] generateECBytes(byte[] var0, int var1) {
      int var4 = var0.length;
      int[] var5 = new int[var4 + var1];
      byte var3 = 0;

      int var2;
      for(var2 = 0; var2 < var4; ++var2) {
         var5[var2] = var0[var2] & 255;
      }

      (new ReedSolomonEncoder(GenericGF.QR_CODE_FIELD_256)).encode(var5, var1);
      var0 = new byte[var1];

      for(var2 = var3; var2 < var1; ++var2) {
         var0[var2] = (byte)var5[var4 + var2];
      }

      return var0;
   }

   static int getAlphanumericCode(int var0) {
      int[] var1 = ALPHANUMERIC_TABLE;
      return var0 < var1.length ? var1[var0] : -1;
   }

   static void getNumDataBytesAndNumECBytesForBlockID(int var0, int var1, int var2, int var3, int[] var4, int[] var5) throws WriterException {
      if (var3 < var2) {
         int var7 = var0 % var2;
         int var6 = var2 - var7;
         int var8 = var0 / var2;
         int var10 = var1 / var2;
         var1 = var10 + 1;
         int var9 = var8 - var10;
         var8 = var8 + 1 - var1;
         if (var9 == var8) {
            if (var2 == var6 + var7) {
               if (var0 == (var10 + var9) * var6 + (var1 + var8) * var7) {
                  if (var3 < var6) {
                     var4[0] = var10;
                     var5[0] = var9;
                  } else {
                     var4[0] = var1;
                     var5[0] = var8;
                  }
               } else {
                  throw new WriterException("Total bytes mismatch");
               }
            } else {
               throw new WriterException("RS blocks mismatch");
            }
         } else {
            throw new WriterException("EC bytes mismatch");
         }
      } else {
         throw new WriterException("Block ID too large");
      }
   }

   static BitArray interleaveWithECBytes(BitArray var0, int var1, int var2, int var3) throws WriterException {
      if (var0.getSizeInBytes() != var2) {
         throw new WriterException("Number of bits and data bytes does not match");
      } else {
         ArrayList var10 = new ArrayList(var3);
         byte var8 = 0;
         int var7 = 0;
         int var6 = 0;
         int var5 = 0;

         int var4;
         byte[] var12;
         for(var4 = 0; var7 < var3; ++var7) {
            int[] var11 = new int[1];
            int[] var13 = new int[1];
            getNumDataBytesAndNumECBytesForBlockID(var1, var2, var3, var7, var11, var13);
            int var9 = var11[0];
            var12 = new byte[var9];
            var0.toBytes(var6 << 3, var12, 0, var9);
            byte[] var16 = generateECBytes(var12, var13[0]);
            var10.add(new BlockPair(var12, var16));
            var5 = Math.max(var5, var9);
            var4 = Math.max(var4, var16.length);
            var6 += var11[0];
         }

         if (var2 != var6) {
            throw new WriterException("Data bytes does not match offset");
         } else {
            var0 = new BitArray();
            var3 = 0;

            while(true) {
               var2 = var8;
               Iterator var15;
               if (var3 >= var5) {
                  while(var2 < var4) {
                     var15 = var10.iterator();

                     while(var15.hasNext()) {
                        var12 = ((BlockPair)var15.next()).getErrorCorrectionBytes();
                        if (var2 < var12.length) {
                           var0.appendBits(var12[var2], 8);
                        }
                     }

                     ++var2;
                  }

                  if (var1 == var0.getSizeInBytes()) {
                     return var0;
                  }

                  StringBuilder var14 = new StringBuilder("Interleaving error: ");
                  var14.append(var1);
                  var14.append(" and ");
                  var14.append(var0.getSizeInBytes());
                  var14.append(" differ.");
                  throw new WriterException(var14.toString());
               }

               var15 = var10.iterator();

               while(var15.hasNext()) {
                  var12 = ((BlockPair)var15.next()).getDataBytes();
                  if (var3 < var12.length) {
                     var0.appendBits(var12[var3], 8);
                  }
               }

               ++var3;
            }
         }
      }
   }

   private static boolean isOnlyDoubleByteKanji(String var0) {
      byte[] var5;
      try {
         var5 = var0.getBytes("Shift_JIS");
      } catch (UnsupportedEncodingException var4) {
         return false;
      }

      int var2 = var5.length;
      if (var2 % 2 != 0) {
         return false;
      } else {
         for(int var1 = 0; var1 < var2; var1 += 2) {
            int var3 = var5[var1] & 255;
            if ((var3 < 129 || var3 > 159) && (var3 < 224 || var3 > 235)) {
               return false;
            }
         }

         return true;
      }
   }

   private static Version recommendVersion(ErrorCorrectionLevel var0, Mode var1, BitArray var2, BitArray var3) throws WriterException {
      return chooseVersion(calculateBitsNeeded(var1, var2, var3, chooseVersion(calculateBitsNeeded(var1, var2, var3, Version.getVersionForNumber(1)), var0)), var0);
   }

   static void terminateBits(int var0, BitArray var1) throws WriterException {
      int var4 = var0 << 3;
      if (var1.getSize() > var4) {
         StringBuilder var6 = new StringBuilder("data bits cannot fit in the QR Code");
         var6.append(var1.getSize());
         var6.append(" > ");
         var6.append(var4);
         throw new WriterException(var6.toString());
      } else {
         short var3 = 0;

         int var2;
         for(var2 = 0; var2 < 4 && var1.getSize() < var4; ++var2) {
            var1.appendBit(false);
         }

         var2 = var1.getSize() & 7;
         if (var2 > 0) {
            while(var2 < 8) {
               var1.appendBit(false);
               ++var2;
            }
         }

         int var5 = var1.getSizeInBytes();

         for(var2 = var3; var2 < var0 - var5; ++var2) {
            if ((var2 & 1) == 0) {
               var3 = 236;
            } else {
               var3 = 17;
            }

            var1.appendBits(var3, 8);
         }

         if (var1.getSize() != var4) {
            throw new WriterException("Bits size does not equal capacity");
         }
      }
   }

   private static boolean willFit(int var0, Version var1, ErrorCorrectionLevel var2) {
      return var1.getTotalCodewords() - var1.getECBlocksForLevel(var2).getTotalECCodewords() >= (var0 + 7) / 8;
   }
}
