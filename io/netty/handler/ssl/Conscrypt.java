package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.net.ssl.SSLEngine;

final class Conscrypt {
   private static final Method IS_CONSCRYPT_SSLENGINE = loadIsConscryptEngine();

   private Conscrypt() {
   }

   static boolean isAvailable() {
      boolean var0;
      if (IS_CONSCRYPT_SSLENGINE != null && PlatformDependent.javaVersion() >= 8) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean isConscryptEngine(SSLEngine var0) {
      try {
         boolean var1 = (Boolean)IS_CONSCRYPT_SSLENGINE.invoke((Object)null, var0);
         return var1;
      } catch (IllegalAccessException var2) {
         return false;
      } catch (InvocationTargetException var3) {
         throw new RuntimeException(var3);
      }
   }

   static boolean isEngineSupported(SSLEngine var0) {
      boolean var1;
      if (isAvailable() && isConscryptEngine(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static Method loadIsConscryptEngine() {
      try {
         Method var0 = Class.forName("org.conscrypt.Conscrypt", true, ConscryptAlpnSslEngine.class.getClassLoader()).getMethod("isConscrypt", SSLEngine.class);
         return var0;
      } finally {
         ;
      }
   }
}
