package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Objects;

public class UnpooledDirectByteBuf extends AbstractReferenceCountedByteBuf {
   private final ByteBufAllocator alloc;
   private ByteBuffer buffer;
   private int capacity;
   private boolean doNotFree;
   private ByteBuffer tmpNioBuf;

   public UnpooledDirectByteBuf(ByteBufAllocator var1, int var2, int var3) {
      super(var3);
      Objects.requireNonNull(var1, "alloc");
      StringBuilder var4;
      if (var2 >= 0) {
         if (var3 >= 0) {
            if (var2 <= var3) {
               this.alloc = var1;
               this.setByteBuffer(ByteBuffer.allocateDirect(var2));
            } else {
               throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", var2, var3));
            }
         } else {
            var4 = new StringBuilder();
            var4.append("maxCapacity: ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("initialCapacity: ");
         var4.append(var2);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   protected UnpooledDirectByteBuf(ByteBufAllocator var1, ByteBuffer var2, int var3) {
      super(var3);
      Objects.requireNonNull(var1, "alloc");
      Objects.requireNonNull(var2, "initialBuffer");
      if (var2.isDirect()) {
         if (!var2.isReadOnly()) {
            int var4 = var2.remaining();
            if (var4 <= var3) {
               this.alloc = var1;
               this.doNotFree = true;
               this.setByteBuffer(var2.slice().order(ByteOrder.BIG_ENDIAN));
               this.writerIndex(var4);
            } else {
               throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", var4, var3));
            }
         } else {
            throw new IllegalArgumentException("initialBuffer is a read-only buffer.");
         }
      } else {
         throw new IllegalArgumentException("initialBuffer is not a direct buffer.");
      }
   }

   private int getBytes(int var1, FileChannel var2, long var3, int var5, boolean var6) throws IOException {
      this.ensureAccessible();
      if (var5 == 0) {
         return 0;
      } else {
         ByteBuffer var7;
         if (var6) {
            var7 = this.internalNioBuffer();
         } else {
            var7 = this.buffer.duplicate();
         }

         var7.clear().position(var1).limit(var1 + var5);
         return var2.write(var7, var3);
      }
   }

   private int getBytes(int var1, GatheringByteChannel var2, int var3, boolean var4) throws IOException {
      this.ensureAccessible();
      if (var3 == 0) {
         return 0;
      } else {
         ByteBuffer var5;
         if (var4) {
            var5 = this.internalNioBuffer();
         } else {
            var5 = this.buffer.duplicate();
         }

         var5.clear().position(var1).limit(var1 + var3);
         return var2.write(var5);
      }
   }

   private void getBytes(int var1, OutputStream var2, int var3, boolean var4) throws IOException {
      this.ensureAccessible();
      if (var3 != 0) {
         ByteBufAllocator var6 = this.alloc();
         ByteBuffer var5;
         if (var4) {
            var5 = this.internalNioBuffer();
         } else {
            var5 = this.buffer.duplicate();
         }

         ByteBufUtil.readBytes(var6, var5, var1, var3, var2);
      }
   }

   private void getBytes(int var1, ByteBuffer var2, boolean var3) {
      this.checkIndex(var1, var2.remaining());
      ByteBuffer var4;
      if (var3) {
         var4 = this.internalNioBuffer();
      } else {
         var4 = this.buffer.duplicate();
      }

      var4.clear().position(var1).limit(var1 + var2.remaining());
      var2.put(var4);
   }

   private void getBytes(int var1, byte[] var2, int var3, int var4, boolean var5) {
      this.checkDstIndex(var1, var4, var3, var2.length);
      ByteBuffer var6;
      if (var5) {
         var6 = this.internalNioBuffer();
      } else {
         var6 = this.buffer.duplicate();
      }

      var6.clear().position(var1).limit(var1 + var4);
      var6.get(var2, var3, var4);
   }

   private ByteBuffer internalNioBuffer() {
      ByteBuffer var2 = this.tmpNioBuf;
      ByteBuffer var1 = var2;
      if (var2 == null) {
         var1 = this.buffer.duplicate();
         this.tmpNioBuf = var1;
      }

      return var1;
   }

   private void setByteBuffer(ByteBuffer var1) {
      ByteBuffer var2 = this.buffer;
      if (var2 != null) {
         if (this.doNotFree) {
            this.doNotFree = false;
         } else {
            this.freeDirect(var2);
         }
      }

      this.buffer = var1;
      this.tmpNioBuf = null;
      this.capacity = var1.remaining();
   }

   protected byte _getByte(int var1) {
      return this.buffer.get(var1);
   }

   protected int _getInt(int var1) {
      return this.buffer.getInt(var1);
   }

   protected int _getIntLE(int var1) {
      return ByteBufUtil.swapInt(this.buffer.getInt(var1));
   }

   protected long _getLong(int var1) {
      return this.buffer.getLong(var1);
   }

   protected long _getLongLE(int var1) {
      return ByteBufUtil.swapLong(this.buffer.getLong(var1));
   }

   protected short _getShort(int var1) {
      return this.buffer.getShort(var1);
   }

   protected short _getShortLE(int var1) {
      return ByteBufUtil.swapShort(this.buffer.getShort(var1));
   }

   protected int _getUnsignedMedium(int var1) {
      byte var3 = this.getByte(var1);
      byte var2 = this.getByte(var1 + 1);
      return this.getByte(var1 + 2) & 255 | (var3 & 255) << 16 | (var2 & 255) << 8;
   }

   protected int _getUnsignedMediumLE(int var1) {
      byte var2 = this.getByte(var1);
      byte var3 = this.getByte(var1 + 1);
      return (this.getByte(var1 + 2) & 255) << 16 | var2 & 255 | (var3 & 255) << 8;
   }

   protected void _setByte(int var1, int var2) {
      this.buffer.put(var1, (byte)var2);
   }

   protected void _setInt(int var1, int var2) {
      this.buffer.putInt(var1, var2);
   }

   protected void _setIntLE(int var1, int var2) {
      this.buffer.putInt(var1, ByteBufUtil.swapInt(var2));
   }

   protected void _setLong(int var1, long var2) {
      this.buffer.putLong(var1, var2);
   }

   protected void _setLongLE(int var1, long var2) {
      this.buffer.putLong(var1, ByteBufUtil.swapLong(var2));
   }

   protected void _setMedium(int var1, int var2) {
      this.setByte(var1, (byte)(var2 >>> 16));
      this.setByte(var1 + 1, (byte)(var2 >>> 8));
      this.setByte(var1 + 2, (byte)var2);
   }

   protected void _setMediumLE(int var1, int var2) {
      this.setByte(var1, (byte)var2);
      this.setByte(var1 + 1, (byte)(var2 >>> 8));
      this.setByte(var1 + 2, (byte)(var2 >>> 16));
   }

   protected void _setShort(int var1, int var2) {
      this.buffer.putShort(var1, (short)var2);
   }

   protected void _setShortLE(int var1, int var2) {
      this.buffer.putShort(var1, ByteBufUtil.swapShort((short)var2));
   }

   public ByteBufAllocator alloc() {
      return this.alloc;
   }

   protected ByteBuffer allocateDirect(int var1) {
      return ByteBuffer.allocateDirect(var1);
   }

   public byte[] array() {
      throw new UnsupportedOperationException("direct buffer");
   }

   public int arrayOffset() {
      throw new UnsupportedOperationException("direct buffer");
   }

   public int capacity() {
      return this.capacity;
   }

   public ByteBuf capacity(int var1) {
      this.checkNewCapacity(var1);
      int var3 = this.readerIndex();
      int var2 = this.writerIndex();
      int var4 = this.capacity;
      ByteBuffer var5;
      ByteBuffer var6;
      if (var1 > var4) {
         var5 = this.buffer;
         var6 = this.allocateDirect(var1);
         var5.position(0).limit(var5.capacity());
         var6.position(0).limit(var5.capacity());
         var6.put(var5);
         var6.clear();
         this.setByteBuffer(var6);
      } else if (var1 < var4) {
         var6 = this.buffer;
         var5 = this.allocateDirect(var1);
         if (var3 < var1) {
            if (var2 > var1) {
               this.writerIndex(var1);
            } else {
               var1 = var2;
            }

            var6.position(var3).limit(var1);
            var5.position(var3).limit(var1);
            var5.put(var6);
            var5.clear();
         } else {
            this.setIndex(var1, var1);
         }

         this.setByteBuffer(var5);
      }

      return this;
   }

   public ByteBuf copy(int var1, int var2) {
      this.ensureAccessible();

      ByteBuffer var5;
      try {
         var5 = (ByteBuffer)this.buffer.duplicate().clear().position(var1).limit(var1 + var2);
      } catch (IllegalArgumentException var4) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Too many bytes to read - Need ");
         var3.append(var1 + var2);
         throw new IndexOutOfBoundsException(var3.toString());
      }

      return this.alloc().directBuffer(var2, this.maxCapacity()).writeBytes(var5);
   }

   protected void deallocate() {
      ByteBuffer var1 = this.buffer;
      if (var1 != null) {
         this.buffer = null;
         if (!this.doNotFree) {
            this.freeDirect(var1);
         }

      }
   }

   protected void freeDirect(ByteBuffer var1) {
      PlatformDependent.freeDirectBuffer(var1);
   }

   public byte getByte(int var1) {
      this.ensureAccessible();
      return this._getByte(var1);
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      return this.getBytes(var1, var2, var3, var5, false);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      return this.getBytes(var1, var2, var3, false);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkDstIndex(var1, var4, var3, var2.capacity());
      if (var2.hasArray()) {
         this.getBytes(var1, var2.array(), var2.arrayOffset() + var3, var4);
      } else if (var2.nioBufferCount() > 0) {
         ByteBuffer[] var6 = var2.nioBuffers(var3, var4);
         var4 = var6.length;

         for(var3 = 0; var3 < var4; ++var3) {
            ByteBuffer var7 = var6[var3];
            int var5 = var7.remaining();
            this.getBytes(var1, var7);
            var1 += var5;
         }
      } else {
         var2.setBytes(var3, (ByteBuf)this, var1, var4);
      }

      return this;
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      this.getBytes(var1, var2, var3, false);
      return this;
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      this.getBytes(var1, var2, false);
      return this;
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      this.getBytes(var1, var2, var3, var4, false);
      return this;
   }

   public int getInt(int var1) {
      this.ensureAccessible();
      return this._getInt(var1);
   }

   public long getLong(int var1) {
      this.ensureAccessible();
      return this._getLong(var1);
   }

   public short getShort(int var1) {
      this.ensureAccessible();
      return this._getShort(var1);
   }

   public int getUnsignedMedium(int var1) {
      this.ensureAccessible();
      return this._getUnsignedMedium(var1);
   }

   public boolean hasArray() {
      return false;
   }

   public boolean hasMemoryAddress() {
      return false;
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      this.checkIndex(var1, var2);
      return (ByteBuffer)this.internalNioBuffer().clear().position(var1).limit(var1 + var2);
   }

   public boolean isDirect() {
      return true;
   }

   public long memoryAddress() {
      throw new UnsupportedOperationException();
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      this.checkIndex(var1, var2);
      return ((ByteBuffer)this.buffer.duplicate().position(var1).limit(var1 + var2)).slice();
   }

   public int nioBufferCount() {
      return 1;
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      return new ByteBuffer[]{this.nioBuffer(var1, var2)};
   }

   public ByteOrder order() {
      return ByteOrder.BIG_ENDIAN;
   }

   public int readBytes(FileChannel var1, long var2, int var4) throws IOException {
      this.checkReadableBytes(var4);
      var4 = this.getBytes(this.readerIndex, var1, var2, var4, true);
      this.readerIndex += var4;
      return var4;
   }

   public int readBytes(GatheringByteChannel var1, int var2) throws IOException {
      this.checkReadableBytes(var2);
      var2 = this.getBytes(this.readerIndex, var1, var2, true);
      this.readerIndex += var2;
      return var2;
   }

   public ByteBuf readBytes(OutputStream var1, int var2) throws IOException {
      this.checkReadableBytes(var2);
      this.getBytes(this.readerIndex, var1, var2, true);
      this.readerIndex += var2;
      return this;
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      int var2 = var1.remaining();
      this.checkReadableBytes(var2);
      this.getBytes(this.readerIndex, var1, true);
      this.readerIndex += var2;
      return this;
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      this.checkReadableBytes(var3);
      this.getBytes(this.readerIndex, var1, var2, var3, true);
      this.readerIndex += var3;
      return this;
   }

   public ByteBuf setByte(int var1, int var2) {
      this.ensureAccessible();
      this._setByte(var1, var2);
      return this;
   }

   public int setBytes(int var1, InputStream var2, int var3) throws IOException {
      this.ensureAccessible();
      if (this.buffer.hasArray()) {
         return var2.read(this.buffer.array(), this.buffer.arrayOffset() + var1, var3);
      } else {
         byte[] var4 = new byte[var3];
         var3 = var2.read(var4);
         if (var3 <= 0) {
            return var3;
         } else {
            ByteBuffer var5 = this.internalNioBuffer();
            var5.clear().position(var1);
            var5.put(var4, 0, var3);
            return var3;
         }
      }
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      this.ensureAccessible();
      this.internalNioBuffer().clear().position(var1).limit(var1 + var5);

      try {
         var1 = var2.read(this.tmpNioBuf, var3);
         return var1;
      } catch (ClosedChannelException var6) {
         return -1;
      }
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) throws IOException {
      this.ensureAccessible();
      this.internalNioBuffer().clear().position(var1).limit(var1 + var3);

      try {
         var1 = var2.read(this.tmpNioBuf);
         return var1;
      } catch (ClosedChannelException var4) {
         return -1;
      }
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkSrcIndex(var1, var4, var3, var2.capacity());
      if (var2.nioBufferCount() > 0) {
         ByteBuffer[] var6 = var2.nioBuffers(var3, var4);
         var4 = var6.length;

         for(var3 = 0; var3 < var4; ++var3) {
            ByteBuffer var7 = var6[var3];
            int var5 = var7.remaining();
            this.setBytes(var1, var7);
            var1 += var5;
         }
      } else {
         var2.getBytes(var3, (ByteBuf)this, var1, var4);
      }

      return this;
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      this.ensureAccessible();
      ByteBuffer var4 = this.internalNioBuffer();
      ByteBuffer var3 = var2;
      if (var2 == var4) {
         var3 = var2.duplicate();
      }

      var4.clear().position(var1).limit(var1 + var3.remaining());
      var4.put(var3);
      return this;
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkSrcIndex(var1, var4, var3, var2.length);
      ByteBuffer var5 = this.internalNioBuffer();
      var5.clear().position(var1).limit(var1 + var4);
      var5.put(var2, var3, var4);
      return this;
   }

   public ByteBuf setInt(int var1, int var2) {
      this.ensureAccessible();
      this._setInt(var1, var2);
      return this;
   }

   public ByteBuf setLong(int var1, long var2) {
      this.ensureAccessible();
      this._setLong(var1, var2);
      return this;
   }

   public ByteBuf setMedium(int var1, int var2) {
      this.ensureAccessible();
      this._setMedium(var1, var2);
      return this;
   }

   public ByteBuf setShort(int var1, int var2) {
      this.ensureAccessible();
      this._setShort(var1, var2);
      return this;
   }

   public ByteBuf unwrap() {
      return null;
   }
}
