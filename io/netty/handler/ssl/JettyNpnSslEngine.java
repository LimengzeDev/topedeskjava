package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.LinkedHashSet;
import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.npn.NextProtoNego;

final class JettyNpnSslEngine extends JdkSslEngine {
   private static boolean available;

   JettyNpnSslEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2, boolean var3) {
      super(var1);
      ObjectUtil.checkNotNull(var2, "applicationNegotiator");
      if (var3) {
         NextProtoNego.put(var1, new NextProtoNego.ServerProvider(this, (JdkApplicationProtocolNegotiator.ProtocolSelectionListener)ObjectUtil.checkNotNull(var2.protocolListenerFactory().newListener(this, var2.protocols()), "protocolListener"), var2) {
            final JettyNpnSslEngine this$0;
            final JdkApplicationProtocolNegotiator val$applicationNegotiator;
            final JdkApplicationProtocolNegotiator.ProtocolSelectionListener val$protocolListener;

            {
               this.this$0 = var1;
               this.val$protocolListener = var2;
               this.val$applicationNegotiator = var3;
            }

            public void protocolSelected(String var1) {
               try {
                  this.val$protocolListener.selected(var1);
               } catch (Throwable var3) {
                  PlatformDependent.throwException(var3);
                  return;
               }

            }

            public List<String> protocols() {
               return this.val$applicationNegotiator.protocols();
            }

            public void unsupported() {
               this.val$protocolListener.unsupported();
            }
         });
      } else {
         NextProtoNego.put(var1, new NextProtoNego.ClientProvider(this, (JdkApplicationProtocolNegotiator.ProtocolSelector)ObjectUtil.checkNotNull(var2.protocolSelectorFactory().newSelector(this, new LinkedHashSet(var2.protocols())), "protocolSelector")) {
            final JettyNpnSslEngine this$0;
            final JdkApplicationProtocolNegotiator.ProtocolSelector val$protocolSelector;

            {
               this.this$0 = var1;
               this.val$protocolSelector = var2;
            }

            public String selectProtocol(List<String> var1) {
               try {
                  String var4 = this.val$protocolSelector.select(var1);
                  return var4;
               } catch (Throwable var3) {
                  PlatformDependent.throwException(var3);
                  return null;
               }
            }

            public boolean supports() {
               return true;
            }

            public void unsupported() {
               this.val$protocolSelector.unsupported();
            }
         });
      }

   }

   static boolean isAvailable() {
      updateAvailability();
      return available;
   }

   private static void updateAvailability() {
      if (!available) {
         try {
            Class.forName("sun.security.ssl.NextProtoNegoExtension", true, (ClassLoader)null);
            available = true;
         } catch (Exception var1) {
         }

      }
   }

   public void closeInbound() throws SSLException {
      NextProtoNego.remove(this.getWrappedEngine());
      super.closeInbound();
   }

   public void closeOutbound() {
      NextProtoNego.remove(this.getWrappedEngine());
      super.closeOutbound();
   }
}
