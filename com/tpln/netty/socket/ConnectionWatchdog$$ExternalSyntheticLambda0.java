package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

// $FF: synthetic class
public final class ConnectionWatchdog$$ExternalSyntheticLambda0 implements GenericFutureListener {
   public final ChannelFuture f$0;
   public final ConnectionWatchdog f$1;

   // $FF: synthetic method
   public ConnectionWatchdog$$ExternalSyntheticLambda0(ChannelFuture var1, ConnectionWatchdog var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void operationComplete(Future var1) {
      ConnectionWatchdog.$r8$lambda$QIhWWIRpBak5P7Qrmia6P26csEA(this.f$0, this.f$1, var1);
   }
}
