package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public class MessageSnapshotThreadPool {
   private final List<FlowSingleExecutor> executorList;
   private final MessageSnapshotFlow.MessageReceiver receiver;

   MessageSnapshotThreadPool(int var1, MessageSnapshotFlow.MessageReceiver var2) {
      this.receiver = var2;
      this.executorList = new ArrayList();

      for(int var3 = 0; var3 < var1; ++var3) {
         this.executorList.add(new FlowSingleExecutor(this, var3));
      }

   }

   public void execute(MessageSnapshot param1) {
      // $FF: Couldn't be decompiled
   }

   public class FlowSingleExecutor {
      private final List<Integer> enQueueTaskIdList;
      private final Executor mExecutor;
      final MessageSnapshotThreadPool this$0;

      public FlowSingleExecutor(MessageSnapshotThreadPool var1, int var2) {
         this.this$0 = var1;
         this.enQueueTaskIdList = new ArrayList();
         StringBuilder var3 = new StringBuilder();
         var3.append("Flow-");
         var3.append(var2);
         this.mExecutor = FileDownloadExecutors.newDefaultThreadPool(1, var3.toString());
      }

      public void enqueue(int var1) {
         this.enQueueTaskIdList.add(var1);
      }

      public void execute(MessageSnapshot var1) {
         this.mExecutor.execute(new Runnable(this, var1) {
            final FlowSingleExecutor this$1;
            final MessageSnapshot val$snapshot;

            {
               this.this$1 = var1;
               this.val$snapshot = var2;
            }

            public void run() {
               this.this$1.this$0.receiver.receive(this.val$snapshot);
               this.this$1.enQueueTaskIdList.remove(this.val$snapshot.getId());
            }
         });
      }
   }
}
