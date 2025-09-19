package io.netty.handler.timeout;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class WriteTimeoutHandler extends ChannelOutboundHandlerAdapter {
   static final boolean $assertionsDisabled = false;
   private static final long MIN_TIMEOUT_NANOS;
   private boolean closed;
   private WriteTimeoutTask lastTask;
   private final long timeoutNanos;

   static {
      MIN_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(1L);
   }

   public WriteTimeoutHandler(int var1) {
      this((long)var1, TimeUnit.SECONDS);
   }

   public WriteTimeoutHandler(long var1, TimeUnit var3) {
      Objects.requireNonNull(var3, "unit");
      if (var1 <= 0L) {
         this.timeoutNanos = 0L;
      } else {
         this.timeoutNanos = Math.max(var3.toNanos(var1), MIN_TIMEOUT_NANOS);
      }

   }

   private void addWriteTimeoutTask(WriteTimeoutTask var1) {
      WriteTimeoutTask var2 = this.lastTask;
      if (var2 == null) {
         this.lastTask = var1;
      } else {
         var2.next = var1;
         var1.prev = this.lastTask;
         this.lastTask = var1;
      }

   }

   private void removeWriteTimeoutTask(WriteTimeoutTask var1) {
      WriteTimeoutTask var2 = this.lastTask;
      if (var1 == var2) {
         var2 = var2.prev;
         this.lastTask = var2;
         if (var2 != null) {
            var2.next = null;
         }
      } else {
         if (var1.prev == null && var1.next == null) {
            return;
         }

         if (var1.prev == null) {
            var1.next.prev = null;
         } else {
            var1.prev.next = var1.next;
            var1.next.prev = var1.prev;
         }
      }

      var1.prev = null;
      var1.next = null;
   }

   private void scheduleTimeout(ChannelHandlerContext var1, ChannelPromise var2) {
      WriteTimeoutTask var3 = new WriteTimeoutTask(this, var1, var2);
      var3.scheduledFuture = var1.executor().schedule(var3, this.timeoutNanos, TimeUnit.NANOSECONDS);
      if (!var3.scheduledFuture.isDone()) {
         this.addWriteTimeoutTask(var3);
         var2.addListener(var3);
      }

   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      WriteTimeoutTask var3 = this.lastTask;

      WriteTimeoutTask var2;
      for(this.lastTask = null; var3 != null; var3 = var2) {
         var3.scheduledFuture.cancel(false);
         var2 = var3.prev;
         var3.prev = null;
         var3.next = null;
      }

   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      ChannelPromise var4 = var3;
      if (this.timeoutNanos > 0L) {
         var4 = var3.unvoid();
         this.scheduleTimeout(var1, var4);
      }

      var1.write(var2, var4);
   }

   protected void writeTimedOut(ChannelHandlerContext var1) throws Exception {
      if (!this.closed) {
         var1.fireExceptionCaught(WriteTimeoutException.INSTANCE);
         var1.close();
         this.closed = true;
      }

   }

   private final class WriteTimeoutTask implements Runnable, ChannelFutureListener {
      private final ChannelHandlerContext ctx;
      WriteTimeoutTask next;
      WriteTimeoutTask prev;
      private final ChannelPromise promise;
      ScheduledFuture<?> scheduledFuture;
      final WriteTimeoutHandler this$0;

      WriteTimeoutTask(WriteTimeoutHandler var1, ChannelHandlerContext var2, ChannelPromise var3) {
         this.this$0 = var1;
         this.ctx = var2;
         this.promise = var3;
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         this.scheduledFuture.cancel(false);
         this.this$0.removeWriteTimeoutTask(this);
      }

      public void run() {
         if (!this.promise.isDone()) {
            label23:
            try {
               this.this$0.writeTimedOut(this.ctx);
            } catch (Throwable var3) {
               this.ctx.fireExceptionCaught(var3);
               break label23;
            }
         }

         this.this$0.removeWriteTimeoutTask(this);
      }
   }
}
