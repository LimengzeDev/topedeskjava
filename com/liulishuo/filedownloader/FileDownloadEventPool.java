package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadEventPoolImpl;

public class FileDownloadEventPool extends DownloadEventPoolImpl {
   private FileDownloadEventPool() {
   }

   // $FF: synthetic method
   FileDownloadEventPool(Object var1) {
      this();
   }

   public static FileDownloadEventPool getImpl() {
      return FileDownloadEventPool.HolderClass.INSTANCE;
   }

   private static class HolderClass {
      private static final FileDownloadEventPool INSTANCE = new FileDownloadEventPool();
   }
}
