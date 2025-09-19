package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import org.jboss.marshalling.Unmarshaller;

public class MarshallingDecoder extends LengthFieldBasedFrameDecoder {
   private final UnmarshallerProvider provider;

   public MarshallingDecoder(UnmarshallerProvider var1) {
      this(var1, 1048576);
   }

   public MarshallingDecoder(UnmarshallerProvider var1, int var2) {
      super(var2, 0, 4, 0, 4);
      this.provider = var1;
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      var2 = (ByteBuf)super.decode(var1, var2);
      if (var2 == null) {
         return null;
      } else {
         Unmarshaller var5 = this.provider.getUnmarshaller(var1);
         ChannelBufferByteInput var6 = new ChannelBufferByteInput(var2);

         Object var7;
         try {
            var5.start(var6);
            var7 = var5.readObject();
            var5.finish();
         } finally {
            var5.close();
         }

         return var7;
      }
   }

   protected ByteBuf extractFrame(ChannelHandlerContext var1, ByteBuf var2, int var3, int var4) {
      return var2.slice(var3, var4);
   }
}
