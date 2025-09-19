package com.mp4parser.streaming.extensions;

import com.mp4parser.streaming.TrackExtension;

public class NameTrackExtension implements TrackExtension {
   private String name;

   public static NameTrackExtension create(String var0) {
      NameTrackExtension var1 = new NameTrackExtension();
      var1.name = var0;
      return var1;
   }

   public String getName() {
      return this.name;
   }
}
