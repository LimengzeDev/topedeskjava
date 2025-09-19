package com.liulishuo.filedownloader;

import android.app.Notification;
import java.io.File;

public class FileDownloadLine {
   private void wait(ConnectSubscriber param1) {
      // $FF: Couldn't be decompiled
   }

   public long getSoFar(int var1) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getSoFar(var1);
      } else {
         ConnectSubscriber var2 = new ConnectSubscriber(this, var1) {
            private long mValue;
            final FileDownloadLine this$0;
            final int val$id;

            {
               this.this$0 = var1;
               this.val$id = var2;
            }

            public void connected() {
               this.mValue = FileDownloader.getImpl().getSoFar(this.val$id);
            }

            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var2);
         return (Long)var2.getValue();
      }
   }

   public byte getStatus(int var1, String var2) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getStatus(var1, var2);
      } else if (var2 != null && (new File(var2)).exists()) {
         return -3;
      } else {
         ConnectSubscriber var3 = new ConnectSubscriber(this, var1, var2) {
            private byte mValue;
            final FileDownloadLine this$0;
            final int val$id;
            final String val$path;

            {
               this.this$0 = var1;
               this.val$id = var2;
               this.val$path = var3;
            }

            public void connected() {
               this.mValue = FileDownloader.getImpl().getStatus(this.val$id, this.val$path);
            }

            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var3);
         return (Byte)var3.getValue();
      }
   }

   public long getTotal(int var1) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getTotal(var1);
      } else {
         ConnectSubscriber var2 = new ConnectSubscriber(this, var1) {
            private long mValue;
            final FileDownloadLine this$0;
            final int val$id;

            {
               this.this$0 = var1;
               this.val$id = var2;
            }

            public void connected() {
               this.mValue = FileDownloader.getImpl().getTotal(this.val$id);
            }

            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var2);
         return (Long)var2.getValue();
      }
   }

   public void startForeground(int var1, Notification var2) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         FileDownloader.getImpl().startForeground(var1, var2);
      } else {
         this.wait(new ConnectSubscriber(this, var1, var2) {
            final FileDownloadLine this$0;
            final int val$id;
            final Notification val$notification;

            {
               this.this$0 = var1;
               this.val$id = var2;
               this.val$notification = var3;
            }

            public void connected() {
               FileDownloader.getImpl().startForeground(this.val$id, this.val$notification);
            }

            public Object getValue() {
               return null;
            }
         });
      }
   }

   static class ConnectListener implements Runnable {
      private boolean mIsFinished = false;
      private final ConnectSubscriber mSubscriber;

      ConnectListener(ConnectSubscriber var1) {
         this.mSubscriber = var1;
      }

      public boolean isFinished() {
         return this.mIsFinished;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }

   interface ConnectSubscriber {
      void connected();

      Object getValue();
   }
}
