package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class SilenceTrackImpl implements Track {
   long[] decodingTimes;
   String name;
   List<Sample> samples = new LinkedList();
   Track source;

   public SilenceTrackImpl(Track var1, long var2) {
      this.source = var1;
      StringBuilder var5 = new StringBuilder();
      var5.append(var2);
      var5.append("ms silence");
      this.name = var5.toString();
      if (!"mp4a".equals(var1.getSampleDescriptionBox().getSampleEntry().getType())) {
         var5 = new StringBuilder("Tracks of type ");
         var5.append(var1.getClass().getSimpleName());
         var5.append(" are not supported");
         throw new RuntimeException(var5.toString());
      } else {
         int var4 = CastUtils.l2i(this.getTrackMetaData().getTimescale() * var2 / 1000L / 1024L);
         long[] var6 = new long[var4];
         this.decodingTimes = var6;
         Arrays.fill(var6, this.getTrackMetaData().getTimescale() * var2 / (long)var4 / 1000L);

         while(var4 > 0) {
            this.samples.add(new SampleImpl((ByteBuffer)ByteBuffer.wrap(new byte[]{33, 16, 4, 96, -116, 28}).rewind()));
            --var4;
         }

      }
   }

   public void close() throws IOException {
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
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
      return null;
   }

   public String getHandler() {
      return this.source.getHandler();
   }

   public String getName() {
      return this.name;
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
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
      return this.samples;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return null;
   }

   public long[] getSyncSamples() {
      return null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.source.getTrackMetaData();
   }
}
