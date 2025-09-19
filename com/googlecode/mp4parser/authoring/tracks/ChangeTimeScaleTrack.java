package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class ChangeTimeScaleTrack implements Track {
   private static final Logger LOG = Logger.getLogger(ChangeTimeScaleTrack.class.getName());
   List<CompositionTimeToSample.Entry> ctts;
   long[] decodingTimes;
   Track source;
   long timeScale;

   public ChangeTimeScaleTrack(Track var1, long var2, long[] var4) {
      this.source = var1;
      this.timeScale = var2;
      double var5 = (double)var2 / (double)var1.getTrackMetaData().getTimescale();
      this.ctts = adjustCtts(var1.getCompositionTimeEntries(), var5);
      this.decodingTimes = adjustTts(var1.getSampleDurations(), var5, var4, getTimes(var1, var4, var2));
   }

   static List<CompositionTimeToSample.Entry> adjustCtts(List<CompositionTimeToSample.Entry> var0, double var1) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList(var0.size());
         Iterator var4 = var0.iterator();

         while(var4.hasNext()) {
            CompositionTimeToSample.Entry var5 = (CompositionTimeToSample.Entry)var4.next();
            var3.add(new CompositionTimeToSample.Entry(var5.getCount(), (int)Math.round((double)var5.getOffset() * var1)));
         }

         return var3;
      }
   }

   static long[] adjustTts(long[] var0, double var1, long[] var3, long[] var4) {
      long[] var15 = new long[var0.length];
      long var9 = 0L;

      int var6;
      for(int var5 = 1; var5 <= var0.length; var5 = var6) {
         int var8 = var5 - 1;
         long var13 = Math.round((double)var0[var8] * var1);
         var6 = var5 + 1;
         int var7 = Arrays.binarySearch(var3, (long)var6);
         long var11 = var13;
         if (var7 >= 0) {
            var11 = var13;
            if (var4[var7] != var9) {
               var11 = var4[var7] - (var9 + var13);
               LOG.finest(String.format("Sample %d %d / %d - correct by %d", var5, var9, var4[var7], var11));
               var11 += var13;
            }
         }

         var9 += var11;
         var15[var8] = var11;
      }

      return var15;
   }

   private static long[] getTimes(Track var0, long[] var1, long var2) {
      long[] var11 = new long[var1.length];
      long var7 = 0L;
      int var6 = 0;
      int var4 = 1;

      while(true) {
         long var9 = (long)var4;
         if (var9 > var1[var1.length - 1]) {
            return var11;
         }

         int var5 = var6;
         if (var9 == var1[var6]) {
            var11[var6] = var7 * var2 / var0.getTrackMetaData().getTimescale();
            var5 = var6 + 1;
         }

         var7 += var0.getSampleDurations()[var4 - 1];
         ++var4;
         var6 = var5;
      }
   }

   public void close() throws IOException {
      this.source.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.ctts;
   }

   public long getDuration() {
      long[] var5 = this.decodingTimes;
      int var2 = var5.length;
      long var3 = 0L;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += var5[var1];
      }

      return var3;
   }

   public List<Edit> getEdits() {
      return this.source.getEdits();
   }

   public String getHandler() {
      return this.source.getHandler();
   }

   public String getName() {
      StringBuilder var1 = new StringBuilder("timeScale(");
      var1.append(this.source.getName());
      var1.append(")");
      return var1.toString();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.source.getSampleDependencies();
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.source.getSampleDescriptionBox();
   }

   public long[] getSampleDurations() {
      return this.decodingTimes;
   }

   public Map<GroupEntry, long[]> getSampleGroups() {
      return this.source.getSampleGroups();
   }

   public List<Sample> getSamples() {
      return this.source.getSamples();
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.source.getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      return this.source.getSyncSamples();
   }

   public TrackMetaData getTrackMetaData() {
      TrackMetaData var1 = (TrackMetaData)this.source.getTrackMetaData().clone();
      var1.setTimescale(this.timeScale);
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("ChangeTimeScaleTrack{source=");
      var1.append(this.source);
      var1.append('}');
      return var1.toString();
   }
}
