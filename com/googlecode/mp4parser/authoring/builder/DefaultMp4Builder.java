package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.ChunkOffsetBox;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.coremedia.iso.boxes.DataInformationBox;
import com.coremedia.iso.boxes.DataReferenceBox;
import com.coremedia.iso.boxes.EditBox;
import com.coremedia.iso.boxes.EditListBox;
import com.coremedia.iso.boxes.FileTypeBox;
import com.coremedia.iso.boxes.HandlerBox;
import com.coremedia.iso.boxes.HintMediaHeaderBox;
import com.coremedia.iso.boxes.MediaBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MediaInformationBox;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.NullMediaHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SubtitleMediaHeaderBox;
import com.coremedia.iso.boxes.SyncSampleBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack;
import com.googlecode.mp4parser.boxes.dece.SampleEncryptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DefaultMp4Builder implements Mp4Builder {
   static final boolean $assertionsDisabled = false;
   private static Logger LOG = Logger.getLogger(DefaultMp4Builder.class);
   Map<Track, StaticChunkOffsetBox> chunkOffsetBoxes = new HashMap();
   private Fragmenter fragmenter;
   Set<SampleAuxiliaryInformationOffsetsBox> sampleAuxiliaryInformationOffsetsBoxes = new HashSet();
   HashMap<Track, List<Sample>> track2Sample = new HashMap();
   HashMap<Track, long[]> track2SampleSizes = new HashMap();

   public static long gcd(long var0, long var2) {
      return var2 == 0L ? var0 : gcd(var2, var0 % var2);
   }

   private static long sum(int[] var0) {
      int var2 = var0.length;
      long var3 = 0L;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += (long)var0[var1];
      }

      return var3;
   }

   private static long sum(long[] var0) {
      int var2 = var0.length;
      long var3 = 0L;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += var0[var1];
      }

      return var3;
   }

   public Container build(Movie var1) {
      if (this.fragmenter == null) {
         this.fragmenter = new BetterFragmenter(2.0);
      }

      Logger var7 = LOG;
      StringBuilder var8 = new StringBuilder("Creating movie ");
      var8.append(var1);
      var7.logDebug(var8.toString());
      Iterator var16 = var1.getTracks().iterator();

      while(true) {
         boolean var6 = var16.hasNext();
         int var2 = 0;
         if (!var6) {
            BasicContainer var22 = new BasicContainer();
            var22.addBox(this.createFileTypeBox(var1));
            HashMap var17 = new HashMap();
            Iterator var20 = var1.getTracks().iterator();

            while(var20.hasNext()) {
               Track var24 = (Track)var20.next();
               var17.put(var24, this.getChunkSizes(var24));
            }

            MovieBox var21 = this.createMovieBox(var1, var17);
            var22.addBox(var21);
            var20 = Path.getPaths((Box)var21, "trak/mdia/minf/stbl/stsz").iterator();

            long var4;
            for(var4 = 0L; var20.hasNext(); var4 += sum(((SampleSizeBox)var20.next()).getSampleSizes())) {
            }

            LOG.logDebug("About to create mdat");
            InterleaveChunkMdat var13 = new InterleaveChunkMdat(this, var1, var17, var4, (InterleaveChunkMdat)null);
            var22.addBox(var13);
            LOG.logDebug("mdat crated");
            var4 = var13.getDataOffset();
            var16 = this.chunkOffsetBoxes.values().iterator();

            long[] var14;
            while(var16.hasNext()) {
               var14 = ((StaticChunkOffsetBox)var16.next()).getChunkOffsets();

               for(var2 = 0; var2 < var14.length; ++var2) {
                  var14[var2] += var4;
               }
            }

            Iterator var25 = this.sampleAuxiliaryInformationOffsetsBoxes.iterator();

            while(var25.hasNext()) {
               SampleAuxiliaryInformationOffsetsBox var19 = (SampleAuxiliaryInformationOffsetsBox)var25.next();
               var4 = var19.getSize() + 44L;
               Object var15 = var19;

               while(true) {
                  Container var23 = ((Box)var15).getParent();
                  Container var11 = (Container)var23;

                  Box var12;
                  for(Iterator var26 = var23.getBoxes().iterator(); var26.hasNext(); var4 += var12.getSize()) {
                     var12 = (Box)var26.next();
                     if (var12 == var15) {
                        break;
                     }
                  }

                  if (!(var23 instanceof Box)) {
                     var14 = var19.getOffsets();

                     for(var2 = 0; var2 < var14.length; ++var2) {
                        var14[var2] += var4;
                     }

                     var19.setOffsets(var14);
                     break;
                  }

                  var15 = var23;
               }
            }

            return var22;
         }

         Track var9 = (Track)var16.next();
         List var10 = var9.getSamples();
         this.putSamples(var9, var10);
         int var3 = var10.size();

         long[] var18;
         for(var18 = new long[var3]; var2 < var3; ++var2) {
            var18[var2] = ((Sample)var10.get(var2)).getSize();
         }

         this.track2SampleSizes.put(var9, var18);
      }
   }

   protected void createCencBoxes(CencEncryptedTrack var1, SampleTableBox var2, int[] var3) {
      SampleAuxiliaryInformationSizesBox var11 = new SampleAuxiliaryInformationSizesBox();
      var11.setAuxInfoType("cenc");
      var11.setFlags(1);
      List var10 = var1.getSampleEncryptionEntries();
      int var4;
      int var5;
      if (var1.hasSubSampleEncryption()) {
         var5 = var10.size();
         short[] var9 = new short[var5];

         for(var4 = 0; var4 < var5; ++var4) {
            var9[var4] = (short)((CencSampleAuxiliaryDataFormat)var10.get(var4)).getSize();
         }

         var11.setSampleInfoSizes(var9);
      } else {
         var11.setDefaultSampleInfoSize(8);
         var11.setSampleCount(var1.getSamples().size());
      }

      SampleAuxiliaryInformationOffsetsBox var12 = new SampleAuxiliaryInformationOffsetsBox();
      SampleEncryptionBox var14 = new SampleEncryptionBox();
      var14.setSubSampleEncryption(var1.hasSubSampleEncryption());
      var14.setEntries(var10);
      long var7 = (long)var14.getOffsetToFirstIV();
      long[] var13 = new long[var3.length];
      var4 = 0;

      for(var5 = 0; var4 < var3.length; ++var4) {
         var13[var4] = var7;

         for(int var6 = 0; var6 < var3[var4]; ++var5) {
            var7 += (long)((CencSampleAuxiliaryDataFormat)var10.get(var5)).getSize();
            ++var6;
         }
      }

      var12.setOffsets(var13);
      var2.addBox(var11);
      var2.addBox(var12);
      var2.addBox(var14);
      this.sampleAuxiliaryInformationOffsetsBoxes.add(var12);
   }

   protected void createCtts(Track var1, SampleTableBox var2) {
      List var4 = var1.getCompositionTimeEntries();
      if (var4 != null && !var4.isEmpty()) {
         CompositionTimeToSample var3 = new CompositionTimeToSample();
         var3.setEntries(var4);
         var2.addBox(var3);
      }

   }

   protected Box createEdts(Track var1, Movie var2) {
      if (var1.getEdits() != null && var1.getEdits().size() > 0) {
         EditListBox var3 = new EditListBox();
         var3.setVersion(0);
         ArrayList var4 = new ArrayList();
         Iterator var6 = var1.getEdits().iterator();

         while(var6.hasNext()) {
            Edit var5 = (Edit)var6.next();
            var4.add(new EditListBox.Entry(var3, Math.round(var5.getSegmentDuration() * (double)var2.getTimescale()), var5.getMediaTime() * var1.getTrackMetaData().getTimescale() / var5.getTimeScale(), var5.getMediaRate()));
         }

         var3.setEntries(var4);
         EditBox var7 = new EditBox();
         var7.addBox(var3);
         return var7;
      } else {
         return null;
      }
   }

   protected FileTypeBox createFileTypeBox(Movie var1) {
      LinkedList var2 = new LinkedList();
      var2.add("mp42");
      var2.add("iso6");
      var2.add("avc1");
      var2.add("isom");
      return new FileTypeBox("iso6", 1L, var2);
   }

   protected MovieBox createMovieBox(Movie var1, Map<Track, int[]> var2) {
      MovieBox var11 = new MovieBox();
      MovieHeaderBox var12 = new MovieHeaderBox();
      var12.setCreationTime(new Date());
      var12.setModificationTime(new Date());
      var12.setMatrix(var1.getMatrix());
      long var9 = this.getTimescale(var1);
      Iterator var13 = var1.getTracks().iterator();
      long var7 = 0L;

      long var5;
      Track var14;
      while(var13.hasNext()) {
         var14 = (Track)var13.next();
         if (var14.getEdits() != null && !var14.getEdits().isEmpty()) {
            double var3 = 0.0;

            for(Iterator var17 = var14.getEdits().iterator(); var17.hasNext(); var3 += (double)((long)((Edit)var17.next()).getSegmentDuration())) {
            }

            var5 = (long)(var3 * (double)var9);
         } else {
            var5 = var14.getDuration() * var9 / var14.getTrackMetaData().getTimescale();
         }

         if (var5 > var7) {
            var7 = var5;
         }
      }

      var12.setDuration(var7);
      var12.setTimescale(var9);
      var13 = var1.getTracks().iterator();
      var5 = 0L;

      while(var13.hasNext()) {
         var14 = (Track)var13.next();
         if (var5 < var14.getTrackMetaData().getTrackId()) {
            var5 = var14.getTrackMetaData().getTrackId();
         }
      }

      var12.setNextTrackId(var5 + 1L);
      var11.addBox(var12);
      Iterator var16 = var1.getTracks().iterator();

      while(var16.hasNext()) {
         var11.addBox(this.createTrackBox((Track)var16.next(), var1, var2));
      }

      Box var15 = this.createUdta(var1);
      if (var15 != null) {
         var11.addBox(var15);
      }

      return var11;
   }

   protected void createSdtp(Track var1, SampleTableBox var2) {
      if (var1.getSampleDependencies() != null && !var1.getSampleDependencies().isEmpty()) {
         SampleDependencyTypeBox var3 = new SampleDependencyTypeBox();
         var3.setEntries(var1.getSampleDependencies());
         var2.addBox(var3);
      }

   }

   protected Box createStbl(Track var1, Movie var2, Map<Track, int[]> var3) {
      SampleTableBox var8 = new SampleTableBox();
      this.createStsd(var1, var8);
      this.createStts(var1, var8);
      this.createCtts(var1, var8);
      this.createStss(var1, var8);
      this.createSdtp(var1, var8);
      this.createStsc(var1, var3, var8);
      this.createStsz(var1, var8);
      this.createStco(var1, var2, var3, var8);
      HashMap var11 = new HashMap();

      Map.Entry var12;
      Object var13;
      for(Iterator var10 = var1.getSampleGroups().entrySet().iterator(); var10.hasNext(); ((List)var13).add((GroupEntry)var12.getKey())) {
         var12 = (Map.Entry)var10.next();
         String var9 = ((GroupEntry)var12.getKey()).getType();
         List var7 = (List)var11.get(var9);
         var13 = var7;
         if (var7 == null) {
            var13 = new ArrayList();
            var11.put(var9, var13);
         }
      }

      Iterator var19 = var11.entrySet().iterator();

      while(var19.hasNext()) {
         Map.Entry var20 = (Map.Entry)var19.next();
         SampleGroupDescriptionBox var18 = new SampleGroupDescriptionBox();
         String var14 = (String)var20.getKey();
         var18.setGroupingType(var14);
         var18.setGroupEntries((List)var20.getValue());
         SampleToGroupBox var21 = new SampleToGroupBox();
         var21.setGroupingType(var14);
         SampleToGroupBox.Entry var16 = null;

         for(int var4 = 0; var4 < var1.getSamples().size(); ++var4) {
            int var5 = 0;

            int var6;
            for(var6 = 0; var5 < ((List)var20.getValue()).size(); ++var5) {
               GroupEntry var22 = (GroupEntry)((List)var20.getValue()).get(var5);
               if (Arrays.binarySearch((long[])var1.getSampleGroups().get(var22), (long)var4) >= 0) {
                  var6 = var5 + 1;
               }
            }

            if (var16 != null && var16.getGroupDescriptionIndex() == var6) {
               var16.setSampleCount(var16.getSampleCount() + 1L);
            } else {
               var16 = new SampleToGroupBox.Entry(1L, var6);
               var21.getEntries().add(var16);
            }
         }

         var8.addBox(var18);
         var8.addBox(var21);
      }

      if (var1 instanceof CencEncryptedTrack) {
         this.createCencBoxes((CencEncryptedTrack)var1, var8, (int[])var3.get(var1));
      }

      this.createSubs(var1, var8);
      Logger var17 = LOG;
      StringBuilder var15 = new StringBuilder("done with stbl for track_");
      var15.append(var1.getTrackMetaData().getTrackId());
      var17.logDebug(var15.toString());
      return var8;
   }

   protected void createStco(Track var1, Movie var2, Map<Track, int[]> var3, SampleTableBox var4) {
      if (this.chunkOffsetBoxes.get(var1) == null) {
         Logger var23 = LOG;
         StringBuilder var16 = new StringBuilder("Calculating chunk offsets for track_");
         var16.append(var1.getTrackMetaData().getTrackId());
         var23.logDebug(var16.toString());
         ArrayList var24 = new ArrayList(var3.keySet());
         Collections.sort(var24, new Comparator<Track>(this) {
            final DefaultMp4Builder this$0;

            {
               this.this$0 = var1;
            }

            public int compare(Track var1, Track var2) {
               return CastUtils.l2i(var1.getTrackMetaData().getTrackId() - var2.getTrackMetaData().getTrackId());
            }
         });
         HashMap var21 = new HashMap();
         HashMap var19 = new HashMap();
         HashMap var20 = new HashMap();
         Iterator var25 = var24.iterator();

         Track var17;
         while(var25.hasNext()) {
            var17 = (Track)var25.next();
            var21.put(var17, 0);
            var19.put(var17, 0);
            var20.put(var17, 0.0);
            this.chunkOffsetBoxes.put(var17, new StaticChunkOffsetBox());
         }

         long var12 = 0L;

         while(true) {
            Track var26 = null;

            for(Iterator var22 = var24.iterator(); var22.hasNext(); var26 = var17) {
               Track var18 = (Track)var22.next();
               if (var26 != null) {
                  var17 = var26;
                  if (!((Double)var20.get(var18) < (Double)var20.get(var26))) {
                     continue;
                  }
               }

               var17 = var26;
               if ((Integer)var21.get(var18) < ((int[])var3.get(var18)).length) {
                  var17 = var18;
               }
            }

            if (var26 == null) {
               break;
            }

            ChunkOffsetBox var27 = (ChunkOffsetBox)this.chunkOffsetBoxes.get(var26);
            var27.setChunkOffsets(Mp4Arrays.copyOfAndAppend(var27.getChunkOffsets(), var12));
            int var8 = (Integer)var21.get(var26);
            int var10 = ((int[])var3.get(var26))[var8];
            int var9 = (Integer)var19.get(var26);
            double var5 = (Double)var20.get(var26);
            long[] var28 = var26.getSampleDurations();
            int var7 = var9;

            while(true) {
               int var11 = var9 + var10;
               if (var7 >= var11) {
                  var21.put(var26, var8 + 1);
                  var19.put(var26, var11);
                  var20.put(var26, var5);
                  break;
               }

               long var14 = ((long[])this.track2SampleSizes.get(var26))[var7];
               var5 += (double)var28[var7] / (double)var26.getTrackMetaData().getTimescale();
               ++var7;
               var12 += var14;
            }
         }
      }

      var4.addBox((Box)this.chunkOffsetBoxes.get(var1));
   }

   protected void createStsc(Track var1, Map<Track, int[]> var2, SampleTableBox var3) {
      int[] var9 = (int[])var2.get(var1);
      SampleToChunkBox var10 = new SampleToChunkBox();
      var10.setEntries(new LinkedList());
      long var5 = -2147483648L;

      long var7;
      for(int var4 = 0; var4 < var9.length; var5 = var7) {
         var7 = var5;
         if (var5 != (long)var9[var4]) {
            var10.getEntries().add(new SampleToChunkBox.Entry((long)(var4 + 1), (long)var9[var4], 1L));
            var7 = (long)var9[var4];
         }

         ++var4;
      }

      var3.addBox(var10);
   }

   protected void createStsd(Track var1, SampleTableBox var2) {
      var2.addBox(var1.getSampleDescriptionBox());
   }

   protected void createStss(Track var1, SampleTableBox var2) {
      long[] var4 = var1.getSyncSamples();
      if (var4 != null && var4.length > 0) {
         SyncSampleBox var3 = new SyncSampleBox();
         var3.setSampleNumber(var4);
         var2.addBox(var3);
      }

   }

   protected void createStsz(Track var1, SampleTableBox var2) {
      SampleSizeBox var3 = new SampleSizeBox();
      var3.setSampleSizes((long[])this.track2SampleSizes.get(var1));
      var2.addBox(var3);
   }

   protected void createStts(Track var1, SampleTableBox var2) {
      ArrayList var7 = new ArrayList();
      long[] var8 = var1.getSampleDurations();
      int var4 = var8.length;
      TimeToSampleBox.Entry var9 = null;

      for(int var3 = 0; var3 < var4; ++var3) {
         long var5 = var8[var3];
         if (var9 != null && var9.getDelta() == var5) {
            var9.setCount(var9.getCount() + 1L);
         } else {
            var9 = new TimeToSampleBox.Entry(1L, var5);
            var7.add(var9);
         }
      }

      TimeToSampleBox var10 = new TimeToSampleBox();
      var10.setEntries(var7);
      var2.addBox(var10);
   }

   protected void createSubs(Track var1, SampleTableBox var2) {
      if (var1.getSubsampleInformationBox() != null) {
         var2.addBox(var1.getSubsampleInformationBox());
      }

   }

   protected TrackBox createTrackBox(Track var1, Movie var2, Map<Track, int[]> var3) {
      TrackBox var6 = new TrackBox();
      TrackHeaderBox var7 = new TrackHeaderBox();
      var7.setEnabled(true);
      var7.setInMovie(true);
      var7.setMatrix(var1.getTrackMetaData().getMatrix());
      var7.setAlternateGroup(var1.getTrackMetaData().getGroup());
      var7.setCreationTime(var1.getTrackMetaData().getCreationTime());
      if (var1.getEdits() != null && !var1.getEdits().isEmpty()) {
         long var4 = 0L;

         for(Iterator var8 = var1.getEdits().iterator(); var8.hasNext(); var4 += (long)((Edit)var8.next()).getSegmentDuration()) {
         }

         var7.setDuration(var4 * var1.getTrackMetaData().getTimescale());
      } else {
         var7.setDuration(var1.getDuration() * this.getTimescale(var2) / var1.getTrackMetaData().getTimescale());
      }

      var7.setHeight(var1.getTrackMetaData().getHeight());
      var7.setWidth(var1.getTrackMetaData().getWidth());
      var7.setLayer(var1.getTrackMetaData().getLayer());
      var7.setModificationTime(new Date());
      var7.setTrackId(var1.getTrackMetaData().getTrackId());
      var7.setVolume(var1.getTrackMetaData().getVolume());
      var6.addBox(var7);
      var6.addBox(this.createEdts(var1, var2));
      MediaBox var14 = new MediaBox();
      var6.addBox(var14);
      MediaHeaderBox var15 = new MediaHeaderBox();
      var15.setCreationTime(var1.getTrackMetaData().getCreationTime());
      var15.setDuration(var1.getDuration());
      var15.setTimescale(var1.getTrackMetaData().getTimescale());
      var15.setLanguage(var1.getTrackMetaData().getLanguage());
      var14.addBox(var15);
      HandlerBox var16 = new HandlerBox();
      var14.addBox(var16);
      var16.setHandlerType(var1.getHandler());
      MediaInformationBox var17 = new MediaInformationBox();
      if (var1.getHandler().equals("vide")) {
         var17.addBox(new VideoMediaHeaderBox());
      } else if (var1.getHandler().equals("soun")) {
         var17.addBox(new SoundMediaHeaderBox());
      } else if (var1.getHandler().equals("text")) {
         var17.addBox(new NullMediaHeaderBox());
      } else if (var1.getHandler().equals("subt")) {
         var17.addBox(new SubtitleMediaHeaderBox());
      } else if (var1.getHandler().equals("hint")) {
         var17.addBox(new HintMediaHeaderBox());
      } else if (var1.getHandler().equals("sbtl")) {
         var17.addBox(new NullMediaHeaderBox());
      }

      DataInformationBox var10 = new DataInformationBox();
      DataReferenceBox var11 = new DataReferenceBox();
      var10.addBox(var11);
      DataEntryUrlBox var9 = new DataEntryUrlBox();
      var9.setFlags(1);
      var11.addBox(var9);
      var17.addBox(var10);
      var17.addBox(this.createStbl(var1, var2, var3));
      var14.addBox(var17);
      Logger var12 = LOG;
      StringBuilder var13 = new StringBuilder("done with trak for track_");
      var13.append(var1.getTrackMetaData().getTrackId());
      var12.logDebug(var13.toString());
      return var6;
   }

   protected Box createUdta(Movie var1) {
      return null;
   }

   int[] getChunkSizes(Track var1) {
      long[] var9 = this.fragmenter.sampleNumbers(var1);
      int[] var10 = new int[var9.length];

      int var3;
      for(int var2 = 0; var2 < var9.length; var2 = var3) {
         long var7 = var9[var2];
         int var4 = var9.length;
         var3 = var2 + 1;
         long var5;
         if (var4 == var3) {
            var5 = (long)var1.getSamples().size();
         } else {
            var5 = var9[var3] - 1L;
         }

         var10[var2] = CastUtils.l2i(var5 - (var7 - 1L));
      }

      return var10;
   }

   public long getTimescale(Movie var1) {
      long var2 = ((Track)var1.getTracks().iterator().next()).getTrackMetaData().getTimescale();

      for(Iterator var4 = var1.getTracks().iterator(); var4.hasNext(); var2 = com.googlecode.mp4parser.util.Math.lcm(var2, ((Track)var4.next()).getTrackMetaData().getTimescale())) {
      }

      return var2;
   }

   protected List<Sample> putSamples(Track var1, List<Sample> var2) {
      return (List)this.track2Sample.put(var1, var2);
   }

   public void setFragmenter(Fragmenter var1) {
      this.fragmenter = var1;
   }

   private class InterleaveChunkMdat implements Box {
      List<List<Sample>> chunkList;
      long contentSize;
      Container parent;
      final DefaultMp4Builder this$0;
      List<Track> tracks;

      private InterleaveChunkMdat(DefaultMp4Builder var1, Movie var2, Map var3, long var4) {
         this.this$0 = var1;
         this.chunkList = new ArrayList();
         this.contentSize = var4;
         this.tracks = var2.getTracks();
         ArrayList var13 = new ArrayList(var3.keySet());
         Collections.sort(var13, new Comparator<Track>(this) {
            final InterleaveChunkMdat this$1;

            {
               this.this$1 = var1;
            }

            public int compare(Track var1, Track var2) {
               return CastUtils.l2i(var1.getTrackMetaData().getTrackId() - var2.getTrackMetaData().getTrackId());
            }
         });
         HashMap var16 = new HashMap();
         HashMap var14 = new HashMap();
         HashMap var15 = new HashMap();
         Iterator var19 = var13.iterator();

         Track var18;
         while(var19.hasNext()) {
            var18 = (Track)var19.next();
            var16.put(var18, 0);
            var14.put(var18, 0);
            var15.put(var18, 0.0);
         }

         label40:
         while(true) {
            var18 = null;
            Iterator var17 = var13.iterator();

            while(true) {
               Track var20;
               do {
                  if (!var17.hasNext()) {
                     if (var18 == null) {
                        return;
                     }

                     int var9 = (Integer)var16.get(var18);
                     int var8 = ((int[])var3.get(var18))[var9];
                     int var11 = (Integer)var14.get(var18);
                     double var6 = (Double)var15.get(var18);
                     int var10 = var11;

                     while(true) {
                        int var12 = var11 + var8;
                        if (var10 >= var12) {
                           this.chunkList.add(var18.getSamples().subList(var11, var12));
                           var16.put(var18, var9 + 1);
                           var14.put(var18, var12);
                           var15.put(var18, var6);
                           continue label40;
                        }

                        var6 += (double)var18.getSampleDurations()[var10] / (double)var18.getTrackMetaData().getTimescale();
                        ++var10;
                     }
                  }

                  var20 = (Track)var17.next();
               } while(var18 != null && !((Double)var15.get(var20) < (Double)var15.get(var18)));

               if ((Integer)var16.get(var20) < ((int[])var3.get(var20)).length) {
                  var18 = var20;
               }
            }
         }
      }

      // $FF: synthetic method
      InterleaveChunkMdat(DefaultMp4Builder var1, Movie var2, Map var3, long var4, InterleaveChunkMdat var6) {
         this(var1, var2, var3, var4);
      }

      private boolean isSmallBox(long var1) {
         return var1 + 8L < 4294967296L;
      }

      public void getBox(WritableByteChannel var1) throws IOException {
         ByteBuffer var8 = ByteBuffer.allocate(16);
         long var2 = this.getSize();
         if (this.isSmallBox(var2)) {
            IsoTypeWriter.writeUInt32(var8, var2);
         } else {
            IsoTypeWriter.writeUInt32(var8, 1L);
         }

         var8.put(IsoFile.fourCCtoBytes("mdat"));
         if (this.isSmallBox(var2)) {
            var8.put(new byte[8]);
         } else {
            IsoTypeWriter.writeUInt64(var8, var2);
         }

         var8.rewind();
         var1.write(var8);
         Logger var9 = DefaultMp4Builder.LOG;
         StringBuilder var13 = new StringBuilder("About to write ");
         var13.append(this.contentSize);
         var9.logDebug(var13.toString());
         Iterator var14 = this.chunkList.iterator();
         var2 = 0L;
         long var4 = 0L;

         while(var14.hasNext()) {
            Iterator var15 = ((List)var14.next()).iterator();

            while(var15.hasNext()) {
               Sample var10 = (Sample)var15.next();
               var10.writeTo(var1);
               long var6 = var2 + var10.getSize();
               var2 = var6;
               if (var6 > 1048576L) {
                  var2 = var6 - 1048576L;
                  ++var4;
                  Logger var11 = DefaultMp4Builder.LOG;
                  StringBuilder var12 = new StringBuilder("Written ");
                  var12.append(var4);
                  var12.append("MB");
                  var11.logDebug(var12.toString());
               }
            }
         }

      }

      public long getDataOffset() {
         long var1 = 16L;

         Box var4;
         for(Object var3 = this; var3 instanceof Box; var3 = var4.getParent()) {
            var4 = (Box)var3;

            Box var5;
            for(Iterator var6 = var4.getParent().getBoxes().iterator(); var6.hasNext(); var1 += var5.getSize()) {
               var5 = (Box)var6.next();
               if (var3 == var5) {
                  break;
               }
            }
         }

         return var1;
      }

      public long getOffset() {
         throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
      }

      public Container getParent() {
         return this.parent;
      }

      public long getSize() {
         return this.contentSize + 16L;
      }

      public String getType() {
         return "mdat";
      }

      public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      }

      public void setParent(Container var1) {
         this.parent = var1;
      }
   }
}
