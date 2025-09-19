package io.netty.handler.codec.marshalling;

import io.netty.buffer.ByteBuf;
import java.io.IOException;
import org.jboss.marshalling.ByteInput;

class ChannelBufferByteInput implements ByteInput {
   private final ByteBuf buffer;

   ChannelBufferByteInput(ByteBuf var1) {
      this.buffer = var1;
   }

   public int available() throws IOException {
      return this.buffer.readableBytes();
   }

   public void close() throws IOException {
   }

   public int read() throws IOException {
      return this.buffer.isReadable() ? this.buffer.readByte() & 255 : -1;
   }

   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4 = this.available();
      if (var4 == 0) {
         return -1;
      } else {
         var3 = Math.min(var4, var3);
         this.buffer.readBytes(var1, var2, var3);
         return var3;
      }
   }

   public long skip(long var1) throws IOException {
      long var5 = (long)this.buffer.readableBytes();
      long var3 = var1;
      if (var5 < var1) {
         var3 = var5;
      }

      ByteBuf var7 = this.buffer;
      var7.readerIndex((int)((long)var7.readerIndex() + var3));
      return var3;
   }
}
