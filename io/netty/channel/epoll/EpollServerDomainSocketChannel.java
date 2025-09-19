package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.unix.ServerDomainSocketChannel;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.net.SocketAddress;

public final class EpollServerDomainSocketChannel extends AbstractEpollServerChannel implements ServerDomainSocketChannel {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(EpollServerDomainSocketChannel.class);
   private final EpollServerChannelConfig config = new EpollServerChannelConfig(this);
   private volatile DomainSocketAddress local;

   public EpollServerDomainSocketChannel() {
      super(LinuxSocket.newSocketDomain(), false);
   }

   public EpollServerDomainSocketChannel(int var1) {
      super(var1);
   }

   EpollServerDomainSocketChannel(LinuxSocket var1) {
      super(var1);
   }

   EpollServerDomainSocketChannel(LinuxSocket var1, boolean var2) {
      super(var1, var2);
   }

   public EpollServerChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.socket.bind(var1);
      this.socket.listen(this.config.getBacklog());
      this.local = (DomainSocketAddress)var1;
      this.active = true;
   }

   protected void doClose() throws Exception {
      boolean var5 = false;

      try {
         var5 = true;
         super.doClose();
         var5 = false;
      } finally {
         if (var5) {
            DomainSocketAddress var3 = this.local;
            if (var3 != null && !(new File(var3.path())).delete()) {
               InternalLogger var1 = logger;
               if (var1.isDebugEnabled()) {
                  var1.debug("Failed to delete a domain socket file: {}", (Object)var3.path());
               }
            }

         }
      }

      DomainSocketAddress var7 = this.local;
      if (var7 != null && !(new File(var7.path())).delete()) {
         InternalLogger var2 = logger;
         if (var2.isDebugEnabled()) {
            var2.debug("Failed to delete a domain socket file: {}", (Object)var7.path());
         }
      }

   }

   public DomainSocketAddress localAddress() {
      return (DomainSocketAddress)super.localAddress();
   }

   protected DomainSocketAddress localAddress0() {
      return this.local;
   }

   protected Channel newChildChannel(int var1, byte[] var2, int var3, int var4) throws Exception {
      return new EpollDomainSocketChannel(this, new Socket(var1));
   }

   public DomainSocketAddress remoteAddress() {
      return (DomainSocketAddress)super.remoteAddress();
   }
}
