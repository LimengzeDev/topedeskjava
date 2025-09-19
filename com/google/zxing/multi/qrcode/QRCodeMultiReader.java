package com.google.zxing.multi.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.multi.MultipleBarcodeReader;
import com.google.zxing.multi.qrcode.detector.MultiDetector;
import com.google.zxing.qrcode.QRCodeReader;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class QRCodeMultiReader extends QRCodeReader implements MultipleBarcodeReader {
   private static final Result[] EMPTY_RESULT_ARRAY = new Result[0];
   private static final ResultPoint[] NO_POINTS = new ResultPoint[0];

   static List<Result> processStructuredAppend(List<Result> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var4 = new ArrayList();
      Iterator var3 = var0.iterator();

      Result var2;
      while(var3.hasNext()) {
         var2 = (Result)var3.next();
         if (var2.getResultMetadata().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
            var4.add(var2);
         } else {
            var1.add(var2);
         }
      }

      if (var4.isEmpty()) {
         return var0;
      } else {
         Collections.sort(var4, new SAComparator());
         StringBuilder var8 = new StringBuilder();
         ByteArrayOutputStream var9 = new ByteArrayOutputStream();
         ByteArrayOutputStream var7 = new ByteArrayOutputStream();
         Iterator var10 = var4.iterator();

         while(true) {
            byte[] var5;
            Iterable var11;
            do {
               if (!var10.hasNext()) {
                  var2 = new Result(var8.toString(), var9.toByteArray(), NO_POINTS, BarcodeFormat.QR_CODE);
                  if (var7.size() > 0) {
                     var2.putMetadata(ResultMetadataType.BYTE_SEGMENTS, Collections.singletonList(var7.toByteArray()));
                  }

                  var1.add(var2);
                  return var1;
               }

               Result var6 = (Result)var10.next();
               var8.append(var6.getText());
               var5 = var6.getRawBytes();
               var9.write(var5, 0, var5.length);
               var11 = (Iterable)var6.getResultMetadata().get(ResultMetadataType.BYTE_SEGMENTS);
            } while(var11 == null);

            Iterator var12 = var11.iterator();

            while(var12.hasNext()) {
               var5 = (byte[])var12.next();
               var7.write(var5, 0, var5.length);
            }
         }
      }
   }

   public Result[] decodeMultiple(BinaryBitmap var1) throws NotFoundException {
      return this.decodeMultiple(var1, (Map)null);
   }

   public Result[] decodeMultiple(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException {
      ArrayList var5 = new ArrayList();
      DetectorResult[] var16 = (new MultiDetector(var1.getBlackMatrix())).detectMulti(var2);
      int var4 = var16.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         DetectorResult var7 = var16[var3];

         DecoderResult var6;
         ResultPoint[] var8;
         boolean var10001;
         try {
            var6 = this.getDecoder().decode(var7.getBits(), var2);
            var8 = var7.getPoints();
            if (var6.getOther() instanceof QRCodeDecoderMetaData) {
               ((QRCodeDecoderMetaData)var6.getOther()).applyMirroredCorrection(var8);
            }
         } catch (ReaderException var15) {
            var10001 = false;
            continue;
         }

         Result var17;
         List var18;
         try {
            var17 = new Result(var6.getText(), var6.getRawBytes(), var8, BarcodeFormat.QR_CODE);
            var18 = var6.getByteSegments();
         } catch (ReaderException var14) {
            var10001 = false;
            continue;
         }

         if (var18 != null) {
            try {
               var17.putMetadata(ResultMetadataType.BYTE_SEGMENTS, var18);
            } catch (ReaderException var13) {
               var10001 = false;
               continue;
            }
         }

         String var19;
         try {
            var19 = var6.getECLevel();
         } catch (ReaderException var12) {
            var10001 = false;
            continue;
         }

         if (var19 != null) {
            try {
               var17.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, var19);
            } catch (ReaderException var11) {
               var10001 = false;
               continue;
            }
         }

         try {
            if (var6.hasStructuredAppend()) {
               var17.putMetadata(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, var6.getStructuredAppendSequenceNumber());
               var17.putMetadata(ResultMetadataType.STRUCTURED_APPEND_PARITY, var6.getStructuredAppendParity());
            }
         } catch (ReaderException var10) {
            var10001 = false;
            continue;
         }

         try {
            var5.add(var17);
         } catch (ReaderException var9) {
            var10001 = false;
         }
      }

      return var5.isEmpty() ? EMPTY_RESULT_ARRAY : (Result[])processStructuredAppend(var5).toArray(EMPTY_RESULT_ARRAY);
   }

   private static final class SAComparator implements Serializable, Comparator<Result> {
      private SAComparator() {
      }

      // $FF: synthetic method
      SAComparator(Object var1) {
         this();
      }

      public int compare(Result var1, Result var2) {
         return Integer.compare((Integer)var1.getResultMetadata().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE), (Integer)var2.getResultMetadata().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE));
      }
   }
}
