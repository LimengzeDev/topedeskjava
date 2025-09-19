package com.googlecode.mp4parser.h264.model;

import java.util.Arrays;
import java.util.List;

public class ScalingMatrix {
   public ScalingList[] ScalingList4x4;
   public ScalingList[] ScalingList8x8;

   public String toString() {
      StringBuilder var3 = new StringBuilder("ScalingMatrix{ScalingList4x4=");
      ScalingList[] var1 = this.ScalingList4x4;
      Object var2 = null;
      List var4;
      if (var1 == null) {
         var4 = null;
      } else {
         var4 = Arrays.asList(var1);
      }

      var3.append(var4);
      var3.append("\n");
      var3.append(", ScalingList8x8=");
      var1 = this.ScalingList8x8;
      if (var1 == null) {
         var4 = (List)var2;
      } else {
         var4 = Arrays.asList(var1);
      }

      var3.append(var4);
      var3.append("\n");
      var3.append('}');
      return var3.toString();
   }
}
