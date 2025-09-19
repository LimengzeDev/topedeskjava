package com.arthenica.ffmpegkit;

import com.arthenica.smartexception.java.Exceptions;

public class AsyncFFprobeExecuteTask implements Runnable {
   private final FFprobeSessionCompleteCallback completeCallback;
   private final FFprobeSession ffprobeSession;

   public AsyncFFprobeExecuteTask(FFprobeSession var1) {
      this.ffprobeSession = var1;
      this.completeCallback = var1.getCompleteCallback();
   }

   public void run() {
      FFmpegKitConfig.ffprobeExecute(this.ffprobeSession);
      FFprobeSessionCompleteCallback var1 = this.completeCallback;
      if (var1 != null) {
         try {
            var1.apply(this.ffprobeSession);
         } catch (Exception var3) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside session complete callback.%s", Exceptions.getStackTraceString(var3)));
         }
      }

      var1 = FFmpegKitConfig.getFFprobeSessionCompleteCallback();
      if (var1 != null) {
         try {
            var1.apply(this.ffprobeSession);
         } catch (Exception var2) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside global complete callback.%s", Exceptions.getStackTraceString(var2)));
         }
      }

   }
}
