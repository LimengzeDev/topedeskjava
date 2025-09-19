package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToMessageCodec;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.DefaultLastHttpContent;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.ssl.SslHandler;
import java.util.List;

@ChannelHandler.Sharable
public class Http2StreamFrameToHttpObjectCodec extends MessageToMessageCodec<Http2StreamFrame, HttpObject> {
   private final boolean isServer;
   private HttpScheme scheme;
   private final boolean validateHeaders;

   public Http2StreamFrameToHttpObjectCodec(boolean var1) {
      this(var1, true);
   }

   public Http2StreamFrameToHttpObjectCodec(boolean var1, boolean var2) {
      this.isServer = var1;
      this.validateHeaders = var2;
      this.scheme = HttpScheme.HTTP;
   }

   private void encodeLastContent(LastHttpContent var1, List<Object> var2) {
      boolean var3;
      if (!(var1 instanceof FullHttpMessage) && var1.trailingHeaders().isEmpty()) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var1.content().isReadable() || var3) {
         var2.add(new DefaultHttp2DataFrame(var1.content().retain(), var1.trailingHeaders().isEmpty()));
      }

      if (!var1.trailingHeaders().isEmpty()) {
         var2.add(new DefaultHttp2HeadersFrame(HttpConversionUtil.toHttp2Headers(var1.trailingHeaders(), this.validateHeaders), true));
      }

   }

   private FullHttpMessage newFullMessage(int var1, Http2Headers var2, ByteBufAllocator var3) throws Http2Exception {
      Object var4;
      if (this.isServer) {
         var4 = HttpConversionUtil.toFullHttpRequest(var1, var2, var3, this.validateHeaders);
      } else {
         var4 = HttpConversionUtil.toFullHttpResponse(var1, var2, var3, this.validateHeaders);
      }

      return (FullHttpMessage)var4;
   }

   private HttpMessage newMessage(int var1, Http2Headers var2) throws Http2Exception {
      Object var3;
      if (this.isServer) {
         var3 = HttpConversionUtil.toHttpRequest(var1, var2, this.validateHeaders);
      } else {
         var3 = HttpConversionUtil.toHttpResponse(var1, var2, this.validateHeaders);
      }

      return (HttpMessage)var3;
   }

   private Http2Headers toHttp2Headers(HttpMessage var1) {
      if (var1 instanceof HttpRequest) {
         var1.headers().set((CharSequence)HttpConversionUtil.ExtensionHeaderNames.SCHEME.text(), (Object)this.scheme.name());
      }

      return HttpConversionUtil.toHttp2Headers(var1, this.validateHeaders);
   }

   public boolean acceptInboundMessage(Object var1) throws Exception {
      boolean var2;
      if (!(var1 instanceof Http2HeadersFrame) && !(var1 instanceof Http2DataFrame)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected void decode(ChannelHandlerContext var1, Http2StreamFrame var2, List<Object> var3) throws Exception {
      if (var2 instanceof Http2HeadersFrame) {
         Http2HeadersFrame var5 = (Http2HeadersFrame)var2;
         Http2Headers var10 = var5.headers();
         Http2FrameStream var6 = var5.stream();
         int var4;
         if (var6 == null) {
            var4 = 0;
         } else {
            var4 = var6.id();
         }

         CharSequence var11 = var10.status();
         if (var11 != null && HttpResponseStatus.CONTINUE.codeAsText().contentEquals(var11)) {
            var3.add(this.newFullMessage(var4, var10, var1.alloc()));
            return;
         }

         if (var5.isEndStream()) {
            if (var10.method() == null && var11 == null) {
               DefaultLastHttpContent var7 = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
               HttpConversionUtil.addHttp2ToHttpHeaders(var4, var10, var7.trailingHeaders(), HttpVersion.HTTP_1_1, true, true);
               var3.add(var7);
            } else {
               var3.add(this.newFullMessage(var4, var10, var1.alloc()));
            }
         } else {
            HttpMessage var8 = this.newMessage(var4, var10);
            if (!HttpUtil.isContentLengthSet(var8)) {
               var8.headers().add((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)HttpHeaderValues.CHUNKED);
            }

            var3.add(var8);
         }
      } else if (var2 instanceof Http2DataFrame) {
         Http2DataFrame var9 = (Http2DataFrame)var2;
         if (var9.isEndStream()) {
            var3.add(new DefaultLastHttpContent(var9.content().retain(), this.validateHeaders));
         } else {
            var3.add(new DefaultHttpContent(var9.content().retain()));
         }
      }

   }

   protected void encode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      if (var2 instanceof HttpResponse) {
         HttpResponse var6 = (HttpResponse)var2;
         if (var6.status().equals(HttpResponseStatus.CONTINUE)) {
            if (var6 instanceof FullHttpResponse) {
               var3.add(new DefaultHttp2HeadersFrame(this.toHttp2Headers(var6), false));
               return;
            }

            StringBuilder var8 = new StringBuilder();
            var8.append(HttpResponseStatus.CONTINUE.toString());
            var8.append(" must be a FullHttpResponse");
            throw new EncoderException(var8.toString());
         }
      }

      if (var2 instanceof HttpMessage) {
         boolean var4;
         Http2Headers var7;
         label32: {
            var7 = this.toHttp2Headers((HttpMessage)var2);
            if (var2 instanceof FullHttpMessage) {
               FullHttpMessage var5 = (FullHttpMessage)var2;
               if (!var5.content().isReadable() && var5.trailingHeaders().isEmpty()) {
                  var4 = true;
                  break label32;
               }
            }

            var4 = false;
         }

         var3.add(new DefaultHttp2HeadersFrame(var7, var4));
      }

      if (var2 instanceof LastHttpContent) {
         this.encodeLastContent((LastHttpContent)var2, var3);
      } else if (var2 instanceof HttpContent) {
         var3.add(new DefaultHttp2DataFrame(((HttpContent)var2).content().retain(), false));
      }

   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      super.handlerAdded(var1);
      HttpScheme var2;
      if (this.isSsl(var1)) {
         var2 = HttpScheme.HTTPS;
      } else {
         var2 = HttpScheme.HTTP;
      }

      this.scheme = var2;
   }

   protected boolean isSsl(ChannelHandlerContext var1) {
      Channel var3 = var1.channel();
      Channel var4 = var3;
      if (var3 instanceof Http2StreamChannel) {
         var4 = var3.parent();
      }

      boolean var2;
      if (var4.pipeline().get(SslHandler.class) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
