package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.util.internal.ObjectUtil;

public class InboundHttp2ToHttpAdapter extends Http2EventAdapter {
   private static final ImmediateSendDetector DEFAULT_SEND_DETECTOR = new ImmediateSendDetector() {
      public FullHttpMessage copyIfNeeded(FullHttpMessage var1) {
         if (var1 instanceof FullHttpRequest) {
            FullHttpRequest var2 = ((FullHttpRequest)var1).replace(Unpooled.buffer(0));
            var2.headers().remove((CharSequence)HttpHeaderNames.EXPECT);
            return var2;
         } else {
            return null;
         }
      }

      public boolean mustSendImmediately(FullHttpMessage var1) {
         boolean var3 = var1 instanceof FullHttpResponse;
         boolean var2 = false;
         if (var3) {
            if (((FullHttpResponse)var1).status().codeClass() == HttpStatusClass.INFORMATIONAL) {
               var2 = true;
            }

            return var2;
         } else {
            return var1 instanceof FullHttpRequest ? var1.headers().contains((CharSequence)HttpHeaderNames.EXPECT) : false;
         }
      }
   };
   protected final Http2Connection connection;
   private final int maxContentLength;
   private final Http2Connection.PropertyKey messageKey;
   private final boolean propagateSettings;
   private final ImmediateSendDetector sendDetector;
   protected final boolean validateHttpHeaders;

   protected InboundHttp2ToHttpAdapter(Http2Connection var1, int var2, boolean var3, boolean var4) {
      ObjectUtil.checkNotNull(var1, "connection");
      if (var2 > 0) {
         this.connection = var1;
         this.maxContentLength = var2;
         this.validateHttpHeaders = var3;
         this.propagateSettings = var4;
         this.sendDetector = DEFAULT_SEND_DETECTOR;
         this.messageKey = var1.newKey();
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("maxContentLength: ");
         var5.append(var2);
         var5.append(" (expected: > 0)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private void processHeadersEnd(ChannelHandlerContext var1, Http2Stream var2, FullHttpMessage var3, boolean var4) {
      if (var4) {
         if (this.getMessage(var2) != var3) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.fireChannelRead(var1, var3, var4, var2);
      } else {
         this.putMessage(var2, var3);
      }

   }

   protected void fireChannelRead(ChannelHandlerContext var1, FullHttpMessage var2, boolean var3, Http2Stream var4) {
      this.removeMessage(var4, var3);
      HttpUtil.setContentLength(var2, (long)var2.content().readableBytes());
      var1.fireChannelRead(var2);
   }

   protected final FullHttpMessage getMessage(Http2Stream var1) {
      return (FullHttpMessage)var1.getProperty(this.messageKey);
   }

   protected FullHttpMessage newMessage(Http2Stream var1, Http2Headers var2, boolean var3, ByteBufAllocator var4) throws Http2Exception {
      Object var5;
      if (this.connection.isServer()) {
         var5 = HttpConversionUtil.toFullHttpRequest(var1.id(), var2, var4, var3);
      } else {
         var5 = HttpConversionUtil.toFullHttpResponse(var1.id(), var2, var4, var3);
      }

      return (FullHttpMessage)var5;
   }

   public int onDataRead(ChannelHandlerContext var1, int var2, ByteBuf var3, int var4, boolean var5) throws Http2Exception {
      Http2Stream var7 = this.connection.stream(var2);
      FullHttpMessage var8 = this.getMessage(var7);
      if (var8 != null) {
         ByteBuf var9 = var8.content();
         int var6 = var3.readableBytes();
         if (var9.readableBytes() <= this.maxContentLength - var6) {
            var9.writeBytes(var3, var3.readerIndex(), var6);
            if (var5) {
               this.fireChannelRead(var1, var8, false, var7);
            }

            return var6 + var4;
         } else {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Content length exceeded max of %d for stream id %d", this.maxContentLength, var2);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Data Frame received for unknown stream id %d", var2);
      }
   }

   public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) throws Http2Exception {
      Http2Stream var9 = this.connection.stream(var2);
      FullHttpMessage var10 = this.processHeadersBegin(var1, var9, var3, var8, true, true);
      if (var10 != null) {
         if (var4 != 0) {
            var10.headers().setInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_DEPENDENCY_ID.text(), var4);
         }

         var10.headers().setShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), var5);
         this.processHeadersEnd(var1, var9, var10, var8);
      }

   }

   public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) throws Http2Exception {
      Http2Stream var6 = this.connection.stream(var2);
      FullHttpMessage var7 = this.processHeadersBegin(var1, var6, var3, var5, true, true);
      if (var7 != null) {
         this.processHeadersEnd(var1, var6, var7, var5);
      }

   }

   public void onPushPromiseRead(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5) throws Http2Exception {
      Http2Stream var6 = this.connection.stream(var3);
      if (var4.status() == null) {
         var4.status(HttpResponseStatus.OK.codeAsText());
      }

      FullHttpMessage var7 = this.processHeadersBegin(var1, var6, var4, false, false, false);
      if (var7 != null) {
         var7.headers().setInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_PROMISE_ID.text(), var2);
         var7.headers().setShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), (short)16);
         this.processHeadersEnd(var1, var6, var7, false);
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Push Promise Frame received for pre-existing stream id %d", var3);
      }
   }

   public void onRstStreamRead(ChannelHandlerContext var1, int var2, long var3) throws Http2Exception {
      Http2Stream var5 = this.connection.stream(var2);
      FullHttpMessage var6 = this.getMessage(var5);
      if (var6 != null) {
         this.onRstStreamRead(var5, var6);
      }

      var1.fireExceptionCaught(Http2Exception.streamError(var2, Http2Error.valueOf(var3), "HTTP/2 to HTTP layer caught stream reset"));
   }

   protected void onRstStreamRead(Http2Stream var1, FullHttpMessage var2) {
      this.removeMessage(var1, true);
   }

   public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) throws Http2Exception {
      if (this.propagateSettings) {
         var1.fireChannelRead(var2);
      }

   }

   public void onStreamRemoved(Http2Stream var1) {
      this.removeMessage(var1, true);
   }

   protected FullHttpMessage processHeadersBegin(ChannelHandlerContext var1, Http2Stream var2, Http2Headers var3, boolean var4, boolean var5, boolean var6) throws Http2Exception {
      FullHttpMessage var9 = this.getMessage(var2);
      FullHttpMessage var8 = null;
      boolean var7 = false;
      FullHttpMessage var10;
      if (var9 == null) {
         var10 = this.newMessage(var2, var3, this.validateHttpHeaders, var1.alloc());
         var5 = true;
      } else if (var5) {
         HttpConversionUtil.addHttp2ToHttpHeaders(var2.id(), var3, var9, var6);
         var10 = var9;
         var5 = var7;
      } else {
         var10 = null;
         var5 = var7;
      }

      if (this.sendDetector.mustSendImmediately(var10)) {
         if (!var4) {
            var8 = this.sendDetector.copyIfNeeded(var10);
         }

         this.fireChannelRead(var1, var10, var5, var2);
         return var8;
      } else {
         return var10;
      }
   }

   protected final void putMessage(Http2Stream var1, FullHttpMessage var2) {
      FullHttpMessage var3 = (FullHttpMessage)var1.setProperty(this.messageKey, var2);
      if (var3 != var2 && var3 != null) {
         var3.release();
      }

   }

   protected final void removeMessage(Http2Stream var1, boolean var2) {
      FullHttpMessage var3 = (FullHttpMessage)var1.removeProperty(this.messageKey);
      if (var2 && var3 != null) {
         var3.release();
      }

   }

   private interface ImmediateSendDetector {
      FullHttpMessage copyIfNeeded(FullHttpMessage var1);

      boolean mustSendImmediately(FullHttpMessage var1);
   }
}
