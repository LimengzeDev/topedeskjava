package com.tpln.netty.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¨\u0006\f"},
   d2 = {"Lcom/tpln/netty/util/TpMessageDecoder;", "Lio/netty/handler/codec/ByteToMessageDecoder;", "()V", "decode", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "byf", "Lio/netty/buffer/ByteBuf;", "out", "", "", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TpMessageDecoder extends ByteToMessageDecoder {
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (var2 != null && var1 != null && var2.readableBytes() >= 4) {
         var2.markReaderIndex();
         int var4 = var2.readInt();
         byte[] var5 = ByteBuffer.allocate(4).putInt(var4).array();
         if (var4 < 0) {
            var1.close();
         }

         if (var2.readableBytes() < var4) {
            var2.resetReaderIndex();
         } else {
            byte[] var6 = new byte[var4];
            var2.readBytes(var6);
            byte[] var8 = new byte[var4 + 4];
            System.arraycopy(var5, 0, var8, 0, 4);
            System.arraycopy(var6, 0, var8, 4, var4);
            if (var3 != null) {
               try {
                  var3.add(var8);
               } catch (Exception var7) {
                  var1.close();
               }
            }
         }
      }

   }
}
