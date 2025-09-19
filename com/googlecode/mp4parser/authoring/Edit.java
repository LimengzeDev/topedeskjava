package com.googlecode.mp4parser.authoring;

public class Edit {
   private double mediaRate;
   private long mediaTime;
   private double segmentDuration;
   private long timeScale;

   public Edit(long var1, long var3, double var5, double var7) {
      this.timeScale = var3;
      this.segmentDuration = var7;
      this.mediaTime = var1;
      this.mediaRate = var5;
   }

   public double getMediaRate() {
      return this.mediaRate;
   }

   public long getMediaTime() {
      return this.mediaTime;
   }

   public double getSegmentDuration() {
      return this.segmentDuration;
   }

   public long getTimeScale() {
      return this.timeScale;
   }
}
