package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

final class PlatformDependent0 {
   static final boolean $assertionsDisabled = false;
   private static final long ADDRESS_FIELD_OFFSET;
   private static final Method ALLOCATE_ARRAY_METHOD;
   private static final long BYTE_ARRAY_BASE_OFFSET;
   private static final Constructor<?> DIRECT_BUFFER_CONSTRUCTOR;
   private static final Throwable EXPLICIT_NO_UNSAFE_CAUSE;
   static final int HASH_CODE_ASCII_SEED = -1028477387;
   static final int HASH_CODE_C1 = -862048943;
   static final int HASH_CODE_C2 = 461845907;
   private static final Object INTERNAL_UNSAFE;
   private static final boolean IS_ANDROID;
   private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
   private static final int JAVA_VERSION;
   private static final boolean UNALIGNED;
   static final Unsafe UNSAFE;
   private static final long UNSAFE_COPY_THRESHOLD = 1048576L;
   private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
   private static final InternalLogger logger;

   static {
      Class var15 = byte[].class;
      InternalLogger var16 = InternalLoggerFactory.getInstance(PlatformDependent0.class);
      logger = var16;
      Throwable var3 = explicitNoUnsafeCause0();
      EXPLICIT_NO_UNSAFE_CAUSE = var3;
      JAVA_VERSION = javaVersion0();
      IS_ANDROID = isAndroid0();
      IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE = explicitTryReflectionSetAccessible0();
      Object var11 = null;
      Object var12 = null;
      Object var13 = null;
      Object var10 = null;
      long var0;
      Unsafe var4;
      Object var6;
      Object var8;
      ByteBuffer var9;
      Object var32;
      if (var3 != null) {
         var9 = null;
         var4 = null;
         var8 = var4;
         var6 = var3;
      } else {
         ByteBuffer var14 = ByteBuffer.allocateDirect(1);
         Object var33 = AccessController.doPrivileged(new PrivilegedAction<Object>() {
            public Object run() {
               // $FF: Couldn't be decompiled
            }
         });
         Unsafe var36;
         if (var33 instanceof Throwable) {
            var3 = (Throwable)var33;
            var16.debug("sun.misc.Unsafe.theUnsafe: unavailable", var3);
            var36 = null;
         } else {
            var36 = (Unsafe)var33;
            var16.debug("sun.misc.Unsafe.theUnsafe: available");
         }

         Throwable var5 = var3;
         var4 = var36;
         if (var36 != null) {
            var33 = AccessController.doPrivileged(new PrivilegedAction<Object>(var36) {
               final Unsafe val$finalUnsafe;

               {
                  this.val$finalUnsafe = var1;
               }

               public Object run() {
                  try {
                     this.val$finalUnsafe.getClass().getDeclaredMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
                     return null;
                  } catch (NoSuchMethodException var2) {
                     return var2;
                  } catch (SecurityException var3) {
                     return var3;
                  }
               }
            });
            if (var33 == null) {
               var16.debug("sun.misc.Unsafe.copyMemory: available");
               var5 = var3;
               var4 = var36;
            } else {
               var5 = (Throwable)var33;
               var16.debug("sun.misc.Unsafe.copyMemory: unavailable", var5);
               var4 = null;
            }
         }

         Unsafe var7;
         Field var34;
         if (var4 != null) {
            var32 = AccessController.doPrivileged(new PrivilegedAction<Object>(var4, var14) {
               final ByteBuffer val$direct;
               final Unsafe val$finalUnsafe;

               {
                  this.val$finalUnsafe = var1;
                  this.val$direct = var2;
               }

               public Object run() {
                  long var1;
                  Field var3;
                  try {
                     var3 = Buffer.class.getDeclaredField("address");
                     var1 = this.val$finalUnsafe.objectFieldOffset(var3);
                     var1 = this.val$finalUnsafe.getLong(this.val$direct, var1);
                  } catch (NoSuchFieldException var4) {
                     return var4;
                  } catch (SecurityException var5) {
                     return var5;
                  }

                  if (var1 == 0L) {
                     var3 = null;
                  }

                  return var3;
               }
            });
            if (var32 instanceof Field) {
               var34 = (Field)var32;
               var16.debug("java.nio.Buffer.address: available");
               var7 = var4;
            } else {
               var5 = (Throwable)var32;
               var16.debug("java.nio.Buffer.address: unavailable", var5);
               var7 = null;
               var34 = null;
            }
         } else {
            var34 = null;
            var7 = var4;
         }

         var6 = var5;
         var9 = var14;
         var4 = var7;
         var8 = var34;
         if (var7 != null) {
            var0 = (long)var7.arrayIndexScale(var15);
            var6 = var5;
            var9 = var14;
            var4 = var7;
            var8 = var34;
            if (var0 != 1L) {
               var16.debug("unsafe.arrayIndexScale is {} (expected: 1). Not using unsafe.", (Object)var0);
               var6 = new UnsupportedOperationException("Unexpected unsafe.arrayIndexScale");
               var4 = null;
               var8 = var34;
               var9 = var14;
            }
         }
      }

      UNSAFE_UNAVAILABILITY_CAUSE = (Throwable)var6;
      UNSAFE = var4;
      if (var4 == null) {
         ADDRESS_FIELD_OFFSET = -1L;
         BYTE_ARRAY_BASE_OFFSET = -1L;
         UNALIGNED = false;
         DIRECT_BUFFER_CONSTRUCTOR = null;
         ALLOCATE_ARRAY_METHOD = null;
         var32 = var13;
      } else {
         label356: {
            label347: {
               try {
                  PrivilegedAction var35 = new PrivilegedAction<Object>(var9) {
                     final ByteBuffer val$direct;

                     {
                        this.val$direct = var1;
                     }

                     public Object run() {
                        Constructor var1;
                        Throwable var2;
                        try {
                           var1 = this.val$direct.getClass().getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                           var2 = ReflectionUtil.trySetAccessible(var1, true);
                        } catch (NoSuchMethodException var3) {
                           return var3;
                        } catch (SecurityException var4) {
                           return var4;
                        }

                        return var2 != null ? var2 : var1;
                     }
                  };
                  var32 = AccessController.doPrivileged(var35);
                  if (var32 instanceof Constructor) {
                     var0 = var4.allocateMemory(1L);
                     break label347;
                  }

                  var16.debug("direct buffer constructor: unavailable", (Throwable)var32);
               } finally {
                  ;
               }

               var3 = null;
               var0 = -1L;
               break label356;
            }

            try {
               ((Constructor)var32).newInstance(var0, 1);
               var32 = (Constructor)var32;
               var16.debug("direct buffer constructor: available");
               break label356;
            } catch (IllegalAccessException | InvocationTargetException | InstantiationException var29) {
               var32 = var29;
            } finally {
               if (var0 != -1L) {
                  UNSAFE.freeMemory(var0);
               }

               throw var32;
            }

         }

         if (var0 != -1L) {
            UNSAFE.freeMemory(var0);
         }

         DIRECT_BUFFER_CONSTRUCTOR = var3;
         ADDRESS_FIELD_OFFSET = objectFieldOffset((Field)var8);
         BYTE_ARRAY_BASE_OFFSET = (long)UNSAFE.arrayBaseOffset(var15);
         var32 = AccessController.doPrivileged(new PrivilegedAction<Object>() {
            public Object run() {
               // $FF: Couldn't be decompiled
            }
         });
         boolean var2;
         if (var32 instanceof Boolean) {
            var2 = (Boolean)var32;
            logger.debug("java.nio.Bits.unaligned: available, {}", (Object)var2);
         } else {
            var2 = SystemPropertyUtil.get("os.arch", "").matches("^(i[3-6]86|x86(_64)?|x64|amd64)$");
            var3 = (Throwable)var32;
            logger.debug("java.nio.Bits.unaligned: unavailable {}", var2, var3);
         }

         UNALIGNED = var2;
         Method var38;
         if (javaVersion() < 9) {
            logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable prior to Java9");
            var32 = null;
            var38 = (Method)var12;
         } else {
            Object var37 = AccessController.doPrivileged(new PrivilegedAction<Object>() {
               public Object run() {
                  try {
                     Object var1 = PlatformDependent0.getClassLoader(PlatformDependent0.class).loadClass("jdk.internal.misc.Unsafe").getDeclaredMethod("getUnsafe").invoke((Object)null);
                     return var1;
                  } catch (Throwable var3) {
                     return var3;
                  }
               }
            });
            if (!(var37 instanceof Throwable)) {
               var6 = AccessController.doPrivileged(new PrivilegedAction<Object>(var37) {
                  final Object val$finalInternalUnsafe;

                  {
                     this.val$finalInternalUnsafe = var1;
                  }

                  public Object run() {
                     try {
                        Method var1 = this.val$finalInternalUnsafe.getClass().getDeclaredMethod("allocateUninitializedArray", Class.class, Integer.TYPE);
                        return var1;
                     } catch (NoSuchMethodException var2) {
                        return var2;
                     } catch (SecurityException var3) {
                        return var3;
                     }
                  }
               });
               var32 = var6;
               var38 = (Method)var10;
               if (var6 instanceof Method) {
                  label361: {
                     try {
                        var38 = (Method)var6;
                        byte[] var39 = (byte[])var38.invoke(var37, Byte.TYPE, 8);
                     } catch (IllegalAccessException var27) {
                        var32 = var27;
                        var38 = (Method)var10;
                        break label361;
                     } catch (InvocationTargetException var28) {
                        var32 = var28;
                        var38 = (Method)var10;
                        break label361;
                     }

                     var32 = var6;
                  }
               }

               var6 = var37;
               var37 = var32;
               var32 = var6;
            } else {
               var32 = null;
               var38 = (Method)var11;
            }

            if (var37 instanceof Throwable) {
               logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable", (Throwable)var37);
            } else {
               logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): available");
            }
         }

         ALLOCATE_ARRAY_METHOD = var38;
      }

      INTERNAL_UNSAFE = var32;
      InternalLogger var40 = logger;
      String var41;
      if (DIRECT_BUFFER_CONSTRUCTOR != null) {
         var41 = "available";
      } else {
         var41 = "unavailable";
      }

      var40.debug("java.nio.DirectByteBuffer.<init>(long, int): {}", (Object)var41);
   }

   private PlatformDependent0() {
   }

   static int addressSize() {
      return UNSAFE.addressSize();
   }

   static ByteBuffer allocateDirectNoCleaner(int var0) {
      return newDirectBuffer(UNSAFE.allocateMemory((long)var0), var0);
   }

   static long allocateMemory(long var0) {
      return UNSAFE.allocateMemory(var0);
   }

   static byte[] allocateUninitializedArray(int var0) {
      try {
         byte[] var1 = (byte[])ALLOCATE_ARRAY_METHOD.invoke(INTERNAL_UNSAFE, Byte.TYPE, var0);
         return var1;
      } catch (IllegalAccessException var2) {
         throw new Error(var2);
      } catch (InvocationTargetException var3) {
         throw new Error(var3);
      }
   }

   static long byteArrayBaseOffset() {
      return BYTE_ARRAY_BASE_OFFSET;
   }

   static void copyMemory(long var0, long var2, long var4) {
      while(var4 > 0L) {
         long var6 = Math.min(var4, 1048576L);
         UNSAFE.copyMemory(var0, var2, var6);
         var4 -= var6;
         var0 += var6;
         var2 += var6;
      }

   }

   static void copyMemory(Object var0, long var1, Object var3, long var4, long var6) {
      long var8 = var1;
      var1 = var4;

      for(var4 = var6; var4 > 0L; var1 += var6) {
         var6 = Math.min(var4, 1048576L);
         UNSAFE.copyMemory(var0, var8, var3, var1, var6);
         var4 -= var6;
         var8 += var6;
      }

   }

   static long directBufferAddress(ByteBuffer var0) {
      return getLong(var0, ADDRESS_FIELD_OFFSET);
   }

   static boolean equals(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var4 <= 0) {
         return true;
      } else {
         long var7 = BYTE_ARRAY_BASE_OFFSET;
         long var11 = (long)var1 + var7;
         long var13 = var7 + (long)var3;
         int var5 = var4 & 7;
         long var15 = (long)var5;
         var7 = (long)var4;
         long var9 = var11 - 8L + var7;

         Unsafe var17;
         for(var7 += var13 - 8L; var9 >= var15 + var11; var7 -= 8L) {
            var17 = UNSAFE;
            if (var17.getLong(var0, var9) != var17.getLong(var2, var7)) {
               return false;
            }

            var9 -= 8L;
         }

         var4 = var5;
         if (var5 >= 4) {
            var4 = var5 - 4;
            var17 = UNSAFE;
            var7 = (long)var4;
            if (var17.getInt(var0, var11 + var7) != var17.getInt(var2, var7 + var13)) {
               return false;
            }
         }

         boolean var6;
         if (var4 < 2) {
            if (var0[var1] == var2[var3]) {
               var6 = true;
            } else {
               var6 = false;
            }

            return var6;
         } else {
            var17 = UNSAFE;
            if (var17.getChar(var0, var11) == var17.getChar(var2, var13) && (var4 == 2 || var0[var1 + 2] == var2[var3 + 2])) {
               var6 = true;
            } else {
               var6 = false;
            }

            return var6;
         }
      }
   }

   static int equalsConstantTime(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      long var5 = BYTE_ARRAY_BASE_OFFSET;
      long var11 = (long)var1 + var5;
      long var13 = var5 + (long)var3;
      var1 = var4 & 7;
      long var15 = (long)var1;
      var5 = (long)var4;
      long var9 = var11 - 8L + var5;
      long var7 = var13 - 8L + var5;

      Unsafe var17;
      for(var5 = 0L; var9 >= var15 + var11; var7 -= 8L) {
         var17 = UNSAFE;
         var5 |= var17.getLong(var0, var9) ^ var17.getLong(var2, var7);
         var9 -= 8L;
      }

      switch (var1) {
         case 1:
            var17 = UNSAFE;
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getByte(var0, var11) ^ var17.getByte(var2, var13)) | var5, 0L);
         case 2:
            var17 = UNSAFE;
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getChar(var0, var11) ^ var17.getChar(var2, var13)) | var5, 0L);
         case 3:
            var17 = UNSAFE;
            var7 = (long)(var17.getChar(var0, var11 + 1L) ^ var17.getChar(var2, 1L + var13));
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getByte(var0, var11) ^ var17.getByte(var2, var13)) | var7 | var5, 0L);
         case 4:
            var17 = UNSAFE;
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getInt(var0, var11) ^ var17.getInt(var2, var13)) | var5, 0L);
         case 5:
            var17 = UNSAFE;
            var7 = (long)(var17.getInt(var0, var11 + 1L) ^ var17.getInt(var2, 1L + var13));
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getByte(var0, var11) ^ var17.getByte(var2, var13)) | var7 | var5, 0L);
         case 6:
            var17 = UNSAFE;
            var1 = var17.getInt(var0, var11 + 2L);
            var7 = (long)(var17.getInt(var2, 2L + var13) ^ var1);
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getChar(var0, var11) ^ var17.getChar(var2, var13)) | var7 | var5, 0L);
         case 7:
            var17 = UNSAFE;
            var7 = (long)(var17.getInt(var0, var11 + 3L) ^ var17.getInt(var2, 3L + var13));
            var9 = (long)(var17.getChar(var0, var11 + 1L) ^ var17.getChar(var2, 1L + var13));
            return ConstantTimeUtils.equalsConstantTime((long)(var17.getByte(var0, var11) ^ var17.getByte(var2, var13)) | var9 | var5 | var7, 0L);
         default:
            return ConstantTimeUtils.equalsConstantTime(var5, 0L);
      }
   }

   private static Throwable explicitNoUnsafeCause0() {
      boolean var0 = SystemPropertyUtil.getBoolean("io.netty.noUnsafe", false);
      InternalLogger var2 = logger;
      var2.debug("-Dio.netty.noUnsafe: {}", (Object)var0);
      if (var0) {
         var2.debug("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
         return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
      } else {
         String var1 = "io.netty.tryUnsafe";
         if (!SystemPropertyUtil.contains("io.netty.tryUnsafe")) {
            var1 = "org.jboss.netty.tryUnsafe";
         }

         if (!SystemPropertyUtil.getBoolean(var1, true)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("sun.misc.Unsafe: unavailable (");
            var3.append(var1);
            var3.append(")");
            var1 = var3.toString();
            var2.debug(var1);
            return new UnsupportedOperationException(var1);
         } else {
            return null;
         }
      }
   }

   private static boolean explicitTryReflectionSetAccessible0() {
      boolean var0;
      if (javaVersion() < 9) {
         var0 = true;
      } else {
         var0 = false;
      }

      return SystemPropertyUtil.getBoolean("io.netty.tryReflectionSetAccessible", var0);
   }

   static void freeMemory(long var0) {
      UNSAFE.freeMemory(var0);
   }

   static byte getByte(long var0) {
      return UNSAFE.getByte(var0);
   }

   static byte getByte(byte[] var0, int var1) {
      return UNSAFE.getByte(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1);
   }

   static ClassLoader getClassLoader(Class<?> var0) {
      return System.getSecurityManager() == null ? var0.getClassLoader() : (ClassLoader)AccessController.doPrivileged(new PrivilegedAction<ClassLoader>(var0) {
         final Class val$clazz;

         {
            this.val$clazz = var1;
         }

         public ClassLoader run() {
            return this.val$clazz.getClassLoader();
         }
      });
   }

   static ClassLoader getContextClassLoader() {
      return System.getSecurityManager() == null ? Thread.currentThread().getContextClassLoader() : (ClassLoader)AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
         public ClassLoader run() {
            return Thread.currentThread().getContextClassLoader();
         }
      });
   }

   static int getInt(long var0) {
      return UNSAFE.getInt(var0);
   }

   static int getInt(Object var0, long var1) {
      return UNSAFE.getInt(var0, var1);
   }

   static int getInt(byte[] var0, int var1) {
      return UNSAFE.getInt(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1);
   }

   static long getLong(long var0) {
      return UNSAFE.getLong(var0);
   }

   private static long getLong(Object var0, long var1) {
      return UNSAFE.getLong(var0, var1);
   }

   static long getLong(byte[] var0, int var1) {
      return UNSAFE.getLong(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1);
   }

   static Object getObject(Object var0, long var1) {
      return UNSAFE.getObject(var0, var1);
   }

   static short getShort(long var0) {
      return UNSAFE.getShort(var0);
   }

   static short getShort(byte[] var0, int var1) {
      return UNSAFE.getShort(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1);
   }

   static ClassLoader getSystemClassLoader() {
      return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader)AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() {
         public ClassLoader run() {
            return ClassLoader.getSystemClassLoader();
         }
      });
   }

   static Throwable getUnsafeUnavailabilityCause() {
      return UNSAFE_UNAVAILABILITY_CAUSE;
   }

   static boolean hasAllocateArrayMethod() {
      boolean var0;
      if (ALLOCATE_ARRAY_METHOD != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean hasDirectBufferNoCleanerConstructor() {
      boolean var0;
      if (DIRECT_BUFFER_CONSTRUCTOR != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean hasUnsafe() {
      boolean var0;
      if (UNSAFE != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static int hashCodeAscii(byte[] var0, int var1, int var2) {
      long var8 = BYTE_ARRAY_BASE_OFFSET + (long)var1;
      int var3 = var2 & 7;
      long var6 = (long)var3;
      long var4 = var8 - 8L + (long)var2;

      for(var1 = -1028477387; var4 >= var6 + var8; var4 -= 8L) {
         var1 = hashCodeAsciiCompute(UNSAFE.getLong(var0, var4), var1);
      }

      Unsafe var10;
      switch (var3) {
         case 1:
            var2 = var1 * -862048943;
            var1 = hashCodeAsciiSanitize(UNSAFE.getByte(var0, var8));
            break;
         case 2:
            var2 = var1 * -862048943;
            var1 = hashCodeAsciiSanitize(UNSAFE.getShort(var0, var8));
            break;
         case 3:
            var10 = UNSAFE;
            var2 = (var1 * -862048943 + hashCodeAsciiSanitize(var10.getByte(var0, var8))) * 461845907;
            var1 = hashCodeAsciiSanitize(var10.getShort(var0, var8 + 1L));
            break;
         case 4:
            var2 = var1 * -862048943;
            var1 = hashCodeAsciiSanitize(UNSAFE.getInt(var0, var8));
            break;
         case 5:
            var10 = UNSAFE;
            var2 = (var1 * -862048943 + hashCodeAsciiSanitize(var10.getByte(var0, var8))) * 461845907;
            var1 = hashCodeAsciiSanitize(var10.getInt(var0, var8 + 1L));
            break;
         case 6:
            var10 = UNSAFE;
            var2 = (var1 * -862048943 + hashCodeAsciiSanitize(var10.getShort(var0, var8))) * 461845907;
            var1 = hashCodeAsciiSanitize(var10.getInt(var0, var8 + 2L));
            break;
         case 7:
            var10 = UNSAFE;
            var2 = ((var1 * -862048943 + hashCodeAsciiSanitize(var10.getByte(var0, var8))) * 461845907 + hashCodeAsciiSanitize(var10.getShort(var0, 1L + var8))) * -862048943;
            var1 = hashCodeAsciiSanitize(var10.getInt(var0, var8 + 3L));
            break;
         default:
            return var1;
      }

      return var2 + var1;
   }

   static int hashCodeAsciiCompute(long var0, int var2) {
      return var2 * -862048943 + hashCodeAsciiSanitize((int)var0) * 461845907 + (int)((var0 & 2242545357458243584L) >>> 32);
   }

   static int hashCodeAsciiSanitize(byte var0) {
      return var0 & 31;
   }

   static int hashCodeAsciiSanitize(int var0) {
      return var0 & 522133279;
   }

   static int hashCodeAsciiSanitize(short var0) {
      return var0 & 7967;
   }

   static boolean isAndroid() {
      return IS_ANDROID;
   }

   private static boolean isAndroid0() {
      boolean var0 = "Dalvik".equals(SystemPropertyUtil.get("java.vm.name"));
      if (var0) {
         logger.debug("Platform: Android");
      }

      return var0;
   }

   static boolean isExplicitNoUnsafe() {
      boolean var0;
      if (EXPLICIT_NO_UNSAFE_CAUSE == null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isExplicitTryReflectionSetAccessible() {
      return IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
   }

   static boolean isUnaligned() {
      return UNALIGNED;
   }

   static boolean isZero(byte[] var0, int var1, int var2) {
      boolean var4 = true;
      boolean var5 = true;
      if (var2 <= 0) {
         return true;
      } else {
         long var8 = BYTE_ARRAY_BASE_OFFSET + (long)var1;
         int var3 = var2 & 7;
         long var10 = (long)var3;

         for(long var6 = var8 - 8L + (long)var2; var6 >= var10 + var8; var6 -= 8L) {
            if (UNSAFE.getLong(var0, var6) != 0L) {
               return false;
            }
         }

         var2 = var3;
         if (var3 >= 4) {
            var3 -= 4;
            var2 = var3;
            if (UNSAFE.getInt(var0, (long)var3 + var8) != 0) {
               return false;
            }
         }

         if (var2 < 2) {
            if (var0[var1] != 0) {
               var4 = false;
            }

            return var4;
         } else {
            if (UNSAFE.getChar(var0, var8) == 0) {
               var4 = var5;
               if (var2 == 2) {
                  return var4;
               }

               if (var0[var1 + 2] == 0) {
                  var4 = var5;
                  return var4;
               }
            }

            var4 = false;
            return var4;
         }
      }
   }

   static int javaVersion() {
      return JAVA_VERSION;
   }

   private static int javaVersion0() {
      int var0;
      if (isAndroid0()) {
         var0 = 6;
      } else {
         var0 = majorVersionFromJavaSpecificationVersion();
      }

      logger.debug("Java version: {}", (Object)var0);
      return var0;
   }

   static int majorVersion(String var0) {
      String[] var3 = var0.split("\\.");
      int[] var2 = new int[var3.length];

      for(int var1 = 0; var1 < var3.length; ++var1) {
         var2[var1] = Integer.parseInt(var3[var1]);
      }

      return var2[0] == 1 ? var2[1] : var2[0];
   }

   static int majorVersionFromJavaSpecificationVersion() {
      return majorVersion(SystemPropertyUtil.get("java.specification.version", "1.6"));
   }

   static ByteBuffer newDirectBuffer(long var0, int var2) {
      ObjectUtil.checkPositiveOrZero(var2, "capacity");

      try {
         ByteBuffer var3 = (ByteBuffer)DIRECT_BUFFER_CONSTRUCTOR.newInstance(var0, var2);
         return var3;
      } catch (Throwable var5) {
         if (var5 instanceof Error) {
            throw (Error)var5;
         } else {
            throw new Error(var5);
         }
      }
   }

   static long objectFieldOffset(Field var0) {
      return UNSAFE.objectFieldOffset(var0);
   }

   static void putByte(long var0, byte var2) {
      UNSAFE.putByte(var0, var2);
   }

   static void putByte(byte[] var0, int var1, byte var2) {
      UNSAFE.putByte(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, var2);
   }

   static void putInt(long var0, int var2) {
      UNSAFE.putInt(var0, var2);
   }

   static void putInt(byte[] var0, int var1, int var2) {
      UNSAFE.putInt(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, var2);
   }

   static void putLong(long var0, long var2) {
      UNSAFE.putLong(var0, var2);
   }

   static void putLong(byte[] var0, int var1, long var2) {
      UNSAFE.putLong(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, var2);
   }

   static void putShort(long var0, short var2) {
      UNSAFE.putShort(var0, var2);
   }

   static void putShort(byte[] var0, int var1, short var2) {
      UNSAFE.putShort(var0, BYTE_ARRAY_BASE_OFFSET + (long)var1, var2);
   }

   static ByteBuffer reallocateDirectNoCleaner(ByteBuffer var0, int var1) {
      return newDirectBuffer(UNSAFE.reallocateMemory(directBufferAddress(var0), (long)var1), var1);
   }

   static long reallocateMemory(long var0, long var2) {
      return UNSAFE.reallocateMemory(var0, var2);
   }

   static void setMemory(long var0, long var2, byte var4) {
      UNSAFE.setMemory(var0, var2, var4);
   }

   static void setMemory(Object var0, long var1, long var3, byte var5) {
      UNSAFE.setMemory(var0, var1, var3, var5);
   }

   static void throwException(Throwable var0) {
      UNSAFE.throwException((Throwable)ObjectUtil.checkNotNull(var0, "cause"));
   }

   static boolean unalignedAccess() {
      return UNALIGNED;
   }
}
