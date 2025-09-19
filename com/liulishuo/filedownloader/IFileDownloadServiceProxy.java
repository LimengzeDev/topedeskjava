package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

public interface IFileDownloadServiceProxy {
   void bindStartByContext(Context var1);

   void bindStartByContext(Context var1, Runnable var2);

   void clearAllTaskData();

   boolean clearTaskData(int var1);

   long getSofar(int var1);

   byte getStatus(int var1);

   long getTotal(int var1);

   boolean isConnected();

   boolean isDownloading(String var1, String var2);

   boolean isIdle();

   boolean isRunServiceForeground();

   boolean pause(int var1);

   void pauseAllTasks();

   boolean setMaxNetworkThreadCount(int var1);

   boolean start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9);

   void startForeground(int var1, Notification var2);

   void stopForeground(boolean var1);

   void unbindByContext(Context var1);
}
