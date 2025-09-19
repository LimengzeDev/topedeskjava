package com.arthenica.ffmpegkit;

public class Statistics {
   private double bitrate;
   private long sessionId;
   private long size;
   private double speed;
   private double time;
   private float videoFps;
   private int videoFrameNumber;
   private float videoQuality;

   public Statistics(long var1, int var3, float var4, float var5, long var6, double var8, double var10, double var12) {
      this.sessionId = var1;
      this.videoFrameNumber = var3;
      this.videoFps = var4;
      this.videoQuality = var5;
      this.size = var6;
      this.time = var8;
      this.bitrate = var10;
      this.speed = var12;
   }

   public double getBitrate() {
      return this.bitrate;
   }

   public long getSessionId() {
      return this.sessionId;
   }

   public long getSize() {
      return this.size;
   }

   public double getSpeed() {
      return this.speed;
   }

   public double getTime() {
      return this.time;
   }

   public float getVideoFps() {
      return this.videoFps;
   }

   public int getVideoFrameNumber() {
      return this.videoFrameNumber;
   }

   public float getVideoQuality() {
      return this.videoQuality;
   }

   public void setBitrate(double var1) {
      this.bitrate = var1;
   }

   public void setSessionId(long var1) {
      this.sessionId = var1;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public void setSpeed(double var1) {
      this.speed = var1;
   }

   public void setTime(double var1) {
      this.time = var1;
   }

   public void setVideoFps(float var1) {
      this.videoFps = var1;
   }

   public void setVideoFrameNumber(int var1) {
      this.videoFrameNumber = var1;
   }

   public void setVideoQuality(float var1) {
      this.videoQuality = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Statistics{");
      var1.append("sessionId=");
      var1.append(this.sessionId);
      var1.append(", videoFrameNumber=");
      var1.append(this.videoFrameNumber);
      var1.append(", videoFps=");
      var1.append(this.videoFps);
      var1.append(", videoQuality=");
      var1.append(this.videoQuality);
      var1.append(", size=");
      var1.append(this.size);
      var1.append(", time=");
      var1.append(this.time);
      var1.append(", bitrate=");
      var1.append(this.bitrate);
      var1.append(", speed=");
      var1.append(this.speed);
      var1.append('}');
      return var1.toString();
   }
}
