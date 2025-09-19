package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

public class WebSocket08FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements WebSocketFrameEncoder {
   private static final int GATHERING_WRITE_THRESHOLD = 1024;
   private static final byte OPCODE_BINARY = 2;
   private static final byte OPCODE_CLOSE = 8;
   private static final byte OPCODE_CONT = 0;
   private static final byte OPCODE_PING = 9;
   private static final byte OPCODE_PONG = 10;
   private static final byte OPCODE_TEXT = 1;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(WebSocket08FrameEncoder.class);
   private final boolean maskPayload;

   public WebSocket08FrameEncoder(boolean var1) {
      this.maskPayload = var1;
   }

   protected void encode(ChannelHandlerContext var1, WebSocketFrame var2, List<Object> var3) throws Exception {
      ByteBuf var12 = var2.content();
      boolean var11 = var2 instanceof TextWebSocketFrame;
      byte var9 = 0;
      StringBuilder var1280;
      int var4;
      if (var11) {
         var4 = 1;
      } else if (var2 instanceof PingWebSocketFrame) {
         var4 = 9;
      } else if (var2 instanceof PongWebSocketFrame) {
         var4 = 10;
      } else if (var2 instanceof CloseWebSocketFrame) {
         var4 = 8;
      } else if (var2 instanceof BinaryWebSocketFrame) {
         var4 = 2;
      } else {
         if (!(var2 instanceof ContinuationWebSocketFrame)) {
            var1280 = new StringBuilder();
            var1280.append("Cannot encode frame of type: ");
            var1280.append(var2.getClass().getName());
            throw new UnsupportedOperationException(var1280.toString());
         }

         var4 = 0;
      }

      int var6 = var12.readableBytes();
      InternalLogger var13 = logger;
      if (var13.isDebugEnabled()) {
         StringBuilder var14 = new StringBuilder();
         var14.append("Encoding WebSocket Frame opCode=");
         var14.append(var4);
         var14.append(" length=");
         var14.append(var6);
         var13.debug(var14.toString());
      }

      int var5;
      if (var2.isFinalFragment()) {
         var5 = 128;
      } else {
         var5 = 0;
      }

      int var7 = var2.rsv() % 8 << 4 | var5 | var4 % 128;
      if (var4 == 9 && var6 > 125) {
         var1280 = new StringBuilder();
         var1280.append("invalid payload for PING (payload length must be <= 125, was ");
         var1280.append(var6);
         throw new TooLongFrameException(var1280.toString());
      } else {
         ByteBuf var1276;
         Throwable var1278;
         label12687: {
            Throwable var10000;
            label12696: {
               boolean var10001;
               ByteBuf var1277;
               label12685: {
                  label12697: {
                     try {
                        var11 = this.maskPayload;
                     } catch (Throwable var1275) {
                        var10000 = var1275;
                        var10001 = false;
                        break label12697;
                     }

                     if (var11) {
                        var4 = 4;
                     } else {
                        var4 = 0;
                     }

                     if (var6 <= 125) {
                        label12698: {
                           label12660: {
                              var5 = var4 + 2;
                              if (!var11) {
                                 var4 = var5;
                                 if (var6 > 1024) {
                                    break label12660;
                                 }
                              }

                              var4 = var5 + var6;
                           }

                           try {
                              var1277 = var1.alloc().buffer(var4);
                           } catch (Throwable var1272) {
                              var10000 = var1272;
                              var10001 = false;
                              break label12698;
                           }

                           var1276 = var1277;

                           try {
                              var1277.writeByte(var7);
                           } catch (Throwable var1265) {
                              var10000 = var1265;
                              var10001 = false;
                              break label12696;
                           }

                           var1276 = var1277;

                           label12633: {
                              label12632: {
                                 try {
                                    if (this.maskPayload) {
                                       break label12632;
                                    }
                                 } catch (Throwable var1269) {
                                    var10000 = var1269;
                                    var10001 = false;
                                    break label12696;
                                 }

                                 var4 = (byte)var6;
                                 break label12633;
                              }

                              var4 = (byte)var6 | 128;
                           }

                           var1276 = var1277;

                           try {
                              var1277.writeByte((byte)var4);
                           } catch (Throwable var1264) {
                              var10000 = var1264;
                              var10001 = false;
                              break label12696;
                           }
                        }
                     } else {
                        short var1279;
                        if (var6 <= 65535) {
                           label12699: {
                              label12669: {
                                 var5 = var4 + 4;
                                 if (!var11) {
                                    var4 = var5;
                                    if (var6 > 1024) {
                                       break label12669;
                                    }
                                 }

                                 var4 = var5 + var6;
                              }

                              try {
                                 var1277 = var1.alloc().buffer(var4);
                              } catch (Throwable var1273) {
                                 var10000 = var1273;
                                 var10001 = false;
                                 break label12699;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var7);
                              } catch (Throwable var1263) {
                                 var10000 = var1263;
                                 var10001 = false;
                                 break label12696;
                              }

                              var1276 = var1277;

                              label12641: {
                                 label12640: {
                                    try {
                                       if (this.maskPayload) {
                                          break label12640;
                                       }
                                    } catch (Throwable var1270) {
                                       var10000 = var1270;
                                       var10001 = false;
                                       break label12696;
                                    }

                                    var1279 = 126;
                                    break label12641;
                                 }

                                 var1279 = 254;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var1279);
                              } catch (Throwable var1262) {
                                 var10000 = var1262;
                                 var10001 = false;
                                 break label12696;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var6 >>> 8 & 255);
                              } catch (Throwable var1261) {
                                 var10000 = var1261;
                                 var10001 = false;
                                 break label12696;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var6 & 255);
                              } catch (Throwable var1260) {
                                 var10000 = var1260;
                                 var10001 = false;
                                 break label12696;
                              }
                           }
                        } else {
                           label12700: {
                              label12677: {
                                 var5 = var4 + 10;
                                 if (!var11) {
                                    var4 = var5;
                                    if (var6 > 1024) {
                                       break label12677;
                                    }
                                 }

                                 var4 = var5 + var6;
                              }

                              try {
                                 var1277 = var1.alloc().buffer(var4);
                              } catch (Throwable var1274) {
                                 var10000 = var1274;
                                 var10001 = false;
                                 break label12700;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var7);
                              } catch (Throwable var1259) {
                                 var10000 = var1259;
                                 var10001 = false;
                                 break label12696;
                              }

                              var1276 = var1277;

                              label12649: {
                                 label12648: {
                                    try {
                                       if (this.maskPayload) {
                                          break label12648;
                                       }
                                    } catch (Throwable var1271) {
                                       var10000 = var1271;
                                       var10001 = false;
                                       break label12696;
                                    }

                                    var1279 = 127;
                                    break label12649;
                                 }

                                 var1279 = 255;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeByte(var1279);
                              } catch (Throwable var1258) {
                                 var10000 = var1258;
                                 var10001 = false;
                                 break label12696;
                              }

                              var1276 = var1277;

                              try {
                                 var1277.writeLong((long)var6);
                              } catch (Throwable var1257) {
                                 var10000 = var1257;
                                 var10001 = false;
                                 break label12696;
                              }
                           }
                        }
                     }
                     break label12685;
                  }

                  var1278 = var10000;
                  var1276 = null;
                  break label12687;
               }

               var1276 = var1277;

               label12709: {
                  label12702: {
                     try {
                        if (this.maskPayload) {
                           break label12702;
                        }
                     } catch (Throwable var1268) {
                        var10000 = var1268;
                        var10001 = false;
                        break label12696;
                     }

                     var1276 = var1277;

                     label12703: {
                        try {
                           if (var1277.writableBytes() < var12.readableBytes()) {
                              break label12703;
                           }
                        } catch (Throwable var1267) {
                           var10000 = var1267;
                           var10001 = false;
                           break label12696;
                        }

                        var1276 = var1277;

                        try {
                           var1277.writeBytes(var12);
                        } catch (Throwable var1245) {
                           var10000 = var1245;
                           var10001 = false;
                           break label12696;
                        }

                        var1276 = var1277;

                        try {
                           var3.add(var1277);
                           break label12709;
                        } catch (Throwable var1244) {
                           var10000 = var1244;
                           var10001 = false;
                           break label12696;
                        }
                     }

                     var1276 = var1277;

                     try {
                        var3.add(var1277);
                     } catch (Throwable var1243) {
                        var10000 = var1243;
                        var10001 = false;
                        break label12696;
                     }

                     var1276 = var1277;

                     try {
                        var3.add(var12.retain());
                        break label12709;
                     } catch (Throwable var1242) {
                        var10000 = var1242;
                        var10001 = false;
                        break label12696;
                     }
                  }

                  var1276 = var1277;

                  try {
                     var4 = (int)(Math.random() * 2.147483647E9);
                  } catch (Throwable var1256) {
                     var10000 = var1256;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  byte[] var1282;
                  try {
                     var1282 = ByteBuffer.allocate(4).putInt(var4).array();
                  } catch (Throwable var1255) {
                     var10000 = var1255;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  try {
                     var1277.writeBytes(var1282);
                  } catch (Throwable var1254) {
                     var10000 = var1254;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  ByteOrder var15;
                  try {
                     var15 = var12.order();
                  } catch (Throwable var1253) {
                     var10000 = var1253;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  ByteOrder var1281;
                  try {
                     var1281 = var1277.order();
                  } catch (Throwable var1252) {
                     var10000 = var1252;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  try {
                     var6 = var12.readerIndex();
                  } catch (Throwable var1251) {
                     var10000 = var1251;
                     var10001 = false;
                     break label12696;
                  }

                  var1276 = var1277;

                  int var10;
                  try {
                     var10 = var12.writerIndex();
                  } catch (Throwable var1250) {
                     var10000 = var1250;
                     var10001 = false;
                     break label12696;
                  }

                  int var8 = var9;
                  var5 = var6;
                  if (var15 == var1281) {
                     var5 = (var1282[0] & 255) << 24 | (var1282[1] & 255) << 16 | (var1282[2] & 255) << 8 | var1282[3] & 255;
                     var1276 = var1277;
                     var7 = var5;
                     var4 = var6;

                     label12705: {
                        try {
                           if (var15 != ByteOrder.LITTLE_ENDIAN) {
                              break label12705;
                           }
                        } catch (Throwable var1266) {
                           var10000 = var1266;
                           var10001 = false;
                           break label12696;
                        }

                        var1276 = var1277;

                        try {
                           var7 = Integer.reverseBytes(var5);
                        } catch (Throwable var1249) {
                           var10000 = var1249;
                           var10001 = false;
                           break label12696;
                        }

                        var4 = var6;
                     }

                     while(true) {
                        var8 = var9;
                        var5 = var4;
                        if (var4 + 3 >= var10) {
                           break;
                        }

                        var1276 = var1277;

                        try {
                           var1277.writeInt(var12.getInt(var4) ^ var7);
                        } catch (Throwable var1248) {
                           var10000 = var1248;
                           var10001 = false;
                           break label12696;
                        }

                        var4 += 4;
                     }
                  }

                  while(var5 < var10) {
                     var1276 = var1277;

                     try {
                        var1277.writeByte(var12.getByte(var5) ^ var1282[var8 % 4]);
                     } catch (Throwable var1247) {
                        var10000 = var1247;
                        var10001 = false;
                        break label12696;
                     }

                     ++var5;
                     ++var8;
                  }

                  var1276 = var1277;

                  try {
                     var3.add(var1277);
                  } catch (Throwable var1246) {
                     var10000 = var1246;
                     var10001 = false;
                     break label12696;
                  }
               }

               label12525:
               try {
                  return;
               } catch (Throwable var1241) {
                  var10000 = var1241;
                  var10001 = false;
                  break label12525;
               }
            }

            var1278 = var10000;
         }

         if (var1276 != null) {
            var1276.release();
         }

         throw var1278;
      }
   }
}
