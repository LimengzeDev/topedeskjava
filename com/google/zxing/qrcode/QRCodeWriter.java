package com.google.zxing.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import com.google.zxing.qrcode.encoder.Encoder;
import com.google.zxing.qrcode.encoder.QRCode;
import java.util.Map;

public final class QRCodeWriter implements Writer {
   private static final int QUIET_ZONE_SIZE = 4;

   private static BitMatrix renderResult(QRCode var0, int var1, int var2, int var3) {
      ByteMatrix var9 = var0.getMatrix();
      if (var9 == null) {
         throw new IllegalStateException();
      } else {
         int var7 = var9.getWidth();
         int var6 = var9.getHeight();
         var3 <<= 1;
         int var4 = var7 + var3;
         int var5 = var3 + var6;
         var3 = Math.max(var1, var4);
         var2 = Math.max(var2, var5);
         int var8 = Math.min(var3 / var4, var2 / var5);
         var5 = (var3 - var7 * var8) / 2;
         var1 = (var2 - var6 * var8) / 2;
         BitMatrix var10 = new BitMatrix(var3, var2);

         for(var2 = 0; var2 < var6; var1 += var8) {
            var3 = var5;

            for(var4 = 0; var4 < var7; var3 += var8) {
               if (var9.get(var4, var2) == 1) {
                  var10.setRegion(var3, var1, var8, var8);
               }

               ++var4;
            }

            ++var2;
         }

         return var10;
      }
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4) throws WriterException {
      return this.encode(var1, var2, var3, var4, (Map)null);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (!var1.isEmpty()) {
         if (var2 == BarcodeFormat.QR_CODE) {
            if (var3 >= 0 && var4 >= 0) {
               ErrorCorrectionLevel var10 = ErrorCorrectionLevel.L;
               byte var7 = 4;
               int var6 = var7;
               ErrorCorrectionLevel var8 = var10;
               if (var5 != null) {
                  if (var5.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                     var10 = ErrorCorrectionLevel.valueOf(var5.get(EncodeHintType.ERROR_CORRECTION).toString());
                  }

                  var6 = var7;
                  var8 = var10;
                  if (var5.containsKey(EncodeHintType.MARGIN)) {
                     var6 = Integer.parseInt(var5.get(EncodeHintType.MARGIN).toString());
                     var8 = var10;
                  }
               }

               return renderResult(Encoder.encode(var1, var8, var5), var3, var4, var6);
            } else {
               StringBuilder var9 = new StringBuilder("Requested dimensions are too small: ");
               var9.append(var3);
               var9.append('x');
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            }
         } else {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(var2)));
         }
      } else {
         throw new IllegalArgumentException("Found empty contents");
      }
   }
}
