package com.liulishuo.filedownloader;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FileDownloadQueueSet {
   private Integer autoRetryTimes;
   private Integer callbackProgressMinIntervalMillis;
   private Integer callbackProgressTimes;
   private String directory;
   private Boolean isForceReDownload;
   private boolean isSerial;
   private Boolean isWifiRequired;
   private Boolean syncCallback;
   private Object tag;
   private FileDownloadListener target;
   private List<BaseDownloadTask.FinishListener> taskFinishListenerList;
   private BaseDownloadTask[] tasks;

   public FileDownloadQueueSet(FileDownloadListener var1) {
      if (var1 != null) {
         this.target = var1;
      } else {
         throw new IllegalArgumentException("create FileDownloadQueueSet must with valid target!");
      }
   }

   public FileDownloadQueueSet addTaskFinishListener(BaseDownloadTask.FinishListener var1) {
      if (this.taskFinishListenerList == null) {
         this.taskFinishListenerList = new ArrayList();
      }

      this.taskFinishListenerList.add(var1);
      return this;
   }

   public FileDownloadQueueSet disableCallbackProgressTimes() {
      return this.setCallbackProgressTimes(0);
   }

   public FileDownloadQueueSet downloadSequentially(List<BaseDownloadTask> var1) {
      this.isSerial = true;
      BaseDownloadTask[] var2 = new BaseDownloadTask[var1.size()];
      this.tasks = var2;
      var1.toArray(var2);
      return this;
   }

   public FileDownloadQueueSet downloadSequentially(BaseDownloadTask... var1) {
      this.isSerial = true;
      this.tasks = var1;
      return this;
   }

   public FileDownloadQueueSet downloadTogether(List<BaseDownloadTask> var1) {
      this.isSerial = false;
      BaseDownloadTask[] var2 = new BaseDownloadTask[var1.size()];
      this.tasks = var2;
      var1.toArray(var2);
      return this;
   }

   public FileDownloadQueueSet downloadTogether(BaseDownloadTask... var1) {
      this.isSerial = false;
      this.tasks = var1;
      return this;
   }

   public FileDownloadQueueSet ignoreEachTaskInternalProgress() {
      this.setCallbackProgressTimes(-1);
      return this;
   }

   public void reuseAndStart() {
      BaseDownloadTask[] var3 = this.tasks;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].reuse();
      }

      this.start();
   }

   public FileDownloadQueueSet setAutoRetryTimes(int var1) {
      this.autoRetryTimes = var1;
      return this;
   }

   public FileDownloadQueueSet setCallbackProgressMinInterval(int var1) {
      this.callbackProgressMinIntervalMillis = var1;
      return this;
   }

   public FileDownloadQueueSet setCallbackProgressTimes(int var1) {
      this.callbackProgressTimes = var1;
      return this;
   }

   public FileDownloadQueueSet setDirectory(String var1) {
      this.directory = var1;
      return this;
   }

   public FileDownloadQueueSet setForceReDownload(boolean var1) {
      this.isForceReDownload = var1;
      return this;
   }

   public FileDownloadQueueSet setSyncCallback(boolean var1) {
      this.syncCallback = var1;
      return this;
   }

   public FileDownloadQueueSet setTag(Object var1) {
      this.tag = var1;
      return this;
   }

   public FileDownloadQueueSet setWifiRequired(boolean var1) {
      this.isWifiRequired = var1;
      return this;
   }

   public void start() {
      BaseDownloadTask[] var4 = this.tasks;
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         BaseDownloadTask var3 = var4[var1];
         var3.setListener(this.target);
         Integer var5 = this.autoRetryTimes;
         if (var5 != null) {
            var3.setAutoRetryTimes(var5);
         }

         Boolean var6 = this.syncCallback;
         if (var6 != null) {
            var3.setSyncCallback(var6);
         }

         var6 = this.isForceReDownload;
         if (var6 != null) {
            var3.setForceReDownload(var6);
         }

         var5 = this.callbackProgressTimes;
         if (var5 != null) {
            var3.setCallbackProgressTimes(var5);
         }

         var5 = this.callbackProgressMinIntervalMillis;
         if (var5 != null) {
            var3.setCallbackProgressMinInterval(var5);
         }

         Object var7 = this.tag;
         if (var7 != null) {
            var3.setTag(var7);
         }

         List var8 = this.taskFinishListenerList;
         if (var8 != null) {
            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               var3.addFinishListener((BaseDownloadTask.FinishListener)var9.next());
            }
         }

         String var10 = this.directory;
         if (var10 != null) {
            var3.setPath(var10, true);
         }

         var6 = this.isWifiRequired;
         if (var6 != null) {
            var3.setWifiRequired(var6);
         }

         var3.asInQueueTask().enqueue();
      }

      FileDownloader.getImpl().start(this.target, this.isSerial);
   }
}
