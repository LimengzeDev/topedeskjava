package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import java.util.zip.Inflater;

final class SpdyHeaderBlockZlibDecoder extends SpdyHeaderBlockRawDecoder {
   private static final int DEFAULT_BUFFER_CAPACITY = 4096;
   private static final SpdyProtocolException INVALID_HEADER_BLOCK = new SpdyProtocolException("Invalid Header Block");
   private ByteBuf decompressed;
   private final Inflater decompressor = new Inflater();

   SpdyHeaderBlockZlibDecoder(SpdyVersion var1, int var2) {
      super(var1, var2);
   }

   private int decompress(ByteBufAllocator param1, SpdyHeadersFrame param2) throws Exception {
      // $FF: Couldn't be decompiled
   }

   private void ensureBuffer(ByteBufAllocator var1) {
      if (this.decompressed == null) {
         this.decompressed = var1.heapBuffer(4096);
      }

      this.decompressed.ensureWritable(1);
   }

   private void releaseBuffer() {
      ByteBuf var1 = this.decompressed;
      if (var1 != null) {
         var1.release();
         this.decompressed = null;
      }

   }

   private int setInput(ByteBuf var1) {
      int var2 = var1.readableBytes();
      if (var1.hasArray()) {
         this.decompressor.setInput(var1.array(), var1.arrayOffset() + var1.readerIndex(), var2);
      } else {
         byte[] var3 = new byte[var2];
         var1.getBytes(var1.readerIndex(), var3);
         this.decompressor.setInput(var3, 0, var2);
      }

      return var2;
   }

   void decode(ByteBufAllocator var1, ByteBuf var2, SpdyHeadersFrame var3) throws Exception {
      int var4 = this.setInput(var2);

      while(this.decompress(var1, var3) > 0) {
      }

      if (this.decompressor.getRemaining() == 0) {
         var2.skipBytes(var4);
      } else {
         throw INVALID_HEADER_BLOCK;
      }
   }

   public void end() {
      super.end();
      this.releaseBuffer();
      this.decompressor.end();
   }

   void endHeaderBlock(SpdyHeadersFrame var1) throws Exception {
      super.endHeaderBlock(var1);
      this.releaseBuffer();
   }
}
