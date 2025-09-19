package com.liulishuo.filedownloader.services;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Build.VERSION;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.lang.ref.WeakReference;

public class FileDownloadService extends Service {
   private IFileDownloadServiceHandler handler;
   private PauseAllMarker pauseAllMarker;

   private void inspectRunServiceForeground(Intent var1) {
      if (var1 != null) {
         if (var1.getBooleanExtra("is_foreground", false)) {
            ForegroundServiceConfig var3 = CustomComponentHolder.getImpl().getForegroundConfigInstance();
            if (var3.isNeedRecreateChannelId() && VERSION.SDK_INT >= 26) {
               NotificationChannel var4 = new NotificationChannel(var3.getNotificationChannelId(), var3.getNotificationChannelName(), 2);
               NotificationManager var2 = (NotificationManager)this.getSystemService("notification");
               if (var2 == null) {
                  return;
               }

               var2.createNotificationChannel(var4);
            }

            this.startForeground(var3.getNotificationId(), var3.getNotification(this));
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "run service foreground with config: %s", var3);
            }
         }

      }
   }

   public IBinder onBind(Intent var1) {
      return this.handler.onBind(var1);
   }

   public void onCreate() {
      super.onCreate();
      FileDownloadHelper.holdContext(this);

      try {
         FileDownloadUtils.setMinProgressStep(FileDownloadProperties.getImpl().downloadMinProgressStep);
         FileDownloadUtils.setMinProgressTime(FileDownloadProperties.getImpl().downloadMinProgressTime);
      } catch (IllegalAccessException var2) {
         var2.printStackTrace();
      }

      FileDownloadManager var1 = new FileDownloadManager();
      if (FileDownloadProperties.getImpl().processNonSeparate) {
         this.handler = new FDServiceSharedHandler(new WeakReference(this), var1);
      } else {
         this.handler = new FDServiceSeparateHandler(new WeakReference(this), var1);
      }

      PauseAllMarker.clearMarker();
      PauseAllMarker var3 = new PauseAllMarker((IFileDownloadIPCService)this.handler);
      this.pauseAllMarker = var3;
      var3.startPauseAllLooperCheck();
   }

   public void onDestroy() {
      this.pauseAllMarker.stopPauseAllLooperCheck();
      this.stopForeground(true);
      super.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      this.handler.onStartCommand(var1, var2, var3);
      this.inspectRunServiceForeground(var1);
      return 1;
   }

   public static class SeparateProcessService extends FileDownloadService {
   }

   public static class SharedMainProcessService extends FileDownloadService {
   }
}
