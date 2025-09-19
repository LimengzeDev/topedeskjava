package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.detector.Detector;
import com.google.zxing.qrcode.detector.FinderPatternInfo;
import java.util.ArrayList;
import java.util.Map;

public final class MultiDetector extends Detector {
   private static final DetectorResult[] EMPTY_DETECTOR_RESULTS = new DetectorResult[0];

   public MultiDetector(BitMatrix var1) {
      super(var1);
   }

   public DetectorResult[] detectMulti(Map<DecodeHintType, ?> var1) throws NotFoundException {
      BitMatrix var5 = this.getImage();
      ResultPointCallback var4;
      if (var1 == null) {
         var4 = null;
      } else {
         var4 = (ResultPointCallback)var1.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
      }

      FinderPatternInfo[] var8 = (new MultiFinderPatternFinder(var5, var4)).findMulti(var1);
      if (var8.length == 0) {
         throw NotFoundException.getNotFoundInstance();
      } else {
         ArrayList var7 = new ArrayList();
         int var3 = var8.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            FinderPatternInfo var9 = var8[var2];

            try {
               var7.add(this.processFinderPatternInfo(var9));
            } catch (ReaderException var6) {
            }
         }

         return var7.isEmpty() ? EMPTY_DETECTOR_RESULTS : (DetectorResult[])var7.toArray(EMPTY_DETECTOR_RESULTS);
      }
   }
}
