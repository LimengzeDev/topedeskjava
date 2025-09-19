package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.concurrent.GlobalEventExecutor;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Executor;

public final class EpollSocketChannel extends AbstractEpollStreamChannel implements SocketChannel {
   private final EpollSocketChannelConfig config = new EpollSocketChannelConfig(this);
   private volatile Collection<InetAddress> tcpMd5SigAddresses = Collections.emptyList();

   public EpollSocketChannel() {
      super(LinuxSocket.newSocketStream(), false);
   }

   public EpollSocketChannel(int var1) {
      super(var1);
   }

   EpollSocketChannel(Channel var1, LinuxSocket var2, InetSocketAddress var3) {
      super(var1, var2, var3);
      if (var1 instanceof EpollServerSocketChannel) {
         this.tcpMd5SigAddresses = ((EpollServerSocketChannel)var1).tcpMd5SigAddresses();
      }

   }

   EpollSocketChannel(LinuxSocket var1, boolean var2) {
      super(var1, var2);
   }

   public EpollSocketChannelConfig config() {
      return this.config;
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
      return new EpollSocketChannelUnsafe(this);
   }

   public ServerSocketChannel parent() {
      return (ServerSocketChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   void setTcpMd5Sig(Map<InetAddress, byte[]> var1) throws IOException {
      this.tcpMd5SigAddresses = TcpMd5Util.newTcpMd5Sigs(this, this.tcpMd5SigAddresses, var1);
   }

   public EpollTcpInfo tcpInfo() {
      return this.tcpInfo(new EpollTcpInfo());
   }

   public EpollTcpInfo tcpInfo(EpollTcpInfo var1) {
      try {
         this.socket.getTcpInfo(var1);
         return var1;
      } catch (IOException var2) {
         throw new ChannelException(var2);
      }
   }

   private final class EpollSocketChannelUnsafe extends AbstractEpollStreamChannel.EpollStreamUnsafe {
      final EpollSocketChannel this$0;

      private EpollSocketChannelUnsafe(EpollSocketChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EpollSocketChannelUnsafe(EpollSocketChannel var1, Object var2) {
         this(var1);
      }

      protected Executor prepareToClose() {
         try {
            if (this.this$0.isOpen() && this.this$0.config().getSoLinger() > 0) {
               ((EpollEventLoop)this.this$0.eventLoop()).remove(this.this$0);
               GlobalEventExecutor var1 = GlobalEventExecutor.INSTANCE;
               return var1;
            }
         } finally {
            return null;
         }

         return null;
      }
   }
}
