package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Mp4Arrays;
import java.util.Arrays;

public class BetterFragmenter implements Fragmenter {
   private double targetDuration;

   public BetterFragmenter(double var1) {
      this.targetDuration = var1;
   }

   public long[] sampleNumbers(Track var1) {
      long var11 = var1.getTrackMetaData().getTimescale();
      double var2 = this.targetDuration;
      double var6 = (double)var11;
      long var15 = (long)(var2 * var6);
      long[] var23 = new long[0];
      long[] var26 = var1.getSyncSamples();
      long[] var24 = var1.getSampleDurations();
      int var8;
      long var13;
      long[] var27;
      if (var26 != null) {
         int var10 = var26.length;
         long[] var25 = new long[var10];
         long var17 = var1.getDuration();
         var13 = 0L;
         var11 = 0L;

         int var9;
         for(var8 = 0; var8 < var24.length; ++var8) {
            var9 = Arrays.binarySearch(var26, (long)var8 + 1L);
            if (var9 >= 0) {
               var25[var9] = var11;
            }

            var11 += var24[var8];
         }

         var8 = 0;
         var11 = var13;
         var27 = var23;

         while(true) {
            var9 = var10 - 1;
            if (var8 >= var9) {
               var23 = var27;
               if (var17 - var25[var9] > var15 / 2L) {
                  var23 = Mp4Arrays.copyOfAndAppend(var27, var26[var9]);
               }
               break;
            }

            long var19 = var25[var8];
            var9 = var8 + 1;
            long var21 = var25[var9];
            var23 = var27;
            var13 = var11;
            if (var11 <= var21) {
               var23 = var27;
               var13 = var11;
               if (Math.abs(var19 - var11) < Math.abs(var21 - var11)) {
                  var23 = Mp4Arrays.copyOfAndAppend(var27, var26[var8]);
                  var13 = var25[var8] + var15;
               }
            }

            var8 = var9;
            var27 = var23;
            var11 = var13;
         }
      } else {
         var27 = new long[]{1L};
         var2 = 0.0;

         for(var8 = 1; var8 < var24.length; var27 = var23) {
            double var4 = var2 + (double)var24[var8] / var6;
            var23 = var27;
            var2 = var4;
            if (var4 >= this.targetDuration) {
               var23 = var27;
               if (var8 > 0) {
                  var23 = Mp4Arrays.copyOfAndAppend(var27, (long)(var8 + 1));
               }

               var2 = 0.0;
            }

            ++var8;
         }

         if (var2 < this.targetDuration && var27.length > 1) {
            var13 = (long)(var24.length + 1);
            var11 = var27[var27.length - 2];
            var27[var27.length - 1] = var27[var27.length - 2] + (var13 - var11) / 2L;
         }

         var23 = var27;
      }

      return var23;
   }
}
