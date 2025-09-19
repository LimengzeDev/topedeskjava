package com.google.zxing;

import com.google.zxing.aztec.AztecReader;
import com.google.zxing.datamatrix.DataMatrixReader;
import com.google.zxing.maxicode.MaxiCodeReader;
import com.google.zxing.oned.MultiFormatOneDReader;
import com.google.zxing.pdf417.PDF417Reader;
import com.google.zxing.qrcode.QRCodeReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class MultiFormatReader implements Reader {
   private static final Reader[] EMPTY_READER_ARRAY = new Reader[0];
   private Map<DecodeHintType, ?> hints;
   private Reader[] readers;

   private Result decodeInternal(BinaryBitmap var1) throws NotFoundException {
      Reader[] var4 = this.readers;
      if (var4 != null) {
         int var3 = var4.length;
         int var2 = 0;

         while(var2 < var3) {
            Reader var5 = var4[var2];

            try {
               Result var7 = var5.decode(var1, this.hints);
               return var7;
            } catch (ReaderException var6) {
               ++var2;
            }
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   public Result decode(BinaryBitmap var1) throws NotFoundException {
      this.setHints((Map)null);
      return this.decodeInternal(var1);
   }

   public Result decode(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException {
      this.setHints(var2);
      return this.decodeInternal(var1);
   }

   public Result decodeWithState(BinaryBitmap var1) throws NotFoundException {
      if (this.readers == null) {
         this.setHints((Map)null);
      }

      return this.decodeInternal(var1);
   }

   public void reset() {
      Reader[] var3 = this.readers;
      if (var3 != null) {
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].reset();
         }
      }

   }

   public void setHints(Map<DecodeHintType, ?> var1) {
      this.hints = var1;
      boolean var4 = true;
      boolean var2;
      if (var1 != null && var1.containsKey(DecodeHintType.TRY_HARDER)) {
         var2 = true;
      } else {
         var2 = false;
      }

      Collection var5;
      if (var1 == null) {
         var5 = null;
      } else {
         var5 = (Collection)var1.get(DecodeHintType.POSSIBLE_FORMATS);
      }

      ArrayList var6 = new ArrayList();
      if (var5 != null) {
         boolean var3 = var4;
         if (!var5.contains(BarcodeFormat.UPC_A)) {
            var3 = var4;
            if (!var5.contains(BarcodeFormat.UPC_E)) {
               var3 = var4;
               if (!var5.contains(BarcodeFormat.EAN_13)) {
                  var3 = var4;
                  if (!var5.contains(BarcodeFormat.EAN_8)) {
                     var3 = var4;
                     if (!var5.contains(BarcodeFormat.CODABAR)) {
                        var3 = var4;
                        if (!var5.contains(BarcodeFormat.CODE_39)) {
                           var3 = var4;
                           if (!var5.contains(BarcodeFormat.CODE_93)) {
                              var3 = var4;
                              if (!var5.contains(BarcodeFormat.CODE_128)) {
                                 var3 = var4;
                                 if (!var5.contains(BarcodeFormat.ITF)) {
                                    var3 = var4;
                                    if (!var5.contains(BarcodeFormat.RSS_14)) {
                                       if (var5.contains(BarcodeFormat.RSS_EXPANDED)) {
                                          var3 = var4;
                                       } else {
                                          var3 = false;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var3 && !var2) {
            var6.add(new MultiFormatOneDReader(var1));
         }

         if (var5.contains(BarcodeFormat.QR_CODE)) {
            var6.add(new QRCodeReader());
         }

         if (var5.contains(BarcodeFormat.DATA_MATRIX)) {
            var6.add(new DataMatrixReader());
         }

         if (var5.contains(BarcodeFormat.AZTEC)) {
            var6.add(new AztecReader());
         }

         if (var5.contains(BarcodeFormat.PDF_417)) {
            var6.add(new PDF417Reader());
         }

         if (var5.contains(BarcodeFormat.MAXICODE)) {
            var6.add(new MaxiCodeReader());
         }

         if (var3 && var2) {
            var6.add(new MultiFormatOneDReader(var1));
         }
      }

      if (var6.isEmpty()) {
         if (!var2) {
            var6.add(new MultiFormatOneDReader(var1));
         }

         var6.add(new QRCodeReader());
         var6.add(new DataMatrixReader());
         var6.add(new AztecReader());
         var6.add(new PDF417Reader());
         var6.add(new MaxiCodeReader());
         if (var2) {
            var6.add(new MultiFormatOneDReader(var1));
         }
      }

      this.readers = (Reader[])var6.toArray(EMPTY_READER_ARRAY);
   }
}
