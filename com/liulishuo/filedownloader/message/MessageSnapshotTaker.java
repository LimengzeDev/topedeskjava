package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.download.DownloadStatusCallback;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;

public class MessageSnapshotTaker {
   public static MessageSnapshot catchCanReusedOldFile(int var0, File var1, boolean var2) {
      long var3 = var1.length();
      if (var3 > 2147483647L) {
         return (MessageSnapshot)(var2 ? new LargeMessageSnapshot.CompletedFlowDirectlySnapshot(var0, true, var3) : new LargeMessageSnapshot.CompletedSnapshot(var0, true, var3));
      } else {
         return (MessageSnapshot)(var2 ? new SmallMessageSnapshot.CompletedFlowDirectlySnapshot(var0, true, (int)var3) : new SmallMessageSnapshot.CompletedSnapshot(var0, true, (int)var3));
      }
   }

   public static MessageSnapshot catchException(int var0, long var1, Throwable var3) {
      return (MessageSnapshot)(var1 > 2147483647L ? new LargeMessageSnapshot.ErrorMessageSnapshot(var0, var1, var3) : new SmallMessageSnapshot.ErrorMessageSnapshot(var0, (int)var1, var3));
   }

   public static MessageSnapshot catchPause(BaseDownloadTask var0) {
      return (MessageSnapshot)(var0.isLargeFile() ? new LargeMessageSnapshot.PausedSnapshot(var0.getId(), var0.getLargeFileSoFarBytes(), var0.getLargeFileTotalBytes()) : new SmallMessageSnapshot.PausedSnapshot(var0.getId(), var0.getSmallFileSoFarBytes(), var0.getSmallFileTotalBytes()));
   }

   public static MessageSnapshot catchWarn(int var0, long var1, long var3, boolean var5) {
      if (var3 > 2147483647L) {
         return (MessageSnapshot)(var5 ? new LargeMessageSnapshot.WarnFlowDirectlySnapshot(var0, var1, var3) : new LargeMessageSnapshot.WarnMessageSnapshot(var0, var1, var3));
      } else {
         return (MessageSnapshot)(var5 ? new SmallMessageSnapshot.WarnFlowDirectlySnapshot(var0, (int)var1, (int)var3) : new SmallMessageSnapshot.WarnMessageSnapshot(var0, (int)var1, (int)var3));
      }
   }

   public static MessageSnapshot take(byte var0, FileDownloadModel var1) {
      return take(var0, var1, (DownloadStatusCallback.ProcessParams)null);
   }

   public static MessageSnapshot take(byte var0, FileDownloadModel var1, DownloadStatusCallback.ProcessParams var2) {
      int var3 = var1.getId();
      if (var0 != -4) {
         Object var5;
         if (var0 != -3) {
            if (var0 != -1) {
               if (var0 != 1) {
                  String var4;
                  if (var0 != 2) {
                     if (var0 != 3) {
                        if (var0 != 5) {
                           if (var0 != 6) {
                              var4 = FileDownloadUtils.formatString("it can't takes a snapshot for the task(%s) when its status is %d,", var1, var0);
                              FileDownloadLog.w(MessageSnapshotTaker.class, "it can't takes a snapshot for the task(%s) when its status is %d,", var1, var0);
                              IllegalStateException var6;
                              if (var2.getException() != null) {
                                 var6 = new IllegalStateException(var4, var2.getException());
                              } else {
                                 var6 = new IllegalStateException(var4);
                              }

                              if (var1.isLargeFile()) {
                                 var5 = new LargeMessageSnapshot.ErrorMessageSnapshot(var3, var1.getSoFar(), var6);
                              } else {
                                 var5 = new SmallMessageSnapshot.ErrorMessageSnapshot(var3, (int)var1.getSoFar(), var6);
                              }
                           } else {
                              var5 = new MessageSnapshot.StartedMessageSnapshot(var3);
                           }
                        } else if (var1.isLargeFile()) {
                           var5 = new LargeMessageSnapshot.RetryMessageSnapshot(var3, var1.getSoFar(), var2.getException(), var2.getRetryingTimes());
                        } else {
                           var5 = new SmallMessageSnapshot.RetryMessageSnapshot(var3, (int)var1.getSoFar(), var2.getException(), var2.getRetryingTimes());
                        }
                     } else if (var1.isLargeFile()) {
                        var5 = new LargeMessageSnapshot.ProgressMessageSnapshot(var3, var1.getSoFar());
                     } else {
                        var5 = new SmallMessageSnapshot.ProgressMessageSnapshot(var3, (int)var1.getSoFar());
                     }
                  } else {
                     if (var1.isPathAsDirectory()) {
                        var4 = var1.getFilename();
                     } else {
                        var4 = null;
                     }

                     if (var1.isLargeFile()) {
                        var5 = new LargeMessageSnapshot.ConnectedMessageSnapshot(var3, var2.isResuming(), var1.getTotal(), var1.getETag(), var4);
                     } else {
                        var5 = new SmallMessageSnapshot.ConnectedMessageSnapshot(var3, var2.isResuming(), (int)var1.getTotal(), var1.getETag(), var4);
                     }
                  }
               } else if (var1.isLargeFile()) {
                  var5 = new LargeMessageSnapshot.PendingMessageSnapshot(var3, var1.getSoFar(), var1.getTotal());
               } else {
                  var5 = new SmallMessageSnapshot.PendingMessageSnapshot(var3, (int)var1.getSoFar(), (int)var1.getTotal());
               }
            } else if (var1.isLargeFile()) {
               var5 = new LargeMessageSnapshot.ErrorMessageSnapshot(var3, var1.getSoFar(), var2.getException());
            } else {
               var5 = new SmallMessageSnapshot.ErrorMessageSnapshot(var3, (int)var1.getSoFar(), var2.getException());
            }
         } else if (var1.isLargeFile()) {
            var5 = new LargeMessageSnapshot.CompletedSnapshot(var3, false, var1.getTotal());
         } else {
            var5 = new SmallMessageSnapshot.CompletedSnapshot(var3, false, (int)var1.getTotal());
         }

         return (MessageSnapshot)var5;
      } else {
         throw new IllegalStateException(FileDownloadUtils.formatString("please use #catchWarn instead %d", var3));
      }
   }

   public static MessageSnapshot takeBlockCompleted(MessageSnapshot var0) {
      if (var0.getStatus() == -3) {
         return new BlockCompleteMessage.BlockCompleteMessageImpl(var0);
      } else {
         throw new IllegalStateException(FileDownloadUtils.formatString("take block completed snapshot, must has already be completed. %d %d", var0.getId(), var0.getStatus()));
      }
   }
}
