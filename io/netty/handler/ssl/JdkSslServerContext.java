package io.netty.handler.ssl;

import java.io.File;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Objects;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

@Deprecated
public final class JdkSslServerContext extends JdkSslContext {
   @Deprecated
   public JdkSslServerContext(File var1, File var2) throws SSLException {
      this(var1, var2, (String)null);
   }

   @Deprecated
   public JdkSslServerContext(File var1, File var2, String var3) throws SSLException {
      this(var1, var2, var3, (Iterable)null, IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator)JdkDefaultApplicationProtocolNegotiator.INSTANCE, 0L, 0L);
   }

   @Deprecated
   public JdkSslServerContext(File var1, File var2, String var3, Iterable<String> var4, CipherSuiteFilter var5, ApplicationProtocolConfig var6, long var7, long var9) throws SSLException {
      this(var1, var2, var3, var4, var5, toNegotiator(var6, true), var7, var9);
   }

   @Deprecated
   public JdkSslServerContext(File var1, File var2, String var3, Iterable<String> var4, CipherSuiteFilter var5, JdkApplicationProtocolNegotiator var6, long var7, long var9) throws SSLException {
      this((Provider)null, var1, var2, var3, var4, var5, var6, var7, var9);
   }

   @Deprecated
   public JdkSslServerContext(File var1, File var2, String var3, Iterable<String> var4, Iterable<String> var5, long var6, long var8) throws SSLException {
      this(var1, var2, var3, var4, IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator)toNegotiator(toApplicationProtocolConfig(var5), true), var6, var8);
   }

   @Deprecated
   public JdkSslServerContext(File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, long var10, long var12) throws SSLException {
      this(var1, var2, var3, var4, var5, var6, var7, var8, toNegotiator(var9, true), var10, var12);
   }

   @Deprecated
   public JdkSslServerContext(File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, JdkApplicationProtocolNegotiator var9, long var10, long var12) throws SSLException {
      super(newSSLContext((Provider)null, toX509CertificatesInternal(var1), var2, toX509CertificatesInternal(var3), toPrivateKeyInternal(var4, var5), var5, var6, var10, var12), false, var7, var8, var9, ClientAuth.NONE, (String[])null, false);
   }

   JdkSslServerContext(Provider var1, File var2, File var3, String var4, Iterable<String> var5, CipherSuiteFilter var6, JdkApplicationProtocolNegotiator var7, long var8, long var10) throws SSLException {
      super(newSSLContext(var1, (X509Certificate[])null, (TrustManagerFactory)null, toX509CertificatesInternal(var2), toPrivateKeyInternal(var3, var4), var4, (KeyManagerFactory)null, var8, var10), false, var5, var6, var7, ClientAuth.NONE, (String[])null, false);
   }

   JdkSslServerContext(Provider var1, X509Certificate[] var2, TrustManagerFactory var3, X509Certificate[] var4, PrivateKey var5, String var6, KeyManagerFactory var7, Iterable<String> var8, CipherSuiteFilter var9, ApplicationProtocolConfig var10, long var11, long var13, ClientAuth var15, String[] var16, boolean var17) throws SSLException {
      super(newSSLContext(var1, var2, var3, var4, var5, var6, var7, var11, var13), false, var8, var9, toNegotiator(var10, true), var15, var16, var17);
   }

   private static SSLContext newSSLContext(Provider var0, X509Certificate[] var1, TrustManagerFactory var2, X509Certificate[] var3, PrivateKey var4, String var5, KeyManagerFactory var6, long var7, long var9) throws SSLException {
      if (var4 == null) {
         Objects.requireNonNull(var6, "key, keyManagerFactory");
      }

      Exception var10000;
      label89: {
         TrustManagerFactory var11 = var2;
         boolean var10001;
         if (var1 != null) {
            try {
               var11 = buildTrustManagerFactory(var1, var2);
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label89;
            }
         }

         KeyManagerFactory var22 = var6;
         if (var4 != null) {
            try {
               var22 = buildKeyManagerFactory(var3, var4, var5, var6);
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label89;
            }
         }

         SSLContext var21;
         if (var0 == null) {
            try {
               var21 = SSLContext.getInstance("TLS");
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label89;
            }
         } else {
            try {
               var21 = SSLContext.getInstance("TLS", var0);
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label89;
            }
         }

         KeyManager[] var24;
         try {
            var24 = var22.getKeyManagers();
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label89;
         }

         TrustManager[] var25;
         if (var11 == null) {
            var25 = null;
         } else {
            try {
               var25 = var11.getTrustManagers();
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label89;
            }
         }

         SSLSessionContext var26;
         try {
            var21.init(var24, var25, (SecureRandom)null);
            var26 = var21.getServerSessionContext();
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label89;
         }

         if (var7 > 0L) {
            try {
               var26.setSessionCacheSize((int)Math.min(var7, 2147483647L));
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label89;
            }
         }

         if (var9 <= 0L) {
            return var21;
         }

         try {
            var26.setSessionTimeout((int)Math.min(var9, 2147483647L));
            return var21;
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
         }
      }

      Exception var23 = var10000;
      if (var23 instanceof SSLException) {
         throw (SSLException)var23;
      } else {
         throw new SSLException("failed to initialize the server-side SSL context", var23);
      }
   }
}
