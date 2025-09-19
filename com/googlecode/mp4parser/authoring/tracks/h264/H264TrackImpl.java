package com.googlecode.mp4parser.authoring.tracks.h264;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class H264TrackImpl extends AbstractH26XTrack {
   private static final Logger LOG = Logger.getLogger(H264TrackImpl.class.getName());
   PictureParameterSet currentPictureParameterSet;
   SeqParameterSet currentSeqParameterSet;
   private boolean determineFrameRate;
   PictureParameterSet firstPictureParameterSet;
   SeqParameterSet firstSeqParameterSet;
   int frameNrInGop;
   private int frametick;
   private int height;
   private String lang;
   int[] pictureOrderCounts;
   RangeStartMap<Integer, byte[]> pictureParameterRangeMap;
   Map<Integer, PictureParameterSet> ppsIdToPps;
   Map<Integer, byte[]> ppsIdToPpsBytes;
   int prevPicOrderCntLsb;
   int prevPicOrderCntMsb;
   SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   private SEIMessage seiMessage;
   RangeStartMap<Integer, byte[]> seqParameterRangeMap;
   Map<Integer, SeqParameterSet> spsIdToSps;
   Map<Integer, byte[]> spsIdToSpsBytes;
   private long timescale;
   private int width;

   public H264TrackImpl(DataSource var1) throws IOException {
      this(var1, "eng");
   }

   public H264TrackImpl(DataSource var1, String var2) throws IOException {
      this(var1, var2, -1L, -1);
   }

   public H264TrackImpl(DataSource var1, String var2, long var3, int var5) throws IOException {
      super(var1);
      this.spsIdToSpsBytes = new HashMap();
      this.spsIdToSps = new HashMap();
      this.ppsIdToPpsBytes = new HashMap();
      this.ppsIdToPps = new HashMap();
      this.firstSeqParameterSet = null;
      this.firstPictureParameterSet = null;
      this.currentSeqParameterSet = null;
      this.currentPictureParameterSet = null;
      this.seqParameterRangeMap = new RangeStartMap();
      this.pictureParameterRangeMap = new RangeStartMap();
      this.frameNrInGop = 0;
      this.pictureOrderCounts = new int[0];
      this.prevPicOrderCntLsb = 0;
      this.prevPicOrderCntMsb = 0;
      this.determineFrameRate = true;
      this.lang = "eng";
      this.lang = var2;
      this.timescale = var3;
      this.frametick = var5;
      if (var3 > 0L && var5 > 0) {
         this.determineFrameRate = false;
      }

      this.parse(new AbstractH26XTrack.LookAhead(var1));
   }

   // $FF: synthetic method
   static InputStream access$1(InputStream var0) {
      return cleanBuffer(var0);
   }

   private int calcPOC0(H264NalUnitHeader var1, SliceHeader var2) {
      int var4 = var2.pic_order_cnt_lsb;
      int var3 = 1 << var2.sps.log2_max_pic_order_cnt_lsb_minus4 + 4;
      int var5 = this.prevPicOrderCntLsb;
      if (var4 < var5 && var5 - var4 >= var3 / 2) {
         var3 += this.prevPicOrderCntMsb;
      } else if (var4 > var5 && var4 - var5 > var3 / 2) {
         var3 = this.prevPicOrderCntMsb - var3;
      } else {
         var3 = this.prevPicOrderCntMsb;
      }

      if (var1.nal_ref_idc != 0) {
         this.prevPicOrderCntMsb = var3;
         this.prevPicOrderCntLsb = var4;
      }

      return var3 + var4;
   }

   private int calcPOC1(int var1, H264NalUnitHeader var2, SliceHeader var3) {
      int var4 = var3.sps.num_ref_frames_in_pic_order_cnt_cycle;
      int var7 = 0;
      byte var6 = 0;
      if (var4 == 0) {
         var1 = 0;
      }

      var4 = var1;
      if (var2.nal_ref_idc == 0) {
         var4 = var1;
         if (var1 > 0) {
            var4 = var1 - 1;
         }
      }

      var1 = 0;

      int var5;
      for(var5 = 0; var1 < var3.sps.num_ref_frames_in_pic_order_cnt_cycle; ++var1) {
         var5 += var3.sps.offsetForRefFrame[var1];
      }

      var1 = var7;
      if (var4 > 0) {
         var7 = var4 - 1;
         var1 = var7 / var3.sps.num_ref_frames_in_pic_order_cnt_cycle;
         int var8 = var3.sps.num_ref_frames_in_pic_order_cnt_cycle;
         var1 *= var5;

         for(var4 = var6; var4 <= var7 % var8; ++var4) {
            var1 += var3.sps.offsetForRefFrame[var4];
         }
      }

      var4 = var1;
      if (var2.nal_ref_idc == 0) {
         var4 = var1 + var3.sps.offset_for_non_ref_pic;
      }

      return var4 + var3.delta_pic_order_cnt_0;
   }

   private int calcPOC2(int var1, H264NalUnitHeader var2, SliceHeader var3) {
      return var2.nal_ref_idc == 0 ? var1 * 2 - 1 : var1 * 2;
   }

   private int calcPoc(int var1, H264NalUnitHeader var2, SliceHeader var3) {
      if (var3.sps.pic_order_cnt_type == 0) {
         return this.calcPOC0(var2, var3);
      } else {
         return var3.sps.pic_order_cnt_type == 1 ? this.calcPOC1(var1, var2, var3) : this.calcPOC2(var1, var2, var3);
      }
   }

   private void configureFramerate() {
      if (this.determineFrameRate) {
         if (this.firstSeqParameterSet.vuiParams != null) {
            this.timescale = (long)(this.firstSeqParameterSet.vuiParams.time_scale >> 1);
            int var1 = this.firstSeqParameterSet.vuiParams.num_units_in_tick;
            this.frametick = var1;
            if (this.timescale == 0L || var1 == 0) {
               Logger var3 = LOG;
               StringBuilder var2 = new StringBuilder("vuiParams contain invalid values: time_scale: ");
               var2.append(this.timescale);
               var2.append(" and frame_tick: ");
               var2.append(this.frametick);
               var2.append(". Setting frame rate to 25fps");
               var3.warning(var2.toString());
               this.timescale = 90000L;
               this.frametick = 3600;
            }

            if (this.timescale / (long)this.frametick > 100L) {
               Logger var4 = LOG;
               StringBuilder var5 = new StringBuilder("Framerate is ");
               var5.append(this.timescale / (long)this.frametick);
               var5.append(". That is suspicious.");
               var4.warning(var5.toString());
            }
         } else {
            LOG.warning("Can't determine frame rate. Guessing 25 fps");
            this.timescale = 90000L;
            this.frametick = 3600;
         }
      }

   }

   private void createSample(List<ByteBuffer> var1) throws IOException {
      SampleDependencyTypeBox.Entry var9 = new SampleDependencyTypeBox.Entry(0);
      Iterator var10 = var1.iterator();
      H264NalUnitHeader var7 = null;
      boolean var6 = false;

      while(true) {
         boolean var5;
         H264NalUnitHeader var8;
         while(true) {
            int var2;
            if (!var10.hasNext()) {
               if (var7 == null) {
                  LOG.warning("Sample without Slice");
                  return;
               }

               if (var6) {
                  this.calcCtts();
               }

               SliceHeader var13 = new SliceHeader(cleanBuffer(new ByteBufferBackedInputStream(this, (ByteBuffer)var1.get(var1.size() - 1))), this.spsIdToSps, this.ppsIdToPps, var6);
               if (var7.nal_ref_idc == 0) {
                  var9.setSampleIsDependentOn(2);
               } else {
                  var9.setSampleIsDependentOn(1);
               }

               if (var13.slice_type != SliceHeader.SliceType.I && var13.slice_type != SliceHeader.SliceType.SI) {
                  var9.setSampleDependsOn(1);
               } else {
                  var9.setSampleDependsOn(2);
               }

               Sample var12 = this.createSampleObject(var1);
               var1.clear();
               SEIMessage var11 = this.seiMessage;
               if (var11 == null || var11.n_frames == 0) {
                  this.frameNrInGop = 0;
               }

               if (var13.sps.pic_order_cnt_type == 0) {
                  var2 = 1 << var13.sps.log2_max_pic_order_cnt_lsb_minus4 + 4;
                  int var3 = var13.pic_order_cnt_lsb;
                  int var4 = this.prevPicOrderCntLsb;
                  if (var3 < var4 && var4 - var3 >= var2 / 2) {
                     var2 += this.prevPicOrderCntMsb;
                  } else if (var3 > var4 && var3 - var4 > var2 / 2) {
                     var2 = this.prevPicOrderCntMsb - var2;
                  } else {
                     var2 = this.prevPicOrderCntMsb;
                  }

                  this.pictureOrderCounts = Mp4Arrays.copyOfAndAppend(this.pictureOrderCounts, var2 + var3);
                  this.prevPicOrderCntLsb = var3;
                  this.prevPicOrderCntMsb = var2;
               } else {
                  if (var13.sps.pic_order_cnt_type == 1) {
                     throw new RuntimeException("pic_order_cnt_type == 1 needs to be implemented");
                  }

                  if (var13.sps.pic_order_cnt_type == 2) {
                     this.pictureOrderCounts = Mp4Arrays.copyOfAndAppend(this.pictureOrderCounts, this.samples.size());
                  }
               }

               this.sdtp.add(var9);
               ++this.frameNrInGop;
               this.samples.add(var12);
               if (var6) {
                  this.stss.add(this.samples.size());
               }

               return;
            }

            var8 = getNalUnitHeader((ByteBuffer)var10.next());
            var2 = var8.nal_unit_type;
            var5 = var6;
            if (var2 == 1) {
               break;
            }

            var5 = var6;
            if (var2 == 2) {
               break;
            }

            var5 = var6;
            if (var2 == 3) {
               break;
            }

            var5 = var6;
            if (var2 == 4) {
               break;
            }

            if (var2 == 5) {
               var5 = true;
               break;
            }
         }

         var7 = var8;
         var6 = var5;
      }
   }

   public static H264NalUnitHeader getNalUnitHeader(ByteBuffer var0) {
      H264NalUnitHeader var2 = new H264NalUnitHeader();
      byte var1 = var0.get(0);
      var2.nal_ref_idc = var1 >> 5 & 3;
      var2.nal_unit_type = var1 & 31;
      return var2;
   }

   private void handlePPS(ByteBuffer var1) throws IOException {
      ByteBufferBackedInputStream var2 = new ByteBufferBackedInputStream(this, var1);
      var2.read();
      PictureParameterSet var5 = PictureParameterSet.read((InputStream)var2);
      if (this.firstPictureParameterSet == null) {
         this.firstPictureParameterSet = var5;
      }

      this.currentPictureParameterSet = var5;
      byte[] var4 = toArray((ByteBuffer)var1.rewind());
      byte[] var3 = (byte[])this.ppsIdToPpsBytes.get(var5.pic_parameter_set_id);
      if (var3 != null && !Arrays.equals(var3, var4)) {
         throw new RuntimeException("OMG - I got two SPS with same ID but different settings! (AVC3 is the solution)");
      } else {
         if (var3 == null) {
            this.pictureParameterRangeMap.put((Comparable)this.samples.size(), var4);
         }

         this.ppsIdToPpsBytes.put(var5.pic_parameter_set_id, var4);
         this.ppsIdToPps.put(var5.pic_parameter_set_id, var5);
      }
   }

   private void handleSPS(ByteBuffer var1) throws IOException {
      InputStream var2 = cleanBuffer(new ByteBufferBackedInputStream(this, var1));
      var2.read();
      SeqParameterSet var5 = SeqParameterSet.read(var2);
      if (this.firstSeqParameterSet == null) {
         this.firstSeqParameterSet = var5;
         this.configureFramerate();
      }

      this.currentSeqParameterSet = var5;
      byte[] var4 = toArray((ByteBuffer)var1.rewind());
      byte[] var3 = (byte[])this.spsIdToSpsBytes.get(var5.seq_parameter_set_id);
      if (var3 != null && !Arrays.equals(var3, var4)) {
         throw new RuntimeException("OMG - I got two SPS with same ID but different settings!");
      } else {
         if (var3 != null) {
            this.seqParameterRangeMap.put((Comparable)this.samples.size(), var4);
         }

         this.spsIdToSpsBytes.put(var5.seq_parameter_set_id, var4);
         this.spsIdToSps.put(var5.seq_parameter_set_id, var5);
      }
   }

   private void parse(AbstractH26XTrack.LookAhead var1) throws IOException {
      this.samples = new ArrayList();
      if (this.readSamples(var1)) {
         if (this.readVariables()) {
            this.sampleDescriptionBox = new SampleDescriptionBox();
            VisualSampleEntry var9 = new VisualSampleEntry("avc1");
            var9.setDataReferenceIndex(1);
            var9.setDepth(24);
            var9.setFrameCount(1);
            var9.setHorizresolution(72.0);
            var9.setVertresolution(72.0);
            var9.setWidth(this.width);
            var9.setHeight(this.height);
            var9.setCompressorname("AVC Coding");
            AvcConfigurationBox var8 = new AvcConfigurationBox();
            var8.setSequenceParameterSets(new ArrayList(this.spsIdToSpsBytes.values()));
            var8.setPictureParameterSets(new ArrayList(this.ppsIdToPpsBytes.values()));
            var8.setAvcLevelIndication(this.firstSeqParameterSet.level_idc);
            var8.setAvcProfileIndication(this.firstSeqParameterSet.profile_idc);
            var8.setBitDepthLumaMinus8(this.firstSeqParameterSet.bit_depth_luma_minus8);
            var8.setBitDepthChromaMinus8(this.firstSeqParameterSet.bit_depth_chroma_minus8);
            var8.setChromaFormat(this.firstSeqParameterSet.chroma_format_idc.getId());
            var8.setConfigurationVersion(1);
            var8.setLengthSizeMinusOne(3);
            boolean var7 = this.firstSeqParameterSet.constraint_set_0_flag;
            byte var6 = 0;
            short var2;
            if (var7) {
               var2 = 128;
            } else {
               var2 = 0;
            }

            byte var3;
            if (this.firstSeqParameterSet.constraint_set_1_flag) {
               var3 = 64;
            } else {
               var3 = 0;
            }

            byte var4;
            if (this.firstSeqParameterSet.constraint_set_2_flag) {
               var4 = 32;
            } else {
               var4 = 0;
            }

            byte var5;
            if (this.firstSeqParameterSet.constraint_set_3_flag) {
               var5 = 16;
            } else {
               var5 = 0;
            }

            if (this.firstSeqParameterSet.constraint_set_4_flag) {
               var6 = 8;
            }

            var8.setProfileCompatibility(var2 + var3 + var4 + var5 + var6 + (int)(this.firstSeqParameterSet.reserved_zero_2bits & 3L));
            var9.addBox(var8);
            this.sampleDescriptionBox.addBox(var9);
            this.trackMetaData.setCreationTime(new Date());
            this.trackMetaData.setModificationTime(new Date());
            this.trackMetaData.setLanguage(this.lang);
            this.trackMetaData.setTimescale(this.timescale);
            this.trackMetaData.setWidth((double)this.width);
            this.trackMetaData.setHeight((double)this.height);
         } else {
            throw new IOException();
         }
      } else {
         throw new IOException();
      }
   }

   private boolean readSamples(AbstractH26XTrack.LookAhead var1) throws IOException {
      ArrayList var4 = new ArrayList();
      H264TrackImpl$1FirstVclNalDetector var2 = null;

      while(true) {
         ByteBuffer var5 = this.findNextNal(var1);
         if (var5 != null) {
            H264NalUnitHeader var3 = getNalUnitHeader(var5);
            H264TrackImpl$1FirstVclNalDetector var7;
            switch (var3.nal_unit_type) {
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
                  var7 = new H264TrackImpl$1FirstVclNalDetector(this, var5, var3.nal_ref_idc, var3.nal_unit_type);
                  if (var2 != null && var2.isFirstInNew(var7)) {
                     LOG.finer("Wrapping up cause of first vcl nal is found");
                     this.createSample(var4);
                  }

                  var4.add((ByteBuffer)var5.rewind());
                  var2 = var7;
                  continue;
               case 6:
                  var7 = var2;
                  if (var2 != null) {
                     LOG.finer("Wrapping up cause of SEI after vcl marks new sample");
                     this.createSample(var4);
                     var7 = null;
                  }

                  this.seiMessage = new SEIMessage(this, cleanBuffer(new ByteBufferBackedInputStream(this, var5)), this.currentSeqParameterSet);
                  var4.add(var5);
                  var2 = var7;
                  continue;
               case 7:
                  var7 = var2;
                  if (var2 != null) {
                     LOG.finer("Wrapping up cause of SPS after vcl marks new sample");
                     this.createSample(var4);
                     var7 = null;
                  }

                  this.handleSPS((ByteBuffer)var5.rewind());
                  var2 = var7;
                  continue;
               case 8:
                  var7 = var2;
                  if (var2 != null) {
                     LOG.finer("Wrapping up cause of PPS after vcl marks new sample");
                     this.createSample(var4);
                     var7 = null;
                  }

                  this.handlePPS((ByteBuffer)var5.rewind());
                  var2 = var7;
                  continue;
               case 9:
                  var7 = var2;
                  if (var2 != null) {
                     LOG.finer("Wrapping up cause of AU after vcl marks new sample");
                     this.createSample(var4);
                     var7 = null;
                  }

                  var4.add(var5);
                  var2 = var7;
                  continue;
               case 10:
               case 11:
                  break;
               case 12:
               default:
                  Logger var8 = LOG;
                  StringBuilder var6 = new StringBuilder("Unknown NAL unit type: ");
                  var6.append(var3.nal_unit_type);
                  var8.warning(var6.toString());
                  continue;
               case 13:
                  throw new RuntimeException("Sequence parameter set extension is not yet handled. Needs TLC.");
            }
         }

         if (var4.size() > 0) {
            this.createSample(var4);
         }

         this.calcCtts();
         this.decodingTimes = new long[this.samples.size()];
         Arrays.fill(this.decodingTimes, (long)this.frametick);
         return true;
      }
   }

   private boolean readVariables() {
      this.width = (this.firstSeqParameterSet.pic_width_in_mbs_minus1 + 1) * 16;
      int var1;
      if (this.firstSeqParameterSet.frame_mbs_only_flag) {
         var1 = 1;
      } else {
         var1 = 2;
      }

      this.height = (this.firstSeqParameterSet.pic_height_in_map_units_minus1 + 1) * 16 * var1;
      if (this.firstSeqParameterSet.frame_cropping_flag) {
         int var2 = 0;
         if (!this.firstSeqParameterSet.residual_color_transform_flag) {
            var2 = this.firstSeqParameterSet.chroma_format_idc.getId();
         }

         if (var2 != 0) {
            var2 = this.firstSeqParameterSet.chroma_format_idc.getSubWidth();
            var1 *= this.firstSeqParameterSet.chroma_format_idc.getSubHeight();
         } else {
            var2 = 1;
         }

         this.width -= var2 * (this.firstSeqParameterSet.frame_crop_left_offset + this.firstSeqParameterSet.frame_crop_right_offset);
         this.height -= var1 * (this.firstSeqParameterSet.frame_crop_top_offset + this.firstSeqParameterSet.frame_crop_bottom_offset);
      }

      return true;
   }

   public void calcCtts() {
      int var4 = -1;
      int var3 = 0;

      int var1;
      for(int var2 = 0; var3 < this.pictureOrderCounts.length; ++var2) {
         int var8 = Integer.MAX_VALUE;
         var1 = Math.max(0, var3 - 128);

         int var5;
         int var6;
         int[] var9;
         for(var5 = 0; var1 < Math.min(this.pictureOrderCounts.length, var3 + 128); var5 = var6) {
            var9 = this.pictureOrderCounts;
            int var7 = var8;
            var6 = var5;
            if (var9[var1] > var4) {
               var7 = var8;
               var6 = var5;
               if (var9[var1] < var8) {
                  var7 = var9[var1];
                  var6 = var1;
               }
            }

            ++var1;
            var8 = var7;
         }

         var9 = this.pictureOrderCounts;
         var4 = var9[var5];
         var9[var5] = var2;
         ++var3;
      }

      for(var1 = 0; var1 < this.pictureOrderCounts.length; ++var1) {
         this.ctts.add(new CompositionTimeToSample.Entry(1, this.pictureOrderCounts[var1] - var1));
      }

      this.pictureOrderCounts = new int[0];
   }

   public String getHandler() {
      return "vide";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public class ByteBufferBackedInputStream extends InputStream {
      private final ByteBuffer buf;
      final H264TrackImpl this$0;

      public ByteBufferBackedInputStream(H264TrackImpl var1, ByteBuffer var2) {
         this.this$0 = var1;
         this.buf = var2.duplicate();
      }

      public int read() throws IOException {
         return !this.buf.hasRemaining() ? -1 : this.buf.get() & 255;
      }

      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (!this.buf.hasRemaining()) {
            return -1;
         } else {
            var3 = Math.min(var3, this.buf.remaining());
            this.buf.get(var1, var2, var3);
            return var3;
         }
      }
   }

   public class SEIMessage {
      boolean clock_timestamp_flag;
      int cnt_dropped_flag;
      int counting_type;
      int cpb_removal_delay;
      int ct_type;
      int discontinuity_flag;
      int dpb_removal_delay;
      int full_timestamp_flag;
      int hours_value;
      int minutes_value;
      int n_frames;
      int nuit_field_based_flag;
      int payloadSize;
      int payloadType;
      int pic_struct;
      boolean removal_delay_flag;
      int seconds_value;
      SeqParameterSet sps;
      final H264TrackImpl this$0;
      int time_offset;
      int time_offset_length;

      public SEIMessage(H264TrackImpl var1, InputStream var2, SeqParameterSet var3) throws IOException {
         this.this$0 = var1;
         this.payloadType = 0;
         this.payloadSize = 0;
         this.sps = var3;
         var2.read();
         int var6 = var2.available();

         for(int var4 = 0; var4 < var6; H264TrackImpl.LOG.fine(this.toString())) {
            this.payloadType = 0;
            this.payloadSize = 0;
            int var5 = var2.read();
            ++var4;

            while(var5 == 255) {
               this.payloadType += var5;
               var5 = var2.read();
               ++var4;
            }

            this.payloadType += var5;
            var5 = var2.read();
            ++var4;

            while(var5 == 255) {
               this.payloadSize += var5;
               var5 = var2.read();
               ++var4;
            }

            var5 += this.payloadSize;
            this.payloadSize = var5;
            if (var6 - var4 >= var5) {
               if (this.payloadType != 1) {
                  for(var5 = 0; var5 < this.payloadSize; ++var5) {
                     var2.read();
                     ++var4;
                  }
               } else if (var3.vuiParams != null && (var3.vuiParams.nalHRDParams != null || var3.vuiParams.vclHRDParams != null || var3.vuiParams.pic_struct_present_flag)) {
                  byte[] var10 = new byte[this.payloadSize];
                  var2.read(var10);
                  int var7 = var4 + this.payloadSize;
                  CAVLCReader var9 = new CAVLCReader(new ByteArrayInputStream(var10));
                  if (var3.vuiParams.nalHRDParams == null && var3.vuiParams.vclHRDParams == null) {
                     this.removal_delay_flag = false;
                  } else {
                     this.removal_delay_flag = true;
                     this.cpb_removal_delay = var9.readU(var3.vuiParams.nalHRDParams.cpb_removal_delay_length_minus1 + 1, "SEI: cpb_removal_delay");
                     this.dpb_removal_delay = var9.readU(var3.vuiParams.nalHRDParams.dpb_output_delay_length_minus1 + 1, "SEI: dpb_removal_delay");
                  }

                  var4 = var7;
                  if (var3.vuiParams.pic_struct_present_flag) {
                     var4 = var9.readU(4, "SEI: pic_struct");
                     this.pic_struct = var4;
                     byte var12;
                     switch (var4) {
                        case 3:
                        case 4:
                        case 7:
                           var12 = 2;
                           break;
                        case 5:
                        case 6:
                        case 8:
                           var12 = 3;
                           break;
                        default:
                           var12 = 1;
                     }

                     for(var5 = 0; var5 < var12; ++var5) {
                        StringBuilder var11 = new StringBuilder("pic_timing SEI: clock_timestamp_flag[");
                        var11.append(var5);
                        var11.append("]");
                        boolean var8 = var9.readBool(var11.toString());
                        this.clock_timestamp_flag = var8;
                        if (var8) {
                           this.ct_type = var9.readU(2, "pic_timing SEI: ct_type");
                           this.nuit_field_based_flag = var9.readU(1, "pic_timing SEI: nuit_field_based_flag");
                           this.counting_type = var9.readU(5, "pic_timing SEI: counting_type");
                           this.full_timestamp_flag = var9.readU(1, "pic_timing SEI: full_timestamp_flag");
                           this.discontinuity_flag = var9.readU(1, "pic_timing SEI: discontinuity_flag");
                           this.cnt_dropped_flag = var9.readU(1, "pic_timing SEI: cnt_dropped_flag");
                           this.n_frames = var9.readU(8, "pic_timing SEI: n_frames");
                           if (this.full_timestamp_flag == 1) {
                              this.seconds_value = var9.readU(6, "pic_timing SEI: seconds_value");
                              this.minutes_value = var9.readU(6, "pic_timing SEI: minutes_value");
                              this.hours_value = var9.readU(5, "pic_timing SEI: hours_value");
                           } else if (var9.readBool("pic_timing SEI: seconds_flag")) {
                              this.seconds_value = var9.readU(6, "pic_timing SEI: seconds_value");
                              if (var9.readBool("pic_timing SEI: minutes_flag")) {
                                 this.minutes_value = var9.readU(6, "pic_timing SEI: minutes_value");
                                 if (var9.readBool("pic_timing SEI: hours_flag")) {
                                    this.hours_value = var9.readU(5, "pic_timing SEI: hours_value");
                                 }
                              }
                           }

                           if (var3.vuiParams.nalHRDParams != null) {
                              this.time_offset_length = var3.vuiParams.nalHRDParams.time_offset_length;
                           } else if (var3.vuiParams.vclHRDParams != null) {
                              this.time_offset_length = var3.vuiParams.vclHRDParams.time_offset_length;
                           } else {
                              this.time_offset_length = 24;
                           }

                           this.time_offset = var9.readU(24, "pic_timing SEI: time_offset");
                        }
                     }

                     var4 = var7;
                  }
               } else {
                  for(var5 = 0; var5 < this.payloadSize; ++var5) {
                     var2.read();
                     ++var4;
                  }
               }
            } else {
               var4 = var6;
            }
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("SEIMessage{payloadType=");
         var1.append(this.payloadType);
         var1.append(", payloadSize=");
         var1.append(this.payloadSize);
         String var3 = var1.toString();
         String var4 = var3;
         if (this.payloadType == 1) {
            String var2;
            label17: {
               if (this.sps.vuiParams.nalHRDParams == null) {
                  var2 = var3;
                  if (this.sps.vuiParams.vclHRDParams == null) {
                     break label17;
                  }
               }

               var1 = new StringBuilder(String.valueOf(var3));
               var1.append(", cpb_removal_delay=");
               var1.append(this.cpb_removal_delay);
               var1.append(", dpb_removal_delay=");
               var1.append(this.dpb_removal_delay);
               var2 = var1.toString();
            }

            var4 = var2;
            if (this.sps.vuiParams.pic_struct_present_flag) {
               var1 = new StringBuilder(String.valueOf(var2));
               var1.append(", pic_struct=");
               var1.append(this.pic_struct);
               var2 = var1.toString();
               var4 = var2;
               if (this.clock_timestamp_flag) {
                  var1 = new StringBuilder(String.valueOf(var2));
                  var1.append(", ct_type=");
                  var1.append(this.ct_type);
                  var1.append(", nuit_field_based_flag=");
                  var1.append(this.nuit_field_based_flag);
                  var1.append(", counting_type=");
                  var1.append(this.counting_type);
                  var1.append(", full_timestamp_flag=");
                  var1.append(this.full_timestamp_flag);
                  var1.append(", discontinuity_flag=");
                  var1.append(this.discontinuity_flag);
                  var1.append(", cnt_dropped_flag=");
                  var1.append(this.cnt_dropped_flag);
                  var1.append(", n_frames=");
                  var1.append(this.n_frames);
                  var1.append(", seconds_value=");
                  var1.append(this.seconds_value);
                  var1.append(", minutes_value=");
                  var1.append(this.minutes_value);
                  var1.append(", hours_value=");
                  var1.append(this.hours_value);
                  var1.append(", time_offset_length=");
                  var1.append(this.time_offset_length);
                  var1.append(", time_offset=");
                  var1.append(this.time_offset);
                  var4 = var1.toString();
               }
            }
         }

         var1 = new StringBuilder(String.valueOf(var4));
         var1.append('}');
         return var1.toString();
      }
   }
}
