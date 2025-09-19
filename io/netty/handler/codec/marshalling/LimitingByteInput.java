package io.netty.handler.codec.marshalling;

import java.io.IOException;
import org.jboss.marshalling.ByteInput;

class LimitingByteInput implements ByteInput {
   private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
   private final ByteInput input;
   private final long limit;
   private long read;

   LimitingByteInput(ByteInput var1, long var2) {
      if (var2 > 0L) {
         this.input = var1;
         this.limit = var2;
      } else {
         throw new IllegalArgumentException("The limit MUST be > 0");
      }
   }

   private int readable(int var1) {
      return (int)Math.min((long)var1, this.limit - this.read);
   }

   public int available() throws IOException {
      return this.readable(this.input.available());
   }

   public void close() throws IOException {
   }

   public int read() throws IOException {
      if (this.readable(1) > 0) {
         int var1 = this.input.read();
         ++this.read;
         return var1;
      } else {
         throw EXCEPTION;
      }
   }

   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      var3 = this.readable(var3);
      if (var3 > 0) {
         var2 = this.input.read(var1, var2, var3);
         this.read += (long)var2;
         return var2;
      } else {
         throw EXCEPTION;
      }
   }

   public long skip(long var1) throws IOException {
      int var3 = this.readable((int)var1);
      if (var3 > 0) {
         var1 = this.input.skip((long)var3);
         this.read += var1;
         return var1;
      } else {
         throw EXCEPTION;
      }
   }

   static final class TooBigObjectException extends IOException {
      private static final long serialVersionUID = 1L;
   }
}
