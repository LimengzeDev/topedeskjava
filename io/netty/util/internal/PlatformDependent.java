package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.SpscLinkedAtomicQueue;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PlatformDependent {
   static final boolean $assertionsDisabled = false;
   private static final int ADDRESS_SIZE;
   public static final boolean BIG_ENDIAN_NATIVE_ORDER;
   private static final int BIT_MODE;
   private static final long BYTE_ARRAY_BASE_OFFSET;
   private static final boolean CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
   private static final Cleaner CLEANER;
   private static final boolean DIRECT_BUFFER_PREFERRED;
   private static final AtomicLong DIRECT_MEMORY_COUNTER;
   private static final long DIRECT_MEMORY_LIMIT;
   private static final boolean IS_OSX;
   private static final boolean IS_WINDOWS;
   private static final int MAX_ALLOWED_MPSC_CAPACITY = 1073741824;
   private static final long MAX_DIRECT_MEMORY;
   private static final Pattern MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN;
   private static final boolean MAYBE_SUPER_USER;
   private static final int MIN_MAX_MPSC_CAPACITY = 2048;
   private static final int MPSC_CHUNK_SIZE = 1024;
   private static final Cleaner NOOP;
   private static final String NORMALIZED_ARCH;
   private static final String NORMALIZED_OS;
   private static final ThreadLocalRandomProvider RANDOM_PROVIDER;
   private static final File TMPDIR;
   private static final int UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
   private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
   private static final boolean USE_DIRECT_BUFFER_NO_CLEANER;
   private static final InternalLogger logger;

   static {
      InternalLogger var6 = InternalLoggerFactory.getInstance(PlatformDependent.class);
      logger = var6;
      MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN = Pattern.compile("\\s*-XX:MaxDirectMemorySize\\s*=\\s*([0-9]+)\\s*([kKmMgG]?)\\s*$");
      IS_WINDOWS = isWindows0();
      IS_OSX = isOsx0();
      CAN_ENABLE_TCP_NODELAY_BY_DEFAULT = isAndroid() ^ true;
      Throwable var5 = unsafeUnavailabilityCause0();
      UNSAFE_UNAVAILABILITY_CAUSE = var5;
      boolean var1;
      if (var5 == null && !SystemPropertyUtil.getBoolean("io.netty.noPreferDirect", false)) {
         var1 = true;
      } else {
         var1 = false;
      }

      DIRECT_BUFFER_PREFERRED = var1;
      MAX_DIRECT_MEMORY = maxDirectMemory0();
      BYTE_ARRAY_BASE_OFFSET = byteArrayBaseOffset0();
      TMPDIR = tmpdir0();
      BIT_MODE = bitMode0();
      NORMALIZED_ARCH = normalizeArch(SystemPropertyUtil.get("os.arch", ""));
      NORMALIZED_OS = normalizeOs(SystemPropertyUtil.get("os.name", ""));
      ADDRESS_SIZE = addressSize0();
      boolean var2;
      if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
         var2 = true;
      } else {
         var2 = false;
      }

      BIG_ENDIAN_NATIVE_ORDER = var2;
      Object var7 = new Cleaner() {
         public void freeDirectBuffer(ByteBuffer var1) {
         }
      };
      NOOP = (Cleaner)var7;
      if (javaVersion() >= 7) {
         RANDOM_PROVIDER = new ThreadLocalRandomProvider() {
            public Random current() {
               return java.util.concurrent.ThreadLocalRandom.current();
            }
         };
      } else {
         RANDOM_PROVIDER = new ThreadLocalRandomProvider() {
            public Random current() {
               return ThreadLocalRandom.current();
            }
         };
      }

      if (var6.isDebugEnabled()) {
         var6.debug("-Dio.netty.noPreferDirect: {}", (Object)(var1 ^ true));
      }

      if (!hasUnsafe() && !isAndroid() && !PlatformDependent0.isExplicitNoUnsafe()) {
         var6.info("Your platform does not provide complete low-level API for accessing direct buffers reliably. Unless explicitly requested, heap buffer will always be preferred to avoid potential system instability.");
      }

      long var3 = SystemPropertyUtil.getLong("io.netty.maxDirectMemory", -1L);
      long var8;
      int var0 = (var8 = var3 - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (var0 != 0 && hasUnsafe() && PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
         USE_DIRECT_BUFFER_NO_CLEANER = true;
         if (var0 < 0) {
            var3 = maxDirectMemory0();
            if (var3 <= 0L) {
               DIRECT_MEMORY_COUNTER = null;
            } else {
               DIRECT_MEMORY_COUNTER = new AtomicLong();
            }
         } else {
            DIRECT_MEMORY_COUNTER = new AtomicLong();
         }
      } else {
         USE_DIRECT_BUFFER_NO_CLEANER = false;
         DIRECT_MEMORY_COUNTER = null;
      }

      DIRECT_MEMORY_LIMIT = var3;
      var6.debug("-Dio.netty.maxDirectMemory: {} bytes", (Object)var3);
      var0 = SystemPropertyUtil.getInt("io.netty.uninitializedArrayAllocationThreshold", 1024);
      if (javaVersion() < 9 || !PlatformDependent0.hasAllocateArrayMethod()) {
         var0 = -1;
      }

      UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD = var0;
      var6.debug("-Dio.netty.uninitializedArrayAllocationThreshold: {}", (Object)var0);
      MAYBE_SUPER_USER = maybeSuperUser0();
      if (!isAndroid() && hasUnsafe()) {
         if (javaVersion() >= 9) {
            if (CleanerJava9.isSupported()) {
               var7 = new CleanerJava9();
            }

            CLEANER = (Cleaner)var7;
         } else {
            if (CleanerJava6.isSupported()) {
               var7 = new CleanerJava6();
            }

            CLEANER = (Cleaner)var7;
         }
      } else {
         CLEANER = (Cleaner)var7;
      }

   }

   private PlatformDependent() {
   }

   public static int addressSize() {
      return ADDRESS_SIZE;
   }

   private static int addressSize0() {
      return !hasUnsafe() ? -1 : PlatformDependent0.addressSize();
   }

   public static ByteBuffer allocateDirectNoCleaner(int var0) {
      incrementMemoryCounter(var0);

      try {
         ByteBuffer var1 = PlatformDependent0.allocateDirectNoCleaner(var0);
         return var1;
      } catch (Throwable var3) {
         decrementMemoryCounter(var0);
         throwException(var3);
         return null;
      }
   }

   public static long allocateMemory(long var0) {
      return PlatformDependent0.allocateMemory(var0);
   }

   public static byte[] allocateUninitializedArray(int var0) {
      int var1 = UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
      byte[] var2;
      if (var1 >= 0 && var1 <= var0) {
         var2 = PlatformDependent0.allocateUninitializedArray(var0);
      } else {
         var2 = new byte[var0];
      }

      return var2;
   }

   public static int bitMode() {
      return BIT_MODE;
   }

   private static int bitMode0() {
      int var0 = SystemPropertyUtil.getInt("io.netty.bitMode", 0);
      if (var0 > 0) {
         logger.debug("-Dio.netty.bitMode: {}", (Object)var0);
         return var0;
      } else {
         var0 = SystemPropertyUtil.getInt("sun.arch.data.model", 0);
         if (var0 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (sun.arch.data.model)", (Object)var0);
            return var0;
         } else {
            var0 = SystemPropertyUtil.getInt("com.ibm.vm.bitmode", 0);
            if (var0 > 0) {
               logger.debug("-Dio.netty.bitMode: {} (com.ibm.vm.bitmode)", (Object)var0);
               return var0;
            } else {
               String var1 = SystemPropertyUtil.get("os.arch", "").toLowerCase(Locale.US).trim();
               if (!"amd64".equals(var1) && !"x86_64".equals(var1)) {
                  if ("i386".equals(var1) || "i486".equals(var1) || "i586".equals(var1) || "i686".equals(var1)) {
                     var0 = 32;
                  }
               } else {
                  var0 = 64;
               }

               if (var0 > 0) {
                  logger.debug("-Dio.netty.bitMode: {} (os.arch: {})", var0, var1);
               }

               var1 = SystemPropertyUtil.get("java.vm.name", "").toLowerCase(Locale.US);
               Matcher var2 = Pattern.compile("([1-9][0-9]+)-?bit").matcher(var1);
               return var2.find() ? Integer.parseInt(var2.group(1)) : 64;
            }
         }
      }
   }

   private static long byteArrayBaseOffset0() {
      return !hasUnsafe() ? -1L : PlatformDependent0.byteArrayBaseOffset();
   }

   public static boolean canEnableTcpNoDelayByDefault() {
      return CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
   }

   public static void copyMemory(long var0, long var2, long var4) {
      PlatformDependent0.copyMemory(var0, var2, var4);
   }

   public static void copyMemory(long var0, byte[] var2, int var3, long var4) {
      PlatformDependent0.copyMemory((Object)null, var0, var2, BYTE_ARRAY_BASE_OFFSET + (long)var3, var4);
   }

   public static void copyMemory(byte[] var0, int var1, long var2, long var4) {
      PlatformDependent0.copyMemory(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, (Object)null, var2, var4);
   }

   private static void decrementMemoryCounter(int var0) {
      AtomicLong var1 = DIRECT_MEMORY_COUNTER;
      if (var1 != null) {
         var1.addAndGet((long)(-var0));
      }

   }

   public static ByteBuffer directBuffer(long var0, int var2) {
      if (PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
         return PlatformDependent0.newDirectBuffer(var0, var2);
      } else {
         throw new UnsupportedOperationException("sun.misc.Unsafe or java.nio.DirectByteBuffer.<init>(long, int) not available");
      }
   }

   public static long directBufferAddress(ByteBuffer var0) {
      return PlatformDependent0.directBufferAddress(var0);
   }

   public static boolean directBufferPreferred() {
      return DIRECT_BUFFER_PREFERRED;
   }

   public static boolean equals(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      boolean var5;
      if (hasUnsafe() && PlatformDependent0.unalignedAccess()) {
         var5 = PlatformDependent0.equals(var0, var1, var2, var3, var4);
      } else {
         var5 = equalsSafe(var0, var1, var2, var3, var4);
      }

      return var5;
   }

   public static int equalsConstantTime(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (hasUnsafe() && PlatformDependent0.unalignedAccess()) {
         var1 = PlatformDependent0.equalsConstantTime(var0, var1, var2, var3, var4);
      } else {
         var1 = ConstantTimeUtils.equalsConstantTime(var0, var1, var2, var3, var4);
      }

      return var1;
   }

   private static boolean equalsSafe(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      int var5 = var3;

      for(var3 = var1; var3 < var4 + var1; ++var5) {
         if (var0[var3] != var2[var5]) {
            return false;
         }

         ++var3;
      }

      return true;
   }

   public static void freeDirectBuffer(ByteBuffer var0) {
      CLEANER.freeDirectBuffer(var0);
   }

   public static void freeDirectNoCleaner(ByteBuffer var0) {
      int var1 = var0.capacity();
      PlatformDependent0.freeMemory(PlatformDependent0.directBufferAddress(var0));
      decrementMemoryCounter(var1);
   }

   public static void freeMemory(long var0) {
      PlatformDependent0.freeMemory(var0);
   }

   public static byte getByte(long var0) {
      return PlatformDependent0.getByte(var0);
   }

   public static byte getByte(byte[] var0, int var1) {
      return PlatformDependent0.getByte(var0, var1);
   }

   public static ClassLoader getClassLoader(Class<?> var0) {
      return PlatformDependent0.getClassLoader(var0);
   }

   public static ClassLoader getContextClassLoader() {
      return PlatformDependent0.getContextClassLoader();
   }

   public static int getInt(long var0) {
      return PlatformDependent0.getInt(var0);
   }

   public static int getInt(Object var0, long var1) {
      return PlatformDependent0.getInt(var0, var1);
   }

   public static int getInt(byte[] var0, int var1) {
      return PlatformDependent0.getInt(var0, var1);
   }

   private static int getIntSafe(byte[] var0, int var1) {
      int var2;
      int var3;
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var3 = var0[var1] << 24 | (var0[var1 + 1] & 255) << 16 | (var0[var1 + 2] & 255) << 8;
         var2 = var0[var1 + 3] & 255;
         var1 = var3;
      } else {
         var2 = var0[var1] & 255 | (var0[var1 + 1] & 255) << 8 | (var0[var1 + 2] & 255) << 16;
         var3 = var0[var1 + 3] << 24;
         var1 = var2;
         var2 = var3;
      }

      return var2 | var1;
   }

   public static long getLong(long var0) {
      return PlatformDependent0.getLong(var0);
   }

   public static long getLong(byte[] var0, int var1) {
      return PlatformDependent0.getLong(var0, var1);
   }

   private static long getLongSafe(byte[] var0, int var1) {
      long var2;
      long var4;
      long var6;
      long var8;
      long var10;
      long var12;
      long var14;
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var6 = (long)var0[var1];
         var8 = (long)var0[var1 + 1];
         var10 = (long)var0[var1 + 2];
         var4 = (long)var0[var1 + 3];
         var14 = (long)var0[var1 + 4];
         var2 = (long)var0[var1 + 5];
         var12 = (long)var0[var1 + 6];
         return (long)var0[var1 + 7] & 255L | var6 << 56 | (var8 & 255L) << 48 | (var10 & 255L) << 40 | (var4 & 255L) << 32 | (var14 & 255L) << 24 | (var2 & 255L) << 16 | (var12 & 255L) << 8;
      } else {
         var12 = (long)var0[var1];
         var2 = (long)var0[var1 + 1];
         var10 = (long)var0[var1 + 2];
         var8 = (long)var0[var1 + 3];
         var6 = (long)var0[var1 + 4];
         var14 = (long)var0[var1 + 5];
         var4 = (long)var0[var1 + 6];
         return (long)var0[var1 + 7] << 56 | (var10 & 255L) << 16 | var12 & 255L | (var2 & 255L) << 8 | (var8 & 255L) << 24 | (var6 & 255L) << 32 | (var14 & 255L) << 40 | (var4 & 255L) << 48;
      }
   }

   public static short getShort(long var0) {
      return PlatformDependent0.getShort(var0);
   }

   public static short getShort(byte[] var0, int var1) {
      return PlatformDependent0.getShort(var0, var1);
   }

   private static short getShortSafe(byte[] var0, int var1) {
      int var2;
      int var3;
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var3 = var0[var1] << 8;
         var2 = var0[var1 + 1] & 255;
         var1 = var3;
      } else {
         var2 = var0[var1] & 255;
         var3 = var0[var1 + 1] << 8;
         var1 = var2;
         var2 = var3;
      }

      return (short)(var2 | var1);
   }

   public static ClassLoader getSystemClassLoader() {
      return PlatformDependent0.getSystemClassLoader();
   }

   public static Throwable getUnsafeUnavailabilityCause() {
      return UNSAFE_UNAVAILABILITY_CAUSE;
   }

   public static boolean hasDirectBufferNoCleanerConstructor() {
      return PlatformDependent0.hasDirectBufferNoCleanerConstructor();
   }

   public static boolean hasUnsafe() {
      boolean var0;
      if (UNSAFE_UNAVAILABILITY_CAUSE == null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static int hashCodeAscii(CharSequence var0) {
      int var4 = var0.length() & 7;
      int var3 = var0.length();
      int var2 = -1028477387;
      int var1 = var2;
      switch (var3) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
            break;
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
            var1 = hashCodeAsciiCompute(var0, var0.length() - 8, -1028477387);
            break;
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            var1 = hashCodeAsciiCompute(var0, var0.length() - 16, hashCodeAsciiCompute(var0, var0.length() - 8, -1028477387));
            break;
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
            var1 = hashCodeAsciiCompute(var0, var0.length() - 24, hashCodeAsciiCompute(var0, var0.length() - 16, hashCodeAsciiCompute(var0, var0.length() - 8, -1028477387)));
            break;
         default:
            var3 = var0.length() - 8;

            while(true) {
               var1 = var2;
               if (var3 < var4) {
                  break;
               }

               var2 = hashCodeAsciiCompute(var0, var3, var2);
               var3 -= 8;
            }
      }

      switch (var4) {
         case 1:
            var1 *= -862048943;
            var2 = hashCodeAsciiSanitizeByte(var0.charAt(0));
            break;
         case 2:
            var1 *= -862048943;
            var2 = hashCodeAsciiSanitizeShort(var0, 0);
            break;
         case 3:
            var1 = (var1 * -862048943 + hashCodeAsciiSanitizeByte(var0.charAt(0))) * 461845907;
            var2 = hashCodeAsciiSanitizeShort(var0, 1);
            break;
         case 4:
            var1 *= -862048943;
            var2 = hashCodeAsciiSanitizeInt(var0, 0);
            break;
         case 5:
            var1 = (var1 * -862048943 + hashCodeAsciiSanitizeByte(var0.charAt(0))) * 461845907;
            var2 = hashCodeAsciiSanitizeInt(var0, 1);
            break;
         case 6:
            var1 = (var1 * -862048943 + hashCodeAsciiSanitizeShort(var0, 0)) * 461845907;
            var2 = hashCodeAsciiSanitizeInt(var0, 2);
            break;
         case 7:
            var1 = ((var1 * -862048943 + hashCodeAsciiSanitizeByte(var0.charAt(0))) * 461845907 + hashCodeAsciiSanitizeShort(var0, 1)) * -862048943;
            var2 = hashCodeAsciiSanitizeInt(var0, 3);
            break;
         default:
            return var1;
      }

      return var1 + var2;
   }

   public static int hashCodeAscii(byte[] var0, int var1, int var2) {
      if (hasUnsafe() && PlatformDependent0.unalignedAccess()) {
         var1 = PlatformDependent0.hashCodeAscii(var0, var1, var2);
      } else {
         var1 = hashCodeAsciiSafe(var0, var1, var2);
      }

      return var1;
   }

   private static int hashCodeAsciiCompute(CharSequence var0, int var1, int var2) {
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var2 = var2 * -862048943 + hashCodeAsciiSanitizeInt(var0, var1 + 4) * 461845907;
         var1 = hashCodeAsciiSanitizeInt(var0, var1);
      } else {
         var2 = var2 * -862048943 + hashCodeAsciiSanitizeInt(var0, var1) * 461845907;
         var1 = hashCodeAsciiSanitizeInt(var0, var1 + 4);
      }

      return var2 + var1;
   }

   static int hashCodeAsciiSafe(byte[] var0, int var1, int var2) {
      int var4 = var2 & 7;
      var2 += var1 - 8;

      int var3;
      for(var3 = -1028477387; var2 >= var1 + var4; var2 -= 8) {
         var3 = PlatformDependent0.hashCodeAsciiCompute(getLongSafe(var0, var2), var3);
      }

      switch (var4) {
         case 1:
            var2 = var3 * -862048943;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(var0[var1]);
            break;
         case 2:
            var2 = var3 * -862048943;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(var0, var1));
            break;
         case 3:
            var2 = (var3 * -862048943 + PlatformDependent0.hashCodeAsciiSanitize(var0[var1])) * 461845907;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(var0, var1 + 1));
            break;
         case 4:
            var2 = var3 * -862048943;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(var0, var1));
            break;
         case 5:
            var2 = (var3 * -862048943 + PlatformDependent0.hashCodeAsciiSanitize(var0[var1])) * 461845907;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(var0, var1 + 1));
            break;
         case 6:
            var2 = (var3 * -862048943 + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(var0, var1))) * 461845907;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(var0, var1 + 2));
            break;
         case 7:
            var2 = ((var3 * -862048943 + PlatformDependent0.hashCodeAsciiSanitize(var0[var1])) * 461845907 + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(var0, var1 + 1))) * -862048943;
            var1 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(var0, var1 + 3));
            break;
         default:
            return var3;
      }

      return var2 + var1;
   }

   private static int hashCodeAsciiSanitizeByte(char var0) {
      return var0 & 31;
   }

   private static int hashCodeAsciiSanitizeInt(CharSequence var0, int var1) {
      int var2;
      int var3;
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var3 = var0.charAt(var1 + 3) & 31 | (var0.charAt(var1 + 2) & 31) << 8 | (var0.charAt(var1 + 1) & 31) << 16;
         var2 = (var0.charAt(var1) & 31) << 24;
         var1 = var3;
      } else {
         var3 = (var0.charAt(var1 + 3) & 31) << 24 | (var0.charAt(var1 + 2) & 31) << 16 | (var0.charAt(var1 + 1) & 31) << 8;
         var2 = var0.charAt(var1) & 31;
         var1 = var3;
      }

      return var2 | var1;
   }

   private static int hashCodeAsciiSanitizeShort(CharSequence var0, int var1) {
      int var2;
      if (BIG_ENDIAN_NATIVE_ORDER) {
         var2 = var0.charAt(var1 + 1) & 31;
         var1 = (var0.charAt(var1) & 31) << 8;
      } else {
         var2 = (var0.charAt(var1 + 1) & 31) << 8;
         var1 = var0.charAt(var1) & 31;
      }

      return var1 | var2;
   }

   private static void incrementMemoryCounter(int var0) {
      long var1;
      long var3;
      AtomicLong var7;
      if (DIRECT_MEMORY_COUNTER != null) {
         do {
            var7 = DIRECT_MEMORY_COUNTER;
            var1 = var7.get();
            var3 = (long)var0 + var1;
            long var5 = DIRECT_MEMORY_LIMIT;
            if (var3 > var5) {
               StringBuilder var8 = new StringBuilder();
               var8.append("failed to allocate ");
               var8.append(var0);
               var8.append(" byte(s) of direct memory (used: ");
               var8.append(var1);
               var8.append(", max: ");
               var8.append(var5);
               var8.append(')');
               throw new OutOfDirectMemoryError(var8.toString());
            }
         } while(!var7.compareAndSet(var1, var3));
      }

   }

   public static boolean isAndroid() {
      return PlatformDependent0.isAndroid();
   }

   public static boolean isOsx() {
      return IS_OSX;
   }

   private static boolean isOsx0() {
      String var1 = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
      boolean var0;
      if (!var1.startsWith("macosx") && !var1.startsWith("osx")) {
         var0 = false;
      } else {
         var0 = true;
      }

      if (var0) {
         logger.debug("Platform: MacOS");
      }

      return var0;
   }

   public static boolean isUnaligned() {
      return PlatformDependent0.isUnaligned();
   }

   public static boolean isWindows() {
      return IS_WINDOWS;
   }

   private static boolean isWindows0() {
      boolean var0 = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).contains("win");
      if (var0) {
         logger.debug("Platform: Windows");
      }

      return var0;
   }

   public static boolean isZero(byte[] var0, int var1, int var2) {
      boolean var3;
      if (hasUnsafe() && PlatformDependent0.unalignedAccess()) {
         var3 = PlatformDependent0.isZero(var0, var1, var2);
      } else {
         var3 = isZeroSafe(var0, var1, var2);
      }

      return var3;
   }

   private static boolean isZeroSafe(byte[] var0, int var1, int var2) {
      for(int var3 = var1; var3 < var2 + var1; ++var3) {
         if (var0[var3] != 0) {
            return false;
         }
      }

      return true;
   }

   public static int javaVersion() {
      return PlatformDependent0.javaVersion();
   }

   public static long maxDirectMemory() {
      return MAX_DIRECT_MEMORY;
   }

   private static long maxDirectMemory0() {
      ClassLoader var5;
      try {
         var5 = getSystemClassLoader();
      } finally {
         ;
      }

      long var3;
      label1588:
      try {
         var3 = ((Number)Class.forName("sun.misc.VM", true, var5).getDeclaredMethod("maxDirectMemory").invoke((Object)null)).longValue();
      } finally {
         var3 = 0L;
         break label1588;
      }

      if (var3 > 0L) {
         return var3;
      } else {
         long var1 = var3;

         label1598: {
            boolean var10001;
            Class var6;
            try {
               var6 = Class.forName("java.lang.management.ManagementFactory", true, var5);
            } catch (Throwable var137) {
               var10001 = false;
               break label1598;
            }

            var1 = var3;

            Class var140;
            try {
               var140 = Class.forName("java.lang.management.RuntimeMXBean", true, var5);
            } catch (Throwable var136) {
               var10001 = false;
               break label1598;
            }

            var1 = var3;

            Object var142;
            try {
               var142 = var6.getDeclaredMethod("getRuntimeMXBean").invoke((Object)null);
            } catch (Throwable var135) {
               var10001 = false;
               break label1598;
            }

            var1 = var3;

            List var141;
            try {
               var141 = (List)var140.getDeclaredMethod("getInputArguments").invoke(var142);
            } catch (Throwable var134) {
               var10001 = false;
               break label1598;
            }

            var1 = var3;

            int var0;
            try {
               var0 = var141.size() - 1;
            } catch (Throwable var132) {
               var10001 = false;
               break label1598;
            }

            Matcher var143;
            while(true) {
               var1 = var3;
               if (var0 < 0) {
                  break label1598;
               }

               var1 = var3;

               try {
                  var143 = MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN.matcher((CharSequence)var141.get(var0));
               } catch (Throwable var131) {
                  var10001 = false;
                  break label1598;
               }

               var1 = var3;

               try {
                  if (var143.matches()) {
                     break;
                  }
               } catch (Throwable var133) {
                  var10001 = false;
                  break label1598;
               }

               --var0;
            }

            var1 = var3;

            try {
               var3 = Long.parseLong(var143.group(1));
            } catch (Throwable var130) {
               var10001 = false;
               break label1598;
            }

            var1 = var3;

            char var139;
            try {
               var139 = var143.group(2).charAt(0);
            } catch (Throwable var129) {
               var10001 = false;
               break label1598;
            }

            label1539: {
               label1538: {
                  label1537: {
                     if (var139 != 'G') {
                        if (var139 == 'K') {
                           break label1537;
                        }

                        if (var139 == 'M') {
                           break label1538;
                        }

                        if (var139 != 'g') {
                           if (var139 != 'k') {
                              if (var139 != 'm') {
                                 var1 = var3;
                                 break label1598;
                              }
                              break label1538;
                           }
                           break label1537;
                        }
                     }

                     var1 = 1073741824L;
                     break label1539;
                  }

                  var1 = 1024L;
                  break label1539;
               }

               var1 = 1048576L;
            }

            var1 = var3 * var1;
         }

         if (var1 <= 0L) {
            var1 = Runtime.getRuntime().maxMemory();
            logger.debug("maxDirectMemory: {} bytes (maybe)", (Object)var1);
         } else {
            logger.debug("maxDirectMemory: {} bytes", (Object)var1);
         }

         return var1;
      }
   }

   public static boolean maybeSuperUser() {
      return MAYBE_SUPER_USER;
   }

   private static boolean maybeSuperUser0() {
      String var1 = SystemPropertyUtil.get("user.name");
      if (isWindows()) {
         return "Administrator".equals(var1);
      } else {
         boolean var0;
         if (!"root".equals(var1) && !"toor".equals(var1)) {
            var0 = false;
         } else {
            var0 = true;
         }

         return var0;
      }
   }

   public static <C> Deque<C> newConcurrentDeque() {
      return (Deque)(javaVersion() < 7 ? new LinkedBlockingDeque() : new ConcurrentLinkedDeque());
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap() {
      return new ConcurrentHashMap();
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int var0) {
      return new ConcurrentHashMap(var0);
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int var0, float var1) {
      return new ConcurrentHashMap(var0, var1);
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int var0, float var1, int var2) {
      return new ConcurrentHashMap(var0, var1, var2);
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(Map<? extends K, ? extends V> var0) {
      return new ConcurrentHashMap(var0);
   }

   public static <T> Queue<T> newFixedMpscQueue(int var0) {
      Object var1;
      if (hasUnsafe()) {
         var1 = new MpscArrayQueue(var0);
      } else {
         var1 = new MpscAtomicArrayQueue(var0);
      }

      return (Queue)var1;
   }

   public static LongCounter newLongCounter() {
      return (LongCounter)(javaVersion() >= 8 ? new LongAdderCounter() : new AtomicLongCounter());
   }

   public static <T> Queue<T> newMpscQueue() {
      return PlatformDependent.Mpsc.newMpscQueue();
   }

   public static <T> Queue<T> newMpscQueue(int var0) {
      return PlatformDependent.Mpsc.newMpscQueue(var0);
   }

   public static <T> Queue<T> newSpscQueue() {
      Object var0;
      if (hasUnsafe()) {
         var0 = new SpscLinkedQueue();
      } else {
         var0 = new SpscLinkedAtomicQueue();
      }

      return (Queue)var0;
   }

   private static String normalize(String var0) {
      return var0.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
   }

   private static String normalizeArch(String var0) {
      var0 = normalize(var0);
      if (var0.matches("^(x8664|amd64|ia32e|em64t|x64)$")) {
         return "x86_64";
      } else if (var0.matches("^(x8632|x86|i[3-6]86|ia32|x32)$")) {
         return "x86_32";
      } else if (var0.matches("^(ia64|itanium64)$")) {
         return "itanium_64";
      } else if (var0.matches("^(sparc|sparc32)$")) {
         return "sparc_32";
      } else if (var0.matches("^(sparcv9|sparc64)$")) {
         return "sparc_64";
      } else if (var0.matches("^(arm|arm32)$")) {
         return "arm_32";
      } else if ("aarch64".equals(var0)) {
         return "aarch_64";
      } else if (var0.matches("^(ppc|ppc32)$")) {
         return "ppc_32";
      } else if ("ppc64".equals(var0)) {
         return "ppc_64";
      } else if ("ppc64le".equals(var0)) {
         return "ppcle_64";
      } else if ("s390".equals(var0)) {
         return "s390_32";
      } else {
         return "s390x".equals(var0) ? "s390_64" : "unknown";
      }
   }

   private static String normalizeOs(String var0) {
      String var3 = normalize(var0);
      if (var3.startsWith("aix")) {
         return "aix";
      } else if (var3.startsWith("hpux")) {
         return "hpux";
      } else if (!var3.startsWith("os400") || var3.length() > 5 && Character.isDigit(var3.charAt(5))) {
         if (var3.startsWith("linux")) {
            return "linux";
         } else {
            boolean var1 = var3.startsWith("macosx");
            String var2 = "osx";
            var0 = var2;
            if (!var1) {
               if (var3.startsWith("osx")) {
                  var0 = var2;
               } else {
                  if (var3.startsWith("freebsd")) {
                     return "freebsd";
                  }

                  if (var3.startsWith("openbsd")) {
                     return "openbsd";
                  }

                  if (var3.startsWith("netbsd")) {
                     return "netbsd";
                  }

                  var1 = var3.startsWith("solaris");
                  var2 = "sunos";
                  var0 = var2;
                  if (!var1) {
                     if (!var3.startsWith("sunos")) {
                        if (var3.startsWith("windows")) {
                           return "windows";
                        }

                        return "unknown";
                     }

                     var0 = var2;
                  }
               }
            }

            return var0;
         }
      } else {
         return "os400";
      }
   }

   public static String normalizedArch() {
      return NORMALIZED_ARCH;
   }

   public static String normalizedOs() {
      return NORMALIZED_OS;
   }

   public static void putByte(long var0, byte var2) {
      PlatformDependent0.putByte(var0, var2);
   }

   public static void putByte(byte[] var0, int var1, byte var2) {
      PlatformDependent0.putByte(var0, var1, var2);
   }

   public static void putInt(long var0, int var2) {
      PlatformDependent0.putInt(var0, var2);
   }

   public static void putInt(byte[] var0, int var1, int var2) {
      PlatformDependent0.putInt(var0, var1, var2);
   }

   public static void putLong(long var0, long var2) {
      PlatformDependent0.putLong(var0, var2);
   }

   public static void putLong(byte[] var0, int var1, long var2) {
      PlatformDependent0.putLong(var0, var1, var2);
   }

   public static void putShort(long var0, short var2) {
      PlatformDependent0.putShort(var0, var2);
   }

   public static void putShort(byte[] var0, int var1, short var2) {
      PlatformDependent0.putShort(var0, var1, var2);
   }

   public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer var0, int var1) {
      int var2 = var1 - var0.capacity();
      incrementMemoryCounter(var2);

      try {
         var0 = PlatformDependent0.reallocateDirectNoCleaner(var0, var1);
         return var0;
      } catch (Throwable var4) {
         decrementMemoryCounter(var2);
         throwException(var4);
         return null;
      }
   }

   public static long reallocateMemory(long var0, long var2) {
      return PlatformDependent0.reallocateMemory(var0, var2);
   }

   public static void setMemory(long var0, long var2, byte var4) {
      PlatformDependent0.setMemory(var0, var2, var4);
   }

   public static void setMemory(byte[] var0, int var1, long var2, byte var4) {
      PlatformDependent0.setMemory(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, var2, var4);
   }

   public static Random threadLocalRandom() {
      return RANDOM_PROVIDER.current();
   }

   public static void throwException(Throwable var0) {
      if (hasUnsafe()) {
         PlatformDependent0.throwException(var0);
      } else {
         throwException0(var0);
      }

   }

   private static <E extends Throwable> void throwException0(Throwable var0) throws E {
      throw var0;
   }

   public static File tmpdir() {
      return TMPDIR;
   }

   private static File tmpdir0() {
      File var0;
      label1396: {
         boolean var10001;
         try {
            var0 = toDirectory(SystemPropertyUtil.get("io.netty.tmpdir"));
         } catch (Throwable var183) {
            var10001 = false;
            break label1396;
         }

         if (var0 != null) {
            label1357:
            try {
               logger.debug("-Dio.netty.tmpdir: {}", (Object)var0);
               return var0;
            } catch (Throwable var175) {
               var10001 = false;
               break label1357;
            }
         } else {
            label1392: {
               try {
                  var0 = toDirectory(SystemPropertyUtil.get("java.io.tmpdir"));
               } catch (Throwable var182) {
                  var10001 = false;
                  break label1392;
               }

               if (var0 != null) {
                  label1349:
                  try {
                     logger.debug("-Dio.netty.tmpdir: {} (java.io.tmpdir)", (Object)var0);
                     return var0;
                  } catch (Throwable var171) {
                     var10001 = false;
                     break label1349;
                  }
               } else {
                  label1388: {
                     label1400: {
                        try {
                           if (isWindows()) {
                              var0 = toDirectory(System.getenv("TEMP"));
                              break label1400;
                           }
                        } catch (Throwable var181) {
                           var10001 = false;
                           break label1388;
                        }

                        try {
                           var0 = toDirectory(System.getenv("TMPDIR"));
                        } catch (Throwable var177) {
                           var10001 = false;
                           break label1388;
                        }

                        if (var0 != null) {
                           try {
                              logger.debug("-Dio.netty.tmpdir: {} ($TMPDIR)", (Object)var0);
                              return var0;
                           } catch (Throwable var173) {
                              var10001 = false;
                              break label1388;
                           }
                        }
                        break label1388;
                     }

                     if (var0 != null) {
                        label1351:
                        try {
                           logger.debug("-Dio.netty.tmpdir: {} (%TEMP%)", (Object)var0);
                           return var0;
                        } catch (Throwable var172) {
                           var10001 = false;
                           break label1351;
                        }
                     } else {
                        label1401: {
                           String var184;
                           try {
                              var184 = System.getenv("USERPROFILE");
                           } catch (Throwable var180) {
                              var10001 = false;
                              break label1401;
                           }

                           if (var184 != null) {
                              label1404: {
                                 StringBuilder var1;
                                 File var185;
                                 try {
                                    var1 = new StringBuilder();
                                    var1.append(var184);
                                    var1.append("\\AppData\\Local\\Temp");
                                    var185 = toDirectory(var1.toString());
                                 } catch (Throwable var179) {
                                    var10001 = false;
                                    break label1404;
                                 }

                                 if (var185 != null) {
                                    label1355:
                                    try {
                                       logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\AppData\\Local\\Temp)", (Object)var185);
                                       return var185;
                                    } catch (Throwable var174) {
                                       var10001 = false;
                                       break label1355;
                                    }
                                 } else {
                                    label1402: {
                                       try {
                                          var1 = new StringBuilder();
                                          var1.append(var184);
                                          var1.append("\\Local Settings\\Temp");
                                          var0 = toDirectory(var1.toString());
                                       } catch (Throwable var178) {
                                          var10001 = false;
                                          break label1402;
                                       }

                                       if (var0 != null) {
                                          label1359:
                                          try {
                                             logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\Local Settings\\Temp)", (Object)var0);
                                             return var0;
                                          } catch (Throwable var176) {
                                             var10001 = false;
                                             break label1359;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (isWindows()) {
         var0 = new File("C:\\Windows\\Temp");
      } else {
         var0 = new File("/tmp");
      }

      logger.warn("Failed to get the temporary directory; falling back to: {}", (Object)var0);
      return var0;
   }

   private static File toDirectory(String var0) {
      if (var0 == null) {
         return null;
      } else {
         File var3 = new File(var0);
         var3.mkdirs();
         if (!var3.isDirectory()) {
            return null;
         } else {
            try {
               File var1 = var3.getAbsoluteFile();
               return var1;
            } catch (Exception var2) {
               return var3;
            }
         }
      }
   }

   private static Throwable unsafeUnavailabilityCause0() {
      if (isAndroid()) {
         logger.debug("sun.misc.Unsafe: unavailable (Android)");
         return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (Android)");
      } else {
         Throwable var1 = PlatformDependent0.getUnsafeUnavailabilityCause();
         if (var1 != null) {
            return var1;
         } else {
            Throwable var10000;
            label168: {
               boolean var0;
               boolean var10001;
               InternalLogger var2;
               try {
                  var0 = PlatformDependent0.hasUnsafe();
                  var2 = logger;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label168;
               }

               String var15;
               if (var0) {
                  var15 = "available";
               } else {
                  var15 = "unavailable";
               }

               try {
                  var2.debug("sun.misc.Unsafe: {}", (Object)var15);
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label168;
               }

               if (var0) {
                  var1 = null;
                  return var1;
               }

               label152:
               try {
                  var1 = PlatformDependent0.getUnsafeUnavailabilityCause();
                  return var1;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label152;
               }
            }

            var1 = var10000;
            logger.trace("Could not determine if Unsafe is available", var1);
            return new UnsupportedOperationException("Could not determine if Unsafe is available", var1);
         }
      }
   }

   public static boolean useDirectBufferNoCleaner() {
      return USE_DIRECT_BUFFER_NO_CLEANER;
   }

   private static final class AtomicLongCounter extends AtomicLong implements LongCounter {
      private static final long serialVersionUID = 4074772784610639305L;

      private AtomicLongCounter() {
      }

      // $FF: synthetic method
      AtomicLongCounter(Object var1) {
         this();
      }

      public void add(long var1) {
         this.addAndGet(var1);
      }

      public void decrement() {
         this.decrementAndGet();
      }

      public void increment() {
         this.incrementAndGet();
      }

      public long value() {
         return this.get();
      }
   }

   private static final class Mpsc {
      private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

      static {
         Object var0;
         if (PlatformDependent.hasUnsafe()) {
            var0 = AccessController.doPrivileged(new PrivilegedAction<Object>() {
               public Object run() {
                  return UnsafeAccess.UNSAFE;
               }
            });
         } else {
            var0 = null;
         }

         if (var0 == null) {
            PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
            USE_MPSC_CHUNKED_ARRAY_QUEUE = false;
         } else {
            PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: available");
            USE_MPSC_CHUNKED_ARRAY_QUEUE = true;
         }

      }

      static <T> Queue<T> newMpscQueue() {
         Object var0;
         if (USE_MPSC_CHUNKED_ARRAY_QUEUE) {
            var0 = new MpscUnboundedArrayQueue(1024);
         } else {
            var0 = new MpscUnboundedAtomicArrayQueue(1024);
         }

         return (Queue)var0;
      }

      static <T> Queue<T> newMpscQueue(int var0) {
         var0 = Math.max(Math.min(var0, 1073741824), 2048);
         Object var1;
         if (USE_MPSC_CHUNKED_ARRAY_QUEUE) {
            var1 = new MpscChunkedArrayQueue(1024, var0);
         } else {
            var1 = new MpscGrowableAtomicArrayQueue(1024, var0);
         }

         return (Queue)var1;
      }
   }

   private interface ThreadLocalRandomProvider {
      Random current();
   }
}
