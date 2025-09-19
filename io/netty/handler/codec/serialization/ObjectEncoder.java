package io.netty.handler.codec.serialization;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@ChannelHandler.Sharable
public class ObjectEncoder extends MessageToByteEncoder<Serializable> {
   private static final byte[] LENGTH_PLACEHOLDER = new byte[4];

   protected void encode(ChannelHandlerContext var1, Serializable var2, ByteBuf var3) throws Exception {
      int var4 = var3.writerIndex();
      ByteBufOutputStream var7 = new ByteBufOutputStream(var3);
      Object var5 = null;
      boolean var12 = false;

      CompactObjectOutputStream var6;
      try {
         var12 = true;
         var7.write(LENGTH_PLACEHOLDER);
         var6 = new CompactObjectOutputStream(var7);
         var12 = false;
      } finally {
         if (var12) {
            if (var5 != null) {
               ((ObjectOutputStream)var5).close();
            } else {
               var7.close();
            }

         }
      }

      try {
         var6.writeObject(var2);
         var6.flush();
      } finally {
         ;
      }

      var6.close();
      var3.setInt(var4, var3.writerIndex() - var4 - 4);
   }
}
