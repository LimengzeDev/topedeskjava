package com.liulishuo.filedownloader;

import android.app.Notification;

public class FileDownloadLineAsync {
   public boolean startForeground(int var1, Notification var2) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         FileDownloader.getImpl().startForeground(var1, var2);
         return true;
      } else {
         FileDownloader.getImpl().bindService(new Runnable(this, var1, var2) {
            final FileDownloadLineAsync this$0;
            final int val$id;
            final Notification val$notification;

            {
               this.this$0 = var1;
               this.val$id = var2;
               this.val$notification = var3;
            }

            public void run() {
               FileDownloader.getImpl().startForeground(this.val$id, this.val$notification);
            }
         });
         return false;
      }
   }
}
