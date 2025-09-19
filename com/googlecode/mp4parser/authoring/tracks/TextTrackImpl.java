package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.TextSampleEntry;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TextTrackImpl extends AbstractTrack {
   SampleDescriptionBox sampleDescriptionBox = new SampleDescriptionBox();
   List<Sample> samples;
   List<Line> subs = new LinkedList();
   TrackMetaData trackMetaData = new TrackMetaData();

   public TextTrackImpl() {
      super("subtitles");
      TextSampleEntry var2 = new TextSampleEntry("tx3g");
      var2.setDataReferenceIndex(1);
      var2.setStyleRecord(new TextSampleEntry.StyleRecord());
      var2.setBoxRecord(new TextSampleEntry.BoxRecord());
      this.sampleDescriptionBox.addBox(var2);
      FontTableBox var1 = new FontTableBox();
      var1.setEntries(Collections.singletonList(new FontTableBox.FontRecord(1, "Serif")));
      var2.addBox(var1);
      this.trackMetaData.setCreationTime(new Date());
      this.trackMetaData.setModificationTime(new Date());
      this.trackMetaData.setTimescale(1000L);
   }

   public void close() throws IOException {
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
   }

   public String getHandler() {
      return "sbtl";
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public long[] getSampleDurations() {
      ArrayList var4 = new ArrayList();
      Iterator var5 = this.subs.iterator();

      int var1;
      Line var6;
      for(long var2 = 0L; var5.hasNext(); var2 = var6.to) {
         var6 = (Line)var5.next();
         var2 = var6.from - var2;
         long var9;
         var1 = (var9 = var2 - 0L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
         if (var1 > 0) {
            var4.add(var2);
         } else if (var1 < 0) {
            throw new Error("Subtitle display times may not intersect");
         }

         var4.add(var6.to - var6.from);
      }

      long[] var8 = new long[var4.size()];
      var1 = 0;

      for(Iterator var7 = var4.iterator(); var7.hasNext(); ++var1) {
         var8[var1] = (Long)var7.next();
      }

      return var8;
   }

   public List<Sample> getSamples() {
      // $FF: Couldn't be decompiled
   }

   public List<Line> getSubs() {
      return this.subs;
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

   public static class Line {
      long from;
      String text;
      long to;

      public Line(long var1, long var3, String var5) {
         this.from = var1;
         this.to = var3;
         this.text = var5;
      }

      public long getFrom() {
         return this.from;
      }

      public String getText() {
         return this.text;
      }

      public long getTo() {
         return this.to;
      }
   }
}
