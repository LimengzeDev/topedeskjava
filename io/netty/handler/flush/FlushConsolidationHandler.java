package io.netty.handler.flush;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import java.util.concurrent.Future;

public class FlushConsolidationHandler extends ChannelDuplexHandler {
   private final boolean consolidateWhenNoReadInProgress;
   private ChannelHandlerContext ctx;
   private final int explicitFlushAfterFlushes;
   private int flushPendingCount;
   private final Runnable flushTask;
   private Future<?> nextScheduledFlush;
   private boolean readInProgress;

   public FlushConsolidationHandler() {
      this(256, false);
   }

   public FlushConsolidationHandler(int var1) {
      this(var1, false);
   }

   public FlushConsolidationHandler(int var1, boolean var2) {
      if (var1 > 0) {
         this.explicitFlushAfterFlushes = var1;
         this.consolidateWhenNoReadInProgress = var2;
         Runnable var4;
         if (var2) {
            var4 = new Runnable(this) {
               final FlushConsolidationHandler this$0;

               {
                  this.this$0 = var1;
               }

               public void run() {
                  if (this.this$0.flushPendingCount > 0 && !this.this$0.readInProgress) {
                     this.this$0.flushPendingCount = 0;
                     this.this$0.ctx.flush();
                     this.this$0.nextScheduledFlush = null;
                  }

               }
            };
         } else {
            var4 = null;
         }

         this.flushTask = var4;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("explicitFlushAfterFlushes: ");
         var3.append(var1);
         var3.append(" (expected: > 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private void cancelScheduledFlush() {
      Future var1 = this.nextScheduledFlush;
      if (var1 != null) {
         var1.cancel(false);
         this.nextScheduledFlush = null;
      }

   }

   private void flushIfNeeded(ChannelHandlerContext var1) {
      if (this.flushPendingCount > 0) {
         this.flushNow(var1);
      }

   }

   private void flushNow(ChannelHandlerContext var1) {
      this.cancelScheduledFlush();
      this.flushPendingCount = 0;
      var1.flush();
   }

   private void resetReadAndFlushIfNeeded(ChannelHandlerContext var1) {
      this.readInProgress = false;
      this.flushIfNeeded(var1);
   }

   private void scheduleFlush(ChannelHandlerContext var1) {
      if (this.nextScheduledFlush == null) {
         this.nextScheduledFlush = var1.channel().eventLoop().submit(this.flushTask);
      }

   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      this.readInProgress = true;
      var1.fireChannelRead(var2);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      this.resetReadAndFlushIfNeeded(var1);
      var1.fireChannelReadComplete();
   }

   public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
      if (!var1.channel().isWritable()) {
         this.flushIfNeeded(var1);
      }

      var1.fireChannelWritabilityChanged();
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.resetReadAndFlushIfNeeded(var1);
      var1.close(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.resetReadAndFlushIfNeeded(var1);
      var1.disconnect(var2);
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      this.resetReadAndFlushIfNeeded(var1);
      var1.fireExceptionCaught(var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      int var2;
      if (this.readInProgress) {
         var2 = this.flushPendingCount + 1;
         this.flushPendingCount = var2;
         if (var2 == this.explicitFlushAfterFlushes) {
            this.flushNow(var1);
         }
      } else if (this.consolidateWhenNoReadInProgress) {
         var2 = this.flushPendingCount + 1;
         this.flushPendingCount = var2;
         if (var2 == this.explicitFlushAfterFlushes) {
            this.flushNow(var1);
         } else {
            this.scheduleFlush(var1);
         }
      } else {
         this.flushNow(var1);
      }

   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.flushIfNeeded(var1);
   }
}
