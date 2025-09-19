package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class SeqParameterSet extends BitstreamElement {
   public int bit_depth_chroma_minus8;
   public int bit_depth_luma_minus8;
   public ChromaFormat chroma_format_idc;
   public boolean constraint_set_0_flag;
   public boolean constraint_set_1_flag;
   public boolean constraint_set_2_flag;
   public boolean constraint_set_3_flag;
   public boolean constraint_set_4_flag;
   public boolean constraint_set_5_flag;
   public boolean delta_pic_order_always_zero_flag;
   public boolean direct_8x8_inference_flag;
   public boolean entropy_coding_mode_flag;
   public boolean field_pic_flag;
   public int frame_crop_bottom_offset;
   public int frame_crop_left_offset;
   public int frame_crop_right_offset;
   public int frame_crop_top_offset;
   public boolean frame_cropping_flag;
   public boolean frame_mbs_only_flag;
   public boolean gaps_in_frame_num_value_allowed_flag;
   public int level_idc;
   public int log2_max_frame_num_minus4;
   public int log2_max_pic_order_cnt_lsb_minus4;
   public boolean mb_adaptive_frame_field_flag;
   public int num_ref_frames;
   public int num_ref_frames_in_pic_order_cnt_cycle;
   public int[] offsetForRefFrame;
   public int offset_for_non_ref_pic;
   public int offset_for_top_to_bottom_field;
   public int pic_height_in_map_units_minus1;
   public int pic_order_cnt_type;
   public int pic_width_in_mbs_minus1;
   public int profile_idc;
   public boolean qpprime_y_zero_transform_bypass_flag;
   public long reserved_zero_2bits;
   public boolean residual_color_transform_flag;
   public ScalingMatrix scalingMatrix;
   public int seq_parameter_set_id;
   public VUIParameters vuiParams;
   public int weighted_bipred_idc;
   public boolean weighted_pred_flag;

   private static VUIParameters ReadVUIParameters(CAVLCReader var0) throws IOException {
      VUIParameters var3 = new VUIParameters();
      var3.aspect_ratio_info_present_flag = var0.readBool("VUI: aspect_ratio_info_present_flag");
      if (var3.aspect_ratio_info_present_flag) {
         var3.aspect_ratio = AspectRatio.fromValue((int)var0.readNBit(8, "VUI: aspect_ratio"));
         if (var3.aspect_ratio == AspectRatio.Extended_SAR) {
            var3.sar_width = (int)var0.readNBit(16, "VUI: sar_width");
            var3.sar_height = (int)var0.readNBit(16, "VUI: sar_height");
         }
      }

      var3.overscan_info_present_flag = var0.readBool("VUI: overscan_info_present_flag");
      if (var3.overscan_info_present_flag) {
         var3.overscan_appropriate_flag = var0.readBool("VUI: overscan_appropriate_flag");
      }

      var3.video_signal_type_present_flag = var0.readBool("VUI: video_signal_type_present_flag");
      if (var3.video_signal_type_present_flag) {
         var3.video_format = (int)var0.readNBit(3, "VUI: video_format");
         var3.video_full_range_flag = var0.readBool("VUI: video_full_range_flag");
         var3.colour_description_present_flag = var0.readBool("VUI: colour_description_present_flag");
         if (var3.colour_description_present_flag) {
            var3.colour_primaries = (int)var0.readNBit(8, "VUI: colour_primaries");
            var3.transfer_characteristics = (int)var0.readNBit(8, "VUI: transfer_characteristics");
            var3.matrix_coefficients = (int)var0.readNBit(8, "VUI: matrix_coefficients");
         }
      }

      var3.chroma_loc_info_present_flag = var0.readBool("VUI: chroma_loc_info_present_flag");
      if (var3.chroma_loc_info_present_flag) {
         var3.chroma_sample_loc_type_top_field = var0.readUE("VUI chroma_sample_loc_type_top_field");
         var3.chroma_sample_loc_type_bottom_field = var0.readUE("VUI chroma_sample_loc_type_bottom_field");
      }

      var3.timing_info_present_flag = var0.readBool("VUI: timing_info_present_flag");
      if (var3.timing_info_present_flag) {
         var3.num_units_in_tick = (int)var0.readNBit(32, "VUI: num_units_in_tick");
         var3.time_scale = (int)var0.readNBit(32, "VUI: time_scale");
         var3.fixed_frame_rate_flag = var0.readBool("VUI: fixed_frame_rate_flag");
      }

      boolean var2 = var0.readBool("VUI: nal_hrd_parameters_present_flag");
      if (var2) {
         var3.nalHRDParams = readHRDParameters(var0);
      }

      boolean var1 = var0.readBool("VUI: vcl_hrd_parameters_present_flag");
      if (var1) {
         var3.vclHRDParams = readHRDParameters(var0);
      }

      if (var2 || var1) {
         var3.low_delay_hrd_flag = var0.readBool("VUI: low_delay_hrd_flag");
      }

      var3.pic_struct_present_flag = var0.readBool("VUI: pic_struct_present_flag");
      if (var0.readBool("VUI: bitstream_restriction_flag")) {
         var3.bitstreamRestriction = new VUIParameters.BitstreamRestriction();
         var3.bitstreamRestriction.motion_vectors_over_pic_boundaries_flag = var0.readBool("VUI: motion_vectors_over_pic_boundaries_flag");
         var3.bitstreamRestriction.max_bytes_per_pic_denom = var0.readUE("VUI max_bytes_per_pic_denom");
         var3.bitstreamRestriction.max_bits_per_mb_denom = var0.readUE("VUI max_bits_per_mb_denom");
         var3.bitstreamRestriction.log2_max_mv_length_horizontal = var0.readUE("VUI log2_max_mv_length_horizontal");
         var3.bitstreamRestriction.log2_max_mv_length_vertical = var0.readUE("VUI log2_max_mv_length_vertical");
         var3.bitstreamRestriction.num_reorder_frames = var0.readUE("VUI num_reorder_frames");
         var3.bitstreamRestriction.max_dec_frame_buffering = var0.readUE("VUI max_dec_frame_buffering");
      }

      return var3;
   }

   public static SeqParameterSet read(InputStream var0) throws IOException {
      CAVLCReader var3 = new CAVLCReader(var0);
      SeqParameterSet var6 = new SeqParameterSet();
      var6.profile_idc = (int)var3.readNBit(8, "SPS: profile_idc");
      var6.constraint_set_0_flag = var3.readBool("SPS: constraint_set_0_flag");
      var6.constraint_set_1_flag = var3.readBool("SPS: constraint_set_1_flag");
      var6.constraint_set_2_flag = var3.readBool("SPS: constraint_set_2_flag");
      var6.constraint_set_3_flag = var3.readBool("SPS: constraint_set_3_flag");
      var6.constraint_set_4_flag = var3.readBool("SPS: constraint_set_4_flag");
      var6.constraint_set_5_flag = var3.readBool("SPS: constraint_set_5_flag");
      var6.reserved_zero_2bits = var3.readNBit(2, "SPS: reserved_zero_2bits");
      var6.level_idc = (int)var3.readNBit(8, "SPS: level_idc");
      var6.seq_parameter_set_id = var3.readUE("SPS: seq_parameter_set_id");
      int var1 = var6.profile_idc;
      if (var1 != 100 && var1 != 110 && var1 != 122 && var1 != 144) {
         var6.chroma_format_idc = ChromaFormat.YUV_420;
      } else {
         ChromaFormat var4 = ChromaFormat.fromId(var3.readUE("SPS: chroma_format_idc"));
         var6.chroma_format_idc = var4;
         if (var4 == ChromaFormat.YUV_444) {
            var6.residual_color_transform_flag = var3.readBool("SPS: residual_color_transform_flag");
         }

         var6.bit_depth_luma_minus8 = var3.readUE("SPS: bit_depth_luma_minus8");
         var6.bit_depth_chroma_minus8 = var3.readUE("SPS: bit_depth_chroma_minus8");
         var6.qpprime_y_zero_transform_bypass_flag = var3.readBool("SPS: qpprime_y_zero_transform_bypass_flag");
         if (var3.readBool("SPS: seq_scaling_matrix_present_lag")) {
            readScalingListMatrix(var3, var6);
         }
      }

      var6.log2_max_frame_num_minus4 = var3.readUE("SPS: log2_max_frame_num_minus4");
      var1 = var3.readUE("SPS: pic_order_cnt_type");
      var6.pic_order_cnt_type = var1;
      if (var1 == 0) {
         var6.log2_max_pic_order_cnt_lsb_minus4 = var3.readUE("SPS: log2_max_pic_order_cnt_lsb_minus4");
      } else if (var1 == 1) {
         var6.delta_pic_order_always_zero_flag = var3.readBool("SPS: delta_pic_order_always_zero_flag");
         var6.offset_for_non_ref_pic = var3.readSE("SPS: offset_for_non_ref_pic");
         var6.offset_for_top_to_bottom_field = var3.readSE("SPS: offset_for_top_to_bottom_field");
         var1 = var3.readUE("SPS: num_ref_frames_in_pic_order_cnt_cycle");
         var6.num_ref_frames_in_pic_order_cnt_cycle = var1;
         var6.offsetForRefFrame = new int[var1];

         for(var1 = 0; var1 < var6.num_ref_frames_in_pic_order_cnt_cycle; ++var1) {
            int[] var5 = var6.offsetForRefFrame;
            StringBuilder var7 = new StringBuilder("SPS: offsetForRefFrame [");
            var7.append(var1);
            var7.append("]");
            var5[var1] = var3.readSE(var7.toString());
         }
      }

      var6.num_ref_frames = var3.readUE("SPS: num_ref_frames");
      var6.gaps_in_frame_num_value_allowed_flag = var3.readBool("SPS: gaps_in_frame_num_value_allowed_flag");
      var6.pic_width_in_mbs_minus1 = var3.readUE("SPS: pic_width_in_mbs_minus1");
      var6.pic_height_in_map_units_minus1 = var3.readUE("SPS: pic_height_in_map_units_minus1");
      boolean var2 = var3.readBool("SPS: frame_mbs_only_flag");
      var6.frame_mbs_only_flag = var2;
      if (!var2) {
         var6.mb_adaptive_frame_field_flag = var3.readBool("SPS: mb_adaptive_frame_field_flag");
      }

      var6.direct_8x8_inference_flag = var3.readBool("SPS: direct_8x8_inference_flag");
      var2 = var3.readBool("SPS: frame_cropping_flag");
      var6.frame_cropping_flag = var2;
      if (var2) {
         var6.frame_crop_left_offset = var3.readUE("SPS: frame_crop_left_offset");
         var6.frame_crop_right_offset = var3.readUE("SPS: frame_crop_right_offset");
         var6.frame_crop_top_offset = var3.readUE("SPS: frame_crop_top_offset");
         var6.frame_crop_bottom_offset = var3.readUE("SPS: frame_crop_bottom_offset");
      }

      if (var3.readBool("SPS: vui_parameters_present_flag")) {
         var6.vuiParams = ReadVUIParameters(var3);
      }

      var3.readTrailingBits();
      return var6;
   }

   public static SeqParameterSet read(byte[] var0) throws IOException {
      return read((InputStream)(new ByteArrayInputStream(var0)));
   }

   private static HRDParameters readHRDParameters(CAVLCReader var0) throws IOException {
      HRDParameters var2 = new HRDParameters();
      var2.cpb_cnt_minus1 = var0.readUE("SPS: cpb_cnt_minus1");
      var2.bit_rate_scale = (int)var0.readNBit(4, "HRD: bit_rate_scale");
      var2.cpb_size_scale = (int)var0.readNBit(4, "HRD: cpb_size_scale");
      var2.bit_rate_value_minus1 = new int[var2.cpb_cnt_minus1 + 1];
      var2.cpb_size_value_minus1 = new int[var2.cpb_cnt_minus1 + 1];
      var2.cbr_flag = new boolean[var2.cpb_cnt_minus1 + 1];

      for(int var1 = 0; var1 <= var2.cpb_cnt_minus1; ++var1) {
         var2.bit_rate_value_minus1[var1] = var0.readUE("HRD: bit_rate_value_minus1");
         var2.cpb_size_value_minus1[var1] = var0.readUE("HRD: cpb_size_value_minus1");
         var2.cbr_flag[var1] = var0.readBool("HRD: cbr_flag");
      }

      var2.initial_cpb_removal_delay_length_minus1 = (int)var0.readNBit(5, "HRD: initial_cpb_removal_delay_length_minus1");
      var2.cpb_removal_delay_length_minus1 = (int)var0.readNBit(5, "HRD: cpb_removal_delay_length_minus1");
      var2.dpb_output_delay_length_minus1 = (int)var0.readNBit(5, "HRD: dpb_output_delay_length_minus1");
      var2.time_offset_length = (int)var0.readNBit(5, "HRD: time_offset_length");
      return var2;
   }

   private static void readScalingListMatrix(CAVLCReader var0, SeqParameterSet var1) throws IOException {
      var1.scalingMatrix = new ScalingMatrix();

      for(int var2 = 0; var2 < 8; ++var2) {
         if (var0.readBool("SPS: seqScalingListPresentFlag")) {
            var1.scalingMatrix.ScalingList4x4 = new ScalingList[8];
            var1.scalingMatrix.ScalingList8x8 = new ScalingList[8];
            if (var2 < 6) {
               var1.scalingMatrix.ScalingList4x4[var2] = ScalingList.read(var0, 16);
            } else {
               var1.scalingMatrix.ScalingList8x8[var2 - 6] = ScalingList.read(var0, 64);
            }
         }
      }

   }

   private void writeHRDParameters(HRDParameters var1, CAVLCWriter var2) throws IOException {
      var2.writeUE(var1.cpb_cnt_minus1, "HRD: cpb_cnt_minus1");
      var2.writeNBit((long)var1.bit_rate_scale, 4, "HRD: bit_rate_scale");
      var2.writeNBit((long)var1.cpb_size_scale, 4, "HRD: cpb_size_scale");

      for(int var3 = 0; var3 <= var1.cpb_cnt_minus1; ++var3) {
         var2.writeUE(var1.bit_rate_value_minus1[var3], "HRD: ");
         var2.writeUE(var1.cpb_size_value_minus1[var3], "HRD: ");
         var2.writeBool(var1.cbr_flag[var3], "HRD: ");
      }

      var2.writeNBit((long)var1.initial_cpb_removal_delay_length_minus1, 5, "HRD: initial_cpb_removal_delay_length_minus1");
      var2.writeNBit((long)var1.cpb_removal_delay_length_minus1, 5, "HRD: cpb_removal_delay_length_minus1");
      var2.writeNBit((long)var1.dpb_output_delay_length_minus1, 5, "HRD: dpb_output_delay_length_minus1");
      var2.writeNBit((long)var1.time_offset_length, 5, "HRD: time_offset_length");
   }

   private void writeVUIParameters(VUIParameters var1, CAVLCWriter var2) throws IOException {
      var2.writeBool(var1.aspect_ratio_info_present_flag, "VUI: aspect_ratio_info_present_flag");
      if (var1.aspect_ratio_info_present_flag) {
         var2.writeNBit((long)var1.aspect_ratio.getValue(), 8, "VUI: aspect_ratio");
         if (var1.aspect_ratio == AspectRatio.Extended_SAR) {
            var2.writeNBit((long)var1.sar_width, 16, "VUI: sar_width");
            var2.writeNBit((long)var1.sar_height, 16, "VUI: sar_height");
         }
      }

      var2.writeBool(var1.overscan_info_present_flag, "VUI: overscan_info_present_flag");
      if (var1.overscan_info_present_flag) {
         var2.writeBool(var1.overscan_appropriate_flag, "VUI: overscan_appropriate_flag");
      }

      var2.writeBool(var1.video_signal_type_present_flag, "VUI: video_signal_type_present_flag");
      if (var1.video_signal_type_present_flag) {
         var2.writeNBit((long)var1.video_format, 3, "VUI: video_format");
         var2.writeBool(var1.video_full_range_flag, "VUI: video_full_range_flag");
         var2.writeBool(var1.colour_description_present_flag, "VUI: colour_description_present_flag");
         if (var1.colour_description_present_flag) {
            var2.writeNBit((long)var1.colour_primaries, 8, "VUI: colour_primaries");
            var2.writeNBit((long)var1.transfer_characteristics, 8, "VUI: transfer_characteristics");
            var2.writeNBit((long)var1.matrix_coefficients, 8, "VUI: matrix_coefficients");
         }
      }

      var2.writeBool(var1.chroma_loc_info_present_flag, "VUI: chroma_loc_info_present_flag");
      if (var1.chroma_loc_info_present_flag) {
         var2.writeUE(var1.chroma_sample_loc_type_top_field, "VUI: chroma_sample_loc_type_top_field");
         var2.writeUE(var1.chroma_sample_loc_type_bottom_field, "VUI: chroma_sample_loc_type_bottom_field");
      }

      var2.writeBool(var1.timing_info_present_flag, "VUI: timing_info_present_flag");
      if (var1.timing_info_present_flag) {
         var2.writeNBit((long)var1.num_units_in_tick, 32, "VUI: num_units_in_tick");
         var2.writeNBit((long)var1.time_scale, 32, "VUI: time_scale");
         var2.writeBool(var1.fixed_frame_rate_flag, "VUI: fixed_frame_rate_flag");
      }

      HRDParameters var5 = var1.nalHRDParams;
      boolean var4 = true;
      boolean var3;
      if (var5 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      var2.writeBool(var3, "VUI: ");
      if (var1.nalHRDParams != null) {
         this.writeHRDParameters(var1.nalHRDParams, var2);
      }

      if (var1.vclHRDParams != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      var2.writeBool(var3, "VUI: ");
      if (var1.vclHRDParams != null) {
         this.writeHRDParameters(var1.vclHRDParams, var2);
      }

      if (var1.nalHRDParams != null || var1.vclHRDParams != null) {
         var2.writeBool(var1.low_delay_hrd_flag, "VUI: low_delay_hrd_flag");
      }

      var2.writeBool(var1.pic_struct_present_flag, "VUI: pic_struct_present_flag");
      if (var1.bitstreamRestriction != null) {
         var3 = var4;
      } else {
         var3 = false;
      }

      var2.writeBool(var3, "VUI: ");
      if (var1.bitstreamRestriction != null) {
         var2.writeBool(var1.bitstreamRestriction.motion_vectors_over_pic_boundaries_flag, "VUI: motion_vectors_over_pic_boundaries_flag");
         var2.writeUE(var1.bitstreamRestriction.max_bytes_per_pic_denom, "VUI: max_bytes_per_pic_denom");
         var2.writeUE(var1.bitstreamRestriction.max_bits_per_mb_denom, "VUI: max_bits_per_mb_denom");
         var2.writeUE(var1.bitstreamRestriction.log2_max_mv_length_horizontal, "VUI: log2_max_mv_length_horizontal");
         var2.writeUE(var1.bitstreamRestriction.log2_max_mv_length_vertical, "VUI: log2_max_mv_length_vertical");
         var2.writeUE(var1.bitstreamRestriction.num_reorder_frames, "VUI: num_reorder_frames");
         var2.writeUE(var1.bitstreamRestriction.max_dec_frame_buffering, "VUI: max_dec_frame_buffering");
      }

   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("SeqParameterSet{ \n        pic_order_cnt_type=");
      var1.append(this.pic_order_cnt_type);
      var1.append(", \n        field_pic_flag=");
      var1.append(this.field_pic_flag);
      var1.append(", \n        delta_pic_order_always_zero_flag=");
      var1.append(this.delta_pic_order_always_zero_flag);
      var1.append(", \n        weighted_pred_flag=");
      var1.append(this.weighted_pred_flag);
      var1.append(", \n        weighted_bipred_idc=");
      var1.append(this.weighted_bipred_idc);
      var1.append(", \n        entropy_coding_mode_flag=");
      var1.append(this.entropy_coding_mode_flag);
      var1.append(", \n        mb_adaptive_frame_field_flag=");
      var1.append(this.mb_adaptive_frame_field_flag);
      var1.append(", \n        direct_8x8_inference_flag=");
      var1.append(this.direct_8x8_inference_flag);
      var1.append(", \n        chroma_format_idc=");
      var1.append(this.chroma_format_idc);
      var1.append(", \n        log2_max_frame_num_minus4=");
      var1.append(this.log2_max_frame_num_minus4);
      var1.append(", \n        log2_max_pic_order_cnt_lsb_minus4=");
      var1.append(this.log2_max_pic_order_cnt_lsb_minus4);
      var1.append(", \n        pic_height_in_map_units_minus1=");
      var1.append(this.pic_height_in_map_units_minus1);
      var1.append(", \n        pic_width_in_mbs_minus1=");
      var1.append(this.pic_width_in_mbs_minus1);
      var1.append(", \n        bit_depth_luma_minus8=");
      var1.append(this.bit_depth_luma_minus8);
      var1.append(", \n        bit_depth_chroma_minus8=");
      var1.append(this.bit_depth_chroma_minus8);
      var1.append(", \n        qpprime_y_zero_transform_bypass_flag=");
      var1.append(this.qpprime_y_zero_transform_bypass_flag);
      var1.append(", \n        profile_idc=");
      var1.append(this.profile_idc);
      var1.append(", \n        constraint_set_0_flag=");
      var1.append(this.constraint_set_0_flag);
      var1.append(", \n        constraint_set_1_flag=");
      var1.append(this.constraint_set_1_flag);
      var1.append(", \n        constraint_set_2_flag=");
      var1.append(this.constraint_set_2_flag);
      var1.append(", \n        constraint_set_3_flag=");
      var1.append(this.constraint_set_3_flag);
      var1.append(", \n        constraint_set_4_flag=");
      var1.append(this.constraint_set_4_flag);
      var1.append(", \n        constraint_set_5_flag=");
      var1.append(this.constraint_set_5_flag);
      var1.append(", \n        level_idc=");
      var1.append(this.level_idc);
      var1.append(", \n        seq_parameter_set_id=");
      var1.append(this.seq_parameter_set_id);
      var1.append(", \n        residual_color_transform_flag=");
      var1.append(this.residual_color_transform_flag);
      var1.append(", \n        offset_for_non_ref_pic=");
      var1.append(this.offset_for_non_ref_pic);
      var1.append(", \n        offset_for_top_to_bottom_field=");
      var1.append(this.offset_for_top_to_bottom_field);
      var1.append(", \n        num_ref_frames=");
      var1.append(this.num_ref_frames);
      var1.append(", \n        gaps_in_frame_num_value_allowed_flag=");
      var1.append(this.gaps_in_frame_num_value_allowed_flag);
      var1.append(", \n        frame_mbs_only_flag=");
      var1.append(this.frame_mbs_only_flag);
      var1.append(", \n        frame_cropping_flag=");
      var1.append(this.frame_cropping_flag);
      var1.append(", \n        frame_crop_left_offset=");
      var1.append(this.frame_crop_left_offset);
      var1.append(", \n        frame_crop_right_offset=");
      var1.append(this.frame_crop_right_offset);
      var1.append(", \n        frame_crop_top_offset=");
      var1.append(this.frame_crop_top_offset);
      var1.append(", \n        frame_crop_bottom_offset=");
      var1.append(this.frame_crop_bottom_offset);
      var1.append(", \n        offsetForRefFrame=");
      var1.append(this.offsetForRefFrame);
      var1.append(", \n        vuiParams=");
      var1.append(this.vuiParams);
      var1.append(", \n        scalingMatrix=");
      var1.append(this.scalingMatrix);
      var1.append(", \n        num_ref_frames_in_pic_order_cnt_cycle=");
      var1.append(this.num_ref_frames_in_pic_order_cnt_cycle);
      var1.append('}');
      return var1.toString();
   }

   public void write(OutputStream var1) throws IOException {
      CAVLCWriter var7 = new CAVLCWriter(var1);
      var7.writeNBit((long)this.profile_idc, 8, "SPS: profile_idc");
      var7.writeBool(this.constraint_set_0_flag, "SPS: constraint_set_0_flag");
      var7.writeBool(this.constraint_set_1_flag, "SPS: constraint_set_1_flag");
      var7.writeBool(this.constraint_set_2_flag, "SPS: constraint_set_2_flag");
      var7.writeBool(this.constraint_set_3_flag, "SPS: constraint_set_3_flag");
      var7.writeNBit(0L, 4, "SPS: reserved");
      var7.writeNBit((long)this.level_idc, 8, "SPS: level_idc");
      var7.writeUE(this.seq_parameter_set_id, "SPS: seq_parameter_set_id");
      int var2 = this.profile_idc;
      boolean var5 = false;
      boolean var4;
      if (var2 == 100 || var2 == 110 || var2 == 122 || var2 == 144) {
         var7.writeUE(this.chroma_format_idc.getId(), "SPS: chroma_format_idc");
         if (this.chroma_format_idc == ChromaFormat.YUV_444) {
            var7.writeBool(this.residual_color_transform_flag, "SPS: residual_color_transform_flag");
         }

         var7.writeUE(this.bit_depth_luma_minus8, "SPS: ");
         var7.writeUE(this.bit_depth_chroma_minus8, "SPS: ");
         var7.writeBool(this.qpprime_y_zero_transform_bypass_flag, "SPS: qpprime_y_zero_transform_bypass_flag");
         if (this.scalingMatrix != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         var7.writeBool(var4, "SPS: ");
         if (this.scalingMatrix != null) {
            for(var2 = 0; var2 < 8; ++var2) {
               if (var2 < 6) {
                  if (this.scalingMatrix.ScalingList4x4[var2] != null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var7.writeBool(var4, "SPS: ");
                  if (this.scalingMatrix.ScalingList4x4[var2] != null) {
                     this.scalingMatrix.ScalingList4x4[var2].write(var7);
                  }
               } else {
                  ScalingList[] var6 = this.scalingMatrix.ScalingList8x8;
                  int var3 = var2 - 6;
                  if (var6[var3] != null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var7.writeBool(var4, "SPS: ");
                  if (this.scalingMatrix.ScalingList8x8[var3] != null) {
                     this.scalingMatrix.ScalingList8x8[var3].write(var7);
                  }
               }
            }
         }
      }

      var7.writeUE(this.log2_max_frame_num_minus4, "SPS: log2_max_frame_num_minus4");
      var7.writeUE(this.pic_order_cnt_type, "SPS: pic_order_cnt_type");
      var2 = this.pic_order_cnt_type;
      if (var2 == 0) {
         var7.writeUE(this.log2_max_pic_order_cnt_lsb_minus4, "SPS: log2_max_pic_order_cnt_lsb_minus4");
      } else if (var2 == 1) {
         var7.writeBool(this.delta_pic_order_always_zero_flag, "SPS: delta_pic_order_always_zero_flag");
         var7.writeSE(this.offset_for_non_ref_pic, "SPS: offset_for_non_ref_pic");
         var7.writeSE(this.offset_for_top_to_bottom_field, "SPS: offset_for_top_to_bottom_field");
         var7.writeUE(this.offsetForRefFrame.length, "SPS: ");
         var2 = 0;

         while(true) {
            int[] var8 = this.offsetForRefFrame;
            if (var2 >= var8.length) {
               break;
            }

            var7.writeSE(var8[var2], "SPS: ");
            ++var2;
         }
      }

      var7.writeUE(this.num_ref_frames, "SPS: num_ref_frames");
      var7.writeBool(this.gaps_in_frame_num_value_allowed_flag, "SPS: gaps_in_frame_num_value_allowed_flag");
      var7.writeUE(this.pic_width_in_mbs_minus1, "SPS: pic_width_in_mbs_minus1");
      var7.writeUE(this.pic_height_in_map_units_minus1, "SPS: pic_height_in_map_units_minus1");
      var7.writeBool(this.frame_mbs_only_flag, "SPS: frame_mbs_only_flag");
      if (!this.frame_mbs_only_flag) {
         var7.writeBool(this.mb_adaptive_frame_field_flag, "SPS: mb_adaptive_frame_field_flag");
      }

      var7.writeBool(this.direct_8x8_inference_flag, "SPS: direct_8x8_inference_flag");
      var7.writeBool(this.frame_cropping_flag, "SPS: frame_cropping_flag");
      if (this.frame_cropping_flag) {
         var7.writeUE(this.frame_crop_left_offset, "SPS: frame_crop_left_offset");
         var7.writeUE(this.frame_crop_right_offset, "SPS: frame_crop_right_offset");
         var7.writeUE(this.frame_crop_top_offset, "SPS: frame_crop_top_offset");
         var7.writeUE(this.frame_crop_bottom_offset, "SPS: frame_crop_bottom_offset");
      }

      var4 = var5;
      if (this.vuiParams != null) {
         var4 = true;
      }

      var7.writeBool(var4, "SPS: ");
      VUIParameters var9 = this.vuiParams;
      if (var9 != null) {
         this.writeVUIParameters(var9, var7);
      }

      var7.writeTrailingBits();
   }
}
