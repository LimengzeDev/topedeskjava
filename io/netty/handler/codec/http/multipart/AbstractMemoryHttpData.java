package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Objects;

public abstract class AbstractMemoryHttpData extends AbstractHttpData {
   private ByteBuf byteBuf;
   private int chunkPosition;

   protected AbstractMemoryHttpData(String var1, Charset var2, long var3) {
      super(var1, var2, var3);
   }

   public void addContent(ByteBuf var1, boolean var2) throws IOException {
      if (var1 != null) {
         long var3 = (long)var1.readableBytes();
         this.checkSize(this.size + var3);
         if (this.definedSize > 0L && this.definedSize < this.size + var3) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Out of size: ");
            var6.append(this.size + var3);
            var6.append(" > ");
            var6.append(this.definedSize);
            throw new IOException(var6.toString());
         }

         this.size += var3;
         ByteBuf var5 = this.byteBuf;
         if (var5 == null) {
            this.byteBuf = var1;
         } else if (var5 instanceof CompositeByteBuf) {
            ((CompositeByteBuf)var5).addComponent(true, var1);
         } else {
            CompositeByteBuf var7 = Unpooled.compositeBuffer(Integer.MAX_VALUE);
            var7.addComponents(true, this.byteBuf, var1);
            this.byteBuf = var7;
         }
      }

      if (var2) {
         this.setCompleted();
      } else {
         Objects.requireNonNull(var1, "buffer");
      }

   }

   public void delete() {
      ByteBuf var1 = this.byteBuf;
      if (var1 != null) {
         var1.release();
         this.byteBuf = null;
      }

   }

   public byte[] get() {
      ByteBuf var1 = this.byteBuf;
      if (var1 == null) {
         return Unpooled.EMPTY_BUFFER.array();
      } else {
         byte[] var3 = new byte[var1.readableBytes()];
         ByteBuf var2 = this.byteBuf;
         var2.getBytes(var2.readerIndex(), var3);
         return var3;
      }
   }

   public ByteBuf getByteBuf() {
      return this.byteBuf;
   }

   public ByteBuf getChunk(int var1) throws IOException {
      ByteBuf var5 = this.byteBuf;
      if (var5 != null && var1 != 0 && var5.readableBytes() != 0) {
         int var2 = this.byteBuf.readableBytes();
         int var4 = this.chunkPosition;
         int var3 = var2 - var4;
         if (var3 == 0) {
            this.chunkPosition = 0;
            return Unpooled.EMPTY_BUFFER;
         } else {
            var2 = var1;
            if (var3 < var1) {
               var2 = var3;
            }

            var5 = this.byteBuf.retainedSlice(var4, var2);
            this.chunkPosition += var2;
            return var5;
         }
      } else {
         this.chunkPosition = 0;
         return Unpooled.EMPTY_BUFFER;
      }
   }

   public File getFile() throws IOException {
      throw new IOException("Not represented by a file");
   }

   public String getString() {
      return this.getString(HttpConstants.DEFAULT_CHARSET);
   }

   public String getString(Charset var1) {
      if (this.byteBuf == null) {
         return "";
      } else {
         Charset var2 = var1;
         if (var1 == null) {
            var2 = HttpConstants.DEFAULT_CHARSET;
         }

         return this.byteBuf.toString(var2);
      }
   }

   public boolean isInMemory() {
      return true;
   }

   public boolean renameTo(File var1) throws IOException {
      Objects.requireNonNull(var1, "dest");
      ByteBuf var6 = this.byteBuf;
      boolean var5 = true;
      if (var6 == null) {
         if (var1.createNewFile()) {
            return true;
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("file exists already: ");
            var10.append(var1);
            throw new IOException(var10.toString());
         }
      } else {
         int var4 = var6.readableBytes();
         FileOutputStream var9 = new FileOutputStream(var1);
         FileChannel var8 = var9.getChannel();
         int var2;
         int var3;
         if (this.byteBuf.nioBufferCount() == 1) {
            ByteBuffer var7 = this.byteBuf.nioBuffer();
            var2 = 0;

            while(true) {
               var3 = var2;
               if (var2 >= var4) {
                  break;
               }

               var2 += var8.write(var7);
            }
         } else {
            ByteBuffer[] var11 = this.byteBuf.nioBuffers();
            var2 = 0;

            while(true) {
               var3 = var2;
               if (var2 >= var4) {
                  break;
               }

               var2 = (int)((long)var2 + var8.write(var11));
            }
         }

         var8.force(false);
         var8.close();
         var9.close();
         if (var3 != var4) {
            var5 = false;
         }

         return var5;
      }
   }

   public void setContent(ByteBuf var1) throws IOException {
      Objects.requireNonNull(var1, "buffer");
      long var2 = (long)var1.readableBytes();
      this.checkSize(var2);
      if (this.definedSize > 0L && this.definedSize < var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Out of size: ");
         var5.append(var2);
         var5.append(" > ");
         var5.append(this.definedSize);
         throw new IOException(var5.toString());
      } else {
         ByteBuf var4 = this.byteBuf;
         if (var4 != null) {
            var4.release();
         }

         this.byteBuf = var1;
         this.size = var2;
         this.setCompleted();
      }
   }

   public void setContent(File var1) throws IOException {
      Objects.requireNonNull(var1, "file");
      long var3 = var1.length();
      if (var3 > 2147483647L) {
         throw new IllegalArgumentException("File too big to be loaded in memory");
      } else {
         this.checkSize(var3);
         FileInputStream var6 = new FileInputStream(var1);
         FileChannel var5 = var6.getChannel();
         ByteBuffer var7 = ByteBuffer.wrap(new byte[(int)var3]);

         for(int var2 = 0; (long)var2 < var3; var2 += var5.read(var7)) {
         }

         var5.close();
         var6.close();
         var7.flip();
         ByteBuf var8 = this.byteBuf;
         if (var8 != null) {
            var8.release();
         }

         this.byteBuf = Unpooled.wrappedBuffer(Integer.MAX_VALUE, var7);
         this.size = var3;
         this.setCompleted();
      }
   }

   public void setContent(InputStream var1) throws IOException {
      Objects.requireNonNull(var1, "inputStream");
      ByteBuf var4 = Unpooled.buffer();
      byte[] var5 = new byte[16384];
      int var3 = var1.read(var5);

      int var2;
      for(var2 = 0; var3 > 0; var3 = var1.read(var5)) {
         var4.writeBytes((byte[])var5, 0, var3);
         var2 += var3;
         this.checkSize((long)var2);
      }

      this.size = (long)var2;
      if (this.definedSize > 0L && this.definedSize < this.size) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Out of size: ");
         var7.append(this.size);
         var7.append(" > ");
         var7.append(this.definedSize);
         throw new IOException(var7.toString());
      } else {
         ByteBuf var6 = this.byteBuf;
         if (var6 != null) {
            var6.release();
         }

         this.byteBuf = var4;
         this.setCompleted();
      }
   }

   public HttpData touch() {
      return this.touch((Object)null);
   }

   public HttpData touch(Object var1) {
      ByteBuf var2 = this.byteBuf;
      if (var2 != null) {
         var2.touch(var1);
      }

      return this;
   }
}
