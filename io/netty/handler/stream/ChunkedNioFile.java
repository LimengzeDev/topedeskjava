package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Objects;

public class ChunkedNioFile implements ChunkedInput<ByteBuf> {
   private final int chunkSize;
   private final long endOffset;
   private final FileChannel in;
   private long offset;
   private final long startOffset;

   public ChunkedNioFile(File var1) throws IOException {
      this((new FileInputStream(var1)).getChannel());
   }

   public ChunkedNioFile(File var1, int var2) throws IOException {
      this((new FileInputStream(var1)).getChannel(), var2);
   }

   public ChunkedNioFile(FileChannel var1) throws IOException {
      this((FileChannel)var1, 8192);
   }

   public ChunkedNioFile(FileChannel var1, int var2) throws IOException {
      this(var1, 0L, var1.size(), var2);
   }

   public ChunkedNioFile(FileChannel var1, long var2, long var4, int var6) throws IOException {
      Objects.requireNonNull(var1, "in");
      long var9;
      int var7 = (var9 = var2 - 0L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
      StringBuilder var8;
      if (var7 >= 0) {
         if (var4 >= 0L) {
            if (var6 > 0) {
               if (var7 != 0) {
                  var1.position(var2);
               }

               this.in = var1;
               this.chunkSize = var6;
               this.startOffset = var2;
               this.offset = var2;
               this.endOffset = var2 + var4;
            } else {
               var8 = new StringBuilder();
               var8.append("chunkSize: ");
               var8.append(var6);
               var8.append(" (expected: a positive integer)");
               throw new IllegalArgumentException(var8.toString());
            }
         } else {
            var8 = new StringBuilder();
            var8.append("length: ");
            var8.append(var4);
            var8.append(" (expected: 0 or greater)");
            throw new IllegalArgumentException(var8.toString());
         }
      } else {
         var8 = new StringBuilder();
         var8.append("offset: ");
         var8.append(var2);
         var8.append(" (expected: 0 or greater)");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   public void close() throws Exception {
      this.in.close();
   }

   public long currentOffset() {
      return this.offset;
   }

   public long endOffset() {
      return this.endOffset;
   }

   public boolean isEndOfInput() throws Exception {
      boolean var1;
      if (this.offset < this.endOffset && this.in.isOpen()) {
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
      long var5 = this.offset;
      long var7 = this.endOffset;
      if (var5 >= var7) {
         return null;
      } else {
         int var4 = (int)Math.min((long)this.chunkSize, var7 - var5);
         ByteBuf var9 = var1.buffer(var4);
         int var2 = 0;

         Throwable var10000;
         while(true) {
            int var3;
            boolean var10001;
            try {
               var3 = var9.writeBytes((ScatteringByteChannel)this.in, var4 - var2);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break;
            }

            if (var3 >= 0) {
               var3 += var2;
               var2 = var3;
               if (var3 != var4) {
                  continue;
               }

               var2 = var3;
            }

            try {
               this.offset += (long)var2;
               return var9;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break;
            }
         }

         Throwable var16 = var10000;
         var9.release();
         throw var16;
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
