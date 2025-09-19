package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import java.util.List;

public class SocksAuthRequestDecoder extends ReplayingDecoder<State> {
   private String username;

   public SocksAuthRequestDecoder() {
      super(SocksAuthRequestDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      label23: {
         label22: {
            int var4 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State[((State)this.state()).ordinal()];
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     throw new Error();
                  }
                  break label22;
               }
            } else {
               if (var2.readByte() != SocksSubnegotiationVersion.AUTH_PASSWORD.byteValue()) {
                  var3.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
                  break label23;
               }

               this.checkpoint(SocksAuthRequestDecoder.State.READ_USERNAME);
            }

            this.username = SocksCommonUtils.readUsAscii(var2, var2.readByte());
            this.checkpoint(SocksAuthRequestDecoder.State.READ_PASSWORD);
         }

         String var5 = SocksCommonUtils.readUsAscii(var2, var2.readByte());
         var3.add(new SocksAuthRequest(this.username, var5));
      }

      var1.pipeline().remove((ChannelHandler)this);
   }

   static enum State {
      private static final State[] $VALUES;
      CHECK_PROTOCOL_VERSION,
      READ_PASSWORD,
      READ_USERNAME;

      static {
         State var0 = new State("CHECK_PROTOCOL_VERSION", 0);
         CHECK_PROTOCOL_VERSION = var0;
         State var2 = new State("READ_USERNAME", 1);
         READ_USERNAME = var2;
         State var1 = new State("READ_PASSWORD", 2);
         READ_PASSWORD = var1;
         $VALUES = new State[]{var0, var2, var1};
      }
   }
}
