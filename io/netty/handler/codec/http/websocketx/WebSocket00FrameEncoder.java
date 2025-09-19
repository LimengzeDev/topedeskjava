package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

@ChannelHandler.Sharable
public class WebSocket00FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements WebSocketFrameEncoder {
   private static final ByteBuf _0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(0));
   private static final ByteBuf _0XFF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(-1));
   private static final ByteBuf _0XFF_0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2, 2).writeByte(-1).writeByte(0));

   protected void encode(ChannelHandlerContext var1, WebSocketFrame var2, List<Object> var3) throws Exception {
      ByteBuf var50;
      if (var2 instanceof TextWebSocketFrame) {
         var50 = var2.content();
         var3.add(_0X00.duplicate());
         var3.add(var50.retain());
         var3.add(_0XFF.duplicate());
      } else if (var2 instanceof CloseWebSocketFrame) {
         var3.add(_0XFF_0X00.duplicate());
      } else {
         ByteBuf var51 = var2.content();
         int var7 = var51.readableBytes();
         var50 = var1.alloc().buffer(5);

         Throwable var10000;
         label399: {
            boolean var10001;
            try {
               var50.writeByte(-128);
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label399;
            }

            int var6 = var7 >>> 28 & 127;
            int var5 = var7 >>> 14 & 127;
            int var4 = var7 >>> 7 & 127;
            var7 &= 127;
            if (var6 == 0) {
               if (var5 == 0) {
                  if (var4 == 0) {
                     try {
                        var50.writeByte(var7);
                     } catch (Throwable var48) {
                        var10000 = var48;
                        var10001 = false;
                        break label399;
                     }
                  } else {
                     try {
                        var50.writeByte(var4 | 128);
                        var50.writeByte(var7);
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label399;
                     }
                  }
               } else {
                  try {
                     var50.writeByte(var5 | 128);
                     var50.writeByte(var4 | 128);
                     var50.writeByte(var7);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label399;
                  }
               }
            } else {
               try {
                  var50.writeByte(var6 | 128);
                  var50.writeByte(var5 | 128);
                  var50.writeByte(var4 | 128);
                  var50.writeByte(var7);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label399;
               }
            }

            label376:
            try {
               var3.add(var50);
               var3.add(var51.retain());
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label376;
            }
         }

         Throwable var52 = var10000;
         var50.release();
         throw var52;
      }

   }
}
