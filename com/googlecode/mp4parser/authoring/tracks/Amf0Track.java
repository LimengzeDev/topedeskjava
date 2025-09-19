package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.adobe.ActionMessageFormat0SampleEntryBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class Amf0Track extends AbstractTrack {
   SortedMap<Long, byte[]> rawSamples = new TreeMap<Long, byte[]>(this) {
      final Amf0Track this$0;

      {
         this.this$0 = var1;
      }
   };
   private TrackMetaData trackMetaData = new TrackMetaData();

   public Amf0Track(Map<Long, byte[]> var1) {
      super("amf0");
      this.rawSamples = new TreeMap(var1);
      this.trackMetaData.setCreationTime(new Date());
      this.trackMetaData.setModificationTime(new Date());
      this.trackMetaData.setTimescale(1000L);
      this.trackMetaData.setLanguage("eng");
   }

   public void close() throws IOException {
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
   }

   public String getHandler() {
      return "data";
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      SampleDescriptionBox var2 = new SampleDescriptionBox();
      ActionMessageFormat0SampleEntryBox var1 = new ActionMessageFormat0SampleEntryBox();
      var1.setDataReferenceIndex(1);
      var2.addBox(var1);
      return var2;
   }

   public long[] getSampleDurations() {
      LinkedList var3 = new LinkedList(this.rawSamples.keySet());
      Collections.sort(var3);
      long[] var2 = new long[var3.size()];

      for(int var1 = 0; var1 < var3.size(); ++var1) {
         var2[var1] = (Long)var3.get(var1) - 0L;
      }

      return var2;
   }

   public List<Sample> getSamples() {
      LinkedList var2 = new LinkedList();
      Iterator var1 = this.rawSamples.values().iterator();

      while(var1.hasNext()) {
         var2.add(new SampleImpl(ByteBuffer.wrap((byte[])var1.next())));
      }

      return var2;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return null;
   }

   public long[] getSyncSamples() {
      return null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }
}
