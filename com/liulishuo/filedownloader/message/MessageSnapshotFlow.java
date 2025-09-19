package com.liulishuo.filedownloader.message;

public class MessageSnapshotFlow {
   private volatile MessageSnapshotThreadPool flowThreadPool;
   private volatile MessageReceiver receiver;

   public static MessageSnapshotFlow getImpl() {
      return MessageSnapshotFlow.HolderClass.INSTANCE;
   }

   public void inflow(MessageSnapshot var1) {
      if (var1 instanceof IFlowDirectly) {
         if (this.receiver != null) {
            this.receiver.receive(var1);
         }
      } else if (this.flowThreadPool != null) {
         this.flowThreadPool.execute(var1);
      }

   }

   public void setReceiver(MessageReceiver var1) {
      this.receiver = var1;
      if (var1 == null) {
         this.flowThreadPool = null;
      } else {
         this.flowThreadPool = new MessageSnapshotThreadPool(5, var1);
      }

   }

   public static final class HolderClass {
      private static final MessageSnapshotFlow INSTANCE = new MessageSnapshotFlow();
   }

   public interface MessageReceiver {
      void receive(MessageSnapshot var1);
   }
}
