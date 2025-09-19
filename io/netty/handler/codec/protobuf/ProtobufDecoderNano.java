package io.netty.handler.codec.protobuf;

import com.google.protobuf.nano.MessageNano;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

@ChannelHandler.Sharable
public class ProtobufDecoderNano extends MessageToMessageDecoder<ByteBuf> {
   private final Class<? extends MessageNano> clazz;

   public ProtobufDecoderNano(Class<? extends MessageNano> var1) {
      this.clazz = (Class)ObjectUtil.checkNotNull(var1, "You must provide a Class");
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var5 = var2.readableBytes();
      int var4;
      byte[] var6;
      if (var2.hasArray()) {
         var6 = var2.array();
         var4 = var2.arrayOffset() + var2.readerIndex();
      } else {
         var6 = new byte[var5];
         var2.getBytes(var2.readerIndex(), (byte[])var6, 0, var5);
         var4 = 0;
      }

      var3.add(MessageNano.mergeFrom((MessageNano)this.clazz.getConstructor().newInstance(), var6, var4, var5));
   }
}
