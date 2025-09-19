package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.FileDownloadServiceProxy;
import com.liulishuo.filedownloader.i.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import java.lang.ref.WeakReference;

public class FDServiceSharedHandler extends IFileDownloadIPCService.Stub implements IFileDownloadServiceHandler {
   private final FileDownloadManager downloadManager;
   private final WeakReference<FileDownloadService> wService;

   FDServiceSharedHandler(WeakReference<FileDownloadService> var1, FileDownloadManager var2) {
      this.wService = var1;
      this.downloadManager = var2;
   }

   public boolean checkDownloading(String var1, String var2) {
      return this.downloadManager.isDownloading(var1, var2);
   }

   public void clearAllTaskData() {
      this.downloadManager.clearAllTaskData();
   }

   public boolean clearTaskData(int var1) {
      return this.downloadManager.clearTaskData(var1);
   }

   public long getSofar(int var1) {
      return this.downloadManager.getSoFar(var1);
   }

   public byte getStatus(int var1) {
      return this.downloadManager.getStatus(var1);
   }

   public long getTotal(int var1) {
      return this.downloadManager.getTotal(var1);
   }

   public boolean isIdle() {
      return this.downloadManager.isIdle();
   }

   public IBinder onBind(Intent var1) {
      return null;
   }

   public void onDestroy() {
      FileDownloadServiceProxy.getConnectionListener().onDisconnected();
   }

   public void onStartCommand(Intent var1, int var2, int var3) {
      FileDownloadServiceProxy.getConnectionListener().onConnected(this);
   }

   public boolean pause(int var1) {
      return this.downloadManager.pause(var1);
   }

   public void pauseAllTasks() {
      this.downloadManager.pauseAll();
   }

   public void registerCallback(IFileDownloadIPCCallback var1) {
   }

   public boolean setMaxNetworkThreadCount(int var1) {
      return this.downloadManager.setMaxNetworkThreadCount(var1);
   }

   public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      this.downloadManager.start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void startForeground(int var1, Notification var2) {
      WeakReference var3 = this.wService;
      if (var3 != null && var3.get() != null) {
         ((FileDownloadService)this.wService.get()).startForeground(var1, var2);
      }

   }

   public void stopForeground(boolean var1) {
      WeakReference var2 = this.wService;
      if (var2 != null && var2.get() != null) {
         ((FileDownloadService)this.wService.get()).stopForeground(var1);
      }

   }

   public void unregisterCallback(IFileDownloadIPCCallback var1) {
   }

   public interface FileDownloadServiceSharedConnection {
      void onConnected(FDServiceSharedHandler var1);

      void onDisconnected();
   }
}
