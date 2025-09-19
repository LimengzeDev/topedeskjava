package io.netty.channel.oio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.util.internal.StringUtil;
import java.io.IOException;

public abstract class AbstractOioByteChannel extends AbstractOioChannel {
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(FileRegion.class));
      var0.append(')');
      EXPECTED_TYPES = var0.toString();
   }

   protected AbstractOioByteChannel(Channel var1) {
      super(var1);
   }

   private void closeOnRead(ChannelPipeline var1) {
      if (this.isOpen()) {
         if (Boolean.TRUE.equals(this.config().getOption(ChannelOption.ALLOW_HALF_CLOSURE))) {
            this.shutdownInput();
            var1.fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
         } else {
            this.unsafe().close(this.unsafe().voidPromise());
         }

         var1.fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
      }

   }

   private void handleReadException(ChannelPipeline var1, ByteBuf var2, Throwable var3, boolean var4, RecvByteBufAllocator.Handle var5) {
      if (var2 != null) {
         if (var2.isReadable()) {
            this.readPending = false;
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

   protected abstract int available();

   protected void doRead() {
      // $FF: Couldn't be decompiled
   }

   protected abstract int doReadBytes(ByteBuf var1) throws Exception;

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      while(true) {
         Object var6 = var1.current();
         if (var6 == null) {
            return;
         }

         if (!(var6 instanceof ByteBuf)) {
            if (var6 instanceof FileRegion) {
               FileRegion var9 = (FileRegion)var6;
               long var4 = var9.transferred();
               this.doWriteFileRegion(var9);
               var1.progress(var9.transferred() - var4);
               var1.remove();
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("unsupported message type: ");
               var7.append(StringUtil.simpleClassName(var6));
               var1.remove(new UnsupportedOperationException(var7.toString()));
            }
         } else {
            ByteBuf var8 = (ByteBuf)var6;

            int var3;
            for(int var2 = var8.readableBytes(); var2 > 0; var2 = var3) {
               this.doWriteBytes(var8);
               var3 = var8.readableBytes();
               var1.progress((long)(var2 - var3));
            }

            var1.remove();
         }
      }
   }

   protected abstract void doWriteBytes(ByteBuf var1) throws Exception;

   protected abstract void doWriteFileRegion(FileRegion var1) throws Exception;

   protected final Object filterOutboundMessage(Object var1) throws Exception {
      if (!(var1 instanceof ByteBuf) && !(var1 instanceof FileRegion)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var2.toString());
      } else {
         return var1;
      }
   }

   protected abstract boolean isInputShutdown();

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected abstract ChannelFuture shutdownInput();
}
