package com.liulishuo.filedownloader;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.model.FileDownloadTaskAtom;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.util.Iterator;
import java.util.List;

public class FileDownloader {
   private static final Object INIT_LOST_CONNECTED_HANDLER_LOCK = new Object();
   private static final Object INIT_QUEUES_HANDLER_LOCK = new Object();
   private static final InitConfig initConfig = buildInitConfig();
   private ILostServiceConnectedHandler mLostConnectedHandler;
   private IQueuesHandler mQueuesHandler;

   private FileDownloader() {
      HttpDns.init(KeysConfig.HTTP_DNS_APP_ID, initConfig);
   }

   // $FF: synthetic method
   FileDownloader(Object var1) {
      this();
   }

   private static InitConfig buildInitConfig() {
      return (new InitConfig.Builder()).setEnableHttps(true).setTimeout(2000).setEnableCacheIp(true).setEnableExpiredIp(true).configCacheTtlChanger(FileDownloader$$ExternalSyntheticLambda0.INSTANCE).build();
   }

   public static void disableAvoidDropFrame() {
      setGlobalPost2UIInterval(-1);
   }

   public static void enableAvoidDropFrame() {
      setGlobalPost2UIInterval(10);
   }

   public static FileDownloader getImpl() {
      return FileDownloader.HolderClass.INSTANCE;
   }

   public static void init(Context var0) {
      if (var0 != null) {
         setup(var0);
      } else {
         throw new IllegalArgumentException("the provided context must not be null!");
      }
   }

   public static void init(Context var0, DownloadMgrInitialParams.InitCustomMaker var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(FileDownloader.class, "init Downloader with params: %s %s", var0, var1);
      }

      if (var0 != null) {
         FileDownloadHelper.holdContext(var0.getApplicationContext());
         CustomComponentHolder.getImpl().setInitCustomMaker(var1);
      } else {
         throw new IllegalArgumentException("the provided context must not be null!");
      }
   }

   public static boolean isEnabledAvoidDropFrame() {
      return FileDownloadMessageStation.isIntervalValid();
   }

   // $FF: synthetic method
   static int lambda$buildInitConfig$0(String var0, RequestIpType var1, int var2) {
      if (!TextUtils.equals(var0, "gateway.tope365.com") && !TextUtils.equals(var0, "chin-gw.tope365.com") && !TextUtils.equals(var0, "game.tope365.com") && !TextUtils.equals(var0, "platform-gateway.tope365.com") && !TextUtils.equals(var0, "prod-parent-personalcover.tope365.com") && !TextUtils.equals(var0, "prod-new-student.tope365.com") && !TextUtils.equals(var0, "prod-application-market.tope365.com")) {
         return !var0.startsWith("qa") && !var0.startsWith("dev") ? var2 * 60 * 23 : var2 * 60 * 24;
      } else {
         return var2 * 60 * 12;
      }
   }

   public static void setGlobalHandleSubPackageSize(int var0) {
      if (var0 > 0) {
         FileDownloadMessageStation.SUB_PACKAGE_SIZE = var0;
      } else {
         throw new IllegalArgumentException("sub package size must more than 0");
      }
   }

   public static void setGlobalPost2UIInterval(int var0) {
      FileDownloadMessageStation.INTERVAL = var0;
   }

   public static void setup(Context var0) {
      FileDownloadHelper.holdContext(var0.getApplicationContext());
   }

   public static DownloadMgrInitialParams.InitCustomMaker setupOnApplicationOnCreate(Application var0) {
      FileDownloadHelper.holdContext(var0.getApplicationContext());
      DownloadMgrInitialParams.InitCustomMaker var1 = new DownloadMgrInitialParams.InitCustomMaker();
      CustomComponentHolder.getImpl().setInitCustomMaker(var1);
      return var1;
   }

   public void addServiceConnectListener(FileDownloadConnectListener var1) {
      FileDownloadEventPool.getImpl().addListener("event.service.connect.changed", var1);
   }

   public void bindService() {
      if (!this.isServiceConnected()) {
         FileDownloadServiceProxy.getImpl().bindStartByContext(FileDownloadHelper.getAppContext());
      }

   }

   public void bindService(Runnable var1) {
      if (this.isServiceConnected()) {
         var1.run();
      } else {
         FileDownloadServiceProxy.getImpl().bindStartByContext(FileDownloadHelper.getAppContext(), var1);
      }

   }

   public boolean clear(int var1, String var2) {
      this.pause(var1);
      if (FileDownloadServiceProxy.getImpl().clearTaskData(var1)) {
         File var3 = new File(FileDownloadUtils.getTempPath(var2));
         if (var3.exists()) {
            var3.delete();
         }

         File var4 = new File(var2);
         if (var4.exists()) {
            var4.delete();
         }

         return true;
      } else {
         return false;
      }
   }

   public void clearAllTaskData() {
      this.pauseAll();
      FileDownloadServiceProxy.getImpl().clearAllTaskData();
   }

   public BaseDownloadTask create(String var1) {
      return new DownloadTask(var1);
   }

   ILostServiceConnectedHandler getLostConnectedHandler() {
      if (this.mLostConnectedHandler == null) {
         Object var1 = INIT_LOST_CONNECTED_HANDLER_LOCK;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.mLostConnectedHandler == null) {
                  LostServiceConnectedHandler var2 = new LostServiceConnectedHandler();
                  this.mLostConnectedHandler = var2;
                  this.addServiceConnectListener((FileDownloadConnectListener)var2);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return this.mLostConnectedHandler;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return this.mLostConnectedHandler;
      }
   }

   IQueuesHandler getQueuesHandler() {
      if (this.mQueuesHandler == null) {
         Object var1 = INIT_QUEUES_HANDLER_LOCK;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.mQueuesHandler == null) {
                  QueuesHandler var2 = new QueuesHandler();
                  this.mQueuesHandler = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return this.mQueuesHandler;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return this.mQueuesHandler;
      }
   }

   public long getSoFar(int var1) {
      BaseDownloadTask.IRunningTask var2 = FileDownloadList.getImpl().get(var1);
      return var2 == null ? FileDownloadServiceProxy.getImpl().getSofar(var1) : var2.getOrigin().getLargeFileSoFarBytes();
   }

   public byte getStatus(int var1, String var2) {
      BaseDownloadTask.IRunningTask var5 = FileDownloadList.getImpl().get(var1);
      byte var3;
      if (var5 == null) {
         var3 = FileDownloadServiceProxy.getImpl().getStatus(var1);
      } else {
         var3 = var5.getOrigin().getStatus();
      }

      byte var4 = var3;
      if (var2 != null) {
         var4 = var3;
         if (var3 == 0) {
            var4 = var3;
            if (FileDownloadUtils.isFilenameConverted(FileDownloadHelper.getAppContext())) {
               var4 = var3;
               if ((new File(var2)).exists()) {
                  var4 = -3;
               }
            }
         }
      }

      return var4;
   }

   public byte getStatus(String var1, String var2) {
      return this.getStatus(FileDownloadUtils.generateId(var1, var2), var2);
   }

   public byte getStatusIgnoreCompleted(int var1) {
      return this.getStatus(var1, (String)null);
   }

   public long getTotal(int var1) {
      BaseDownloadTask.IRunningTask var2 = FileDownloadList.getImpl().get(var1);
      return var2 == null ? FileDownloadServiceProxy.getImpl().getTotal(var1) : var2.getOrigin().getLargeFileTotalBytes();
   }

   public FileDownloadLine insureServiceBind() {
      return new FileDownloadLine();
   }

   public FileDownloadLineAsync insureServiceBindAsync() {
      return new FileDownloadLineAsync();
   }

   public boolean isServiceConnected() {
      return FileDownloadServiceProxy.getImpl().isConnected();
   }

   public int pause(int var1) {
      List var2 = FileDownloadList.getImpl().getDownloadingList(var1);
      if (var2 != null && !var2.isEmpty()) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ((BaseDownloadTask.IRunningTask)var3.next()).getOrigin().pause();
         }

         return var2.size();
      } else {
         FileDownloadLog.w(this, "request pause but not exist %d", var1);
         return 0;
      }
   }

   public void pause(FileDownloadListener var1) {
      FileDownloadTaskLauncher.getImpl().expire(var1);
      Iterator var2 = FileDownloadList.getImpl().copy(var1).iterator();

      while(var2.hasNext()) {
         ((BaseDownloadTask.IRunningTask)var2.next()).getOrigin().pause();
      }

   }

   public void pauseAll() {
      FileDownloadTaskLauncher.getImpl().expireAll();
      BaseDownloadTask.IRunningTask[] var3 = FileDownloadList.getImpl().copy();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].getOrigin().pause();
      }

      if (FileDownloadServiceProxy.getImpl().isConnected()) {
         FileDownloadServiceProxy.getImpl().pauseAllTasks();
      } else {
         PauseAllMarker.createMarker();
      }

   }

   public void removeServiceConnectListener(FileDownloadConnectListener var1) {
      FileDownloadEventPool.getImpl().removeListener("event.service.connect.changed", var1);
   }

   public int replaceListener(int var1, FileDownloadListener var2) {
      BaseDownloadTask.IRunningTask var3 = FileDownloadList.getImpl().get(var1);
      if (var3 == null) {
         return 0;
      } else {
         var3.getOrigin().setListener(var2);
         return var3.getOrigin().getId();
      }
   }

   public int replaceListener(String var1, FileDownloadListener var2) {
      return this.replaceListener(var1, FileDownloadUtils.getDefaultSaveFilePath(var1), var2);
   }

   public int replaceListener(String var1, String var2, FileDownloadListener var3) {
      return this.replaceListener(FileDownloadUtils.generateId(var1, var2), var3);
   }

   public boolean setMaxNetworkThreadCount(int var1) {
      if (!FileDownloadList.getImpl().isEmpty()) {
         FileDownloadLog.w(this, "Can't change the max network thread count, because there are actively executing tasks in FileDownloader, please try again after all actively executing tasks are completed or invoking FileDownloader#pauseAll directly.");
         return false;
      } else {
         return FileDownloadServiceProxy.getImpl().setMaxNetworkThreadCount(var1);
      }
   }

   public boolean setTaskCompleted(String var1, String var2, long var3) {
      FileDownloadLog.w(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer");
      return true;
   }

   public boolean setTaskCompleted(List<FileDownloadTaskAtom> var1) {
      FileDownloadLog.w(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer");
      return true;
   }

   public boolean start(FileDownloadListener var1, boolean var2) {
      if (var1 == null) {
         FileDownloadLog.w(this, "Tasks with the listener can't start, because the listener provided is null: [null, %B]", var2);
         return false;
      } else {
         if (var2) {
            var2 = this.getQueuesHandler().startQueueSerial(var1);
         } else {
            var2 = this.getQueuesHandler().startQueueParallel(var1);
         }

         return var2;
      }
   }

   public void startForeground(int var1, Notification var2) {
      FileDownloadServiceProxy.getImpl().startForeground(var1, var2);
   }

   public void stopForeground(boolean var1) {
      FileDownloadServiceProxy.getImpl().stopForeground(var1);
   }

   public void unBindService() {
      if (this.isServiceConnected()) {
         FileDownloadServiceProxy.getImpl().unbindByContext(FileDownloadHelper.getAppContext());
      }

   }

   public boolean unBindServiceIfIdle() {
      if (!this.isServiceConnected()) {
         return false;
      } else if (FileDownloadList.getImpl().isEmpty() && FileDownloadServiceProxy.getImpl().isIdle()) {
         this.unBindService();
         return true;
      } else {
         return false;
      }
   }

   private static final class HolderClass {
      private static final FileDownloader INSTANCE = new FileDownloader();
   }
}
