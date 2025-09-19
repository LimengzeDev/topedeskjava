package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;

public class HttpResponseEncoder extends HttpObjectEncoder<HttpResponse> {
   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (super.acceptOutboundMessage(var1) && !(var1 instanceof HttpRequest)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void encodeInitialLine(ByteBuf var1, HttpResponse var2) throws Exception {
      var2.protocolVersion().encode(var1);
      var1.writeByte(32);
      var2.status().encode(var1);
      ByteBufUtil.writeShortBE(var1, 3338);
   }

   protected boolean isContentAlwaysEmpty(HttpResponse var1) {
      HttpResponseStatus var4 = var1.status();
      HttpStatusClass var6 = var4.codeClass();
      HttpStatusClass var5 = HttpStatusClass.INFORMATIONAL;
      boolean var3 = true;
      if (var6 == var5) {
         return var4.code() == HttpResponseStatus.SWITCHING_PROTOCOLS.code() ? var1.headers().contains((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_VERSION) : true;
      } else {
         boolean var2 = var3;
         if (var4.code() != HttpResponseStatus.NO_CONTENT.code()) {
            if (var4.code() == HttpResponseStatus.NOT_MODIFIED.code()) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         return var2;
      }
   }

   protected void sanitizeHeadersBeforeEncode(HttpResponse var1, boolean var2) {
      if (var2) {
         HttpResponseStatus var3 = var1.status();
         if (var3.codeClass() == HttpStatusClass.INFORMATIONAL || var3.code() == HttpResponseStatus.NO_CONTENT.code()) {
            var1.headers().remove((CharSequence)HttpHeaderNames.CONTENT_LENGTH);
            var1.headers().remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
         }
      }

   }
}
