package com.google.protobuf;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class UnsafeUtil {
   private static final long BOOLEAN_ARRAY_BASE_OFFSET;
   private static final long BOOLEAN_ARRAY_INDEX_SCALE;
   private static final long BUFFER_ADDRESS_OFFSET;
   private static final int BYTE_ARRAY_ALIGNMENT;
   static final long BYTE_ARRAY_BASE_OFFSET;
   private static final long DOUBLE_ARRAY_BASE_OFFSET;
   private static final long DOUBLE_ARRAY_INDEX_SCALE;
   private static final long FLOAT_ARRAY_BASE_OFFSET;
   private static final long FLOAT_ARRAY_INDEX_SCALE;
   private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS;
   private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
   private static final long INT_ARRAY_BASE_OFFSET;
   private static final long INT_ARRAY_INDEX_SCALE;
   private static final boolean IS_ANDROID_32;
   private static final boolean IS_ANDROID_64;
   static final boolean IS_BIG_ENDIAN;
   private static final long LONG_ARRAY_BASE_OFFSET;
   private static final long LONG_ARRAY_INDEX_SCALE;
   private static final MemoryAccessor MEMORY_ACCESSOR;
   private static final Class<?> MEMORY_CLASS;
   private static final long OBJECT_ARRAY_BASE_OFFSET;
   private static final long OBJECT_ARRAY_INDEX_SCALE;
   private static final int STRIDE = 8;
   private static final int STRIDE_ALIGNMENT_MASK = 7;
   private static final Unsafe UNSAFE;

   static {
      Class var4 = double[].class;
      Class var7 = float[].class;
      Class var6 = long[].class;
      Class var5 = int[].class;
      Class var3 = boolean[].class;
      UNSAFE = getUnsafe();
      MEMORY_CLASS = Android.getMemoryClass();
      IS_ANDROID_64 = determineAndroidSupportByAddressSize(Long.TYPE);
      IS_ANDROID_32 = determineAndroidSupportByAddressSize(Integer.TYPE);
      MEMORY_ACCESSOR = getMemoryAccessor();
      HAS_UNSAFE_BYTEBUFFER_OPERATIONS = supportsUnsafeByteBufferOperations();
      HAS_UNSAFE_ARRAY_OPERATIONS = supportsUnsafeArrayOperations();
      long var1 = (long)arrayBaseOffset(byte[].class);
      BYTE_ARRAY_BASE_OFFSET = var1;
      BOOLEAN_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(var3);
      BOOLEAN_ARRAY_INDEX_SCALE = (long)arrayIndexScale(var3);
      INT_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(var5);
      INT_ARRAY_INDEX_SCALE = (long)arrayIndexScale(var5);
      LONG_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(var6);
      LONG_ARRAY_INDEX_SCALE = (long)arrayIndexScale(var6);
      FLOAT_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(var7);
      FLOAT_ARRAY_INDEX_SCALE = (long)arrayIndexScale(var7);
      DOUBLE_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(var4);
      DOUBLE_ARRAY_INDEX_SCALE = (long)arrayIndexScale(var4);
      OBJECT_ARRAY_BASE_OFFSET = (long)arrayBaseOffset(Object[].class);
      OBJECT_ARRAY_INDEX_SCALE = (long)arrayIndexScale(Object[].class);
      BUFFER_ADDRESS_OFFSET = fieldOffset(bufferAddressField());
      BYTE_ARRAY_ALIGNMENT = (int)(7L & var1);
      boolean var0;
      if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
         var0 = true;
      } else {
         var0 = false;
      }

      IS_BIG_ENDIAN = var0;
   }

   private UnsafeUtil() {
   }

   static long addressOffset(ByteBuffer var0) {
      return MEMORY_ACCESSOR.getLong(var0, BUFFER_ADDRESS_OFFSET);
   }

   static <T> T allocateInstance(Class<T> var0) {
      try {
         Object var2 = UNSAFE.allocateInstance(var0);
         return var2;
      } catch (InstantiationException var1) {
         throw new IllegalStateException(var1);
      }
   }

   private static int arrayBaseOffset(Class<?> var0) {
      int var1;
      if (HAS_UNSAFE_ARRAY_OPERATIONS) {
         var1 = MEMORY_ACCESSOR.arrayBaseOffset(var0);
      } else {
         var1 = -1;
      }

      return var1;
   }

   private static int arrayIndexScale(Class<?> var0) {
      int var1;
      if (HAS_UNSAFE_ARRAY_OPERATIONS) {
         var1 = MEMORY_ACCESSOR.arrayIndexScale(var0);
      } else {
         var1 = -1;
      }

      return var1;
   }

   private static java.lang.reflect.Field bufferAddressField() {
      java.lang.reflect.Field var0;
      if (Android.isOnAndroidDevice()) {
         var0 = field(Buffer.class, "effectiveDirectAddress");
         if (var0 != null) {
            return var0;
         }
      }

      var0 = field(Buffer.class, "address");
      if (var0 == null || var0.getType() != Long.TYPE) {
         var0 = null;
      }

      return var0;
   }

   static void copyMemory(long var0, byte[] var2, long var3, long var5) {
      MEMORY_ACCESSOR.copyMemory(var0, var2, var3, var5);
   }

   static void copyMemory(byte[] var0, long var1, long var3, long var5) {
      MEMORY_ACCESSOR.copyMemory(var0, var1, var3, var5);
   }

   static void copyMemory(byte[] var0, long var1, byte[] var3, long var4, long var6) {
      System.arraycopy(var0, (int)var1, var3, (int)var4, (int)var6);
   }

   static boolean determineAndroidSupportByAddressSize(Class<?> var0) {
      Class var1 = byte[].class;
      if (!Android.isOnAndroidDevice()) {
         return false;
      } else {
         try {
            Class var2 = MEMORY_CLASS;
            var2.getMethod("peekLong", var0, Boolean.TYPE);
            var2.getMethod("pokeLong", var0, Long.TYPE, Boolean.TYPE);
            var2.getMethod("pokeInt", var0, Integer.TYPE, Boolean.TYPE);
            var2.getMethod("peekInt", var0, Boolean.TYPE);
            var2.getMethod("pokeByte", var0, Byte.TYPE);
            var2.getMethod("peekByte", var0);
            var2.getMethod("pokeByteArray", var0, var1, Integer.TYPE, Integer.TYPE);
            var2.getMethod("peekByteArray", var0, var1, Integer.TYPE, Integer.TYPE);
            return true;
         } finally {
            ;
         }
      }
   }

   private static java.lang.reflect.Field field(Class<?> var0, String var1) {
      java.lang.reflect.Field var4;
      try {
         var4 = var0.getDeclaredField(var1);
      } finally {
         ;
      }

      return var4;
   }

   private static long fieldOffset(java.lang.reflect.Field var0) {
      long var1;
      if (var0 != null) {
         MemoryAccessor var3 = MEMORY_ACCESSOR;
         if (var3 != null) {
            var1 = var3.objectFieldOffset(var0);
            return var1;
         }
      }

      var1 = -1L;
      return var1;
   }

   private static int firstDifferingByteIndexNativeEndian(long var0, long var2) {
      int var4;
      if (IS_BIG_ENDIAN) {
         var4 = Long.numberOfLeadingZeros(var0 ^ var2);
      } else {
         var4 = Long.numberOfTrailingZeros(var0 ^ var2);
      }

      return var4 >> 3;
   }

   static boolean getBoolean(Object var0, long var1) {
      return MEMORY_ACCESSOR.getBoolean(var0, var1);
   }

   static boolean getBoolean(boolean[] var0, long var1) {
      return MEMORY_ACCESSOR.getBoolean(var0, BOOLEAN_ARRAY_BASE_OFFSET + var1 * BOOLEAN_ARRAY_INDEX_SCALE);
   }

   private static boolean getBooleanBigEndian(Object var0, long var1) {
      boolean var3;
      if (getByteBigEndian(var0, var1) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private static boolean getBooleanLittleEndian(Object var0, long var1) {
      boolean var3;
      if (getByteLittleEndian(var0, var1) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   static byte getByte(long var0) {
      return MEMORY_ACCESSOR.getByte(var0);
   }

   static byte getByte(Object var0, long var1) {
      return MEMORY_ACCESSOR.getByte(var0, var1);
   }

   static byte getByte(byte[] var0, long var1) {
      return MEMORY_ACCESSOR.getByte(var0, BYTE_ARRAY_BASE_OFFSET + var1);
   }

   private static byte getByteBigEndian(Object var0, long var1) {
      return (byte)(getInt(var0, -4L & var1) >>> (int)((~var1 & 3L) << 3) & 255);
   }

   private static byte getByteLittleEndian(Object var0, long var1) {
      return (byte)(getInt(var0, -4L & var1) >>> (int)((var1 & 3L) << 3) & 255);
   }

   static double getDouble(Object var0, long var1) {
      return MEMORY_ACCESSOR.getDouble(var0, var1);
   }

   static double getDouble(double[] var0, long var1) {
      return MEMORY_ACCESSOR.getDouble(var0, DOUBLE_ARRAY_BASE_OFFSET + var1 * DOUBLE_ARRAY_INDEX_SCALE);
   }

   static float getFloat(Object var0, long var1) {
      return MEMORY_ACCESSOR.getFloat(var0, var1);
   }

   static float getFloat(float[] var0, long var1) {
      return MEMORY_ACCESSOR.getFloat(var0, FLOAT_ARRAY_BASE_OFFSET + var1 * FLOAT_ARRAY_INDEX_SCALE);
   }

   static int getInt(long var0) {
      return MEMORY_ACCESSOR.getInt(var0);
   }

   static int getInt(Object var0, long var1) {
      return MEMORY_ACCESSOR.getInt(var0, var1);
   }

   static int getInt(int[] var0, long var1) {
      return MEMORY_ACCESSOR.getInt(var0, INT_ARRAY_BASE_OFFSET + var1 * INT_ARRAY_INDEX_SCALE);
   }

   static long getLong(long var0) {
      return MEMORY_ACCESSOR.getLong(var0);
   }

   static long getLong(Object var0, long var1) {
      return MEMORY_ACCESSOR.getLong(var0, var1);
   }

   static long getLong(long[] var0, long var1) {
      return MEMORY_ACCESSOR.getLong(var0, LONG_ARRAY_BASE_OFFSET + var1 * LONG_ARRAY_INDEX_SCALE);
   }

   private static MemoryAccessor getMemoryAccessor() {
      Unsafe var1 = UNSAFE;
      Android32MemoryAccessor var0 = null;
      if (var1 == null) {
         return null;
      } else if (Android.isOnAndroidDevice()) {
         if (IS_ANDROID_64) {
            return new Android64MemoryAccessor(var1);
         } else {
            if (IS_ANDROID_32) {
               var0 = new Android32MemoryAccessor(var1);
            }

            return var0;
         }
      } else {
         return new JvmMemoryAccessor(var1);
      }
   }

   static Object getObject(Object var0, long var1) {
      return MEMORY_ACCESSOR.getObject(var0, var1);
   }

   static Object getObject(Object[] var0, long var1) {
      return MEMORY_ACCESSOR.getObject(var0, OBJECT_ARRAY_BASE_OFFSET + var1 * OBJECT_ARRAY_INDEX_SCALE);
   }

   static Object getStaticObject(java.lang.reflect.Field var0) {
      return MEMORY_ACCESSOR.getStaticObject(var0);
   }

   static Unsafe getUnsafe() {
      Unsafe var3;
      try {
         PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
            public Unsafe run() throws Exception {
               Class var3 = Unsafe.class;
               java.lang.reflect.Field[] var4 = var3.getDeclaredFields();
               int var2 = var4.length;

               for(int var1 = 0; var1 < var2; ++var1) {
                  java.lang.reflect.Field var5 = var4[var1];
                  var5.setAccessible(true);
                  Object var6 = var5.get((Object)null);
                  if (var3.isInstance(var6)) {
                     return (Unsafe)var3.cast(var6);
                  }
               }

               return null;
            }
         };
         var3 = (Unsafe)AccessController.doPrivileged(var0);
      } finally {
         ;
      }

      return var3;
   }

   static boolean hasUnsafeArrayOperations() {
      return HAS_UNSAFE_ARRAY_OPERATIONS;
   }

   static boolean hasUnsafeByteBufferOperations() {
      return HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
   }

   static boolean isAndroid64() {
      return IS_ANDROID_64;
   }

   private static void logMissingMethod(Throwable var0) {
      Logger var3 = Logger.getLogger(UnsafeUtil.class.getName());
      Level var2 = Level.WARNING;
      StringBuilder var1 = new StringBuilder();
      var1.append("platform method missing - proto runtime falling back to safer methods: ");
      var1.append(var0);
      var3.log(var2, var1.toString());
   }

   static int mismatch(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var1 >= 0 && var3 >= 0 && var4 >= 0 && var1 + var4 <= var0.length && var3 + var4 <= var2.length) {
         int var6 = 0;
         int var5 = 0;
         if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            for(var6 = BYTE_ARRAY_ALIGNMENT + var1 & 7; var5 < var4 && (var6 & 7) != 0; ++var6) {
               if (var0[var1 + var5] != var2[var3 + var5]) {
                  return var5;
               }

               ++var5;
            }

            var6 = var5;

            while(true) {
               int var7 = var6;
               var6 = var6;
               if (var7 >= (var4 - var5 & -8) + var5) {
                  break;
               }

               long var8 = BYTE_ARRAY_BASE_OFFSET;
               long var12 = (long)var1;
               long var10 = (long)var7;
               var12 = getLong((Object)var0, var12 + var8 + var10);
               var8 = getLong((Object)var2, var8 + (long)var3 + var10);
               if (var12 != var8) {
                  return var7 + firstDifferingByteIndexNativeEndian(var12, var8);
               }

               var6 = var7 + 8;
            }
         }

         while(var6 < var4) {
            if (var0[var1 + var6] != var2[var3 + var6]) {
               return var6;
            }

            ++var6;
         }

         return -1;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   static long objectFieldOffset(java.lang.reflect.Field var0) {
      return MEMORY_ACCESSOR.objectFieldOffset(var0);
   }

   static void putBoolean(Object var0, long var1, boolean var3) {
      MEMORY_ACCESSOR.putBoolean(var0, var1, var3);
   }

   static void putBoolean(boolean[] var0, long var1, boolean var3) {
      MEMORY_ACCESSOR.putBoolean(var0, BOOLEAN_ARRAY_BASE_OFFSET + var1 * BOOLEAN_ARRAY_INDEX_SCALE, var3);
   }

   private static void putBooleanBigEndian(Object var0, long var1, boolean var3) {
      putByteBigEndian(var0, var1, (byte)var3);
   }

   private static void putBooleanLittleEndian(Object var0, long var1, boolean var3) {
      putByteLittleEndian(var0, var1, (byte)var3);
   }

   static void putByte(long var0, byte var2) {
      MEMORY_ACCESSOR.putByte(var0, var2);
   }

   static void putByte(Object var0, long var1, byte var3) {
      MEMORY_ACCESSOR.putByte(var0, var1, var3);
   }

   static void putByte(byte[] var0, long var1, byte var3) {
      MEMORY_ACCESSOR.putByte(var0, BYTE_ARRAY_BASE_OFFSET + var1, var3);
   }

   private static void putByteBigEndian(Object var0, long var1, byte var3) {
      long var6 = -4L & var1;
      int var4 = getInt(var0, var6);
      int var5 = (~((int)var1) & 3) << 3;
      putInt(var0, var6, (255 & var3) << var5 | var4 & ~(255 << var5));
   }

   private static void putByteLittleEndian(Object var0, long var1, byte var3) {
      long var6 = -4L & var1;
      int var4 = getInt(var0, var6);
      int var5 = ((int)var1 & 3) << 3;
      putInt(var0, var6, (255 & var3) << var5 | var4 & ~(255 << var5));
   }

   static void putDouble(Object var0, long var1, double var3) {
      MEMORY_ACCESSOR.putDouble(var0, var1, var3);
   }

   static void putDouble(double[] var0, long var1, double var3) {
      MEMORY_ACCESSOR.putDouble(var0, DOUBLE_ARRAY_BASE_OFFSET + var1 * DOUBLE_ARRAY_INDEX_SCALE, var3);
   }

   static void putFloat(Object var0, long var1, float var3) {
      MEMORY_ACCESSOR.putFloat(var0, var1, var3);
   }

   static void putFloat(float[] var0, long var1, float var3) {
      MEMORY_ACCESSOR.putFloat(var0, FLOAT_ARRAY_BASE_OFFSET + var1 * FLOAT_ARRAY_INDEX_SCALE, var3);
   }

   static void putInt(long var0, int var2) {
      MEMORY_ACCESSOR.putInt(var0, var2);
   }

   static void putInt(Object var0, long var1, int var3) {
      MEMORY_ACCESSOR.putInt(var0, var1, var3);
   }

   static void putInt(int[] var0, long var1, int var3) {
      MEMORY_ACCESSOR.putInt(var0, INT_ARRAY_BASE_OFFSET + var1 * INT_ARRAY_INDEX_SCALE, var3);
   }

   static void putLong(long var0, long var2) {
      MEMORY_ACCESSOR.putLong(var0, var2);
   }

   static void putLong(Object var0, long var1, long var3) {
      MEMORY_ACCESSOR.putLong(var0, var1, var3);
   }

   static void putLong(long[] var0, long var1, long var3) {
      MEMORY_ACCESSOR.putLong(var0, LONG_ARRAY_BASE_OFFSET + var1 * LONG_ARRAY_INDEX_SCALE, var3);
   }

   static void putObject(Object var0, long var1, Object var3) {
      MEMORY_ACCESSOR.putObject(var0, var1, var3);
   }

   static void putObject(Object[] var0, long var1, Object var3) {
      MEMORY_ACCESSOR.putObject(var0, OBJECT_ARRAY_BASE_OFFSET + var1 * OBJECT_ARRAY_INDEX_SCALE, var3);
   }

   private static boolean supportsUnsafeArrayOperations() {
      MemoryAccessor var0 = MEMORY_ACCESSOR;
      return var0 == null ? false : var0.supportsUnsafeArrayOperations();
   }

   private static boolean supportsUnsafeByteBufferOperations() {
      MemoryAccessor var0 = MEMORY_ACCESSOR;
      return var0 == null ? false : var0.supportsUnsafeByteBufferOperations();
   }

   private static final class Android32MemoryAccessor extends MemoryAccessor {
      private static final long SMALL_ADDRESS_MASK = -1L;

      Android32MemoryAccessor(Unsafe var1) {
         super(var1);
      }

      private static int smallAddress(long var0) {
         return (int)(var0 & -1L);
      }

      public void copyMemory(long var1, byte[] var3, long var4, long var6) {
         throw new UnsupportedOperationException();
      }

      public void copyMemory(byte[] var1, long var2, long var4, long var6) {
         throw new UnsupportedOperationException();
      }

      public boolean getBoolean(Object var1, long var2) {
         return UnsafeUtil.IS_BIG_ENDIAN ? UnsafeUtil.getBooleanBigEndian(var1, var2) : UnsafeUtil.getBooleanLittleEndian(var1, var2);
      }

      public byte getByte(long var1) {
         throw new UnsupportedOperationException();
      }

      public byte getByte(Object var1, long var2) {
         return UnsafeUtil.IS_BIG_ENDIAN ? UnsafeUtil.getByteBigEndian(var1, var2) : UnsafeUtil.getByteLittleEndian(var1, var2);
      }

      public double getDouble(Object var1, long var2) {
         return Double.longBitsToDouble(this.getLong(var1, var2));
      }

      public float getFloat(Object var1, long var2) {
         return Float.intBitsToFloat(this.getInt(var1, var2));
      }

      public int getInt(long var1) {
         throw new UnsupportedOperationException();
      }

      public long getLong(long var1) {
         throw new UnsupportedOperationException();
      }

      public Object getStaticObject(java.lang.reflect.Field var1) {
         try {
            Object var3 = var1.get((Object)null);
            return var3;
         } catch (IllegalAccessException var2) {
            return null;
         }
      }

      public void putBoolean(Object var1, long var2, boolean var4) {
         if (UnsafeUtil.IS_BIG_ENDIAN) {
            UnsafeUtil.putBooleanBigEndian(var1, var2, var4);
         } else {
            UnsafeUtil.putBooleanLittleEndian(var1, var2, var4);
         }

      }

      public void putByte(long var1, byte var3) {
         throw new UnsupportedOperationException();
      }

      public void putByte(Object var1, long var2, byte var4) {
         if (UnsafeUtil.IS_BIG_ENDIAN) {
            UnsafeUtil.putByteBigEndian(var1, var2, var4);
         } else {
            UnsafeUtil.putByteLittleEndian(var1, var2, var4);
         }

      }

      public void putDouble(Object var1, long var2, double var4) {
         this.putLong(var1, var2, Double.doubleToLongBits(var4));
      }

      public void putFloat(Object var1, long var2, float var4) {
         this.putInt(var1, var2, Float.floatToIntBits(var4));
      }

      public void putInt(long var1, int var3) {
         throw new UnsupportedOperationException();
      }

      public void putLong(long var1, long var3) {
         throw new UnsupportedOperationException();
      }

      public boolean supportsUnsafeByteBufferOperations() {
         return false;
      }
   }

   private static final class Android64MemoryAccessor extends MemoryAccessor {
      Android64MemoryAccessor(Unsafe var1) {
         super(var1);
      }

      public void copyMemory(long var1, byte[] var3, long var4, long var6) {
         throw new UnsupportedOperationException();
      }

      public void copyMemory(byte[] var1, long var2, long var4, long var6) {
         throw new UnsupportedOperationException();
      }

      public boolean getBoolean(Object var1, long var2) {
         return UnsafeUtil.IS_BIG_ENDIAN ? UnsafeUtil.getBooleanBigEndian(var1, var2) : UnsafeUtil.getBooleanLittleEndian(var1, var2);
      }

      public byte getByte(long var1) {
         throw new UnsupportedOperationException();
      }

      public byte getByte(Object var1, long var2) {
         return UnsafeUtil.IS_BIG_ENDIAN ? UnsafeUtil.getByteBigEndian(var1, var2) : UnsafeUtil.getByteLittleEndian(var1, var2);
      }

      public double getDouble(Object var1, long var2) {
         return Double.longBitsToDouble(this.getLong(var1, var2));
      }

      public float getFloat(Object var1, long var2) {
         return Float.intBitsToFloat(this.getInt(var1, var2));
      }

      public int getInt(long var1) {
         throw new UnsupportedOperationException();
      }

      public long getLong(long var1) {
         throw new UnsupportedOperationException();
      }

      public Object getStaticObject(java.lang.reflect.Field var1) {
         try {
            Object var3 = var1.get((Object)null);
            return var3;
         } catch (IllegalAccessException var2) {
            return null;
         }
      }

      public void putBoolean(Object var1, long var2, boolean var4) {
         if (UnsafeUtil.IS_BIG_ENDIAN) {
            UnsafeUtil.putBooleanBigEndian(var1, var2, var4);
         } else {
            UnsafeUtil.putBooleanLittleEndian(var1, var2, var4);
         }

      }

      public void putByte(long var1, byte var3) {
         throw new UnsupportedOperationException();
      }

      public void putByte(Object var1, long var2, byte var4) {
         if (UnsafeUtil.IS_BIG_ENDIAN) {
            UnsafeUtil.putByteBigEndian(var1, var2, var4);
         } else {
            UnsafeUtil.putByteLittleEndian(var1, var2, var4);
         }

      }

      public void putDouble(Object var1, long var2, double var4) {
         this.putLong(var1, var2, Double.doubleToLongBits(var4));
      }

      public void putFloat(Object var1, long var2, float var4) {
         this.putInt(var1, var2, Float.floatToIntBits(var4));
      }

      public void putInt(long var1, int var3) {
         throw new UnsupportedOperationException();
      }

      public void putLong(long var1, long var3) {
         throw new UnsupportedOperationException();
      }

      public boolean supportsUnsafeByteBufferOperations() {
         return false;
      }
   }

   private static final class JvmMemoryAccessor extends MemoryAccessor {
      JvmMemoryAccessor(Unsafe var1) {
         super(var1);
      }

      public void copyMemory(long var1, byte[] var3, long var4, long var6) {
         this.unsafe.copyMemory((Object)null, var1, var3, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + var4, var6);
      }

      public void copyMemory(byte[] var1, long var2, long var4, long var6) {
         this.unsafe.copyMemory(var1, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + var2, (Object)null, var4, var6);
      }

      public boolean getBoolean(Object var1, long var2) {
         return this.unsafe.getBoolean(var1, var2);
      }

      public byte getByte(long var1) {
         return this.unsafe.getByte(var1);
      }

      public byte getByte(Object var1, long var2) {
         return this.unsafe.getByte(var1, var2);
      }

      public double getDouble(Object var1, long var2) {
         return this.unsafe.getDouble(var1, var2);
      }

      public float getFloat(Object var1, long var2) {
         return this.unsafe.getFloat(var1, var2);
      }

      public int getInt(long var1) {
         return this.unsafe.getInt(var1);
      }

      public long getLong(long var1) {
         return this.unsafe.getLong(var1);
      }

      public Object getStaticObject(java.lang.reflect.Field var1) {
         return this.getObject(this.unsafe.staticFieldBase(var1), this.unsafe.staticFieldOffset(var1));
      }

      public void putBoolean(Object var1, long var2, boolean var4) {
         this.unsafe.putBoolean(var1, var2, var4);
      }

      public void putByte(long var1, byte var3) {
         this.unsafe.putByte(var1, var3);
      }

      public void putByte(Object var1, long var2, byte var4) {
         this.unsafe.putByte(var1, var2, var4);
      }

      public void putDouble(Object var1, long var2, double var4) {
         this.unsafe.putDouble(var1, var2, var4);
      }

      public void putFloat(Object var1, long var2, float var4) {
         this.unsafe.putFloat(var1, var2, var4);
      }

      public void putInt(long var1, int var3) {
         this.unsafe.putInt(var1, var3);
      }

      public void putLong(long var1, long var3) {
         this.unsafe.putLong(var1, var3);
      }

      public boolean supportsUnsafeArrayOperations() {
         if (!super.supportsUnsafeArrayOperations()) {
            return false;
         } else {
            try {
               Class var1 = this.unsafe.getClass();
               var1.getMethod("getByte", Object.class, Long.TYPE);
               var1.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
               var1.getMethod("getBoolean", Object.class, Long.TYPE);
               var1.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
               var1.getMethod("getFloat", Object.class, Long.TYPE);
               var1.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
               var1.getMethod("getDouble", Object.class, Long.TYPE);
               var1.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
               return true;
            } catch (Throwable var3) {
               UnsafeUtil.logMissingMethod(var3);
               return false;
            }
         }
      }

      public boolean supportsUnsafeByteBufferOperations() {
         if (!super.supportsUnsafeByteBufferOperations()) {
            return false;
         } else {
            try {
               Class var1 = this.unsafe.getClass();
               var1.getMethod("getByte", Long.TYPE);
               var1.getMethod("putByte", Long.TYPE, Byte.TYPE);
               var1.getMethod("getInt", Long.TYPE);
               var1.getMethod("putInt", Long.TYPE, Integer.TYPE);
               var1.getMethod("getLong", Long.TYPE);
               var1.getMethod("putLong", Long.TYPE, Long.TYPE);
               var1.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
               var1.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
               return true;
            } catch (Throwable var3) {
               UnsafeUtil.logMissingMethod(var3);
               return false;
            }
         }
      }
   }

   private abstract static class MemoryAccessor {
      Unsafe unsafe;

      MemoryAccessor(Unsafe var1) {
         this.unsafe = var1;
      }

      public final int arrayBaseOffset(Class<?> var1) {
         return this.unsafe.arrayBaseOffset(var1);
      }

      public final int arrayIndexScale(Class<?> var1) {
         return this.unsafe.arrayIndexScale(var1);
      }

      public abstract void copyMemory(long var1, byte[] var3, long var4, long var6);

      public abstract void copyMemory(byte[] var1, long var2, long var4, long var6);

      public abstract boolean getBoolean(Object var1, long var2);

      public abstract byte getByte(long var1);

      public abstract byte getByte(Object var1, long var2);

      public abstract double getDouble(Object var1, long var2);

      public abstract float getFloat(Object var1, long var2);

      public abstract int getInt(long var1);

      public final int getInt(Object var1, long var2) {
         return this.unsafe.getInt(var1, var2);
      }

      public abstract long getLong(long var1);

      public final long getLong(Object var1, long var2) {
         return this.unsafe.getLong(var1, var2);
      }

      public final Object getObject(Object var1, long var2) {
         return this.unsafe.getObject(var1, var2);
      }

      public abstract Object getStaticObject(java.lang.reflect.Field var1);

      public final long objectFieldOffset(java.lang.reflect.Field var1) {
         return this.unsafe.objectFieldOffset(var1);
      }

      public abstract void putBoolean(Object var1, long var2, boolean var4);

      public abstract void putByte(long var1, byte var3);

      public abstract void putByte(Object var1, long var2, byte var4);

      public abstract void putDouble(Object var1, long var2, double var4);

      public abstract void putFloat(Object var1, long var2, float var4);

      public abstract void putInt(long var1, int var3);

      public final void putInt(Object var1, long var2, int var4) {
         this.unsafe.putInt(var1, var2, var4);
      }

      public abstract void putLong(long var1, long var3);

      public final void putLong(Object var1, long var2, long var4) {
         this.unsafe.putLong(var1, var2, var4);
      }

      public final void putObject(Object var1, long var2, Object var4) {
         this.unsafe.putObject(var1, var2, var4);
      }

      public boolean supportsUnsafeArrayOperations() {
         Unsafe var1 = this.unsafe;
         if (var1 == null) {
            return false;
         } else {
            try {
               Class var4 = var1.getClass();
               var4.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
               var4.getMethod("arrayBaseOffset", Class.class);
               var4.getMethod("arrayIndexScale", Class.class);
               var4.getMethod("getInt", Object.class, Long.TYPE);
               var4.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
               var4.getMethod("getLong", Object.class, Long.TYPE);
               var4.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
               var4.getMethod("getObject", Object.class, Long.TYPE);
               var4.getMethod("putObject", Object.class, Long.TYPE, Object.class);
               return true;
            } catch (Throwable var3) {
               UnsafeUtil.logMissingMethod(var3);
               return false;
            }
         }
      }

      public boolean supportsUnsafeByteBufferOperations() {
         Unsafe var1 = this.unsafe;
         if (var1 == null) {
            return false;
         } else {
            java.lang.reflect.Field var5;
            try {
               Class var4 = var1.getClass();
               var4.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
               var4.getMethod("getLong", Object.class, Long.TYPE);
               var5 = UnsafeUtil.bufferAddressField();
            } catch (Throwable var3) {
               UnsafeUtil.logMissingMethod(var3);
               return false;
            }

            return var5 != null;
         }
      }
   }
}
