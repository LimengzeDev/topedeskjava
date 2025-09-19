package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;

public class VideoParameterSet {
   ByteBuffer vps;
   int vps_parameter_set_id;

   public VideoParameterSet(ByteBuffer var1) throws IOException {
      this.vps = var1;
      CAVLCReader var12 = new CAVLCReader(Channels.newInputStream(new ByteBufferByteChannel((ByteBuffer)var1.position(0))));
      this.vps_parameter_set_id = var12.readU(4, "vps_parameter_set_id");
      var12.readU(2, "vps_reserved_three_2bits");
      var12.readU(6, "vps_max_layers_minus1");
      int var4 = var12.readU(3, "vps_max_sub_layers_minus1");
      var12.readBool("vps_temporal_id_nesting_flag");
      var12.readU(16, "vps_reserved_0xffff_16bits");
      this.profile_tier_level(var4, var12);
      boolean var7 = var12.readBool("vps_sub_layer_ordering_info_present_flag");
      int var2;
      if (var7) {
         var2 = 1;
      } else {
         var2 = var4 + 1;
      }

      int[] var8 = new int[var2];
      if (var7) {
         var2 = 1;
      } else {
         var2 = var4 + 1;
      }

      int[] var9 = new int[var2];
      if (var7) {
         var2 = 1;
      } else {
         var2 = var4 + 1;
      }

      int[] var10 = new int[var2];
      if (var7) {
         var2 = 0;
      } else {
         var2 = var4;
      }

      while(var2 <= var4) {
         StringBuilder var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var2);
         var11.append("]");
         var8[var2] = var12.readUE(var11.toString());
         var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var2);
         var11.append("]");
         var9[var2] = var12.readUE(var11.toString());
         var11 = new StringBuilder("vps_max_dec_pic_buffering_minus1[");
         var11.append(var2);
         var11.append("]");
         var10[var2] = var12.readUE(var11.toString());
         ++var2;
      }

      int var5 = var12.readU(6, "vps_max_layer_id");
      int var6 = var12.readUE("vps_num_layer_sets_minus1");
      boolean[][] var13 = new boolean[var6][var5];

      int var3;
      for(var2 = 1; var2 <= var6; ++var2) {
         for(var3 = 0; var3 <= var5; ++var3) {
            boolean[] var16 = var13[var2];
            StringBuilder var15 = new StringBuilder("layer_id_included_flag[");
            var15.append(var2);
            var15.append("][");
            var15.append(var3);
            var15.append("]");
            var16[var3] = var12.readBool(var15.toString());
         }
      }

      if (var12.readBool("vps_timing_info_present_flag")) {
         var12.readU(32, "vps_num_units_in_tick");
         var12.readU(32, "vps_time_scale");
         if (var12.readBool("vps_poc_proportional_to_timing_flag")) {
            var12.readUE("vps_num_ticks_poc_diff_one_minus1");
         }

         var3 = var12.readUE("vps_num_hrd_parameters");
         var9 = new int[var3];
         boolean[] var14 = new boolean[var3];

         for(var2 = 0; var2 < var3; ++var2) {
            StringBuilder var17 = new StringBuilder("hrd_layer_set_idx[");
            var17.append(var2);
            var17.append("]");
            var9[var2] = var12.readUE(var17.toString());
            if (var2 > 0) {
               var17 = new StringBuilder("cprms_present_flag[");
               var17.append(var2);
               var17.append("]");
               var14[var2] = var12.readBool(var17.toString());
            } else {
               var14[0] = true;
            }

            this.hrd_parameters(var14[var2], var4, var12);
         }
      }

      if (var12.readBool("vps_extension_flag")) {
         while(var12.moreRBSPData()) {
            var12.readBool("vps_extension_data_flag");
         }
      }

      var12.readTrailingBits();
   }

   private void hrd_parameters(boolean var1, int var2, CAVLCReader var3) throws IOException {
      int var4;
      boolean var5;
      boolean var6;
      label59: {
         var4 = 0;
         boolean var7;
         if (var1) {
            label57: {
               var6 = var3.readBool("nal_hrd_parameters_present_flag");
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
               break label59;
            }
         } else {
            var5 = false;
            var1 = false;
         }

         var7 = false;
         var6 = var5;
         var5 = var7;
      }

      boolean[] var11 = new boolean[var2];
      boolean[] var9 = new boolean[var2];
      boolean[] var8 = new boolean[var2];
      int[] var12 = new int[var2];

      for(int[] var10 = new int[var2]; var4 <= var2; ++var4) {
         StringBuilder var13 = new StringBuilder("fixed_pic_rate_general_flag[");
         var13.append(var4);
         var13.append("]");
         var11[var4] = var3.readBool(var13.toString());
         if (!var11[var4]) {
            var13 = new StringBuilder("fixed_pic_rate_within_cvs_flag[");
            var13.append(var4);
            var13.append("]");
            var9[var4] = var3.readBool(var13.toString());
         }

         if (var9[var4]) {
            var13 = new StringBuilder("elemental_duration_in_tc_minus1[");
            var13.append(var4);
            var13.append("]");
            var10[var4] = var3.readUE(var13.toString());
         } else {
            var13 = new StringBuilder("low_delay_hrd_flag[");
            var13.append(var4);
            var13.append("]");
            var8[var4] = var3.readBool(var13.toString());
         }

         if (!var8[var4]) {
            var13 = new StringBuilder("cpb_cnt_minus1[");
            var13.append(var4);
            var13.append("]");
            var12[var4] = var3.readUE(var13.toString());
         }

         if (var6) {
            this.sub_layer_hrd_parameters(var4, var12[var4], var5, var3);
         }

         if (var1) {
            this.sub_layer_hrd_parameters(var4, var12[var4], var5, var3);
         }
      }

   }

   public void profile_tier_level(int var1, CAVLCReader var2) throws IOException {
      var2.readU(2, "general_profile_space ");
      var2.readBool("general_tier_flag");
      var2.readU(5, "general_profile_idc");
      boolean[] var5 = new boolean[32];

      int var3;
      StringBuilder var6;
      for(var3 = 0; var3 < 32; ++var3) {
         var6 = new StringBuilder("general_profile_compatibility_flag[");
         var6.append(var3);
         var6.append("]");
         var5[var3] = var2.readBool(var6.toString());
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
         StringBuilder var18 = new StringBuilder("sub_layer_profile_present_flag[");
         var18.append(var3);
         var18.append("]");
         var7[var3] = var2.readBool(var18.toString());
         var18 = new StringBuilder("sub_layer_level_present_flag[");
         var18.append(var3);
         var18.append("]");
         var8[var3] = var2.readBool(var18.toString());
      }

      if (var1 > 0) {
         for(var3 = var1; var3 < 8; ++var3) {
            var2.readU(2, "reserved_zero_2bits");
         }
      }

      int[] var9 = new int[var1];
      boolean[] var14 = new boolean[var1];
      int[] var13 = new int[var1];
      boolean[][] var16 = new boolean[var1][32];
      var5 = new boolean[var1];
      boolean[] var11 = new boolean[var1];
      boolean[] var10 = new boolean[var1];
      boolean[] var12 = new boolean[var1];
      int[] var15 = new int[var1];

      boolean[] var19;
      for(var3 = 0; var3 < var1; var5 = var19) {
         var19 = var5;
         if (var7[var3]) {
            var6 = new StringBuilder("sub_layer_profile_space[");
            var6.append(var3);
            var6.append("]");
            var9[var3] = var2.readU(2, var6.toString());
            var6 = new StringBuilder("sub_layer_tier_flag[");
            var6.append(var3);
            var6.append("]");
            var14[var3] = var2.readBool(var6.toString());
            var6 = new StringBuilder("sub_layer_profile_idc[");
            var6.append(var3);
            var6.append("]");
            var13[var3] = var2.readU(5, var6.toString());

            for(int var4 = 0; var4 < 32; ++var4) {
               boolean[] var17 = var16[var3];
               var6 = new StringBuilder("sub_layer_profile_compatibility_flag[");
               var6.append(var3);
               var6.append("][");
               var6.append(var4);
               var6.append("]");
               var17[var4] = var2.readBool(var6.toString());
            }

            var6 = new StringBuilder("sub_layer_progressive_source_flag[");
            var6.append(var3);
            var6.append("]");
            var5[var3] = var2.readBool(var6.toString());
            var6 = new StringBuilder("sub_layer_interlaced_source_flag[");
            var6.append(var3);
            var6.append("]");
            var11[var3] = var2.readBool(var6.toString());
            var6 = new StringBuilder("sub_layer_non_packed_constraint_flag[");
            var6.append(var3);
            var6.append("]");
            var10[var3] = var2.readBool(var6.toString());
            var6 = new StringBuilder("sub_layer_frame_only_constraint_flag[");
            var6.append(var3);
            var6.append("]");
            var12[var3] = var2.readBool(var6.toString());
            var2.readNBit(44, "reserved");
            var19 = var5;
         }

         if (var8[var3]) {
            var15[var3] = var2.readU(8, "sub_layer_level_idc");
         }

         ++var3;
      }

   }

   void sub_layer_hrd_parameters(int var1, int var2, boolean var3, CAVLCReader var4) throws IOException {
      int[] var5 = new int[var2];
      int[] var7 = new int[var2];
      int[] var8 = new int[var2];
      int[] var9 = new int[var2];
      boolean[] var6 = new boolean[var2];

      for(var1 = 0; var1 <= var2; ++var1) {
         StringBuilder var10 = new StringBuilder("bit_rate_value_minus1[");
         var10.append(var1);
         var10.append("]");
         var5[var1] = var4.readUE(var10.toString());
         var10 = new StringBuilder("cpb_size_value_minus1[");
         var10.append(var1);
         var10.append("]");
         var7[var1] = var4.readUE(var10.toString());
         if (var3) {
            var10 = new StringBuilder("cpb_size_du_value_minus1[");
            var10.append(var1);
            var10.append("]");
            var8[var1] = var4.readUE(var10.toString());
            var10 = new StringBuilder("bit_rate_du_value_minus1[");
            var10.append(var1);
            var10.append("]");
            var9[var1] = var4.readUE(var10.toString());
         }

         var10 = new StringBuilder("cbr_flag[");
         var10.append(var1);
         var10.append("]");
         var6[var1] = var4.readBool(var10.toString());
      }

   }

   public ByteBuffer toByteBuffer() {
      return this.vps;
   }
}
