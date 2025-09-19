package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.AsciiHeadersEncoder;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.CharsetUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class StompSubframeEncoder extends MessageToMessageEncoder<StompSubframe> {
   private static ByteBuf encodeContent(StompContentSubframe var0, ChannelHandlerContext var1) {
      if (var0 instanceof LastStompContentSubframe) {
         ByteBuf var2 = var1.alloc().buffer(var0.content().readableBytes() + 1);
         var2.writeBytes(var0.content());
         var2.writeByte(0);
         return var2;
      } else {
         return var0.content().retain();
      }
   }

   private static ByteBuf encodeFrame(StompHeadersSubframe var0, ChannelHandlerContext var1) {
      ByteBuf var4 = var1.alloc().buffer();
      var4.writeCharSequence(var0.command().toString(), CharsetUtil.US_ASCII);
      var4.writeByte(10);
      AsciiHeadersEncoder var2 = new AsciiHeadersEncoder(var4, AsciiHeadersEncoder.SeparatorType.COLON, AsciiHeadersEncoder.NewlineType.LF);
      Iterator var3 = var0.headers().iterator();

      while(var3.hasNext()) {
         var2.encode((Map.Entry)var3.next());
      }

      var4.writeByte(10);
      return var4;
   }

   protected void encode(ChannelHandlerContext var1, StompSubframe var2, List<Object> var3) throws Exception {
      if (var2 instanceof StompFrame) {
         StompFrame var4 = (StompFrame)var2;
         var3.add(encodeFrame(var4, var1));
         var3.add(encodeContent(var4, var1));
      } else if (var2 instanceof StompHeadersSubframe) {
         var3.add(encodeFrame((StompHeadersSubframe)var2, var1));
      } else if (var2 instanceof StompContentSubframe) {
         var3.add(encodeContent((StompContentSubframe)var2, var1));
      }

   }
}
