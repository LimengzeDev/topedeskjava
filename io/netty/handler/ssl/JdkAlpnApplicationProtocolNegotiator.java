package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.PlatformDependent;
import javax.net.ssl.SSLEngine;

@Deprecated
public final class JdkAlpnApplicationProtocolNegotiator extends JdkBaseApplicationProtocolNegotiator {
   private static final JdkApplicationProtocolNegotiator.SslEngineWrapperFactory ALPN_WRAPPER;
   private static final boolean AVAILABLE;

   static {
      boolean var0;
      if (!Conscrypt.isAvailable() && !jdkAlpnSupported() && !JettyAlpnSslEngine.isAvailable()) {
         var0 = false;
      } else {
         var0 = true;
      }

      AVAILABLE = var0;
      Object var1;
      if (var0) {
         var1 = new AlpnWrapper();
      } else {
         var1 = new FailureWrapper();
      }

      ALPN_WRAPPER = (JdkApplicationProtocolNegotiator.SslEngineWrapperFactory)var1;
   }

   public JdkAlpnApplicationProtocolNegotiator(JdkApplicationProtocolNegotiator.ProtocolSelectorFactory var1, JdkApplicationProtocolNegotiator.ProtocolSelectionListenerFactory var2, Iterable<String> var3) {
      super(ALPN_WRAPPER, var1, var2, var3);
   }

   public JdkAlpnApplicationProtocolNegotiator(JdkApplicationProtocolNegotiator.ProtocolSelectorFactory var1, JdkApplicationProtocolNegotiator.ProtocolSelectionListenerFactory var2, String... var3) {
      super(ALPN_WRAPPER, var1, var2, var3);
   }

   public JdkAlpnApplicationProtocolNegotiator(Iterable<String> var1) {
      this(false, var1);
   }

   public JdkAlpnApplicationProtocolNegotiator(boolean var1, Iterable<String> var2) {
      this(var1, var1, var2);
   }

   public JdkAlpnApplicationProtocolNegotiator(boolean var1, boolean var2, Iterable<String> var3) {
      JdkApplicationProtocolNegotiator.ProtocolSelectorFactory var4;
      if (var2) {
         var4 = FAIL_SELECTOR_FACTORY;
      } else {
         var4 = NO_FAIL_SELECTOR_FACTORY;
      }

      JdkApplicationProtocolNegotiator.ProtocolSelectionListenerFactory var5;
      if (var1) {
         var5 = FAIL_SELECTION_LISTENER_FACTORY;
      } else {
         var5 = NO_FAIL_SELECTION_LISTENER_FACTORY;
      }

      this(var4, var5, var3);
   }

   public JdkAlpnApplicationProtocolNegotiator(boolean var1, boolean var2, String... var3) {
      JdkApplicationProtocolNegotiator.ProtocolSelectorFactory var4;
      if (var2) {
         var4 = FAIL_SELECTOR_FACTORY;
      } else {
         var4 = NO_FAIL_SELECTOR_FACTORY;
      }

      JdkApplicationProtocolNegotiator.ProtocolSelectionListenerFactory var5;
      if (var1) {
         var5 = FAIL_SELECTION_LISTENER_FACTORY;
      } else {
         var5 = NO_FAIL_SELECTION_LISTENER_FACTORY;
      }

      this(var4, var5, var3);
   }

   public JdkAlpnApplicationProtocolNegotiator(boolean var1, String... var2) {
      this(var1, var1, var2);
   }

   public JdkAlpnApplicationProtocolNegotiator(String... var1) {
      this(false, var1);
   }

   static boolean jdkAlpnSupported() {
      boolean var0;
      if (PlatformDependent.javaVersion() >= 9 && Java9SslUtils.supportsAlpn()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static final class AlpnWrapper extends JdkApplicationProtocolNegotiator.AllocatorAwareSslEngineWrapperFactory {
      private AlpnWrapper() {
      }

      // $FF: synthetic method
      AlpnWrapper(Object var1) {
         this();
      }

      public SSLEngine wrapSslEngine(SSLEngine var1, ByteBufAllocator var2, JdkApplicationProtocolNegotiator var3, boolean var4) {
         if (Conscrypt.isEngineSupported(var1)) {
            ConscryptAlpnSslEngine var6;
            if (var4) {
               var6 = ConscryptAlpnSslEngine.newServerEngine(var1, var2, var3);
            } else {
               var6 = ConscryptAlpnSslEngine.newClientEngine(var1, var2, var3);
            }

            return var6;
         } else if (JdkAlpnApplicationProtocolNegotiator.jdkAlpnSupported()) {
            return new Java9SslEngine(var1, var3, var4);
         } else if (JettyAlpnSslEngine.isAvailable()) {
            JettyAlpnSslEngine var5;
            if (var4) {
               var5 = JettyAlpnSslEngine.newServerEngine(var1, var3);
            } else {
               var5 = JettyAlpnSslEngine.newClientEngine(var1, var3);
            }

            return var5;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unable to wrap SSLEngine of type ");
            var7.append(var1.getClass().getName());
            throw new RuntimeException(var7.toString());
         }
      }
   }

   private static final class FailureWrapper extends JdkApplicationProtocolNegotiator.AllocatorAwareSslEngineWrapperFactory {
      private FailureWrapper() {
      }

      // $FF: synthetic method
      FailureWrapper(Object var1) {
         this();
      }

      public SSLEngine wrapSslEngine(SSLEngine var1, ByteBufAllocator var2, JdkApplicationProtocolNegotiator var3, boolean var4) {
         throw new RuntimeException("ALPN unsupported. Is your classpath configured correctly? For Conscrypt, add the appropriate Conscrypt JAR to classpath and set the security provider. For Jetty-ALPN, see http://www.eclipse.org/jetty/documentation/current/alpn-chapter.html#alpn-starting");
      }
   }
}
