package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.unix.ServerDomainSocketChannel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.net.SocketAddress;

public final class KQueueServerDomainSocketChannel extends AbstractKQueueServerChannel implements ServerDomainSocketChannel {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(KQueueServerDomainSocketChannel.class);
   private final KQueueServerChannelConfig config;
   private volatile DomainSocketAddress local;

   public KQueueServerDomainSocketChannel() {
      super(BsdSocket.newSocketDomain(), false);
      this.config = new KQueueServerChannelConfig(this);
   }

   public KQueueServerDomainSocketChannel(int var1) {
      this(new BsdSocket(var1), false);
   }

   KQueueServerDomainSocketChannel(BsdSocket var1, boolean var2) {
      super(var1, var2);
      this.config = new KQueueServerChannelConfig(this);
   }

   public KQueueServerChannelConfig config() {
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
            DomainSocketAddress var2 = this.local;
            if (var2 != null && !(new File(var2.path())).delete()) {
               InternalLogger var3 = logger;
               if (var3.isDebugEnabled()) {
                  var3.debug("Failed to delete a domain socket file: {}", (Object)var2.path());
               }
            }

         }
      }

      DomainSocketAddress var1 = this.local;
      if (var1 != null && !(new File(var1.path())).delete()) {
         InternalLogger var7 = logger;
         if (var7.isDebugEnabled()) {
            var7.debug("Failed to delete a domain socket file: {}", (Object)var1.path());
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
      return new KQueueDomainSocketChannel(this, new BsdSocket(var1));
   }

   public DomainSocketAddress remoteAddress() {
      return (DomainSocketAddress)super.remoteAddress();
   }
}
