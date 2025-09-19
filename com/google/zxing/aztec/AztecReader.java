package com.google.zxing.aztec;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.aztec.decoder.Decoder;
import com.google.zxing.aztec.detector.Detector;
import com.google.zxing.common.DecoderResult;
import java.util.List;
import java.util.Map;

public final class AztecReader implements Reader {
   public Result decode(BinaryBitmap var1) throws NotFoundException, FormatException {
      return this.decode(var1, (Map)null);
   }

   public Result decode(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException, FormatException {
      Detector var9 = new Detector(var1.getBlackMatrix());
      int var3 = 0;
      DecoderResult var7 = null;

      ResultPoint[] var16;
      NotFoundException var22;
      FormatException var23;
      label73: {
         DecoderResult var25;
         label72: {
            FormatException var5;
            label71: {
               label70: {
                  AztecDetectorResult var6;
                  try {
                     var6 = var9.detect(false);
                     var16 = var6.getPoints();
                  } catch (NotFoundException var14) {
                     var22 = var14;
                     var16 = null;
                     break label70;
                  } catch (FormatException var15) {
                     var5 = var15;
                     var16 = null;
                     break label71;
                  }

                  try {
                     Decoder var24 = new Decoder();
                     var25 = var24.decode(var6);
                     break label72;
                  } catch (NotFoundException var12) {
                     var22 = var12;
                  } catch (FormatException var13) {
                     var5 = var13;
                     break label71;
                  }
               }

               var23 = null;
               break label73;
            }

            var23 = var5;
            var22 = null;
            break label73;
         }

         var23 = null;
         var7 = var25;
         var22 = null;
      }

      DecoderResult var8 = var7;
      if (var7 == null) {
         label78: {
            Object var17;
            try {
               AztecDetectorResult var26 = var9.detect(true);
               var16 = var26.getPoints();
               Decoder var27 = new Decoder();
               var8 = var27.decode(var26);
               break label78;
            } catch (NotFoundException var10) {
               var17 = var10;
            } catch (FormatException var11) {
               var17 = var11;
            }

            if (var22 == null) {
               if (var23 != null) {
                  throw var23;
               }

               throw var17;
            }

            throw var22;
         }
      }

      if (var2 != null) {
         ResultPointCallback var18 = (ResultPointCallback)var2.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
         if (var18 != null) {
            for(int var4 = var16.length; var3 < var4; ++var3) {
               var18.foundPossibleResultPoint(var16[var3]);
            }
         }
      }

      Result var21 = new Result(var8.getText(), var8.getRawBytes(), var8.getNumBits(), var16, BarcodeFormat.AZTEC, System.currentTimeMillis());
      List var19 = var8.getByteSegments();
      if (var19 != null) {
         var21.putMetadata(ResultMetadataType.BYTE_SEGMENTS, var19);
      }

      String var20 = var8.getECLevel();
      if (var20 != null) {
         var21.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, var20);
      }

      return var21;
   }

   public void reset() {
   }
}
