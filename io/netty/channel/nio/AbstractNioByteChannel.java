package io.netty.channel.nio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;

public abstract class AbstractNioByteChannel extends AbstractNioChannel {
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
   private final Runnable flushTask = new Runnable(this) {
      final AbstractNioByteChannel this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         ((AbstractNioChannel.AbstractNioUnsafe)this.this$0.unsafe()).flush0();
      }
   };
   private boolean inputClosedSeenErrorOnRead;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(FileRegion.class));
      var0.append(')');
      EXPECTED_TYPES = var0.toString();
   }

   protected AbstractNioByteChannel(Channel var1, SelectableChannel var2) {
      super(var1, var2, 1);
   }

   private int doWriteInternal(ChannelOutboundBuffer var1, Object var2) throws Exception {
      if (var2 instanceof ByteBuf) {
         ByteBuf var6 = (ByteBuf)var2;
         if (!var6.isReadable()) {
            var1.remove();
            return 0;
         }

         int var3 = this.doWriteBytes(var6);
         if (var3 > 0) {
            var1.progress((long)var3);
            if (!var6.isReadable()) {
               var1.remove();
            }

            return 1;
         }
      } else {
         if (!(var2 instanceof FileRegion)) {
            throw new Error();
         }

         FileRegion var7 = (FileRegion)var2;
         if (var7.transferred() >= var7.count()) {
            var1.remove();
            return 0;
         }

         long var4 = this.doWriteFileRegion(var7);
         if (var4 > 0L) {
            var1.progress(var4);
            if (var7.transferred() >= var7.count()) {
               var1.remove();
            }

            return 1;
         }
      }

      return Integer.MAX_VALUE;
   }

   private static boolean isAllowHalfClosure(ChannelConfig var0) {
      boolean var1;
      if (var0 instanceof SocketChannelConfig && ((SocketChannelConfig)var0).isAllowHalfClosure()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected final void clearOpWrite() {
      SelectionKey var2 = this.selectionKey();
      if (var2.isValid()) {
         int var1 = var2.interestOps();
         if ((var1 & 4) != 0) {
            var2.interestOps(var1 & -5);
         }

      }
   }

   protected abstract int doReadBytes(ByteBuf var1) throws Exception;

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      int var2 = this.config().getWriteSpinCount();

      int var3;
      do {
         Object var5 = var1.current();
         if (var5 == null) {
            this.clearOpWrite();
            return;
         }

         var3 = var2 - this.doWriteInternal(var1, var5);
         var2 = var3;
      } while(var3 > 0);

      boolean var4;
      if (var3 < 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.incompleteWrite(var4);
   }

   protected final int doWrite0(ChannelOutboundBuffer var1) throws Exception {
      return var1.current() == null ? 0 : this.doWriteInternal(var1, var1.current());
   }

   protected abstract int doWriteBytes(ByteBuf var1) throws Exception;

   protected abstract long doWriteFileRegion(FileRegion var1) throws Exception;

   protected final Object filterOutboundMessage(Object var1) {
      if (var1 instanceof ByteBuf) {
         ByteBuf var3 = (ByteBuf)var1;
         return var3.isDirect() ? var1 : this.newDirectBuffer(var3);
      } else if (var1 instanceof FileRegion) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var2.toString());
      }
   }

   protected final void incompleteWrite(boolean var1) {
      if (var1) {
         this.setOpWrite();
      } else {
         this.clearOpWrite();
         this.eventLoop().execute(this.flushTask);
      }

   }

   protected boolean isInputShutdown0() {
      return false;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected AbstractNioChannel.AbstractNioUnsafe newUnsafe() {
      return new NioByteUnsafe(this);
   }

   protected final void setOpWrite() {
      SelectionKey var2 = this.selectionKey();
      if (var2.isValid()) {
         int var1 = var2.interestOps();
         if ((var1 & 4) == 0) {
            var2.interestOps(var1 | 4);
         }

      }
   }

   final boolean shouldBreakReadReady(ChannelConfig var1) {
      boolean var2;
      if (!this.isInputShutdown0() || !this.inputClosedSeenErrorOnRead && isAllowHalfClosure(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected abstract ChannelFuture shutdownInput();

   protected class NioByteUnsafe extends AbstractNioChannel.AbstractNioUnsafe {
      final AbstractNioByteChannel this$0;

      protected NioByteUnsafe(AbstractNioByteChannel var1) {
         super();
         this.this$0 = var1;
      }

      private void closeOnRead(ChannelPipeline var1) {
         if (!this.this$0.isInputShutdown0()) {
            if (AbstractNioByteChannel.isAllowHalfClosure(this.this$0.config())) {
               this.this$0.shutdownInput();
               var1.fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
            } else {
               this.close(this.voidPromise());
            }
         } else {
            this.this$0.inputClosedSeenErrorOnRead = true;
            var1.fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
         }

      }

      private void handleReadException(ChannelPipeline var1, ByteBuf var2, Throwable var3, boolean var4, RecvByteBufAllocator.Handle var5) {
         if (var2 != null) {
            if (var2.isReadable()) {
               this.this$0.readPending = false;
               var1.fireChannelRead(var2);
            } else {
               var2.release();
            }
         }

         var5.readComplete();
         var1.fireChannelReadComplete();
         var1.fireExceptionCaught(var3);
         if (var4 || var3 instanceof IOException) {
            this.closeOnRead(var1);
         }

      }

      public final void read() {
         // $FF: Couldn't be decompiled
      }
   }
}
