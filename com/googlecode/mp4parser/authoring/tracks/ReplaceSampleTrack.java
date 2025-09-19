package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.List;

public class ReplaceSampleTrack extends AbstractTrack {
   Track origTrack;
   private Sample sampleContent;
   private long sampleNumber;
   private List<Sample> samples;

   public ReplaceSampleTrack(Track var1, long var2, ByteBuffer var4) {
      StringBuilder var5 = new StringBuilder("replace(");
      var5.append(var1.getName());
      var5.append(")");
      super(var5.toString());
      this.origTrack = var1;
      this.sampleNumber = var2;
      this.sampleContent = new SampleImpl(var4);
      this.samples = new ReplaceASingleEntryList(this, (ReplaceASingleEntryList)null);
   }

   public void close() throws IOException {
      this.origTrack.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.origTrack.getCompositionTimeEntries();
   }

   public String getHandler() {
      return this.origTrack.getHandler();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.origTrack.getSampleDependencies();
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.origTrack.getSampleDescriptionBox();
   }

   public long[] getSampleDurations() {
      synchronized(this){}

      long[] var1;
      try {
         var1 = this.origTrack.getSampleDurations();
      } finally {
         ;
      }

      return var1;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.origTrack.getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      synchronized(this){}

      long[] var1;
      try {
         var1 = this.origTrack.getSyncSamples();
      } finally {
         ;
      }

      return var1;
   }

   public TrackMetaData getTrackMetaData() {
      return this.origTrack.getTrackMetaData();
   }

   private class ReplaceASingleEntryList extends AbstractList<Sample> {
      final ReplaceSampleTrack this$0;

      private ReplaceASingleEntryList(ReplaceSampleTrack var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ReplaceASingleEntryList(ReplaceSampleTrack var1, ReplaceASingleEntryList var2) {
         this(var1);
      }

      public Sample get(int var1) {
         return this.this$0.sampleNumber == (long)var1 ? this.this$0.sampleContent : (Sample)this.this$0.origTrack.getSamples().get(var1);
      }

      public int size() {
         return this.this$0.origTrack.getSamples().size();
      }
   }
}
