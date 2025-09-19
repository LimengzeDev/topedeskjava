package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.CharsetUtil;
import java.util.List;

public class Socks5PasswordAuthRequestDecoder extends ReplayingDecoder<State> {
   public Socks5PasswordAuthRequestDecoder() {
      super(Socks5PasswordAuthRequestDecoder.State.INIT);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      this.checkpoint(Socks5PasswordAuthRequestDecoder.State.FAILURE);
      DefaultSocks5PasswordAuthRequest var4 = new DefaultSocks5PasswordAuthRequest("", "");
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label71: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label71;
         }

         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  return;
               }

               try {
                  var2.skipBytes(this.actualReadableBytes());
                  return;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label71;
               }
            }
         } else {
            int var5;
            try {
               var4 = var2.readerIndex();
               var5 = var2.getByte(var4);
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label71;
            }

            if (var5 != 1) {
               try {
                  StringBuilder var19 = new StringBuilder();
                  var19.append("unsupported subnegotiation version: ");
                  var19.append(var5);
                  var19.append(" (expected: 1)");
                  DecoderException var18 = new DecoderException(var19.toString());
                  throw var18;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label71;
               }
            }

            short var6;
            try {
               var6 = var2.getUnsignedByte(var4 + 1);
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label71;
            }

            var5 = var4 + 2;

            try {
               short var7 = var2.getUnsignedByte(var5 + var6);
               var2.skipBytes(var6 + var7 + 3);
               DefaultSocks5PasswordAuthRequest var16 = new DefaultSocks5PasswordAuthRequest(var2.toString(var5, var6, CharsetUtil.US_ASCII), var2.toString(var4 + 3 + var6, var7, CharsetUtil.US_ASCII));
               var3.add(var16);
               this.checkpoint(Socks5PasswordAuthRequestDecoder.State.SUCCESS);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label71;
            }
         }

         try {
            var4 = this.actualReadableBytes();
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label71;
         }

         if (var4 <= 0) {
            return;
         }

         try {
            var3.add(var2.readRetainedSlice(var4));
            return;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      Exception var17 = var10000;
      this.fail(var3, var17);
   }

   static enum State {
      private static final State[] $VALUES;
      FAILURE,
      INIT,
      SUCCESS;

      static {
         State var2 = new State("INIT", 0);
         INIT = var2;
         State var1 = new State("SUCCESS", 1);
         SUCCESS = var1;
         State var0 = new State("FAILURE", 2);
         FAILURE = var0;
         $VALUES = new State[]{var2, var1, var0};
      }
   }
}
