package io.netty.handler.codec.http.websocketx;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpContentCompressor;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpRequestDecoder;
import io.netty.handler.codec.http.HttpResponseEncoder;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public abstract class WebSocketServerHandshaker {
   private static final ClosedChannelException CLOSED_CHANNEL_EXCEPTION;
   public static final String SUB_PROTOCOL_WILDCARD = "*";
   protected static final InternalLogger logger;
   private final int maxFramePayloadLength;
   private String selectedSubprotocol;
   private final String[] subprotocols;
   private final String uri;
   private final WebSocketVersion version;

   static {
      Class var0 = WebSocketServerHandshaker.class;
      logger = InternalLoggerFactory.getInstance(var0);
      CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "handshake(...)");
   }

   protected WebSocketServerHandshaker(WebSocketVersion var1, String var2, String var3, int var4) {
      this.version = var1;
      this.uri = var2;
      if (var3 != null) {
         String[] var6 = var3.split(",");

         for(int var5 = 0; var5 < var6.length; ++var5) {
            var6[var5] = var6[var5].trim();
         }

         this.subprotocols = var6;
      } else {
         this.subprotocols = EmptyArrays.EMPTY_STRINGS;
      }

      this.maxFramePayloadLength = var4;
   }

   public ChannelFuture close(Channel var1, CloseWebSocketFrame var2) {
      Objects.requireNonNull(var1, "channel");
      return this.close(var1, var2, var1.newPromise());
   }

   public ChannelFuture close(Channel var1, CloseWebSocketFrame var2, ChannelPromise var3) {
      Objects.requireNonNull(var1, "channel");
      return var1.writeAndFlush(var2, var3).addListener(ChannelFutureListener.CLOSE);
   }

   public ChannelFuture handshake(Channel var1, FullHttpRequest var2) {
      return this.handshake(var1, (FullHttpRequest)var2, (HttpHeaders)null, var1.newPromise());
   }

   public final ChannelFuture handshake(Channel var1, FullHttpRequest var2, HttpHeaders var3, ChannelPromise var4) {
      InternalLogger var5 = logger;
      if (var5.isDebugEnabled()) {
         var5.debug("{} WebSocket version {} server handshake", var1, this.version());
      }

      FullHttpResponse var9 = this.newHandshakeResponse(var2, var3);
      ChannelPipeline var6 = var1.pipeline();
      if (var6.get(HttpObjectAggregator.class) != null) {
         var6.remove(HttpObjectAggregator.class);
      }

      if (var6.get(HttpContentCompressor.class) != null) {
         var6.remove(HttpContentCompressor.class);
      }

      ChannelHandlerContext var7 = var6.context(HttpRequestDecoder.class);
      String var8;
      if (var7 == null) {
         var7 = var6.context(HttpServerCodec.class);
         if (var7 == null) {
            var4.setFailure(new IllegalStateException("No HttpDecoder and no HttpServerCodec in the pipeline"));
            return var4;
         }

         var6.addBefore(var7.name(), "wsdecoder", this.newWebsocketDecoder());
         var6.addBefore(var7.name(), "wsencoder", this.newWebSocketEncoder());
         var8 = var7.name();
      } else {
         var6.replace((String)var7.name(), "wsdecoder", this.newWebsocketDecoder());
         var8 = var6.context(HttpResponseEncoder.class).name();
         var6.addBefore(var8, "wsencoder", this.newWebSocketEncoder());
      }

      var1.writeAndFlush(var9).addListener(new ChannelFutureListener(this, var8, var4) {
         final WebSocketServerHandshaker this$0;
         final String val$encoderName;
         final ChannelPromise val$promise;

         {
            this.this$0 = var1;
            this.val$encoderName = var2;
            this.val$promise = var3;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            if (var1.isSuccess()) {
               var1.channel().pipeline().remove(this.val$encoderName);
               this.val$promise.setSuccess();
            } else {
               this.val$promise.setFailure(var1.cause());
            }

         }
      });
      return var4;
   }

   public ChannelFuture handshake(Channel var1, HttpRequest var2) {
      return this.handshake(var1, (HttpRequest)var2, (HttpHeaders)null, var1.newPromise());
   }

   public final ChannelFuture handshake(Channel var1, HttpRequest var2, HttpHeaders var3, ChannelPromise var4) {
      if (var2 instanceof FullHttpRequest) {
         return this.handshake(var1, (FullHttpRequest)var2, var3, var4);
      } else {
         InternalLogger var5 = logger;
         if (var5.isDebugEnabled()) {
            var5.debug("{} WebSocket version {} server handshake", var1, this.version());
         }

         ChannelPipeline var7 = var1.pipeline();
         ChannelHandlerContext var6 = var7.context(HttpRequestDecoder.class);
         ChannelHandlerContext var10 = var6;
         if (var6 == null) {
            var6 = var7.context(HttpServerCodec.class);
            var10 = var6;
            if (var6 == null) {
               var4.setFailure(new IllegalStateException("No HttpDecoder and no HttpServerCodec in the pipeline"));
               return var4;
            }
         }

         var7.addAfter(var10.name(), "httpAggregator", new HttpObjectAggregator(8192));
         var7.addAfter("httpAggregator", "handshaker", new SimpleChannelInboundHandler<FullHttpRequest>(this, var1, var3, var4) {
            final WebSocketServerHandshaker this$0;
            final Channel val$channel;
            final ChannelPromise val$promise;
            final HttpHeaders val$responseHeaders;

            {
               this.this$0 = var1;
               this.val$channel = var2;
               this.val$responseHeaders = var3;
               this.val$promise = var4;
            }

            public void channelInactive(ChannelHandlerContext var1) throws Exception {
               this.val$promise.tryFailure(WebSocketServerHandshaker.CLOSED_CHANNEL_EXCEPTION);
               var1.fireChannelInactive();
            }

            protected void channelRead0(ChannelHandlerContext var1, FullHttpRequest var2) throws Exception {
               var1.pipeline().remove((ChannelHandler)this);
               this.this$0.handshake(this.val$channel, var2, this.val$responseHeaders, this.val$promise);
            }

            public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
               var1.pipeline().remove((ChannelHandler)this);
               this.val$promise.tryFailure(var2);
               var1.fireExceptionCaught(var2);
            }
         });

         try {
            var10.fireChannelRead(ReferenceCountUtil.retain(var2));
         } catch (Throwable var9) {
            var4.setFailure(var9);
            return var4;
         }

         return var4;
      }
   }

   public int maxFramePayloadLength() {
      return this.maxFramePayloadLength;
   }

   protected abstract FullHttpResponse newHandshakeResponse(FullHttpRequest var1, HttpHeaders var2);

   protected abstract WebSocketFrameEncoder newWebSocketEncoder();

   protected abstract WebSocketFrameDecoder newWebsocketDecoder();

   protected String selectSubprotocol(String var1) {
      if (var1 != null && this.subprotocols.length != 0) {
         String[] var8 = var1.split(",");
         int var4 = var8.length;

         for(int var2 = 0; var2 < var4; ++var2) {
            String var6 = var8[var2].trim();
            String[] var7 = this.subprotocols;
            int var5 = var7.length;

            for(int var3 = 0; var3 < var5; ++var3) {
               var1 = var7[var3];
               if ("*".equals(var1) || var6.equals(var1)) {
                  this.selectedSubprotocol = var6;
                  return var6;
               }
            }
         }
      }

      return null;
   }

   public String selectedSubprotocol() {
      return this.selectedSubprotocol;
   }

   public Set<String> subprotocols() {
      LinkedHashSet var1 = new LinkedHashSet();
      Collections.addAll(var1, this.subprotocols);
      return var1;
   }

   public String uri() {
      return this.uri;
   }

   public WebSocketVersion version() {
      return this.version;
   }
}
