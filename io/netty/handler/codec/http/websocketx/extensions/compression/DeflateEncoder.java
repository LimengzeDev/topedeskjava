package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import java.util.List;

abstract class DeflateEncoder extends WebSocketExtensionEncoder {
   private final int compressionLevel;
   private EmbeddedChannel encoder;
   private final boolean noContext;
   private final int windowSize;

   public DeflateEncoder(int var1, int var2, boolean var3) {
      this.compressionLevel = var1;
      this.windowSize = var2;
      this.noContext = var3;
   }

   private void cleanup() {
      EmbeddedChannel var1 = this.encoder;
      if (var1 != null) {
         if (var1.finish()) {
            while(true) {
               ByteBuf var2 = (ByteBuf)this.encoder.readOutbound();
               if (var2 == null) {
                  break;
               }

               var2.release();
            }
         }

         this.encoder = null;
      }

   }

   protected void encode(ChannelHandlerContext var1, WebSocketFrame var2, List<Object> var3) throws Exception {
      if (this.encoder == null) {
         this.encoder = new EmbeddedChannel(new ChannelHandler[]{ZlibCodecFactory.newZlibEncoder(ZlibWrapper.NONE, this.compressionLevel, this.windowSize, 8)});
      }

      this.encoder.writeOutbound(var2.content().retain());
      CompositeByteBuf var4 = var1.alloc().compositeBuffer();

      while(true) {
         ByteBuf var5 = (ByteBuf)this.encoder.readOutbound();
         if (var5 == null) {
            if (var4.numComponents() > 0) {
               if (var2.isFinalFragment() && this.noContext) {
                  this.cleanup();
               }

               Object var6 = var4;
               if (this.removeFrameTail(var2)) {
                  var6 = var4.slice(0, var4.readableBytes() - PerMessageDeflateDecoder.FRAME_TAIL.length);
               }

               if (var2 instanceof TextWebSocketFrame) {
                  var6 = new TextWebSocketFrame(var2.isFinalFragment(), this.rsv(var2), (ByteBuf)var6);
               } else if (var2 instanceof BinaryWebSocketFrame) {
                  var6 = new BinaryWebSocketFrame(var2.isFinalFragment(), this.rsv(var2), (ByteBuf)var6);
               } else {
                  if (!(var2 instanceof ContinuationWebSocketFrame)) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("unexpected frame type: ");
                     var7.append(var2.getClass().getName());
                     throw new CodecException(var7.toString());
                  }

                  var6 = new ContinuationWebSocketFrame(var2.isFinalFragment(), this.rsv(var2), (ByteBuf)var6);
               }

               var3.add(var6);
               return;
            }

            var4.release();
            throw new CodecException("cannot read compressed buffer");
         }

         if (!var5.isReadable()) {
            var5.release();
         } else {
            var4.addComponent(true, var5);
         }
      }
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.cleanup();
      super.handlerRemoved(var1);
   }

   protected abstract boolean removeFrameTail(WebSocketFrame var1);

   protected abstract int rsv(WebSocketFrame var1);
}
