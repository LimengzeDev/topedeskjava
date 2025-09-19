package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;

public final class EmptyByteBuf extends ByteBuf {
   private static final ByteBuffer EMPTY_BYTE_BUFFER;
   private static final long EMPTY_BYTE_BUFFER_ADDRESS;
   private final ByteBufAllocator alloc;
   private final ByteOrder order;
   private final String str;
   private EmptyByteBuf swapped;

   static {
      ByteBuffer var4 = ByteBuffer.allocateDirect(0);
      EMPTY_BYTE_BUFFER = var4;
      long var2 = 0L;
      long var0 = var2;

      try {
         if (PlatformDependent.hasUnsafe()) {
            var0 = PlatformDependent.directBufferAddress(var4);
         }
      } finally {
         ;
      }

      EMPTY_BYTE_BUFFER_ADDRESS = var0;
   }

   public EmptyByteBuf(ByteBufAllocator var1) {
      this(var1, ByteOrder.BIG_ENDIAN);
   }

   private EmptyByteBuf(ByteBufAllocator var1, ByteOrder var2) {
      Objects.requireNonNull(var1, "alloc");
      this.alloc = var1;
      this.order = var2;
      StringBuilder var3 = new StringBuilder();
      var3.append(StringUtil.simpleClassName((Object)this));
      String var4;
      if (var2 == ByteOrder.BIG_ENDIAN) {
         var4 = "BE";
      } else {
         var4 = "LE";
      }

      var3.append(var4);
      this.str = var3.toString();
   }

   private ByteBuf checkIndex(int var1) {
      if (var1 == 0) {
         return this;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   private ByteBuf checkIndex(int var1, int var2) {
      if (var2 >= 0) {
         if (var1 == 0 && var2 == 0) {
            return this;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("length: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private ByteBuf checkLength(int var1) {
      if (var1 >= 0) {
         if (var1 == 0) {
            return this;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("length: ");
         var2.append(var1);
         var2.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public ByteBufAllocator alloc() {
      return this.alloc;
   }

   public byte[] array() {
      return EmptyArrays.EMPTY_BYTES;
   }

   public int arrayOffset() {
      return 0;
   }

   public ByteBuf asReadOnly() {
      return Unpooled.unmodifiableBuffer((ByteBuf)this);
   }

   public int bytesBefore(byte var1) {
      return -1;
   }

   public int bytesBefore(int var1, byte var2) {
      this.checkLength(var1);
      return -1;
   }

   public int bytesBefore(int var1, int var2, byte var3) {
      this.checkIndex(var1, var2);
      return -1;
   }

   public int capacity() {
      return 0;
   }

   public ByteBuf capacity(int var1) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf clear() {
      return this;
   }

   public int compareTo(ByteBuf var1) {
      byte var2;
      if (var1.isReadable()) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      return var2;
   }

   public ByteBuf copy() {
      return this;
   }

   public ByteBuf copy(int var1, int var2) {
      return this.checkIndex(var1, var2);
   }

   public ByteBuf discardReadBytes() {
      return this;
   }

   public ByteBuf discardSomeReadBytes() {
      return this;
   }

   public ByteBuf duplicate() {
      return this;
   }

   public int ensureWritable(int var1, boolean var2) {
      if (var1 >= 0) {
         return var1 == 0 ? 0 : 1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("minWritableBytes: ");
         var3.append(var1);
         var3.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public ByteBuf ensureWritable(int var1) {
      if (var1 >= 0) {
         if (var1 == 0) {
            return this;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("minWritableBytes: ");
         var2.append(var1);
         var2.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ByteBuf && !((ByteBuf)var1).isReadable()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int forEachByte(int var1, int var2, ByteProcessor var3) {
      this.checkIndex(var1, var2);
      return -1;
   }

   public int forEachByte(ByteProcessor var1) {
      return -1;
   }

   public int forEachByteDesc(int var1, int var2, ByteProcessor var3) {
      this.checkIndex(var1, var2);
      return -1;
   }

   public int forEachByteDesc(ByteProcessor var1) {
      return -1;
   }

   public boolean getBoolean(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public byte getByte(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) {
      this.checkIndex(var1, var5);
      return 0;
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) {
      this.checkIndex(var1, var3);
      return 0;
   }

   public ByteBuf getBytes(int var1, ByteBuf var2) {
      return this.checkIndex(var1, var2.writableBytes());
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return this.checkIndex(var1, var3);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.checkIndex(var1, var4);
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) {
      return this.checkIndex(var1, var3);
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      return this.checkIndex(var1, var2.remaining());
   }

   public ByteBuf getBytes(int var1, byte[] var2) {
      return this.checkIndex(var1, var2.length);
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      return this.checkIndex(var1, var4);
   }

   public char getChar(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public CharSequence getCharSequence(int var1, int var2, Charset var3) {
      this.checkIndex(var1, var2);
      return null;
   }

   public double getDouble(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public float getFloat(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getInt(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getIntLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public long getLong(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public long getLongLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getMedium(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getMediumLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public short getShort(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public short getShortLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public short getUnsignedByte(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public long getUnsignedInt(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public long getUnsignedIntLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getUnsignedMedium(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getUnsignedMediumLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getUnsignedShort(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int getUnsignedShortLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public boolean hasArray() {
      return true;
   }

   public boolean hasMemoryAddress() {
      boolean var1;
      if (EMPTY_BYTE_BUFFER_ADDRESS != 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int hashCode() {
      return 0;
   }

   public int indexOf(int var1, int var2, byte var3) {
      this.checkIndex(var1);
      this.checkIndex(var2);
      return -1;
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      return EMPTY_BYTE_BUFFER;
   }

   public boolean isDirect() {
      return true;
   }

   public boolean isReadOnly() {
      return false;
   }

   public boolean isReadable() {
      return false;
   }

   public boolean isReadable(int var1) {
      return false;
   }

   public boolean isWritable() {
      return false;
   }

   public boolean isWritable(int var1) {
      return false;
   }

   public ByteBuf markReaderIndex() {
      return this;
   }

   public ByteBuf markWriterIndex() {
      return this;
   }

   public int maxCapacity() {
      return 0;
   }

   public int maxWritableBytes() {
      return 0;
   }

   public long memoryAddress() {
      if (this.hasMemoryAddress()) {
         return EMPTY_BYTE_BUFFER_ADDRESS;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public ByteBuffer nioBuffer() {
      return EMPTY_BYTE_BUFFER;
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      this.checkIndex(var1, var2);
      return this.nioBuffer();
   }

   public int nioBufferCount() {
      return 1;
   }

   public ByteBuffer[] nioBuffers() {
      return new ByteBuffer[]{EMPTY_BYTE_BUFFER};
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      this.checkIndex(var1, var2);
      return this.nioBuffers();
   }

   public ByteBuf order(ByteOrder var1) {
      Objects.requireNonNull(var1, "endianness");
      if (var1 == this.order()) {
         return this;
      } else {
         EmptyByteBuf var2 = this.swapped;
         if (var2 != null) {
            return var2;
         } else {
            EmptyByteBuf var3 = new EmptyByteBuf(this.alloc(), var1);
            this.swapped = var3;
            return var3;
         }
      }
   }

   public ByteOrder order() {
      return this.order;
   }

   public boolean readBoolean() {
      throw new IndexOutOfBoundsException();
   }

   public byte readByte() {
      throw new IndexOutOfBoundsException();
   }

   public int readBytes(FileChannel var1, long var2, int var4) {
      this.checkLength(var4);
      return 0;
   }

   public int readBytes(GatheringByteChannel var1, int var2) {
      this.checkLength(var2);
      return 0;
   }

   public ByteBuf readBytes(int var1) {
      return this.checkLength(var1);
   }

   public ByteBuf readBytes(ByteBuf var1) {
      return this.checkLength(var1.writableBytes());
   }

   public ByteBuf readBytes(ByteBuf var1, int var2) {
      return this.checkLength(var2);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return this.checkLength(var3);
   }

   public ByteBuf readBytes(OutputStream var1, int var2) {
      return this.checkLength(var2);
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      return this.checkLength(var1.remaining());
   }

   public ByteBuf readBytes(byte[] var1) {
      return this.checkLength(var1.length);
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      return this.checkLength(var3);
   }

   public char readChar() {
      throw new IndexOutOfBoundsException();
   }

   public CharSequence readCharSequence(int var1, Charset var2) {
      this.checkLength(var1);
      return null;
   }

   public double readDouble() {
      throw new IndexOutOfBoundsException();
   }

   public float readFloat() {
      throw new IndexOutOfBoundsException();
   }

   public int readInt() {
      throw new IndexOutOfBoundsException();
   }

   public int readIntLE() {
      throw new IndexOutOfBoundsException();
   }

   public long readLong() {
      throw new IndexOutOfBoundsException();
   }

   public long readLongLE() {
      throw new IndexOutOfBoundsException();
   }

   public int readMedium() {
      throw new IndexOutOfBoundsException();
   }

   public int readMediumLE() {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf readRetainedSlice(int var1) {
      return this.checkLength(var1);
   }

   public short readShort() {
      throw new IndexOutOfBoundsException();
   }

   public short readShortLE() {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf readSlice(int var1) {
      return this.checkLength(var1);
   }

   public short readUnsignedByte() {
      throw new IndexOutOfBoundsException();
   }

   public long readUnsignedInt() {
      throw new IndexOutOfBoundsException();
   }

   public long readUnsignedIntLE() {
      throw new IndexOutOfBoundsException();
   }

   public int readUnsignedMedium() {
      throw new IndexOutOfBoundsException();
   }

   public int readUnsignedMediumLE() {
      throw new IndexOutOfBoundsException();
   }

   public int readUnsignedShort() {
      throw new IndexOutOfBoundsException();
   }

   public int readUnsignedShortLE() {
      throw new IndexOutOfBoundsException();
   }

   public int readableBytes() {
      return 0;
   }

   public int readerIndex() {
      return 0;
   }

   public ByteBuf readerIndex(int var1) {
      return this.checkIndex(var1);
   }

   public int refCnt() {
      return 1;
   }

   public boolean release() {
      return false;
   }

   public boolean release(int var1) {
      return false;
   }

   public ByteBuf resetReaderIndex() {
      return this;
   }

   public ByteBuf resetWriterIndex() {
      return this;
   }

   public ByteBuf retain() {
      return this;
   }

   public ByteBuf retain(int var1) {
      return this;
   }

   public ByteBuf retainedDuplicate() {
      return this;
   }

   public ByteBuf retainedSlice() {
      return this;
   }

   public ByteBuf retainedSlice(int var1, int var2) {
      return this.checkIndex(var1, var2);
   }

   public ByteBuf setBoolean(int var1, boolean var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setByte(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public int setBytes(int var1, InputStream var2, int var3) {
      this.checkIndex(var1, var3);
      return 0;
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) {
      this.checkIndex(var1, var5);
      return 0;
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) {
      this.checkIndex(var1, var3);
      return 0;
   }

   public ByteBuf setBytes(int var1, ByteBuf var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return this.checkIndex(var1, var3);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.checkIndex(var1, var4);
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      return this.checkIndex(var1, var2.remaining());
   }

   public ByteBuf setBytes(int var1, byte[] var2) {
      return this.checkIndex(var1, var2.length);
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      return this.checkIndex(var1, var4);
   }

   public ByteBuf setChar(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public int setCharSequence(int var1, CharSequence var2, Charset var3) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setDouble(int var1, double var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setFloat(int var1, float var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setIndex(int var1, int var2) {
      this.checkIndex(var1);
      this.checkIndex(var2);
      return this;
   }

   public ByteBuf setInt(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setIntLE(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setLong(int var1, long var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setLongLE(int var1, long var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setMedium(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setMediumLE(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setShort(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setShortLE(int var1, int var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf setZero(int var1, int var2) {
      return this.checkIndex(var1, var2);
   }

   public ByteBuf skipBytes(int var1) {
      return this.checkLength(var1);
   }

   public ByteBuf slice() {
      return this;
   }

   public ByteBuf slice(int var1, int var2) {
      return this.checkIndex(var1, var2);
   }

   public String toString() {
      return this.str;
   }

   public String toString(int var1, int var2, Charset var3) {
      this.checkIndex(var1, var2);
      return this.toString(var3);
   }

   public String toString(Charset var1) {
      return "";
   }

   public ByteBuf touch() {
      return this;
   }

   public ByteBuf touch(Object var1) {
      return this;
   }

   public ByteBuf unwrap() {
      return null;
   }

   public int writableBytes() {
      return 0;
   }

   public ByteBuf writeBoolean(boolean var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeByte(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int writeBytes(InputStream var1, int var2) {
      this.checkLength(var2);
      return 0;
   }

   public int writeBytes(FileChannel var1, long var2, int var4) {
      this.checkLength(var4);
      return 0;
   }

   public int writeBytes(ScatteringByteChannel var1, int var2) {
      this.checkLength(var2);
      return 0;
   }

   public ByteBuf writeBytes(ByteBuf var1) {
      return this.checkLength(var1.readableBytes());
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2) {
      return this.checkLength(var2);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return this.checkLength(var3);
   }

   public ByteBuf writeBytes(ByteBuffer var1) {
      return this.checkLength(var1.remaining());
   }

   public ByteBuf writeBytes(byte[] var1) {
      return this.checkLength(var1.length);
   }

   public ByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return this.checkLength(var3);
   }

   public ByteBuf writeChar(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public int writeCharSequence(CharSequence var1, Charset var2) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeDouble(double var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeFloat(float var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeInt(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeIntLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeLong(long var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeLongLE(long var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeMedium(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeMediumLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeShort(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeShortLE(int var1) {
      throw new IndexOutOfBoundsException();
   }

   public ByteBuf writeZero(int var1) {
      return this.checkLength(var1);
   }

   public int writerIndex() {
      return 0;
   }

   public ByteBuf writerIndex(int var1) {
      return this.checkIndex(var1);
   }
}
