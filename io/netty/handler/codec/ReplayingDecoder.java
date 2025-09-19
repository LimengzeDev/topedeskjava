package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.Signal;
import java.util.List;

public abstract class ReplayingDecoder<S> extends ByteToMessageDecoder {
   static final Signal REPLAY = Signal.valueOf(ReplayingDecoder.class, "REPLAY");
   private int checkpoint;
   private final ReplayingDecoderByteBuf replayable;
   private S state;

   protected ReplayingDecoder() {
      this((Object)null);
   }

   protected ReplayingDecoder(S var1) {
      this.replayable = new ReplayingDecoderByteBuf();
      this.checkpoint = -1;
      this.state = var1;
   }

   protected void callDecode(ChannelHandlerContext param1, ByteBuf param2, List<Object> param3) {
      // $FF: Couldn't be decompiled
   }

   final void channelInputClosed(ChannelHandlerContext var1, List<Object> var2) throws Exception {
      try {
         this.replayable.terminate();
         if (this.cumulation != null) {
            this.callDecode(var1, this.internalBuffer(), var2);
            this.decodeLast(var1, this.replayable, var2);
         } else {
            this.replayable.setCumulation(Unpooled.EMPTY_BUFFER);
            this.decodeLast(var1, this.replayable, var2);
         }
      } catch (Signal var3) {
         var3.expect(REPLAY);
      }

   }

   protected void checkpoint() {
      this.checkpoint = this.internalBuffer().readerIndex();
   }

   protected void checkpoint(S var1) {
      this.checkpoint();
      this.state(var1);
   }

   protected S state() {
      return this.state;
   }

   protected S state(S var1) {
      Object var2 = this.state;
      this.state = var1;
      return var2;
   }
}
