package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;
import org.jboss.marshalling.ByteInput;
import org.jboss.marshalling.Unmarshaller;

public class CompatibleMarshallingDecoder extends ReplayingDecoder<Void> {
   private boolean discardingTooLongFrame;
   protected final int maxObjectSize;
   protected final UnmarshallerProvider provider;

   public CompatibleMarshallingDecoder(UnmarshallerProvider var1, int var2) {
      this.provider = var1;
      this.maxObjectSize = var2;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.discardingTooLongFrame) {
         var2.skipBytes(this.actualReadableBytes());
         this.checkpoint();
      } else {
         Unmarshaller var4 = this.provider.getUnmarshaller(var1);
         ChannelBufferByteInput var11 = new ChannelBufferByteInput(var2);
         Object var9 = var11;
         if (this.maxObjectSize != Integer.MAX_VALUE) {
            var9 = new LimitingByteInput(var11, (long)this.maxObjectSize);
         }

         try {
            var4.start((ByteInput)var9);
            var9 = var4.readObject();
            var4.finish();
            var3.add(var9);
         } catch (LimitingByteInput.TooBigObjectException var7) {
            this.discardingTooLongFrame = true;
            TooLongFrameException var10 = new TooLongFrameException();
            throw var10;
         } finally {
            var4.close();
         }

      }
   }

   protected void decodeLast(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var4 = var2.readableBytes();
      if (var4 != 0) {
         if (var4 == 1 && var2.getByte(var2.readerIndex()) == 121) {
            var2.skipBytes(1);
            return;
         }

         this.decode(var1, var2, var3);
      }

   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (var2 instanceof TooLongFrameException) {
         var1.close();
      } else {
         super.exceptionCaught(var1, var2);
      }

   }
}
