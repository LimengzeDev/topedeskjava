package io.netty.channel;

import java.util.concurrent.Executor;

public class ThreadPerChannelEventLoop extends SingleThreadEventLoop {
   private Channel ch;
   private final ThreadPerChannelEventLoopGroup parent;

   public ThreadPerChannelEventLoop(ThreadPerChannelEventLoopGroup var1) {
      super(var1, (Executor)var1.executor, true);
      this.parent = var1;
   }

   protected void deregister() {
      this.ch = null;
      this.parent.activeChildren.remove(this);
      this.parent.idleChildren.add(this);
   }

   @Deprecated
   public ChannelFuture register(Channel var1, ChannelPromise var2) {
      return super.register(var1, var2).addListener(new ChannelFutureListener(this) {
         final ThreadPerChannelEventLoop this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            if (var1.isSuccess()) {
               this.this$0.ch = var1.channel();
            } else {
               this.this$0.deregister();
            }

         }
      });
   }

   public ChannelFuture register(ChannelPromise var1) {
      return super.register(var1).addListener(new ChannelFutureListener(this) {
         final ThreadPerChannelEventLoop this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            if (var1.isSuccess()) {
               this.this$0.ch = var1.channel();
            } else {
               this.this$0.deregister();
            }

         }
      });
   }

   protected void run() {
      while(true) {
         Runnable var1 = this.takeTask();
         if (var1 != null) {
            var1.run();
            this.updateLastExecutionTime();
         }

         Channel var2 = this.ch;
         if (this.isShuttingDown()) {
            if (var2 != null) {
               var2.unsafe().close(var2.unsafe().voidPromise());
            }

            if (this.confirmShutdown()) {
               return;
            }
         } else if (var2 != null && !var2.isRegistered()) {
            this.runAllTasks();
            this.deregister();
         }
      }
   }
}
