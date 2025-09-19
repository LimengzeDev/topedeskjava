package io.netty.buffer;

import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;

final class UnsafeByteBufUtil {
   static final boolean $assertionsDisabled = false;
   private static final boolean UNALIGNED = PlatformDependent.isUnaligned();
   private static final byte ZERO = 0;

   private UnsafeByteBufUtil() {
   }

   static ByteBuf copy(AbstractByteBuf var0, long var1, int var3, int var4) {
      var0.checkIndex(var3, var4);
      ByteBuf var5 = var0.alloc().directBuffer(var4, var0.maxCapacity());
      if (var4 != 0) {
         if (var5.hasMemoryAddress()) {
            PlatformDependent.copyMemory(var1, var5.memoryAddress(), (long)var4);
            var5.setIndex(0, var4);
         } else {
            var5.writeBytes((ByteBuf)var0, var3, var4);
         }
      }

      return var5;
   }

   static byte getByte(long var0) {
      return PlatformDependent.getByte(var0);
   }

   static byte getByte(byte[] var0, int var1) {
      return PlatformDependent.getByte(var0, var1);
   }

   private static void getBytes(long var0, byte[] var2, int var3, int var4, OutputStream var5, int var6) throws IOException {
      int var7;
      do {
         var7 = Math.min(var4, var6);
         long var8 = (long)var7;
         PlatformDependent.copyMemory(var0, var2, var3, var8);
         var5.write(var2, var3, var7);
         var7 = var6 - var7;
         var0 += var8;
         var6 = var7;
      } while(var7 > 0);

   }

   static void getBytes(AbstractByteBuf var0, long var1, int var3, ByteBuf var4, int var5, int var6) {
      var0.checkIndex(var3, var6);
      ObjectUtil.checkNotNull(var4, "dst");
      if (!MathUtil.isOutOfBounds(var5, var6, var4.capacity())) {
         if (var4.hasMemoryAddress()) {
            PlatformDependent.copyMemory(var1, var4.memoryAddress() + (long)var5, (long)var6);
         } else if (var4.hasArray()) {
            PlatformDependent.copyMemory(var1, var4.array(), var4.arrayOffset() + var5, (long)var6);
         } else {
            var4.setBytes(var5, (ByteBuf)var0, var3, var6);
         }

      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("dstIndex: ");
         var7.append(var5);
         throw new IndexOutOfBoundsException(var7.toString());
      }
   }

   static void getBytes(AbstractByteBuf var0, long var1, int var3, OutputStream var4, int var5) throws IOException {
      var0.checkIndex(var3, var5);
      if (var5 != 0) {
         var3 = Math.min(var5, 8192);
         if (var0.alloc().isDirectBufferPooled()) {
            ByteBuf var8 = var0.alloc().heapBuffer(var3);

            try {
               getBytes(var1, var8.array(), var8.arrayOffset(), var3, var4, var5);
            } finally {
               var8.release();
            }
         } else {
            getBytes(var1, new byte[var3], 0, var3, var4, var5);
         }
      }

   }

   static void getBytes(AbstractByteBuf var0, long var1, int var3, ByteBuffer var4) {
      var0.checkIndex(var3, var4.remaining());
      if (var4.remaining() != 0) {
         if (var4.isDirect()) {
            if (var4.isReadOnly()) {
               throw new ReadOnlyBufferException();
            }

            PlatformDependent.copyMemory(var1, PlatformDependent.directBufferAddress(var4) + (long)var4.position(), (long)var4.remaining());
            var4.position(var4.position() + var4.remaining());
         } else if (var4.hasArray()) {
            PlatformDependent.copyMemory(var1, var4.array(), var4.arrayOffset() + var4.position(), (long)var4.remaining());
            var4.position(var4.position() + var4.remaining());
         } else {
            var4.put(var0.nioBuffer());
         }

      }
   }

   static void getBytes(AbstractByteBuf var0, long var1, int var3, byte[] var4, int var5, int var6) {
      var0.checkIndex(var3, var6);
      ObjectUtil.checkNotNull(var4, "dst");
      if (!MathUtil.isOutOfBounds(var5, var6, var4.length)) {
         if (var6 != 0) {
            PlatformDependent.copyMemory(var1, var4, var5, (long)var6);
         }

      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("dstIndex: ");
         var7.append(var5);
         throw new IndexOutOfBoundsException(var7.toString());
      }
   }

   static int getInt(long var0) {
      int var2;
      if (UNALIGNED) {
         var2 = PlatformDependent.getInt(var0);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Integer.reverseBytes(var2);
         }

         return var2;
      } else {
         var2 = PlatformDependent.getByte(var0);
         byte var4 = PlatformDependent.getByte(1L + var0);
         byte var3 = PlatformDependent.getByte(2L + var0);
         return PlatformDependent.getByte(var0 + 3L) & 255 | var2 << 24 | (var4 & 255) << 16 | (var3 & 255) << 8;
      }
   }

   static int getInt(byte[] var0, int var1) {
      if (UNALIGNED) {
         var1 = PlatformDependent.getInt(var0, var1);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var1 = Integer.reverseBytes(var1);
         }

         return var1;
      } else {
         byte var2 = PlatformDependent.getByte(var0, var1);
         byte var4 = PlatformDependent.getByte(var0, var1 + 1);
         byte var3 = PlatformDependent.getByte(var0, var1 + 2);
         return PlatformDependent.getByte(var0, var1 + 3) & 255 | var2 << 24 | (var4 & 255) << 16 | (var3 & 255) << 8;
      }
   }

   static int getIntLE(long var0) {
      int var2;
      int var3;
      if (UNALIGNED) {
         var3 = PlatformDependent.getInt(var0);
         var2 = var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Integer.reverseBytes(var3);
         }

         return var2;
      } else {
         byte var4 = PlatformDependent.getByte(var0);
         var3 = PlatformDependent.getByte(1L + var0);
         var2 = PlatformDependent.getByte(2L + var0);
         return PlatformDependent.getByte(var0 + 3L) << 24 | var4 & 255 | (var3 & 255) << 8 | (var2 & 255) << 16;
      }
   }

   static int getIntLE(byte[] var0, int var1) {
      int var2;
      if (UNALIGNED) {
         var2 = PlatformDependent.getInt(var0, var1);
         var1 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var1 = Integer.reverseBytes(var2);
         }

         return var1;
      } else {
         var2 = PlatformDependent.getByte(var0, var1);
         byte var3 = PlatformDependent.getByte(var0, var1 + 1);
         byte var4 = PlatformDependent.getByte(var0, var1 + 2);
         return PlatformDependent.getByte(var0, var1 + 3) << 24 | var2 & 255 | (var3 & 255) << 8 | (var4 & 255) << 16;
      }
   }

   static long getLong(long var0) {
      if (UNALIGNED) {
         var0 = PlatformDependent.getLong(var0);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var0 = Long.reverseBytes(var0);
         }

         return var0;
      } else {
         long var8 = (long)PlatformDependent.getByte(var0);
         long var14 = (long)PlatformDependent.getByte(1L + var0);
         long var12 = (long)PlatformDependent.getByte(2L + var0);
         long var4 = (long)PlatformDependent.getByte(3L + var0);
         long var6 = (long)PlatformDependent.getByte(4L + var0);
         long var2 = (long)PlatformDependent.getByte(5L + var0);
         long var10 = (long)PlatformDependent.getByte(6L + var0);
         return (long)PlatformDependent.getByte(var0 + 7L) & 255L | var8 << 56 | (var14 & 255L) << 48 | (var12 & 255L) << 40 | (var4 & 255L) << 32 | (var6 & 255L) << 24 | (var2 & 255L) << 16 | (var10 & 255L) << 8;
      }
   }

   static long getLong(byte[] var0, int var1) {
      long var2;
      if (UNALIGNED) {
         var2 = PlatformDependent.getLong(var0, var1);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Long.reverseBytes(var2);
         }

         return var2;
      } else {
         long var14 = (long)PlatformDependent.getByte(var0, var1);
         long var12 = (long)PlatformDependent.getByte(var0, var1 + 1);
         long var6 = (long)PlatformDependent.getByte(var0, var1 + 2);
         long var10 = (long)PlatformDependent.getByte(var0, var1 + 3);
         long var4 = (long)PlatformDependent.getByte(var0, var1 + 4);
         long var8 = (long)PlatformDependent.getByte(var0, var1 + 5);
         var2 = (long)PlatformDependent.getByte(var0, var1 + 6);
         return (long)PlatformDependent.getByte(var0, var1 + 7) & 255L | var14 << 56 | (var12 & 255L) << 48 | (var6 & 255L) << 40 | (var10 & 255L) << 32 | (var4 & 255L) << 24 | (var8 & 255L) << 16 | (var2 & 255L) << 8;
      }
   }

   static long getLongLE(long var0) {
      long var2;
      if (UNALIGNED) {
         var2 = PlatformDependent.getLong(var0);
         var0 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var0 = Long.reverseBytes(var2);
         }

         return var0;
      } else {
         var2 = (long)PlatformDependent.getByte(var0);
         long var8 = (long)PlatformDependent.getByte(1L + var0);
         long var6 = (long)PlatformDependent.getByte(2L + var0);
         long var14 = (long)PlatformDependent.getByte(3L + var0);
         long var10 = (long)PlatformDependent.getByte(4L + var0);
         long var4 = (long)PlatformDependent.getByte(5L + var0);
         long var12 = (long)PlatformDependent.getByte(6L + var0);
         return (long)PlatformDependent.getByte(var0 + 7L) << 56 | var2 & 255L | (var8 & 255L) << 8 | (var6 & 255L) << 16 | (var14 & 255L) << 24 | (var10 & 255L) << 32 | (var4 & 255L) << 40 | (255L & var12) << 48;
      }
   }

   static long getLongLE(byte[] var0, int var1) {
      long var2;
      long var4;
      if (UNALIGNED) {
         var4 = PlatformDependent.getLong(var0, var1);
         var2 = var4;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Long.reverseBytes(var4);
         }

         return var2;
      } else {
         var2 = (long)PlatformDependent.getByte(var0, var1);
         long var14 = (long)PlatformDependent.getByte(var0, var1 + 1);
         long var12 = (long)PlatformDependent.getByte(var0, var1 + 2);
         long var6 = (long)PlatformDependent.getByte(var0, var1 + 3);
         long var10 = (long)PlatformDependent.getByte(var0, var1 + 4);
         var4 = (long)PlatformDependent.getByte(var0, var1 + 5);
         long var8 = (long)PlatformDependent.getByte(var0, var1 + 6);
         return (long)PlatformDependent.getByte(var0, var1 + 7) << 56 | var2 & 255L | (var14 & 255L) << 8 | (var12 & 255L) << 16 | (var6 & 255L) << 24 | (var10 & 255L) << 32 | (var4 & 255L) << 40 | (255L & var8) << 48;
      }
   }

   static short getShort(long var0) {
      if (UNALIGNED) {
         short var2 = PlatformDependent.getShort(var0);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Short.reverseBytes(var2);
         }

         return var2;
      } else {
         byte var3 = PlatformDependent.getByte(var0);
         return (short)(PlatformDependent.getByte(var0 + 1L) & 255 | var3 << 8);
      }
   }

   static short getShort(byte[] var0, int var1) {
      if (UNALIGNED) {
         short var2 = PlatformDependent.getShort(var0, var1);
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Short.reverseBytes(var2);
         }

         return var2;
      } else {
         byte var3 = PlatformDependent.getByte(var0, var1);
         return (short)(PlatformDependent.getByte(var0, var1 + 1) & 255 | var3 << 8);
      }
   }

   static short getShortLE(long var0) {
      if (UNALIGNED) {
         short var3 = PlatformDependent.getShort(var0);
         short var2 = var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Short.reverseBytes(var3);
         }

         return var2;
      } else {
         byte var4 = PlatformDependent.getByte(var0);
         return (short)(PlatformDependent.getByte(var0 + 1L) << 8 | var4 & 255);
      }
   }

   static short getShortLE(byte[] var0, int var1) {
      if (UNALIGNED) {
         short var3 = PlatformDependent.getShort(var0, var1);
         short var2 = var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Short.reverseBytes(var3);
         }

         return var2;
      } else {
         byte var4 = PlatformDependent.getByte(var0, var1);
         return (short)(PlatformDependent.getByte(var0, var1 + 1) << 8 | var4 & 255);
      }
   }

   static int getUnsignedMedium(long var0) {
      int var2;
      int var3;
      if (UNALIGNED) {
         int var4 = (PlatformDependent.getByte(var0) & 255) << 16;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = PlatformDependent.getShort(var0 + 1L);
         } else {
            var2 = Short.reverseBytes(PlatformDependent.getShort(var0 + 1L));
         }

         var3 = var2 & '\uffff';
         var2 = var4;
      } else {
         var2 = (PlatformDependent.getByte(var0) & 255) << 16 | (PlatformDependent.getByte(1L + var0) & 255) << 8;
         var3 = PlatformDependent.getByte(var0 + 2L) & 255;
      }

      return var3 | var2;
   }

   static int getUnsignedMedium(byte[] var0, int var1) {
      int var2;
      if (UNALIGNED) {
         var2 = (PlatformDependent.getByte(var0, var1) & 255) << 16;
         short var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = PlatformDependent.getShort(var0, var1 + 1);
         } else {
            var3 = Short.reverseBytes(PlatformDependent.getShort(var0, var1 + 1));
         }

         var1 = var3 & '\uffff';
      } else {
         var2 = (PlatformDependent.getByte(var0, var1) & 255) << 16 | (PlatformDependent.getByte(var0, var1 + 1) & 255) << 8;
         var1 = PlatformDependent.getByte(var0, var1 + 2) & 255;
      }

      return var1 | var2;
   }

   static int getUnsignedMediumLE(long var0) {
      int var2;
      int var3;
      if (UNALIGNED) {
         int var4 = PlatformDependent.getByte(var0) & 255;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Short.reverseBytes(PlatformDependent.getShort(var0 + 1L));
         } else {
            var2 = PlatformDependent.getShort(var0 + 1L);
         }

         var3 = (var2 & '\uffff') << 8;
         var2 = var4;
      } else {
         var2 = PlatformDependent.getByte(var0) & 255 | (PlatformDependent.getByte(1L + var0) & 255) << 8;
         var3 = (PlatformDependent.getByte(var0 + 2L) & 255) << 16;
      }

      return var3 | var2;
   }

   static int getUnsignedMediumLE(byte[] var0, int var1) {
      int var2;
      int var3;
      if (UNALIGNED) {
         var3 = PlatformDependent.getByte(var0, var1) & 255;
         short var4;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var4 = Short.reverseBytes(PlatformDependent.getShort(var0, var1 + 1));
         } else {
            var4 = PlatformDependent.getShort(var0, var1 + 1);
         }

         var2 = (var4 & '\uffff') << 8;
         var1 = var3;
      } else {
         var3 = PlatformDependent.getByte(var0, var1) & 255 | (PlatformDependent.getByte(var0, var1 + 1) & 255) << 8;
         var2 = (PlatformDependent.getByte(var0, var1 + 2) & 255) << 16;
         var1 = var3;
      }

      return var2 | var1;
   }

   static UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(ByteBufAllocator var0, int var1, int var2) {
      return (UnpooledUnsafeDirectByteBuf)(PlatformDependent.useDirectBufferNoCleaner() ? new UnpooledUnsafeNoCleanerDirectByteBuf(var0, var1, var2) : new UnpooledUnsafeDirectByteBuf(var0, var1, var2));
   }

   static void setByte(long var0, int var2) {
      PlatformDependent.putByte(var0, (byte)var2);
   }

   static void setByte(byte[] var0, int var1, int var2) {
      PlatformDependent.putByte(var0, var1, (byte)var2);
   }

   static int setBytes(AbstractByteBuf var0, long var1, int var3, InputStream var4, int var5) throws IOException {
      var0.checkIndex(var3, var5);
      ByteBuf var13 = var0.alloc().heapBuffer(var5);

      label71: {
         Throwable var10000;
         label75: {
            boolean var10001;
            byte[] var6;
            try {
               var6 = var13.array();
               var3 = var13.arrayOffset();
               var5 = var4.read(var6, var3, var5);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label75;
            }

            if (var5 <= 0) {
               break label71;
            }

            label66:
            try {
               PlatformDependent.copyMemory(var6, var3, var1, (long)var5);
               break label71;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label66;
            }
         }

         Throwable var14 = var10000;
         var13.release();
         throw var14;
      }

      var13.release();
      return var5;
   }

   static void setBytes(AbstractByteBuf var0, long var1, int var3, ByteBuf var4, int var5, int var6) {
      var0.checkIndex(var3, var6);
      ObjectUtil.checkNotNull(var4, "src");
      if (!MathUtil.isOutOfBounds(var5, var6, var4.capacity())) {
         if (var6 != 0) {
            if (var4.hasMemoryAddress()) {
               PlatformDependent.copyMemory(var4.memoryAddress() + (long)var5, var1, (long)var6);
            } else if (var4.hasArray()) {
               PlatformDependent.copyMemory(var4.array(), var4.arrayOffset() + var5, var1, (long)var6);
            } else {
               var4.getBytes(var5, (ByteBuf)var0, var3, var6);
            }
         }

      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("srcIndex: ");
         var7.append(var5);
         throw new IndexOutOfBoundsException(var7.toString());
      }
   }

   static void setBytes(AbstractByteBuf var0, long var1, int var3, ByteBuffer var4) {
      int var5 = var4.remaining();
      if (var5 != 0) {
         if (var4.isDirect()) {
            var0.checkIndex(var3, var5);
            PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(var4) + (long)var4.position(), var1, (long)var5);
            var4.position(var4.position() + var5);
         } else if (var4.hasArray()) {
            var0.checkIndex(var3, var5);
            PlatformDependent.copyMemory(var4.array(), var4.arrayOffset() + var4.position(), var1, (long)var5);
            var4.position(var4.position() + var5);
         } else if (var5 < 8) {
            setSingleBytes(var0, var1, var3, var4, var5);
         } else {
            var0.internalNioBuffer(var3, var5).put(var4);
         }

      }
   }

   static void setBytes(AbstractByteBuf var0, long var1, int var3, byte[] var4, int var5, int var6) {
      var0.checkIndex(var3, var6);
      if (var6 != 0) {
         PlatformDependent.copyMemory(var4, var5, var1, (long)var6);
      }

   }

   static void setInt(long var0, int var2) {
      if (UNALIGNED) {
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Integer.reverseBytes(var2);
         }

         PlatformDependent.putInt(var0, var2);
      } else {
         PlatformDependent.putByte(var0, (byte)(var2 >>> 24));
         PlatformDependent.putByte(1L + var0, (byte)(var2 >>> 16));
         PlatformDependent.putByte(2L + var0, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0 + 3L, (byte)var2);
      }

   }

   static void setInt(byte[] var0, int var1, int var2) {
      if (UNALIGNED) {
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Integer.reverseBytes(var2);
         }

         PlatformDependent.putInt(var0, var1, var2);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)(var2 >>> 24));
         PlatformDependent.putByte(var0, var1 + 1, (byte)(var2 >>> 16));
         PlatformDependent.putByte(var0, var1 + 2, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0, var1 + 3, (byte)var2);
      }

   }

   static void setIntLE(long var0, int var2) {
      if (UNALIGNED) {
         int var3 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = Integer.reverseBytes(var2);
         }

         PlatformDependent.putInt(var0, var3);
      } else {
         PlatformDependent.putByte(var0, (byte)var2);
         PlatformDependent.putByte(1L + var0, (byte)(var2 >>> 8));
         PlatformDependent.putByte(2L + var0, (byte)(var2 >>> 16));
         PlatformDependent.putByte(var0 + 3L, (byte)(var2 >>> 24));
      }

   }

   static void setIntLE(byte[] var0, int var1, int var2) {
      if (UNALIGNED) {
         int var3 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = Integer.reverseBytes(var2);
         }

         PlatformDependent.putInt(var0, var1, var3);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)var2);
         PlatformDependent.putByte(var0, var1 + 1, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0, var1 + 2, (byte)(var2 >>> 16));
         PlatformDependent.putByte(var0, var1 + 3, (byte)(var2 >>> 24));
      }

   }

   static void setLong(long var0, long var2) {
      if (UNALIGNED) {
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Long.reverseBytes(var2);
         }

         PlatformDependent.putLong(var0, var2);
      } else {
         PlatformDependent.putByte(var0, (byte)((int)(var2 >>> 56)));
         PlatformDependent.putByte(1L + var0, (byte)((int)(var2 >>> 48)));
         PlatformDependent.putByte(2L + var0, (byte)((int)(var2 >>> 40)));
         PlatformDependent.putByte(3L + var0, (byte)((int)(var2 >>> 32)));
         PlatformDependent.putByte(4L + var0, (byte)((int)(var2 >>> 24)));
         PlatformDependent.putByte(5L + var0, (byte)((int)(var2 >>> 16)));
         PlatformDependent.putByte(6L + var0, (byte)((int)(var2 >>> 8)));
         PlatformDependent.putByte(var0 + 7L, (byte)((int)var2));
      }

   }

   static void setLong(byte[] var0, int var1, long var2) {
      if (UNALIGNED) {
         if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var2 = Long.reverseBytes(var2);
         }

         PlatformDependent.putLong(var0, var1, var2);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)((int)(var2 >>> 56)));
         PlatformDependent.putByte(var0, var1 + 1, (byte)((int)(var2 >>> 48)));
         PlatformDependent.putByte(var0, var1 + 2, (byte)((int)(var2 >>> 40)));
         PlatformDependent.putByte(var0, var1 + 3, (byte)((int)(var2 >>> 32)));
         PlatformDependent.putByte(var0, var1 + 4, (byte)((int)(var2 >>> 24)));
         PlatformDependent.putByte(var0, var1 + 5, (byte)((int)(var2 >>> 16)));
         PlatformDependent.putByte(var0, var1 + 6, (byte)((int)(var2 >>> 8)));
         PlatformDependent.putByte(var0, var1 + 7, (byte)((int)var2));
      }

   }

   static void setLongLE(long var0, long var2) {
      if (UNALIGNED) {
         long var4 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var4 = Long.reverseBytes(var2);
         }

         PlatformDependent.putLong(var0, var4);
      } else {
         PlatformDependent.putByte(var0, (byte)((int)var2));
         PlatformDependent.putByte(1L + var0, (byte)((int)(var2 >>> 8)));
         PlatformDependent.putByte(2L + var0, (byte)((int)(var2 >>> 16)));
         PlatformDependent.putByte(3L + var0, (byte)((int)(var2 >>> 24)));
         PlatformDependent.putByte(4L + var0, (byte)((int)(var2 >>> 32)));
         PlatformDependent.putByte(5L + var0, (byte)((int)(var2 >>> 40)));
         PlatformDependent.putByte(6L + var0, (byte)((int)(var2 >>> 48)));
         PlatformDependent.putByte(var0 + 7L, (byte)((int)(var2 >>> 56)));
      }

   }

   static void setLongLE(byte[] var0, int var1, long var2) {
      if (UNALIGNED) {
         long var4 = var2;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var4 = Long.reverseBytes(var2);
         }

         PlatformDependent.putLong(var0, var1, var4);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)((int)var2));
         PlatformDependent.putByte(var0, var1 + 1, (byte)((int)(var2 >>> 8)));
         PlatformDependent.putByte(var0, var1 + 2, (byte)((int)(var2 >>> 16)));
         PlatformDependent.putByte(var0, var1 + 3, (byte)((int)(var2 >>> 24)));
         PlatformDependent.putByte(var0, var1 + 4, (byte)((int)(var2 >>> 32)));
         PlatformDependent.putByte(var0, var1 + 5, (byte)((int)(var2 >>> 40)));
         PlatformDependent.putByte(var0, var1 + 6, (byte)((int)(var2 >>> 48)));
         PlatformDependent.putByte(var0, var1 + 7, (byte)((int)(var2 >>> 56)));
      }

   }

   static void setMedium(long var0, int var2) {
      PlatformDependent.putByte(var0, (byte)(var2 >>> 16));
      if (UNALIGNED) {
         boolean var4 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
         short var3 = (short)var2;
         if (!var4) {
            var3 = Short.reverseBytes(var3);
         }

         PlatformDependent.putShort(var0 + 1L, var3);
      } else {
         PlatformDependent.putByte(1L + var0, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0 + 2L, (byte)var2);
      }

   }

   static void setMedium(byte[] var0, int var1, int var2) {
      PlatformDependent.putByte(var0, var1, (byte)(var2 >>> 16));
      if (UNALIGNED) {
         boolean var4 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
         short var3 = (short)var2;
         if (!var4) {
            var3 = Short.reverseBytes(var3);
         }

         PlatformDependent.putShort(var0, var1 + 1, var3);
      } else {
         PlatformDependent.putByte(var0, var1 + 1, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0, var1 + 2, (byte)var2);
      }

   }

   static void setMediumLE(long var0, int var2) {
      PlatformDependent.putByte(var0, (byte)var2);
      if (UNALIGNED) {
         boolean var5 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
         short var4 = (short)(var2 >>> 8);
         short var3 = var4;
         if (var5) {
            var3 = Short.reverseBytes(var4);
         }

         PlatformDependent.putShort(var0 + 1L, var3);
      } else {
         PlatformDependent.putByte(1L + var0, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0 + 2L, (byte)(var2 >>> 16));
      }

   }

   static void setMediumLE(byte[] var0, int var1, int var2) {
      PlatformDependent.putByte(var0, var1, (byte)var2);
      if (UNALIGNED) {
         short var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = Short.reverseBytes((short)(var2 >>> 8));
         } else {
            var3 = (short)(var2 >>> 8);
         }

         PlatformDependent.putShort(var0, var1 + 1, var3);
      } else {
         PlatformDependent.putByte(var0, var1 + 1, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0, var1 + 2, (byte)(var2 >>> 16));
      }

   }

   static void setShort(long var0, int var2) {
      if (UNALIGNED) {
         boolean var4 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
         short var3 = (short)var2;
         if (!var4) {
            var3 = Short.reverseBytes(var3);
         }

         PlatformDependent.putShort(var0, var3);
      } else {
         PlatformDependent.putByte(var0, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0 + 1L, (byte)var2);
      }

   }

   static void setShort(byte[] var0, int var1, int var2) {
      if (UNALIGNED) {
         boolean var4 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
         short var3 = (short)var2;
         if (!var4) {
            var3 = Short.reverseBytes(var3);
         }

         PlatformDependent.putShort(var0, var1, var3);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)(var2 >>> 8));
         PlatformDependent.putByte(var0, var1 + 1, (byte)var2);
      }

   }

   static void setShortLE(long var0, int var2) {
      if (UNALIGNED) {
         short var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = Short.reverseBytes((short)var2);
         } else {
            var3 = (short)var2;
         }

         PlatformDependent.putShort(var0, var3);
      } else {
         PlatformDependent.putByte(var0, (byte)var2);
         PlatformDependent.putByte(var0 + 1L, (byte)(var2 >>> 8));
      }

   }

   static void setShortLE(byte[] var0, int var1, int var2) {
      if (UNALIGNED) {
         short var3;
         if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            var3 = Short.reverseBytes((short)var2);
         } else {
            var3 = (short)var2;
         }

         PlatformDependent.putShort(var0, var1, var3);
      } else {
         PlatformDependent.putByte(var0, var1, (byte)var2);
         PlatformDependent.putByte(var0, var1 + 1, (byte)(var2 >>> 8));
      }

   }

   private static void setSingleBytes(AbstractByteBuf var0, long var1, int var3, ByteBuffer var4, int var5) {
      var0.checkIndex(var3, var5);
      var3 = var4.position();

      for(var5 = var4.limit(); var3 < var5; ++var3) {
         PlatformDependent.putByte(var1, var4.get(var3));
         ++var1;
      }

      var4.position(var5);
   }

   static void setZero(long var0, int var2) {
      if (var2 != 0) {
         PlatformDependent.setMemory(var0, (long)var2, (byte)0);
      }
   }

   static void setZero(byte[] var0, int var1, int var2) {
      if (var2 != 0) {
         PlatformDependent.setMemory(var0, var1, (long)var2, (byte)0);
      }
   }
}
