package io.netty.channel.udt.nio;

import com.barchart.udt.TypeUDT;
import com.barchart.udt.nio.SocketChannelUDT;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.nio.AbstractNioMessageChannel;
import io.netty.channel.udt.DefaultUdtChannelConfig;
import io.netty.channel.udt.UdtChannel;
import io.netty.channel.udt.UdtChannelConfig;
import io.netty.channel.udt.UdtMessage;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ScatteringByteChannel;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.List;

@Deprecated
public class NioUdtMessageConnectorChannel extends AbstractNioMessageChannel implements UdtChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(NioUdtMessageConnectorChannel.class);
   private final UdtChannelConfig config;

   public NioUdtMessageConnectorChannel() {
      this(TypeUDT.DATAGRAM);
   }

   public NioUdtMessageConnectorChannel(TypeUDT var1) {
      this(NioUdtProvider.newConnectorChannelUDT(var1));
   }

   public NioUdtMessageConnectorChannel(SocketChannelUDT var1) {
      this((Channel)null, var1);
   }

   public NioUdtMessageConnectorChannel(Channel var1, SocketChannelUDT var2) {
      super(var1, var2, 1);

      Exception var10000;
      label51: {
         int var3;
         boolean var10001;
         try {
            var2.configureBlocking(false);
            var3 = null.$SwitchMap$com$barchart$udt$StatusUDT[var2.socketUDT().status().ordinal()];
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label51;
         }

         DefaultUdtChannelConfig var9;
         if (var3 != 1 && var3 != 2) {
            try {
               var9 = new DefaultUdtChannelConfig(this, var2, false);
               this.config = var9;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label51;
            }
         } else {
            try {
               var9 = new DefaultUdtChannelConfig(this, var2, true);
               this.config = var9;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label51;
            }
         }

         try {
            return;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var10 = var10000;

      try {
         var2.close();
      } catch (Exception var4) {
         if (logger.isWarnEnabled()) {
            logger.warn("Failed to close channel.", (Throwable)var4);
         }
      }

      throw new ChannelException("Failed to configure channel.", var10);
   }

   private static void privilegedBind(SocketChannelUDT var0, SocketAddress var1) throws IOException {
      try {
         PrivilegedExceptionAction var2 = new PrivilegedExceptionAction<Void>(var0, var1) {
            final SocketAddress val$localAddress;
            final SocketChannelUDT val$socketChannel;

            {
               this.val$socketChannel = var1;
               this.val$localAddress = var2;
            }

            public Void run() throws IOException {
               this.val$socketChannel.bind(this.val$localAddress);
               return null;
            }
         };
         AccessController.doPrivileged(var2);
      } catch (PrivilegedActionException var3) {
         throw (IOException)var3.getCause();
      }
   }

   public UdtChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      privilegedBind(this.javaChannel(), var1);
   }

   protected void doClose() throws Exception {
      this.javaChannel().close();
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 == null) {
         var2 = new InetSocketAddress(0);
      }

      this.doBind((SocketAddress)var2);

      Throwable var10000;
      label88: {
         boolean var10001;
         boolean var3;
         try {
            var3 = SocketUtils.connect(this.javaChannel(), var1);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label88;
         }

         if (var3) {
            return var3;
         }

         label77:
         try {
            this.selectionKey().interestOps(this.selectionKey().interestOps() | 8);
            return var3;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label77;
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
      if (this.javaChannel().finishConnect()) {
         this.selectionKey().interestOps(this.selectionKey().interestOps() & -9);
      } else {
         throw new Error("Provider error: failed to finish connect. Provider library should be upgraded.");
      }
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      int var2 = this.config.getReceiveBufferSize();
      ByteBuf var4 = this.config.getAllocator().directBuffer(var2);
      int var3 = var4.writeBytes((ScatteringByteChannel)this.javaChannel(), var2);
      if (var3 <= 0) {
         var4.release();
         return 0;
      } else if (var3 < var2) {
         var1.add(new UdtMessage(var4));
         return 1;
      } else {
         this.javaChannel().close();
         throw new ChannelException("Invalid config : increase receive buffer size to avoid message truncation");
      }
   }

   protected boolean doWriteMessage(Object var1, ChannelOutboundBuffer var2) throws Exception {
      ByteBuf var8 = ((UdtMessage)var1).content();
      int var3 = var8.readableBytes();
      boolean var7 = true;
      if (var3 == 0) {
         return true;
      } else {
         long var5;
         if (var8.nioBufferCount() == 1) {
            var5 = (long)this.javaChannel().write(var8.nioBuffer());
         } else {
            var5 = this.javaChannel().write(var8.nioBuffers());
         }

         long var9;
         int var4 = (var9 = var5 - 0L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
         if (var4 > 0 && var5 != (long)var3) {
            throw new Error("Provider error: failed to write message. Provider library should be upgraded.");
         } else {
            if (var4 <= 0) {
               var7 = false;
            }

            return var7;
         }
      }
   }

   public boolean isActive() {
      SocketChannelUDT var2 = this.javaChannel();
      boolean var1;
      if (var2.isOpen() && var2.isConnectFinished()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected SocketChannelUDT javaChannel() {
      return (SocketChannelUDT)super.javaChannel();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.javaChannel().socket().getLocalSocketAddress();
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.javaChannel().socket().getRemoteSocketAddress();
   }
}
