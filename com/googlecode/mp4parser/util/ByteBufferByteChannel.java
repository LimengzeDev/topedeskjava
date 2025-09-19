package com.googlecode.mp4parser.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

public class ByteBufferByteChannel implements ByteChannel {
   ByteBuffer byteBuffer;

   public ByteBufferByteChannel(ByteBuffer var1) {
      this.byteBuffer = var1;
   }

   public void close() throws IOException {
   }

   public boolean isOpen() {
      return true;
   }

   public int read(ByteBuffer var1) throws IOException {
      int var2 = var1.remaining();
      if (this.byteBuffer.remaining() <= 0) {
         return -1;
      } else {
         var1.put((ByteBuffer)this.byteBuffer.duplicate().limit(this.byteBuffer.position() + var1.remaining()));
         var1 = this.byteBuffer;
         var1.position(var1.position() + var2);
         return var2;
      }
   }

   public int write(ByteBuffer var1) throws IOException {
      int var2 = var1.remaining();
      this.byteBuffer.put(var1);
      return var2;
   }
}
