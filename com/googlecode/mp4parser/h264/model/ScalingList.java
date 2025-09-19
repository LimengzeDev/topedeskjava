package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import com.googlecode.mp4parser.h264.write.CAVLCWriter;
import java.io.IOException;

public class ScalingList {
   public int[] scalingList;
   public boolean useDefaultScalingMatrixFlag;

   public static ScalingList read(CAVLCReader var0, int var1) throws IOException {
      ScalingList var8 = new ScalingList();
      var8.scalingList = new int[var1];
      int var5 = 8;
      int var3 = 8;

      int var2;
      for(int var4 = 0; var4 < var1; var5 = var2) {
         var2 = var5;
         if (var5 != 0) {
            var2 = (var0.readSE("deltaScale") + var3 + 256) % 256;
            boolean var6;
            if (var4 == 0 && var2 == 0) {
               var6 = true;
            } else {
               var6 = false;
            }

            var8.useDefaultScalingMatrixFlag = var6;
         }

         int[] var7 = var8.scalingList;
         if (var2 != 0) {
            var3 = var2;
         }

         var7[var4] = var3;
         var3 = var7[var4];
         ++var4;
      }

      return var8;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("ScalingList{scalingList=");
      var1.append(this.scalingList);
      var1.append(", useDefaultScalingMatrixFlag=");
      var1.append(this.useDefaultScalingMatrixFlag);
      var1.append('}');
      return var1.toString();
   }

   public void write(CAVLCWriter var1) throws IOException {
      boolean var4 = this.useDefaultScalingMatrixFlag;
      int var2 = 0;
      if (var4) {
         var1.writeSE(0, "SPS: ");
      } else {
         int var3 = 8;

         while(true) {
            int[] var5 = this.scalingList;
            if (var2 >= var5.length) {
               return;
            }

            var1.writeSE(var5[var2] - var3 - 256, "SPS: ");
            var3 = this.scalingList[var2];
            ++var2;
         }
      }
   }
}
