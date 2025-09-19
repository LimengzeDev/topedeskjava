package com.lzy.okgo.https;

import com.lzy.okgo.utils.OkLogger;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class HttpsUtils {
   public static HostnameVerifier UnSafeHostnameVerifier = new HostnameVerifier() {
      public boolean verify(String var1, SSLSession var2) {
         return true;
      }
   };
   public static X509TrustManager UnSafeTrustManager = new X509TrustManager() {
      public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
      }

      public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
      }

      public X509Certificate[] getAcceptedIssuers() {
         return new X509Certificate[0];
      }
   };

   private static X509TrustManager chooseTrustManager(TrustManager[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         TrustManager var3 = var0[var1];
         if (var3 instanceof X509TrustManager) {
            return (X509TrustManager)var3;
         }
      }

      return null;
   }

   public static SSLParams getSslSocketFactory() {
      return getSslSocketFactoryBase((X509TrustManager)null, (InputStream)null, (String)null);
   }

   public static SSLParams getSslSocketFactory(InputStream var0, String var1, X509TrustManager var2) {
      return getSslSocketFactoryBase(var2, var0, var1);
   }

   public static SSLParams getSslSocketFactory(InputStream var0, String var1, InputStream... var2) {
      return getSslSocketFactoryBase((X509TrustManager)null, var0, var1, var2);
   }

   public static SSLParams getSslSocketFactory(X509TrustManager var0) {
      return getSslSocketFactoryBase(var0, (InputStream)null, (String)null);
   }

   public static SSLParams getSslSocketFactory(InputStream... var0) {
      return getSslSocketFactoryBase((X509TrustManager)null, (InputStream)null, (String)null, var0);
   }

   private static SSLParams getSslSocketFactoryBase(X509TrustManager var0, InputStream var1, String var2, InputStream... var3) {
      SSLParams var4 = new SSLParams();

      NoSuchAlgorithmException var18;
      label47: {
         KeyManagementException var10000;
         label51: {
            KeyManager[] var14;
            TrustManager[] var16;
            boolean var10001;
            try {
               var14 = prepareKeyManager(var1, var2);
               var16 = prepareTrustManager(var3);
            } catch (NoSuchAlgorithmException var11) {
               var18 = var11;
               var10001 = false;
               break label47;
            } catch (KeyManagementException var12) {
               var10000 = var12;
               var10001 = false;
               break label51;
            }

            if (var0 == null) {
               if (var16 != null) {
                  try {
                     var0 = chooseTrustManager(var16);
                  } catch (NoSuchAlgorithmException var9) {
                     var18 = var9;
                     var10001 = false;
                     break label47;
                  } catch (KeyManagementException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label51;
                  }
               } else {
                  try {
                     var0 = UnSafeTrustManager;
                  } catch (NoSuchAlgorithmException var7) {
                     var18 = var7;
                     var10001 = false;
                     break label47;
                  } catch (KeyManagementException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label51;
                  }
               }
            }

            try {
               SSLContext var17 = SSLContext.getInstance("TLS");
               var17.init(var14, new TrustManager[]{var0}, (SecureRandom)null);
               var4.sSLSocketFactory = var17.getSocketFactory();
               var4.trustManager = var0;
               return var4;
            } catch (NoSuchAlgorithmException var5) {
               var18 = var5;
               var10001 = false;
               break label47;
            } catch (KeyManagementException var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         KeyManagementException var13 = var10000;
         throw new AssertionError(var13);
      }

      NoSuchAlgorithmException var15 = var18;
      throw new AssertionError(var15);
   }

   private static KeyManager[] prepareKeyManager(InputStream var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            KeyStore var2 = KeyStore.getInstance("BKS");
            var2.load(var0, var1.toCharArray());
            KeyManagerFactory var4 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            var4.init(var2, var1.toCharArray());
            KeyManager[] var5 = var4.getKeyManagers();
            return var5;
         } catch (Exception var3) {
            OkLogger.printStackTrace(var3);
         }
      }

      return null;
   }

   private static TrustManager[] prepareTrustManager(InputStream... param0) {
      // $FF: Couldn't be decompiled
   }

   public static class SSLParams {
      public SSLSocketFactory sSLSocketFactory;
      public X509TrustManager trustManager;
   }
}
