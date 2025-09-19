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
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DivideTimeScaleTrack implements Track {
   Track source;
   private int timeScaleDivisor;

   public DivideTimeScaleTrack(Track var1, int var2) {
      this.source = var1;
      this.timeScaleDivisor = var2;
   }

   List<CompositionTimeToSample.Entry> adjustCtts() {
      List var2 = this.source.getCompositionTimeEntries();
      if (var2 == null) {
         return null;
      } else {
         ArrayList var1 = new ArrayList(var2.size());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            CompositionTimeToSample.Entry var4 = (CompositionTimeToSample.Entry)var3.next();
            var1.add(new CompositionTimeToSample.Entry(var4.getCount(), var4.getOffset() / this.timeScaleDivisor));
         }

         return var1;
      }
   }

   public void close() throws IOException {
      this.source.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.adjustCtts();
   }

   public long getDuration() {
      long[] var5 = this.getSampleDurations();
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
      StringBuilder var1 = new StringBuilder("timscale(");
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
      long[] var2 = new long[this.source.getSampleDurations().length];

      for(int var1 = 0; var1 < this.source.getSampleDurations().length; ++var1) {
         var2[var1] = this.source.getSampleDurations()[var1] / (long)this.timeScaleDivisor;
      }

      return var2;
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
      var1.setTimescale(this.source.getTrackMetaData().getTimescale() / (long)this.timeScaleDivisor);
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("MultiplyTimeScaleTrack{source=");
      var1.append(this.source);
      var1.append('}');
      return var1.toString();
   }
}
