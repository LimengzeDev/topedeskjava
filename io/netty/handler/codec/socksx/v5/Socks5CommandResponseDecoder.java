package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.socksx.SocksVersion;
import java.util.List;
import java.util.Objects;

public class Socks5CommandResponseDecoder extends ReplayingDecoder<State> {
   private final Socks5AddressDecoder addressDecoder;

   public Socks5CommandResponseDecoder() {
      this(Socks5AddressDecoder.DEFAULT);
   }

   public Socks5CommandResponseDecoder(Socks5AddressDecoder var1) {
      super(Socks5CommandResponseDecoder.State.INIT);
      Objects.requireNonNull(var1, "addressDecoder");
      this.addressDecoder = var1;
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var3 = var2;
      if (!(var2 instanceof DecoderException)) {
         var3 = new DecoderException(var2);
      }

      this.checkpoint(Socks5CommandResponseDecoder.State.FAILURE);
      DefaultSocks5CommandResponse var4 = new DefaultSocks5CommandResponse(Socks5CommandStatus.FAILURE, Socks5AddressType.IPv4, (String)null, 0);
      var4.setDecoderResult(DecoderResult.failure((Throwable)var3));
      var1.add(var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label61: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandResponseDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label61;
         }

         byte var18;
         label62: {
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
                     break label61;
                  }
               }
            } else {
               try {
                  var18 = var2.readByte();
                  if (var18 != SocksVersion.SOCKS5.byteValue()) {
                     break label62;
                  }

                  Socks5CommandStatus var14 = Socks5CommandStatus.valueOf(var2.readByte());
                  var2.skipBytes(1);
                  Socks5AddressType var6 = Socks5AddressType.valueOf(var2.readByte());
                  String var7 = this.addressDecoder.decodeAddress(var6, var2);
                  var4 = var2.readUnsignedShort();
                  DefaultSocks5CommandResponse var5 = new DefaultSocks5CommandResponse(var14, var6, var7, var4);
                  var3.add(var5);
                  this.checkpoint(Socks5CommandResponseDecoder.State.SUCCESS);
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label61;
               }
            }

            try {
               var4 = this.actualReadableBytes();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label61;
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
               break label61;
            }
         }

         try {
            StringBuilder var16 = new StringBuilder();
            var16.append("unsupported version: ");
            var16.append(var18);
            var16.append(" (expected: ");
            var16.append(SocksVersion.SOCKS5.byteValue());
            var16.append(')');
            DecoderException var17 = new DecoderException(var16.toString());
            throw var17;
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
