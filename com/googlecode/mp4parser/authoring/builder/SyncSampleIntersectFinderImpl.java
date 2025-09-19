package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Math;
import com.googlecode.mp4parser.util.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

public class SyncSampleIntersectFinderImpl implements Fragmenter {
   private static Logger LOG = Logger.getLogger(SyncSampleIntersectFinderImpl.class.getName());
   private final int minFragmentDurationSeconds;
   private Movie movie;
   private Track referenceTrack;

   public SyncSampleIntersectFinderImpl(Movie var1, Track var2, int var3) {
      this.movie = var1;
      this.referenceTrack = var2;
      this.minFragmentDurationSeconds = var3;
   }

   private static long calculateTracktimesScalingFactor(Movie var0, Track var1) {
      Iterator var5 = var0.getTracks().iterator();
      long var2 = 1L;

      while(var5.hasNext()) {
         Track var4 = (Track)var5.next();
         if (var4.getHandler().equals(var1.getHandler()) && var4.getTrackMetaData().getTimescale() != var1.getTrackMetaData().getTimescale()) {
            var2 = Math.lcm(var2, var4.getTrackMetaData().getTimescale());
         }
      }

      return var2;
   }

   static String getFormat(Track var0) {
      SampleDescriptionBox var1 = var0.getSampleDescriptionBox();
      OriginalFormatBox var2 = (OriginalFormatBox)Path.getPath((AbstractContainerBox)var1, "enc./sinf/frma");
      return var2 != null ? var2.getDataFormat() : var1.getSampleEntry().getType();
   }

   public static List<long[]> getSyncSamplesTimestamps(Movie var0, Track var1) {
      LinkedList var3 = new LinkedList();
      Iterator var4 = var0.getTracks().iterator();

      while(var4.hasNext()) {
         Track var5 = (Track)var4.next();
         if (var5.getHandler().equals(var1.getHandler())) {
            long[] var2 = var5.getSyncSamples();
            if (var2 != null && var2.length > 0) {
               var3.add(getTimes(var5, var0));
            }
         }
      }

      return var3;
   }

   private static long[] getTimes(Track var0, Movie var1) {
      long[] var12 = var0.getSyncSamples();
      long[] var11 = new long[var12.length];
      long var7 = calculateTracktimesScalingFactor(var1, var0);
      long var5 = 0L;
      int var3 = 0;
      int var2 = 1;

      while(true) {
         long var9 = (long)var2;
         if (var9 > var12[var12.length - 1]) {
            return var11;
         }

         int var4 = var3;
         if (var9 == var12[var3]) {
            var11[var3] = var5 * var7;
            var4 = var3 + 1;
         }

         var5 += var0.getSampleDurations()[var2 - 1];
         ++var2;
         var3 = var4;
      }
   }

   public long[] getCommonIndices(long[] var1, long[] var2, long var3, long[]... var5) {
      LinkedList var20 = new LinkedList();
      LinkedList var21 = new LinkedList();
      byte var10 = 0;

      int var6;
      int var7;
      for(var6 = 0; var6 < var2.length; ++var6) {
         int var11 = var5.length;
         var7 = 0;

         boolean var8;
         for(var8 = true; var7 < var11; ++var7) {
            boolean var9;
            if (Arrays.binarySearch(var5[var7], var2[var6]) >= 0) {
               var9 = true;
            } else {
               var9 = false;
            }

            var8 &= var9;
         }

         if (var8) {
            var20.add(var1[var6]);
            var21.add(var2[var6]);
         }
      }

      Iterator var30;
      if ((double)var20.size() < (double)var1.length * 0.25) {
         StringBuilder var27 = new StringBuilder("");
         var27.append(String.format("%5d - Common:  [", var20.size()));
         String var28 = var27.toString();

         for(var30 = var20.iterator(); var30.hasNext(); var28 = var27.toString()) {
            var3 = (Long)var30.next();
            var27 = new StringBuilder(String.valueOf(var28));
            var27.append(String.format("%10d,", var3));
         }

         var27 = new StringBuilder(String.valueOf(var28));
         var27.append("]");
         var28 = var27.toString();
         LOG.warning(var28);
         var27 = new StringBuilder("");
         var27.append(String.format("%5d - In    :  [", var1.length));
         var28 = var27.toString();
         var7 = var1.length;

         for(var6 = 0; var6 < var7; ++var6) {
            var3 = var1[var6];
            var27 = new StringBuilder(String.valueOf(var28));
            var27.append(String.format("%10d,", var3));
            var28 = var27.toString();
         }

         StringBuilder var24 = new StringBuilder(String.valueOf(var28));
         var24.append("]");
         String var26 = var24.toString();
         LOG.warning(var26);
         LOG.warning("There are less than 25% of common sync samples in the given track.");
         throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
      } else {
         if ((double)var20.size() < (double)var1.length * 0.5) {
            LOG.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
         } else if (var20.size() < var1.length) {
            Logger var23 = LOG;
            StringBuilder var29 = new StringBuilder("Common SyncSample positions vs. this tracks SyncSample positions: ");
            var29.append(var20.size());
            var29.append(" vs. ");
            var29.append(var1.length);
            var23.finest(var29.toString());
         }

         LinkedList var22 = new LinkedList();
         if (this.minFragmentDurationSeconds > 0) {
            Iterator var25 = var20.iterator();
            var30 = var21.iterator();

            long var12;
            for(long var14 = -1L; var25.hasNext() && var30.hasNext(); var14 = var12) {
               long var18 = (Long)var25.next();
               long var16 = (Long)var30.next();
               if (var14 != -1L) {
                  var12 = var14;
                  if ((var16 - var14) / var3 < (long)this.minFragmentDurationSeconds) {
                     continue;
                  }
               }

               var22.add(var18);
               var12 = var16;
            }
         } else {
            var22 = var20;
         }

         var7 = var22.size();
         var2 = new long[var7];

         for(var6 = var10; var6 < var7; ++var6) {
            var2[var6] = (Long)var22.get(var6);
         }

         return var2;
      }
   }

   public long[] sampleNumbers(Track var1) {
      if ("vide".equals(var1.getHandler())) {
         if (var1.getSyncSamples() != null && var1.getSyncSamples().length > 0) {
            List var19 = getSyncSamplesTimestamps(this.movie, var1);
            return this.getCommonIndices(var1.getSyncSamples(), getTimes(var1, this.movie), var1.getTrackMetaData().getTimescale(), (long[][])var19.toArray(new long[var19.size()][]));
         } else {
            throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
         }
      } else {
         double var2;
         int var4;
         int var5;
         Iterator var10;
         Track var11;
         long[] var15;
         long[] var17;
         if ("soun".equals(var1.getHandler())) {
            if (this.referenceTrack == null) {
               var10 = this.movie.getTracks().iterator();

               while(var10.hasNext()) {
                  var11 = (Track)var10.next();
                  if (var11.getSyncSamples() != null && "vide".equals(var11.getHandler()) && var11.getSyncSamples().length > 0) {
                     this.referenceTrack = var11;
                  }
               }
            }

            Track var16 = this.referenceTrack;
            if (var16 == null) {
               throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
            } else {
               var15 = this.sampleNumbers(var16);
               var5 = this.referenceTrack.getSamples().size();
               var4 = var15.length;
               var17 = new long[var4];
               long var6 = 192000L;
               Iterator var14 = this.movie.getTracks().iterator();

               long var8;
               label72:
               while(var14.hasNext()) {
                  Track var12 = (Track)var14.next();
                  if (getFormat(var1).equals(getFormat(var12))) {
                     AudioSampleEntry var13 = (AudioSampleEntry)var12.getSampleDescriptionBox().getSampleEntry();
                     if (var13.getSampleRate() < 192000L) {
                        var6 = var13.getSampleRate();
                        var2 = (double)((long)var12.getSamples().size()) / (double)var5;
                        var8 = var12.getSampleDurations()[0];
                        var5 = 0;

                        while(true) {
                           if (var5 >= var4) {
                              break label72;
                           }

                           var17[var5] = (long)java.lang.Math.ceil((double)(var15[var5] - 1L) * var2 * (double)var8);
                           ++var5;
                        }
                     }
                  }
               }

               var5 = 0;
               AudioSampleEntry var18 = (AudioSampleEntry)var1.getSampleDescriptionBox().getSampleEntry();
               var8 = var1.getSampleDurations()[0];
               var2 = (double)var18.getSampleRate() / (double)var6;
               if (var2 != java.lang.Math.rint(var2)) {
                  throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
               } else {
                  while(var5 < var4) {
                     var17[var5] = (long)((double)var17[var5] * var2 / (double)var8 + 1.0);
                     ++var5;
                  }

                  return var17;
               }
            }
         } else {
            var10 = this.movie.getTracks().iterator();

            do {
               if (!var10.hasNext()) {
                  throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
               }

               var11 = (Track)var10.next();
            } while(var11.getSyncSamples() == null || var11.getSyncSamples().length <= 0);

            var15 = this.sampleNumbers(var11);
            var4 = var11.getSamples().size();
            var5 = var15.length;
            var17 = new long[var5];
            var2 = (double)((long)var1.getSamples().size()) / (double)var4;

            for(var4 = 0; var4 < var5; ++var4) {
               var17[var4] = (long)java.lang.Math.ceil((double)(var15[var4] - 1L) * var2) + 1L;
            }

            return var17;
         }
      }
   }
}
