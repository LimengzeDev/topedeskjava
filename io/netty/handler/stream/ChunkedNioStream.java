package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.Objects;

public class ChunkedNioStream implements ChunkedInput<ByteBuf> {
   private final ByteBuffer byteBuffer;
   private final int chunkSize;
   private final ReadableByteChannel in;
   private long offset;

   public ChunkedNioStream(ReadableByteChannel var1) {
      this(var1, 8192);
   }

   public ChunkedNioStream(ReadableByteChannel var1, int var2) {
      Objects.requireNonNull(var1, "in");
      if (var2 > 0) {
         this.in = var1;
         this.offset = 0L;
         this.chunkSize = var2;
         this.byteBuffer = ByteBuffer.allocate(var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("chunkSize: ");
         var3.append(var2);
         var3.append(" (expected: a positive integer)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public void close() throws Exception {
      this.in.close();
   }

   public boolean isEndOfInput() throws Exception {
      if (this.byteBuffer.position() > 0) {
         return false;
      } else if (this.in.isOpen()) {
         int var1 = this.in.read(this.byteBuffer);
         if (var1 < 0) {
            return true;
         } else {
            this.offset += (long)var1;
            return false;
         }
      } else {
         return true;
      }
   }

   public long length() {
      return -1L;
   }

   public long progress() {
      return this.offset;
   }

   public ByteBuf readChunk(ByteBufAllocator var1) throws Exception {
      if (this.isEndOfInput()) {
         return null;
      } else {
         int var2 = this.byteBuffer.position();

         int var3;
         do {
            int var4 = this.in.read(this.byteBuffer);
            if (var4 < 0) {
               break;
            }

            var3 = var2 + var4;
            this.offset += (long)var4;
            var2 = var3;
         } while(var3 != this.chunkSize);

         this.byteBuffer.flip();
         ByteBuf var5 = var1.buffer(this.byteBuffer.remaining());

         try {
            var5.writeBytes(this.byteBuffer);
            this.byteBuffer.clear();
            return var5;
         } finally {
            var5.release();
         }
      }
   }

   @Deprecated
   public ByteBuf readChunk(ChannelHandlerContext var1) throws Exception {
      return this.readChunk(var1.alloc());
   }

   public long transferredBytes() {
      return this.offset;
   }
}
