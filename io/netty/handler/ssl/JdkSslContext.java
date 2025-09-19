package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.crypto.NoSuchPaddingException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManager;

public class JdkSslContext extends SslContext {
   private static final List<String> DEFAULT_CIPHERS;
   private static final String[] DEFAULT_PROTOCOLS;
   static final String PROTOCOL = "TLS";
   private static final Set<String> SUPPORTED_CIPHERS;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(JdkSslContext.class);
   private final JdkApplicationProtocolNegotiator apn;
   private final String[] cipherSuites;
   private final ClientAuth clientAuth;
   private final boolean isClient;
   private final String[] protocols;
   private final SSLContext sslContext;
   private final List<String> unmodifiableCipherSuites;

   static {
      SSLContext var1;
      try {
         var1 = SSLContext.getInstance("TLS");
         var1.init((KeyManager[])null, (TrustManager[])null, (SecureRandom)null);
      } catch (Exception var7) {
         throw new Error("failed to initialize the default SSL context", var7);
      }

      SSLEngine var8 = var1.createSSLEngine();
      String[] var3 = var8.getSupportedProtocols();
      HashSet var2 = new HashSet(var3.length);

      int var0;
      for(var0 = 0; var0 < var3.length; ++var0) {
         var2.add(var3[var0]);
      }

      ArrayList var13 = new ArrayList();
      SslUtils.addIfSupported(var2, var13, "TLSv1.2", "TLSv1.1", "TLSv1");
      if (!var13.isEmpty()) {
         DEFAULT_PROTOCOLS = (String[])var13.toArray(new String[var13.size()]);
      } else {
         DEFAULT_PROTOCOLS = var8.getEnabledProtocols();
      }

      String[] var10 = var8.getSupportedCipherSuites();
      SUPPORTED_CIPHERS = new HashSet(var10.length);

      for(var0 = 0; var0 < var10.length; ++var0) {
         String var5 = var10[var0];
         Set var14 = SUPPORTED_CIPHERS;
         var14.add(var5);
         if (var5.startsWith("SSL_")) {
            StringBuilder var4 = new StringBuilder();
            var4.append("TLS_");
            var4.append(var5.substring(4));
            String var15 = var4.toString();

            try {
               var8.setEnabledCipherSuites(new String[]{var15});
               var14.add(var15);
            } catch (IllegalArgumentException var6) {
            }
         }
      }

      ArrayList var11 = new ArrayList();
      SslUtils.addIfSupported(SUPPORTED_CIPHERS, var11, SslUtils.DEFAULT_CIPHER_SUITES);
      SslUtils.useFallbackCiphersIfDefaultIsEmpty(var11, (String[])var8.getEnabledCipherSuites());
      List var9 = Collections.unmodifiableList(var11);
      DEFAULT_CIPHERS = var9;
      InternalLogger var12 = logger;
      if (var12.isDebugEnabled()) {
         var12.debug("Default protocols (JDK): {} ", (Object)Arrays.asList(DEFAULT_PROTOCOLS));
         var12.debug("Default cipher suites (JDK): {}", (Object)var9);
      }

   }

   public JdkSslContext(SSLContext var1, boolean var2, ClientAuth var3) {
      this(var1, var2, (Iterable)null, IdentityCipherSuiteFilter.INSTANCE, JdkDefaultApplicationProtocolNegotiator.INSTANCE, var3, (String[])null, false);
   }

   public JdkSslContext(SSLContext var1, boolean var2, Iterable<String> var3, CipherSuiteFilter var4, ApplicationProtocolConfig var5, ClientAuth var6) {
      this(var1, var2, var3, var4, toNegotiator(var5, var2 ^ true), var6, (String[])null, false);
   }

   JdkSslContext(SSLContext var1, boolean var2, Iterable<String> var3, CipherSuiteFilter var4, JdkApplicationProtocolNegotiator var5, ClientAuth var6, String[] var7, boolean var8) {
      super(var8);
      this.apn = (JdkApplicationProtocolNegotiator)ObjectUtil.checkNotNull(var5, "apn");
      this.clientAuth = (ClientAuth)ObjectUtil.checkNotNull(var6, "clientAuth");
      String[] var10 = ((CipherSuiteFilter)ObjectUtil.checkNotNull(var4, "cipherFilter")).filterCipherSuites(var3, DEFAULT_CIPHERS, SUPPORTED_CIPHERS);
      this.cipherSuites = var10;
      String[] var9 = var7;
      if (var7 == null) {
         var9 = DEFAULT_PROTOCOLS;
      }

      this.protocols = var9;
      this.unmodifiableCipherSuites = Collections.unmodifiableList(Arrays.asList(var10));
      this.sslContext = (SSLContext)ObjectUtil.checkNotNull(var1, "sslContext");
      this.isClient = var2;
   }

   @Deprecated
   protected static KeyManagerFactory buildKeyManagerFactory(File var0, File var1, String var2, KeyManagerFactory var3) throws UnrecoverableKeyException, KeyStoreException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, CertificateException, KeyException, IOException {
      String var5 = Security.getProperty("ssl.KeyManagerFactory.algorithm");
      String var4 = var5;
      if (var5 == null) {
         var4 = "SunX509";
      }

      return buildKeyManagerFactory(var0, var4, var1, var2, var3);
   }

   @Deprecated
   protected static KeyManagerFactory buildKeyManagerFactory(File var0, String var1, File var2, String var3, KeyManagerFactory var4) throws KeyStoreException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, IOException, CertificateException, KeyException, UnrecoverableKeyException {
      return buildKeyManagerFactory(toX509Certificates(var0), var1, toPrivateKey(var2, var3), var3, var4);
   }

   private SSLEngine configureAndWrapEngine(SSLEngine var1, ByteBufAllocator var2) {
      var1.setEnabledCipherSuites(this.cipherSuites);
      var1.setEnabledProtocols(this.protocols);
      var1.setUseClientMode(this.isClient());
      if (this.isServer()) {
         int var3 = null.$SwitchMap$io$netty$handler$ssl$ClientAuth[this.clientAuth.ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Unknown auth ");
                  var5.append(this.clientAuth);
                  throw new Error(var5.toString());
               }
            } else {
               var1.setNeedClientAuth(true);
            }
         } else {
            var1.setWantClientAuth(true);
         }
      }

      JdkApplicationProtocolNegotiator.SslEngineWrapperFactory var4 = this.apn.wrapperFactory();
      return var4 instanceof JdkApplicationProtocolNegotiator.AllocatorAwareSslEngineWrapperFactory ? ((JdkApplicationProtocolNegotiator.AllocatorAwareSslEngineWrapperFactory)var4).wrapSslEngine(var1, var2, this.apn, this.isServer()) : var4.wrapSslEngine(var1, this.apn, this.isServer());
   }

   static JdkApplicationProtocolNegotiator toNegotiator(ApplicationProtocolConfig var0, boolean var1) {
      if (var0 == null) {
         return JdkDefaultApplicationProtocolNegotiator.INSTANCE;
      } else {
         int var2 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[var0.protocol().ordinal()];
         if (var2 != 1) {
            StringBuilder var3;
            if (var2 != 2) {
               if (var2 == 3) {
                  if (var1) {
                     var2 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior[var0.selectedListenerFailureBehavior().ordinal()];
                     if (var2 != 1) {
                        if (var2 == 2) {
                           return new JdkNpnApplicationProtocolNegotiator(true, var0.supportedProtocols());
                        } else {
                           var3 = new StringBuilder("JDK provider does not support ");
                           var3.append(var0.selectedListenerFailureBehavior());
                           var3.append(" failure behavior");
                           throw new UnsupportedOperationException(var3.toString());
                        }
                     } else {
                        return new JdkNpnApplicationProtocolNegotiator(false, var0.supportedProtocols());
                     }
                  } else {
                     var2 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[var0.selectorFailureBehavior().ordinal()];
                     if (var2 != 1) {
                        if (var2 == 2) {
                           return new JdkNpnApplicationProtocolNegotiator(false, var0.supportedProtocols());
                        } else {
                           var3 = new StringBuilder("JDK provider does not support ");
                           var3.append(var0.selectorFailureBehavior());
                           var3.append(" failure behavior");
                           throw new UnsupportedOperationException(var3.toString());
                        }
                     } else {
                        return new JdkNpnApplicationProtocolNegotiator(true, var0.supportedProtocols());
                     }
                  }
               } else {
                  var3 = new StringBuilder("JDK provider does not support ");
                  var3.append(var0.protocol());
                  var3.append(" protocol");
                  throw new UnsupportedOperationException(var3.toString());
               }
            } else if (var1) {
               var2 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[var0.selectorFailureBehavior().ordinal()];
               if (var2 != 1) {
                  if (var2 == 2) {
                     return new JdkAlpnApplicationProtocolNegotiator(false, var0.supportedProtocols());
                  } else {
                     var3 = new StringBuilder("JDK provider does not support ");
                     var3.append(var0.selectorFailureBehavior());
                     var3.append(" failure behavior");
                     throw new UnsupportedOperationException(var3.toString());
                  }
               } else {
                  return new JdkAlpnApplicationProtocolNegotiator(true, var0.supportedProtocols());
               }
            } else {
               var2 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior[var0.selectedListenerFailureBehavior().ordinal()];
               if (var2 != 1) {
                  if (var2 == 2) {
                     return new JdkAlpnApplicationProtocolNegotiator(true, var0.supportedProtocols());
                  } else {
                     var3 = new StringBuilder("JDK provider does not support ");
                     var3.append(var0.selectedListenerFailureBehavior());
                     var3.append(" failure behavior");
                     throw new UnsupportedOperationException(var3.toString());
                  }
               } else {
                  return new JdkAlpnApplicationProtocolNegotiator(false, var0.supportedProtocols());
               }
            }
         } else {
            return JdkDefaultApplicationProtocolNegotiator.INSTANCE;
         }
      }
   }

   public final JdkApplicationProtocolNegotiator applicationProtocolNegotiator() {
      return this.apn;
   }

   public final List<String> cipherSuites() {
      return this.unmodifiableCipherSuites;
   }

   public final SSLContext context() {
      return this.sslContext;
   }

   public final boolean isClient() {
      return this.isClient;
   }

   public final SSLEngine newEngine(ByteBufAllocator var1) {
      return this.configureAndWrapEngine(this.context().createSSLEngine(), var1);
   }

   public final SSLEngine newEngine(ByteBufAllocator var1, String var2, int var3) {
      return this.configureAndWrapEngine(this.context().createSSLEngine(var2, var3), var1);
   }

   public final long sessionCacheSize() {
      return (long)this.sessionContext().getSessionCacheSize();
   }

   public final SSLSessionContext sessionContext() {
      return this.isServer() ? this.context().getServerSessionContext() : this.context().getClientSessionContext();
   }

   public final long sessionTimeout() {
      return (long)this.sessionContext().getSessionTimeout();
   }
}
