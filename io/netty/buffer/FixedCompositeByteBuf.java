package io.netty.buffer;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;

final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
   private static final ByteBuf[] EMPTY;
   private final ByteBufAllocator allocator;
   private final Object[] buffers;
   private final int capacity;
   private final boolean direct;
   private final int nioBufferCount;
   private final ByteOrder order;

   static {
      EMPTY = new ByteBuf[]{Unpooled.EMPTY_BUFFER};
   }

   FixedCompositeByteBuf(ByteBufAllocator var1, ByteBuf... var2) {
      super(Integer.MAX_VALUE);
      int var3 = var2.length;
      int var5 = 1;
      if (var3 == 0) {
         this.buffers = EMPTY;
         this.order = ByteOrder.BIG_ENDIAN;
         this.nioBufferCount = 1;
         this.capacity = 0;
         this.direct = false;
      } else {
         ByteBuf var8 = var2[0];
         Object[] var7 = new Object[var2.length];
         this.buffers = var7;
         var7[0] = var8;
         int var4 = var8.nioBufferCount();
         var3 = var8.readableBytes();
         this.order = var8.order();

         boolean var6;
         for(var6 = true; var5 < var2.length; ++var5) {
            ByteBuf var9 = var2[var5];
            if (var2[var5].order() != this.order) {
               throw new IllegalArgumentException("All ByteBufs need to have same ByteOrder");
            }

            var4 += var9.nioBufferCount();
            var3 += var9.readableBytes();
            if (!var9.isDirect()) {
               var6 = false;
            }

            this.buffers[var5] = var9;
         }

         this.nioBufferCount = var4;
         this.capacity = var3;
         this.direct = var6;
      }

      this.setIndex(0, this.capacity());
      this.allocator = var1;
   }

   private ByteBuf buffer(int var1) {
      Object var2 = this.buffers[var1];
      return var2 instanceof ByteBuf ? (ByteBuf)var2 : ((Component)var2).buf;
   }

   private Component findComponent(int var1) {
      int var3 = 0;
      int var2 = 0;

      while(true) {
         Object[] var6 = this.buffers;
         if (var3 >= var6.length) {
            throw new IllegalStateException();
         }

         Component var5 = null;
         Object var7 = var6[var3];
         boolean var4;
         ByteBuf var8;
         if (var7 instanceof ByteBuf) {
            var8 = (ByteBuf)var7;
            var4 = true;
         } else {
            var5 = (Component)var7;
            var8 = var5.buf;
            var4 = false;
         }

         var2 += var8.readableBytes();
         if (var1 < var2) {
            if (var4) {
               var5 = new Component(var3, var2 - var8.readableBytes(), var8);
               this.buffers[var3] = var5;
            }

            return var5;
         }

         ++var3;
      }
   }

   protected byte _getByte(int var1) {
      Component var2 = this.findComponent(var1);
      return var2.buf.getByte(var1 - var2.offset);
   }

   protected int _getInt(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         return var3.buf.getInt(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShort(var1);
            return this._getShort(var1 + 2) & '\uffff' | (var2 & '\uffff') << 16;
         } else {
            var2 = this._getShort(var1);
            return (this._getShort(var1 + 2) & '\uffff') << 16 | var2 & '\uffff';
         }
      }
   }

   protected int _getIntLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         return var3.buf.getIntLE(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShortLE(var1);
            return (this._getShortLE(var1 + 2) & '\uffff') << 16 | var2 & '\uffff';
         } else {
            var2 = this._getShortLE(var1);
            return this._getShortLE(var1 + 2) & '\uffff' | (var2 & '\uffff') << 16;
         }
      }
   }

   protected long _getLong(int var1) {
      Component var2 = this.findComponent(var1);
      if (var1 + 8 <= var2.endOffset) {
         return var2.buf.getLong(var1 - var2.offset);
      } else {
         return this.order() == ByteOrder.BIG_ENDIAN ? ((long)this._getInt(var1) & 4294967295L) << 32 | (long)this._getInt(var1 + 4) & 4294967295L : (long)this._getInt(var1) & 4294967295L | (4294967295L & (long)this._getInt(var1 + 4)) << 32;
      }
   }

   protected long _getLongLE(int var1) {
      Component var2 = this.findComponent(var1);
      if (var1 + 8 <= var2.endOffset) {
         return var2.buf.getLongLE(var1 - var2.offset);
      } else {
         return this.order() == ByteOrder.BIG_ENDIAN ? (long)this._getIntLE(var1) & 4294967295L | (4294967295L & (long)this._getIntLE(var1 + 4)) << 32 : ((long)this._getIntLE(var1) & 4294967295L) << 32 | (long)this._getIntLE(var1 + 4) & 4294967295L;
      }
   }

   protected short _getShort(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         return var3.buf.getShort(var1 - var3.offset);
      } else {
         byte var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getByte(var1);
            return (short)(this._getByte(var1 + 1) & 255 | (var2 & 255) << 8);
         } else {
            var2 = this._getByte(var1);
            return (short)((this._getByte(var1 + 1) & 255) << 8 | var2 & 255);
         }
      }
   }

   protected short _getShortLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         return var3.buf.getShortLE(var1 - var3.offset);
      } else {
         byte var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getByte(var1);
            return (short)((this._getByte(var1 + 1) & 255) << 8 | var2 & 255);
         } else {
            var2 = this._getByte(var1);
            return (short)(this._getByte(var1 + 1) & 255 | (var2 & 255) << 8);
         }
      }
   }

   protected int _getUnsignedMedium(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         return var3.buf.getUnsignedMedium(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShort(var1);
            return this._getByte(var1 + 2) & 255 | (var2 & '\uffff') << 8;
         } else {
            var2 = this._getShort(var1);
            return (this._getByte(var1 + 2) & 255) << 16 | var2 & '\uffff';
         }
      }
   }

   protected int _getUnsignedMediumLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         return var3.buf.getUnsignedMediumLE(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShortLE(var1);
            return (this._getByte(var1 + 2) & 255) << 16 | var2 & '\uffff';
         } else {
            var2 = this._getShortLE(var1);
            return this._getByte(var1 + 2) & 255 | (var2 & '\uffff') << 8;
         }
      }
   }

   protected void _setByte(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setInt(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setIntLE(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setLong(int var1, long var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setLongLE(int var1, long var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setMedium(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setMediumLE(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setShort(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   protected void _setShortLE(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   public ByteBufAllocator alloc() {
      return this.allocator;
   }

   public byte[] array() {
      int var1 = this.buffers.length;
      if (var1 != 0) {
         if (var1 == 1) {
            return this.buffer(0).array();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return EmptyArrays.EMPTY_BYTES;
      }
   }

   public int arrayOffset() {
      int var1 = this.buffers.length;
      if (var1 != 0) {
         if (var1 == 1) {
            return this.buffer(0).arrayOffset();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return 0;
      }
   }

   public int capacity() {
      return this.capacity;
   }

   public ByteBuf capacity(int var1) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf copy(int var1, int var2) {
      this.checkIndex(var1, var2);
      ByteBuf var3 = this.alloc().buffer(var2);

      try {
         var3.writeBytes((ByteBuf)this, var1, var2);
         return var3;
      } finally {
         var3.release();
      }
   }

   protected void deallocate() {
      for(int var1 = 0; var1 < this.buffers.length; ++var1) {
         this.buffer(var1).release();
      }

   }

   public ByteBuf discardReadBytes() {
      throw new ReadOnlyBufferException();
   }

   public byte getByte(int var1) {
      return this._getByte(var1);
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      if (this.nioBufferCount() == 1) {
         return var2.write(this.internalNioBuffer(var1, var5), var3);
      } else {
         long var6 = 0L;
         ByteBuffer[] var8 = this.nioBuffers(var1, var5);
         var5 = var8.length;

         for(var1 = 0; var1 < var5; ++var1) {
            var6 += (long)var2.write(var8[var1], var3 + var6);
         }

         return var6 > 2147483647L ? Integer.MAX_VALUE : (int)var6;
      }
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      if (this.nioBufferCount() == 1) {
         return var2.write(this.internalNioBuffer(var1, var3));
      } else {
         long var4 = var2.write(this.nioBuffers(var1, var3));
         return var4 > 2147483647L ? Integer.MAX_VALUE : (int)var4;
      }
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkDstIndex(var1, var4, var3, var2.capacity());
      if (var4 == 0) {
         return this;
      } else {
         Component var9 = this.findComponent(var1);
         int var6 = var9.index;
         int var7 = var9.offset;
         ByteBuf var10 = var9.buf;
         int var5 = var1;
         var1 = var7;

         while(true) {
            var7 = var10.readableBytes();
            int var8 = var5 - var1;
            var7 = Math.min(var4, var7 - var8);
            var10.getBytes(var8, var2, var3, var7);
            var5 += var7;
            var3 += var7;
            var4 -= var7;
            var1 += var10.readableBytes();
            if (var4 <= 0) {
               return this;
            }

            ++var6;
            var10 = this.buffer(var6);
         }
      }
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      this.checkIndex(var1, var3);
      if (var3 == 0) {
         return this;
      } else {
         Component var8 = this.findComponent(var1);
         int var6 = var8.index;
         int var5 = var8.offset;
         ByteBuf var9 = var8.buf;
         int var4 = var1;
         var1 = var6;

         while(true) {
            int var7 = var9.readableBytes();
            var6 = var4 - var5;
            var7 = Math.min(var3, var7 - var6);
            var9.getBytes(var6, var2, var7);
            var4 += var7;
            var3 -= var7;
            var5 += var9.readableBytes();
            if (var3 <= 0) {
               return this;
            }

            ++var1;
            var9 = this.buffer(var1);
         }
      }
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      int var7 = var2.limit();
      int var4 = var2.remaining();
      this.checkIndex(var1, var4);
      if (var4 == 0) {
         return this;
      } else {
         Throwable var10000;
         label305: {
            int var3;
            int var6;
            ByteBuf var40;
            boolean var10001;
            try {
               Component var9 = this.findComponent(var1);
               var3 = var9.index;
               var6 = var9.offset;
               var40 = var9.buf;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               break label305;
            }

            int var5 = var1;
            var1 = var6;

            while(true) {
               try {
                  var6 = var40.readableBytes();
               } catch (Throwable var38) {
                  var10000 = var38;
                  var10001 = false;
                  break;
               }

               int var8 = var5 - var1;

               try {
                  var6 = Math.min(var4, var6 - var8);
                  var2.limit(var2.position() + var6);
                  var40.getBytes(var8, var2);
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break;
               }

               var5 += var6;
               var4 -= var6;

               try {
                  var6 = var40.readableBytes();
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break;
               }

               var1 += var6;
               if (var4 <= 0) {
                  var2.limit(var7);
                  return this;
               }

               ++var3;

               try {
                  var40 = this.buffer(var3);
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var41 = var10000;
         var2.limit(var7);
         throw var41;
      }
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkDstIndex(var1, var4, var3, var2.length);
      if (var4 == 0) {
         return this;
      } else {
         Component var9 = this.findComponent(var1);
         int var5 = var9.index;
         int var7 = var9.offset;
         ByteBuf var10 = var9.buf;
         int var6 = var1;
         var1 = var7;

         while(true) {
            var7 = var10.readableBytes();
            int var8 = var6 - var1;
            var7 = Math.min(var4, var7 - var8);
            var10.getBytes(var8, var2, var3, var7);
            var6 += var7;
            var3 += var7;
            var4 -= var7;
            var1 += var10.readableBytes();
            if (var4 <= 0) {
               return this;
            }

            ++var5;
            var10 = this.buffer(var5);
         }
      }
   }

   public boolean hasArray() {
      int var1 = this.buffers.length;
      if (var1 != 0) {
         return var1 != 1 ? false : this.buffer(0).hasArray();
      } else {
         return true;
      }
   }

   public boolean hasMemoryAddress() {
      int var1 = this.buffers.length;
      if (var1 != 0) {
         return var1 != 1 ? false : this.buffer(0).hasMemoryAddress();
      } else {
         return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
      }
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      if (this.buffers.length == 1) {
         return this.buffer(0).internalNioBuffer(var1, var2);
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public boolean isDirect() {
      return this.direct;
   }

   public boolean isWritable() {
      return false;
   }

   public boolean isWritable(int var1) {
      return false;
   }

   public int maxCapacity() {
      return this.capacity;
   }

   public long memoryAddress() {
      int var1 = this.buffers.length;
      if (var1 != 0) {
         if (var1 == 1) {
            return this.buffer(0).memoryAddress();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return Unpooled.EMPTY_BUFFER.memoryAddress();
      }
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      this.checkIndex(var1, var2);
      int var4 = this.buffers.length;
      byte var3 = 0;
      if (var4 == 1) {
         ByteBuf var5 = this.buffer(0);
         if (var5.nioBufferCount() == 1) {
            return var5.nioBuffer(var1, var2);
         }
      }

      ByteBuffer var7 = ByteBuffer.allocate(var2).order(this.order());
      ByteBuffer[] var6 = this.nioBuffers(var1, var2);

      for(var1 = var3; var1 < var6.length; ++var1) {
         var7.put(var6[var1]);
      }

      var7.flip();
      return var7;
   }

   public int nioBufferCount() {
      return this.nioBufferCount;
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      this.checkIndex(var1, var2);
      if (var2 == 0) {
         return EmptyArrays.EMPTY_BYTE_BUFFERS;
      } else {
         RecyclableArrayList var9 = RecyclableArrayList.newInstance(this.buffers.length);

         Throwable var10000;
         label730: {
            int var3;
            int var5;
            boolean var10001;
            ByteBuf var100;
            try {
               Component var8 = this.findComponent(var1);
               var3 = var8.index;
               var5 = var8.offset;
               var100 = var8.buf;
            } catch (Throwable var99) {
               var10000 = var99;
               var10001 = false;
               break label730;
            }

            int var4 = var1;
            var1 = var5;

            while(true) {
               int var6;
               try {
                  var6 = var100.readableBytes();
               } catch (Throwable var97) {
                  var10000 = var97;
                  var10001 = false;
                  break;
               }

               var5 = var4 - var1;

               int var7;
               try {
                  var6 = Math.min(var2, var6 - var5);
                  var7 = var100.nioBufferCount();
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break;
               }

               if (var7 == 0) {
                  try {
                     UnsupportedOperationException var103 = new UnsupportedOperationException();
                     throw var103;
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break;
                  }
               }

               if (var7 != 1) {
                  try {
                     Collections.addAll(var9, var100.nioBuffers(var5, var6));
                  } catch (Throwable var95) {
                     var10000 = var95;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var9.add(var100.nioBuffer(var5, var6));
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break;
                  }
               }

               var4 += var6;
               var2 -= var6;

               try {
                  var1 += var100.readableBytes();
               } catch (Throwable var93) {
                  var10000 = var93;
                  var10001 = false;
                  break;
               }

               if (var2 <= 0) {
                  ByteBuffer[] var101;
                  try {
                     var101 = (ByteBuffer[])var9.toArray(new ByteBuffer[var9.size()]);
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break;
                  }

                  var9.recycle();
                  return var101;
               }

               ++var3;

               try {
                  var100 = this.buffer(var3);
               } catch (Throwable var98) {
                  var10000 = var98;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var102 = var10000;
         var9.recycle();
         throw var102;
      }
   }

   public ByteOrder order() {
      return this.order;
   }

   public ByteBuf setByte(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   public int setBytes(int var1, InputStream var2, int var3) {
      throw new ReadOnlyBufferException();
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) {
      throw new ReadOnlyBufferException();
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setInt(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setLong(int var1, long var2) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setMedium(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   public ByteBuf setShort(int var1, int var2) {
      throw new ReadOnlyBufferException();
   }

   public String toString() {
      String var1 = super.toString();
      String var2 = var1.substring(0, var1.length() - 1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append(", components=");
      var3.append(this.buffers.length);
      var3.append(')');
      return var3.toString();
   }

   public ByteBuf unwrap() {
      return null;
   }

   private static final class Component {
      private final ByteBuf buf;
      private final int endOffset;
      private final int index;
      private final int offset;

      Component(int var1, int var2, ByteBuf var3) {
         this.index = var1;
         this.offset = var2;
         this.endOffset = var2 + var3.readableBytes();
         this.buf = var3;
      }
   }
}
