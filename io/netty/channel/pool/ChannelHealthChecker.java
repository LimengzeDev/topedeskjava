package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import io.netty.util.concurrent.Future;

public interface ChannelHealthChecker {
   ChannelHealthChecker ACTIVE = new ChannelHealthChecker() {
      public Future<Boolean> isHealthy(Channel var1) {
         EventLoop var2 = var1.eventLoop();
         Boolean var3;
         if (var1.isActive()) {
            var3 = Boolean.TRUE;
         } else {
            var3 = Boolean.FALSE;
         }

         return var2.newSucceededFuture(var3);
      }
   };

   Future<Boolean> isHealthy(Channel var1);
}
