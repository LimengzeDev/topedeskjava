package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

public class PictureParameterSet extends BitstreamElement {
   public boolean bottom_field_pic_order_in_frame_present_flag;
   public int[] bottom_right;
   public int chroma_qp_index_offset;
   public boolean constrained_intra_pred_flag;
   public boolean deblocking_filter_control_present_flag;
   public boolean entropy_coding_mode_flag;
   public PPSExt extended;
   public int num_ref_idx_l0_active_minus1;
   public int num_ref_idx_l1_active_minus1;
   public int num_slice_groups_minus1;
   public int pic_init_qp_minus26;
   public int pic_init_qs_minus26;
   public int pic_parameter_set_id;
   public boolean redundant_pic_cnt_present_flag;
   public int[] run_length_minus1;
   public int seq_parameter_set_id;
   public boolean slice_group_change_direction_flag;
   public int slice_group_change_rate_minus1;
   public int[] slice_group_id;
   public int slice_group_map_type;
   public int[] top_left;
   public int weighted_bipred_idc;
   public boolean weighted_pred_flag;

   public static PictureParameterSet read(InputStream var0) throws IOException {
      CAVLCReader var8 = new CAVLCReader(var0);
      PictureParameterSet var5 = new PictureParameterSet();
      var5.pic_parameter_set_id = var8.readUE("PPS: pic_parameter_set_id");
      var5.seq_parameter_set_id = var8.readUE("PPS: seq_parameter_set_id");
      var5.entropy_coding_mode_flag = var8.readBool("PPS: entropy_coding_mode_flag");
      var5.bottom_field_pic_order_in_frame_present_flag = var8.readBool("PPS: pic_order_present_flag");
      int var1 = var8.readUE("PPS: num_slice_groups_minus1");
      var5.num_slice_groups_minus1 = var1;
      byte var3 = 0;
      if (var1 > 0) {
         int var4 = var8.readUE("PPS: slice_group_map_type");
         var5.slice_group_map_type = var4;
         int var2 = var5.num_slice_groups_minus1;
         var5.top_left = new int[var2 + 1];
         var5.bottom_right = new int[var2 + 1];
         var5.run_length_minus1 = new int[var2 + 1];
         if (var4 == 0) {
            for(var1 = 0; var1 <= var5.num_slice_groups_minus1; ++var1) {
               var5.run_length_minus1[var1] = var8.readUE("PPS: run_length_minus1");
            }
         } else if (var4 == 2) {
            for(var1 = 0; var1 < var5.num_slice_groups_minus1; ++var1) {
               var5.top_left[var1] = var8.readUE("PPS: top_left");
               var5.bottom_right[var1] = var8.readUE("PPS: bottom_right");
            }
         } else {
            byte var9 = 3;
            if (var4 != 3 && var4 != 4 && var4 != 5) {
               if (var4 == 6) {
                  if (var2 + 1 <= 4) {
                     if (var2 + 1 > 2) {
                        var9 = 2;
                     } else {
                        var9 = 1;
                     }
                  }

                  var4 = var8.readUE("PPS: pic_size_in_map_units_minus1");
                  var5.slice_group_id = new int[var4 + 1];

                  for(var2 = 0; var2 <= var4; ++var2) {
                     int[] var7 = var5.slice_group_id;
                     StringBuilder var6 = new StringBuilder("PPS: slice_group_id [");
                     var6.append(var2);
                     var6.append("]f");
                     var7[var2] = var8.readU(var9, var6.toString());
                  }
               }
            } else {
               var5.slice_group_change_direction_flag = var8.readBool("PPS: slice_group_change_direction_flag");
               var5.slice_group_change_rate_minus1 = var8.readUE("PPS: slice_group_change_rate_minus1");
            }
         }
      }

      var5.num_ref_idx_l0_active_minus1 = var8.readUE("PPS: num_ref_idx_l0_active_minus1");
      var5.num_ref_idx_l1_active_minus1 = var8.readUE("PPS: num_ref_idx_l1_active_minus1");
      var5.weighted_pred_flag = var8.readBool("PPS: weighted_pred_flag");
      var5.weighted_bipred_idc = (int)var8.readNBit(2, "PPS: weighted_bipred_idc");
      var5.pic_init_qp_minus26 = var8.readSE("PPS: pic_init_qp_minus26");
      var5.pic_init_qs_minus26 = var8.readSE("PPS: pic_init_qs_minus26");
      var5.chroma_qp_index_offset = var8.readSE("PPS: chroma_qp_index_offset");
      var5.deblocking_filter_control_present_flag = var8.readBool("PPS: deblocking_filter_control_present_flag");
      var5.constrained_intra_pred_flag = var8.readBool("PPS: constrained_intra_pred_flag");
      var5.redundant_pic_cnt_present_flag = var8.readBool("PPS: redundant_pic_cnt_present_flag");
      if (var8.moreRBSPData()) {
         PPSExt var10 = new PPSExt();
         var5.extended = var10;
         var10.transform_8x8_mode_flag = var8.readBool("PPS: transform_8x8_mode_flag");
         if (var8.readBool("PPS: pic_scaling_matrix_present_flag")) {
            for(var1 = var3; var1 < var5.extended.transform_8x8_mode_flag * 2 + 6; ++var1) {
               if (var8.readBool("PPS: pic_scaling_list_present_flag")) {
                  var5.extended.scalindMatrix.ScalingList4x4 = new ScalingList[8];
                  var5.extended.scalindMatrix.ScalingList8x8 = new ScalingList[8];
                  if (var1 < 6) {
                     var5.extended.scalindMatrix.ScalingList4x4[var1] = ScalingList.read(var8, 16);
                  } else {
                     var5.extended.scalindMatrix.ScalingList8x8[var1 - 6] = ScalingList.read(var8, 64);
                  }
               }
            }
         }

         var5.extended.second_chroma_qp_index_offset = var8.readSE("PPS: second_chroma_qp_index_offset");
      }

      var8.readTrailingBits();
      return var5;
   }

   public static PictureParameterSet read(byte[] var0) throws IOException {
      return read((InputStream)(new ByteArrayInputStream(var0)));
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         PictureParameterSet var2 = (PictureParameterSet)var1;
         if (!Arrays.equals(this.bottom_right, var2.bottom_right)) {
            return false;
         } else if (this.chroma_qp_index_offset != var2.chroma_qp_index_offset) {
            return false;
         } else if (this.constrained_intra_pred_flag != var2.constrained_intra_pred_flag) {
            return false;
         } else if (this.deblocking_filter_control_present_flag != var2.deblocking_filter_control_present_flag) {
            return false;
         } else if (this.entropy_coding_mode_flag != var2.entropy_coding_mode_flag) {
            return false;
         } else {
            PPSExt var3 = this.extended;
            if (var3 == null) {
               if (var2.extended != null) {
                  return false;
               }
            } else if (!var3.equals(var2.extended)) {
               return false;
            }

            if (this.num_ref_idx_l0_active_minus1 != var2.num_ref_idx_l0_active_minus1) {
               return false;
            } else if (this.num_ref_idx_l1_active_minus1 != var2.num_ref_idx_l1_active_minus1) {
               return false;
            } else if (this.num_slice_groups_minus1 != var2.num_slice_groups_minus1) {
               return false;
            } else if (this.pic_init_qp_minus26 != var2.pic_init_qp_minus26) {
               return false;
            } else if (this.pic_init_qs_minus26 != var2.pic_init_qs_minus26) {
               return false;
            } else if (this.bottom_field_pic_order_in_frame_present_flag != var2.bottom_field_pic_order_in_frame_present_flag) {
               return false;
            } else if (this.pic_parameter_set_id != var2.pic_parameter_set_id) {
               return false;
            } else if (this.redundant_pic_cnt_present_flag != var2.redundant_pic_cnt_present_flag) {
               return false;
            } else if (!Arrays.equals(this.run_length_minus1, var2.run_length_minus1)) {
               return false;
            } else if (this.seq_parameter_set_id != var2.seq_parameter_set_id) {
               return false;
            } else if (this.slice_group_change_direction_flag != var2.slice_group_change_direction_flag) {
               return false;
            } else if (this.slice_group_change_rate_minus1 != var2.slice_group_change_rate_minus1) {
               return false;
            } else if (!Arrays.equals(this.slice_group_id, var2.slice_group_id)) {
               return false;
            } else if (this.slice_group_map_type != var2.slice_group_map_type) {
               return false;
            } else if (!Arrays.equals(this.top_left, var2.top_left)) {
               return false;
            } else if (this.weighted_bipred_idc != var2.weighted_bipred_idc) {
               return false;
            } else {
               return this.weighted_pred_flag == var2.weighted_pred_flag;
            }
         }
      }
   }

   public int hashCode() {
      int var10 = Arrays.hashCode(this.bottom_right);
      int var9 = this.chroma_qp_index_offset;
      boolean var24 = this.constrained_intra_pred_flag;
      short var8 = 1231;
      short var1;
      if (var24) {
         var1 = 1231;
      } else {
         var1 = 1237;
      }

      short var2;
      if (this.deblocking_filter_control_present_flag) {
         var2 = 1231;
      } else {
         var2 = 1237;
      }

      short var3;
      if (this.entropy_coding_mode_flag) {
         var3 = 1231;
      } else {
         var3 = 1237;
      }

      PPSExt var25 = this.extended;
      int var4;
      if (var25 == null) {
         var4 = 0;
      } else {
         var4 = var25.hashCode();
      }

      int var13 = this.num_ref_idx_l0_active_minus1;
      int var11 = this.num_ref_idx_l1_active_minus1;
      int var14 = this.num_slice_groups_minus1;
      int var15 = this.pic_init_qp_minus26;
      int var12 = this.pic_init_qs_minus26;
      short var5;
      if (this.bottom_field_pic_order_in_frame_present_flag) {
         var5 = 1231;
      } else {
         var5 = 1237;
      }

      int var16 = this.pic_parameter_set_id;
      short var6;
      if (this.redundant_pic_cnt_present_flag) {
         var6 = 1231;
      } else {
         var6 = 1237;
      }

      int var18 = Arrays.hashCode(this.run_length_minus1);
      int var17 = this.seq_parameter_set_id;
      short var7;
      if (this.slice_group_change_direction_flag) {
         var7 = 1231;
      } else {
         var7 = 1237;
      }

      int var21 = this.slice_group_change_rate_minus1;
      int var19 = Arrays.hashCode(this.slice_group_id);
      int var22 = this.slice_group_map_type;
      int var20 = Arrays.hashCode(this.top_left);
      int var23 = this.weighted_bipred_idc;
      if (!this.weighted_pred_flag) {
         var8 = 1237;
      }

      return ((((((((((((((((((((((var10 + 31) * 31 + var9) * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var13) * 31 + var11) * 31 + var14) * 31 + var15) * 31 + var12) * 31 + var5) * 31 + var16) * 31 + var6) * 31 + var18) * 31 + var17) * 31 + var7) * 31 + var21) * 31 + var19) * 31 + var22) * 31 + var20) * 31 + var23) * 31 + var8;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("PictureParameterSet{\n       entropy_coding_mode_flag=");
      var1.append(this.entropy_coding_mode_flag);
      var1.append(",\n       num_ref_idx_l0_active_minus1=");
      var1.append(this.num_ref_idx_l0_active_minus1);
      var1.append(",\n       num_ref_idx_l1_active_minus1=");
      var1.append(this.num_ref_idx_l1_active_minus1);
      var1.append(",\n       slice_group_change_rate_minus1=");
      var1.append(this.slice_group_change_rate_minus1);
      var1.append(",\n       pic_parameter_set_id=");
      var1.append(this.pic_parameter_set_id);
      var1.append(",\n       seq_parameter_set_id=");
      var1.append(this.seq_parameter_set_id);
      var1.append(",\n       pic_order_present_flag=");
      var1.append(this.bottom_field_pic_order_in_frame_present_flag);
      var1.append(",\n       num_slice_groups_minus1=");
      var1.append(this.num_slice_groups_minus1);
      var1.append(",\n       slice_group_map_type=");
      var1.append(this.slice_group_map_type);
      var1.append(",\n       weighted_pred_flag=");
      var1.append(this.weighted_pred_flag);
      var1.append(",\n       weighted_bipred_idc=");
      var1.append(this.weighted_bipred_idc);
      var1.append(",\n       pic_init_qp_minus26=");
      var1.append(this.pic_init_qp_minus26);
      var1.append(",\n       pic_init_qs_minus26=");
      var1.append(this.pic_init_qs_minus26);
      var1.append(",\n       chroma_qp_index_offset=");
      var1.append(this.chroma_qp_index_offset);
      var1.append(",\n       deblocking_filter_control_present_flag=");
      var1.append(this.deblocking_filter_control_present_flag);
      var1.append(",\n       constrained_intra_pred_flag=");
      var1.append(this.constrained_intra_pred_flag);
      var1.append(",\n       redundant_pic_cnt_present_flag=");
      var1.append(this.redundant_pic_cnt_present_flag);
      var1.append(",\n       top_left=");
      var1.append(this.top_left);
      var1.append(",\n       bottom_right=");
      var1.append(this.bottom_right);
      var1.append(",\n       run_length_minus1=");
      var1.append(this.run_length_minus1);
      var1.append(",\n       slice_group_change_direction_flag=");
      var1.append(this.slice_group_change_direction_flag);
      var1.append(",\n       slice_group_id=");
      var1.append(this.slice_group_id);
      var1.append(",\n       extended=");
      var1.append(this.extended);
      var1.append('}');
      return var1.toString();
   }

   public void write(OutputStream var1) throws IOException {
      CAVLCWriter var8 = new CAVLCWriter(var1);
      var8.writeUE(this.pic_parameter_set_id, "PPS: pic_parameter_set_id");
      var8.writeUE(this.seq_parameter_set_id, "PPS: seq_parameter_set_id");
      var8.writeBool(this.entropy_coding_mode_flag, "PPS: entropy_coding_mode_flag");
      var8.writeBool(this.bottom_field_pic_order_in_frame_present_flag, "PPS: pic_order_present_flag");
      var8.writeUE(this.num_slice_groups_minus1, "PPS: num_slice_groups_minus1");
      int var2;
      int var3;
      if (this.num_slice_groups_minus1 > 0) {
         var8.writeUE(this.slice_group_map_type, "PPS: slice_group_map_type");
         int[] var7 = new int[1];
         int[] var5 = new int[1];
         int[] var6 = new int[1];
         var3 = this.slice_group_map_type;
         if (var3 == 0) {
            for(var2 = 0; var2 <= this.num_slice_groups_minus1; ++var2) {
               var8.writeUE(var6[var2], "PPS: ");
            }
         } else if (var3 == 2) {
            for(var2 = 0; var2 < this.num_slice_groups_minus1; ++var2) {
               var8.writeUE(var7[var2], "PPS: ");
               var8.writeUE(var5[var2], "PPS: ");
            }
         } else {
            byte var9 = 3;
            if (var3 != 3 && var3 != 4 && var3 != 5) {
               if (var3 == 6) {
                  var3 = this.num_slice_groups_minus1;
                  if (var3 + 1 <= 4) {
                     if (var3 + 1 > 2) {
                        var9 = 2;
                     } else {
                        var9 = 1;
                     }
                  }

                  var8.writeUE(this.slice_group_id.length, "PPS: ");
                  var3 = 0;

                  while(true) {
                     var5 = this.slice_group_id;
                     if (var3 > var5.length) {
                        break;
                     }

                     var8.writeU(var5[var3], var9);
                     ++var3;
                  }
               }
            } else {
               var8.writeBool(this.slice_group_change_direction_flag, "PPS: slice_group_change_direction_flag");
               var8.writeUE(this.slice_group_change_rate_minus1, "PPS: slice_group_change_rate_minus1");
            }
         }
      }

      var8.writeUE(this.num_ref_idx_l0_active_minus1, "PPS: num_ref_idx_l0_active_minus1");
      var8.writeUE(this.num_ref_idx_l1_active_minus1, "PPS: num_ref_idx_l1_active_minus1");
      var8.writeBool(this.weighted_pred_flag, "PPS: weighted_pred_flag");
      var8.writeNBit((long)this.weighted_bipred_idc, 2, "PPS: weighted_bipred_idc");
      var8.writeSE(this.pic_init_qp_minus26, "PPS: pic_init_qp_minus26");
      var8.writeSE(this.pic_init_qs_minus26, "PPS: pic_init_qs_minus26");
      var8.writeSE(this.chroma_qp_index_offset, "PPS: chroma_qp_index_offset");
      var8.writeBool(this.deblocking_filter_control_present_flag, "PPS: deblocking_filter_control_present_flag");
      var8.writeBool(this.constrained_intra_pred_flag, "PPS: constrained_intra_pred_flag");
      var8.writeBool(this.redundant_pic_cnt_present_flag, "PPS: redundant_pic_cnt_present_flag");
      PPSExt var10 = this.extended;
      if (var10 != null) {
         var8.writeBool(var10.transform_8x8_mode_flag, "PPS: transform_8x8_mode_flag");
         boolean var4;
         if (this.extended.scalindMatrix != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         var8.writeBool(var4, "PPS: scalindMatrix");
         if (this.extended.scalindMatrix != null) {
            for(var2 = 0; var2 < this.extended.transform_8x8_mode_flag * 2 + 6; ++var2) {
               if (var2 < 6) {
                  if (this.extended.scalindMatrix.ScalingList4x4[var2] != null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var8.writeBool(var4, "PPS: ");
                  if (this.extended.scalindMatrix.ScalingList4x4[var2] != null) {
                     this.extended.scalindMatrix.ScalingList4x4[var2].write(var8);
                  }
               } else {
                  ScalingList[] var11 = this.extended.scalindMatrix.ScalingList8x8;
                  var3 = var2 - 6;
                  if (var11[var3] != null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var8.writeBool(var4, "PPS: ");
                  if (this.extended.scalindMatrix.ScalingList8x8[var3] != null) {
                     this.extended.scalindMatrix.ScalingList8x8[var3].write(var8);
                  }
               }
            }
         }

         var8.writeSE(this.extended.second_chroma_qp_index_offset, "PPS: ");
      }

      var8.writeTrailingBits();
   }

   public static class PPSExt {
      public boolean[] pic_scaling_list_present_flag;
      public ScalingMatrix scalindMatrix = new ScalingMatrix();
      public int second_chroma_qp_index_offset;
      public boolean transform_8x8_mode_flag;

      public String toString() {
         StringBuilder var1 = new StringBuilder("PPSExt{transform_8x8_mode_flag=");
         var1.append(this.transform_8x8_mode_flag);
         var1.append(", scalindMatrix=");
         var1.append(this.scalindMatrix);
         var1.append(", second_chroma_qp_index_offset=");
         var1.append(this.second_chroma_qp_index_offset);
         var1.append(", pic_scaling_list_present_flag=");
         var1.append(this.pic_scaling_list_present_flag);
         var1.append('}');
         return var1.toString();
      }
   }
}
