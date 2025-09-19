package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import java.util.List;

public class SocksInitResponseDecoder extends ReplayingDecoder<State> {
   public SocksInitResponseDecoder() {
      super(SocksInitResponseDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      label18: {
         int var4 = null.$SwitchMap$io$netty$handler$codec$socks$SocksInitResponseDecoder$State[((State)this.state()).ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               throw new Error();
            }
         } else {
            if (var2.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
               var3.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
               break label18;
            }

            this.checkpoint(SocksInitResponseDecoder.State.READ_PREFERRED_AUTH_TYPE);
         }

         var3.add(new SocksInitResponse(SocksAuthScheme.valueOf(var2.readByte())));
      }

      var1.pipeline().remove((ChannelHandler)this);
   }

   static enum State {
      private static final State[] $VALUES;
      CHECK_PROTOCOL_VERSION,
      READ_PREFERRED_AUTH_TYPE;

      static {
         State var0 = new State("CHECK_PROTOCOL_VERSION", 0);
         CHECK_PROTOCOL_VERSION = var0;
         State var1 = new State("READ_PREFERRED_AUTH_TYPE", 1);
         READ_PREFERRED_AUTH_TYPE = var1;
         $VALUES = new State[]{var0, var1};
      }
   }
}
