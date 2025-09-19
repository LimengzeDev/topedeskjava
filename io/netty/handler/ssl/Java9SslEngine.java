package io.netty.handler.ssl;

import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLEngineResult.HandshakeStatus;

final class Java9SslEngine extends JdkSslEngine {
   static final boolean $assertionsDisabled = false;
   private final AlpnSelector alpnSelector;
   private final JdkApplicationProtocolNegotiator.ProtocolSelectionListener selectionListener;

   Java9SslEngine(SSLEngine var1, JdkApplicationProtocolNegotiator var2, boolean var3) {
      super(var1);
      if (var3) {
         this.selectionListener = null;
         AlpnSelector var4 = new AlpnSelector(this, var2.protocolSelectorFactory().newSelector(this, new LinkedHashSet(var2.protocols())));
         this.alpnSelector = var4;
         Java9SslUtils.setHandshakeApplicationProtocolSelector(var1, var4);
      } else {
         this.selectionListener = var2.protocolListenerFactory().newListener(this, var2.protocols());
         this.alpnSelector = null;
         Java9SslUtils.setApplicationProtocols(var1, var2.protocols());
      }

   }

   private SSLEngineResult verifyProtocolSelection(SSLEngineResult var1) throws SSLException {
      if (var1.getHandshakeStatus() == HandshakeStatus.FINISHED) {
         AlpnSelector var2 = this.alpnSelector;
         if (var2 == null) {
            try {
               String var5 = this.getApplicationProtocol();
               if (var5.isEmpty()) {
                  this.selectionListener.unsupported();
               } else {
                  this.selectionListener.selected(var5);
               }
            } catch (Throwable var4) {
               throw SslUtils.toSSLHandshakeException(var4);
            }
         } else {
            var2.checkUnsupported();
         }
      }

      return var1;
   }

   public String getApplicationProtocol() {
      return Java9SslUtils.getApplicationProtocol(this.getWrappedEngine());
   }

   public String getHandshakeApplicationProtocol() {
      return Java9SslUtils.getHandshakeApplicationProtocol(this.getWrappedEngine());
   }

   public BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector() {
      return Java9SslUtils.getHandshakeApplicationProtocolSelector(this.getWrappedEngine());
   }

   public String getNegotiatedApplicationProtocol() {
      String var2 = this.getApplicationProtocol();
      String var1 = var2;
      if (var2 != null) {
         var1 = var2;
         if (var2.isEmpty()) {
            var1 = null;
         }
      }

      return var1;
   }

   public void setHandshakeApplicationProtocolSelector(BiFunction<SSLEngine, List<String>, String> var1) {
      Java9SslUtils.setHandshakeApplicationProtocolSelector(this.getWrappedEngine(), var1);
   }

   void setNegotiatedApplicationProtocol(String var1) {
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      return this.verifyProtocolSelection(super.unwrap(var1, var2));
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2) throws SSLException {
      return this.verifyProtocolSelection(super.unwrap(var1, var2));
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2, int var3, int var4) throws SSLException {
      return this.verifyProtocolSelection(super.unwrap(var1, var2, var3, var4));
   }

   public SSLEngineResult wrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      return this.verifyProtocolSelection(super.wrap(var1, var2));
   }

   public SSLEngineResult wrap(ByteBuffer[] var1, int var2, int var3, ByteBuffer var4) throws SSLException {
      return this.verifyProtocolSelection(super.wrap(var1, var2, var3, var4));
   }

   public SSLEngineResult wrap(ByteBuffer[] var1, ByteBuffer var2) throws SSLException {
      return this.verifyProtocolSelection(super.wrap(var1, var2));
   }

   private final class AlpnSelector implements BiFunction<SSLEngine, List<String>, String> {
      static final boolean $assertionsDisabled = false;
      private boolean called;
      private final JdkApplicationProtocolNegotiator.ProtocolSelector selector;
      final Java9SslEngine this$0;

      AlpnSelector(Java9SslEngine var1, JdkApplicationProtocolNegotiator.ProtocolSelector var2) {
         this.this$0 = var1;
         this.selector = var2;
      }

      public String apply(SSLEngine var1, List<String> var2) {
         this.called = true;

         String var5;
         try {
            var5 = this.selector.select(var2);
         } catch (Exception var3) {
            return null;
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         return var4;
      }

      void checkUnsupported() {
         if (!this.called) {
            if (this.this$0.getApplicationProtocol().isEmpty()) {
               this.selector.unsupported();
            }

         }
      }
   }
}
