package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.LinkedHashSet;
import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.alpn.ALPN;

abstract class JettyAlpnSslEngine extends JdkSslEngine {
   private static final boolean available = initAvailable();

   private JettyAlpnSslEngine(SSLEngine var1) {
      super(var1);
   }

   // $FF: synthetic method
   JettyAlpnSslEngine(SSLEngine var1, Object var2) {
      this(var1);
   }

   private static boolean initAvailable() {
      if (PlatformDependent.javaVersion() <= 8) {
         try {
            Class.forName("sun.security.ssl.ALPNExtension", true, (ClassLoader)null);
            return true;
         } finally {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean isAvailable() {
      return available;
   }

   static JettyAlpnSslEngine newClientEngine(SSLEngine var0, JdkApplicationProtocolNegotiator var1) {
      return new ClientEngine(var0, var1);
   }

   static JettyAlpnSslEngine newServerEngine(SSLEngine var0, JdkApplicationProtocolNegotiator var1) {
      return new ServerEngine(var0, var1);
   }

   private static final class ClientEngine extends JettyAlpnSslEngine {
      ClientEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2) {
         super(var1, null);
         ObjectUtil.checkNotNull(var2, "applicationNegotiator");
         ALPN.put(var1, new ALPN.ClientProvider(this, var2, (JdkApplicationProtocolNegotiator.ProtocolSelectionListener)ObjectUtil.checkNotNull(var2.protocolListenerFactory().newListener(this, var2.protocols()), "protocolListener")) {
            final ClientEngine this$0;
            final JdkApplicationProtocolNegotiator val$applicationNegotiator;
            final JdkApplicationProtocolNegotiator.ProtocolSelectionListener val$protocolListener;

            {
               this.this$0 = var1;
               this.val$applicationNegotiator = var2;
               this.val$protocolListener = var3;
            }

            public List<String> protocols() {
               return this.val$applicationNegotiator.protocols();
            }

            public void selected(String var1) throws SSLException {
               try {
                  this.val$protocolListener.selected(var1);
               } catch (Throwable var3) {
                  throw SslUtils.toSSLHandshakeException(var3);
               }
            }

            public void unsupported() {
               this.val$protocolListener.unsupported();
            }
         });
      }

      public void closeInbound() throws SSLException {
         try {
            ALPN.remove(this.getWrappedEngine());
         } finally {
            super.closeInbound();
         }

      }

      public void closeOutbound() {
         try {
            ALPN.remove(this.getWrappedEngine());
         } finally {
            super.closeOutbound();
         }

      }
   }

   private static final class ServerEngine extends JettyAlpnSslEngine {
      ServerEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2) {
         super(var1, null);
         ObjectUtil.checkNotNull(var2, "applicationNegotiator");
         ALPN.put(var1, new ALPN.ServerProvider(this, (JdkApplicationProtocolNegotiator.ProtocolSelector)ObjectUtil.checkNotNull(var2.protocolSelectorFactory().newSelector(this, new LinkedHashSet(var2.protocols())), "protocolSelector")) {
            final ServerEngine this$0;
            final JdkApplicationProtocolNegotiator.ProtocolSelector val$protocolSelector;

            {
               this.this$0 = var1;
               this.val$protocolSelector = var2;
            }

            public String select(List<String> var1) throws SSLException {
               try {
                  String var4 = this.val$protocolSelector.select(var1);
                  return var4;
               } catch (Throwable var3) {
                  throw SslUtils.toSSLHandshakeException(var3);
               }
            }

            public void unsupported() {
               this.val$protocolSelector.unsupported();
            }
         });
      }

      public void closeInbound() throws SSLException {
         try {
            ALPN.remove(this.getWrappedEngine());
         } finally {
            super.closeInbound();
         }

      }

      public void closeOutbound() {
         try {
            ALPN.remove(this.getWrappedEngine());
         } finally {
            super.closeOutbound();
         }

      }
   }
}
