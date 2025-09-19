package io.netty.handler.timeout;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class IdleStateHandler extends ChannelDuplexHandler {
   private static final long MIN_TIMEOUT_NANOS;
   private final long allIdleTimeNanos;
   private ScheduledFuture<?> allIdleTimeout;
   private boolean firstAllIdleEvent;
   private boolean firstReaderIdleEvent;
   private boolean firstWriterIdleEvent;
   private long lastChangeCheckTimeStamp;
   private int lastMessageHashCode;
   private long lastPendingWriteBytes;
   private long lastReadTime;
   private long lastWriteTime;
   private final boolean observeOutput;
   private final long readerIdleTimeNanos;
   private ScheduledFuture<?> readerIdleTimeout;
   private boolean reading;
   private byte state;
   private final ChannelFutureListener writeListener;
   private final long writerIdleTimeNanos;
   private ScheduledFuture<?> writerIdleTimeout;

   static {
      MIN_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(1L);
   }

   public IdleStateHandler(int var1, int var2, int var3) {
      this((long)var1, (long)var2, (long)var3, TimeUnit.SECONDS);
   }

   public IdleStateHandler(long var1, long var3, long var5, TimeUnit var7) {
      this(false, var1, var3, var5, var7);
   }

   public IdleStateHandler(boolean var1, long var2, long var4, long var6, TimeUnit var8) {
      this.writeListener = new ChannelFutureListener(this) {
         final IdleStateHandler this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            IdleStateHandler var2 = this.this$0;
            var2.lastWriteTime = var2.ticksInNanos();
            var2 = this.this$0;
            var2.firstWriterIdleEvent = var2.firstAllIdleEvent = true;
         }
      };
      this.firstReaderIdleEvent = true;
      this.firstWriterIdleEvent = true;
      this.firstAllIdleEvent = true;
      Objects.requireNonNull(var8, "unit");
      this.observeOutput = var1;
      if (var2 <= 0L) {
         this.readerIdleTimeNanos = 0L;
      } else {
         this.readerIdleTimeNanos = Math.max(var8.toNanos(var2), MIN_TIMEOUT_NANOS);
      }

      if (var4 <= 0L) {
         this.writerIdleTimeNanos = 0L;
      } else {
         this.writerIdleTimeNanos = Math.max(var8.toNanos(var4), MIN_TIMEOUT_NANOS);
      }

      if (var6 <= 0L) {
         this.allIdleTimeNanos = 0L;
      } else {
         this.allIdleTimeNanos = Math.max(var8.toNanos(var6), MIN_TIMEOUT_NANOS);
      }

   }

   private void destroy() {
      this.state = 2;
      ScheduledFuture var1 = this.readerIdleTimeout;
      if (var1 != null) {
         var1.cancel(false);
         this.readerIdleTimeout = null;
      }

      var1 = this.writerIdleTimeout;
      if (var1 != null) {
         var1.cancel(false);
         this.writerIdleTimeout = null;
      }

      var1 = this.allIdleTimeout;
      if (var1 != null) {
         var1.cancel(false);
         this.allIdleTimeout = null;
      }

   }

   private boolean hasOutputChanged(ChannelHandlerContext var1, boolean var2) {
      if (this.observeOutput) {
         long var4 = this.lastChangeCheckTimeStamp;
         long var6 = this.lastWriteTime;
         if (var4 != var6) {
            this.lastChangeCheckTimeStamp = var6;
            if (!var2) {
               return true;
            }
         }

         ChannelOutboundBuffer var8 = var1.channel().unsafe().outboundBuffer();
         if (var8 != null) {
            int var3 = System.identityHashCode(var8.current());
            var4 = var8.totalPendingWriteBytes();
            if (var3 != this.lastMessageHashCode || var4 != this.lastPendingWriteBytes) {
               this.lastMessageHashCode = var3;
               this.lastPendingWriteBytes = var4;
               if (!var2) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void initOutputChanged(ChannelHandlerContext var1) {
      if (this.observeOutput) {
         ChannelOutboundBuffer var2 = var1.channel().unsafe().outboundBuffer();
         if (var2 != null) {
            this.lastMessageHashCode = System.identityHashCode(var2.current());
            this.lastPendingWriteBytes = var2.totalPendingWriteBytes();
         }
      }

   }

   private void initialize(ChannelHandlerContext var1) {
      byte var2 = this.state;
      if (var2 != 1 && var2 != 2) {
         this.state = 1;
         this.initOutputChanged(var1);
         long var3 = this.ticksInNanos();
         this.lastWriteTime = var3;
         this.lastReadTime = var3;
         if (this.readerIdleTimeNanos > 0L) {
            this.readerIdleTimeout = this.schedule(var1, new ReaderIdleTimeoutTask(this, var1), this.readerIdleTimeNanos, TimeUnit.NANOSECONDS);
         }

         if (this.writerIdleTimeNanos > 0L) {
            this.writerIdleTimeout = this.schedule(var1, new WriterIdleTimeoutTask(this, var1), this.writerIdleTimeNanos, TimeUnit.NANOSECONDS);
         }

         if (this.allIdleTimeNanos > 0L) {
            this.allIdleTimeout = this.schedule(var1, new AllIdleTimeoutTask(this, var1), this.allIdleTimeNanos, TimeUnit.NANOSECONDS);
         }
      }

   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      this.initialize(var1);
      super.channelActive(var1);
   }

   protected void channelIdle(ChannelHandlerContext var1, IdleStateEvent var2) throws Exception {
      var1.fireUserEventTriggered(var2);
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.destroy();
      super.channelInactive(var1);
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.readerIdleTimeNanos > 0L || this.allIdleTimeNanos > 0L) {
         this.reading = true;
         this.firstAllIdleEvent = true;
         this.firstReaderIdleEvent = true;
      }

      var1.fireChannelRead(var2);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if ((this.readerIdleTimeNanos > 0L || this.allIdleTimeNanos > 0L) && this.reading) {
         this.lastReadTime = this.ticksInNanos();
         this.reading = false;
      }

      var1.fireChannelReadComplete();
   }

   public void channelRegistered(ChannelHandlerContext var1) throws Exception {
      if (var1.channel().isActive()) {
         this.initialize(var1);
      }

      super.channelRegistered(var1);
   }

   public long getAllIdleTimeInMillis() {
      return TimeUnit.NANOSECONDS.toMillis(this.allIdleTimeNanos);
   }

   public long getReaderIdleTimeInMillis() {
      return TimeUnit.NANOSECONDS.toMillis(this.readerIdleTimeNanos);
   }

   public long getWriterIdleTimeInMillis() {
      return TimeUnit.NANOSECONDS.toMillis(this.writerIdleTimeNanos);
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      if (var1.channel().isActive() && var1.channel().isRegistered()) {
         this.initialize(var1);
      }

   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.destroy();
   }

   protected IdleStateEvent newIdleStateEvent(IdleState var1, boolean var2) {
      int var3 = null.$SwitchMap$io$netty$handler$timeout$IdleState[var1.ordinal()];
      IdleStateEvent var5;
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 == 3) {
               if (var2) {
                  var5 = IdleStateEvent.FIRST_WRITER_IDLE_STATE_EVENT;
               } else {
                  var5 = IdleStateEvent.WRITER_IDLE_STATE_EVENT;
               }

               return var5;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Unhandled: state=");
               var4.append(var1);
               var4.append(", first=");
               var4.append(var2);
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            if (var2) {
               var5 = IdleStateEvent.FIRST_READER_IDLE_STATE_EVENT;
            } else {
               var5 = IdleStateEvent.READER_IDLE_STATE_EVENT;
            }

            return var5;
         }
      } else {
         if (var2) {
            var5 = IdleStateEvent.FIRST_ALL_IDLE_STATE_EVENT;
         } else {
            var5 = IdleStateEvent.ALL_IDLE_STATE_EVENT;
         }

         return var5;
      }
   }

   ScheduledFuture<?> schedule(ChannelHandlerContext var1, Runnable var2, long var3, TimeUnit var5) {
      return var1.executor().schedule(var2, var3, var5);
   }

   long ticksInNanos() {
      return System.nanoTime();
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (this.writerIdleTimeNanos <= 0L && this.allIdleTimeNanos <= 0L) {
         var1.write(var2, var3);
      } else {
         var1.write(var2, var3.unvoid()).addListener(this.writeListener);
      }

   }

   private abstract static class AbstractIdleTask implements Runnable {
      private final ChannelHandlerContext ctx;

      AbstractIdleTask(ChannelHandlerContext var1) {
         this.ctx = var1;
      }

      public void run() {
         if (this.ctx.channel().isOpen()) {
            this.run(this.ctx);
         }
      }

      protected abstract void run(ChannelHandlerContext var1);
   }

   private final class AllIdleTimeoutTask extends AbstractIdleTask {
      final IdleStateHandler this$0;

      AllIdleTimeoutTask(IdleStateHandler var1, ChannelHandlerContext var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void run(ChannelHandlerContext var1) {
         long var5 = this.this$0.allIdleTimeNanos;
         long var3 = var5;
         if (!this.this$0.reading) {
            var3 = var5 - (this.this$0.ticksInNanos() - Math.max(this.this$0.lastReadTime, this.this$0.lastWriteTime));
         }

         IdleStateHandler var7;
         if (var3 <= 0L) {
            var7 = this.this$0;
            var7.allIdleTimeout = var7.schedule(var1, this, var7.allIdleTimeNanos, TimeUnit.NANOSECONDS);
            boolean var2 = this.this$0.firstAllIdleEvent;
            this.this$0.firstAllIdleEvent = false;

            try {
               if (this.this$0.hasOutputChanged(var1, var2)) {
                  return;
               }

               IdleStateEvent var10 = this.this$0.newIdleStateEvent(IdleState.ALL_IDLE, var2);
               this.this$0.channelIdle(var1, var10);
            } catch (Throwable var9) {
               var1.fireExceptionCaught(var9);
               return;
            }
         } else {
            var7 = this.this$0;
            var7.allIdleTimeout = var7.schedule(var1, this, var3, TimeUnit.NANOSECONDS);
         }

      }
   }

   private final class ReaderIdleTimeoutTask extends AbstractIdleTask {
      final IdleStateHandler this$0;

      ReaderIdleTimeoutTask(IdleStateHandler var1, ChannelHandlerContext var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void run(ChannelHandlerContext var1) {
         long var4 = this.this$0.readerIdleTimeNanos;
         long var2 = var4;
         if (!this.this$0.reading) {
            var2 = var4 - (this.this$0.ticksInNanos() - this.this$0.lastReadTime);
         }

         IdleStateHandler var7;
         if (var2 <= 0L) {
            var7 = this.this$0;
            var7.readerIdleTimeout = var7.schedule(var1, this, var7.readerIdleTimeNanos, TimeUnit.NANOSECONDS);
            boolean var6 = this.this$0.firstReaderIdleEvent;
            this.this$0.firstReaderIdleEvent = false;

            try {
               IdleStateEvent var10 = this.this$0.newIdleStateEvent(IdleState.READER_IDLE, var6);
               this.this$0.channelIdle(var1, var10);
            } catch (Throwable var9) {
               var1.fireExceptionCaught(var9);
               return;
            }
         } else {
            var7 = this.this$0;
            var7.readerIdleTimeout = var7.schedule(var1, this, var2, TimeUnit.NANOSECONDS);
         }

      }
   }

   private final class WriterIdleTimeoutTask extends AbstractIdleTask {
      final IdleStateHandler this$0;

      WriterIdleTimeoutTask(IdleStateHandler var1, ChannelHandlerContext var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void run(ChannelHandlerContext var1) {
         long var2 = this.this$0.lastWriteTime;
         var2 = this.this$0.writerIdleTimeNanos - (this.this$0.ticksInNanos() - var2);
         IdleStateHandler var5;
         if (var2 <= 0L) {
            var5 = this.this$0;
            var5.writerIdleTimeout = var5.schedule(var1, this, var5.writerIdleTimeNanos, TimeUnit.NANOSECONDS);
            boolean var4 = this.this$0.firstWriterIdleEvent;
            this.this$0.firstWriterIdleEvent = false;

            try {
               if (this.this$0.hasOutputChanged(var1, var4)) {
                  return;
               }

               IdleStateEvent var8 = this.this$0.newIdleStateEvent(IdleState.WRITER_IDLE, var4);
               this.this$0.channelIdle(var1, var8);
            } catch (Throwable var7) {
               var1.fireExceptionCaught(var7);
               return;
            }
         } else {
            var5 = this.this$0;
            var5.writerIdleTimeout = var5.schedule(var1, this, var2, TimeUnit.NANOSECONDS);
         }

      }
   }
}
