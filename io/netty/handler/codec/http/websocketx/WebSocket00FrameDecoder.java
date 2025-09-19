package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

public class WebSocket00FrameDecoder extends ReplayingDecoder<Void> implements WebSocketFrameDecoder {
   static final int DEFAULT_MAX_FRAME_SIZE = 16384;
   private final long maxFrameSize;
   private boolean receivedClosingHandshake;

   public WebSocket00FrameDecoder() {
      this(16384);
   }

   public WebSocket00FrameDecoder(int var1) {
      this.maxFrameSize = (long)var1;
   }

   private WebSocketFrame decodeBinaryFrame(ChannelHandlerContext var1, byte var2, ByteBuf var3) {
      int var4 = 0;
      long var6 = 0L;

      byte var5;
      long var8;
      do {
         var5 = var3.readByte();
         var8 = var6 << 7 | (long)(var5 & 127);
         if (var8 > this.maxFrameSize) {
            throw new TooLongFrameException();
         }

         ++var4;
         if (var4 > 8) {
            throw new TooLongFrameException();
         }

         var6 = var8;
      } while((var5 & 128) == 128);

      if (var2 == -1 && var8 == 0L) {
         this.receivedClosingHandshake = true;
         return new CloseWebSocketFrame();
      } else {
         return new BinaryWebSocketFrame(ByteBufUtil.readBytes(var1.alloc(), var3, (int)var8));
      }
   }

   private WebSocketFrame decodeTextFrame(ChannelHandlerContext var1, ByteBuf var2) {
      int var3 = var2.readerIndex();
      int var5 = this.actualReadableBytes();
      int var4 = var2.indexOf(var3, var3 + var5, (byte)-1);
      if (var4 == -1) {
         if ((long)var5 <= this.maxFrameSize) {
            return null;
         } else {
            throw new TooLongFrameException();
         }
      } else {
         var3 = var4 - var3;
         if ((long)var3 <= this.maxFrameSize) {
            ByteBuf var6 = ByteBufUtil.readBytes(var1.alloc(), var2, var3);
            var2.skipBytes(1);
            if (var6.indexOf(var6.readerIndex(), var6.writerIndex(), (byte)-1) < 0) {
               return new TextWebSocketFrame(var6);
            } else {
               var6.release();
               throw new IllegalArgumentException("a text frame should not contain 0xFF.");
            }
         } else {
            throw new TooLongFrameException();
         }
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.receivedClosingHandshake) {
         var2.skipBytes(this.actualReadableBytes());
      } else {
         byte var4 = var2.readByte();
         WebSocketFrame var5;
         if ((var4 & 128) == 128) {
            var5 = this.decodeBinaryFrame(var1, var4, var2);
         } else {
            var5 = this.decodeTextFrame(var1, var2);
         }

         if (var5 != null) {
            var3.add(var5);
         }

      }
   }
}
