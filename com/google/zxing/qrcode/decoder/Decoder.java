package com.google.zxing.qrcode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;

public final class Decoder {
   private final ReedSolomonDecoder rsDecoder;

   public Decoder() {
      this.rsDecoder = new ReedSolomonDecoder(GenericGF.QR_CODE_FIELD_256);
   }

   private void correctErrors(byte[] var1, int var2) throws ChecksumException {
      int var5 = var1.length;
      int[] var6 = new int[var5];
      byte var4 = 0;

      int var3;
      for(var3 = 0; var3 < var5; ++var3) {
         var6[var3] = var1[var3] & 255;
      }

      try {
         this.rsDecoder.decode(var6, var1.length - var2);
      } catch (ReedSolomonException var7) {
         throw ChecksumException.getChecksumInstance();
      }

      for(var3 = var4; var3 < var2; ++var3) {
         var1[var3] = (byte)var6[var3];
      }

   }

   private DecoderResult decode(BitMatrixParser var1, Map<DecodeHintType, ?> var2) throws FormatException, ChecksumException {
      Version var9 = var1.readVersion();
      ErrorCorrectionLevel var8 = var1.readFormatInformation().getErrorCorrectionLevel();
      DataBlock[] var11 = DataBlock.getDataBlocks(var1.readCodewords(), var9, var8);
      int var5 = var11.length;
      int var3 = 0;

      int var4;
      for(var4 = 0; var3 < var5; ++var3) {
         var4 += var11[var3].getNumDataCodewords();
      }

      byte[] var10 = new byte[var4];
      int var6 = var11.length;
      var3 = 0;

      for(var4 = 0; var3 < var6; ++var3) {
         DataBlock var13 = var11[var3];
         byte[] var12 = var13.getCodewords();
         int var7 = var13.getNumDataCodewords();
         this.correctErrors(var12, var7);

         for(var5 = 0; var5 < var7; ++var4) {
            var10[var4] = var12[var5];
            ++var5;
         }
      }

      return DecodedBitStreamParser.decode(var10, var9, var8, var2);
   }

   public DecoderResult decode(BitMatrix var1) throws ChecksumException, FormatException {
      return this.decode((BitMatrix)var1, (Map)null);
   }

   public DecoderResult decode(BitMatrix var1, Map<DecodeHintType, ?> var2) throws FormatException, ChecksumException {
      BitMatrixParser var4 = new BitMatrixParser(var1);
      FormatException var3 = null;

      ChecksumException var8;
      try {
         DecoderResult var9 = this.decode(var4, var2);
         return var9;
      } catch (FormatException var5) {
         var3 = var5;
         var8 = null;
      } catch (ChecksumException var6) {
         var8 = var6;
      }

      try {
         var4.remask();
         var4.setMirror(true);
         var4.readVersion();
         var4.readFormatInformation();
         var4.mirror();
         DecoderResult var11 = this.decode(var4, var2);
         QRCodeDecoderMetaData var10 = new QRCodeDecoderMetaData(true);
         var11.setOther(var10);
         return var11;
      } catch (ChecksumException | FormatException var7) {
         if (var3 != null) {
            throw var3;
         } else {
            throw var8;
         }
      }
   }

   public DecoderResult decode(boolean[][] var1) throws ChecksumException, FormatException {
      return this.decode((boolean[][])var1, (Map)null);
   }

   public DecoderResult decode(boolean[][] var1, Map<DecodeHintType, ?> var2) throws ChecksumException, FormatException {
      return this.decode(BitMatrix.parse(var1), var2);
   }
}
