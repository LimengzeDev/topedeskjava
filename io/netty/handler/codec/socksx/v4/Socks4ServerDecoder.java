package io.netty.handler.codec.socksx.v4;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.socksx.SocksVersion;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.util.List;

public class Socks4ServerDecoder extends ReplayingDecoder<State> {
   private static final int MAX_FIELD_LENGTH = 255;
   private String dstAddr;
   private int dstPort;
   private Socks4CommandType type;
   private String userId;

   public Socks4ServerDecoder() {
      super(Socks4ServerDecoder.State.START);
      this.setSingleDecode(true);
   }

   private void fail(List<Object> var1, Exception var2) {
      Object var4 = var2;
      if (!(var2 instanceof DecoderException)) {
         var4 = new DecoderException(var2);
      }

      Socks4CommandType var8 = this.type;
      if (var8 == null) {
         var8 = Socks4CommandType.CONNECT;
      }

      String var5 = this.dstAddr;
      String var6 = "";
      if (var5 == null) {
         var5 = "";
      }

      int var3 = this.dstPort;
      if (var3 == 0) {
         var3 = 65535;
      }

      String var7 = this.userId;
      if (var7 != null) {
         var6 = var7;
      }

      DefaultSocks4CommandRequest var9 = new DefaultSocks4CommandRequest(var8, var5, var3, var6);
      var9.setDecoderResult(DecoderResult.failure((Throwable)var4));
      var1.add(var9);
      this.checkpoint(Socks4ServerDecoder.State.FAILURE);
   }

   private static String readString(String var0, ByteBuf var1) {
      int var2 = var1.bytesBefore(256, (byte)0);
      if (var2 >= 0) {
         var0 = var1.readSlice(var2).toString(CharsetUtil.US_ASCII);
         var1.skipBytes(1);
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("field '");
         var3.append(var0);
         var3.append("' longer than ");
         var3.append(255);
         var3.append(" chars");
         throw new DecoderException(var3.toString());
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label88: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label88;
         }

         short var18;
         label89: {
            label90: {
               label79: {
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3) {
                           if (var4 != 4) {
                              if (var4 != 5) {
                                 return;
                              }

                              try {
                                 var2.skipBytes(this.actualReadableBytes());
                                 return;
                              } catch (Exception var8) {
                                 var10000 = var8;
                                 var10001 = false;
                                 break label88;
                              }
                           }
                           break label90;
                        }
                        break label79;
                     }
                  } else {
                     try {
                        var18 = var2.readUnsignedByte();
                        if (var18 != SocksVersion.SOCKS4a.byteValue()) {
                           break label89;
                        }

                        this.type = Socks4CommandType.valueOf(var2.readByte());
                        this.dstPort = var2.readUnsignedShort();
                        this.dstAddr = NetUtil.intToIpAddress(var2.readInt());
                        this.checkpoint(Socks4ServerDecoder.State.READ_USERID);
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label88;
                     }
                  }

                  try {
                     this.userId = readString("userid", var2);
                     this.checkpoint(Socks4ServerDecoder.State.READ_DOMAIN);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label88;
                  }
               }

               try {
                  if (!"0.0.0.0".equals(this.dstAddr) && this.dstAddr.startsWith("0.0.0.")) {
                     this.dstAddr = readString("dstAddr", var2);
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label88;
               }

               try {
                  DefaultSocks4CommandRequest var14 = new DefaultSocks4CommandRequest(this.type, this.dstAddr, this.dstPort, this.userId);
                  var3.add(var14);
                  this.checkpoint(Socks4ServerDecoder.State.SUCCESS);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label88;
               }
            }

            try {
               var4 = this.actualReadableBytes();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label88;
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
               break label88;
            }
         }

         try {
            StringBuilder var17 = new StringBuilder();
            var17.append("unsupported protocol version: ");
            var17.append(var18);
            DecoderException var16 = new DecoderException(var17.toString());
            throw var16;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var15 = var10000;
      this.fail(var3, var15);
   }

   static enum State {
      private static final State[] $VALUES;
      FAILURE,
      READ_DOMAIN,
      READ_USERID,
      START,
      SUCCESS;

      static {
         State var2 = new State("START", 0);
         START = var2;
         State var0 = new State("READ_USERID", 1);
         READ_USERID = var0;
         State var1 = new State("READ_DOMAIN", 2);
         READ_DOMAIN = var1;
         State var4 = new State("SUCCESS", 3);
         SUCCESS = var4;
         State var3 = new State("FAILURE", 4);
         FAILURE = var3;
         $VALUES = new State[]{var2, var0, var1, var4, var3};
      }
   }
}
