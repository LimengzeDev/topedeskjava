package com.google.zxing.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.decoder.Decoder;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import com.google.zxing.qrcode.detector.Detector;
import java.util.List;
import java.util.Map;

public class QRCodeReader implements Reader {
   private static final ResultPoint[] NO_POINTS = new ResultPoint[0];
   private final Decoder decoder = new Decoder();

   private static BitMatrix extractPureBits(BitMatrix var0) throws NotFoundException {
      int[] var10 = var0.getTopLeftOnBit();
      int[] var11 = var0.getBottomRightOnBit();
      if (var10 != null && var11 != null) {
         float var1 = moduleSize(var10, var0);
         int var4 = var10[1];
         int var5 = var11[1];
         int var9 = var10[0];
         int var3 = var11[0];
         if (var9 < var3 && var4 < var5) {
            int var7 = var5 - var4;
            int var2 = var3;
            if (var7 != var3 - var9) {
               var2 = var9 + var7;
               if (var2 >= var0.getWidth()) {
                  throw NotFoundException.getNotFoundInstance();
               }
            }

            int var6 = Math.round((float)(var2 - var9 + 1) / var1);
            var7 = Math.round((float)(var7 + 1) / var1);
            if (var6 > 0 && var7 > 0) {
               if (var7 != var6) {
                  throw NotFoundException.getNotFoundInstance();
               } else {
                  int var8 = (int)(var1 / 2.0F);
                  var4 += var8;
                  var3 = var9 + var8;
                  var9 = (int)((float)(var6 - 1) * var1) + var3 - var2;
                  var2 = var3;
                  if (var9 > 0) {
                     if (var9 > var8) {
                        throw NotFoundException.getNotFoundInstance();
                     }

                     var2 = var3 - var9;
                  }

                  var5 = (int)((float)(var7 - 1) * var1) + var4 - var5;
                  var3 = var4;
                  if (var5 > 0) {
                     if (var5 > var8) {
                        throw NotFoundException.getNotFoundInstance();
                     }

                     var3 = var4 - var5;
                  }

                  BitMatrix var12 = new BitMatrix(var6, var7);

                  for(var4 = 0; var4 < var7; ++var4) {
                     var8 = (int)((float)var4 * var1);

                     for(var5 = 0; var5 < var6; ++var5) {
                        if (var0.get((int)((float)var5 * var1) + var2, var8 + var3)) {
                           var12.set(var5, var4);
                        }
                     }
                  }

                  return var12;
               }
            } else {
               throw NotFoundException.getNotFoundInstance();
            }
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private static float moduleSize(int[] var0, BitMatrix var1) throws NotFoundException {
      int var6 = var1.getHeight();
      int var7 = var1.getWidth();
      int var4 = var0[0];
      boolean var8 = true;
      int var2 = var0[1];

      int var3;
      for(int var5 = 0; var4 < var7 && var2 < var6; var5 = var3) {
         boolean var9 = var8;
         var3 = var5;
         if (var8 != var1.get(var4, var2)) {
            var3 = var5 + 1;
            if (var3 == 5) {
               break;
            }

            var9 = var8 ^ true;
         }

         ++var4;
         ++var2;
         var8 = var9;
      }

      if (var4 != var7 && var2 != var6) {
         return (float)(var4 - var0[0]) / 7.0F;
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   public Result decode(BinaryBitmap var1) throws NotFoundException, ChecksumException, FormatException {
      return this.decode(var1, (Map)null);
   }

   public final Result decode(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException, ChecksumException, FormatException {
      DecoderResult var4;
      ResultPoint[] var6;
      if (var2 != null && var2.containsKey(DecodeHintType.PURE_BARCODE)) {
         BitMatrix var5 = extractPureBits(var1.getBlackMatrix());
         var4 = this.decoder.decode(var5, var2);
         var6 = NO_POINTS;
      } else {
         DetectorResult var3 = (new Detector(var1.getBlackMatrix())).detect(var2);
         var4 = this.decoder.decode(var3.getBits(), var2);
         var6 = var3.getPoints();
      }

      if (var4.getOther() instanceof QRCodeDecoderMetaData) {
         ((QRCodeDecoderMetaData)var4.getOther()).applyMirroredCorrection(var6);
      }

      Result var8 = new Result(var4.getText(), var4.getRawBytes(), var6, BarcodeFormat.QR_CODE);
      List var7 = var4.getByteSegments();
      if (var7 != null) {
         var8.putMetadata(ResultMetadataType.BYTE_SEGMENTS, var7);
      }

      String var9 = var4.getECLevel();
      if (var9 != null) {
         var8.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, var9);
      }

      if (var4.hasStructuredAppend()) {
         var8.putMetadata(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, var4.getStructuredAppendSequenceNumber());
         var8.putMetadata(ResultMetadataType.STRUCTURED_APPEND_PARITY, var4.getStructuredAppendParity());
      }

      return var8;
   }

   protected final Decoder getDecoder() {
      return this.decoder;
   }

   public void reset() {
   }
}
