package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Objects;

public final class Unpooled {
   static final boolean $assertionsDisabled = false;
   private static final ByteBufAllocator ALLOC;
   public static final ByteOrder BIG_ENDIAN;
   public static final ByteBuf EMPTY_BUFFER;
   public static final ByteOrder LITTLE_ENDIAN;

   static {
      UnpooledByteBufAllocator var0 = UnpooledByteBufAllocator.DEFAULT;
      ALLOC = var0;
      BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
      LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
      EMPTY_BUFFER = var0.buffer(0, 0);
   }

   private Unpooled() {
   }

   public static ByteBuf buffer() {
      return ALLOC.heapBuffer();
   }

   public static ByteBuf buffer(int var0) {
      return ALLOC.heapBuffer(var0);
   }

   public static ByteBuf buffer(int var0, int var1) {
      return ALLOC.heapBuffer(var0, var1);
   }

   public static CompositeByteBuf compositeBuffer() {
      return compositeBuffer(16);
   }

   public static CompositeByteBuf compositeBuffer(int var0) {
      return new CompositeByteBuf(ALLOC, false, var0);
   }

   public static ByteBuf copiedBuffer(ByteBuf var0) {
      int var1 = var0.readableBytes();
      if (var1 > 0) {
         ByteBuf var2 = buffer(var1);
         var2.writeBytes(var0, var0.readerIndex(), var1);
         return var2;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copiedBuffer(CharSequence var0, int var1, int var2, Charset var3) {
      Objects.requireNonNull(var0, "string");
      if (var2 == 0) {
         return EMPTY_BUFFER;
      } else if (var0 instanceof CharBuffer) {
         CharBuffer var4 = (CharBuffer)var0;
         if (var4.hasArray()) {
            return copiedBuffer(var4.array(), var4.arrayOffset() + var4.position() + var1, var2, var3);
         } else {
            var4 = var4.slice();
            var4.limit(var2);
            var4.position(var1);
            return copiedBuffer(var4, var3);
         }
      } else {
         return copiedBuffer(CharBuffer.wrap(var0, var1, var2 + var1), var3);
      }
   }

   public static ByteBuf copiedBuffer(CharSequence var0, Charset var1) {
      Objects.requireNonNull(var0, "string");
      return var0 instanceof CharBuffer ? copiedBuffer((CharBuffer)var0, var1) : copiedBuffer(CharBuffer.wrap(var0), var1);
   }

   public static ByteBuf copiedBuffer(ByteBuffer var0) {
      int var1 = var0.remaining();
      if (var1 == 0) {
         return EMPTY_BUFFER;
      } else {
         byte[] var2 = new byte[var1];
         var0 = var0.duplicate();
         var0.get(var2);
         return wrappedBuffer(var2).order(var0.order());
      }
   }

   private static ByteBuf copiedBuffer(CharBuffer var0, Charset var1) {
      return ByteBufUtil.encodeString0(ALLOC, true, var0, var1, 0);
   }

   public static ByteBuf copiedBuffer(byte[] var0) {
      return var0.length == 0 ? EMPTY_BUFFER : wrappedBuffer((byte[])var0.clone());
   }

   public static ByteBuf copiedBuffer(byte[] var0, int var1, int var2) {
      if (var2 == 0) {
         return EMPTY_BUFFER;
      } else {
         byte[] var3 = new byte[var2];
         System.arraycopy(var0, var1, var3, 0, var2);
         return wrappedBuffer(var3);
      }
   }

   public static ByteBuf copiedBuffer(char[] var0, int var1, int var2, Charset var3) {
      Objects.requireNonNull(var0, "array");
      return var2 == 0 ? EMPTY_BUFFER : copiedBuffer(CharBuffer.wrap(var0, var1, var2), var3);
   }

   public static ByteBuf copiedBuffer(char[] var0, Charset var1) {
      Objects.requireNonNull(var0, "array");
      return copiedBuffer((char[])var0, 0, var0.length, var1);
   }

   public static ByteBuf copiedBuffer(ByteBuf... var0) {
      int var1 = var0.length;
      if (var1 == 0) {
         return EMPTY_BUFFER;
      } else {
         int var3 = 0;
         if (var1 == 1) {
            return copiedBuffer(var0[0]);
         } else {
            ByteOrder var6 = null;
            int var4 = var0.length;
            var1 = 0;

            int var2;
            ByteBuf var7;
            for(var2 = 0; var1 < var4; ++var1) {
               var7 = var0[var1];
               int var5 = var7.readableBytes();
               if (var5 > 0) {
                  if (Integer.MAX_VALUE - var2 < var5) {
                     throw new IllegalArgumentException("The total length of the specified buffers is too big.");
                  }

                  var2 += var5;
                  if (var6 != null) {
                     if (!var6.equals(var7.order())) {
                        throw new IllegalArgumentException("inconsistent byte order");
                     }
                  } else {
                     var6 = var7.order();
                  }
               }
            }

            if (var2 == 0) {
               return EMPTY_BUFFER;
            } else {
               byte[] var8 = new byte[var2];
               var1 = 0;

               for(var2 = var3; var2 < var0.length; ++var2) {
                  var7 = var0[var2];
                  var3 = var7.readableBytes();
                  var7.getBytes(var7.readerIndex(), var8, var1, var3);
                  var1 += var3;
               }

               return wrappedBuffer(var8).order(var6);
            }
         }
      }
   }

   public static ByteBuf copiedBuffer(ByteBuffer... var0) {
      int var1 = var0.length;
      if (var1 == 0) {
         return EMPTY_BUFFER;
      } else {
         int var3 = 0;
         if (var1 == 1) {
            return copiedBuffer(var0[0]);
         } else {
            ByteOrder var6 = null;
            int var4 = var0.length;
            var1 = 0;

            int var2;
            ByteBuffer var7;
            for(var2 = 0; var1 < var4; ++var1) {
               var7 = var0[var1];
               int var5 = var7.remaining();
               if (var5 > 0) {
                  if (Integer.MAX_VALUE - var2 < var5) {
                     throw new IllegalArgumentException("The total length of the specified buffers is too big.");
                  }

                  var2 += var5;
                  if (var6 != null) {
                     if (!var6.equals(var7.order())) {
                        throw new IllegalArgumentException("inconsistent byte order");
                     }
                  } else {
                     var6 = var7.order();
                  }
               }
            }

            if (var2 == 0) {
               return EMPTY_BUFFER;
            } else {
               byte[] var8 = new byte[var2];
               var1 = 0;

               for(var2 = var3; var2 < var0.length; ++var2) {
                  var7 = var0[var2].duplicate();
                  var3 = var7.remaining();
                  var7.get(var8, var1, var3);
                  var1 += var3;
               }

               return wrappedBuffer(var8).order(var6);
            }
         }
      }
   }

   public static ByteBuf copiedBuffer(byte[]... var0) {
      int var1 = var0.length;
      if (var1 == 0) {
         return EMPTY_BUFFER;
      } else if (var1 == 1) {
         return var0[0].length == 0 ? EMPTY_BUFFER : copiedBuffer(var0[0]);
      } else {
         int var3 = var0.length;
         var1 = 0;

         int var2;
         byte[] var4;
         for(var2 = 0; var1 < var3; ++var1) {
            var4 = var0[var1];
            if (Integer.MAX_VALUE - var2 < var4.length) {
               throw new IllegalArgumentException("The total length of the specified arrays is too big.");
            }

            var2 += var4.length;
         }

         if (var2 == 0) {
            return EMPTY_BUFFER;
         } else {
            byte[] var5 = new byte[var2];
            var2 = 0;

            for(var1 = 0; var2 < var0.length; ++var2) {
               var4 = var0[var2];
               System.arraycopy(var4, 0, var5, var1, var4.length);
               var1 += var4.length;
            }

            return wrappedBuffer(var5);
         }
      }
   }

   public static ByteBuf copyBoolean(boolean var0) {
      ByteBuf var1 = buffer(1);
      var1.writeBoolean(var0);
      return var1;
   }

   public static ByteBuf copyBoolean(boolean... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeBoolean(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyDouble(double var0) {
      ByteBuf var2 = buffer(8);
      var2.writeDouble(var0);
      return var2;
   }

   public static ByteBuf copyDouble(double... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 8);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeDouble(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyFloat(float var0) {
      ByteBuf var1 = buffer(4);
      var1.writeFloat(var0);
      return var1;
   }

   public static ByteBuf copyFloat(float... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 4);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeFloat(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyInt(int var0) {
      ByteBuf var1 = buffer(4);
      var1.writeInt(var0);
      return var1;
   }

   public static ByteBuf copyInt(int... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 4);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeInt(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyLong(long var0) {
      ByteBuf var2 = buffer(8);
      var2.writeLong(var0);
      return var2;
   }

   public static ByteBuf copyLong(long... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 8);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeLong(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyMedium(int var0) {
      ByteBuf var1 = buffer(3);
      var1.writeMedium(var0);
      return var1;
   }

   public static ByteBuf copyMedium(int... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 3);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeMedium(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyShort(int var0) {
      ByteBuf var1 = buffer(2);
      var1.writeShort(var0);
      return var1;
   }

   public static ByteBuf copyShort(int... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 2);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeShort(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf copyShort(short... var0) {
      if (var0 != null && var0.length != 0) {
         ByteBuf var3 = buffer(var0.length * 2);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.writeShort(var0[var1]);
         }

         return var3;
      } else {
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf directBuffer() {
      return ALLOC.directBuffer();
   }

   public static ByteBuf directBuffer(int var0) {
      return ALLOC.directBuffer(var0);
   }

   public static ByteBuf directBuffer(int var0, int var1) {
      return ALLOC.directBuffer(var0, var1);
   }

   @Deprecated
   public static ByteBuf unmodifiableBuffer(ByteBuf var0) {
      ByteOrder var1 = var0.order();
      ByteOrder var2 = BIG_ENDIAN;
      return (ByteBuf)(var1 == var2 ? new ReadOnlyByteBuf(var0) : (new ReadOnlyByteBuf(var0.order(var2))).order(LITTLE_ENDIAN));
   }

   public static ByteBuf unmodifiableBuffer(ByteBuf... var0) {
      return new FixedCompositeByteBuf(ALLOC, var0);
   }

   public static ByteBuf unreleasableBuffer(ByteBuf var0) {
      return new UnreleasableByteBuf(var0);
   }

   public static ByteBuf wrappedBuffer(int var0, ByteBuf... var1) {
      int var2 = var1.length;
      if (var2 != 0) {
         if (var2 != 1) {
            for(var2 = 0; var2 < var1.length; ++var2) {
               ByteBuf var3 = var1[var2];
               if (var3.isReadable()) {
                  return new CompositeByteBuf(ALLOC, false, var0, var1, var2, var1.length);
               }

               var3.release();
            }
         } else {
            ByteBuf var4 = var1[0];
            if (var4.isReadable()) {
               return wrappedBuffer(var4.order(BIG_ENDIAN));
            }

            var4.release();
         }
      }

      return EMPTY_BUFFER;
   }

   public static ByteBuf wrappedBuffer(int var0, ByteBuffer... var1) {
      int var2 = var1.length;
      if (var2 != 0) {
         if (var2 != 1) {
            ArrayList var4 = new ArrayList(var1.length);
            int var3 = var1.length;

            for(var2 = 0; var2 < var3; ++var2) {
               ByteBuffer var5 = var1[var2];
               if (var5 == null) {
                  break;
               }

               if (var5.remaining() > 0) {
                  var4.add(wrappedBuffer(var5.order(BIG_ENDIAN)));
               }
            }

            if (!var4.isEmpty()) {
               return new CompositeByteBuf(ALLOC, false, var0, var4);
            }
         } else if (var1[0].hasRemaining()) {
            return wrappedBuffer(var1[0].order(BIG_ENDIAN));
         }
      }

      return EMPTY_BUFFER;
   }

   public static ByteBuf wrappedBuffer(int var0, byte[]... var1) {
      int var2 = var1.length;
      if (var2 != 0) {
         if (var2 != 1) {
            ArrayList var4 = new ArrayList(var1.length);
            int var3 = var1.length;

            for(var2 = 0; var2 < var3; ++var2) {
               byte[] var5 = var1[var2];
               if (var5 == null) {
                  break;
               }

               if (var5.length > 0) {
                  var4.add(wrappedBuffer(var5));
               }
            }

            if (!var4.isEmpty()) {
               return new CompositeByteBuf(ALLOC, false, var0, var4);
            }
         } else if (var1[0].length != 0) {
            return wrappedBuffer(var1[0]);
         }
      }

      return EMPTY_BUFFER;
   }

   public static ByteBuf wrappedBuffer(long var0, int var2, boolean var3) {
      return new WrappedUnpooledUnsafeDirectByteBuf(ALLOC, var0, var2, var3);
   }

   public static ByteBuf wrappedBuffer(ByteBuf var0) {
      if (var0.isReadable()) {
         return var0.slice();
      } else {
         var0.release();
         return EMPTY_BUFFER;
      }
   }

   public static ByteBuf wrappedBuffer(ByteBuffer var0) {
      if (!var0.hasRemaining()) {
         return EMPTY_BUFFER;
      } else if (!var0.isDirect() && var0.hasArray()) {
         return wrappedBuffer(var0.array(), var0.arrayOffset() + var0.position(), var0.remaining()).order(var0.order());
      } else if (PlatformDependent.hasUnsafe()) {
         if (var0.isReadOnly()) {
            return (ByteBuf)(var0.isDirect() ? new ReadOnlyUnsafeDirectByteBuf(ALLOC, var0) : new ReadOnlyByteBufferBuf(ALLOC, var0));
         } else {
            return new UnpooledUnsafeDirectByteBuf(ALLOC, var0, var0.remaining());
         }
      } else {
         return (ByteBuf)(var0.isReadOnly() ? new ReadOnlyByteBufferBuf(ALLOC, var0) : new UnpooledDirectByteBuf(ALLOC, var0, var0.remaining()));
      }
   }

   public static ByteBuf wrappedBuffer(byte[] var0) {
      return (ByteBuf)(var0.length == 0 ? EMPTY_BUFFER : new UnpooledHeapByteBuf(ALLOC, var0, var0.length));
   }

   public static ByteBuf wrappedBuffer(byte[] var0, int var1, int var2) {
      if (var2 == 0) {
         return EMPTY_BUFFER;
      } else {
         return var1 == 0 && var2 == var0.length ? wrappedBuffer(var0) : wrappedBuffer(var0).slice(var1, var2);
      }
   }

   public static ByteBuf wrappedBuffer(ByteBuf... var0) {
      return wrappedBuffer(16, (ByteBuf[])var0);
   }

   public static ByteBuf wrappedBuffer(ByteBuffer... var0) {
      return wrappedBuffer(16, (ByteBuffer[])var0);
   }

   public static ByteBuf wrappedBuffer(byte[]... var0) {
      return wrappedBuffer(16, (byte[][])var0);
   }
}
