package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.event.IDownloadEvent;
import com.liulishuo.filedownloader.event.IDownloadListener;

public abstract class FileDownloadConnectListener extends IDownloadListener {
   private DownloadServiceConnectChangedEvent.ConnectStatus mConnectStatus;

   public boolean callback(IDownloadEvent var1) {
      if (var1 instanceof DownloadServiceConnectChangedEvent) {
         DownloadServiceConnectChangedEvent.ConnectStatus var2 = ((DownloadServiceConnectChangedEvent)var1).getStatus();
         this.mConnectStatus = var2;
         if (var2 == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            this.connected();
         } else {
            this.disconnected();
         }
      }

      return false;
   }

   public abstract void connected();

   public abstract void disconnected();

   public DownloadServiceConnectChangedEvent.ConnectStatus getConnectStatus() {
      return this.mConnectStatus;
   }
}
