package com.liulishuo.filedownloader.exception;

import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class PathConflictException extends IllegalAccessException {
   private final int mAnotherSamePathTaskId;
   private final String mDownloadingConflictPath;
   private final String mTargetFilePath;

   public PathConflictException(int var1, String var2, String var3) {
      super(FileDownloadUtils.formatString("There is an another running task(%d) with the same downloading path(%s), because of they are with the same target-file-path(%s), so if the current task is started, the path of the file is sure to be written by multiple tasks, it is wrong, then you receive this exception to avoid such conflict.", var1, var2, var3));
      this.mAnotherSamePathTaskId = var1;
      this.mDownloadingConflictPath = var2;
      this.mTargetFilePath = var3;
   }

   public int getAnotherSamePathTaskId() {
      return this.mAnotherSamePathTaskId;
   }

   public String getDownloadingConflictPath() {
      return this.mDownloadingConflictPath;
   }

   public String getTargetFilePath() {
      return this.mTargetFilePath;
   }
}
