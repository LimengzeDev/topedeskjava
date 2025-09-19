package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLEngine;

@Deprecated
public interface JdkApplicationProtocolNegotiator extends ApplicationProtocolNegotiator {
   ProtocolSelectionListenerFactory protocolListenerFactory();

   ProtocolSelectorFactory protocolSelectorFactory();

   SslEngineWrapperFactory wrapperFactory();

   public abstract static class AllocatorAwareSslEngineWrapperFactory implements SslEngineWrapperFactory {
      abstract SSLEngine wrapSslEngine(SSLEngine var1, ByteBufAllocator var2, JdkApplicationProtocolNegotiator var3, boolean var4);

      public final SSLEngine wrapSslEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2, boolean var3) {
         return this.wrapSslEngine(var1, ByteBufAllocator.DEFAULT, var2, var3);
      }
   }

   public interface ProtocolSelectionListener {
      void selected(String var1) throws Exception;

      void unsupported();
   }

   public interface ProtocolSelectionListenerFactory {
      ProtocolSelectionListener newListener(SSLEngine var1, List<String> var2);
   }

   public interface ProtocolSelector {
      String select(List<String> var1) throws Exception;

      void unsupported();
   }

   public interface ProtocolSelectorFactory {
      ProtocolSelector newSelector(SSLEngine var1, Set<String> var2);
   }

   public interface SslEngineWrapperFactory {
      SSLEngine wrapSslEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2, boolean var3);
   }
}
