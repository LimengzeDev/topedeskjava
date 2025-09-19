package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import java.util.zip.Deflater;

class SpdyHeaderBlockZlibEncoder extends SpdyHeaderBlockRawEncoder {
   private final Deflater compressor;
   private boolean finished;

   SpdyHeaderBlockZlibEncoder(SpdyVersion var1, int var2) {
      super(var1);
      if (var2 >= 0 && var2 <= 9) {
         Deflater var4 = new Deflater(var2);
         this.compressor = var4;
         var4.setDictionary(SpdyCodecUtil.SPDY_DICT);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("compressionLevel: ");
         var3.append(var2);
         var3.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private boolean compressInto(ByteBuf var1) {
      byte[] var6 = var1.array();
      int var3 = var1.arrayOffset();
      int var4 = var1.writerIndex();
      int var2 = var1.writableBytes();
      var3 = this.compressor.deflate(var6, var3 + var4, var2, 2);
      var1.writerIndex(var1.writerIndex() + var3);
      boolean var5;
      if (var3 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private ByteBuf encode(ByteBufAllocator var1, int var2) {
      ByteBuf var7 = var1.heapBuffer(var2);

      while(true) {
         boolean var5 = false;

         try {
            var5 = true;
            if (!this.compressInto(var7)) {
               return var7;
            }

            var7.ensureWritable(var7.capacity() << 1);
            var5 = false;
         } finally {
            if (var5) {
               var7.release();
            }
         }
      }
   }

   private int setInput(ByteBuf var1) {
      int var2 = var1.readableBytes();
      if (var1.hasArray()) {
         this.compressor.setInput(var1.array(), var1.arrayOffset() + var1.readerIndex(), var2);
      } else {
         byte[] var3 = new byte[var2];
         var1.getBytes(var1.readerIndex(), var3);
         this.compressor.setInput(var3, 0, var2);
      }

      return var2;
   }

   public ByteBuf encode(ByteBufAllocator var1, SpdyHeadersFrame var2) throws Exception {
      if (var2 == null) {
         throw new IllegalArgumentException("frame");
      } else if (this.finished) {
         return Unpooled.EMPTY_BUFFER;
      } else {
         ByteBuf var6 = super.encode(var1, var2);

         ByteBuf var5;
         try {
            if (var6.isReadable()) {
               var5 = this.encode(var1, this.setInput(var6));
               return var5;
            }

            var5 = Unpooled.EMPTY_BUFFER;
         } finally {
            var6.release();
         }

         return var5;
      }
   }

   public void end() {
      if (!this.finished) {
         this.finished = true;
         this.compressor.end();
         super.end();
      }
   }
}
