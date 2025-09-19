package io.netty.handler.codec.socksx.v4;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.NetUtil;
import java.util.List;

public class Socks4ClientDecoder extends ReplayingDecoder<State> {
   public Socks4ClientDecoder() {
      super(Socks4ClientDecoder.State.START);
      this.setSingleDecode(true);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      DefaultSocks4CommandResponse var4 = new DefaultSocks4CommandResponse(Socks4CommandStatus.REJECTED_OR_FAILED);
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
      this.checkpoint(Socks4ClientDecoder.State.FAILURE);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label64: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ClientDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label64;
         }

         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  return;
               }

               try {
                  var2.skipBytes(this.actualReadableBytes());
                  return;
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label64;
               }
            }
         } else {
            short var18;
            try {
               var18 = var2.readUnsignedByte();
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label64;
            }

            if (var18 != 0) {
               try {
                  StringBuilder var17 = new StringBuilder();
                  var17.append("unsupported reply version: ");
                  var17.append(var18);
                  var17.append(" (expected: 0)");
                  DecoderException var16 = new DecoderException(var17.toString());
                  throw var16;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label64;
               }
            }

            try {
               Socks4CommandStatus var6 = Socks4CommandStatus.valueOf(var2.readByte());
               var4 = var2.readUnsignedShort();
               String var14 = NetUtil.intToIpAddress(var2.readInt());
               DefaultSocks4CommandResponse var5 = new DefaultSocks4CommandResponse(var6, var14, var4);
               var3.add(var5);
               this.checkpoint(Socks4ClientDecoder.State.SUCCESS);
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label64;
            }
         }

         try {
            var4 = this.actualReadableBytes();
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label64;
         }

         if (var4 <= 0) {
            return;
         }

         try {
            var3.add(var2.readRetainedSlice(var4));
            return;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var15 = var10000;
      this.fail(var3, var15);
   }

   static enum State {
      private static final State[] $VALUES;
      FAILURE,
      START,
      SUCCESS;

      static {
         State var0 = new State("START", 0);
         START = var0;
         State var1 = new State("SUCCESS", 1);
         SUCCESS = var1;
         State var2 = new State("FAILURE", 2);
         FAILURE = var2;
         $VALUES = new State[]{var0, var1, var2};
      }
   }
}
