package io.netty.handler.ssl;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.security.SecureRandom;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.TrustManager;

final class Java9SslUtils {
   private static final Method GET_APPLICATION_PROTOCOL;
   private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL;
   private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
   private static final Method SET_APPLICATION_PROTOCOLS;
   private static final Method SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Java9SslUtils.class);

   static {
      Method var1 = null;

      Method var0;
      Method var2;
      Method var3;
      Method var4;
      label27: {
         Method var5;
         try {
            SSLContext var9 = SSLContext.getInstance("TLS");
            var9.init((KeyManager[])null, (TrustManager[])null, (SecureRandom)null);
            SSLEngine var6 = var9.createSSLEngine();
            PrivilegedExceptionAction var10 = new PrivilegedExceptionAction<Method>() {
               public Method run() throws Exception {
                  return SSLEngine.class.getMethod("getHandshakeApplicationProtocol");
               }
            };
            var5 = (Method)AccessController.doPrivileged(var10);
            var5.invoke(var6);
            var10 = new PrivilegedExceptionAction<Method>() {
               public Method run() throws Exception {
                  return SSLEngine.class.getMethod("getApplicationProtocol");
               }
            };
            var2 = (Method)AccessController.doPrivileged(var10);
            var2.invoke(var6);
            var10 = new PrivilegedExceptionAction<Method>() {
               public Method run() throws Exception {
                  return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
               }
            };
            var3 = (Method)AccessController.doPrivileged(var10);
            var3.invoke(var6.getSSLParameters(), EmptyArrays.EMPTY_STRINGS);
            var10 = new PrivilegedExceptionAction<Method>() {
               public Method run() throws Exception {
                  return SSLEngine.class.getMethod("setHandshakeApplicationProtocolSelector", BiFunction.class);
               }
            };
            var0 = (Method)AccessController.doPrivileged(var10);
            BiFunction var11 = new BiFunction<SSLEngine, List<String>, String>() {
               public String apply(SSLEngine var1, List<String> var2) {
                  return null;
               }
            };
            var0.invoke(var6, var11);
            PrivilegedExceptionAction var12 = new PrivilegedExceptionAction<Method>() {
               public Method run() throws Exception {
                  return SSLEngine.class.getMethod("getHandshakeApplicationProtocolSelector");
               }
            };
            var4 = (Method)AccessController.doPrivileged(var12);
            var4.invoke(var6);
         } catch (Throwable var8) {
            logger.error("Unable to initialize Java9SslUtils, but the detected javaVersion was: {}", PlatformDependent.javaVersion(), var8);
            var2 = null;
            var3 = null;
            var0 = var3;
            var4 = var3;
            break label27;
         }

         var1 = var5;
      }

      GET_HANDSHAKE_APPLICATION_PROTOCOL = var1;
      GET_APPLICATION_PROTOCOL = var2;
      SET_APPLICATION_PROTOCOLS = var3;
      SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = var0;
      GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = var4;
   }

   private Java9SslUtils() {
   }

   static String getApplicationProtocol(SSLEngine var0) {
      try {
         String var3 = (String)GET_APPLICATION_PROTOCOL.invoke(var0);
         return var3;
      } catch (UnsupportedOperationException var1) {
         throw var1;
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   static String getHandshakeApplicationProtocol(SSLEngine var0) {
      try {
         String var3 = (String)GET_HANDSHAKE_APPLICATION_PROTOCOL.invoke(var0);
         return var3;
      } catch (UnsupportedOperationException var1) {
         throw var1;
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   static BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector(SSLEngine var0) {
      try {
         BiFunction var3 = (BiFunction)GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(var0);
         return var3;
      } catch (UnsupportedOperationException var1) {
         throw var1;
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   static void setApplicationProtocols(SSLEngine var0, List<String> var1) {
      SSLParameters var2 = var0.getSSLParameters();
      String[] var5 = (String[])var1.toArray(EmptyArrays.EMPTY_STRINGS);

      try {
         SET_APPLICATION_PROTOCOLS.invoke(var2, var5);
      } catch (UnsupportedOperationException var3) {
         throw var3;
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }

      var0.setSSLParameters(var2);
   }

   static void setHandshakeApplicationProtocolSelector(SSLEngine var0, BiFunction<SSLEngine, List<String>, String> var1) {
      try {
         SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(var0, var1);
      } catch (UnsupportedOperationException var2) {
         throw var2;
      } catch (Exception var3) {
         throw new IllegalStateException(var3);
      }
   }

   static boolean supportsAlpn() {
      boolean var0;
      if (GET_APPLICATION_PROTOCOL != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }
}
