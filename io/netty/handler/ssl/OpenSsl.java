package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class OpenSsl {
   static final boolean $assertionsDisabled = false;
   static final Set<String> AVAILABLE_CIPHER_SUITES;
   private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
   private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
   static final List<String> DEFAULT_CIPHERS;
   static final Set<String> SUPPORTED_PROTOCOLS_SET;
   private static final boolean SUPPORTS_HOSTNAME_VALIDATION;
   private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
   private static final boolean SUPPORTS_OCSP;
   private static final Throwable UNAVAILABILITY_CAUSE;
   private static final boolean USE_KEYMANAGER_FACTORY;
   private static final InternalLogger logger;

   static {
      // $FF: Couldn't be decompiled
   }

   private OpenSsl() {
   }

   @Deprecated
   public static Set<String> availableCipherSuites() {
      return availableOpenSslCipherSuites();
   }

   public static Set<String> availableJavaCipherSuites() {
      return AVAILABLE_JAVA_CIPHER_SUITES;
   }

   public static Set<String> availableOpenSslCipherSuites() {
      return AVAILABLE_OPENSSL_CIPHER_SUITES;
   }

   private static boolean doesSupportOcsp() {
      // $FF: Couldn't be decompiled
   }

   private static boolean doesSupportProtocol(int var0) {
      long var1;
      try {
         var1 = SSLContext.make(var0, 2);
      } catch (Exception var6) {
         return false;
      } finally {
         ;
      }

      if (var1 != -1L) {
         SSLContext.free(var1);
      }

      return true;
   }

   public static void ensureAvailability() {
      Throwable var0 = UNAVAILABILITY_CAUSE;
      if (var0 != null) {
         throw (Error)(new UnsatisfiedLinkError("failed to load the required native library")).initCause(var0);
      }
   }

   private static boolean initializeTcNative() throws Exception {
      return Library.initialize();
   }

   public static boolean isAlpnSupported() {
      boolean var0;
      if ((long)version() >= 268443648L) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isAvailable() {
      boolean var0;
      if (UNAVAILABILITY_CAUSE == null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isCipherSuiteAvailable(String var0) {
      String var1 = CipherSuiteConverter.toOpenSsl(var0);
      if (var1 != null) {
         var0 = var1;
      }

      return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(var0);
   }

   public static boolean isOcspSupported() {
      return SUPPORTS_OCSP;
   }

   private static void loadTcNative() throws Exception {
      String var2 = PlatformDependent.normalizedOs();
      String var0 = PlatformDependent.normalizedArch();
      LinkedHashSet var1 = new LinkedHashSet(4);
      StringBuilder var3 = new StringBuilder();
      var3.append("netty_tcnative");
      var3.append("_");
      var3.append(var2);
      var3.append('_');
      var3.append(var0);
      var1.add(var3.toString());
      if ("linux".equalsIgnoreCase(var2)) {
         var3 = new StringBuilder();
         var3.append("netty_tcnative");
         var3.append("_");
         var3.append(var2);
         var3.append('_');
         var3.append(var0);
         var3.append("_fedora");
         var1.add(var3.toString());
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("netty_tcnative");
      var4.append("_");
      var4.append(var0);
      var1.add(var4.toString());
      var1.add("netty_tcnative");
      NativeLibraryLoader.loadFirstAvailable(SSL.class.getClassLoader(), (String[])var1.toArray(new String[var1.size()]));
   }

   static long memoryAddress(ByteBuf var0) {
      long var1;
      if (var0.hasMemoryAddress()) {
         var1 = var0.memoryAddress();
      } else {
         var1 = Buffer.address(var0.nioBuffer());
      }

      return var1;
   }

   static void releaseIfNeeded(ReferenceCounted var0) {
      if (var0.refCnt() > 0) {
         ReferenceCountUtil.safeRelease(var0);
      }

   }

   public static boolean supportsHostnameValidation() {
      return SUPPORTS_HOSTNAME_VALIDATION;
   }

   public static boolean supportsKeyManagerFactory() {
      return SUPPORTS_KEYMANAGER_FACTORY;
   }

   public static Throwable unavailabilityCause() {
      return UNAVAILABILITY_CAUSE;
   }

   static boolean useKeyManagerFactory() {
      return USE_KEYMANAGER_FACTORY;
   }

   public static int version() {
      int var0;
      if (isAvailable()) {
         var0 = SSL.version();
      } else {
         var0 = -1;
      }

      return var0;
   }

   public static String versionString() {
      String var0;
      if (isAvailable()) {
         var0 = SSL.versionString();
      } else {
         var0 = null;
      }

      return var0;
   }
}
