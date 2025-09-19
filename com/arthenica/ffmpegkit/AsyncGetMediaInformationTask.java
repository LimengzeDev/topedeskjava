package com.arthenica.ffmpegkit;

import com.arthenica.smartexception.java.Exceptions;

public class AsyncGetMediaInformationTask implements Runnable {
   private final MediaInformationSessionCompleteCallback completeCallback;
   private final MediaInformationSession mediaInformationSession;
   private final Integer waitTimeout;

   public AsyncGetMediaInformationTask(MediaInformationSession var1) {
      this(var1, 5000);
   }

   public AsyncGetMediaInformationTask(MediaInformationSession var1, Integer var2) {
      this.mediaInformationSession = var1;
      this.completeCallback = var1.getCompleteCallback();
      this.waitTimeout = var2;
   }

   public void run() {
      FFmpegKitConfig.getMediaInformationExecute(this.mediaInformationSession, this.waitTimeout);
      MediaInformationSessionCompleteCallback var1 = this.completeCallback;
      if (var1 != null) {
         try {
            var1.apply(this.mediaInformationSession);
         } catch (Exception var3) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside session complete callback.%s", Exceptions.getStackTraceString(var3)));
         }
      }

      var1 = FFmpegKitConfig.getMediaInformationSessionCompleteCallback();
      if (var1 != null) {
         try {
            var1.apply(this.mediaInformationSession);
         } catch (Exception var2) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside global complete callback.%s", Exceptions.getStackTraceString(var2)));
         }
      }

   }
}
