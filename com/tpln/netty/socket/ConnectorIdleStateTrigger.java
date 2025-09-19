package com.tpln.netty.socket;

import com.tpln.netty.TpNetty;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import kotlin.Metadata;

@Sharable
@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/tpln/netty/socket/ConnectorIdleStateTrigger;", "Lio/netty/channel/ChannelInboundHandlerAdapter;", "messageSource", "", "(I)V", "userEventTriggered", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "evt", "", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ConnectorIdleStateTrigger extends ChannelInboundHandlerAdapter {
   private final int messageSource;

   public ConnectorIdleStateTrigger(int var1) {
      this.messageSource = var1;
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) {
      super.userEventTriggered(var1, var2);
      if (var2 instanceof IdleStateEvent) {
         NettyClient var4 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
         boolean var3 = true;
         if (var4 == null || !var4.getUserIsOnline()) {
            var3 = false;
         }

         if (var3) {
            if (((IdleStateEvent)var2).state() == IdleState.WRITER_IDLE) {
               NettyClient var5 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
               if (var5 != null) {
                  var5.ping();
               }
            }

            IdleState var6 = IdleState.READER_IDLE;
            return;
         }
      }

      super.userEventTriggered(var1, var2);
   }
}
