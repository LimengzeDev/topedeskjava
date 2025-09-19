package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.IOException;
import java.io.InputStream;

public class SequenceParameterSetRbsp {
   public SequenceParameterSetRbsp(InputStream var1) throws IOException {
      CAVLCReader var6 = new CAVLCReader(var1);
      var6.readNBit(4, "sps_video_parameter_set_id");
      int var3 = (int)var6.readNBit(3, "sps_max_sub_layers_minus1");
      var6.readBool("sps_temporal_id_nesting_flag");
      this.profile_tier_level(var3, var6);
      var6.readUE("sps_seq_parameter_set_id");
      if (var6.readUE("chroma_format_idc") == 3) {
         var6.read1Bit();
         var6.readUE("pic_width_in_luma_samples");
         var6.readUE("pic_width_in_luma_samples");
         if (var6.readBool("conformance_window_flag")) {
            var6.readUE("conf_win_left_offset");
            var6.readUE("conf_win_right_offset");
            var6.readUE("conf_win_top_offset");
            var6.readUE("conf_win_bottom_offset");
         }
      }

      var6.readUE("bit_depth_luma_minus8");
      var6.readUE("bit_depth_chroma_minus8");
      var6.readUE("log2_max_pic_order_cnt_lsb_minus4");
      boolean var5 = var6.readBool("sps_sub_layer_ordering_info_present_flag");
      byte var4 = 0;
      int var2;
      if (var5) {
         var2 = 0;
      } else {
         var2 = var3;
      }

      var2 = var3 - var2 + 1;
      int[] var7 = new int[var2];
      int[] var10 = new int[var2];
      int[] var8 = new int[var2];
      if (var5) {
         var2 = var4;
      } else {
         var2 = var3;
      }

      while(var2 <= var3) {
         StringBuilder var9 = new StringBuilder("sps_max_dec_pic_buffering_minus1[");
         var9.append(var2);
         var9.append("]");
         var7[var2] = var6.readUE(var9.toString());
         var9 = new StringBuilder("sps_max_num_reorder_pics[");
         var9.append(var2);
         var9.append("]");
         var10[var2] = var6.readUE(var9.toString());
         var9 = new StringBuilder("sps_max_latency_increase_plus1[");
         var9.append(var2);
         var9.append("]");
         var8[var2] = var6.readUE(var9.toString());
         ++var2;
      }

      var6.readUE("log2_min_luma_coding_block_size_minus3");
      var6.readUE("log2_diff_max_min_luma_coding_block_size");
      var6.readUE("log2_min_transform_block_size_minus2");
      var6.readUE("log2_diff_max_min_transform_block_size");
      var6.readUE("max_transform_hierarchy_depth_inter");
      var6.readUE("max_transform_hierarchy_depth_intra");
      if (var6.readBool("scaling_list_enabled_flag") && var6.readBool("sps_scaling_list_data_present_flag")) {
         this.scaling_list_data(var6);
      }

      var6.readBool("amp_enabled_flag");
      var6.readBool("sample_adaptive_offset_enabled_flag");
      if (var6.readBool("pcm_enabled_flag")) {
         var6.readNBit(4, "pcm_sample_bit_depth_luma_minus1");
         var6.readNBit(4, "pcm_sample_bit_depth_chroma_minus1");
         var6.readUE("log2_min_pcm_luma_coding_block_size_minus3");
      }

   }

   private void profile_tier_level(int var1, CAVLCReader var2) throws IOException {
      var2.readU(2, "general_profile_space");
      var2.readBool("general_tier_flag");
      var2.readU(5, "general_profile_idc");
      boolean[] var5 = new boolean[32];

      int var3;
      for(var3 = 0; var3 < 32; ++var3) {
         var5[var3] = var2.readBool();
      }

      var2.readBool("general_progressive_source_flag");
      var2.readBool("general_interlaced_source_flag");
      var2.readBool("general_non_packed_constraint_flag");
      var2.readBool("general_frame_only_constraint_flag");
      var2.readNBit(44, "general_reserved_zero_44bits");
      var2.readByte();
      boolean[] var6 = new boolean[var1];
      boolean[] var7 = new boolean[var1];

      StringBuilder var19;
      for(var3 = 0; var3 < var1; ++var3) {
         var19 = new StringBuilder("sub_layer_profile_present_flag[");
         var19.append(var3);
         var19.append("]");
         var6[var3] = var2.readBool(var19.toString());
         var19 = new StringBuilder("sub_layer_level_present_flag[");
         var19.append(var3);
         var19.append("]");
         var7[var3] = var2.readBool(var19.toString());
      }

      int[] var8;
      if (var1 > 0) {
         var8 = new int[8];

         for(var3 = var1; var3 < 8; ++var3) {
            var19 = new StringBuilder("reserved_zero_2bits[");
            var19.append(var3);
            var19.append("]");
            var8[var3] = var2.readU(2, var19.toString());
         }
      }

      int[] var10 = new int[var1];
      boolean[] var15 = new boolean[var1];
      int[] var13 = new int[var1];
      boolean[][] var11 = new boolean[var1][32];
      boolean[] var14 = new boolean[var1];
      boolean[] var12 = new boolean[var1];
      boolean[] var16 = new boolean[var1];
      boolean[] var9 = new boolean[var1];
      long[] var20 = new long[var1];
      var8 = new int[var1];

      for(var3 = 0; var3 < var1; ++var3) {
         StringBuilder var17;
         if (var6[var3]) {
            var17 = new StringBuilder("sub_layer_profile_space[");
            var17.append(var3);
            var17.append("]");
            var10[var3] = var2.readU(2, var17.toString());
            var17 = new StringBuilder("sub_layer_tier_flag[");
            var17.append(var3);
            var17.append("]");
            var15[var3] = var2.readBool(var17.toString());
            var17 = new StringBuilder("sub_layer_profile_idc[");
            var17.append(var3);
            var17.append("]");
            var13[var3] = var2.readU(5, var17.toString());

            for(int var4 = 0; var4 < 32; ++var4) {
               boolean[] var18 = var11[var3];
               var17 = new StringBuilder("sub_layer_profile_compatibility_flag[");
               var17.append(var3);
               var17.append("][");
               var17.append(var4);
               var17.append("]");
               var18[var4] = var2.readBool(var17.toString());
            }

            var17 = new StringBuilder("sub_layer_progressive_source_flag[");
            var17.append(var3);
            var17.append("]");
            var14[var3] = var2.readBool(var17.toString());
            var17 = new StringBuilder("sub_layer_interlaced_source_flag[");
            var17.append(var3);
            var17.append("]");
            var12[var3] = var2.readBool(var17.toString());
            var17 = new StringBuilder("sub_layer_non_packed_constraint_flag[");
            var17.append(var3);
            var17.append("]");
            var16[var3] = var2.readBool(var17.toString());
            var17 = new StringBuilder("sub_layer_frame_only_constraint_flag[");
            var17.append(var3);
            var17.append("]");
            var9[var3] = var2.readBool(var17.toString());
            var20[var3] = var2.readNBit(44);
         }

         if (var7[var3]) {
            var17 = new StringBuilder("sub_layer_level_idc[");
            var17.append(var3);
            var17.append("]");
            var8[var3] = var2.readU(8, var17.toString());
         }
      }

   }

   private void scaling_list_data(CAVLCReader var1) throws IOException {
      int var2 = 4;
      boolean[][] var7 = new boolean[4][];
      int[][] var10 = new int[4][];
      int[][] var9 = new int[2][];
      int[][][] var8 = new int[4][][];

      for(int var3 = 0; var3 < var2; ++var3) {
         int var4 = 0;

         while(true) {
            int var6 = 6;
            int var5;
            if (var3 == 3) {
               var5 = 2;
            } else {
               var5 = 6;
            }

            if (var4 >= var5) {
               break;
            }

            if (var3 == 3) {
               var5 = 2;
            } else {
               var5 = 6;
            }

            var7[var3] = new boolean[var5];
            if (var3 == 3) {
               var5 = 2;
            } else {
               var5 = 6;
            }

            var10[var3] = new int[var5];
            var5 = var6;
            if (var3 == 3) {
               var5 = 2;
            }

            var8[var3] = new int[var5][];
            var7[var3][var4] = var1.readBool();
            if (!var7[var3][var4]) {
               int[] var13 = var10[var3];
               StringBuilder var14 = new StringBuilder("scaling_list_pred_matrix_id_delta[");
               var14.append(var3);
               var14.append("][");
               var14.append(var4);
               var14.append("]");
               var13[var4] = var1.readUE(var14.toString());
            } else {
               var6 = Math.min(64, 1 << (var3 << 1) + var2);
               var2 = 8;
               if (var3 > 1) {
                  var2 = var3 - 2;
                  int[] var12 = var9[var2];
                  StringBuilder var11 = new StringBuilder("scaling_list_dc_coef_minus8[");
                  var11.append(var3);
                  var11.append("- 2][");
                  var11.append(var4);
                  var11.append("]");
                  var12[var4] = var1.readSE(var11.toString());
                  var2 = 8 + var9[var2][var4];
               }

               var8[var3][var4] = new int[var6];

               for(var5 = 0; var5 < var6; ++var5) {
                  var2 = (var2 + var1.readSE("scaling_list_delta_coef ") + 256) % 256;
                  var8[var3][var4][var5] = var2;
               }
            }

            ++var4;
            var2 = 4;
         }
      }

   }
}
