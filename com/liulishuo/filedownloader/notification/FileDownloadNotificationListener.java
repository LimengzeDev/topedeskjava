package com.liulishuo.filedownloader.notification;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadList;
import com.liulishuo.filedownloader.FileDownloadListener;

public abstract class FileDownloadNotificationListener extends FileDownloadListener {
   private final FileDownloadNotificationHelper helper;

   public FileDownloadNotificationListener(FileDownloadNotificationHelper var1) {
      if (var1 != null) {
         this.helper = var1;
      } else {
         throw new IllegalArgumentException("helper must not be null!");
      }
   }

   public void addNotificationItem(int var1) {
      if (var1 != 0) {
         BaseDownloadTask.IRunningTask var2 = FileDownloadList.getImpl().get(var1);
         if (var2 != null) {
            this.addNotificationItem(var2.getOrigin());
         }

      }
   }

   public void addNotificationItem(BaseDownloadTask var1) {
      if (!this.disableNotification(var1)) {
         BaseNotificationItem var2 = this.create(var1);
         if (var2 != null) {
            this.helper.add(var2);
         }

      }
   }

   protected void blockComplete(BaseDownloadTask var1) {
   }

   protected void completed(BaseDownloadTask var1) {
      this.destroyNotification(var1);
   }

   protected abstract BaseNotificationItem create(BaseDownloadTask var1);

   public void destroyNotification(BaseDownloadTask var1) {
      if (!this.disableNotification(var1)) {
         this.helper.showIndeterminate(var1.getId(), var1.getStatus());
         BaseNotificationItem var2 = this.helper.remove(var1.getId());
         if (!this.interceptCancel(var1, var2) && var2 != null) {
            var2.cancel();
         }

      }
   }

   protected boolean disableNotification(BaseDownloadTask var1) {
      return false;
   }

   protected void error(BaseDownloadTask var1, Throwable var2) {
      this.destroyNotification(var1);
   }

   public FileDownloadNotificationHelper getHelper() {
      return this.helper;
   }

   protected boolean interceptCancel(BaseDownloadTask var1, BaseNotificationItem var2) {
      return false;
   }

   protected void paused(BaseDownloadTask var1, int var2, int var3) {
      this.destroyNotification(var1);
   }

   protected void pending(BaseDownloadTask var1, int var2, int var3) {
      this.addNotificationItem(var1);
      this.showIndeterminate(var1);
   }

   protected void progress(BaseDownloadTask var1, int var2, int var3) {
      this.showProgress(var1, var2, var3);
   }

   protected void retry(BaseDownloadTask var1, Throwable var2, int var3, int var4) {
      super.retry(var1, var2, var3, var4);
      this.showIndeterminate(var1);
   }

   public void showIndeterminate(BaseDownloadTask var1) {
      if (!this.disableNotification(var1)) {
         this.helper.showIndeterminate(var1.getId(), var1.getStatus());
      }
   }

   public void showProgress(BaseDownloadTask var1, int var2, int var3) {
      if (!this.disableNotification(var1)) {
         this.helper.showProgress(var1.getId(), var1.getSmallFileSoFarBytes(), var1.getSmallFileTotalBytes());
      }
   }

   protected void started(BaseDownloadTask var1) {
      super.started(var1);
      this.showIndeterminate(var1);
   }

   protected void warn(BaseDownloadTask var1) {
   }
}
