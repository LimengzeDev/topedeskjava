package com.google.zxing.datamatrix.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

public final class Decoder {
   private final ReedSolomonDecoder rsDecoder;

   public Decoder() {
      this.rsDecoder = new ReedSolomonDecoder(GenericGF.DATA_MATRIX_FIELD_256);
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

   public DecoderResult decode(BitMatrix var1) throws FormatException, ChecksumException {
      BitMatrixParser var9 = new BitMatrixParser(var1);
      Version var6 = var9.getVersion();
      DataBlock[] var8 = DataBlock.getDataBlocks(var9.readCodewords(), var6);
      int var4 = var8.length;
      int var3 = 0;

      int var2;
      for(var2 = 0; var3 < var4; ++var3) {
         var2 += var8[var3].getNumDataCodewords();
      }

      byte[] var10 = new byte[var2];
      var4 = var8.length;

      for(var2 = 0; var2 < var4; ++var2) {
         DataBlock var7 = var8[var2];
         byte[] var11 = var7.getCodewords();
         int var5 = var7.getNumDataCodewords();
         this.correctErrors(var11, var5);

         for(var3 = 0; var3 < var5; ++var3) {
            var10[var3 * var4 + var2] = var11[var3];
         }
      }

      return DecodedBitStreamParser.decode(var10);
   }

   public DecoderResult decode(boolean[][] var1) throws FormatException, ChecksumException {
      return this.decode(BitMatrix.parse(var1));
   }
}
