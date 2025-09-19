package com.liulishuo.filedownloader.exception;

import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;

public class FileDownloadOutOfSpaceException extends IOException {
   private long breakpointBytes;
   private long freeSpaceBytes;
   private long requiredSpaceBytes;

   public FileDownloadOutOfSpaceException(long var1, long var3, long var5) {
      super(FileDownloadUtils.formatString("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", var5, var3, var1));
      this.init(var1, var3, var5);
   }

   public FileDownloadOutOfSpaceException(long var1, long var3, long var5, Throwable var7) {
      super(FileDownloadUtils.formatString("The file is too large to store, breakpoint in bytes:  %d, required space in bytes: %d, but free space in bytes: %d", var5, var3, var1), var7);
      this.init(var1, var3, var5);
   }

   private void init(long var1, long var3, long var5) {
      this.freeSpaceBytes = var1;
      this.requiredSpaceBytes = var3;
      this.breakpointBytes = var5;
   }

   public long getBreakpointBytes() {
      return this.breakpointBytes;
   }

   public long getFreeSpaceBytes() {
      return this.freeSpaceBytes;
   }

   public long getRequiredSpaceBytes() {
      return this.requiredSpaceBytes;
   }
}
