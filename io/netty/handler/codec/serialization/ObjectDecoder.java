package io.netty.handler.codec.serialization;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;

public class ObjectDecoder extends LengthFieldBasedFrameDecoder {
   private final ClassResolver classResolver;

   public ObjectDecoder(int var1, ClassResolver var2) {
      super(var1, 0, 4, 0, 4);
      this.classResolver = var2;
   }

   public ObjectDecoder(ClassResolver var1) {
      this(1048576, var1);
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      ByteBuf var5 = (ByteBuf)super.decode(var1, var2);
      if (var5 == null) {
         return null;
      } else {
         CompactObjectInputStream var6 = new CompactObjectInputStream(new ByteBufInputStream(var5, true), this.classResolver);

         Object var7;
         try {
            var7 = var6.readObject();
         } finally {
            var6.close();
         }

         return var7;
      }
   }
}
