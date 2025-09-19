package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

public class FixedLengthFrameDecoder extends ByteToMessageDecoder {
   private final int frameLength;

   public FixedLengthFrameDecoder(int var1) {
      if (var1 > 0) {
         this.frameLength = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("frameLength must be a positive integer: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      int var4 = var2.readableBytes();
      int var3 = this.frameLength;
      return var4 < var3 ? null : var2.readRetainedSlice(var3);
   }

   protected final void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Object var4 = this.decode(var1, var2);
      if (var4 != null) {
         var3.add(var4);
      }

   }
}
