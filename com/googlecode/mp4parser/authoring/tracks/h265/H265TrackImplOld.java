package com.googlecode.mp4parser.authoring.tracks.h265;

import com.coremedia.iso.IsoTypeReader;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

public class H265TrackImplOld {
   public static final int AUD_NUT = 35;
   private static final int BLA_N_LP = 18;
   private static final int BLA_W_LP = 16;
   private static final int BLA_W_RADL = 17;
   private static final long BUFFER = 1048576L;
   private static final int CRA_NUT = 21;
   private static final int IDR_N_LP = 20;
   private static final int IDR_W_RADL = 19;
   public static final int PPS_NUT = 34;
   public static final int PREFIX_SEI_NUT = 39;
   private static final int RADL_N = 6;
   private static final int RADL_R = 7;
   private static final int RASL_N = 8;
   private static final int RASL_R = 9;
   public static final int RSV_NVCL41 = 41;
   public static final int RSV_NVCL42 = 42;
   public static final int RSV_NVCL43 = 43;
   public static final int RSV_NVCL44 = 44;
   public static final int SPS_NUT = 33;
   private static final int STSA_N = 4;
   private static final int STSA_R = 5;
   private static final int TRAIL_N = 0;
   private static final int TRAIL_R = 1;
   private static final int TSA_N = 2;
   private static final int TSA_R = 3;
   public static final int UNSPEC48 = 48;
   public static final int UNSPEC49 = 49;
   public static final int UNSPEC50 = 50;
   public static final int UNSPEC51 = 51;
   public static final int UNSPEC52 = 52;
   public static final int UNSPEC53 = 53;
   public static final int UNSPEC54 = 54;
   public static final int UNSPEC55 = 55;
   public static final int VPS_NUT = 32;
   LinkedHashMap<Long, ByteBuffer> pictureParamterSets = new LinkedHashMap();
   List<Sample> samples = new ArrayList();
   LinkedHashMap<Long, ByteBuffer> sequenceParamterSets = new LinkedHashMap();
   List<Long> syncSamples = new ArrayList();
   LinkedHashMap<Long, ByteBuffer> videoParamterSets = new LinkedHashMap();

   public H265TrackImplOld(DataSource var1) throws IOException {
      LookAhead var8 = new LookAhead(this, var1);
      ArrayList var12 = new ArrayList();
      long var5 = 1L;
      int var2 = 0;

      while(true) {
         ByteBuffer var7 = this.findNextNal(var8);
         if (var7 == null) {
            System.err.println("");
            HevcDecoderConfigurationRecord var13 = new HevcDecoderConfigurationRecord();
            var13.setArrays(this.getArrays());
            var13.setAvgFrameRate(0);
            return;
         }

         NalUnitHeader var9 = this.getNalUnitHeader(var7);
         switch (var9.nalUnitType) {
            case 32:
               this.videoParamterSets.put(var5, var7);
               break;
            case 33:
               this.sequenceParamterSets.put(var5, var7);
               break;
            case 34:
               this.pictureParamterSets.put(var5, var7);
         }

         if (var9.nalUnitType < 32) {
            var2 = var9.nalUnitType;
         }

         long var3 = var5;
         if (this.isFirstOfAU(var9.nalUnitType, var7, var12)) {
            var3 = var5;
            if (!var12.isEmpty()) {
               System.err.println("##########################");
               Iterator var10 = var12.iterator();

               while(var10.hasNext()) {
                  ByteBuffer var14 = (ByteBuffer)var10.next();
                  NalUnitHeader var11 = this.getNalUnitHeader(var14);
                  System.err.println(String.format("type: %3d - layer: %3d - tempId: %3d - size: %3d", var11.nalUnitType, var11.nuhLayerId, var11.nuhTemporalIdPlusOne, var14.limit()));
               }

               System.err.println("                          ##########################");
               this.samples.add(this.createSample(var12));
               var12.clear();
               var3 = var5 + 1L;
            }
         }

         var12.add(var7);
         if (var2 >= 16 && var2 <= 21) {
            this.syncSamples.add(var3);
         }

         var5 = var3;
      }
   }

   private ByteBuffer findNextNal(LookAhead var1) throws IOException {
      while(true) {
         boolean var10001;
         label39: {
            try {
               if (!var1.nextThreeEquals001()) {
                  break label39;
               }

               var1.discardNext3AndMarkStart();
            } catch (EOFException var5) {
               var10001 = false;
               break;
            }

            while(true) {
               try {
                  if (var1.nextThreeEquals000or001orEof()) {
                     return var1.getNal();
                  }
               } catch (EOFException var3) {
                  var10001 = false;
                  return null;
               }

               try {
                  var1.discardByte();
               } catch (EOFException var2) {
                  var10001 = false;
                  return null;
               }
            }
         }

         try {
            var1.discardByte();
         } catch (EOFException var4) {
            var10001 = false;
            break;
         }
      }

      return null;
   }

   private List<HevcDecoderConfigurationRecord.Array> getArrays() {
      HevcDecoderConfigurationRecord.Array var1 = new HevcDecoderConfigurationRecord.Array();
      var1.array_completeness = true;
      var1.nal_unit_type = 32;
      var1.nalUnits = new ArrayList();
      Iterator var2 = this.videoParamterSets.values().iterator();

      byte[] var3;
      while(var2.hasNext()) {
         ByteBuffer var4 = (ByteBuffer)var2.next();
         var3 = new byte[var4.limit()];
         var4.position(0);
         var4.get(var3);
         var1.nalUnits.add(var3);
      }

      HevcDecoderConfigurationRecord.Array var7 = new HevcDecoderConfigurationRecord.Array();
      var7.array_completeness = true;
      var7.nal_unit_type = 33;
      var7.nalUnits = new ArrayList();
      Iterator var8 = this.sequenceParamterSets.values().iterator();

      while(var8.hasNext()) {
         ByteBuffer var5 = (ByteBuffer)var8.next();
         var3 = new byte[var5.limit()];
         var5.position(0);
         var5.get(var3);
         var7.nalUnits.add(var3);
      }

      HevcDecoderConfigurationRecord.Array var9 = new HevcDecoderConfigurationRecord.Array();
      var9.array_completeness = true;
      var9.nal_unit_type = 33;
      var9.nalUnits = new ArrayList();
      Iterator var10 = this.pictureParamterSets.values().iterator();

      while(var10.hasNext()) {
         ByteBuffer var6 = (ByteBuffer)var10.next();
         var3 = new byte[var6.limit()];
         var6.position(0);
         var6.get(var3);
         var9.nalUnits.add(var3);
      }

      return Arrays.asList(var1, var7, var9);
   }

   private void hrd_parameters(boolean var1, int var2, CAVLCReader var3) throws IOException {
      int var4;
      boolean var5;
      boolean var7;
      label59: {
         var4 = 0;
         if (var1) {
            label57: {
               boolean var6 = var3.readBool("nal_hrd_parameters_present_flag");
               var7 = var3.readBool("vcl_hrd_parameters_present_flag");
               if (!var6) {
                  var1 = var7;
                  var5 = var6;
                  if (!var7) {
                     break label57;
                  }
               }

               var5 = var3.readBool("sub_pic_hrd_params_present_flag");
               if (var5) {
                  var3.readU(8, "tick_divisor_minus2");
                  var3.readU(5, "du_cpb_removal_delay_increment_length_minus1");
                  var3.readBool("sub_pic_cpb_params_in_pic_timing_sei_flag");
                  var3.readU(5, "dpb_output_delay_du_length_minus1");
               }

               var3.readU(4, "bit_rate_scale");
               var3.readU(4, "cpb_size_scale");
               if (var5) {
                  var3.readU(4, "cpb_size_du_scale");
               }

               var3.readU(5, "initial_cpb_removal_delay_length_minus1");
               var3.readU(5, "au_cpb_removal_delay_length_minus1");
               var3.readU(5, "dpb_output_delay_length_minus1");
               var1 = var7;
               var7 = var5;
               var5 = var6;
               break label59;
            }
         } else {
            var5 = false;
            var1 = false;
         }

         var7 = false;
      }

      boolean[] var10 = new boolean[var2];
      boolean[] var12 = new boolean[var2];
      boolean[] var11 = new boolean[var2];
      int[] var9 = new int[var2];

      for(int[] var8 = new int[var2]; var4 <= var2; ++var4) {
         StringBuilder var13 = new StringBuilder("fixed_pic_rate_general_flag[");
         var13.append(var4);
         var13.append("]");
         var10[var4] = var3.readBool(var13.toString());
         if (!var10[var4]) {
            var13 = new StringBuilder("fixed_pic_rate_within_cvs_flag[");
            var13.append(var4);
            var13.append("]");
            var12[var4] = var3.readBool(var13.toString());
         }

         if (var12[var4]) {
            var13 = new StringBuilder("elemental_duration_in_tc_minus1[");
            var13.append(var4);
            var13.append("]");
            var8[var4] = var3.readUE(var13.toString());
         } else {
            var13 = new StringBuilder("low_delay_hrd_flag[");
            var13.append(var4);
            var13.append("]");
            var11[var4] = var3.readBool(var13.toString());
         }

         if (!var11[var4]) {
            var13 = new StringBuilder("cpb_cnt_minus1[");
            var13.append(var4);
            var13.append("]");
            var9[var4] = var3.readUE(var13.toString());
         }

         if (var5) {
            this.sub_layer_hrd_parameters(var4, var9[var4], var7, var3);
         }

         if (var1) {
            this.sub_layer_hrd_parameters(var4, var9[var4], var7, var3);
         }
      }

   }

   public static void main(String[] var0) throws IOException {
      new H265TrackImplOld(new FileDataSourceImpl("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
   }

   protected Sample createSample(List<ByteBuffer> var1) {
      byte[] var4 = new byte[var1.size() * 4];
      ByteBuffer var6 = ByteBuffer.wrap(var4);
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         var6.putInt(((ByteBuffer)var5.next()).remaining());
      }

      ByteBuffer[] var7 = new ByteBuffer[var1.size() * 2];

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         int var3 = var2 * 2;
         var7[var3] = ByteBuffer.wrap(var4, var2 * 4, 4);
         var7[var3 + 1] = (ByteBuffer)var1.get(var2);
      }

      return new SampleImpl(var7);
   }

   public int getFrameRate(ByteBuffer var1) throws IOException {
      CAVLCReader var12 = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer)var1.position(0))));
      var12.readU(4, "vps_parameter_set_id");
      var12.readU(2, "vps_reserved_three_2bits");
      var12.readU(6, "vps_max_layers_minus1");
      int var2 = var12.readU(3, "vps_max_sub_layers_minus1");
      var12.readBool("vps_temporal_id_nesting_flag");
      var12.readU(16, "vps_reserved_0xffff_16bits");
      this.profile_tier_level(var2, var12);
      boolean var7 = var12.readBool("vps_sub_layer_ordering_info_present_flag");
      int var3;
      if (var7) {
         var3 = 0;
      } else {
         var3 = var2;
      }

      int[] var8 = new int[var3];
      if (var7) {
         var3 = 0;
      } else {
         var3 = var2;
      }

      int[] var9 = new int[var3];
      if (var7) {
         var3 = 0;
      } else {
         var3 = var2;
      }

      int[] var10 = new int[var3];
      if (var7) {
         var3 = 0;
      } else {
         var3 = var2;
      }

      while(var3 <= var2) {
         StringBuilder var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var3);
         var11.append("]");
         var8[var3] = var12.readUE(var11.toString());
         var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var3);
         var11.append("]");
         var9[var3] = var12.readUE(var11.toString());
         var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var3);
         var11.append("]");
         var10[var3] = var12.readUE(var11.toString());
         ++var3;
      }

      int var5 = var12.readU(6, "vps_max_layer_id");
      int var6 = var12.readUE("vps_num_layer_sets_minus1");
      boolean[][] var14 = new boolean[var6][var5];

      int var4;
      boolean[] var13;
      StringBuilder var15;
      for(var3 = 1; var3 <= var6; ++var3) {
         for(var4 = 0; var4 <= var5; ++var4) {
            var13 = var14[var3];
            var15 = new StringBuilder("layer_id_included_flag[");
            var15.append(var3);
            var15.append("][");
            var15.append(var4);
            var15.append("]");
            var13[var4] = var12.readBool(var15.toString());
         }
      }

      if (var12.readBool("vps_timing_info_present_flag")) {
         var12.readU(32, "vps_num_units_in_tick");
         var12.readU(32, "vps_time_scale");
         if (var12.readBool("vps_poc_proportional_to_timing_flag")) {
            var12.readUE("vps_num_ticks_poc_diff_one_minus1");
         }

         var4 = var12.readUE("vps_num_hrd_parameters");
         var9 = new int[var4];
         var13 = new boolean[var4];

         for(var3 = 0; var3 < var4; ++var3) {
            var15 = new StringBuilder("hrd_layer_set_idx[");
            var15.append(var3);
            var15.append("]");
            var9[var3] = var12.readUE(var15.toString());
            if (var3 > 0) {
               var15 = new StringBuilder("cprms_present_flag[");
               var15.append(var3);
               var15.append("]");
               var13[var3] = var12.readBool(var15.toString());
            } else {
               var13[0] = true;
            }

            this.hrd_parameters(var13[var3], var2, var12);
         }
      }

      if (var12.readBool("vps_extension_flag")) {
         while(var12.moreRBSPData()) {
            var12.readBool("vps_extension_data_flag");
         }
      }

      var12.readTrailingBits();
      return 0;
   }

   public NalUnitHeader getNalUnitHeader(ByteBuffer var1) {
      var1.position(0);
      int var2 = IsoTypeReader.readUInt16(var1);
      NalUnitHeader var3 = new NalUnitHeader();
      var3.forbiddenZeroFlag = ('耀' & var2) >> 15;
      var3.nalUnitType = (var2 & 32256) >> 9;
      var3.nuhLayerId = (var2 & 504) >> 3;
      var3.nuhTemporalIdPlusOne = var2 & 7;
      return var3;
   }

   boolean isFirstOfAU(int var1, ByteBuffer var2, List<ByteBuffer> var3) {
      if (var3.isEmpty()) {
         return true;
      } else {
         boolean var4;
         if (this.getNalUnitHeader((ByteBuffer)var3.get(var3.size() - 1)).nalUnitType <= 31) {
            var4 = true;
         } else {
            var4 = false;
         }

         switch (var1) {
            case 32:
            case 33:
            case 34:
            case 35:
            case 39:
            case 41:
            case 42:
            case 43:
            case 44:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
               if (var4) {
                  return true;
               }
            case 36:
            case 37:
            case 38:
            case 40:
            case 45:
            case 46:
            case 47:
            default:
               switch (var1) {
                  default:
                     switch (var1) {
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                           break;
                        default:
                           return false;
                     }
                  case 0:
                  case 1:
                  case 2:
                  case 3:
                  case 4:
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                  case 9:
                     byte[] var5 = new byte[50];
                     var2.position(0);
                     var2.get(var5);
                     var2.position(2);
                     var1 = IsoTypeReader.readUInt8(var2);
                     return var4 && (var1 & 128) > 0;
               }
         }
      }
   }

   public void profile_tier_level(int var1, CAVLCReader var2) throws IOException {
      var2.readU(2, "general_profile_space ");
      var2.readBool("general_tier_flag");
      var2.readU(5, "general_profile_idc");
      boolean[] var6 = new boolean[32];

      int var3;
      StringBuilder var5;
      for(var3 = 0; var3 < 32; ++var3) {
         var5 = new StringBuilder("general_profile_compatibility_flag[");
         var5.append(var3);
         var5.append("]");
         var6[var3] = var2.readBool(var5.toString());
      }

      var2.readBool("general_progressive_source_flag");
      var2.readBool("general_interlaced_source_flag");
      var2.readBool("general_non_packed_constraint_flag");
      var2.readBool("general_frame_only_constraint_flag");
      var2.readU(44, "general_reserved_zero_44bits");
      var2.readU(8, "general_level_idc");
      boolean[] var7 = new boolean[var1];
      boolean[] var8 = new boolean[var1];

      for(var3 = 0; var3 < var1; ++var3) {
         var5 = new StringBuilder("sub_layer_profile_present_flag[");
         var5.append(var3);
         var5.append("]");
         var7[var3] = var2.readBool(var5.toString());
         var5 = new StringBuilder("sub_layer_level_present_flag[");
         var5.append(var3);
         var5.append("]");
         var8[var3] = var2.readBool(var5.toString());
      }

      if (var1 > 0) {
         for(var3 = var1; var3 < 8; ++var3) {
            var2.readU(2, "reserved_zero_2bits");
         }
      }

      int[] var11 = new int[var1];
      boolean[] var12 = new boolean[var1];
      int[] var9 = new int[var1];
      boolean[][] var10 = new boolean[var1][32];
      boolean[] var18 = new boolean[var1];
      boolean[] var16 = new boolean[var1];
      boolean[] var13 = new boolean[var1];
      boolean[] var15 = new boolean[var1];
      int[] var14 = new int[var1];

      for(var3 = 0; var3 < var1; var18 = var6) {
         var6 = var18;
         if (var7[var3]) {
            StringBuilder var19 = new StringBuilder("sub_layer_profile_space[");
            var19.append(var3);
            var19.append("]");
            var11[var3] = var2.readU(2, var19.toString());
            var19 = new StringBuilder("sub_layer_tier_flag[");
            var19.append(var3);
            var19.append("]");
            var12[var3] = var2.readBool(var19.toString());
            var19 = new StringBuilder("sub_layer_profile_idc[");
            var19.append(var3);
            var19.append("]");
            var9[var3] = var2.readU(5, var19.toString());

            for(int var4 = 0; var4 < 32; ++var4) {
               boolean[] var17 = var10[var3];
               var19 = new StringBuilder("sub_layer_profile_compatibility_flag[");
               var19.append(var3);
               var19.append("][");
               var19.append(var4);
               var19.append("]");
               var17[var4] = var2.readBool(var19.toString());
            }

            var19 = new StringBuilder("sub_layer_progressive_source_flag[");
            var19.append(var3);
            var19.append("]");
            var18[var3] = var2.readBool(var19.toString());
            var19 = new StringBuilder("sub_layer_interlaced_source_flag[");
            var19.append(var3);
            var19.append("]");
            var16[var3] = var2.readBool(var19.toString());
            var19 = new StringBuilder("sub_layer_non_packed_constraint_flag[");
            var19.append(var3);
            var19.append("]");
            var13[var3] = var2.readBool(var19.toString());
            var19 = new StringBuilder("sub_layer_frame_only_constraint_flag[");
            var19.append(var3);
            var19.append("]");
            var15[var3] = var2.readBool(var19.toString());
            var2.readNBit(44, "reserved");
            var6 = var18;
         }

         if (var8[var3]) {
            var14[var3] = var2.readU(8, "sub_layer_level_idc");
         }

         ++var3;
      }

   }

   void sub_layer_hrd_parameters(int var1, int var2, boolean var3, CAVLCReader var4) throws IOException {
      int[] var8 = new int[var2];
      int[] var9 = new int[var2];
      int[] var7 = new int[var2];
      int[] var5 = new int[var2];
      boolean[] var6 = new boolean[var2];

      for(var1 = 0; var1 <= var2; ++var1) {
         StringBuilder var10 = new StringBuilder("bit_rate_value_minus1[");
         var10.append(var1);
         var10.append("]");
         var8[var1] = var4.readUE(var10.toString());
         var10 = new StringBuilder("cpb_size_value_minus1[");
         var10.append(var1);
         var10.append("]");
         var9[var1] = var4.readUE(var10.toString());
         if (var3) {
            var10 = new StringBuilder("cpb_size_du_value_minus1[");
            var10.append(var1);
            var10.append("]");
            var7[var1] = var4.readUE(var10.toString());
            var10 = new StringBuilder("bit_rate_du_value_minus1[");
            var10.append(var1);
            var10.append("]");
            var5[var1] = var4.readUE(var10.toString());
         }

         var10 = new StringBuilder("cbr_flag[");
         var10.append(var1);
         var10.append("]");
         var6[var1] = var4.readBool(var10.toString());
      }

   }

   class LookAhead {
      ByteBuffer buffer;
      long bufferStartPos;
      DataSource dataSource;
      int inBufferPos;
      long start;
      final H265TrackImplOld this$0;

      LookAhead(H265TrackImplOld var1, DataSource var2) throws IOException {
         this.this$0 = var1;
         this.bufferStartPos = 0L;
         this.inBufferPos = 0;
         this.dataSource = var2;
         this.fillBuffer();
      }

      void discardByte() {
         ++this.inBufferPos;
      }

      void discardNext3AndMarkStart() {
         int var1 = this.inBufferPos + 3;
         this.inBufferPos = var1;
         this.start = this.bufferStartPos + (long)var1;
      }

      public void fillBuffer() throws IOException {
         DataSource var1 = this.dataSource;
         this.buffer = var1.map(this.bufferStartPos, Math.min(var1.size() - this.bufferStartPos, 1048576L));
      }

      public ByteBuffer getNal() {
         long var1 = this.start;
         long var3 = this.bufferStartPos;
         if (var1 >= var3) {
            this.buffer.position((int)(var1 - var3));
            ByteBuffer var6 = this.buffer.slice();
            var6.limit((int)((long)this.inBufferPos - (this.start - this.bufferStartPos)));
            ByteBuffer var5 = (ByteBuffer)var6;
            return var6;
         } else {
            throw new RuntimeException("damn! NAL exceeds buffer");
         }
      }

      boolean nextThreeEquals000or001orEof() throws IOException {
         int var1 = this.buffer.limit();
         int var2 = this.inBufferPos;
         if (var1 - var2 < 3) {
            if (this.bufferStartPos + (long)var2 + 3L > this.dataSource.size()) {
               return this.bufferStartPos + (long)this.inBufferPos == this.dataSource.size();
            } else {
               this.bufferStartPos = this.start;
               this.inBufferPos = 0;
               this.fillBuffer();
               return this.nextThreeEquals000or001orEof();
            }
         } else {
            return this.buffer.get(var2) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && (this.buffer.get(this.inBufferPos + 2) == 0 || this.buffer.get(this.inBufferPos + 2) == 1);
         }
      }

      boolean nextThreeEquals001() throws IOException {
         int var1 = this.buffer.limit();
         int var2 = this.inBufferPos;
         if (var1 - var2 >= 3) {
            return this.buffer.get(var2) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && this.buffer.get(this.inBufferPos + 2) == 1;
         } else if (this.bufferStartPos + (long)var2 == this.dataSource.size()) {
            throw new EOFException();
         } else {
            throw new RuntimeException("buffer repositioning require");
         }
      }
   }

   public static class NalUnitHeader {
      int forbiddenZeroFlag;
      int nalUnitType;
      int nuhLayerId;
      int nuhTemporalIdPlusOne;
   }

   public static enum PARSE_STATE {
      AUD_SEI_SLICE;

      private static final PARSE_STATE[] ENUM$VALUES;
      SEI_SLICE,
      SLICE_OES_EOB;

      static {
         PARSE_STATE var0 = new PARSE_STATE("AUD_SEI_SLICE", 0);
         AUD_SEI_SLICE = var0;
         PARSE_STATE var1 = new PARSE_STATE("SEI_SLICE", 1);
         SEI_SLICE = var1;
         PARSE_STATE var2 = new PARSE_STATE("SLICE_OES_EOB", 2);
         SLICE_OES_EOB = var2;
         ENUM$VALUES = new PARSE_STATE[]{var0, var1, var2};
      }
   }
}
