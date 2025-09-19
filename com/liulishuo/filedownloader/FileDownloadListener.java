package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.util.FileDownloadLog;

public abstract class FileDownloadListener {
   public FileDownloadListener() {
   }

   public FileDownloadListener(int var1) {
      FileDownloadLog.w(this, "not handle priority any more");
   }

   protected void blockComplete(BaseDownloadTask var1) throws Throwable {
   }

   protected abstract void completed(BaseDownloadTask var1);

   protected void connected(BaseDownloadTask var1, String var2, boolean var3, int var4, int var5) {
   }

   protected abstract void error(BaseDownloadTask var1, Throwable var2);

   protected boolean isInvalid() {
      return false;
   }

   protected abstract void paused(BaseDownloadTask var1, int var2, int var3);

   protected abstract void pending(BaseDownloadTask var1, int var2, int var3);

   protected abstract void progress(BaseDownloadTask var1, int var2, int var3);

   protected void retry(BaseDownloadTask var1, Throwable var2, int var3, int var4) {
   }

   protected void started(BaseDownloadTask var1) {
   }

   protected abstract void warn(BaseDownloadTask var1);
}
