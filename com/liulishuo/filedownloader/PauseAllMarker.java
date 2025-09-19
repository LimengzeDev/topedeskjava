package com.liulishuo.filedownloader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.io.File;
import java.io.IOException;

public class PauseAllMarker implements Handler.Callback {
   private static final String MAKER_FILE_NAME = ".filedownloader_pause_all_marker.b";
   private static final Long PAUSE_ALL_CHECKER_PERIOD = 1000L;
   private static final int PAUSE_ALL_CHECKER_WHAT = 0;
   private static File markerFile;
   private HandlerThread pauseAllChecker;
   private Handler pauseAllHandler;
   private final IFileDownloadIPCService serviceHandler;

   public PauseAllMarker(IFileDownloadIPCService var1) {
      this.serviceHandler = var1;
   }

   public static void clearMarker() {
      File var0 = markerFile();
      if (var0.exists()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("delete marker file ");
         var1.append(var0.delete());
         FileDownloadLog.d(PauseAllMarker.class, var1.toString());
      }

   }

   public static void createMarker() {
      Class var1 = PauseAllMarker.class;
      File var2 = markerFile();
      if (!var2.getParentFile().exists()) {
         var2.getParentFile().mkdirs();
      }

      StringBuilder var3;
      if (var2.exists()) {
         var3 = new StringBuilder();
         var3.append("marker file ");
         var3.append(var2.getAbsolutePath());
         var3.append(" exists");
         FileDownloadLog.w(var1, var3.toString());
      } else {
         try {
            boolean var0 = var2.createNewFile();
            var3 = new StringBuilder();
            var3.append("create marker file");
            var3.append(var2.getAbsolutePath());
            var3.append(" ");
            var3.append(var0);
            FileDownloadLog.d(var1, var3.toString());
         } catch (IOException var4) {
            FileDownloadLog.e(var1, "create marker file failed", var4);
         }

      }
   }

   private static boolean isMarked() {
      return markerFile().exists();
   }

   private static File markerFile() {
      if (markerFile == null) {
         Context var0 = FileDownloadHelper.getAppContext();
         StringBuilder var1 = new StringBuilder();
         var1.append(var0.getCacheDir());
         var1.append(File.separator);
         var1.append(".filedownloader_pause_all_marker.b");
         markerFile = new File(var1.toString());
      }

      return markerFile;
   }

   public boolean handleMessage(Message var1) {
      if (isMarked()) {
         try {
            this.serviceHandler.pauseAllTasks();
         } catch (RemoteException var4) {
            FileDownloadLog.e(this, var4, "pause all failed");
         } finally {
            clearMarker();
         }
      }

      this.pauseAllHandler.sendEmptyMessageDelayed(0, PAUSE_ALL_CHECKER_PERIOD);
      return true;
   }

   public void startPauseAllLooperCheck() {
      HandlerThread var1 = new HandlerThread("PauseAllChecker");
      this.pauseAllChecker = var1;
      var1.start();
      Handler var2 = new Handler(this.pauseAllChecker.getLooper(), this);
      this.pauseAllHandler = var2;
      var2.sendEmptyMessageDelayed(0, PAUSE_ALL_CHECKER_PERIOD);
   }

   public void stopPauseAllLooperCheck() {
      this.pauseAllHandler.removeMessages(0);
      this.pauseAllChecker.quit();
   }
}
