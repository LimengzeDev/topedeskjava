package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import org.jboss.marshalling.Marshaller;

@ChannelHandler.Sharable
public class MarshallingEncoder extends MessageToByteEncoder<Object> {
   private static final byte[] LENGTH_PLACEHOLDER = new byte[4];
   private final MarshallerProvider provider;

   public MarshallingEncoder(MarshallerProvider var1) {
      this.provider = var1;
   }

   protected void encode(ChannelHandlerContext var1, Object var2, ByteBuf var3) throws Exception {
      Marshaller var5 = this.provider.getMarshaller(var1);
      int var4 = var3.writerIndex();
      var3.writeBytes(LENGTH_PLACEHOLDER);
      var5.start(new ChannelBufferByteOutput(var3));
      var5.writeObject(var2);
      var5.finish();
      var5.close();
      var3.setInt(var4, var3.writerIndex() - var4 - 4);
   }
}
