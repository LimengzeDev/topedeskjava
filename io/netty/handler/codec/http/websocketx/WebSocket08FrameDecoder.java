package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteOrder;
import java.util.List;

public class WebSocket08FrameDecoder extends ByteToMessageDecoder implements WebSocketFrameDecoder {
   private static final byte OPCODE_BINARY = 2;
   private static final byte OPCODE_CLOSE = 8;
   private static final byte OPCODE_CONT = 0;
   private static final byte OPCODE_PING = 9;
   private static final byte OPCODE_PONG = 10;
   private static final byte OPCODE_TEXT = 1;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(WebSocket08FrameDecoder.class);
   private final boolean allowExtensions;
   private final boolean allowMaskMismatch;
   private final boolean expectMaskedFrames;
   private int fragmentedFramesCount;
   private boolean frameFinalFlag;
   private boolean frameMasked;
   private int frameOpcode;
   private int framePayloadLen1;
   private long framePayloadLength;
   private int frameRsv;
   private byte[] maskingKey;
   private final long maxFramePayloadLength;
   private boolean receivedClosingHandshake;
   private State state;

   public WebSocket08FrameDecoder(boolean var1, boolean var2, int var3) {
      this(var1, var2, var3, false);
   }

   public WebSocket08FrameDecoder(boolean var1, boolean var2, int var3, boolean var4) {
      this.state = WebSocket08FrameDecoder.State.READING_FIRST;
      this.expectMaskedFrames = var1;
      this.allowMaskMismatch = var4;
      this.allowExtensions = var2;
      this.maxFramePayloadLength = (long)var3;
   }

   private void protocolViolation(ChannelHandlerContext var1, CorruptedFrameException var2) {
      this.state = WebSocket08FrameDecoder.State.CORRUPT;
      if (var1.channel().isActive()) {
         Object var3;
         if (this.receivedClosingHandshake) {
            var3 = Unpooled.EMPTY_BUFFER;
         } else {
            var3 = new CloseWebSocketFrame(1002, (String)null);
         }

         var1.writeAndFlush(var3).addListener(ChannelFutureListener.CLOSE);
      }

      throw var2;
   }

   private void protocolViolation(ChannelHandlerContext var1, String var2) {
      this.protocolViolation(var1, new CorruptedFrameException(var2));
   }

   private static int toFrameLength(long var0) {
      if (var0 <= 2147483647L) {
         return (int)var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Length:");
         var2.append(var0);
         throw new TooLongFrameException(var2.toString());
      }
   }

   private void unmask(ByteBuf var1) {
      int var4 = var1.readerIndex();
      int var6 = var1.writerIndex();
      ByteOrder var7 = var1.order();
      byte[] var8 = this.maskingKey;
      int var5 = var8[0];
      int var2 = var8[1];
      int var3 = var8[2];
      var5 = var8[3] & 255 | (var5 & 255) << 24 | (var2 & 255) << 16 | (var3 & 255) << 8;
      var2 = var4;
      var3 = var5;
      if (var7 == ByteOrder.LITTLE_ENDIAN) {
         var3 = Integer.reverseBytes(var5);
         var2 = var4;
      }

      while(true) {
         var4 = var2;
         if (var2 + 3 >= var6) {
            while(var4 < var6) {
               var1.setByte(var4, var1.getByte(var4) ^ this.maskingKey[var4 % 4]);
               ++var4;
            }

            return;
         }

         var1.setInt(var2, var1.getInt(var2) ^ var3);
         var2 += 4;
      }
   }

   protected void checkCloseFrameBody(ChannelHandlerContext var1, ByteBuf var2) {
      if (var2 != null && var2.isReadable()) {
         if (var2.readableBytes() == 1) {
            this.protocolViolation(var1, "Invalid close frame body");
         }

         int var3 = var2.readerIndex();
         var2.readerIndex(0);
         short var4 = var2.readShort();
         if (var4 >= 0 && var4 <= 999 || var4 >= 1004 && var4 <= 1006 || var4 >= 1012 && var4 <= 2999) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Invalid close frame getStatus code: ");
            var5.append(var4);
            this.protocolViolation(var1, var5.toString());
         }

         if (var2.isReadable()) {
            try {
               Utf8Validator var7 = new Utf8Validator();
               var7.check(var2);
            } catch (CorruptedFrameException var6) {
               this.protocolViolation(var1, var6);
            }
         }

         var2.readerIndex(var3);
      }

   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.receivedClosingHandshake) {
         var2.skipBytes(this.actualReadableBytes());
      } else {
         int var4;
         boolean var6;
         InternalLogger var9;
         StringBuilder var1273;
         switch (null.$SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[this.state.ordinal()]) {
            case 1:
               if (!var2.isReadable()) {
                  return;
               }

               this.framePayloadLength = 0L;
               var4 = var2.readByte();
               if ((var4 & 128) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               this.frameFinalFlag = var6;
               this.frameRsv = (var4 & 112) >> 4;
               this.frameOpcode = var4 & 15;
               var9 = logger;
               if (var9.isDebugEnabled()) {
                  var9.debug("Decoding WebSocket Frame opCode={}", (Object)this.frameOpcode);
               }

               this.state = WebSocket08FrameDecoder.State.READING_SECOND;
            case 2:
               if (!var2.isReadable()) {
                  return;
               }

               var4 = var2.readByte();
               if ((var4 & 128) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               this.frameMasked = var6;
               int var5 = var4 & 127;
               this.framePayloadLen1 = var5;
               if (this.frameRsv != 0 && !this.allowExtensions) {
                  var1273 = new StringBuilder();
                  var1273.append("RSV != 0 and no extension negotiated, RSV:");
                  var1273.append(this.frameRsv);
                  this.protocolViolation(var1, var1273.toString());
                  return;
               }

               if (!this.allowMaskMismatch && this.expectMaskedFrames != var6) {
                  this.protocolViolation(var1, "received a frame that is not masked as expected");
                  return;
               }

               var4 = this.frameOpcode;
               if (var4 > 7) {
                  if (!this.frameFinalFlag) {
                     this.protocolViolation(var1, "fragmented control frame");
                     return;
                  }

                  if (var5 > 125) {
                     this.protocolViolation(var1, "control frame with payload length > 125 octets");
                     return;
                  }

                  if (var4 != 8 && var4 != 9 && var4 != 10) {
                     var1273 = new StringBuilder();
                     var1273.append("control frame using reserved opcode ");
                     var1273.append(this.frameOpcode);
                     this.protocolViolation(var1, var1273.toString());
                     return;
                  }

                  if (var4 == 8 && var5 == 1) {
                     this.protocolViolation(var1, "received close control frame with payload len 1");
                     return;
                  }
               } else {
                  if (var4 != 0 && var4 != 1 && var4 != 2) {
                     var1273 = new StringBuilder();
                     var1273.append("data frame using reserved opcode ");
                     var1273.append(this.frameOpcode);
                     this.protocolViolation(var1, var1273.toString());
                     return;
                  }

                  var5 = this.fragmentedFramesCount;
                  if (var5 == 0 && var4 == 0) {
                     this.protocolViolation(var1, "received continuation data frame outside fragmented message");
                     return;
                  }

                  if (var5 != 0 && var4 != 0 && var4 != 9) {
                     this.protocolViolation(var1, "received non-continuation data frame while inside fragmented message");
                     return;
                  }
               }

               this.state = WebSocket08FrameDecoder.State.READING_SIZE;
            case 3:
               var4 = this.framePayloadLen1;
               long var7;
               if (var4 == 126) {
                  if (var2.readableBytes() < 2) {
                     return;
                  }

                  var7 = (long)var2.readUnsignedShort();
                  this.framePayloadLength = var7;
                  if (var7 < 126L) {
                     this.protocolViolation(var1, "invalid data frame length (not using minimal length encoding)");
                     return;
                  }
               } else if (var4 == 127) {
                  if (var2.readableBytes() < 8) {
                     return;
                  }

                  var7 = var2.readLong();
                  this.framePayloadLength = var7;
                  if (var7 < 65536L) {
                     this.protocolViolation(var1, "invalid data frame length (not using minimal length encoding)");
                     return;
                  }
               } else {
                  this.framePayloadLength = (long)var4;
               }

               if (this.framePayloadLength > this.maxFramePayloadLength) {
                  var1273 = new StringBuilder();
                  var1273.append("Max frame length of ");
                  var1273.append(this.maxFramePayloadLength);
                  var1273.append(" has been exceeded.");
                  this.protocolViolation(var1, var1273.toString());
                  return;
               }

               var9 = logger;
               if (var9.isDebugEnabled()) {
                  var9.debug("Decoding WebSocket Frame length={}", (Object)this.framePayloadLength);
               }

               this.state = WebSocket08FrameDecoder.State.MASKING_KEY;
            case 4:
               if (this.frameMasked) {
                  if (var2.readableBytes() < 4) {
                     return;
                  }

                  if (this.maskingKey == null) {
                     this.maskingKey = new byte[4];
                  }

                  var2.readBytes(this.maskingKey);
               }

               this.state = WebSocket08FrameDecoder.State.PAYLOAD;
            case 5:
               break;
            case 6:
               if (var2.isReadable()) {
                  var2.readByte();
               }

               return;
            default:
               throw new Error("Shouldn't reach here.");
         }

         if ((long)var2.readableBytes() >= this.framePayloadLength) {
            ByteBuf var1280 = null;

            Throwable var10000;
            label15297: {
               boolean var10001;
               try {
                  var2 = ByteBufUtil.readBytes(var1.alloc(), var2, toFrameLength(this.framePayloadLength));
               } catch (Throwable var1269) {
                  var10000 = var1269;
                  var10001 = false;
                  break label15297;
               }

               var1280 = var2;

               try {
                  this.state = WebSocket08FrameDecoder.State.READING_FIRST;
               } catch (Throwable var1268) {
                  var10000 = var1268;
                  var10001 = false;
                  break label15297;
               }

               var1280 = var2;

               label15298: {
                  try {
                     if (!this.frameMasked) {
                        break label15298;
                     }
                  } catch (Throwable var1267) {
                     var10000 = var1267;
                     var10001 = false;
                     break label15297;
                  }

                  var1280 = var2;

                  try {
                     this.unmask(var2);
                  } catch (Throwable var1266) {
                     var10000 = var1266;
                     var10001 = false;
                     break label15297;
                  }
               }

               var1280 = var2;

               try {
                  var4 = this.frameOpcode;
               } catch (Throwable var1265) {
                  var10000 = var1265;
                  var10001 = false;
                  break label15297;
               }

               if (var4 == 9) {
                  label15299: {
                     var1280 = var2;

                     PingWebSocketFrame var1270;
                     try {
                        var1270 = new PingWebSocketFrame;
                     } catch (Throwable var1237) {
                        var10000 = var1237;
                        var10001 = false;
                        break label15299;
                     }

                     var1280 = var2;

                     try {
                        var1270.<init>(this.frameFinalFlag, this.frameRsv, var2);
                     } catch (Throwable var1236) {
                        var10000 = var1236;
                        var10001 = false;
                        break label15299;
                     }

                     var1280 = var2;

                     label15143:
                     try {
                        var3.add(var1270);
                        return;
                     } catch (Throwable var1235) {
                        var10000 = var1235;
                        var10001 = false;
                        break label15143;
                     }
                  }
               } else if (var4 == 10) {
                  label15300: {
                     var1280 = var2;

                     PongWebSocketFrame var1271;
                     try {
                        var1271 = new PongWebSocketFrame;
                     } catch (Throwable var1240) {
                        var10000 = var1240;
                        var10001 = false;
                        break label15300;
                     }

                     var1280 = var2;

                     try {
                        var1271.<init>(this.frameFinalFlag, this.frameRsv, var2);
                     } catch (Throwable var1239) {
                        var10000 = var1239;
                        var10001 = false;
                        break label15300;
                     }

                     var1280 = var2;

                     label15154:
                     try {
                        var3.add(var1271);
                        return;
                     } catch (Throwable var1238) {
                        var10000 = var1238;
                        var10001 = false;
                        break label15154;
                     }
                  }
               } else if (var4 == 8) {
                  label15301: {
                     var1280 = var2;

                     try {
                        this.receivedClosingHandshake = true;
                     } catch (Throwable var1245) {
                        var10000 = var1245;
                        var10001 = false;
                        break label15301;
                     }

                     var1280 = var2;

                     try {
                        this.checkCloseFrameBody(var1, var2);
                     } catch (Throwable var1244) {
                        var10000 = var1244;
                        var10001 = false;
                        break label15301;
                     }

                     var1280 = var2;

                     CloseWebSocketFrame var1272;
                     try {
                        var1272 = new CloseWebSocketFrame;
                     } catch (Throwable var1243) {
                        var10000 = var1243;
                        var10001 = false;
                        break label15301;
                     }

                     var1280 = var2;

                     try {
                        var1272.<init>(this.frameFinalFlag, this.frameRsv, var2);
                     } catch (Throwable var1242) {
                        var10000 = var1242;
                        var10001 = false;
                        break label15301;
                     }

                     var1280 = var2;

                     label15165:
                     try {
                        var3.add(var1272);
                        return;
                     } catch (Throwable var1241) {
                        var10000 = var1241;
                        var10001 = false;
                        break label15165;
                     }
                  }
               } else {
                  label15302: {
                     var1280 = var2;

                     label15303: {
                        label15256: {
                           try {
                              if (!this.frameFinalFlag) {
                                 break label15256;
                              }
                           } catch (Throwable var1264) {
                              var10000 = var1264;
                              var10001 = false;
                              break label15302;
                           }

                           if (var4 != 9) {
                              var1280 = var2;

                              try {
                                 this.fragmentedFramesCount = 0;
                              } catch (Throwable var1263) {
                                 var10000 = var1263;
                                 var10001 = false;
                                 break label15302;
                              }
                           }
                           break label15303;
                        }

                        var1280 = var2;

                        try {
                           ++this.fragmentedFramesCount;
                        } catch (Throwable var1262) {
                           var10000 = var1262;
                           var10001 = false;
                           break label15302;
                        }
                     }

                     if (var4 == 1) {
                        label15304: {
                           var1280 = var2;

                           TextWebSocketFrame var1274;
                           try {
                              var1274 = new TextWebSocketFrame;
                           } catch (Throwable var1248) {
                              var10000 = var1248;
                              var10001 = false;
                              break label15304;
                           }

                           var1280 = var2;

                           try {
                              var1274.<init>(this.frameFinalFlag, this.frameRsv, var2);
                           } catch (Throwable var1247) {
                              var10000 = var1247;
                              var10001 = false;
                              break label15304;
                           }

                           var1280 = var2;

                           label15184:
                           try {
                              var3.add(var1274);
                              return;
                           } catch (Throwable var1246) {
                              var10000 = var1246;
                              var10001 = false;
                              break label15184;
                           }
                        }
                     } else if (var4 == 2) {
                        label15305: {
                           var1280 = var2;

                           BinaryWebSocketFrame var1275;
                           try {
                              var1275 = new BinaryWebSocketFrame;
                           } catch (Throwable var1251) {
                              var10000 = var1251;
                              var10001 = false;
                              break label15305;
                           }

                           var1280 = var2;

                           try {
                              var1275.<init>(this.frameFinalFlag, this.frameRsv, var2);
                           } catch (Throwable var1250) {
                              var10000 = var1250;
                              var10001 = false;
                              break label15305;
                           }

                           var1280 = var2;

                           label15195:
                           try {
                              var3.add(var1275);
                              return;
                           } catch (Throwable var1249) {
                              var10000 = var1249;
                              var10001 = false;
                              break label15195;
                           }
                        }
                     } else if (var4 == 0) {
                        label15306: {
                           var1280 = var2;

                           ContinuationWebSocketFrame var1276;
                           try {
                              var1276 = new ContinuationWebSocketFrame;
                           } catch (Throwable var1254) {
                              var10000 = var1254;
                              var10001 = false;
                              break label15306;
                           }

                           var1280 = var2;

                           try {
                              var1276.<init>(this.frameFinalFlag, this.frameRsv, var2);
                           } catch (Throwable var1253) {
                              var10000 = var1253;
                              var10001 = false;
                              break label15306;
                           }

                           var1280 = var2;

                           label15206:
                           try {
                              var3.add(var1276);
                              return;
                           } catch (Throwable var1252) {
                              var10000 = var1252;
                              var10001 = false;
                              break label15206;
                           }
                        }
                     } else {
                        label15307: {
                           var1280 = var2;

                           UnsupportedOperationException var1277;
                           try {
                              var1277 = new UnsupportedOperationException;
                           } catch (Throwable var1261) {
                              var10000 = var1261;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           StringBuilder var1278;
                           try {
                              var1278 = new StringBuilder;
                           } catch (Throwable var1260) {
                              var10000 = var1260;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           try {
                              var1278.<init>();
                           } catch (Throwable var1259) {
                              var10000 = var1259;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           try {
                              var1278.append("Cannot decode web socket frame with opcode: ");
                           } catch (Throwable var1258) {
                              var10000 = var1258;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           try {
                              var1278.append(this.frameOpcode);
                           } catch (Throwable var1257) {
                              var10000 = var1257;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           try {
                              var1277.<init>(var1278.toString());
                           } catch (Throwable var1256) {
                              var10000 = var1256;
                              var10001 = false;
                              break label15307;
                           }

                           var1280 = var2;

                           label15217:
                           try {
                              throw var1277;
                           } catch (Throwable var1255) {
                              var10000 = var1255;
                              var10001 = false;
                              break label15217;
                           }
                        }
                     }
                  }
               }
            }

            Throwable var1279 = var10000;
            if (var1280 != null) {
               var1280.release();
            }

            throw var1279;
         }
      }
   }

   static enum State {
      private static final State[] $VALUES;
      CORRUPT,
      MASKING_KEY,
      PAYLOAD,
      READING_FIRST,
      READING_SECOND,
      READING_SIZE;

      static {
         State var5 = new State("READING_FIRST", 0);
         READING_FIRST = var5;
         State var3 = new State("READING_SECOND", 1);
         READING_SECOND = var3;
         State var0 = new State("READING_SIZE", 2);
         READING_SIZE = var0;
         State var2 = new State("MASKING_KEY", 3);
         MASKING_KEY = var2;
         State var4 = new State("PAYLOAD", 4);
         PAYLOAD = var4;
         State var1 = new State("CORRUPT", 5);
         CORRUPT = var1;
         $VALUES = new State[]{var5, var3, var0, var2, var4, var1};
      }
   }
}
