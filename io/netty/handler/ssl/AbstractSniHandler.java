package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.List;
import java.util.Locale;

public abstract class AbstractSniHandler<T> extends ByteToMessageDecoder implements ChannelOutboundHandler {
   private static final int MAX_SSL_RECORDS = 4;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractSniHandler.class);
   private boolean handshakeFailed;
   private boolean readPending;
   private boolean suppressRead;

   private void fireSniCompletionEvent(ChannelHandlerContext var1, String var2, Future<T> var3) {
      Throwable var4 = var3.cause();
      if (var4 == null) {
         var1.fireUserEventTriggered(new SniCompletionEvent(var2));
      } else {
         var1.fireUserEventTriggered(new SniCompletionEvent(var2, var4));
      }

   }

   private void select(ChannelHandlerContext var1, String var2) throws Exception {
      Future var3 = this.lookup(var1, var2);
      if (var3.isDone()) {
         this.fireSniCompletionEvent(var1, var2, var3);
         this.onLookupComplete(var1, var2, var3);
      } else {
         this.suppressRead = true;
         var3.addListener(new FutureListener<T>(this, var1, var2) {
            final AbstractSniHandler this$0;
            final ChannelHandlerContext val$ctx;
            final String val$hostname;

            {
               this.this$0 = var1;
               this.val$ctx = var2;
               this.val$hostname = var3;
            }

            public void operationComplete(Future<T> var1) throws Exception {
               label298: {
                  Throwable var46;
                  Throwable var10000;
                  label299: {
                     boolean var10001;
                     try {
                        this.this$0.suppressRead = false;
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break label299;
                     }

                     DecoderException var48;
                     label290: {
                        Exception var47;
                        try {
                           try {
                              this.this$0.fireSniCompletionEvent(this.val$ctx, this.val$hostname, var1);
                              this.this$0.onLookupComplete(this.val$ctx, this.val$hostname, var1);
                              break label298;
                           } catch (DecoderException var42) {
                              var48 = var42;
                              break label290;
                           } catch (Exception var43) {
                              var47 = var43;
                           }
                        } catch (Throwable var44) {
                           var46 = var44;

                           try {
                              this.val$ctx.fireExceptionCaught(var46);
                              break label298;
                           } catch (Throwable var40) {
                              var10000 = var40;
                              var10001 = false;
                              break label299;
                           }
                        }

                        try {
                           ChannelHandlerContext var2 = this.val$ctx;
                           DecoderException var3 = new DecoderException(var47);
                           var2.fireExceptionCaught(var3);
                           break label298;
                        } catch (Throwable var41) {
                           var10000 = var41;
                           var10001 = false;
                           break label299;
                        }
                     }

                     label279:
                     try {
                        this.val$ctx.fireExceptionCaught(var48);
                        break label298;
                     } catch (Throwable var39) {
                        var10000 = var39;
                        var10001 = false;
                        break label279;
                     }
                  }

                  var46 = var10000;
                  if (this.this$0.readPending) {
                     this.this$0.readPending = false;
                     this.val$ctx.read();
                  }

                  throw var46;
               }

               if (this.this$0.readPending) {
                  this.this$0.readPending = false;
                  this.val$ctx.read();
               }

            }
         });
      }

   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      var1.bind(var2, var3);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.close(var2);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      var1.connect(var2, var3, var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      NotSslRecordException var72;
      label375: {
         if (!this.suppressRead && !this.handshakeFailed) {
            int var5 = var2.writerIndex();
            int var4 = 0;

            label370: {
               Exception var10000;
               label369:
               while(true) {
                  if (var4 >= 4) {
                     break label370;
                  }

                  int var7;
                  boolean var10001;
                  try {
                     var7 = var2.readerIndex();
                  } catch (NotSslRecordException var60) {
                     var72 = var60;
                     var10001 = false;
                     break label375;
                  } catch (Exception var61) {
                     var10000 = var61;
                     var10001 = false;
                     break;
                  }

                  int var6 = var5 - var7;
                  if (var6 < 5) {
                     return;
                  }

                  label380: {
                     try {
                        switch (var2.getUnsignedByte(var7)) {
                           case 20:
                           case 21:
                              break;
                           case 22:
                              break label380;
                           default:
                              break label370;
                        }
                     } catch (NotSslRecordException var62) {
                        var72 = var62;
                        var10001 = false;
                        break label375;
                     } catch (Exception var63) {
                        var10000 = var63;
                        var10001 = false;
                        break;
                     }

                     try {
                        var7 = SslUtils.getEncryptedPacketLength(var2, var7);
                     } catch (NotSslRecordException var58) {
                        var72 = var58;
                        var10001 = false;
                        break label375;
                     } catch (Exception var59) {
                        var10000 = var59;
                        var10001 = false;
                        break;
                     }

                     if (var7 != -2) {
                        if (var7 == -1 || var6 - 5 < var7) {
                           return;
                        }

                        try {
                           var2.skipBytes(var7);
                        } catch (NotSslRecordException var56) {
                           var72 = var56;
                           var10001 = false;
                           break label375;
                        } catch (Exception var57) {
                           var10000 = var57;
                           var10001 = false;
                           break;
                        }

                        ++var4;
                        continue;
                     }

                     try {
                        this.handshakeFailed = true;
                        StringBuilder var8 = new StringBuilder();
                        var8.append("not an SSL/TLS record: ");
                        var8.append(ByteBufUtil.hexDump(var2));
                        NotSslRecordException var67 = new NotSslRecordException(var8.toString());
                        var2.skipBytes(var2.readableBytes());
                        SniCompletionEvent var70 = new SniCompletionEvent(var67);
                        var1.fireUserEventTriggered(var70);
                        SslUtils.handleHandshakeFailure(var1, var67, true);
                        throw var67;
                     } catch (NotSslRecordException var37) {
                        var72 = var37;
                        var10001 = false;
                        break label375;
                     } catch (Exception var38) {
                        var10000 = var38;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     if (var2.getUnsignedByte(var7 + 1) != 3) {
                        break label370;
                     }

                     var4 = var2.getUnsignedShort(var7 + 3) + 5;
                  } catch (NotSslRecordException var54) {
                     var72 = var54;
                     var10001 = false;
                     break label375;
                  } catch (Exception var55) {
                     var10000 = var55;
                     var10001 = false;
                     break;
                  }

                  if (var6 < var4) {
                     return;
                  }

                  var6 = var4 + var7;
                  var4 = var7 + 43;
                  if (var6 - var4 < 6) {
                     break label370;
                  }

                  try {
                     var4 += var2.getUnsignedByte(var4) + 1;
                     var4 += var2.getUnsignedShort(var4) + 2;
                     var4 += var2.getUnsignedByte(var4) + 1;
                     var5 = var2.getUnsignedShort(var4);
                  } catch (NotSslRecordException var52) {
                     var72 = var52;
                     var10001 = false;
                     break label375;
                  } catch (Exception var53) {
                     var10000 = var53;
                     var10001 = false;
                     break;
                  }

                  var4 += 2;
                  var5 += var4;
                  if (var5 > var6) {
                     break label370;
                  }

                  while(true) {
                     if (var5 - var4 < 4) {
                        break label370;
                     }

                     try {
                        var6 = var2.getUnsignedShort(var4);
                     } catch (NotSslRecordException var50) {
                        var72 = var50;
                        var10001 = false;
                        break label375;
                     } catch (Exception var51) {
                        var10000 = var51;
                        var10001 = false;
                        break label369;
                     }

                     var7 = var4 + 2;

                     try {
                        var4 = var2.getUnsignedShort(var7);
                     } catch (NotSslRecordException var48) {
                        var72 = var48;
                        var10001 = false;
                        break label375;
                     } catch (Exception var49) {
                        var10000 = var49;
                        var10001 = false;
                        break label369;
                     }

                     var7 += 2;
                     if (var5 - var7 < var4) {
                        break label370;
                     }

                     if (var6 == 0) {
                        var4 = var7 + 2;
                        if (var5 - var4 < 3) {
                           break label370;
                        }

                        short var69;
                        try {
                           var69 = var2.getUnsignedByte(var4);
                        } catch (NotSslRecordException var46) {
                           var72 = var46;
                           var10001 = false;
                           break label375;
                        } catch (Exception var47) {
                           var10000 = var47;
                           var10001 = false;
                           break label369;
                        }

                        ++var4;
                        if (var69 != 0) {
                           break label370;
                        }

                        try {
                           var6 = var2.getUnsignedShort(var4);
                        } catch (NotSslRecordException var44) {
                           var72 = var44;
                           var10001 = false;
                           break label375;
                        } catch (Exception var45) {
                           var10000 = var45;
                           var10001 = false;
                           break label369;
                        }

                        var4 += 2;
                        if (var5 - var4 < var6) {
                           break label370;
                        }

                        String var65;
                        try {
                           var65 = var2.toString(var4, var6, CharsetUtil.US_ASCII);
                        } catch (NotSslRecordException var42) {
                           var72 = var42;
                           var10001 = false;
                           break label375;
                        } catch (Exception var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label369;
                        }

                        try {
                           this.select(var1, var65.toLowerCase(Locale.US));
                        } catch (Throwable var41) {
                           Throwable var66 = var41;

                           try {
                              PlatformDependent.throwException(var66);
                              return;
                           } catch (NotSslRecordException var39) {
                              var72 = var39;
                              var10001 = false;
                              break label375;
                           } catch (Exception var40) {
                              var10000 = var40;
                              var10001 = false;
                              break label369;
                           }
                        }

                        return;
                     }

                     var4 += var7;
                  }
               }

               Exception var9 = var10000;
               InternalLogger var71 = logger;
               if (var71.isDebugEnabled()) {
                  StringBuilder var68 = new StringBuilder();
                  var68.append("Unexpected client hello packet: ");
                  var68.append(ByteBufUtil.hexDump(var2));
                  var71.debug(var68.toString(), (Throwable)var9);
               }
            }

            this.select(var1, (String)null);
         }

         return;
      }

      NotSslRecordException var64 = var72;
      throw var64;
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.disconnect(var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      var1.flush();
   }

   protected abstract Future<T> lookup(ChannelHandlerContext var1, String var2) throws Exception;

   protected abstract void onLookupComplete(ChannelHandlerContext var1, String var2, Future<T> var3) throws Exception;

   public void read(ChannelHandlerContext var1) throws Exception {
      if (this.suppressRead) {
         this.readPending = true;
      } else {
         var1.read();
      }

   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      var1.write(var2, var3);
   }
}
