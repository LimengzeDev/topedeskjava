package io.netty.channel.socket.oio;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.oio.AbstractOioMessageChannel;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OioServerSocketChannel extends AbstractOioMessageChannel implements ServerSocketChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 1);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(OioServerSocketChannel.class);
   private final OioServerSocketChannelConfig config;
   final Lock shutdownLock;
   final ServerSocket socket;

   public OioServerSocketChannel() {
      this(newServerSocket());
   }

   public OioServerSocketChannel(ServerSocket var1) {
      super((Channel)null);
      this.shutdownLock = new ReentrantLock();
      Objects.requireNonNull(var1, "socket");
      boolean var7 = false;

      try {
         var7 = true;
         var1.setSoTimeout(1000);
         var7 = false;
      } catch (IOException var8) {
         ChannelException var2 = new ChannelException("Failed to set the server socket timeout.", var8);
         throw var2;
      } finally {
         if (var7) {
            try {
               var1.close();
            } catch (IOException var9) {
               if (logger.isWarnEnabled()) {
                  logger.warn("Failed to close a partially initialized socket.", (Throwable)var9);
               }
            }

         }
      }

      this.socket = var1;
      this.config = new DefaultOioServerSocketChannelConfig(this, var1);
   }

   private static ServerSocket newServerSocket() {
      try {
         ServerSocket var0 = new ServerSocket();
         return var0;
      } catch (IOException var1) {
         throw new ChannelException("failed to create a server socket", var1);
      }
   }

   final void clearReadPending0() {
      super.clearReadPending();
   }

   public OioServerSocketChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.socket.bind(var1, this.config.getBacklog());
   }

   protected void doClose() throws Exception {
      this.socket.close();
   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doDisconnect() throws Exception {
      throw new UnsupportedOperationException();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      if (this.socket.isClosed()) {
         return -1;
      } else {
         boolean var10001;
         Socket var2;
         try {
            var2 = this.socket.accept();
         } catch (SocketTimeoutException var18) {
            var10001 = false;
            return 0;
         }

         try {
            OioSocketChannel var3 = new OioSocketChannel(this, var2);
            var1.add(var3);
            return 1;
         } catch (Throwable var14) {
            Throwable var19 = var14;

            try {
               logger.warn("Failed to create a new channel from an accepted socket.", var19);
            } catch (SocketTimeoutException var17) {
               var10001 = false;
               return 0;
            }

            try {
               var2.close();
               return 0;
            } catch (Throwable var16) {
               label110: {
                  var19 = var16;

                  try {
                     logger.warn("Failed to close a socket.", var19);
                  } catch (SocketTimeoutException var15) {
                     var10001 = false;
                  }
                  break label110;
               }
            }
         }

         return 0;
      }
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   public boolean isActive() {
      boolean var1;
      if (this.isOpen() && this.socket.isBound()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOpen() {
      return this.socket.isClosed() ^ true;
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return SocketUtils.localSocketAddress(this.socket);
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public InetSocketAddress remoteAddress() {
      return null;
   }

   protected SocketAddress remoteAddress0() {
      return null;
   }

   @Deprecated
   protected void setReadPending(boolean var1) {
      super.setReadPending(var1);
   }
}
