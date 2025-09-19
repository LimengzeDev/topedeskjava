package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Objects;

public class ChunkedStream implements ChunkedInput<ByteBuf> {
   static final int DEFAULT_CHUNK_SIZE = 8192;
   private final int chunkSize;
   private boolean closed;
   private final PushbackInputStream in;
   private long offset;

   public ChunkedStream(InputStream var1) {
      this(var1, 8192);
   }

   public ChunkedStream(InputStream var1, int var2) {
      Objects.requireNonNull(var1, "in");
      if (var2 > 0) {
         if (var1 instanceof PushbackInputStream) {
            this.in = (PushbackInputStream)var1;
         } else {
            this.in = new PushbackInputStream(var1);
         }

         this.chunkSize = var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("chunkSize: ");
         var3.append(var2);
         var3.append(" (expected: a positive integer)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public void close() throws Exception {
      this.closed = true;
      this.in.close();
   }

   public boolean isEndOfInput() throws Exception {
      if (this.closed) {
         return true;
      } else {
         int var1 = this.in.read();
         if (var1 < 0) {
            return true;
         } else {
            this.in.unread(var1);
            return false;
         }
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
         int var2;
         if (this.in.available() <= 0) {
            var2 = this.chunkSize;
         } else {
            var2 = Math.min(this.chunkSize, this.in.available());
         }

         ByteBuf var3 = var1.buffer(var2);

         try {
            this.offset += (long)var3.writeBytes((InputStream)this.in, var2);
            return var3;
         } finally {
            var3.release();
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
