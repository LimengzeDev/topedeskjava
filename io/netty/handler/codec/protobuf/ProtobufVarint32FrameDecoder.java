package io.netty.handler.codec.protobuf;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;

public class ProtobufVarint32FrameDecoder extends ByteToMessageDecoder {
   private static int readRawVarint32(ByteBuf var0) {
      if (!var0.isReadable()) {
         return 0;
      } else {
         var0.markReaderIndex();
         int var1 = var0.readByte();
         if (var1 >= 0) {
            return var1;
         } else {
            var1 &= 127;
            if (!var0.isReadable()) {
               var0.resetReaderIndex();
               return 0;
            } else {
               int var2 = var0.readByte();
               if (var2 >= 0) {
                  var2 <<= 7;
               } else {
                  var1 |= (var2 & 127) << 7;
                  if (!var0.isReadable()) {
                     var0.resetReaderIndex();
                     return 0;
                  }

                  byte var4 = var0.readByte();
                  if (var4 >= 0) {
                     var2 = var4 << 14;
                  } else {
                     var1 |= (var4 & 127) << 14;
                     if (!var0.isReadable()) {
                        var0.resetReaderIndex();
                        return 0;
                     }

                     var4 = var0.readByte();
                     if (var4 < 0) {
                        if (!var0.isReadable()) {
                           var0.resetReaderIndex();
                           return 0;
                        }

                        byte var3 = var0.readByte();
                        if (var3 < 0) {
                           throw new CorruptedFrameException("malformed varint.");
                        }

                        var1 = var1 | (var4 & 127) << 21 | var3 << 28;
                        return var1;
                     }

                     var2 = var4 << 21;
                  }
               }

               var1 |= var2;
               return var1;
            }
         }
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      var2.markReaderIndex();
      int var4 = var2.readerIndex();
      int var5 = readRawVarint32(var2);
      if (var4 != var2.readerIndex()) {
         if (var5 >= 0) {
            if (var2.readableBytes() < var5) {
               var2.resetReaderIndex();
            } else {
               var3.add(var2.readRetainedSlice(var5));
            }

         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("negative length: ");
            var6.append(var5);
            throw new CorruptedFrameException(var6.toString());
         }
      }
   }
}
