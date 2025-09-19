package io.netty.handler.ssl;

import java.io.File;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

@Deprecated
public final class JdkSslClientContext extends JdkSslContext {
   @Deprecated
   public JdkSslClientContext() throws SSLException {
      this((File)null, (TrustManagerFactory)null);
   }

   @Deprecated
   public JdkSslClientContext(File var1) throws SSLException {
      this(var1, (TrustManagerFactory)null);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2) throws SSLException {
      this(var1, var2, (Iterable)null, IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator)JdkDefaultApplicationProtocolNegotiator.INSTANCE, 0L, 0L);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, long var10, long var12) throws SSLException {
      this(var1, var2, var3, var4, var5, var6, var7, var8, toNegotiator(var9, false), var10, var12);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, JdkApplicationProtocolNegotiator var9, long var10, long var12) throws SSLException {
      super(newSSLContext((Provider)null, toX509CertificatesInternal(var1), var2, toX509CertificatesInternal(var3), toPrivateKeyInternal(var4, var5), var5, var6, var10, var12), true, var7, var8, var9, ClientAuth.NONE, (String[])null, false);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2, Iterable<String> var3, CipherSuiteFilter var4, ApplicationProtocolConfig var5, long var6, long var8) throws SSLException {
      this(var1, var2, var3, var4, toNegotiator(var5, false), var6, var8);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2, Iterable<String> var3, CipherSuiteFilter var4, JdkApplicationProtocolNegotiator var5, long var6, long var8) throws SSLException {
      this((Provider)null, var1, var2, var3, var4, var5, var6, var8);
   }

   @Deprecated
   public JdkSslClientContext(File var1, TrustManagerFactory var2, Iterable<String> var3, Iterable<String> var4, long var5, long var7) throws SSLException {
      this(var1, var2, var3, IdentityCipherSuiteFilter.INSTANCE, (JdkApplicationProtocolNegotiator)toNegotiator(toApplicationProtocolConfig(var4), false), var5, var7);
   }

   JdkSslClientContext(Provider var1, File var2, TrustManagerFactory var3, Iterable<String> var4, CipherSuiteFilter var5, JdkApplicationProtocolNegotiator var6, long var7, long var9) throws SSLException {
      super(newSSLContext(var1, toX509CertificatesInternal(var2), var3, (X509Certificate[])null, (PrivateKey)null, (String)null, (KeyManagerFactory)null, var7, var9), true, var4, var5, var6, ClientAuth.NONE, (String[])null, false);
   }

   JdkSslClientContext(Provider var1, X509Certificate[] var2, TrustManagerFactory var3, X509Certificate[] var4, PrivateKey var5, String var6, KeyManagerFactory var7, Iterable<String> var8, CipherSuiteFilter var9, ApplicationProtocolConfig var10, String[] var11, long var12, long var14) throws SSLException {
      super(newSSLContext(var1, var2, var3, var4, var5, var6, var7, var12, var14), true, var8, var9, toNegotiator(var10, false), ClientAuth.NONE, var11, false);
   }

   @Deprecated
   public JdkSslClientContext(TrustManagerFactory var1) throws SSLException {
      this((File)null, var1);
   }

   private static SSLContext newSSLContext(Provider var0, X509Certificate[] var1, TrustManagerFactory var2, X509Certificate[] var3, PrivateKey var4, String var5, KeyManagerFactory var6, long var7, long var9) throws SSLException {
      Exception var10000;
      label86: {
         TrustManagerFactory var11 = var2;
         boolean var10001;
         if (var1 != null) {
            try {
               var11 = buildTrustManagerFactory(var1, var2);
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label86;
            }
         }

         KeyManagerFactory var22 = var6;
         if (var3 != null) {
            try {
               var22 = buildKeyManagerFactory(var3, var4, var5, var6);
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label86;
            }
         }

         SSLContext var21;
         if (var0 == null) {
            try {
               var21 = SSLContext.getInstance("TLS");
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label86;
            }
         } else {
            try {
               var21 = SSLContext.getInstance("TLS", var0);
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label86;
            }
         }

         KeyManager[] var24;
         if (var22 == null) {
            var24 = null;
         } else {
            try {
               var24 = var22.getKeyManagers();
            } catch (Exception var16) {
               var10000 = var16;
               var10001 = false;
               break label86;
            }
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
               break label86;
            }
         }

         SSLSessionContext var26;
         try {
            var21.init(var24, var25, (SecureRandom)null);
            var26 = var21.getClientSessionContext();
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label86;
         }

         if (var7 > 0L) {
            try {
               var26.setSessionCacheSize((int)Math.min(var7, 2147483647L));
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label86;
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
         throw new SSLException("failed to initialize the client-side SSL context", var23);
      }
   }
}
