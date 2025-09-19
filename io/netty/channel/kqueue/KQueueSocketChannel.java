package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.concurrent.GlobalEventExecutor;
import java.net.InetSocketAddress;
import java.util.concurrent.Executor;

public final class KQueueSocketChannel extends AbstractKQueueStreamChannel implements SocketChannel {
   private final KQueueSocketChannelConfig config = new KQueueSocketChannelConfig(this);

   public KQueueSocketChannel() {
      super((Channel)null, BsdSocket.newSocketStream(), false);
   }

   public KQueueSocketChannel(int var1) {
      super(new BsdSocket(var1));
   }

   KQueueSocketChannel(Channel var1, BsdSocket var2, InetSocketAddress var3) {
      super(var1, var2, var3);
   }

   public KQueueSocketChannelConfig config() {
      return this.config;
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected AbstractKQueueChannel.AbstractKQueueUnsafe newUnsafe() {
      return new KQueueSocketChannelUnsafe(this);
   }

   public ServerSocketChannel parent() {
      return (ServerSocketChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   private final class KQueueSocketChannelUnsafe extends AbstractKQueueStreamChannel.KQueueStreamUnsafe {
      final KQueueSocketChannel this$0;

      private KQueueSocketChannelUnsafe(KQueueSocketChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KQueueSocketChannelUnsafe(KQueueSocketChannel var1, Object var2) {
         this(var1);
      }

      protected Executor prepareToClose() {
         try {
            if (this.this$0.isOpen() && this.this$0.config().getSoLinger() > 0) {
               ((KQueueEventLoop)this.this$0.eventLoop()).remove(this.this$0);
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
