package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class SpdyHeaderBlockRawEncoder extends SpdyHeaderBlockEncoder {
   private final int version;

   public SpdyHeaderBlockRawEncoder(SpdyVersion var1) {
      Objects.requireNonNull(var1, "version");
      this.version = var1.getVersion();
   }

   private static void setLengthField(ByteBuf var0, int var1, int var2) {
      var0.setInt(var1, var2);
   }

   private static void writeLengthField(ByteBuf var0, int var1) {
      var0.writeInt(var1);
   }

   public ByteBuf encode(ByteBufAllocator var1, SpdyHeadersFrame var2) throws Exception {
      Set var7 = var2.headers().names();
      int var3 = var7.size();
      if (var3 == 0) {
         return Unpooled.EMPTY_BUFFER;
      } else if (var3 > 65535) {
         throw new IllegalArgumentException("header block contains too many headers");
      } else {
         ByteBuf var6 = var1.heapBuffer();
         writeLengthField(var6, var3);
         Iterator var9 = var7.iterator();

         while(var9.hasNext()) {
            CharSequence var10 = (CharSequence)var9.next();
            writeLengthField(var6, var10.length());
            ByteBufUtil.writeAscii(var6, var10);
            int var5 = var6.writerIndex();
            writeLengthField(var6, 0);
            Iterator var8 = var2.headers().getAll(var10).iterator();
            var3 = 0;

            int var4;
            while(var8.hasNext()) {
               CharSequence var12 = (CharSequence)var8.next();
               var4 = var12.length();
               if (var4 > 0) {
                  ByteBufUtil.writeAscii(var6, var12);
                  var6.writeByte(0);
                  var3 += var4 + 1;
               }
            }

            var4 = var3;
            if (var3 != 0) {
               var4 = var3 - 1;
            }

            if (var4 > 65535) {
               StringBuilder var11 = new StringBuilder();
               var11.append("header exceeds allowable length: ");
               var11.append(var10);
               throw new IllegalArgumentException(var11.toString());
            }

            if (var4 > 0) {
               setLengthField(var6, var5, var4);
               var6.writerIndex(var6.writerIndex() - 1);
            }
         }

         return var6;
      }
   }

   void end() {
   }
}
