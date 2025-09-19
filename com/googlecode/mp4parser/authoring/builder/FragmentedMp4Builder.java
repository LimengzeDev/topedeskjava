package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.Box;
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
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SubtitleMediaHeaderBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessOffsetBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBaseMediaDecodeTimeBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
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
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.TrackEncryptionBox;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class FragmentedMp4Builder implements Mp4Builder {
   static final boolean $assertionsDisabled = false;
   private static final Logger LOG = Logger.getLogger(FragmentedMp4Builder.class.getName());
   protected Fragmenter fragmenter;

   private long getTrackDuration(Movie var1, Track var2) {
      return var2.getDuration() * var1.getTimescale() / var2.getTrackMetaData().getTimescale();
   }

   public Container build(Movie var1) {
      Logger var3 = LOG;
      StringBuilder var2 = new StringBuilder("Creating movie ");
      var2.append(var1);
      var3.fine(var2.toString());
      if (this.fragmenter == null) {
         this.fragmenter = new BetterFragmenter(2.0);
      }

      BasicContainer var5 = new BasicContainer();
      var5.addBox(this.createFtyp(var1));
      var5.addBox(this.createMoov(var1));
      Iterator var4 = this.createMoofMdat(var1).iterator();

      while(var4.hasNext()) {
         var5.addBox((Box)var4.next());
      }

      var5.addBox(this.createMfra(var1, var5));
      return var5;
   }

   protected DataInformationBox createDinf(Movie var1, Track var2) {
      DataInformationBox var5 = new DataInformationBox();
      DataReferenceBox var3 = new DataReferenceBox();
      var5.addBox(var3);
      DataEntryUrlBox var4 = new DataEntryUrlBox();
      var4.setFlags(1);
      var3.addBox(var4);
      return var5;
   }

   protected Box createEdts(Track var1, Movie var2) {
      if (var1.getEdits() != null && var1.getEdits().size() > 0) {
         EditListBox var3 = new EditListBox();
         var3.setVersion(1);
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

   protected int createFragment(List<Box> var1, Track var2, long var3, long var5, int var7) {
      if (var3 != var5) {
         var1.add(this.createMoof(var3, var5, var2, var7));
         var1.add(this.createMdat(var3, var5, var2, var7));
      }

      return var7;
   }

   public Box createFtyp(Movie var1) {
      LinkedList var2 = new LinkedList();
      var2.add("mp42");
      var2.add("iso6");
      var2.add("avc1");
      var2.add("isom");
      return new FileTypeBox("iso6", 1L, var2);
   }

   protected Box createMdat(long var1, long var3, Track var5, int var6) {
      return new FragmentedMp4Builder$1Mdat(this, var1, var3, var5);
   }

   protected Box createMdhd(Movie var1, Track var2) {
      MediaHeaderBox var3 = new MediaHeaderBox();
      var3.setCreationTime(var2.getTrackMetaData().getCreationTime());
      var3.setModificationTime(this.getDate());
      var3.setDuration(0L);
      var3.setTimescale(var2.getTrackMetaData().getTimescale());
      var3.setLanguage(var2.getTrackMetaData().getLanguage());
      return var3;
   }

   protected Box createMdia(Track var1, Movie var2) {
      MediaBox var3 = new MediaBox();
      var3.addBox(this.createMdhd(var2, var1));
      var3.addBox(this.createMdiaHdlr(var1, var2));
      var3.addBox(this.createMinf(var1, var2));
      return var3;
   }

   protected Box createMdiaHdlr(Track var1, Movie var2) {
      HandlerBox var3 = new HandlerBox();
      var3.setHandlerType(var1.getHandler());
      return var3;
   }

   protected void createMfhd(long var1, long var3, Track var5, int var6, MovieFragmentBox var7) {
      MovieFragmentHeaderBox var8 = new MovieFragmentHeaderBox();
      var8.setSequenceNumber((long)var6);
      var7.addBox(var8);
   }

   protected Box createMfra(Movie var1, Container var2) {
      MovieFragmentRandomAccessBox var3 = new MovieFragmentRandomAccessBox();
      Iterator var4 = var1.getTracks().iterator();

      while(var4.hasNext()) {
         var3.addBox(this.createTfra((Track)var4.next(), var2));
      }

      MovieFragmentRandomAccessOffsetBox var5 = new MovieFragmentRandomAccessOffsetBox();
      var3.addBox(var5);
      var5.setMfraSize(var3.getSize());
      return var3;
   }

   protected Box createMinf(Track var1, Movie var2) {
      MediaInformationBox var3 = new MediaInformationBox();
      if (var1.getHandler().equals("vide")) {
         var3.addBox(new VideoMediaHeaderBox());
      } else if (var1.getHandler().equals("soun")) {
         var3.addBox(new SoundMediaHeaderBox());
      } else if (var1.getHandler().equals("text")) {
         var3.addBox(new NullMediaHeaderBox());
      } else if (var1.getHandler().equals("subt")) {
         var3.addBox(new SubtitleMediaHeaderBox());
      } else if (var1.getHandler().equals("hint")) {
         var3.addBox(new HintMediaHeaderBox());
      } else if (var1.getHandler().equals("sbtl")) {
         var3.addBox(new NullMediaHeaderBox());
      }

      var3.addBox(this.createDinf(var2, var1));
      var3.addBox(this.createStbl(var2, var1));
      return var3;
   }

   protected Box createMoof(long var1, long var3, Track var5, int var6) {
      MovieFragmentBox var7 = new MovieFragmentBox();
      this.createMfhd(var1, var3, var5, var6, var7);
      this.createTraf(var1, var3, var5, var6, var7);
      TrackRunBox var8 = (TrackRunBox)var7.getTrackRunBoxes().get(0);
      var8.setDataOffset(1);
      var8.setDataOffset((int)(var7.getSize() + 8L));
      return var7;
   }

   protected List<Box> createMoofMdat(Movie var1) {
      LinkedList var18 = new LinkedList();
      HashMap var16 = new HashMap();
      HashMap var17 = new HashMap();
      Iterator var21 = var1.getTracks().iterator();

      while(var21.hasNext()) {
         Track var19 = (Track)var21.next();
         var16.put(var19, this.fragmenter.sampleNumbers(var19));
         var17.put(var19, 0.0);
      }

      for(int var6 = 1; !var16.isEmpty(); ++var6) {
         double var2 = Double.MAX_VALUE;
         Iterator var23 = var17.entrySet().iterator();

         double var4;
         Track var22;
         for(var22 = null; var23.hasNext(); var2 = var4) {
            Map.Entry var20 = (Map.Entry)var23.next();
            var4 = var2;
            if ((Double)var20.getValue() < var2) {
               var4 = (Double)var20.getValue();
               var22 = (Track)var20.getKey();
            }
         }

         long[] var24 = (long[])var16.get(var22);
         long var10 = var24[0];
         long var8;
         if (var24.length > 1) {
            var8 = var24[1];
         } else {
            var8 = (long)(var22.getSamples().size() + 1);
         }

         long[] var25 = var22.getSampleDurations();
         long var14 = var22.getTrackMetaData().getTimescale();

         for(long var12 = var10; var12 < var8; ++var12) {
            var2 += (double)var25[CastUtils.l2i(var12 - 1L)] / (double)var14;
         }

         this.createFragment(var18, var22, var10, var8, var6);
         if (var24.length == 1) {
            var16.remove(var22);
            var17.remove(var22);
         } else {
            int var7 = var24.length - 1;
            var25 = new long[var7];
            System.arraycopy(var24, 1, var25, 0, var7);
            var16.put(var22, var25);
            var17.put(var22, var2);
         }
      }

      return var18;
   }

   protected Box createMoov(Movie var1) {
      MovieBox var3 = new MovieBox();
      var3.addBox(this.createMvhd(var1));
      Iterator var2 = var1.getTracks().iterator();

      while(var2.hasNext()) {
         var3.addBox(this.createTrak((Track)var2.next(), var1));
      }

      var3.addBox(this.createMvex(var1));
      return var3;
   }

   protected Box createMvex(Movie var1) {
      MovieExtendsBox var4 = new MovieExtendsBox();
      MovieExtendsHeaderBox var5 = new MovieExtendsHeaderBox();
      var5.setVersion(1);
      Iterator var6 = var1.getTracks().iterator();

      while(var6.hasNext()) {
         long var2 = this.getTrackDuration(var1, (Track)var6.next());
         if (var5.getFragmentDuration() < var2) {
            var5.setFragmentDuration(var2);
         }
      }

      var4.addBox(var5);
      Iterator var7 = var1.getTracks().iterator();

      while(var7.hasNext()) {
         var4.addBox(this.createTrex(var1, (Track)var7.next()));
      }

      return var4;
   }

   protected Box createMvhd(Movie var1) {
      MovieHeaderBox var4 = new MovieHeaderBox();
      var4.setVersion(1);
      var4.setCreationTime(this.getDate());
      var4.setModificationTime(this.getDate());
      long var2 = 0L;
      var4.setDuration(0L);
      var4.setTimescale(var1.getTimescale());
      Iterator var6 = var1.getTracks().iterator();

      while(var6.hasNext()) {
         Track var5 = (Track)var6.next();
         if (var2 < var5.getTrackMetaData().getTrackId()) {
            var2 = var5.getTrackMetaData().getTrackId();
         }
      }

      var4.setNextTrackId(var2 + 1L);
      return var4;
   }

   protected void createSaio(long var1, long var3, CencEncryptedTrack var5, int var6, TrackFragmentBox var7) {
      SchemeTypeBox var10 = (SchemeTypeBox)Path.getPath((AbstractContainerBox)var5.getSampleDescriptionBox(), "enc.[0]/sinf[0]/schm[0]");
      SampleAuxiliaryInformationOffsetsBox var11 = new SampleAuxiliaryInformationOffsetsBox();
      var7.addBox(var11);
      var11.setAuxInfoType("cenc");
      var11.setFlags(1);
      var1 = 8L;

      Box var8;
      Iterator var9;
      for(var9 = var7.getBoxes().iterator(); var9.hasNext(); var1 += var8.getSize()) {
         var8 = (Box)var9.next();
         if (var8 instanceof SampleEncryptionBox) {
            var1 += (long)((SampleEncryptionBox)var8).getOffsetToFirstIV();
            break;
         }
      }

      MovieFragmentBox var12 = (MovieFragmentBox)var7.getParent();
      var1 += 16L;

      for(var9 = var12.getBoxes().iterator(); var9.hasNext(); var1 += var8.getSize()) {
         var8 = (Box)var9.next();
         if (var8 == var7) {
            break;
         }
      }

      var11.setOffsets(new long[]{var1});
   }

   protected void createSaiz(long var1, long var3, CencEncryptedTrack var5, int var6, TrackFragmentBox var7) {
      SampleDescriptionBox var9 = var5.getSampleDescriptionBox();
      SchemeTypeBox var10 = (SchemeTypeBox)Path.getPath((AbstractContainerBox)var9, "enc.[0]/sinf[0]/schm[0]");
      TrackEncryptionBox var11 = (TrackEncryptionBox)Path.getPath((AbstractContainerBox)var9, "enc.[0]/sinf[0]/schi[0]/tenc[0]");
      SampleAuxiliaryInformationSizesBox var14 = new SampleAuxiliaryInformationSizesBox();
      var14.setAuxInfoType("cenc");
      var14.setFlags(1);
      if (var5.hasSubSampleEncryption()) {
         int var8 = CastUtils.l2i(var3 - var1);
         short[] var12 = new short[var8];
         List var13 = var5.getSampleEncryptionEntries().subList(CastUtils.l2i(var1 - 1L), CastUtils.l2i(var3 - 1L));

         for(var6 = 0; var6 < var8; ++var6) {
            var12[var6] = (short)((CencSampleAuxiliaryDataFormat)var13.get(var6)).getSize();
         }

         var14.setSampleInfoSizes(var12);
      } else {
         var14.setDefaultSampleInfoSize(var11.getDefaultIvSize());
         var14.setSampleCount(CastUtils.l2i(var3 - var1));
      }

      var7.addBox(var14);
   }

   protected void createSenc(long var1, long var3, CencEncryptedTrack var5, int var6, TrackFragmentBox var7) {
      SampleEncryptionBox var8 = new SampleEncryptionBox();
      var8.setSubSampleEncryption(var5.hasSubSampleEncryption());
      var8.setEntries(var5.getSampleEncryptionEntries().subList(CastUtils.l2i(var1 - 1L), CastUtils.l2i(var3 - 1L)));
      var7.addBox(var8);
   }

   protected Box createStbl(Movie var1, Track var2) {
      SampleTableBox var3 = new SampleTableBox();
      this.createStsd(var2, var3);
      var3.addBox(new TimeToSampleBox());
      var3.addBox(new SampleToChunkBox());
      var3.addBox(new SampleSizeBox());
      var3.addBox(new StaticChunkOffsetBox());
      return var3;
   }

   protected void createStsd(Track var1, SampleTableBox var2) {
      var2.addBox(var1.getSampleDescriptionBox());
   }

   protected void createTfdt(long var1, Track var3, TrackFragmentBox var4) {
      TrackFragmentBaseMediaDecodeTimeBox var8 = new TrackFragmentBaseMediaDecodeTimeBox();
      int var5 = 1;
      var8.setVersion(1);
      long[] var9 = var3.getSampleDurations();

      long var6;
      for(var6 = 0L; (long)var5 < var1; ++var5) {
         var6 += var9[var5 - 1];
      }

      var8.setBaseMediaDecodeTime(var6);
      var4.addBox(var8);
   }

   protected void createTfhd(long var1, long var3, Track var5, int var6, TrackFragmentBox var7) {
      TrackFragmentHeaderBox var8 = new TrackFragmentHeaderBox();
      var8.setDefaultSampleFlags(new SampleFlags());
      var8.setBaseDataOffset(-1L);
      var8.setTrackId(var5.getTrackMetaData().getTrackId());
      var8.setDefaultBaseIsMoof(true);
      var7.addBox(var8);
   }

   protected Box createTfra(Track var1, Container var2) {
      TrackFragmentRandomAccessBox var16 = new TrackFragmentRandomAccessBox();
      var16.setVersion(1);
      LinkedList var15 = new LinkedList();
      Iterator var17 = Path.getPaths(var2, "moov/mvex/trex").iterator();
      TrackExtendsBox var13 = null;

      while(true) {
         TrackExtendsBox var14 = var13;
         long var7;
         long var9;
         if (!var17.hasNext()) {
            Iterator var26 = var2.getBoxes().iterator();
            var9 = 0L;
            var7 = 0L;

            long var11;
            Object var25;
            for(var25 = var16; var26.hasNext(); var7 = var11) {
               Box var27 = (Box)var26.next();
               Object var19 = var25;
               LinkedList var18 = var15;
               TrackExtendsBox var20 = var14;
               var17 = var26;
               var11 = var7;
               Box var21 = var27;
               if (var27 instanceof MovieFragmentBox) {
                  List var28 = ((MovieFragmentBox)var27).getBoxes(TrackFragmentBox.class);
                  int var3 = 0;

                  while(true) {
                     byte var5 = 0;
                     if (var3 >= var28.size()) {
                        var19 = var25;
                        var18 = var15;
                        var20 = var14;
                        var17 = var26;
                        var11 = var7;
                        var21 = var27;
                        break;
                     }

                     TrackFragmentBox var24 = (TrackFragmentBox)var28.get(var3);
                     Object var29 = var25;
                     LinkedList var32 = var15;
                     TrackExtendsBox var33 = var14;
                     Iterator var30 = var26;
                     var11 = var7;
                     int var4 = var3;
                     List var23 = var28;
                     Box var22 = var27;
                     if (var24.getTrackFragmentHeaderBox().getTrackId() == var1.getTrackMetaData().getTrackId()) {
                        List var31 = var24.getBoxes(TrackRunBox.class);
                        var4 = 0;

                        while(true) {
                           if (var4 >= var31.size()) {
                              var29 = var25;
                              var32 = var15;
                              var33 = var14;
                              var30 = var26;
                              var11 = var7;
                              var4 = var3;
                              var23 = var28;
                              var22 = var27;
                              break;
                           }

                           var32 = new LinkedList();
                           TrackRunBox var34 = (TrackRunBox)var31.get(var4);

                           for(int var6 = 0; var6 < var34.getEntries().size(); var5 = 0) {
                              TrackRunBox.Entry var35 = (TrackRunBox.Entry)var34.getEntries().get(var6);
                              if (var6 == 0 && var34.isFirstSampleFlagsPresent()) {
                                 var25 = var34.getFirstSampleFlags();
                              } else if (var34.isSampleFlagsPresent()) {
                                 var25 = var35.getSampleFlags();
                              } else {
                                 var25 = var14.getDefaultSampleFlags();
                              }

                              if (var25 == null && var1.getHandler().equals("vide")) {
                                 throw new RuntimeException("Cannot find SampleFlags for video track but it's required to build tfra");
                              }

                              if (var25 == null || ((SampleFlags)var25).getSampleDependsOn() == 2) {
                                 var32.add(new TrackFragmentRandomAccessBox.Entry(var7, var9, (long)(var3 + 1), (long)(var4 + 1), (long)(var6 + 1)));
                              }

                              var7 += var35.getSampleDuration();
                              ++var6;
                           }

                           if (var32.size() == var34.getEntries().size() && var34.getEntries().size() > 0) {
                              var15.add((TrackFragmentRandomAccessBox.Entry)var32.get(var5));
                           } else {
                              var15.addAll(var32);
                           }

                           ++var4;
                           var25 = var25;
                           var31 = var31;
                           var28 = var28;
                        }
                     }

                     var3 = var4 + 1;
                     var28 = var23;
                     var25 = var29;
                     var15 = var32;
                     var14 = var33;
                     var26 = var30;
                     var27 = var22;
                     var7 = var11;
                  }
               }

               var9 += var21.getSize();
               var25 = var19;
               var15 = var18;
               var14 = var20;
               var26 = var17;
            }

            ((TrackFragmentRandomAccessBox)var25).setEntries(var15);
            ((TrackFragmentRandomAccessBox)var25).setTrackId(var1.getTrackMetaData().getTrackId());
            return (Box)var25;
         }

         var13 = (TrackExtendsBox)var17.next();
         var9 = var13.getTrackId();
         var7 = var1.getTrackMetaData().getTrackId();
         if (var9 != var7) {
            var13 = var14;
         }
      }
   }

   protected Box createTkhd(Movie var1, Track var2) {
      TrackHeaderBox var3 = new TrackHeaderBox();
      var3.setVersion(1);
      var3.setFlags(7);
      var3.setAlternateGroup(var2.getTrackMetaData().getGroup());
      var3.setCreationTime(var2.getTrackMetaData().getCreationTime());
      var3.setDuration(0L);
      var3.setHeight(var2.getTrackMetaData().getHeight());
      var3.setWidth(var2.getTrackMetaData().getWidth());
      var3.setLayer(var2.getTrackMetaData().getLayer());
      var3.setModificationTime(this.getDate());
      var3.setTrackId(var2.getTrackMetaData().getTrackId());
      var3.setVolume(var2.getTrackMetaData().getVolume());
      return var3;
   }

   protected void createTraf(long var1, long var3, Track var5, int var6, MovieFragmentBox var7) {
      TrackFragmentBox var13 = new TrackFragmentBox();
      var7.addBox(var13);
      this.createTfhd(var1, var3, var5, var6, var13);
      this.createTfdt(var1, var5, var13);
      this.createTrun(var1, var3, var5, var6, var13);
      if (var5 instanceof CencEncryptedTrack) {
         CencEncryptedTrack var18 = (CencEncryptedTrack)var5;
         this.createSaiz(var1, var3, var18, var6, var13);
         this.createSenc(var1, var3, var18, var6, var13);
         this.createSaio(var1, var3, var18, var6, var13);
      }

      HashMap var17 = new HashMap();

      Map.Entry var14;
      Object var19;
      for(Iterator var15 = var5.getSampleGroups().entrySet().iterator(); var15.hasNext(); ((List)var19).add((GroupEntry)var14.getKey())) {
         var14 = (Map.Entry)var15.next();
         String var16 = ((GroupEntry)var14.getKey()).getType();
         List var12 = (List)var17.get(var16);
         var19 = var12;
         if (var12 == null) {
            var19 = new ArrayList();
            var17.put(var16, var19);
         }
      }

      Iterator var20 = var17.entrySet().iterator();

      while(var20.hasNext()) {
         Map.Entry var24 = (Map.Entry)var20.next();
         SampleGroupDescriptionBox var25 = new SampleGroupDescriptionBox();
         String var21 = (String)var24.getKey();
         var25.setGroupEntries((List)var24.getValue());
         var25.setGroupingType(var21);
         SampleToGroupBox var23 = new SampleToGroupBox();
         var23.setGroupingType(var21);
         long var10 = 1L;
         int var8 = CastUtils.l2i(var1 - 1L);

         for(SampleToGroupBox.Entry var22 = null; var8 < CastUtils.l2i(var3 - var10); ++var8) {
            int var9 = 0;

            for(var6 = 0; var9 < ((List)var24.getValue()).size(); var10 = 1L) {
               GroupEntry var26 = (GroupEntry)((List)var24.getValue()).get(var9);
               if (Arrays.binarySearch((long[])var5.getSampleGroups().get(var26), (long)var8) >= 0) {
                  var6 = 65537 + var9;
               }

               ++var9;
            }

            if (var22 != null && var22.getGroupDescriptionIndex() == var6) {
               var22.setSampleCount(var22.getSampleCount() + var10);
            } else {
               var22 = new SampleToGroupBox.Entry(var10, var6);
               var23.getEntries().add(var22);
            }
         }

         var13.addBox(var25);
         var13.addBox(var23);
      }

   }

   protected Box createTrak(Track var1, Movie var2) {
      Logger var4 = LOG;
      StringBuilder var3 = new StringBuilder("Creating Track ");
      var3.append(var1);
      var4.fine(var3.toString());
      TrackBox var6 = new TrackBox();
      var6.addBox(this.createTkhd(var2, var1));
      Box var5 = this.createEdts(var1, var2);
      if (var5 != null) {
         var6.addBox(var5);
      }

      var6.addBox(this.createMdia(var1, var2));
      return var6;
   }

   protected Box createTrex(Movie var1, Track var2) {
      TrackExtendsBox var4 = new TrackExtendsBox();
      var4.setTrackId(var2.getTrackMetaData().getTrackId());
      var4.setDefaultSampleDescriptionIndex(1L);
      var4.setDefaultSampleDuration(0L);
      var4.setDefaultSampleSize(0L);
      SampleFlags var3 = new SampleFlags();
      if ("soun".equals(var2.getHandler()) || "subt".equals(var2.getHandler())) {
         var3.setSampleDependsOn(2);
         var3.setSampleIsDependedOn(2);
      }

      var4.setDefaultSampleFlags(var3);
      return var4;
   }

   protected void createTrun(long var1, long var3, Track var5, int var6, TrackFragmentBox var7) {
      TrackRunBox var18 = new TrackRunBox();
      var18.setVersion(1);
      long[] var15 = this.getSampleSizes(var1, var3, var5, var6);
      var18.setSampleDurationPresent(true);
      var18.setSampleSizePresent(true);
      ArrayList var17 = new ArrayList(CastUtils.l2i(var3 - var1));
      List var16 = var5.getCompositionTimeEntries();
      CompositionTimeToSample.Entry[] var22;
      if (var16 != null && var16.size() > 0) {
         var22 = (CompositionTimeToSample.Entry[])var16.toArray(new CompositionTimeToSample.Entry[var16.size()]);
      } else {
         var22 = null;
      }

      if (var22 != null) {
         var6 = var22[0].getCount();
      } else {
         var6 = -1;
      }

      var3 = (long)var6;
      boolean var14;
      if (var3 > 0L) {
         var14 = true;
      } else {
         var14 = false;
      }

      var18.setSampleCompositionTimeOffsetPresent(var14);
      long var10 = 1L;

      int var8;
      for(var6 = 0; var10 < var1; var6 = var8) {
         label83: {
            if (var22 != null) {
               long var12 = var3 - 1L;
               var3 = var12;
               if (var12 == 0L) {
                  var3 = var12;
                  var8 = var6;
                  if (var22.length - var6 > 1) {
                     var8 = var6 + 1;
                     var3 = (long)var22[var8].getCount();
                  }
                  break label83;
               }
            }

            var8 = var6;
         }

         ++var10;
      }

      if ((var5.getSampleDependencies() == null || var5.getSampleDependencies().isEmpty()) && (var5.getSyncSamples() == null || var5.getSyncSamples().length == 0)) {
         var14 = false;
      } else {
         var14 = true;
      }

      var18.setSampleFlagsPresent(var14);
      var8 = 0;

      int var9;
      for(var10 = var3; var8 < var15.length; var6 = var9) {
         TrackRunBox.Entry var20 = new TrackRunBox.Entry();
         var20.setSampleSize(var15[var8]);
         if (var14) {
            SampleFlags var21 = new SampleFlags();
            if (var5.getSampleDependencies() != null && !var5.getSampleDependencies().isEmpty()) {
               SampleDependencyTypeBox.Entry var19 = (SampleDependencyTypeBox.Entry)var5.getSampleDependencies().get(var8);
               var21.setSampleDependsOn(var19.getSampleDependsOn());
               var21.setSampleIsDependedOn(var19.getSampleIsDependentOn());
               var21.setSampleHasRedundancy(var19.getSampleHasRedundancy());
            }

            if (var5.getSyncSamples() != null && var5.getSyncSamples().length > 0) {
               if (Arrays.binarySearch(var5.getSyncSamples(), var1 + (long)var8) >= 0) {
                  var21.setSampleIsDifferenceSample(false);
                  var21.setSampleDependsOn(2);
               } else {
                  var21.setSampleIsDifferenceSample(true);
                  var21.setSampleDependsOn(1);
               }
            }

            var20.setSampleFlags(var21);
         }

         var20.setSampleDuration(var5.getSampleDurations()[CastUtils.l2i(var1 + (long)var8 - 1L)]);
         var3 = var10;
         var9 = var6;
         if (var22 != null) {
            var20.setSampleCompositionTimeOffset(var22[var6].getOffset());
            --var10;
            var3 = var10;
            var9 = var6;
            if (var10 == 0L) {
               var3 = var10;
               var9 = var6;
               if (var22.length - var6 > 1) {
                  var9 = var6 + 1;
                  var3 = (long)var22[var9].getCount();
               }
            }
         }

         var17.add(var20);
         ++var8;
         var10 = var3;
      }

      var18.setEntries(var17);
      var7.addBox(var18);
   }

   public Date getDate() {
      return new Date();
   }

   public Fragmenter getFragmenter() {
      return this.fragmenter;
   }

   protected long[] getSampleSizes(long var1, long var3, Track var5, int var6) {
      List var8 = this.getSamples(var1, var3, var5);
      int var7 = var8.size();
      long[] var9 = new long[var7];

      for(var6 = 0; var6 < var7; ++var6) {
         var9[var6] = ((Sample)var8.get(var6)).getSize();
      }

      return var9;
   }

   protected List<Sample> getSamples(long var1, long var3, Track var5) {
      return var5.getSamples().subList(CastUtils.l2i(var1) - 1, CastUtils.l2i(var3) - 1);
   }

   public void setFragmenter(Fragmenter var1) {
      this.fragmenter = var1;
   }

   protected List<Track> sortTracksInSequence(List<Track> var1, int var2, Map<Track, long[]> var3) {
      LinkedList var4 = new LinkedList(var1);
      Collections.sort(var4, new Comparator<Track>(this, var3, var2) {
         final FragmentedMp4Builder this$0;
         private final int val$cycle;
         private final Map val$intersectionMap;

         {
            this.this$0 = var1;
            this.val$intersectionMap = var2;
            this.val$cycle = var3;
         }

         public int compare(Track var1, Track var2) {
            long var7 = ((long[])this.val$intersectionMap.get(var1))[this.val$cycle];
            long var9 = ((long[])this.val$intersectionMap.get(var2))[this.val$cycle];
            long[] var11 = var1.getSampleDurations();
            long[] var12 = var2.getSampleDurations();
            byte var4 = 1;
            int var3 = 1;

            long var5;
            for(var5 = 0L; (long)var3 < var7; ++var3) {
               var5 += var11[var3 - 1];
            }

            var7 = 0L;

            for(var3 = var4; (long)var3 < var9; ++var3) {
               var7 += var12[var3 - 1];
            }

            return (int)(((double)var5 / (double)var1.getTrackMetaData().getTimescale() - (double)var7 / (double)var2.getTrackMetaData().getTimescale()) * 100.0);
         }
      });
      return var4;
   }
}
