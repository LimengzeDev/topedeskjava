package io.netty.buffer;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class ByteBufInputStream extends InputStream implements DataInput {
   private final ByteBuf buffer;
   private boolean closed;
   private final int endIndex;
   private final StringBuilder lineBuf;
   private final boolean releaseOnClose;
   private final int startIndex;

   public ByteBufInputStream(ByteBuf var1) {
      this(var1, var1.readableBytes());
   }

   public ByteBufInputStream(ByteBuf var1, int var2) {
      this(var1, var2, false);
   }

   public ByteBufInputStream(ByteBuf var1, int var2, boolean var3) {
      this.lineBuf = new StringBuilder();
      Objects.requireNonNull(var1, "buffer");
      if (var2 < 0) {
         if (var3) {
            var1.release();
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("length: ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString());
      } else if (var2 > var1.readableBytes()) {
         if (var3) {
            var1.release();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("Too many bytes to be read - Needs ");
         var5.append(var2);
         var5.append(", maximum is ");
         var5.append(var1.readableBytes());
         throw new IndexOutOfBoundsException(var5.toString());
      } else {
         this.releaseOnClose = var3;
         this.buffer = var1;
         int var4 = var1.readerIndex();
         this.startIndex = var4;
         this.endIndex = var4 + var2;
         var1.markReaderIndex();
      }
   }

   public ByteBufInputStream(ByteBuf var1, boolean var2) {
      this(var1, var1.readableBytes(), var2);
   }

   private void checkAvailable(int var1) throws IOException {
      if (var1 >= 0) {
         if (var1 > this.available()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("fieldSize is too long! Length is ");
            var2.append(var1);
            var2.append(", but maximum is ");
            var2.append(this.available());
            throw new EOFException(var2.toString());
         }
      } else {
         throw new IndexOutOfBoundsException("fieldSize cannot be a negative number");
      }
   }

   public int available() throws IOException {
      return this.endIndex - this.buffer.readerIndex();
   }

   public void close() throws IOException {
      try {
         super.close();
      } finally {
         if (this.releaseOnClose && !this.closed) {
            this.closed = true;
            this.buffer.release();
         }

      }

   }

   public void mark(int var1) {
      this.buffer.markReaderIndex();
   }

   public boolean markSupported() {
      return true;
   }

   public int read() throws IOException {
      return !this.buffer.isReadable() ? -1 : this.buffer.readByte() & 255;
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

   public boolean readBoolean() throws IOException {
      boolean var1 = true;
      this.checkAvailable(1);
      if (this.read() == 0) {
         var1 = false;
      }

      return var1;
   }

   public byte readByte() throws IOException {
      if (this.buffer.isReadable()) {
         return this.buffer.readByte();
      } else {
         throw new EOFException();
      }
   }

   public int readBytes() {
      return this.buffer.readerIndex() - this.startIndex;
   }

   public char readChar() throws IOException {
      return (char)this.readShort();
   }

   public double readDouble() throws IOException {
      return Double.longBitsToDouble(this.readLong());
   }

   public float readFloat() throws IOException {
      return Float.intBitsToFloat(this.readInt());
   }

   public void readFully(byte[] var1) throws IOException {
      this.readFully(var1, 0, var1.length);
   }

   public void readFully(byte[] var1, int var2, int var3) throws IOException {
      this.checkAvailable(var3);
      this.buffer.readBytes(var1, var2, var3);
   }

   public int readInt() throws IOException {
      this.checkAvailable(4);
      return this.buffer.readInt();
   }

   public String readLine() throws IOException {
      this.lineBuf.setLength(0);

      while(true) {
         if (!this.buffer.isReadable()) {
            String var3;
            if (this.lineBuf.length() > 0) {
               var3 = this.lineBuf.toString();
            } else {
               var3 = null;
            }

            return var3;
         }

         short var1 = this.buffer.readUnsignedByte();
         if (var1 == 10) {
            break;
         }

         if (var1 == 13) {
            if (this.buffer.isReadable()) {
               ByteBuf var2 = this.buffer;
               if ((char)var2.getUnsignedByte(var2.readerIndex()) == '\n') {
                  this.buffer.skipBytes(1);
               }
            }
            break;
         }

         this.lineBuf.append((char)var1);
      }

      return this.lineBuf.toString();
   }

   public long readLong() throws IOException {
      this.checkAvailable(8);
      return this.buffer.readLong();
   }

   public short readShort() throws IOException {
      this.checkAvailable(2);
      return this.buffer.readShort();
   }

   public String readUTF() throws IOException {
      return DataInputStream.readUTF(this);
   }

   public int readUnsignedByte() throws IOException {
      return this.readByte() & 255;
   }

   public int readUnsignedShort() throws IOException {
      return this.readShort() & '\uffff';
   }

   public void reset() throws IOException {
      this.buffer.resetReaderIndex();
   }

   public long skip(long var1) throws IOException {
      int var3;
      if (var1 > 2147483647L) {
         var3 = this.skipBytes(Integer.MAX_VALUE);
      } else {
         var3 = this.skipBytes((int)var1);
      }

      return (long)var3;
   }

   public int skipBytes(int var1) throws IOException {
      var1 = Math.min(this.available(), var1);
      this.buffer.skipBytes(var1);
      return var1;
   }
}
