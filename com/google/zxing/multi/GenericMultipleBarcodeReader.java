package com.google.zxing.multi;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class GenericMultipleBarcodeReader implements MultipleBarcodeReader {
   static final Result[] EMPTY_RESULT_ARRAY = new Result[0];
   private static final int MAX_DEPTH = 4;
   private static final int MIN_DIMENSION_TO_RECUR = 100;
   private final Reader delegate;

   public GenericMultipleBarcodeReader(Reader var1) {
      this.delegate = var1;
   }

   private void doDecodeMultiple(BinaryBitmap var1, Map<DecodeHintType, ?> var2, List<Result> var3, int var4, int var5, int var6) {
      if (var6 <= 4) {
         Result var22;
         try {
            var22 = this.delegate.decode(var1, var2);
         } catch (ReaderException var23) {
            return;
         }

         Iterator var21 = var3.iterator();

         boolean var17;
         while(true) {
            if (!var21.hasNext()) {
               var17 = false;
               break;
            }

            if (((Result)var21.next()).getText().equals(var22.getText())) {
               var17 = true;
               break;
            }
         }

         if (!var17) {
            var3.add(translateResultPoints(var22, var4, var5));
         }

         ResultPoint[] var26 = var22.getResultPoints();
         if (var26 != null && var26.length != 0) {
            int var18 = var1.getWidth();
            int var19 = var1.getHeight();
            float var10 = (float)var18;
            float var9 = (float)var19;
            int var20 = var26.length;
            float var8 = 0.0F;
            float var11 = 0.0F;

            float var15;
            int var24;
            for(var24 = 0; var24 < var20; var11 = var15) {
               ResultPoint var25 = var26[var24];
               float var14 = var10;
               float var16 = var8;
               float var13 = var9;
               var15 = var11;
               if (var25 != null) {
                  var13 = var25.getX();
                  float var12 = var25.getY();
                  float var7 = var10;
                  if (var13 < var10) {
                     var7 = var13;
                  }

                  var10 = var9;
                  if (var12 < var9) {
                     var10 = var12;
                  }

                  var9 = var8;
                  if (var13 > var8) {
                     var9 = var13;
                  }

                  var14 = var7;
                  var16 = var9;
                  var13 = var10;
                  var15 = var11;
                  if (var12 > var11) {
                     var15 = var12;
                     var13 = var10;
                     var16 = var9;
                     var14 = var7;
                  }
               }

               ++var24;
               var10 = var14;
               var8 = var16;
               var9 = var13;
            }

            if (var10 > 100.0F) {
               this.doDecodeMultiple(var1.crop(0, 0, (int)var10, var19), var2, var3, var4, var5, var6 + 1);
            }

            if (var9 > 100.0F) {
               this.doDecodeMultiple(var1.crop(0, 0, var18, (int)var9), var2, var3, var4, var5, var6 + 1);
            }

            if (var8 < (float)(var18 - 100)) {
               var24 = (int)var8;
               this.doDecodeMultiple(var1.crop(var24, 0, var18 - var24, var19), var2, var3, var4 + var24, var5, var6 + 1);
            }

            if (var11 < (float)(var19 - 100)) {
               var24 = (int)var11;
               this.doDecodeMultiple(var1.crop(0, var24, var18, var19 - var24), var2, var3, var4, var5 + var24, var6 + 1);
            }
         }

      }
   }

   private static Result translateResultPoints(Result var0, int var1, int var2) {
      ResultPoint[] var4 = var0.getResultPoints();
      if (var4 == null) {
         return var0;
      } else {
         ResultPoint[] var5 = new ResultPoint[var4.length];

         for(int var3 = 0; var3 < var4.length; ++var3) {
            ResultPoint var6 = var4[var3];
            if (var6 != null) {
               var5[var3] = new ResultPoint(var6.getX() + (float)var1, var6.getY() + (float)var2);
            }
         }

         Result var7 = new Result(var0.getText(), var0.getRawBytes(), var0.getNumBits(), var5, var0.getBarcodeFormat(), var0.getTimestamp());
         var7.putAllMetadata(var0.getResultMetadata());
         return var7;
      }
   }

   public Result[] decodeMultiple(BinaryBitmap var1) throws NotFoundException {
      return this.decodeMultiple(var1, (Map)null);
   }

   public Result[] decodeMultiple(BinaryBitmap var1, Map<DecodeHintType, ?> var2) throws NotFoundException {
      ArrayList var3 = new ArrayList();
      this.doDecodeMultiple(var1, var2, var3, 0, 0, 0);
      if (!var3.isEmpty()) {
         return (Result[])var3.toArray(EMPTY_RESULT_ARRAY);
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }
}
