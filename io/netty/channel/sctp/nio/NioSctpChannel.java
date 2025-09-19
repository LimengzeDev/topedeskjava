package io.netty.channel.sctp.nio;

import com.sun.nio.sctp.Association;
import com.sun.nio.sctp.MessageInfo;
import com.sun.nio.sctp.NotificationHandler;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.nio.AbstractNioMessageChannel;
import io.netty.channel.sctp.DefaultSctpChannelConfig;
import io.netty.channel.sctp.SctpChannel;
import io.netty.channel.sctp.SctpChannelConfig;
import io.netty.channel.sctp.SctpMessage;
import io.netty.channel.sctp.SctpNotificationHandler;
import io.netty.channel.sctp.SctpServerChannel;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class NioSctpChannel extends AbstractNioMessageChannel implements SctpChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(NioSctpChannel.class);
   private final SctpChannelConfig config;
   private final NotificationHandler<?> notificationHandler;

   public NioSctpChannel() {
      this(newSctpChannel());
   }

   public NioSctpChannel(com.sun.nio.sctp.SctpChannel var1) {
      this((Channel)null, var1);
   }

   public NioSctpChannel(Channel var1, com.sun.nio.sctp.SctpChannel var2) {
      super(var1, var2, 1);

      try {
         var2.configureBlocking(false);
         NioSctpChannelConfig var5 = new NioSctpChannelConfig(this, this, var2);
         this.config = var5;
         SctpNotificationHandler var6 = new SctpNotificationHandler(this);
         this.notificationHandler = var6;
      } catch (IOException var4) {
         try {
            var2.close();
         } catch (IOException var3) {
            if (logger.isWarnEnabled()) {
               logger.warn("Failed to close a partially initialized sctp channel.", (Throwable)var3);
            }
         }

         throw new ChannelException("Failed to enter non-blocking mode.", var4);
      }
   }

   private static com.sun.nio.sctp.SctpChannel newSctpChannel() {
      try {
         com.sun.nio.sctp.SctpChannel var0 = com.sun.nio.sctp.SctpChannel.open();
         return var0;
      } catch (IOException var1) {
         throw new ChannelException("Failed to open a sctp channel.", var1);
      }
   }

   public Set<InetSocketAddress> allLocalAddresses() {
      // $FF: Couldn't be decompiled
   }

   public Set<InetSocketAddress> allRemoteAddresses() {
      // $FF: Couldn't be decompiled
   }

   public Association association() {
      try {
         Association var1 = this.javaChannel().association();
         return var1;
      } catch (IOException var2) {
         return null;
      }
   }

   public ChannelFuture bindAddress(InetAddress var1) {
      return this.bindAddress(var1, this.newPromise());
   }

   public ChannelFuture bindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.javaChannel().bindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final NioSctpChannel this$0;
            final InetAddress val$localAddress;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$localAddress = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.this$0.bindAddress(this.val$localAddress, this.val$promise);
            }
         });
      }

      return var2;
   }

   public SctpChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.javaChannel().bind(var1);
   }

   protected void doClose() throws Exception {
      this.javaChannel().close();
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         this.javaChannel().bind(var2);
      }

      Throwable var10000;
      label81: {
         boolean var10001;
         boolean var3;
         try {
            var3 = this.javaChannel().connect(var1);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label81;
         }

         if (var3) {
            return var3;
         }

         label71:
         try {
            this.selectionKey().interestOps(8);
            return var3;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label71;
         }
      }

      Throwable var10 = var10000;
      this.doClose();
      throw var10;
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected void doFinishConnect() throws Exception {
      if (!this.javaChannel().finishConnect()) {
         throw new Error();
      }
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      com.sun.nio.sctp.SctpChannel var5 = this.javaChannel();
      RecvByteBufAllocator.Handle var4 = this.unsafe().recvBufAllocHandle();
      ByteBuf var3 = var4.allocate(this.config().getAllocator());

      Throwable var10000;
      label121: {
         int var2;
         ByteBuffer var6;
         boolean var10001;
         MessageInfo var20;
         try {
            var6 = var3.internalNioBuffer(var3.writerIndex(), var3.writableBytes());
            var2 = var6.position();
            var20 = var5.receive(var6, (Object)null, this.notificationHandler);
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label121;
         }

         if (var20 == null) {
            var3.release();
            return 0;
         }

         label112:
         try {
            var4.lastBytesRead(var6.position() - var2);
            SctpMessage var21 = new SctpMessage(var20, var3.writerIndex(var3.writerIndex() + var4.lastBytesRead()));
            var1.add(var21);
            return 1;
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label112;
         }
      }

      Throwable var19 = var10000;

      try {
         PlatformDependent.throwException(var19);
      } finally {
         var3.release();
      }

      return -1;
   }

   protected boolean doWriteMessage(Object var1, ChannelOutboundBuffer var2) throws Exception {
      SctpMessage var10 = (SctpMessage)var1;
      ByteBuf var8 = var10.content();
      int var5 = var8.readableBytes();
      boolean var6 = true;
      if (var5 == 0) {
         return true;
      } else {
         ByteBufAllocator var7 = this.alloc();
         boolean var3;
         if (var8.nioBufferCount() != 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         boolean var4 = var3;
         if (!var3) {
            var4 = var3;
            if (!var8.isDirect()) {
               var4 = var3;
               if (var7.isDirectBufferPooled()) {
                  var4 = true;
               }
            }
         }

         ByteBuffer var9;
         if (!var4) {
            var9 = var8.nioBuffer();
         } else {
            var9 = var7.directBuffer(var5).writeBytes(var8).nioBuffer();
         }

         MessageInfo var11 = MessageInfo.createOutgoing(this.association(), (SocketAddress)null, var10.streamIdentifier());
         var11.payloadProtocolID(var10.protocolIdentifier());
         var11.streamNumber(var10.streamIdentifier());
         var11.unordered(var10.isUnordered());
         if (this.javaChannel().send(var9, var11) <= 0) {
            var6 = false;
         }

         return var6;
      }
   }

   protected final Object filterOutboundMessage(Object var1) throws Exception {
      if (var1 instanceof SctpMessage) {
         SctpMessage var4 = (SctpMessage)var1;
         ByteBuf var3 = var4.content();
         return var3.isDirect() && var3.nioBufferCount() == 1 ? var4 : new SctpMessage(var4.protocolIdentifier(), var4.streamIdentifier(), var4.isUnordered(), this.newDirectBuffer(var4, var3));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(" (expected: ");
         var2.append(StringUtil.simpleClassName(SctpMessage.class));
         throw new UnsupportedOperationException(var2.toString());
      }
   }

   public boolean isActive() {
      boolean var1;
      if (this.javaChannel().isOpen() && this.association() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected com.sun.nio.sctp.SctpChannel javaChannel() {
      return (com.sun.nio.sctp.SctpChannel)super.javaChannel();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      try {
         Iterator var1 = this.javaChannel().getAllLocalAddresses().iterator();
         if (var1.hasNext()) {
            SocketAddress var3 = (SocketAddress)var1.next();
            return var3;
         }
      } catch (IOException var2) {
      }

      return null;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public SctpServerChannel parent() {
      return (SctpServerChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      try {
         Iterator var1 = this.javaChannel().getRemoteAddresses().iterator();
         if (var1.hasNext()) {
            SocketAddress var3 = (SocketAddress)var1.next();
            return var3;
         }
      } catch (IOException var2) {
      }

      return null;
   }

   public ChannelFuture unbindAddress(InetAddress var1) {
      return this.unbindAddress(var1, this.newPromise());
   }

   public ChannelFuture unbindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.javaChannel().unbindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final NioSctpChannel this$0;
            final InetAddress val$localAddress;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$localAddress = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.this$0.unbindAddress(this.val$localAddress, this.val$promise);
            }
         });
      }

      return var2;
   }

   private final class NioSctpChannelConfig extends DefaultSctpChannelConfig {
      final NioSctpChannel this$0;

      private NioSctpChannelConfig(NioSctpChannel var1, NioSctpChannel var2, com.sun.nio.sctp.SctpChannel var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      NioSctpChannelConfig(NioSctpChannel var1, NioSctpChannel var2, com.sun.nio.sctp.SctpChannel var3, Object var4) {
         this(var1, var2, var3);
      }

      protected void autoReadCleared() {
         this.this$0.clearReadPending();
      }
   }
}
