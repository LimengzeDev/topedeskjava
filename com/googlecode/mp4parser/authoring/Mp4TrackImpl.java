package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.EditListBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.coremedia.iso.boxes.mdat.SampleList;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Mp4TrackImpl extends AbstractTrack {
   static final boolean $assertionsDisabled = false;
   private List<CompositionTimeToSample.Entry> compositionTimeEntries;
   private long[] decodingTimes;
   IsoFile[] fragments;
   private String handler;
   private List<SampleDependencyTypeBox.Entry> sampleDependencies;
   private SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   private SubSampleInformationBox subSampleInformationBox = null;
   private long[] syncSamples = null;
   TrackBox trackBox;
   private TrackMetaData trackMetaData = new TrackMetaData();

   public Mp4TrackImpl(String var1, TrackBox var2, IsoFile... var3) {
      super(var1);
      this.trackBox = var2;
      long var6 = var2.getTrackHeaderBox().getTrackId();
      this.samples = new SampleList(var2, var3);
      SampleTableBox var16 = var2.getMediaBox().getMediaInformationBox().getSampleTableBox();
      this.handler = var2.getMediaBox().getHandlerBox().getHandlerType();
      ArrayList var15 = new ArrayList();
      this.compositionTimeEntries = new ArrayList();
      this.sampleDependencies = new ArrayList();
      var15.addAll(var16.getTimeToSampleBox().getEntries());
      if (var16.getCompositionTimeToSample() != null) {
         this.compositionTimeEntries.addAll(var16.getCompositionTimeToSample().getEntries());
      }

      if (var16.getSampleDependencyTypeBox() != null) {
         this.sampleDependencies.addAll(var16.getSampleDependencyTypeBox().getEntries());
      }

      if (var16.getSyncSampleBox() != null) {
         this.syncSamples = var16.getSyncSampleBox().getSampleNumber();
      }

      String var14 = "subs";
      this.subSampleInformationBox = (SubSampleInformationBox)Path.getPath((AbstractContainerBox)var16, "subs");
      Object var27 = new ArrayList();
      ((List)var27).addAll(((Box)var2.getParent()).getParent().getBoxes(MovieFragmentBox.class));
      int var5 = var3.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         ((List)var27).addAll(var3[var4].getBoxes(MovieFragmentBox.class));
      }

      this.sampleDescriptionBox = var16.getSampleDescriptionBox();
      List var30 = var2.getParent().getBoxes(MovieExtendsBox.class);
      if (var30.size() > 0) {
         Iterator var17 = var30.iterator();
         String var31 = var14;

         label169:
         while(var17.hasNext()) {
            Iterator var18 = ((MovieExtendsBox)var17.next()).getBoxes(TrackExtendsBox.class).iterator();

            while(true) {
               TrackExtendsBox var19;
               do {
                  if (!var18.hasNext()) {
                     continue label169;
                  }

                  var19 = (TrackExtendsBox)var18.next();
               } while(var19.getTrackId() != var6);

               if (Path.getPaths(((Box)var2.getParent()).getParent(), "/moof/traf/subs").size() > 0) {
                  this.subSampleInformationBox = new SubSampleInformationBox();
               }

               Iterator var20 = ((List)var27).iterator();
               long var12 = 1L;

               long var8;
               label165:
               for(long var10 = 1L; var20.hasNext(); var6 = var8) {
                  Iterator var21 = ((MovieFragmentBox)var20.next()).getBoxes(TrackFragmentBox.class).iterator();
                  var8 = var6;
                  var6 = var12;

                  while(true) {
                     TrackFragmentBox var38;
                     do {
                        if (!var21.hasNext()) {
                           var12 = var6;
                           continue label165;
                        }

                        var38 = (TrackFragmentBox)var21.next();
                     } while(var38.getTrackFragmentHeaderBox().getTrackId() != var8);

                     List var22 = var16.getBoxes(SampleGroupDescriptionBox.class);
                     List var23 = Path.getPaths((Container)var38, "sgpd");
                     List var24 = Path.getPaths((Container)var38, "sbgp");
                     Map var25 = this.sampleGroups;
                     this.sampleGroups = this.getSampleGroups(var22, var23, var24, var25, var10 - var6);
                     SubSampleInformationBox var40 = (SubSampleInformationBox)Path.getPath((AbstractContainerBox)var38, var31);
                     if (var40 != null) {
                        var6 = var10 - (long)0 - var6;

                        SubSampleInformationBox.SubSampleEntry var45;
                        for(Iterator var43 = var40.getEntries().iterator(); var43.hasNext(); this.subSampleInformationBox.getEntries().add(var45)) {
                           SubSampleInformationBox.SubSampleEntry var41 = (SubSampleInformationBox.SubSampleEntry)var43.next();
                           var45 = new SubSampleInformationBox.SubSampleEntry();
                           var45.getSubsampleEntries().addAll(var41.getSubsampleEntries());
                           if (var6 != 0L) {
                              var45.setSampleDelta(var6 + var41.getSampleDelta());
                              var6 = 0L;
                           } else {
                              var45.setSampleDelta(var41.getSampleDelta());
                           }
                        }
                     }

                     Iterator var42 = var38.getBoxes(TrackRunBox.class).iterator();

                     for(var6 = var6; var42.hasNext(); var27 = var27) {
                        TrackRunBox var47 = (TrackRunBox)var42.next();
                        TrackFragmentHeaderBox var44 = ((TrackFragmentBox)var47.getParent()).getTrackFragmentHeaderBox();
                        Iterator var46 = var47.getEntries().iterator();

                        for(boolean var37 = true; var46.hasNext(); var37 = false) {
                           TrackRunBox.Entry var28 = (TrackRunBox.Entry)var46.next();
                           if (var47.isSampleDurationPresent()) {
                              if (var15.size() != 0 && ((TimeToSampleBox.Entry)var15.get(var15.size() - 1)).getDelta() == var28.getSampleDuration()) {
                                 TimeToSampleBox.Entry var26 = (TimeToSampleBox.Entry)var15.get(var15.size() - 1);
                                 var26.setCount(var26.getCount() + var6);
                              } else {
                                 var15.add(new TimeToSampleBox.Entry(var6, var28.getSampleDuration()));
                              }
                           } else if (var44.hasDefaultSampleDuration()) {
                              var15.add(new TimeToSampleBox.Entry(var6, var44.getDefaultSampleDuration()));
                           } else {
                              var15.add(new TimeToSampleBox.Entry(var6, var19.getDefaultSampleDuration()));
                           }

                           if (var47.isSampleCompositionTimeOffsetPresent()) {
                              label191: {
                                 if (this.compositionTimeEntries.size() != 0) {
                                    List var48 = this.compositionTimeEntries;
                                    if ((long)((CompositionTimeToSample.Entry)var48.get(var48.size() - 1)).getOffset() == var28.getSampleCompositionTimeOffset()) {
                                       var48 = this.compositionTimeEntries;
                                       CompositionTimeToSample.Entry var49 = (CompositionTimeToSample.Entry)var48.get(var48.size() - 1);
                                       var49.setCount(var49.getCount() + 1);
                                       break label191;
                                    }
                                 }

                                 this.compositionTimeEntries.add(new CompositionTimeToSample.Entry(1, CastUtils.l2i(var28.getSampleCompositionTimeOffset())));
                              }
                           }

                           if (var47.isSampleFlagsPresent()) {
                              var27 = var28.getSampleFlags();
                           } else if (var37 && var47.isFirstSampleFlagsPresent()) {
                              var27 = var47.getFirstSampleFlags();
                           } else if (var44.hasDefaultSampleFlags()) {
                              var27 = var44.getDefaultSampleFlags();
                           } else {
                              var27 = var19.getDefaultSampleFlags();
                           }

                           if (var27 != null && !((SampleFlags)var27).isSampleIsDifferenceSample()) {
                              this.syncSamples = Mp4Arrays.copyOfAndAppend(this.syncSamples, var10);
                           }

                           ++var10;
                           var6 = 1L;
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.sampleGroups = this.getSampleGroups(var16.getBoxes(SampleGroupDescriptionBox.class), (List)null, var16.getBoxes(SampleToGroupBox.class), this.sampleGroups, 0L);
      }

      this.decodingTimes = TimeToSampleBox.blowupTimeToSamples(var15);
      MediaHeaderBox var32 = var2.getMediaBox().getMediaHeaderBox();
      TrackHeaderBox var33 = var2.getTrackHeaderBox();
      this.trackMetaData.setTrackId(var33.getTrackId());
      this.trackMetaData.setCreationTime(var32.getCreationTime());
      this.trackMetaData.setLanguage(var32.getLanguage());
      this.trackMetaData.setModificationTime(var32.getModificationTime());
      this.trackMetaData.setTimescale(var32.getTimescale());
      this.trackMetaData.setHeight(var33.getHeight());
      this.trackMetaData.setWidth(var33.getWidth());
      this.trackMetaData.setLayer(var33.getLayer());
      this.trackMetaData.setMatrix(var33.getMatrix());
      this.trackMetaData.setVolume(var33.getVolume());
      EditListBox var34 = (EditListBox)Path.getPath((AbstractContainerBox)var2, "edts/elst");
      MovieHeaderBox var39 = (MovieHeaderBox)Path.getPath((AbstractContainerBox)var2, "../mvhd");
      if (var34 != null) {
         Iterator var36 = var34.getEntries().iterator();
         MediaHeaderBox var29 = var32;

         while(var36.hasNext()) {
            EditListBox.Entry var35 = (EditListBox.Entry)var36.next();
            this.edits.add(new Edit(var35.getMediaTime(), var29.getTimescale(), var35.getMediaRate(), (double)var35.getSegmentDuration() / (double)var39.getTimescale()));
         }
      }

   }

   private Map<GroupEntry, long[]> getSampleGroups(List<SampleGroupDescriptionBox> var1, List<SampleGroupDescriptionBox> var2, List<SampleToGroupBox> var3, Map<GroupEntry, long[]> var4, long var5) {
      Iterator var14 = var3.iterator();

      while(var14.hasNext()) {
         SampleToGroupBox var16 = (SampleToGroupBox)var14.next();
         Iterator var15 = var16.getEntries().iterator();

         SampleToGroupBox.Entry var13;
         for(int var7 = 0; var15.hasNext(); var7 = (int)((long)var7 + var13.getSampleCount())) {
            var13 = (SampleToGroupBox.Entry)var15.next();
            if (var13.getGroupDescriptionIndex() > 0) {
               Iterator var11 = null;
               GroupEntry var17 = null;
               if (var13.getGroupDescriptionIndex() > 65535) {
                  var11 = var2.iterator();

                  while(var11.hasNext()) {
                     SampleGroupDescriptionBox var12 = (SampleGroupDescriptionBox)var11.next();
                     if (var12.getGroupingType().equals(var16.getGroupingType())) {
                        var17 = (GroupEntry)var12.getGroupEntries().get(var13.getGroupDescriptionIndex() - 1 & '\uffff');
                     }
                  }
               } else {
                  Iterator var20 = var1.iterator();
                  var17 = var11;

                  while(var20.hasNext()) {
                     SampleGroupDescriptionBox var18 = (SampleGroupDescriptionBox)var20.next();
                     if (var18.getGroupingType().equals(var16.getGroupingType())) {
                        var17 = (GroupEntry)var18.getGroupEntries().get(var13.getGroupDescriptionIndex() - 1);
                     }
                  }
               }

               long[] var21 = (long[])var4.get(var17);
               long[] var19 = var21;
               if (var21 == null) {
                  var19 = new long[0];
               }

               var21 = new long[CastUtils.l2i(var13.getSampleCount()) + var19.length];
               System.arraycopy(var19, 0, var21, 0, var19.length);
               int var8 = 0;

               while(true) {
                  long var9 = (long)var8;
                  if (var9 >= var13.getSampleCount()) {
                     var4.put(var17, var21);
                     break;
                  }

                  var21[var19.length + var8] = var5 + (long)var7 + var9;
                  ++var8;
               }
            }
         }
      }

      return var4;
   }

   public void close() throws IOException {
      Container var3 = this.trackBox.getParent();
      if (var3 instanceof BasicContainer) {
         ((BasicContainer)var3).close();
      }

      IsoFile[] var4 = this.fragments;
      if (var4 != null) {
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var4[var1].close();
         }
      }

   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.compositionTimeEntries;
   }

   public String getHandler() {
      return this.handler;
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.sampleDependencies;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public long[] getSampleDurations() {
      synchronized(this){}

      long[] var1;
      try {
         var1 = this.decodingTimes;
      } finally {
         ;
      }

      return var1;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.subSampleInformationBox;
   }

   public long[] getSyncSamples() {
      long[] var1 = this.syncSamples;
      return var1 != null && var1.length != this.samples.size() ? this.syncSamples : null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }
}
