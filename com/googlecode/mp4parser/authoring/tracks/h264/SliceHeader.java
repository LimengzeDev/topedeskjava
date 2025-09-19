package com.googlecode.mp4parser.authoring.tracks.h264;

import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class SliceHeader {
   public boolean bottom_field_flag = false;
   public int colour_plane_id;
   public int delta_pic_order_cnt_0;
   public int delta_pic_order_cnt_1;
   public int delta_pic_order_cnt_bottom;
   public boolean field_pic_flag = false;
   public int first_mb_in_slice;
   public int frame_num;
   public int idr_pic_id;
   public int pic_order_cnt_lsb;
   public int pic_parameter_set_id;
   PictureParameterSet pps;
   public SliceType slice_type;
   SeqParameterSet sps;

   public SliceHeader(InputStream var1, Map<Integer, SeqParameterSet> var2, Map<Integer, PictureParameterSet> var3, boolean var4) {
      IOException var10000;
      label134: {
         CAVLCReader var7;
         boolean var10001;
         label135: {
            label136: {
               label139: {
                  label138: {
                     label124: {
                        try {
                           var1.read();
                           var7 = new CAVLCReader(var1);
                           this.first_mb_in_slice = var7.readUE("SliceHeader: first_mb_in_slice");
                           switch (var7.readUE("SliceHeader: slice_type")) {
                              case 0:
                              case 5:
                                 break;
                              case 1:
                              case 6:
                                 break label136;
                              case 2:
                              case 7:
                                 break label139;
                              case 3:
                              case 8:
                                 break label138;
                              case 4:
                              case 9:
                                 break label124;
                              default:
                                 break label135;
                           }
                        } catch (IOException var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label134;
                        }

                        try {
                           this.slice_type = SliceHeader.SliceType.P;
                           break label135;
                        } catch (IOException var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label134;
                        }
                     }

                     try {
                        this.slice_type = SliceHeader.SliceType.SI;
                        break label135;
                     } catch (IOException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label134;
                     }
                  }

                  try {
                     this.slice_type = SliceHeader.SliceType.SP;
                     break label135;
                  } catch (IOException var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label134;
                  }
               }

               try {
                  this.slice_type = SliceHeader.SliceType.I;
                  break label135;
               } catch (IOException var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label134;
               }
            }

            try {
               this.slice_type = SliceHeader.SliceType.B;
            } catch (IOException var15) {
               var10000 = var15;
               var10001 = false;
               break label134;
            }
         }

         try {
            int var5 = var7.readUE("SliceHeader: pic_parameter_set_id");
            this.pic_parameter_set_id = var5;
            PictureParameterSet var20 = (PictureParameterSet)var3.get(var5);
            this.pps = var20;
            SeqParameterSet var21 = (SeqParameterSet)var2.get(var20.seq_parameter_set_id);
            this.sps = var21;
            if (var21.residual_color_transform_flag) {
               this.colour_plane_id = var7.readU(2, "SliceHeader: colour_plane_id");
            }
         } catch (IOException var13) {
            var10000 = var13;
            var10001 = false;
            break label134;
         }

         label88: {
            boolean var6;
            try {
               this.frame_num = var7.readU(this.sps.log2_max_frame_num_minus4 + 4, "SliceHeader: frame_num");
               if (this.sps.frame_mbs_only_flag) {
                  break label88;
               }

               var6 = var7.readBool("SliceHeader: field_pic_flag");
               this.field_pic_flag = var6;
            } catch (IOException var12) {
               var10000 = var12;
               var10001 = false;
               break label134;
            }

            if (var6) {
               try {
                  this.bottom_field_flag = var7.readBool("SliceHeader: bottom_field_flag");
               } catch (IOException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label134;
               }
            }
         }

         if (var4) {
            try {
               this.idr_pic_id = var7.readUE("SliceHeader: idr_pic_id");
            } catch (IOException var10) {
               var10000 = var10;
               var10001 = false;
               break label134;
            }
         }

         try {
            if (this.sps.pic_order_cnt_type == 0) {
               this.pic_order_cnt_lsb = var7.readU(this.sps.log2_max_pic_order_cnt_lsb_minus4 + 4, "SliceHeader: pic_order_cnt_lsb");
               if (this.pps.bottom_field_pic_order_in_frame_present_flag && !this.field_pic_flag) {
                  this.delta_pic_order_cnt_bottom = var7.readSE("SliceHeader: delta_pic_order_cnt_bottom");
               }
            }
         } catch (IOException var9) {
            var10000 = var9;
            var10001 = false;
            break label134;
         }

         try {
            if (this.sps.pic_order_cnt_type == 1 && !this.sps.delta_pic_order_always_zero_flag) {
               this.delta_pic_order_cnt_0 = var7.readSE("delta_pic_order_cnt_0");
               if (this.pps.bottom_field_pic_order_in_frame_present_flag && !this.field_pic_flag) {
                  this.delta_pic_order_cnt_1 = var7.readSE("delta_pic_order_cnt_1");
               }
            }

            return;
         } catch (IOException var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      IOException var22 = var10000;
      throw new RuntimeException(var22);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("SliceHeader{first_mb_in_slice=");
      var1.append(this.first_mb_in_slice);
      var1.append(", slice_type=");
      var1.append(this.slice_type);
      var1.append(", pic_parameter_set_id=");
      var1.append(this.pic_parameter_set_id);
      var1.append(", colour_plane_id=");
      var1.append(this.colour_plane_id);
      var1.append(", frame_num=");
      var1.append(this.frame_num);
      var1.append(", field_pic_flag=");
      var1.append(this.field_pic_flag);
      var1.append(", bottom_field_flag=");
      var1.append(this.bottom_field_flag);
      var1.append(", idr_pic_id=");
      var1.append(this.idr_pic_id);
      var1.append(", pic_order_cnt_lsb=");
      var1.append(this.pic_order_cnt_lsb);
      var1.append(", delta_pic_order_cnt_bottom=");
      var1.append(this.delta_pic_order_cnt_bottom);
      var1.append('}');
      return var1.toString();
   }

   public static enum SliceType {
      B;

      private static final SliceType[] ENUM$VALUES;
      I,
      P,
      SI,
      SP;

      static {
         SliceType var1 = new SliceType("P", 0);
         P = var1;
         SliceType var3 = new SliceType("B", 1);
         B = var3;
         SliceType var4 = new SliceType("I", 2);
         I = var4;
         SliceType var0 = new SliceType("SP", 3);
         SP = var0;
         SliceType var2 = new SliceType("SI", 4);
         SI = var2;
         ENUM$VALUES = new SliceType[]{var1, var3, var4, var0, var2};
      }
   }
}
