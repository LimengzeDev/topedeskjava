package io.netty.handler.ipfilter;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ConcurrentSet;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Set;

@ChannelHandler.Sharable
public class UniqueIpFilter extends AbstractRemoteAddressFilter<InetSocketAddress> {
   private final Set<InetAddress> connected = new ConcurrentSet();

   protected boolean accept(ChannelHandlerContext var1, InetSocketAddress var2) throws Exception {
      InetAddress var3 = var2.getAddress();
      if (this.connected.contains(var3)) {
         return false;
      } else {
         this.connected.add(var3);
         var1.channel().closeFuture().addListener(new ChannelFutureListener(this, var3) {
            final UniqueIpFilter this$0;
            final InetAddress val$remoteIp;

            {
               this.this$0 = var1;
               this.val$remoteIp = var2;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               this.this$0.connected.remove(this.val$remoteIp);
            }
         });
         return true;
      }
   }
}
