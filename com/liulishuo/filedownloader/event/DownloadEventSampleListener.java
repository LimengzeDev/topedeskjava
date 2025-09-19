package com.liulishuo.filedownloader.event;

public class DownloadEventSampleListener extends IDownloadListener {
   private final IEventListener i;

   public DownloadEventSampleListener(IEventListener var1) {
      this.i = var1;
   }

   public boolean callback(IDownloadEvent var1) {
      IEventListener var3 = this.i;
      boolean var2;
      if (var3 != null && var3.callback(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public interface IEventListener {
      boolean callback(IDownloadEvent var1);
   }
}
