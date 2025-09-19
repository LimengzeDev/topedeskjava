package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

final class LittleEndianByteArray {
   static final boolean $assertionsDisabled = false;
   private static final LittleEndianBytes byteArray;

   static {
      JavaLittleEndianBytes var1 = LittleEndianByteArray.JavaLittleEndianBytes.INSTANCE;
      Object var0 = var1;

      try {
         if ("amd64".equals(System.getProperty("os.arch"))) {
            if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
               var0 = LittleEndianByteArray.UnsafeByteArray.UNSAFE_LITTLE_ENDIAN;
            } else {
               var0 = LittleEndianByteArray.UnsafeByteArray.UNSAFE_BIG_ENDIAN;
            }
         }
      } finally {
         ;
      }

      byteArray = (LittleEndianBytes)var0;
   }

   private LittleEndianByteArray() {
   }

   static int load32(byte[] var0, int var1) {
      byte var2 = var0[var1];
      byte var3 = var0[var1 + 1];
      byte var4 = var0[var1 + 2];
      return (var0[var1 + 3] & 255) << 24 | var2 & 255 | (var3 & 255) << 8 | (var4 & 255) << 16;
   }

   static long load64(byte[] var0, int var1) {
      return byteArray.getLongLittleEndian(var0, var1);
   }

   static long load64Safely(byte[] var0, int var1, int var2) {
      int var3 = Math.min(var2, 8);
      long var4 = 0L;

      for(var2 = 0; var2 < var3; ++var2) {
         var4 |= ((long)var0[var1 + var2] & 255L) << var2 * 8;
      }

      return var4;
   }

   static void store64(byte[] var0, int var1, long var2) {
      byteArray.putLongLittleEndian(var0, var1, var2);
   }

   static boolean usingUnsafe() {
      return byteArray instanceof UnsafeByteArray;
   }

   private static enum JavaLittleEndianBytes implements LittleEndianBytes {
      private static final JavaLittleEndianBytes[] $VALUES;
      INSTANCE;

      static {
         JavaLittleEndianBytes var0 = new JavaLittleEndianBytes("INSTANCE", 0) {
            public long getLongLittleEndian(byte[] var1, int var2) {
               return Longs.fromBytes(var1[var2 + 7], var1[var2 + 6], var1[var2 + 5], var1[var2 + 4], var1[var2 + 3], var1[var2 + 2], var1[var2 + 1], var1[var2]);
            }

            public void putLongLittleEndian(byte[] var1, int var2, long var3) {
               long var6 = 255L;

               for(int var5 = 0; var5 < 8; ++var5) {
                  var1[var2 + var5] = (byte)((int)((var3 & var6) >> var5 * 8));
                  var6 <<= 8;
               }

            }
         };
         INSTANCE = var0;
         $VALUES = new JavaLittleEndianBytes[]{var0};
      }

      private JavaLittleEndianBytes() {
      }

      // $FF: synthetic method
      JavaLittleEndianBytes(Object var3) {
         this();
      }
   }

   private interface LittleEndianBytes {
      long getLongLittleEndian(byte[] var1, int var2);

      void putLongLittleEndian(byte[] var1, int var2, long var3);
   }

   private static enum UnsafeByteArray implements LittleEndianBytes {
      private static final UnsafeByteArray[] $VALUES;
      private static final int BYTE_ARRAY_BASE_OFFSET;
      UNSAFE_BIG_ENDIAN,
      UNSAFE_LITTLE_ENDIAN;

      private static final Unsafe theUnsafe;

      static {
         Class var0 = byte[].class;
         UnsafeByteArray var2 = new UnsafeByteArray("UNSAFE_LITTLE_ENDIAN", 0) {
            public long getLongLittleEndian(byte[] var1, int var2) {
               return LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
            }

            public void putLongLittleEndian(byte[] var1, int var2, long var3) {
               LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, var3);
            }
         };
         UNSAFE_LITTLE_ENDIAN = var2;
         UnsafeByteArray var1 = new UnsafeByteArray("UNSAFE_BIG_ENDIAN", 1) {
            public long getLongLittleEndian(byte[] var1, int var2) {
               return Long.reverseBytes(LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET));
            }

            public void putLongLittleEndian(byte[] var1, int var2, long var3) {
               var3 = Long.reverseBytes(var3);
               LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, var3);
            }
         };
         UNSAFE_BIG_ENDIAN = var1;
         $VALUES = new UnsafeByteArray[]{var2, var1};
         Unsafe var3 = getUnsafe();
         theUnsafe = var3;
         BYTE_ARRAY_BASE_OFFSET = var3.arrayBaseOffset(var0);
         if (var3.arrayIndexScale(var0) != 1) {
            throw new AssertionError();
         }
      }

      private UnsafeByteArray() {
      }

      // $FF: synthetic method
      UnsafeByteArray(Object var3) {
         this();
      }

      private static Unsafe getUnsafe() {
         Unsafe var3;
         try {
            var3 = Unsafe.getUnsafe();
            return var3;
         } catch (SecurityException var2) {
            try {
               PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
                  public Unsafe run() throws Exception {
                     Class var3 = Unsafe.class;
                     Field[] var4 = var3.getDeclaredFields();
                     int var2 = var4.length;

                     for(int var1 = 0; var1 < var2; ++var1) {
                        Field var5 = var4[var1];
                        var5.setAccessible(true);
                        Object var6 = var5.get((Object)null);
                        if (var3.isInstance(var6)) {
                           return (Unsafe)var3.cast(var6);
                        }
                     }

                     throw new NoSuchFieldError("the Unsafe");
                  }
               };
               var3 = (Unsafe)AccessController.doPrivileged(var0);
               return var3;
            } catch (PrivilegedActionException var1) {
               throw new RuntimeException("Could not initialize intrinsics", var1.getCause());
            }
         }
      }
   }
}
