package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractTrack implements Track {
   List<Edit> edits = new ArrayList();
   String name;
   Map<GroupEntry, long[]> sampleGroups = new HashMap();

   public AbstractTrack(String var1) {
      this.name = var1;
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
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
      return this.edits;
   }

   public String getName() {
      return this.name;
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
   }

   public Map<GroupEntry, long[]> getSampleGroups() {
      return this.sampleGroups;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return null;
   }

   public long[] getSyncSamples() {
      return null;
   }
}
