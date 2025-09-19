package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import java.util.List;

public class Socks5PasswordAuthResponseDecoder extends ReplayingDecoder<State> {
   public Socks5PasswordAuthResponseDecoder() {
      super(Socks5PasswordAuthResponseDecoder.State.INIT);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      this.checkpoint(Socks5PasswordAuthResponseDecoder.State.FAILURE);
      DefaultSocks5PasswordAuthResponse var4 = new DefaultSocks5PasswordAuthResponse(Socks5PasswordAuthStatus.FAILURE);
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label64: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthResponseDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var11) {
            var10000 = var11;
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
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label64;
               }
            }
         } else {
            byte var16;
            try {
               var16 = var2.readByte();
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label64;
            }

            if (var16 != 1) {
               try {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("unsupported subnegotiation version: ");
                  var15.append(var16);
                  var15.append(" (expected: 1)");
                  DecoderException var14 = new DecoderException(var15.toString());
                  throw var14;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label64;
               }
            }

            try {
               DefaultSocks5PasswordAuthResponse var12 = new DefaultSocks5PasswordAuthResponse(Socks5PasswordAuthStatus.valueOf(var2.readByte()));
               var3.add(var12);
               this.checkpoint(Socks5PasswordAuthResponseDecoder.State.SUCCESS);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label64;
            }
         }

         try {
            var4 = this.actualReadableBytes();
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label64;
         }

         if (var4 <= 0) {
            return;
         }

         try {
            var3.add(var2.readRetainedSlice(var4));
            return;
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
         State var0 = new State("INIT", 0);
         INIT = var0;
         State var1 = new State("SUCCESS", 1);
         SUCCESS = var1;
         State var2 = new State("FAILURE", 2);
         FAILURE = var2;
         $VALUES = new State[]{var0, var1, var2};
      }
   }
}
