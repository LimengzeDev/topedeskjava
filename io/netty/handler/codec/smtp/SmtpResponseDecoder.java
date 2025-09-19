package io.netty.handler.codec.smtp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.LineBasedFrameDecoder;
import io.netty.util.CharsetUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SmtpResponseDecoder extends LineBasedFrameDecoder {
   private List<CharSequence> details;

   public SmtpResponseDecoder(int var1) {
      super(var1);
   }

   private static DecoderException newDecoderException(ByteBuf var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Received invalid line: '");
      var3.append(var0.toString(var1, var2, CharsetUtil.US_ASCII));
      var3.append('\'');
      return new DecoderException(var3.toString());
   }

   private static int parseCode(ByteBuf var0) {
      return parseNumber(var0.readByte()) * 100 + parseNumber(var0.readByte()) * 10 + parseNumber(var0.readByte());
   }

   private static int parseNumber(byte var0) {
      return Character.digit((char)var0, 10);
   }

   protected SmtpResponse decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      ByteBuf var9 = (ByteBuf)super.decode(var1, var2);
      if (var9 == null) {
         return null;
      } else {
         Throwable var10000;
         label1281: {
            int var3;
            int var6;
            boolean var10001;
            try {
               var6 = var9.readableBytes();
               var3 = var9.readerIndex();
            } catch (Throwable var165) {
               var10000 = var165;
               var10001 = false;
               break label1281;
            }

            if (var6 >= 3) {
               label1288: {
                  int var4;
                  byte var5;
                  String var7;
                  label1273: {
                     try {
                        var4 = parseCode(var9);
                        var5 = var9.readByte();
                        if (var9.isReadable()) {
                           var7 = var9.toString(CharsetUtil.US_ASCII);
                           break label1273;
                        }
                     } catch (Throwable var163) {
                        var10000 = var163;
                        var10001 = false;
                        break label1288;
                     }

                     var7 = null;
                  }

                  List var8;
                  try {
                     var8 = this.details;
                  } catch (Throwable var162) {
                     var10000 = var162;
                     var10001 = false;
                     break label1288;
                  }

                  if (var5 != 32) {
                     if (var5 == 45) {
                        label1242: {
                           if (var7 != null) {
                              Object var166 = var8;
                              if (var8 == null) {
                                 try {
                                    var166 = new ArrayList(4);
                                    this.details = (List)var166;
                                 } catch (Throwable var155) {
                                    var10000 = var155;
                                    var10001 = false;
                                    break label1242;
                                 }
                              }

                              try {
                                 ((List)var166).add(var7);
                              } catch (Throwable var154) {
                                 var10000 = var154;
                                 var10001 = false;
                                 break label1242;
                              }
                           }

                           var9.release();
                           return null;
                        }
                     } else {
                        label1244:
                        try {
                           throw newDecoderException(var2, var3, var6);
                        } catch (Throwable var156) {
                           var10000 = var156;
                           var10001 = false;
                           break label1244;
                        }
                     }
                  } else {
                     label1287: {
                        try {
                           this.details = null;
                        } catch (Throwable var161) {
                           var10000 = var161;
                           var10001 = false;
                           break label1287;
                        }

                        List var167;
                        if (var8 != null) {
                           var167 = var8;
                           if (var7 != null) {
                              try {
                                 var8.add(var7);
                              } catch (Throwable var160) {
                                 var10000 = var160;
                                 var10001 = false;
                                 break label1287;
                              }

                              var167 = var8;
                           }
                        } else if (var7 == null) {
                           try {
                              var167 = Collections.emptyList();
                           } catch (Throwable var159) {
                              var10000 = var159;
                              var10001 = false;
                              break label1287;
                           }
                        } else {
                           try {
                              var167 = Collections.singletonList(var7);
                           } catch (Throwable var158) {
                              var10000 = var158;
                              var10001 = false;
                              break label1287;
                           }
                        }

                        DefaultSmtpResponse var168;
                        try {
                           var168 = new DefaultSmtpResponse(var4, var167);
                        } catch (Throwable var157) {
                           var10000 = var157;
                           var10001 = false;
                           break label1287;
                        }

                        var9.release();
                        return var168;
                     }
                  }
               }
            } else {
               label1277:
               try {
                  throw newDecoderException(var2, var3, var6);
               } catch (Throwable var164) {
                  var10000 = var164;
                  var10001 = false;
                  break label1277;
               }
            }
         }

         Throwable var169 = var10000;
         var9.release();
         throw var169;
      }
   }
}
