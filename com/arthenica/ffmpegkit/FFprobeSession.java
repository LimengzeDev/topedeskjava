package com.arthenica.ffmpegkit;

public class FFprobeSession extends AbstractSession implements Session {
   private final FFprobeSessionCompleteCallback completeCallback;

   private FFprobeSession(String[] var1, FFprobeSessionCompleteCallback var2, LogCallback var3, LogRedirectionStrategy var4) {
      super(var1, var3, var4);
      this.completeCallback = var2;
   }

   public static FFprobeSession create(String[] var0) {
      return new FFprobeSession(var0, (FFprobeSessionCompleteCallback)null, (LogCallback)null, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFprobeSession create(String[] var0, FFprobeSessionCompleteCallback var1) {
      return new FFprobeSession(var0, var1, (LogCallback)null, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFprobeSession create(String[] var0, FFprobeSessionCompleteCallback var1, LogCallback var2) {
      return new FFprobeSession(var0, var1, var2, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFprobeSession create(String[] var0, FFprobeSessionCompleteCallback var1, LogCallback var2, LogRedirectionStrategy var3) {
      return new FFprobeSession(var0, var1, var2, var3);
   }

   public FFprobeSessionCompleteCallback getCompleteCallback() {
      return this.completeCallback;
   }

   public boolean isFFmpeg() {
      return false;
   }

   public boolean isFFprobe() {
      return true;
   }

   public boolean isMediaInformation() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FFprobeSession{");
      var1.append("sessionId=");
      var1.append(this.sessionId);
      var1.append(", createTime=");
      var1.append(this.createTime);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", arguments=");
      var1.append(FFmpegKitConfig.argumentsToString(this.arguments));
      var1.append(", logs=");
      var1.append(this.getLogsAsString());
      var1.append(", state=");
      var1.append(this.state);
      var1.append(", returnCode=");
      var1.append(this.returnCode);
      var1.append(", failStackTrace=");
      var1.append('\'');
      var1.append(this.failStackTrace);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
