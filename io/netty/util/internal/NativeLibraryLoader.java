package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.attribute.PosixFilePermission;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

public final class NativeLibraryLoader {
   static final boolean $assertionsDisabled = false;
   private static final boolean DELETE_NATIVE_LIB_AFTER_LOADING;
   private static final String NATIVE_RESOURCE_HOME = "META-INF/native/";
   private static final File WORKDIR;
   private static final InternalLogger logger;

   static {
      InternalLogger var0 = InternalLoggerFactory.getInstance(NativeLibraryLoader.class);
      logger = var0;
      String var1 = SystemPropertyUtil.get("io.netty.native.workdir");
      StringBuilder var6;
      if (var1 != null) {
         File var4 = new File(var1);
         var4.mkdirs();

         label16: {
            File var5;
            try {
               var5 = var4.getAbsoluteFile();
            } catch (Exception var3) {
               break label16;
            }

            var4 = var5;
         }

         WORKDIR = var4;
         InternalLogger var2 = logger;
         var6 = new StringBuilder();
         var6.append("-Dio.netty.native.workdir: ");
         var6.append(var4);
         var2.debug(var6.toString());
      } else {
         File var7 = PlatformDependent.tmpdir();
         WORKDIR = var7;
         var6 = new StringBuilder();
         var6.append("-Dio.netty.native.workdir: ");
         var6.append(var7);
         var6.append(" (io.netty.tmpdir)");
         var0.debug(var6.toString());
      }

      DELETE_NATIVE_LIB_AFTER_LOADING = SystemPropertyUtil.getBoolean("io.netty.native.deleteLibAfterLoading", true);
   }

   private NativeLibraryLoader() {
   }

   private static String calculatePackagePrefix() {
      String var0 = NativeLibraryLoader.class.getName();
      String var1 = "io!netty!util!internal!NativeLibraryLoader".replace('!', '.');
      if (var0.endsWith(var1)) {
         return var0.substring(0, var0.length() - var1.length());
      } else {
         throw new UnsatisfiedLinkError(String.format("Could not find prefix added to %s to get %s. When shading, only adding a package prefix is supported", var1, var0));
      }
   }

   private static byte[] classToByteArray(Class<?> param0) throws ClassNotFoundException {
      // $FF: Couldn't be decompiled
   }

   private static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }

   }

   public static void load(String param0, ClassLoader param1) {
      // $FF: Couldn't be decompiled
   }

   public static void loadFirstAvailable(ClassLoader var0, String... var1) {
      ArrayList var4 = new ArrayList();
      int var3 = var1.length;
      int var2 = 0;

      while(var2 < var3) {
         String var6 = var1[var2];

         try {
            load(var6, var0);
            return;
         } catch (Throwable var8) {
            var4.add(var8);
            logger.debug("Unable to load the library '{}', trying next name...", var6, var8);
            ++var2;
            continue;
         }
      }

      StringBuilder var9 = new StringBuilder();
      var9.append("Failed to load any of the given libraries: ");
      var9.append(Arrays.toString(var1));
      IllegalArgumentException var10 = new IllegalArgumentException(var9.toString());
      ThrowableUtil.addSuppressedAndClear(var10, var4);
      throw var10;
   }

   private static void loadLibrary(ClassLoader var0, String var1, boolean var2) {
      Object var10;
      UnsatisfiedLinkError var10000;
      label43: {
         Object var3;
         boolean var10001;
         try {
            loadLibraryByHelper(tryToLoadClass(var0, NativeLibraryUtil.class), var1, var2);
            logger.debug("Successfully loaded the library {}", (Object)var1);
            return;
         } catch (UnsatisfiedLinkError var8) {
            var3 = var8;
            var10 = var8;

            try {
               logger.debug("Unable to load the library '{}', trying other loading mechanism.", var1, var3);
            } catch (UnsatisfiedLinkError var6) {
               var10000 = var6;
               var10001 = false;
               break label43;
            }
         } catch (Exception var9) {
            var3 = var9;
            var10 = var9;

            try {
               logger.debug("Unable to load the library '{}', trying other loading mechanism.", var1, var3);
            } catch (UnsatisfiedLinkError var7) {
               var10000 = var7;
               var10001 = false;
               break label43;
            }
         }

         var10 = var3;

         try {
            NativeLibraryUtil.loadLibrary(var1, var2);
         } catch (UnsatisfiedLinkError var5) {
            var10000 = var5;
            var10001 = false;
            break label43;
         }

         var10 = var3;

         try {
            logger.debug("Successfully loaded the library {}", (Object)var1);
            return;
         } catch (UnsatisfiedLinkError var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      UnsatisfiedLinkError var11 = var10000;
      ThrowableUtil.addSuppressed(var11, (Throwable)var10);
      throw var11;
   }

   private static void loadLibraryByHelper(Class<?> var0, String var1, boolean var2) throws UnsatisfiedLinkError {
      Object var3 = AccessController.doPrivileged(new PrivilegedAction<Object>(var0, var1, var2) {
         final boolean val$absolute;
         final Class val$helper;
         final String val$name;

         {
            this.val$helper = var1;
            this.val$name = var2;
            this.val$absolute = var3;
         }

         public Object run() {
            try {
               Method var1 = this.val$helper.getMethod("loadLibrary", String.class, Boolean.TYPE);
               var1.setAccessible(true);
               Object var3 = var1.invoke((Object)null, this.val$name, this.val$absolute);
               return var3;
            } catch (Exception var2) {
               return var2;
            }
         }
      });
      if (var3 instanceof Throwable) {
         Throwable var4 = (Throwable)var3;
         Throwable var5 = var4.getCause();
         if (var5 instanceof UnsatisfiedLinkError) {
            throw (UnsatisfiedLinkError)var5;
         } else {
            UnsatisfiedLinkError var6 = new UnsatisfiedLinkError(var4.getMessage());
            var6.initCause(var4);
            throw var6;
         }
      }
   }

   private static Class<?> tryToLoadClass(ClassLoader var0, Class<?> var1) throws ClassNotFoundException {
      try {
         Class var2 = Class.forName(var1.getName(), false, var0);
         return var2;
      } catch (ClassNotFoundException var8) {
         if (var0 != null) {
            try {
               byte[] var4 = classToByteArray(var1);
               PrivilegedAction var3 = new PrivilegedAction<Class<?>>(var0, var1, var4) {
                  final byte[] val$classBinary;
                  final Class val$helper;
                  final ClassLoader val$loader;

                  {
                     this.val$loader = var1;
                     this.val$helper = var2;
                     this.val$classBinary = var3;
                  }

                  public Class<?> run() {
                     try {
                        Method var1 = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE);
                        var1.setAccessible(true);
                        Class var3 = (Class)var1.invoke(this.val$loader, this.val$helper.getName(), this.val$classBinary, 0, this.val$classBinary.length);
                        return var3;
                     } catch (Exception var2) {
                        throw new IllegalStateException("Define class failed!", var2);
                     }
                  }
               };
               Class var9 = (Class)AccessController.doPrivileged(var3);
               return var9;
            } catch (ClassNotFoundException var5) {
               ThrowableUtil.addSuppressed(var5, (Throwable)var8);
               throw var5;
            } catch (RuntimeException var6) {
               ThrowableUtil.addSuppressed(var6, (Throwable)var8);
               throw var6;
            } catch (Error var7) {
               ThrowableUtil.addSuppressed(var7, (Throwable)var8);
               throw var7;
            }
         } else {
            throw var8;
         }
      }
   }

   private static final class NoexecVolumeDetector {
      // $FF: synthetic method
      static boolean access$000(File var0) throws IOException {
         return canExecuteExecutable(var0);
      }

      private static boolean canExecuteExecutable(File var0) throws IOException {
         if (PlatformDependent.javaVersion() < 7) {
            return true;
         } else if (var0.canExecute()) {
            return true;
         } else {
            Set var2 = Files.getPosixFilePermissions(var0.toPath());
            EnumSet var1 = EnumSet.of(PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_EXECUTE);
            if (var2.containsAll(var1)) {
               return false;
            } else {
               EnumSet var3 = EnumSet.copyOf(var2);
               var3.addAll(var1);
               Files.setPosixFilePermissions(var0.toPath(), var3);
               return var0.canExecute();
            }
         }
      }
   }
}
