package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.socksx.SocksVersion;
import java.util.List;

public class Socks5InitialResponseDecoder extends ReplayingDecoder<State> {
   public Socks5InitialResponseDecoder() {
      super(Socks5InitialResponseDecoder.State.INIT);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      this.checkpoint(Socks5InitialResponseDecoder.State.FAILURE);
      DefaultSocks5InitialResponse var4 = new DefaultSocks5InitialResponse(Socks5AuthMethod.UNACCEPTED);
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label61: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5InitialResponseDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label61;
         }

         byte var16;
         label62: {
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     return;
                  }

                  try {
                     var2.skipBytes(this.actualReadableBytes());
                     return;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label61;
                  }
               }
            } else {
               try {
                  var16 = var2.readByte();
                  if (var16 != SocksVersion.SOCKS5.byteValue()) {
                     break label62;
                  }

                  Socks5AuthMethod var12 = Socks5AuthMethod.valueOf(var2.readByte());
                  DefaultSocks5InitialResponse var5 = new DefaultSocks5InitialResponse(var12);
                  var3.add(var5);
                  this.checkpoint(Socks5InitialResponseDecoder.State.SUCCESS);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label61;
               }
            }

            try {
               var4 = this.actualReadableBytes();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label61;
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
               break label61;
            }
         }

         try {
            StringBuilder var15 = new StringBuilder();
            var15.append("unsupported version: ");
            var15.append(var16);
            var15.append(" (expected: ");
            var15.append(SocksVersion.SOCKS5.byteValue());
            var15.append(')');
            DecoderException var14 = new DecoderException(var15.toString());
            throw var14;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var13 = var10000;
      this.fail(var3, var13);
   }

   static enum State {
      private static final State[] $VALUES;
      FAILURE,
      INIT,
      SUCCESS;

      static {
         State var1 = new State("INIT", 0);
         INIT = var1;
         State var0 = new State("SUCCESS", 1);
         SUCCESS = var0;
         State var2 = new State("FAILURE", 2);
         FAILURE = var2;
         $VALUES = new State[]{var1, var0, var2};
      }
   }
}
