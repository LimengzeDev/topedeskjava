package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.socksx.SocksVersion;
import java.util.List;

public class Socks5InitialRequestDecoder extends ReplayingDecoder<State> {
   public Socks5InitialRequestDecoder() {
      super(Socks5InitialRequestDecoder.State.INIT);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      this.checkpoint(Socks5InitialRequestDecoder.State.FAILURE);
      DefaultSocks5InitialRequest var4 = new DefaultSocks5InitialRequest(new Socks5AuthMethod[]{Socks5AuthMethod.NO_AUTH});
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label95: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5InitialRequestDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label95;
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
                  break label95;
               }
            }
         } else {
            short var5;
            label82: {
               byte var20;
               try {
                  var20 = var2.readByte();
                  if (var20 == SocksVersion.SOCKS5.byteValue()) {
                     var5 = var2.readUnsignedByte();
                     if (this.actualReadableBytes() < var5) {
                        return;
                     }
                     break label82;
                  }
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label95;
               }

               try {
                  StringBuilder var16 = new StringBuilder();
                  var16.append("unsupported version: ");
                  var16.append(var20);
                  var16.append(" (expected: ");
                  var16.append(SocksVersion.SOCKS5.byteValue());
                  var16.append(')');
                  DecoderException var19 = new DecoderException(var16.toString());
                  throw var19;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label95;
               }
            }

            Socks5AuthMethod[] var6;
            try {
               var6 = new Socks5AuthMethod[var5];
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label95;
            }

            for(var4 = 0; var4 < var5; ++var4) {
               try {
                  var6[var4] = Socks5AuthMethod.valueOf(var2.readByte());
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label95;
               }
            }

            try {
               DefaultSocks5InitialRequest var17 = new DefaultSocks5InitialRequest(var6);
               var3.add(var17);
               this.checkpoint(Socks5InitialRequestDecoder.State.SUCCESS);
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label95;
            }
         }

         try {
            var4 = this.actualReadableBytes();
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label95;
         }

         if (var4 <= 0) {
            return;
         }

         try {
            var3.add(var2.readRetainedSlice(var4));
            return;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
         }
      }

      Exception var18 = var10000;
      this.fail(var3, var18);
   }

   static enum State {
      private static final State[] $VALUES;
      FAILURE,
      INIT,
      SUCCESS;

      static {
         State var0 = new State("INIT", 0);
         INIT = var0;
         State var2 = new State("SUCCESS", 1);
         SUCCESS = var2;
         State var1 = new State("FAILURE", 2);
         FAILURE = var1;
         $VALUES = new State[]{var0, var2, var1};
      }
   }
}
