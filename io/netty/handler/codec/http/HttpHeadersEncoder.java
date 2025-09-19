package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;

final class HttpHeadersEncoder {
   private static final int COLON_AND_SPACE_SHORT = 14880;

   private HttpHeadersEncoder() {
   }

   static void encoderHeader(CharSequence var0, CharSequence var1, ByteBuf var2) {
      int var4 = var0.length();
      int var3 = var1.length();
      var2.ensureWritable(var4 + var3 + 4);
      int var5 = var2.writerIndex();
      writeAscii(var2, var5, var0);
      var4 += var5;
      ByteBufUtil.setShortBE(var2, var4, 14880);
      var4 += 2;
      writeAscii(var2, var4, var1);
      var3 += var4;
      ByteBufUtil.setShortBE(var2, var3, 3338);
      var2.writerIndex(var3 + 2);
   }

   private static void writeAscii(ByteBuf var0, int var1, CharSequence var2) {
      if (var2 instanceof AsciiString) {
         ByteBufUtil.copy((AsciiString)var2, 0, var0, var1, var2.length());
      } else {
         var0.setCharSequence(var1, var2, CharsetUtil.US_ASCII);
      }

   }
}
