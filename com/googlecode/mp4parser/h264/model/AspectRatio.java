package com.googlecode.mp4parser.h264.model;

public class AspectRatio {
   public static final AspectRatio Extended_SAR = new AspectRatio(255);
   private int value;

   private AspectRatio(int var1) {
      this.value = var1;
   }

   public static AspectRatio fromValue(int var0) {
      AspectRatio var1 = Extended_SAR;
      return var0 == var1.value ? var1 : new AspectRatio(var0);
   }

   public int getValue() {
      return this.value;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("AspectRatio{");
      var1.append("value=");
      var1.append(this.value);
      var1.append('}');
      return var1.toString();
   }
}
