package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class WrappingTrack implements Track {
   Track parent;

   public WrappingTrack(Track var1) {
      this.parent = var1;
   }

   public void close() throws IOException {
      this.parent.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.parent.getCompositionTimeEntries();
   }

   public long getDuration() {
      return this.parent.getDuration();
   }

   public List<Edit> getEdits() {
      return this.parent.getEdits();
   }

   public String getHandler() {
      return this.parent.getHandler();
   }

   public String getName() {
      StringBuilder var1 = new StringBuilder(String.valueOf(this.parent.getName()));
      var1.append("'");
      return var1.toString();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.parent.getSampleDependencies();
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.parent.getSampleDescriptionBox();
   }

   public long[] getSampleDurations() {
      return this.parent.getSampleDurations();
   }

   public Map<GroupEntry, long[]> getSampleGroups() {
      return this.parent.getSampleGroups();
   }

   public List<Sample> getSamples() {
      return this.parent.getSamples();
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.parent.getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      return this.parent.getSyncSamples();
   }

   public TrackMetaData getTrackMetaData() {
      return this.parent.getTrackMetaData();
   }
}
