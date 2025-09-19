package com.arthenica.ffmpegkit;

public class MediaInformationSession extends AbstractSession implements Session {
   private final MediaInformationSessionCompleteCallback completeCallback;
   private MediaInformation mediaInformation;

   private MediaInformationSession(String[] var1, MediaInformationSessionCompleteCallback var2, LogCallback var3) {
      super(var1, var3, LogRedirectionStrategy.NEVER_PRINT_LOGS);
      this.completeCallback = var2;
   }

   public static MediaInformationSession create(String[] var0) {
      return new MediaInformationSession(var0, (MediaInformationSessionCompleteCallback)null, (LogCallback)null);
   }

   public static MediaInformationSession create(String[] var0, MediaInformationSessionCompleteCallback var1) {
      return new MediaInformationSession(var0, var1, (LogCallback)null);
   }

   public static MediaInformationSession create(String[] var0, MediaInformationSessionCompleteCallback var1, LogCallback var2) {
      return new MediaInformationSession(var0, var1, var2);
   }

   public MediaInformationSessionCompleteCallback getCompleteCallback() {
      return this.completeCallback;
   }

   public MediaInformation getMediaInformation() {
      return this.mediaInformation;
   }

   public boolean isFFmpeg() {
      return false;
   }

   public boolean isFFprobe() {
      return false;
   }

   public boolean isMediaInformation() {
      return true;
   }

   public void setMediaInformation(MediaInformation var1) {
      this.mediaInformation = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MediaInformationSession{");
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
