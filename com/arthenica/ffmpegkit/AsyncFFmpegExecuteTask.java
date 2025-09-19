package com.arthenica.ffmpegkit;

import com.arthenica.smartexception.java.Exceptions;

public class AsyncFFmpegExecuteTask implements Runnable {
   private final FFmpegSessionCompleteCallback completeCallback;
   private final FFmpegSession ffmpegSession;

   public AsyncFFmpegExecuteTask(FFmpegSession var1) {
      this.ffmpegSession = var1;
      this.completeCallback = var1.getCompleteCallback();
   }

   public void run() {
      FFmpegKitConfig.ffmpegExecute(this.ffmpegSession);
      FFmpegSessionCompleteCallback var1 = this.completeCallback;
      if (var1 != null) {
         try {
            var1.apply(this.ffmpegSession);
         } catch (Exception var3) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside session complete callback.%s", Exceptions.getStackTraceString(var3)));
         }
      }

      var1 = FFmpegKitConfig.getFFmpegSessionCompleteCallback();
      if (var1 != null) {
         try {
            var1.apply(this.ffmpegSession);
         } catch (Exception var2) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside global complete callback.%s", Exceptions.getStackTraceString(var2)));
         }
      }

   }
}
