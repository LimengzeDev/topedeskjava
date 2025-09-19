package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SocksInitRequestDecoder extends ReplayingDecoder<State> {
   public SocksInitRequestDecoder() {
      super(SocksInitRequestDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      label34: {
         int var4 = null.$SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State[((State)this.state()).ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               throw new Error();
            }
         } else {
            if (var2.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
               var3.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
               break label34;
            }

            this.checkpoint(SocksInitRequestDecoder.State.READ_AUTH_SCHEMES);
         }

         byte var5 = var2.readByte();
         Object var6;
         if (var5 > 0) {
            ArrayList var7 = new ArrayList(var5);
            var4 = 0;

            while(true) {
               var6 = var7;
               if (var4 >= var5) {
                  break;
               }

               var7.add(SocksAuthScheme.valueOf(var2.readByte()));
               ++var4;
            }
         } else {
            var6 = Collections.emptyList();
         }

         var3.add(new SocksInitRequest((List)var6));
      }

      var1.pipeline().remove((ChannelHandler)this);
   }

   static enum State {
      private static final State[] $VALUES;
      CHECK_PROTOCOL_VERSION,
      READ_AUTH_SCHEMES;

      static {
         State var0 = new State("CHECK_PROTOCOL_VERSION", 0);
         CHECK_PROTOCOL_VERSION = var0;
         State var1 = new State("READ_AUTH_SCHEMES", 1);
         READ_AUTH_SCHEMES = var1;
         $VALUES = new State[]{var0, var1};
      }
   }
}
