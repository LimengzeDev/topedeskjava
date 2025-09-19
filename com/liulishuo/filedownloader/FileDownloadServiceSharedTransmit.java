package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;
import com.liulishuo.filedownloader.services.FileDownloadService;
import com.liulishuo.filedownloader.util.DownloadServiceNotConnectedHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class FileDownloadServiceSharedTransmit implements IFileDownloadServiceProxy, FDServiceSharedHandler.FileDownloadServiceSharedConnection {
   private static final Class<?> SERVICE_CLASS = FileDownloadService.SharedMainProcessService.class;
   private final ArrayList<Runnable> connectedRunnableList = new ArrayList();
   private FDServiceSharedHandler handler;
   private boolean runServiceForeground = false;

   public void bindStartByContext(Context var1) {
      this.bindStartByContext(var1, (Runnable)null);
   }

   public void bindStartByContext(Context var1, Runnable var2) {
      if (var2 != null && !this.connectedRunnableList.contains(var2)) {
         this.connectedRunnableList.add(var2);
      }

      Intent var4 = new Intent(var1, SERVICE_CLASS);
      boolean var3 = FileDownloadUtils.needMakeServiceForeground(var1);
      this.runServiceForeground = var3;
      var4.putExtra("is_foreground", var3);
      if (this.runServiceForeground) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "start foreground service");
         }

         if (VERSION.SDK_INT >= 26) {
            var1.startForegroundService(var4);
         }
      } else {
         var1.startService(var4);
      }

   }

   public void clearAllTaskData() {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.clearAllTaskData();
      } else {
         this.handler.clearAllTaskData();
      }
   }

   public boolean clearTaskData(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.clearTaskData(var1) : this.handler.clearTaskData(var1);
   }

   public long getSofar(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.getSofar(var1) : this.handler.getSofar(var1);
   }

   public byte getStatus(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.getStatus(var1) : this.handler.getStatus(var1);
   }

   public long getTotal(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.getTotal(var1) : this.handler.getTotal(var1);
   }

   public boolean isConnected() {
      boolean var1;
      if (this.handler != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDownloading(String var1, String var2) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.isDownloading(var1, var2) : this.handler.checkDownloading(var1, var2);
   }

   public boolean isIdle() {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.isIdle() : this.handler.isIdle();
   }

   public boolean isRunServiceForeground() {
      return this.runServiceForeground;
   }

   public void onConnected(FDServiceSharedHandler var1) {
      this.handler = var1;
      List var2 = (List)this.connectedRunnableList.clone();
      this.connectedRunnableList.clear();
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         ((Runnable)var3.next()).run();
      }

      FileDownloadEventPool.getImpl().asyncPublishInNewThread(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, SERVICE_CLASS));
   }

   public void onDisconnected() {
      this.handler = null;
      FileDownloadEventPool.getImpl().asyncPublishInNewThread(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, SERVICE_CLASS));
   }

   public boolean pause(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.pause(var1) : this.handler.pause(var1);
   }

   public void pauseAllTasks() {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.pauseAllTasks();
      } else {
         this.handler.pauseAllTasks();
      }
   }

   public boolean setMaxNetworkThreadCount(int var1) {
      return !this.isConnected() ? DownloadServiceNotConnectedHelper.setMaxNetworkThreadCount(var1) : this.handler.setMaxNetworkThreadCount(var1);
   }

   public boolean start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.start(var1, var2, var3);
      } else {
         this.handler.start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         return true;
      }
   }

   public void startForeground(int var1, Notification var2) {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.startForeground(var1, var2);
      } else {
         this.handler.startForeground(var1, var2);
      }
   }

   public void stopForeground(boolean var1) {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.stopForeground(var1);
      } else {
         this.handler.stopForeground(var1);
         this.runServiceForeground = false;
      }
   }

   public void unbindByContext(Context var1) {
      var1.stopService(new Intent(var1, SERVICE_CLASS));
      this.handler = null;
   }
}
