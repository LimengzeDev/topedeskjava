package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;

public class ChunkedFile implements ChunkedInput<ByteBuf> {
   private final int chunkSize;
   private final long endOffset;
   private final RandomAccessFile file;
   private long offset;
   private final long startOffset;

   public ChunkedFile(File var1) throws IOException {
      this((File)var1, 8192);
   }

   public ChunkedFile(File var1, int var2) throws IOException {
      this(new RandomAccessFile(var1, "r"), var2);
   }

   public ChunkedFile(RandomAccessFile var1) throws IOException {
      this((RandomAccessFile)var1, 8192);
   }

   public ChunkedFile(RandomAccessFile var1, int var2) throws IOException {
      this(var1, 0L, var1.length(), var2);
   }

   public ChunkedFile(RandomAccessFile var1, long var2, long var4, int var6) throws IOException {
      Objects.requireNonNull(var1, "file");
      StringBuilder var7;
      if (var2 >= 0L) {
         if (var4 >= 0L) {
            if (var6 > 0) {
               this.file = var1;
               this.startOffset = var2;
               this.offset = var2;
               this.endOffset = var4 + var2;
               this.chunkSize = var6;
               var1.seek(var2);
            } else {
               var7 = new StringBuilder();
               var7.append("chunkSize: ");
               var7.append(var6);
               var7.append(" (expected: a positive integer)");
               throw new IllegalArgumentException(var7.toString());
            }
         } else {
            var7 = new StringBuilder();
            var7.append("length: ");
            var7.append(var4);
            var7.append(" (expected: 0 or greater)");
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         var7 = new StringBuilder();
         var7.append("offset: ");
         var7.append(var2);
         var7.append(" (expected: 0 or greater)");
         throw new IllegalArgumentException(var7.toString());
      }
   }

   public void close() throws Exception {
      this.file.close();
   }

   public long currentOffset() {
      return this.offset;
   }

   public long endOffset() {
      return this.endOffset;
   }

   public boolean isEndOfInput() throws Exception {
      boolean var1;
      if (this.offset < this.endOffset && this.file.getChannel().isOpen()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public long length() {
      return this.endOffset - this.startOffset;
   }

   public long progress() {
      return this.offset - this.startOffset;
   }

   public ByteBuf readChunk(ByteBufAllocator var1) throws Exception {
      long var3 = this.offset;
      long var5 = this.endOffset;
      if (var3 >= var5) {
         return null;
      } else {
         int var2 = (int)Math.min((long)this.chunkSize, var5 - var3);
         ByteBuf var10 = var1.heapBuffer(var2);

         try {
            this.file.readFully(var10.array(), var10.arrayOffset(), var2);
            var10.writerIndex(var2);
            this.offset = var3 + (long)var2;
            return var10;
         } finally {
            var10.release();
         }
      }
   }

   @Deprecated
   public ByteBuf readChunk(ChannelHandlerContext var1) throws Exception {
      return this.readChunk(var1.alloc());
   }

   public long startOffset() {
      return this.startOffset;
   }
}
