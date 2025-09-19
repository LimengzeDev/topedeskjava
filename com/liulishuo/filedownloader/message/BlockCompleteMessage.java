package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.util.FileDownloadUtils;

public interface BlockCompleteMessage {
   MessageSnapshot transmitToCompleted();

   public static class BlockCompleteMessageImpl extends MessageSnapshot implements BlockCompleteMessage {
      private final MessageSnapshot mCompletedSnapshot;

      public BlockCompleteMessageImpl(MessageSnapshot var1) {
         super(var1.getId());
         if (var1.getStatus() == -3) {
            this.mCompletedSnapshot = var1;
         } else {
            throw new IllegalArgumentException(FileDownloadUtils.formatString("can't create the block complete message for id[%d], status[%d]", var1.getId(), var1.getStatus()));
         }
      }

      public byte getStatus() {
         return 4;
      }

      public MessageSnapshot transmitToCompleted() {
         return this.mCompletedSnapshot;
      }
   }
}
