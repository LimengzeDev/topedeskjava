package com.airbnb.lottie.model;

public class Marker {
   private static final String CARRIAGE_RETURN = "\r";
   public final float durationFrames;
   private final String name;
   public final float startFrame;

   public Marker(String var1, float var2, float var3) {
      this.name = var1;
      this.durationFrames = var3;
      this.startFrame = var2;
   }

   public boolean matchesName(String var1) {
      boolean var3 = this.name.equalsIgnoreCase(var1);
      boolean var2 = true;
      if (var3) {
         return true;
      } else {
         if (this.name.endsWith("\r")) {
            String var4 = this.name;
            if (var4.substring(0, var4.length() - 1).equalsIgnoreCase(var1)) {
               return var2;
            }
         }

         var2 = false;
         return var2;
      }
   }
}
