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
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpContentDecompressor;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequestEncoder;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseDecoder;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.util.NetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ThrowableUtil;
import java.net.URI;
import java.nio.channels.ClosedChannelException;
import java.util.Locale;
import java.util.Objects;

public abstract class WebSocketClientHandshaker {
   private static final ClosedChannelException CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), WebSocketClientHandshaker.class, "processHandshake(...)");
   private static final String HTTPS_SCHEME_PREFIX;
   private static final String HTTP_SCHEME_PREFIX;
   private volatile String actualSubprotocol;
   protected final HttpHeaders customHeaders;
   private final String expectedSubprotocol;
   private volatile boolean handshakeComplete;
   private final int maxFramePayloadLength;
   private final URI uri;
   private final WebSocketVersion version;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(HttpScheme.HTTP);
      var0.append("://");
      HTTP_SCHEME_PREFIX = var0.toString();
      var0 = new StringBuilder();
      var0.append(HttpScheme.HTTPS);
      var0.append("://");
      HTTPS_SCHEME_PREFIX = var0.toString();
   }

   protected WebSocketClientHandshaker(URI var1, WebSocketVersion var2, String var3, HttpHeaders var4, int var5) {
      this.uri = var1;
      this.version = var2;
      this.expectedSubprotocol = var3;
      this.customHeaders = var4;
      this.maxFramePayloadLength = var5;
   }

   static String rawPath(URI var0) {
      String var1 = var0.getRawPath();
      String var2 = var0.getRawQuery();
      String var3 = var1;
      if (var2 != null) {
         var3 = var1;
         if (!var2.isEmpty()) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var1);
            var4.append('?');
            var4.append(var2);
            var3 = var4.toString();
         }
      }

      if (var3 != null) {
         var1 = var3;
         if (!var3.isEmpty()) {
            return var1;
         }
      }

      var1 = "/";
      return var1;
   }

   private void setActualSubprotocol(String var1) {
      this.actualSubprotocol = var1;
   }

   private void setHandshakeComplete() {
      this.handshakeComplete = true;
   }

   static CharSequence websocketHostValue(URI var0) {
      int var1 = var0.getPort();
      if (var1 == -1) {
         return var0.getHost();
      } else {
         String var2 = var0.getHost();
         String var3;
         if (var1 == HttpScheme.HTTP.port()) {
            var3 = var2;
            if (!HttpScheme.HTTP.name().contentEquals(var0.getScheme())) {
               if (WebSocketScheme.WS.name().contentEquals(var0.getScheme())) {
                  var3 = var2;
               } else {
                  var3 = NetUtil.toSocketAddressString(var2, var1);
               }
            }

            return var3;
         } else if (var1 == HttpScheme.HTTPS.port()) {
            var3 = var2;
            if (!HttpScheme.HTTPS.name().contentEquals(var0.getScheme())) {
               if (WebSocketScheme.WSS.name().contentEquals(var0.getScheme())) {
                  var3 = var2;
               } else {
                  var3 = NetUtil.toSocketAddressString(var2, var1);
               }
            }

            return var3;
         } else {
            return NetUtil.toSocketAddressString(var2, var1);
         }
      }
   }

   static CharSequence websocketOriginValue(URI var0) {
      String var3 = var0.getScheme();
      int var2 = var0.getPort();
      int var1;
      if (WebSocketScheme.WSS.name().contentEquals(var3) || HttpScheme.HTTPS.name().contentEquals(var3) || var3 == null && var2 == WebSocketScheme.WSS.port()) {
         var3 = HTTPS_SCHEME_PREFIX;
         var1 = WebSocketScheme.WSS.port();
      } else {
         var3 = HTTP_SCHEME_PREFIX;
         var1 = WebSocketScheme.WS.port();
      }

      String var5 = var0.getHost().toLowerCase(Locale.US);
      StringBuilder var4;
      if (var2 != var1 && var2 != -1) {
         var4 = new StringBuilder();
         var4.append(var3);
         var4.append(NetUtil.toSocketAddressString(var5, var2));
         return var4.toString();
      } else {
         var4 = new StringBuilder();
         var4.append(var3);
         var4.append(var5);
         return var4.toString();
      }
   }

   public String actualSubprotocol() {
      return this.actualSubprotocol;
   }

   public ChannelFuture close(Channel var1, CloseWebSocketFrame var2) {
      Objects.requireNonNull(var1, "channel");
      return this.close(var1, var2, var1.newPromise());
   }

   public ChannelFuture close(Channel var1, CloseWebSocketFrame var2, ChannelPromise var3) {
      Objects.requireNonNull(var1, "channel");
      return var1.writeAndFlush(var2, var3);
   }

   public String expectedSubprotocol() {
      return this.expectedSubprotocol;
   }

   public final void finishHandshake(Channel var1, FullHttpResponse var2) {
      this.verify(var2);
      String var7 = var2.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL);
      if (var7 != null) {
         var7 = var7.trim();
      } else {
         var7 = null;
      }

      String var5 = this.expectedSubprotocol;
      if (var5 == null) {
         var5 = "";
      }

      boolean var8;
      label73: {
         label81: {
            if (var5.isEmpty() && var7 == null) {
               this.setActualSubprotocol(this.expectedSubprotocol);
            } else {
               if (var5.isEmpty() || var7 == null || var7.isEmpty()) {
                  break label81;
               }

               String[] var10 = var5.split(",");
               int var4 = var10.length;
               int var3 = 0;

               while(true) {
                  if (var3 >= var4) {
                     break label81;
                  }

                  if (var10[var3].trim().equals(var7)) {
                     this.setActualSubprotocol(var7);
                     break;
                  }

                  ++var3;
               }
            }

            var8 = true;
            break label73;
         }

         var8 = false;
      }

      if (var8) {
         this.setHandshakeComplete();
         ChannelPipeline var9 = var1.pipeline();
         HttpContentDecompressor var11 = (HttpContentDecompressor)var9.get(HttpContentDecompressor.class);
         if (var11 != null) {
            var9.remove((ChannelHandler)var11);
         }

         HttpObjectAggregator var12 = (HttpObjectAggregator)var9.get(HttpObjectAggregator.class);
         if (var12 != null) {
            var9.remove((ChannelHandler)var12);
         }

         ChannelHandlerContext var13 = var9.context(HttpResponseDecoder.class);
         if (var13 == null) {
            ChannelHandlerContext var6 = var9.context(HttpClientCodec.class);
            if (var6 == null) {
               throw new IllegalStateException("ChannelPipeline does not contain a HttpRequestEncoder or HttpClientCodec");
            }

            HttpClientCodec var14 = (HttpClientCodec)var6.handler();
            var14.removeOutboundHandler();
            var9.addAfter(var6.name(), "ws-decoder", this.newWebsocketDecoder());
            var1.eventLoop().execute(new Runnable(this, var9, var14) {
               final WebSocketClientHandshaker this$0;
               final HttpClientCodec val$codec;
               final ChannelPipeline val$p;

               {
                  this.this$0 = var1;
                  this.val$p = var2;
                  this.val$codec = var3;
               }

               public void run() {
                  this.val$p.remove((ChannelHandler)this.val$codec);
               }
            });
         } else {
            if (var9.get(HttpRequestEncoder.class) != null) {
               var9.remove(HttpRequestEncoder.class);
            }

            var9.addAfter(var13.name(), "ws-decoder", this.newWebsocketDecoder());
            var1.eventLoop().execute(new Runnable(this, var9, var13) {
               final WebSocketClientHandshaker this$0;
               final ChannelHandlerContext val$context;
               final ChannelPipeline val$p;

               {
                  this.this$0 = var1;
                  this.val$p = var2;
                  this.val$context = var3;
               }

               public void run() {
                  this.val$p.remove(this.val$context.handler());
               }
            });
         }

      } else {
         throw new WebSocketHandshakeException(String.format("Invalid subprotocol. Actual: %s. Expected one of: %s", var7, this.expectedSubprotocol));
      }
   }

   public ChannelFuture handshake(Channel var1) {
      Objects.requireNonNull(var1, "channel");
      return this.handshake(var1, var1.newPromise());
   }

   public final ChannelFuture handshake(Channel var1, ChannelPromise var2) {
      FullHttpRequest var3 = this.newHandshakeRequest();
      if ((HttpResponseDecoder)var1.pipeline().get(HttpResponseDecoder.class) == null && (HttpClientCodec)var1.pipeline().get(HttpClientCodec.class) == null) {
         var2.setFailure(new IllegalStateException("ChannelPipeline does not contain a HttpResponseDecoder or HttpClientCodec"));
         return var2;
      } else {
         var1.writeAndFlush(var3).addListener(new ChannelFutureListener(this, var2) {
            final WebSocketClientHandshaker this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void operationComplete(ChannelFuture var1) {
               if (var1.isSuccess()) {
                  ChannelPipeline var3 = var1.channel().pipeline();
                  ChannelHandlerContext var2 = var3.context(HttpRequestEncoder.class);
                  ChannelHandlerContext var4 = var2;
                  if (var2 == null) {
                     var4 = var3.context(HttpClientCodec.class);
                  }

                  if (var4 == null) {
                     this.val$promise.setFailure(new IllegalStateException("ChannelPipeline does not contain a HttpRequestEncoder or HttpClientCodec"));
                     return;
                  }

                  var3.addAfter(var4.name(), "ws-encoder", this.this$0.newWebSocketEncoder());
                  this.val$promise.setSuccess();
               } else {
                  this.val$promise.setFailure(var1.cause());
               }

            }
         });
         return var2;
      }
   }

   public boolean isHandshakeComplete() {
      return this.handshakeComplete;
   }

   public int maxFramePayloadLength() {
      return this.maxFramePayloadLength;
   }

   protected abstract FullHttpRequest newHandshakeRequest();

   protected abstract WebSocketFrameEncoder newWebSocketEncoder();

   protected abstract WebSocketFrameDecoder newWebsocketDecoder();

   public final ChannelFuture processHandshake(Channel var1, HttpResponse var2) {
      return this.processHandshake(var1, var2, var1.newPromise());
   }

   public final ChannelFuture processHandshake(Channel var1, HttpResponse var2, ChannelPromise var3) {
      if (var2 instanceof FullHttpResponse) {
         try {
            this.finishHandshake(var1, (FullHttpResponse)var2);
            var3.setSuccess();
         } catch (Throwable var12) {
            var3.setFailure(var12);
            return var3;
         }
      } else {
         ChannelPipeline var6 = var1.pipeline();
         ChannelHandlerContext var5 = var6.context(HttpResponseDecoder.class);
         ChannelHandlerContext var4 = var5;
         if (var5 == null) {
            var5 = var6.context(HttpClientCodec.class);
            var4 = var5;
            if (var5 == null) {
               return var3.setFailure(new IllegalStateException("ChannelPipeline does not contain a HttpResponseDecoder or HttpClientCodec"));
            }
         }

         var6.addAfter(var4.name(), "httpAggregator", new HttpObjectAggregator(8192));
         var6.addAfter("httpAggregator", "handshaker", new SimpleChannelInboundHandler<FullHttpResponse>(this, var1, var3) {
            final WebSocketClientHandshaker this$0;
            final Channel val$channel;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$channel = var2;
               this.val$promise = var3;
            }

            public void channelInactive(ChannelHandlerContext var1) throws Exception {
               this.val$promise.tryFailure(WebSocketClientHandshaker.CLOSED_CHANNEL_EXCEPTION);
               var1.fireChannelInactive();
            }

            protected void channelRead0(ChannelHandlerContext var1, FullHttpResponse var2) throws Exception {
               var1.pipeline().remove((ChannelHandler)this);

               try {
                  this.this$0.finishHandshake(this.val$channel, var2);
                  this.val$promise.setSuccess();
               } catch (Throwable var4) {
                  this.val$promise.setFailure(var4);
                  return;
               }

            }

            public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
               var1.pipeline().remove((ChannelHandler)this);
               this.val$promise.setFailure(var2);
            }
         });

         try {
            var4.fireChannelRead(ReferenceCountUtil.retain(var2));
         } catch (Throwable var11) {
            var3.setFailure(var11);
            return var3;
         }
      }

      return var3;
   }

   public URI uri() {
      return this.uri;
   }

   protected abstract void verify(FullHttpResponse var1);

   public WebSocketVersion version() {
      return this.version;
   }
}
