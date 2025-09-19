package com.googlecode.mp4parser.authoring.tracks.h264;

import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;

class H264TrackImpl$1FirstVclNalDetector {
   boolean bottom_field_flag;
   int delta_pic_order_cnt_0;
   int delta_pic_order_cnt_1;
   int delta_pic_order_cnt_bottom;
   boolean field_pic_flag;
   int frame_num;
   boolean idrPicFlag;
   int idr_pic_id;
   int nal_ref_idc;
   int pic_order_cnt_lsb;
   int pic_order_cnt_type;
   int pic_parameter_set_id;
   final H264TrackImpl this$0;

   public H264TrackImpl$1FirstVclNalDetector(H264TrackImpl var1, ByteBuffer var2, int var3, int var4) {
      this.this$0 = var1;
      InputStream var8 = H264TrackImpl.access$1(var1.new ByteBufferBackedInputStream(var2));
      Map var7 = var1.spsIdToSps;
      Map var6 = var1.ppsIdToPps;
      boolean var5;
      if (var4 == 5) {
         var5 = true;
      } else {
         var5 = false;
      }

      SliceHeader var9 = new SliceHeader(var8, var7, var6, var5);
      this.frame_num = var9.frame_num;
      this.pic_parameter_set_id = var9.pic_parameter_set_id;
      this.field_pic_flag = var9.field_pic_flag;
      this.bottom_field_flag = var9.bottom_field_flag;
      this.nal_ref_idc = var3;
      this.pic_order_cnt_type = ((SeqParameterSet)var1.spsIdToSps.get(((PictureParameterSet)var1.ppsIdToPps.get(var9.pic_parameter_set_id)).seq_parameter_set_id)).pic_order_cnt_type;
      this.delta_pic_order_cnt_bottom = var9.delta_pic_order_cnt_bottom;
      this.pic_order_cnt_lsb = var9.pic_order_cnt_lsb;
      this.delta_pic_order_cnt_0 = var9.delta_pic_order_cnt_0;
      this.delta_pic_order_cnt_1 = var9.delta_pic_order_cnt_1;
      this.idr_pic_id = var9.idr_pic_id;
   }

   boolean isFirstInNew(H264TrackImpl$1FirstVclNalDetector var1) {
      if (var1.frame_num != this.frame_num) {
         return true;
      } else if (var1.pic_parameter_set_id != this.pic_parameter_set_id) {
         return true;
      } else {
         boolean var3 = var1.field_pic_flag;
         if (var3 != this.field_pic_flag) {
            return true;
         } else if (var3 && var1.bottom_field_flag != this.bottom_field_flag) {
            return true;
         } else if (var1.nal_ref_idc != this.nal_ref_idc) {
            return true;
         } else {
            int var2 = var1.pic_order_cnt_type;
            if (var2 == 0 && this.pic_order_cnt_type == 0) {
               if (var1.pic_order_cnt_lsb != this.pic_order_cnt_lsb) {
                  return true;
               }

               if (var1.delta_pic_order_cnt_bottom != this.delta_pic_order_cnt_bottom) {
                  return true;
               }
            }

            if (var2 == 1 && this.pic_order_cnt_type == 1) {
               if (var1.delta_pic_order_cnt_0 != this.delta_pic_order_cnt_0) {
                  return true;
               }

               if (var1.delta_pic_order_cnt_1 != this.delta_pic_order_cnt_1) {
                  return true;
               }
            }

            var3 = var1.idrPicFlag;
            boolean var4 = this.idrPicFlag;
            if (var3 != var4) {
               return true;
            } else {
               return var3 && var4 && var1.idr_pic_id != this.idr_pic_id;
            }
         }
      }
   }
}
