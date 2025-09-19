package com.liulishuo.filedownloader;

public abstract class FileDownloadLargeFileListener extends FileDownloadListener {
   public FileDownloadLargeFileListener() {
   }

   public FileDownloadLargeFileListener(int var1) {
      super(var1);
   }

   protected void connected(BaseDownloadTask var1, String var2, boolean var3, int var4, int var5) {
   }

   protected void connected(BaseDownloadTask var1, String var2, boolean var3, long var4, long var6) {
   }

   protected void paused(BaseDownloadTask var1, int var2, int var3) {
   }

   protected abstract void paused(BaseDownloadTask var1, long var2, long var4);

   protected void pending(BaseDownloadTask var1, int var2, int var3) {
   }

   protected abstract void pending(BaseDownloadTask var1, long var2, long var4);

   protected void progress(BaseDownloadTask var1, int var2, int var3) {
   }

   protected abstract void progress(BaseDownloadTask var1, long var2, long var4);

   protected void retry(BaseDownloadTask var1, Throwable var2, int var3, int var4) {
   }

   protected void retry(BaseDownloadTask var1, Throwable var2, int var3, long var4) {
   }
}
