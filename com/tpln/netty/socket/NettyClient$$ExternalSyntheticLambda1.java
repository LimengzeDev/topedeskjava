package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

// $FF: synthetic class
public final class NettyClient$$ExternalSyntheticLambda1 implements ChannelFutureListener {
   public final NettyClient f$0;
   public final SocketResListener f$1;

   // $FF: synthetic method
   public NettyClient$$ExternalSyntheticLambda1(NettyClient var1, SocketResListener var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void operationComplete(Future var1) {
      NettyClient.$r8$lambda$W4fgFAHZiRFy6-I5pZZ52yFQkJg(this.f$0, this.f$1, (ChannelFuture)var1);
   }
}
