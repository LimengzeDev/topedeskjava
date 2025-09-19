package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.CharsetUtil;

public class HttpRequestEncoder extends HttpObjectEncoder<HttpRequest> {
   private static final char QUESTION_MARK = '?';
   private static final char SLASH = '/';
   private static final int SLASH_AND_SPACE_SHORT = 12064;
   private static final int SPACE_SLASH_AND_SPACE_MEDIUM = 2109216;

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (super.acceptOutboundMessage(var1) && !(var1 instanceof HttpResponse)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void encodeInitialLine(ByteBuf var1, HttpRequest var2) throws Exception {
      ByteBufUtil.copy(var2.method().asciiName(), var1);
      String var8 = var2.uri();
      if (var8.isEmpty()) {
         ByteBufUtil.writeMediumBE(var1, 2109216);
      } else {
         int var5 = var8.indexOf("://");
         boolean var4 = false;
         Object var7 = var8;
         boolean var3 = var4;
         if (var5 != -1) {
            var7 = var8;
            var3 = var4;
            if (var8.charAt(0) != '/') {
               int var6 = var5 + 3;
               var5 = var8.indexOf(63, var6);
               if (var5 == -1) {
                  var7 = var8;
                  var3 = var4;
                  if (var8.lastIndexOf(47) < var6) {
                     var3 = true;
                     var7 = var8;
                  }
               } else {
                  var7 = var8;
                  var3 = var4;
                  if (var8.lastIndexOf(47, var5) < var6) {
                     var7 = (new StringBuilder(var8)).insert(var5, '/');
                     var3 = var4;
                  }
               }
            }
         }

         var1.writeByte(32).writeCharSequence((CharSequence)var7, CharsetUtil.UTF_8);
         if (var3) {
            ByteBufUtil.writeShortBE(var1, 12064);
         } else {
            var1.writeByte(32);
         }
      }

      var2.protocolVersion().encode(var1);
      ByteBufUtil.writeShortBE(var1, 3338);
   }
}
