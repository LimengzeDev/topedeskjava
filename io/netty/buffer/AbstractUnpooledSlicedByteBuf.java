package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.internal.MathUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

abstract class AbstractUnpooledSlicedByteBuf extends AbstractDerivedByteBuf {
   private final int adjustment;
   private final ByteBuf buffer;

   AbstractUnpooledSlicedByteBuf(ByteBuf var1, int var2, int var3) {
      super(var3);
      checkSliceOutOfBounds(var2, var3, var1);
      if (var1 instanceof AbstractUnpooledSlicedByteBuf) {
         AbstractUnpooledSlicedByteBuf var4 = (AbstractUnpooledSlicedByteBuf)var1;
         this.buffer = var4.buffer;
         this.adjustment = var4.adjustment + var2;
      } else if (var1 instanceof DuplicatedByteBuf) {
         this.buffer = var1.unwrap();
         this.adjustment = var2;
      } else {
         this.buffer = var1;
         this.adjustment = var2;
      }

      this.initLength(var3);
      this.writerIndex(var3);
   }

   static void checkSliceOutOfBounds(int var0, int var1, ByteBuf var2) {
      if (MathUtil.isOutOfBounds(var0, var1, var2.capacity())) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(".slice(");
         var3.append(var0);
         var3.append(", ");
         var3.append(var1);
         var3.append(')');
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   protected byte _getByte(int var1) {
      return this.unwrap().getByte(this.idx(var1));
   }

   protected int _getInt(int var1) {
      return this.unwrap().getInt(this.idx(var1));
   }

   protected int _getIntLE(int var1) {
      return this.unwrap().getIntLE(this.idx(var1));
   }

   protected long _getLong(int var1) {
      return this.unwrap().getLong(this.idx(var1));
   }

   protected long _getLongLE(int var1) {
      return this.unwrap().getLongLE(this.idx(var1));
   }

   protected short _getShort(int var1) {
      return this.unwrap().getShort(this.idx(var1));
   }

   protected short _getShortLE(int var1) {
      return this.unwrap().getShortLE(this.idx(var1));
   }

   protected int _getUnsignedMedium(int var1) {
      return this.unwrap().getUnsignedMedium(this.idx(var1));
   }

   protected int _getUnsignedMediumLE(int var1) {
      return this.unwrap().getUnsignedMediumLE(this.idx(var1));
   }

   protected void _setByte(int var1, int var2) {
      this.unwrap().setByte(this.idx(var1), var2);
   }

   protected void _setInt(int var1, int var2) {
      this.unwrap().setInt(this.idx(var1), var2);
   }

   protected void _setIntLE(int var1, int var2) {
      this.unwrap().setIntLE(this.idx(var1), var2);
   }

   protected void _setLong(int var1, long var2) {
      this.unwrap().setLong(this.idx(var1), var2);
   }

   protected void _setLongLE(int var1, long var2) {
      this.unwrap().setLongLE(this.idx(var1), var2);
   }

   protected void _setMedium(int var1, int var2) {
      this.unwrap().setMedium(this.idx(var1), var2);
   }

   protected void _setMediumLE(int var1, int var2) {
      this.unwrap().setMediumLE(this.idx(var1), var2);
   }

   protected void _setShort(int var1, int var2) {
      this.unwrap().setShort(this.idx(var1), var2);
   }

   protected void _setShortLE(int var1, int var2) {
      this.unwrap().setShortLE(this.idx(var1), var2);
   }

   public ByteBufAllocator alloc() {
      return this.unwrap().alloc();
   }

   public byte[] array() {
      return this.unwrap().array();
   }

   public int arrayOffset() {
      return this.idx(this.unwrap().arrayOffset());
   }

   public ByteBuf capacity(int var1) {
      throw new UnsupportedOperationException("sliced buffer");
   }

   public ByteBuf copy(int var1, int var2) {
      this.checkIndex0(var1, var2);
      return this.unwrap().copy(this.idx(var1), var2);
   }

   public ByteBuf duplicate() {
      return this.unwrap().duplicate().setIndex(this.idx(this.readerIndex()), this.idx(this.writerIndex()));
   }

   public int forEachByte(int var1, int var2, ByteProcessor var3) {
      this.checkIndex0(var1, var2);
      var2 = this.unwrap().forEachByte(this.idx(var1), var2, var3);
      var1 = this.adjustment;
      return var2 >= var1 ? var2 - var1 : -1;
   }

   public int forEachByteDesc(int var1, int var2, ByteProcessor var3) {
      this.checkIndex0(var1, var2);
      var1 = this.unwrap().forEachByteDesc(this.idx(var1), var2, var3);
      var2 = this.adjustment;
      return var1 >= var2 ? var1 - var2 : -1;
   }

   public byte getByte(int var1) {
      this.checkIndex0(var1, 1);
      return this.unwrap().getByte(this.idx(var1));
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      this.checkIndex0(var1, var5);
      return this.unwrap().getBytes(this.idx(var1), var2, var3, var5);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      this.checkIndex0(var1, var3);
      return this.unwrap().getBytes(this.idx(var1), var2, var3);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkIndex0(var1, var4);
      this.unwrap().getBytes(this.idx(var1), var2, var3, var4);
      return this;
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      this.checkIndex0(var1, var3);
      this.unwrap().getBytes(this.idx(var1), var2, var3);
      return this;
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      this.checkIndex0(var1, var2.remaining());
      this.unwrap().getBytes(this.idx(var1), var2);
      return this;
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkIndex0(var1, var4);
      this.unwrap().getBytes(this.idx(var1), var2, var3, var4);
      return this;
   }

   public CharSequence getCharSequence(int var1, int var2, Charset var3) {
      this.checkIndex0(var1, var2);
      return this.unwrap().getCharSequence(this.idx(var1), var2, var3);
   }

   public int getInt(int var1) {
      this.checkIndex0(var1, 4);
      return this.unwrap().getInt(this.idx(var1));
   }

   public int getIntLE(int var1) {
      this.checkIndex0(var1, 4);
      return this.unwrap().getIntLE(this.idx(var1));
   }

   public long getLong(int var1) {
      this.checkIndex0(var1, 8);
      return this.unwrap().getLong(this.idx(var1));
   }

   public long getLongLE(int var1) {
      this.checkIndex0(var1, 8);
      return this.unwrap().getLongLE(this.idx(var1));
   }

   public short getShort(int var1) {
      this.checkIndex0(var1, 2);
      return this.unwrap().getShort(this.idx(var1));
   }

   public short getShortLE(int var1) {
      this.checkIndex0(var1, 2);
      return this.unwrap().getShortLE(this.idx(var1));
   }

   public int getUnsignedMedium(int var1) {
      this.checkIndex0(var1, 3);
      return this.unwrap().getUnsignedMedium(this.idx(var1));
   }

   public int getUnsignedMediumLE(int var1) {
      this.checkIndex0(var1, 3);
      return this.unwrap().getUnsignedMediumLE(this.idx(var1));
   }

   public boolean hasArray() {
      return this.unwrap().hasArray();
   }

   public boolean hasMemoryAddress() {
      return this.unwrap().hasMemoryAddress();
   }

   final int idx(int var1) {
      return var1 + this.adjustment;
   }

   void initLength(int var1) {
   }

   public boolean isDirect() {
      return this.unwrap().isDirect();
   }

   int length() {
      return this.capacity();
   }

   public long memoryAddress() {
      return this.unwrap().memoryAddress() + (long)this.adjustment;
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      this.checkIndex0(var1, var2);
      return this.unwrap().nioBuffer(this.idx(var1), var2);
   }

   public int nioBufferCount() {
      return this.unwrap().nioBufferCount();
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      this.checkIndex0(var1, var2);
      return this.unwrap().nioBuffers(this.idx(var1), var2);
   }

   @Deprecated
   public ByteOrder order() {
      return this.unwrap().order();
   }

   public ByteBuf setByte(int var1, int var2) {
      this.checkIndex0(var1, 1);
      this.unwrap().setByte(this.idx(var1), var2);
      return this;
   }

   public int setBytes(int var1, InputStream var2, int var3) throws IOException {
      this.checkIndex0(var1, var3);
      return this.unwrap().setBytes(this.idx(var1), var2, var3);
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      this.checkIndex0(var1, var5);
      return this.unwrap().setBytes(this.idx(var1), var2, var3, var5);
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) throws IOException {
      this.checkIndex0(var1, var3);
      return this.unwrap().setBytes(this.idx(var1), var2, var3);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkIndex0(var1, var4);
      this.unwrap().setBytes(this.idx(var1), var2, var3, var4);
      return this;
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      this.checkIndex0(var1, var2.remaining());
      this.unwrap().setBytes(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkIndex0(var1, var4);
      this.unwrap().setBytes(this.idx(var1), var2, var3, var4);
      return this;
   }

   public ByteBuf setInt(int var1, int var2) {
      this.checkIndex0(var1, 4);
      this.unwrap().setInt(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setIntLE(int var1, int var2) {
      this.checkIndex0(var1, 4);
      this.unwrap().setIntLE(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setLong(int var1, long var2) {
      this.checkIndex0(var1, 8);
      this.unwrap().setLong(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setLongLE(int var1, long var2) {
      this.checkIndex0(var1, 8);
      this.unwrap().setLongLE(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setMedium(int var1, int var2) {
      this.checkIndex0(var1, 3);
      this.unwrap().setMedium(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setMediumLE(int var1, int var2) {
      this.checkIndex0(var1, 3);
      this.unwrap().setMediumLE(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setShort(int var1, int var2) {
      this.checkIndex0(var1, 2);
      this.unwrap().setShort(this.idx(var1), var2);
      return this;
   }

   public ByteBuf setShortLE(int var1, int var2) {
      this.checkIndex0(var1, 2);
      this.unwrap().setShortLE(this.idx(var1), var2);
      return this;
   }

   public ByteBuf slice(int var1, int var2) {
      this.checkIndex0(var1, var2);
      return this.unwrap().slice(this.idx(var1), var2);
   }

   public ByteBuf unwrap() {
      return this.buffer;
   }
}
