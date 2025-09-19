package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Http2ConnectionHandler extends ByteToMessageDecoder implements Http2LifecycleManager, ChannelOutboundHandler {
   private static final Http2Headers HEADERS_TOO_LARGE_HEADERS;
   private static final ByteBuf HTTP_1_X_BUF;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Http2ConnectionHandler.class);
   private BaseDecoder byteDecoder;
   private ChannelFutureListener closeListener;
   private final Http2ConnectionDecoder decoder;
   private final Http2ConnectionEncoder encoder;
   private long gracefulShutdownTimeoutMillis;
   private final Http2Settings initialSettings;

   static {
      HEADERS_TOO_LARGE_HEADERS = ReadOnlyHttp2Headers.serverHeaders(false, HttpResponseStatus.REQUEST_HEADER_FIELDS_TOO_LARGE.codeAsText());
      HTTP_1_X_BUF = Unpooled.unreleasableBuffer(Unpooled.wrappedBuffer(new byte[]{72, 84, 84, 80, 47, 49, 46})).asReadOnly();
   }

   protected Http2ConnectionHandler(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2, Http2Settings var3) {
      this.initialSettings = (Http2Settings)ObjectUtil.checkNotNull(var3, "initialSettings");
      this.decoder = (Http2ConnectionDecoder)ObjectUtil.checkNotNull(var1, "decoder");
      this.encoder = (Http2ConnectionEncoder)ObjectUtil.checkNotNull(var2, "encoder");
      if (var2.connection() != var1.connection()) {
         throw new IllegalArgumentException("Encoder and Decoder do not share the same connection object");
      }
   }

   Http2ConnectionHandler(boolean var1, Http2FrameWriter var2, Http2FrameLogger var3, Http2Settings var4) {
      this.initialSettings = (Http2Settings)ObjectUtil.checkNotNull(var4, "initialSettings");
      DefaultHttp2Connection var7 = new DefaultHttp2Connection(var1);
      Long var9 = var4.maxHeaderListSize();
      DefaultHttp2HeadersDecoder var10;
      if (var9 == null) {
         var10 = new DefaultHttp2HeadersDecoder(true);
      } else {
         var10 = new DefaultHttp2HeadersDecoder(true, var9);
      }

      DefaultHttp2FrameReader var6 = new DefaultHttp2FrameReader(var10);
      Object var5 = var2;
      Object var11 = var6;
      if (var3 != null) {
         var5 = new Http2OutboundFrameLogger(var2, var3);
         var11 = new Http2InboundFrameLogger(var6, var3);
      }

      DefaultHttp2ConnectionEncoder var8 = new DefaultHttp2ConnectionEncoder(var7, (Http2FrameWriter)var5);
      this.encoder = var8;
      this.decoder = new DefaultHttp2ConnectionDecoder(var7, var8, (Http2FrameReader)var11);
   }

   private void checkCloseConnection(ChannelFuture var1) {
      if (this.closeListener != null && this.isGracefulShutdownComplete()) {
         ChannelFutureListener var2 = this.closeListener;
         this.closeListener = null;

         try {
            var2.operationComplete(var1);
         } catch (Exception var3) {
            throw new IllegalStateException("Close listener threw an unexpected exception", var3);
         }
      }

   }

   private static ByteBuf clientPrefaceString(Http2Connection var0) {
      ByteBuf var1;
      if (var0.isServer()) {
         var1 = Http2CodecUtil.connectionPrefaceBuf();
      } else {
         var1 = null;
      }

      return var1;
   }

   private void closeConnectionOnError(ChannelHandlerContext var1, ChannelFuture var2) {
      if (!var2.isSuccess()) {
         this.onConnectionError(var1, true, var2.cause(), (Http2Exception)null);
      }

   }

   private void doGracefulShutdown(ChannelHandlerContext var1, ChannelFuture var2, ChannelPromise var3) {
      if (this.isGracefulShutdownComplete()) {
         var2.addListener(new ClosingChannelFutureListener(var1, var3));
      } else {
         long var4 = this.gracefulShutdownTimeoutMillis;
         if (var4 < 0L) {
            this.closeListener = new ClosingChannelFutureListener(var1, var3);
         } else {
            this.closeListener = new ClosingChannelFutureListener(var1, var3, var4, TimeUnit.MILLISECONDS);
         }
      }

   }

   private ChannelFuture goAway(ChannelHandlerContext var1, Http2Exception var2) {
      Http2Error var5;
      if (var2 != null) {
         var5 = var2.error();
      } else {
         var5 = Http2Error.NO_ERROR;
      }

      long var3 = var5.code();
      return this.goAway(var1, this.connection().remote().lastStreamCreated(), var3, Http2CodecUtil.toByteBuf(var1, var2), var1.newPromise());
   }

   private boolean prefaceSent() {
      BaseDecoder var2 = this.byteDecoder;
      boolean var1;
      if (var2 != null && var2.prefaceSent()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void processGoAwayWriteResult(ChannelHandlerContext var0, int var1, long var2, ByteBuf var4, ChannelFuture var5) {
      try {
         InternalLogger var6;
         if (var5.isSuccess()) {
            if (var2 != Http2Error.NO_ERROR.code()) {
               var6 = logger;
               if (var6.isDebugEnabled()) {
                  var6.debug("{} Sent GOAWAY: lastStreamId '{}', errorCode '{}', debugData '{}'. Forcing shutdown of the connection.", var0.channel(), var1, var2, var4.toString(CharsetUtil.UTF_8), var5.cause());
               }

               var0.close();
            }
         } else {
            var6 = logger;
            if (var6.isDebugEnabled()) {
               var6.debug("{} Sending GOAWAY failed: lastStreamId '{}', errorCode '{}', debugData '{}'. Forcing shutdown of the connection.", var0.channel(), var1, var2, var4.toString(CharsetUtil.UTF_8), var5.cause());
            }

            var0.close();
         }
      } finally {
         var4.release();
      }

   }

   private void processRstStreamWriteResult(ChannelHandlerContext var1, Http2Stream var2, ChannelFuture var3) {
      if (var3.isSuccess()) {
         this.closeStream(var2, var3);
      } else {
         this.onConnectionError(var1, true, var3.cause(), (Http2Exception)null);
      }

   }

   private ChannelFuture resetStream(ChannelHandlerContext var1, Http2Stream var2, long var3, ChannelPromise var5) {
      var5 = var5.unvoid();
      if (var2.isResetSent()) {
         return var5.setSuccess();
      } else {
         Object var6;
         if (var2.state() == Http2Stream.State.IDLE || this.connection().local().created(var2) && !var2.isHeadersSent() && !var2.isPushPromiseSent()) {
            var6 = var5.setSuccess();
         } else {
            var6 = this.frameWriter().writeRstStream(var1, var2.id(), var3, var5);
         }

         var2.resetSent();
         if (((ChannelFuture)var6).isDone()) {
            this.processRstStreamWriteResult(var1, var2, (ChannelFuture)var6);
         } else {
            ((ChannelFuture)var6).addListener(new ChannelFutureListener(this, var1, var2) {
               final Http2ConnectionHandler this$0;
               final ChannelHandlerContext val$ctx;
               final Http2Stream val$stream;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
                  this.val$stream = var3;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  this.this$0.processRstStreamWriteResult(this.val$ctx, this.val$stream, var1);
               }
            });
         }

         return (ChannelFuture)var6;
      }
   }

   private ChannelFuture resetUnknownStream(ChannelHandlerContext var1, int var2, long var3, ChannelPromise var5) {
      ChannelFuture var6 = this.frameWriter().writeRstStream(var1, var2, var3, var5);
      if (var6.isDone()) {
         this.closeConnectionOnError(var1, var6);
      } else {
         var6.addListener(new ChannelFutureListener(this, var1) {
            final Http2ConnectionHandler this$0;
            final ChannelHandlerContext val$ctx;

            {
               this.this$0 = var1;
               this.val$ctx = var2;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               this.this$0.closeConnectionOnError(this.val$ctx, var1);
            }
         });
      }

      return var6;
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      var1.bind(var2, var3);
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      if (this.byteDecoder == null) {
         this.byteDecoder = new PrefaceDecoder(this, var1);
      }

      this.byteDecoder.channelActive(var1);
      super.channelActive(var1);
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      super.channelInactive(var1);
      BaseDecoder var2 = this.byteDecoder;
      if (var2 != null) {
         var2.channelInactive(var1);
         this.byteDecoder = null;
      }

   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      try {
         this.channelReadComplete0(var1);
      } finally {
         this.flush(var1);
      }

   }

   void channelReadComplete0(ChannelHandlerContext var1) throws Exception {
      super.channelReadComplete(var1);
   }

   public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
      try {
         if (var1.channel().isWritable()) {
            this.flush(var1);
         }

         this.encoder.flowController().channelWritabilityChanged();
      } finally {
         super.channelWritabilityChanged(var1);
      }

   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      ChannelPromise var3 = var2.unvoid();
      if (!var1.channel().isActive()) {
         var1.close(var3);
      } else {
         ChannelFuture var4;
         if (this.connection().goAwaySent()) {
            var4 = var1.write(Unpooled.EMPTY_BUFFER);
         } else {
            var4 = this.goAway(var1, (Http2Exception)null);
         }

         var1.flush();
         this.doGracefulShutdown(var1, var4, var3);
      }
   }

   public void closeStream(Http2Stream var1, ChannelFuture var2) {
      var1.close();
      if (var2.isDone()) {
         this.checkCloseConnection(var2);
      } else {
         var2.addListener(new ChannelFutureListener(this) {
            final Http2ConnectionHandler this$0;

            {
               this.this$0 = var1;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               this.this$0.checkCloseConnection(var1);
            }
         });
      }

   }

   public void closeStreamLocal(Http2Stream var1, ChannelFuture var2) {
      int var3 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var1.state().ordinal()];
      if (var3 != 1 && var3 != 2) {
         this.closeStream(var1, var2);
      } else {
         var1.closeLocalSide();
      }

   }

   public void closeStreamRemote(Http2Stream var1, ChannelFuture var2) {
      int var3 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var1.state().ordinal()];
      if (var3 != 2 && var3 != 3) {
         this.closeStream(var1, var2);
      } else {
         var1.closeRemoteSide();
      }

   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      var1.connect(var2, var3, var4);
   }

   public Http2Connection connection() {
      return this.encoder.connection();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      this.byteDecoder.decode(var1, var2, var3);
   }

   public Http2ConnectionDecoder decoder() {
      return this.decoder;
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.disconnect(var2);
   }

   public Http2ConnectionEncoder encoder() {
      return this.encoder;
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (Http2CodecUtil.getEmbeddedHttp2Exception(var2) != null) {
         this.onError(var1, false, var2);
      } else {
         super.exceptionCaught(var1, var2);
      }

   }

   public void flush(ChannelHandlerContext var1) {
      Http2Exception var2;
      try {
         try {
            this.encoder.flowController().writePendingBytes();
            var1.flush();
            return;
         } catch (Http2Exception var5) {
            var2 = var5;
         }
      } catch (Throwable var6) {
         this.onError(var1, true, Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, var6, "Error flushing"));
         return;
      }

      this.onError(var1, true, var2);
   }

   protected Http2FrameWriter frameWriter() {
      return this.encoder().frameWriter();
   }

   public ChannelFuture goAway(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5, ChannelPromise var6) {
      ChannelPromise var7 = var6;

      Throwable var10000;
      label2393: {
         boolean var10001;
         try {
            var6 = var6.unvoid();
         } catch (Throwable var315) {
            var10000 = var315;
            var10001 = false;
            break label2393;
         }

         var7 = var6;

         Http2Connection var8;
         try {
            var8 = this.connection();
         } catch (Throwable var314) {
            var10000 = var314;
            var10001 = false;
            break label2393;
         }

         var7 = var6;

         label2394: {
            label2395: {
               label2396: {
                  try {
                     if (!this.connection().goAwaySent()) {
                        break label2396;
                     }
                  } catch (Throwable var313) {
                     var10000 = var313;
                     var10001 = false;
                     break label2393;
                  }

                  var7 = var6;

                  try {
                     if (var2 == this.connection().remote().lastStreamKnownByPeer()) {
                        break label2394;
                     }
                  } catch (Throwable var311) {
                     var10000 = var311;
                     var10001 = false;
                     break label2393;
                  }

                  var7 = var6;

                  try {
                     if (var2 > var8.remote().lastStreamKnownByPeer()) {
                        break label2395;
                     }
                  } catch (Throwable var312) {
                     var10000 = var312;
                     var10001 = false;
                     break label2393;
                  }
               }

               var7 = var6;

               try {
                  var8.goAwaySent(var2, var3, var5);
               } catch (Throwable var310) {
                  var10000 = var310;
                  var10001 = false;
                  break label2393;
               }

               var7 = var6;

               try {
                  var5.retain();
               } catch (Throwable var309) {
                  var10000 = var309;
                  var10001 = false;
                  break label2393;
               }

               var7 = var6;

               ChannelFuture var9;
               try {
                  var9 = this.frameWriter().writeGoAway(var1, var2, var3, var5, var6);
               } catch (Throwable var308) {
                  var10000 = var308;
                  var10001 = false;
                  break label2393;
               }

               var7 = var6;

               label2397: {
                  label2398: {
                     try {
                        if (!var9.isDone()) {
                           break label2398;
                        }
                     } catch (Throwable var307) {
                        var10000 = var307;
                        var10001 = false;
                        break label2393;
                     }

                     var7 = var6;

                     try {
                        processGoAwayWriteResult(var1, var2, var3, var5, var9);
                        break label2397;
                     } catch (Throwable var306) {
                        var10000 = var306;
                        var10001 = false;
                        break label2393;
                     }
                  }

                  var7 = var6;

                  ChannelFutureListener var317;
                  try {
                     var317 = new ChannelFutureListener() {
                        final Http2ConnectionHandler this$0;
                        final ChannelHandlerContext val$ctx;
                        final ByteBuf val$debugData;
                        final long val$errorCode;
                        final int val$lastStreamId;

                        {
                           this.this$0 = var1;
                           this.val$ctx = var2;
                           this.val$lastStreamId = var3;
                           this.val$errorCode = var4;
                           this.val$debugData = var6;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           Http2ConnectionHandler.processGoAwayWriteResult(this.val$ctx, this.val$lastStreamId, this.val$errorCode, this.val$debugData, var1);
                        }
                     };
                  } catch (Throwable var305) {
                     var10000 = var305;
                     var10001 = false;
                     break label2393;
                  }

                  var7 = var6;

                  try {
                     var317.<init>(this, var1, var2, var3, var5);
                  } catch (Throwable var304) {
                     var10000 = var304;
                     var10001 = false;
                     break label2393;
                  }

                  var7 = var6;

                  try {
                     var9.addListener(var317);
                  } catch (Throwable var303) {
                     var10000 = var303;
                     var10001 = false;
                     break label2393;
                  }
               }

               try {
                  return var9;
               } catch (Throwable var302) {
                  var10000 = var302;
                  var10001 = false;
                  break label2393;
               }
            }

            var7 = var6;

            try {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Last stream identifier must not increase between sending multiple GOAWAY frames (was '%d', is '%d').", var8.remote().lastStreamKnownByPeer(), var2);
            } catch (Throwable var301) {
               var10000 = var301;
               var10001 = false;
               break label2393;
            }
         }

         var7 = var6;

         try {
            var5.release();
         } catch (Throwable var300) {
            var10000 = var300;
            var10001 = false;
            break label2393;
         }

         var7 = var6;

         label2323:
         try {
            return var6.setSuccess();
         } catch (Throwable var299) {
            var10000 = var299;
            var10001 = false;
            break label2323;
         }
      }

      Throwable var316 = var10000;
      var5.release();
      return var7.setFailure(var316);
   }

   public long gracefulShutdownTimeoutMillis() {
      return this.gracefulShutdownTimeoutMillis;
   }

   public void gracefulShutdownTimeoutMillis(long var1) {
      if (var1 >= -1L) {
         this.gracefulShutdownTimeoutMillis = var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("gracefulShutdownTimeoutMillis: ");
         var3.append(var1);
         var3.append(" (expected: -1 for indefinite or >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   protected void handleServerHeaderDecodeSizeError(ChannelHandlerContext var1, Http2Stream var2) {
      this.encoder().writeHeaders(var1, var2.id(), HEADERS_TOO_LARGE_HEADERS, 0, true, var1.newPromise());
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.encoder.lifecycleManager(this);
      this.decoder.lifecycleManager(this);
      this.encoder.flowController().channelHandlerContext(var1);
      this.decoder.flowController().channelHandlerContext(var1);
      this.byteDecoder = new PrefaceDecoder(this, var1);
   }

   protected void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
      BaseDecoder var2 = this.byteDecoder;
      if (var2 != null) {
         var2.handlerRemoved(var1);
         this.byteDecoder = null;
      }

   }

   protected boolean isGracefulShutdownComplete() {
      boolean var1;
      if (this.connection().numActiveStreams() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onConnectionError(ChannelHandlerContext var1, boolean var2, Throwable var3, Http2Exception var4) {
      Http2Exception var5 = var4;
      if (var4 == null) {
         var5 = new Http2Exception(Http2Error.INTERNAL_ERROR, var3.getMessage(), var3);
      }

      ChannelPromise var6 = var1.newPromise();
      ChannelFuture var7 = this.goAway(var1, var5);
      if (null.$SwitchMap$io$netty$handler$codec$http2$Http2Exception$ShutdownHint[var5.shutdownHint().ordinal()] != 1) {
         var7.addListener(new ClosingChannelFutureListener(var1, var6));
      } else {
         this.doGracefulShutdown(var1, var7, var6);
      }

   }

   public void onError(ChannelHandlerContext var1, boolean var2, Throwable var3) {
      Http2Exception var4 = Http2CodecUtil.getEmbeddedHttp2Exception(var3);
      if (Http2Exception.isStreamError(var4)) {
         this.onStreamError(var1, var2, var3, (Http2Exception.StreamException)var4);
      } else if (var4 instanceof Http2Exception.CompositeStreamException) {
         Iterator var5 = ((Http2Exception.CompositeStreamException)var4).iterator();

         while(var5.hasNext()) {
            this.onStreamError(var1, var2, var3, (Http2Exception.StreamException)var5.next());
         }
      } else {
         this.onConnectionError(var1, var2, var3, var4);
      }

      var1.flush();
   }

   public void onHttpClientUpgrade() throws Http2Exception {
      if (!this.connection().isServer()) {
         if (this.prefaceSent()) {
            if (!this.decoder.prefaceReceived()) {
               this.connection().local().createStream(1, true);
            } else {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP upgrade must occur before HTTP/2 preface is received");
            }
         } else {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "HTTP upgrade must occur after preface was sent");
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Client-side HTTP upgrade requested for a server");
      }
   }

   public void onHttpServerUpgrade(Http2Settings var1) throws Http2Exception {
      if (this.connection().isServer()) {
         if (this.prefaceSent()) {
            if (!this.decoder.prefaceReceived()) {
               this.encoder.remoteSettings(var1);
               this.connection().remote().createStream(1, true);
            } else {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP upgrade must occur before HTTP/2 preface is received");
            }
         } else {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "HTTP upgrade must occur after preface was sent");
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server-side HTTP upgrade requested for a client");
      }
   }

   protected void onStreamError(ChannelHandlerContext var1, boolean var2, Throwable var3, Http2Exception.StreamException var4) {
      int var5 = var4.streamId();
      Http2Stream var7 = this.connection().stream(var5);
      Http2Stream var6 = var7;
      if (var4 instanceof Http2Exception.HeaderListSizeException) {
         var6 = var7;
         if (((Http2Exception.HeaderListSizeException)var4).duringDecode()) {
            var6 = var7;
            if (this.connection().isServer()) {
               Http2Stream var12 = var7;
               if (var7 == null) {
                  try {
                     var12 = this.encoder.connection().remote().createStream(var5, true);
                  } catch (Http2Exception var10) {
                     this.resetUnknownStream(var1, var5, var4.error().code(), var1.newPromise());
                     return;
                  }
               }

               var6 = var12;
               if (var12 != null) {
                  var6 = var12;
                  if (!var12.isHeadersSent()) {
                     label62: {
                        try {
                           this.handleServerHeaderDecodeSizeError(var1, var12);
                        } catch (Throwable var11) {
                           this.onError(var1, var2, Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, var11, "Error DecodeSizeError"));
                           var6 = var12;
                           break label62;
                        }

                        var6 = var12;
                     }
                  }
               }
            }
         }
      }

      if (var6 == null) {
         this.resetUnknownStream(var1, var5, var4.error().code(), var1.newPromise());
      } else {
         this.resetStream(var1, var6, var4.error().code(), var1.newPromise());
      }

   }

   public void read(ChannelHandlerContext var1) throws Exception {
      var1.read();
   }

   public ChannelFuture resetStream(ChannelHandlerContext var1, int var2, long var3, ChannelPromise var5) {
      Http2Stream var6 = this.connection().stream(var2);
      return var6 == null ? this.resetUnknownStream(var1, var2, var3, var5.unvoid()) : this.resetStream(var1, var6, var3, var5);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      var1.write(var2, var3);
   }

   private abstract class BaseDecoder {
      final Http2ConnectionHandler this$0;

      private BaseDecoder(Http2ConnectionHandler var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      BaseDecoder(Http2ConnectionHandler var1, Object var2) {
         this(var1);
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         this.this$0.encoder().close();
         this.this$0.decoder().close();
         this.this$0.connection().close(var1.voidPromise());
      }

      public abstract void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception;

      public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      }

      public boolean prefaceSent() {
         return true;
      }
   }

   private static final class ClosingChannelFutureListener implements ChannelFutureListener {
      private final ChannelHandlerContext ctx;
      private final ChannelPromise promise;
      private final ScheduledFuture<?> timeoutTask;

      ClosingChannelFutureListener(ChannelHandlerContext var1, ChannelPromise var2) {
         this.ctx = var1;
         this.promise = var2;
         this.timeoutTask = null;
      }

      ClosingChannelFutureListener(ChannelHandlerContext var1, ChannelPromise var2, long var3, TimeUnit var5) {
         this.ctx = var1;
         this.promise = var2;
         this.timeoutTask = var1.executor().schedule(new Runnable(this, var1, var2) {
            final ClosingChannelFutureListener this$0;
            final ChannelHandlerContext val$ctx;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$ctx = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.val$ctx.close(this.val$promise);
            }
         }, var3, var5);
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         ScheduledFuture var2 = this.timeoutTask;
         if (var2 != null) {
            var2.cancel(false);
         }

         this.ctx.close(this.promise);
      }
   }

   private final class FrameDecoder extends BaseDecoder {
      final Http2ConnectionHandler this$0;

      private FrameDecoder(Http2ConnectionHandler var1) {
         super(var1, null);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      FrameDecoder(Http2ConnectionHandler var1, Object var2) {
         this(var1);
      }

      public void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
         try {
            this.this$0.decoder.decodeFrame(var1, var2, var3);
         } catch (Throwable var5) {
            this.this$0.onError(var1, false, var5);
            return;
         }

      }
   }

   private final class PrefaceDecoder extends BaseDecoder {
      private ByteBuf clientPrefaceString;
      private boolean prefaceSent;
      final Http2ConnectionHandler this$0;

      public PrefaceDecoder(Http2ConnectionHandler var1, ChannelHandlerContext var2) throws Exception {
         super(var1, null);
         this.this$0 = var1;
         this.clientPrefaceString = Http2ConnectionHandler.clientPrefaceString(var1.encoder.connection());
         this.sendPreface(var2);
      }

      private void cleanup() {
         ByteBuf var1 = this.clientPrefaceString;
         if (var1 != null) {
            var1.release();
            this.clientPrefaceString = null;
         }

      }

      private boolean readClientPrefaceString(ByteBuf var1) throws Http2Exception {
         ByteBuf var4 = this.clientPrefaceString;
         if (var4 == null) {
            return true;
         } else {
            int var2 = var4.readableBytes();
            var2 = Math.min(var1.readableBytes(), var2);
            if (var2 != 0) {
               int var3 = var1.readerIndex();
               var4 = this.clientPrefaceString;
               if (ByteBufUtil.equals(var1, var3, var4, var4.readerIndex(), var2)) {
                  var1.skipBytes(var2);
                  this.clientPrefaceString.skipBytes(var2);
                  if (!this.clientPrefaceString.isReadable()) {
                     this.clientPrefaceString.release();
                     this.clientPrefaceString = null;
                     return true;
                  }

                  return false;
               }
            }

            var2 = ByteBufUtil.indexOf(Http2ConnectionHandler.HTTP_1_X_BUF, var1.slice(var1.readerIndex(), Math.min(var1.readableBytes(), 1024)));
            String var5;
            if (var2 != -1) {
               var5 = var1.toString(var1.readerIndex(), var2 - var1.readerIndex(), CharsetUtil.US_ASCII);
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Unexpected HTTP/1.x request: %s", var5);
            } else {
               var5 = ByteBufUtil.hexDump(var1, var1.readerIndex(), Math.min(var1.readableBytes(), this.clientPrefaceString.readableBytes()));
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP/2 client preface string missing or corrupt. Hex dump for received bytes: %s", var5);
            }
         }
      }

      private void sendPreface(ChannelHandlerContext var1) throws Exception {
         if (!this.prefaceSent && var1.channel().isActive()) {
            this.prefaceSent = true;
            boolean var2 = true ^ this.this$0.connection().isServer();
            if (var2) {
               var1.write(Http2CodecUtil.connectionPrefaceBuf()).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
            }

            this.this$0.encoder.writeSettings(var1, this.this$0.initialSettings, var1.newPromise()).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
            if (var2) {
               this.this$0.userEventTriggered(var1, Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE);
            }
         }

      }

      private boolean verifyFirstFrameIsSettings(ByteBuf var1) throws Http2Exception {
         if (var1.readableBytes() < 5) {
            return false;
         } else {
            short var2 = var1.getUnsignedByte(var1.readerIndex() + 3);
            short var3 = var1.getUnsignedByte(var1.readerIndex() + 4);
            if (var2 == 4 && (var3 & 1) == 0) {
               return true;
            } else {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "First received frame was not SETTINGS. Hex dump for first 5 bytes: %s", ByteBufUtil.hexDump((ByteBuf)var1, var1.readerIndex(), 5));
            }
         }
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
         this.sendPreface(var1);
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         this.cleanup();
         super.channelInactive(var1);
      }

      public void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
         try {
            if (var1.channel().isActive() && this.readClientPrefaceString(var2) && this.verifyFirstFrameIsSettings(var2)) {
               Http2ConnectionHandler var5 = this.this$0;
               FrameDecoder var4 = var5.new FrameDecoder(var5);
               var5.byteDecoder = var4;
               this.this$0.byteDecoder.decode(var1, var2, var3);
            }
         } catch (Throwable var7) {
            this.this$0.onError(var1, false, var7);
            return;
         }

      }

      public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
         this.cleanup();
      }

      public boolean prefaceSent() {
         return this.prefaceSent;
      }
   }
}
