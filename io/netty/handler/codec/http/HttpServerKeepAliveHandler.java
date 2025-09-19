package io.netty.handler.codec.http;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

public class HttpServerKeepAliveHandler extends ChannelDuplexHandler {
   private static final String MULTIPART_PREFIX = "multipart";
   private int pendingResponses;
   private boolean persistentConnection = true;

   private static boolean isInformational(HttpResponse var0) {
      boolean var1;
      if (var0.status().codeClass() == HttpStatusClass.INFORMATIONAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isMultipart(HttpResponse var0) {
      String var2 = var0.headers().get((CharSequence)HttpHeaderNames.CONTENT_TYPE);
      boolean var1;
      if (var2 != null && var2.regionMatches(true, 0, "multipart", 0, 9)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isSelfDefinedMessageLength(HttpResponse var0) {
      boolean var1;
      if (!HttpUtil.isContentLengthSet(var0) && !HttpUtil.isTransferEncodingChunked(var0) && !isMultipart(var0) && !isInformational(var0) && var0.status().code() != HttpResponseStatus.NO_CONTENT.code()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean shouldKeepAlive() {
      boolean var1;
      if (this.pendingResponses == 0 && !this.persistentConnection) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void trackResponse(HttpResponse var1) {
      if (!isInformational(var1)) {
         --this.pendingResponses;
      }

   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpRequest) {
         HttpRequest var3 = (HttpRequest)var2;
         if (this.persistentConnection) {
            ++this.pendingResponses;
            this.persistentConnection = HttpUtil.isKeepAlive(var3);
         }
      }

      super.channelRead(var1, var2);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (var2 instanceof HttpResponse) {
         HttpResponse var4 = (HttpResponse)var2;
         this.trackResponse(var4);
         if (!HttpUtil.isKeepAlive(var4) || !isSelfDefinedMessageLength(var4)) {
            this.pendingResponses = 0;
            this.persistentConnection = false;
         }

         if (!this.shouldKeepAlive()) {
            HttpUtil.setKeepAlive(var4, false);
         }
      }

      ChannelPromise var5 = var3;
      if (var2 instanceof LastHttpContent) {
         var5 = var3;
         if (!this.shouldKeepAlive()) {
            var5 = var3.unvoid().addListener(ChannelFutureListener.CLOSE);
         }
      }

      super.write(var1, var2, var5);
   }
}
