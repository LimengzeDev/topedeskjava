package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.util.FileDownloadLog;

public abstract class IDownloadEvent {
   public Runnable callback = null;
   protected final String id;

   public IDownloadEvent(String var1) {
      this.id = var1;
   }

   public IDownloadEvent(String var1, boolean var2) {
      this.id = var1;
      if (var2) {
         FileDownloadLog.w(this, "do not handle ORDER any more, %s", var1);
      }

   }

   public final String getId() {
      return this.id;
   }
}
