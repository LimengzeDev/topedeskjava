package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.NetUtil;
import java.util.List;

public class SocksCmdResponseDecoder extends ReplayingDecoder<State> {
   private SocksAddressType addressType;
   private SocksCmdStatus cmdStatus;

   public SocksCmdResponseDecoder() {
      super(SocksCmdResponseDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      label36: {
         int var4;
         label35: {
            var4 = null.$SwitchMap$io$netty$handler$codec$socks$SocksCmdResponseDecoder$State[((State)this.state()).ordinal()];
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     throw new Error();
                  }
                  break label35;
               }
            } else {
               if (var2.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
                  var3.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
                  break label36;
               }

               this.checkpoint(SocksCmdResponseDecoder.State.READ_CMD_HEADER);
            }

            this.cmdStatus = SocksCmdStatus.valueOf(var2.readByte());
            var2.skipBytes(1);
            this.addressType = SocksAddressType.valueOf(var2.readByte());
            this.checkpoint(SocksCmdResponseDecoder.State.READ_CMD_ADDRESS);
         }

         var4 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[this.addressType.ordinal()];
         String var6;
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  if (var4 != 4) {
                     throw new Error();
                  }

                  var3.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
               } else {
                  byte[] var5 = new byte[16];
                  var2.readBytes(var5);
                  var6 = SocksCommonUtils.ipv6toStr(var5);
                  var4 = var2.readUnsignedShort();
                  var3.add(new SocksCmdResponse(this.cmdStatus, this.addressType, var6, var4));
               }
            } else {
               var6 = SocksCommonUtils.readUsAscii(var2, var2.readByte());
               var4 = var2.readUnsignedShort();
               var3.add(new SocksCmdResponse(this.cmdStatus, this.addressType, var6, var4));
            }
         } else {
            var6 = NetUtil.intToIpAddress(var2.readInt());
            var4 = var2.readUnsignedShort();
            var3.add(new SocksCmdResponse(this.cmdStatus, this.addressType, var6, var4));
         }
      }

      var1.pipeline().remove((ChannelHandler)this);
   }

   static enum State {
      private static final State[] $VALUES;
      CHECK_PROTOCOL_VERSION,
      READ_CMD_ADDRESS,
      READ_CMD_HEADER;

      static {
         State var0 = new State("CHECK_PROTOCOL_VERSION", 0);
         CHECK_PROTOCOL_VERSION = var0;
         State var2 = new State("READ_CMD_HEADER", 1);
         READ_CMD_HEADER = var2;
         State var1 = new State("READ_CMD_ADDRESS", 2);
         READ_CMD_ADDRESS = var1;
         $VALUES = new State[]{var0, var2, var1};
      }
   }
}
