package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Mp4Arrays;
import java.util.Arrays;

public class DefaultFragmenterImpl implements Fragmenter {
   private double fragmentLength = 2.0;

   public DefaultFragmenterImpl(double var1) {
      this.fragmentLength = var1;
   }

   public long[] sampleNumbers(Track var1) {
      long[] var9 = new long[]{1L};
      long[] var11 = var1.getSampleDurations();
      long[] var10 = var1.getSyncSamples();
      long var7 = var1.getTrackMetaData().getTimescale();
      int var6 = 0;
      double var2 = 0.0;

      long[] var12;
      for(var12 = var9; var6 < var11.length; var12 = var9) {
         double var4 = var2 + (double)var11[var6] / (double)var7;
         var9 = var12;
         var2 = var4;
         if (var4 >= this.fragmentLength) {
            label35: {
               if (var10 != null) {
                  var9 = var12;
                  var2 = var4;
                  if (Arrays.binarySearch(var10, (long)(var6 + 1)) < 0) {
                     break label35;
                  }
               }

               var9 = var12;
               if (var6 > 0) {
                  var9 = Mp4Arrays.copyOfAndAppend(var12, (long)(var6 + 1));
               }

               var2 = 0.0;
            }
         }

         ++var6;
      }

      var9 = var12;
      if (var2 < this.fragmentLength) {
         var9 = var12;
         if (var12.length > 1) {
            var9 = new long[var12.length - 1];
            System.arraycopy(var12, 0, var9, 0, var12.length - 1);
         }
      }

      return var9;
   }
}
