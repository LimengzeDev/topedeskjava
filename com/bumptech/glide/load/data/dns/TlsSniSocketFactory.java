package com.bumptech.glide.load.data.dns;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class TlsSniSocketFactory extends SSLSocketFactory {
   private final SSLSocketFactory delegate;
   private final String hostname;
   private final X509TrustManager trustManager;

   public TlsSniSocketFactory(String var1) {
      this.hostname = var1;
      this.delegate = this.createSSLSocketFactory();
      this.trustManager = this.createTrustManager();
   }

   private SSLSocketFactory createSSLSocketFactory() {
      Object var1;
      try {
         X509TrustManager var6 = new X509TrustManager(this) {
            final TlsSniSocketFactory this$0;

            {
               this.this$0 = var1;
            }

            public void checkClientTrusted(X509Certificate[] var1, String var2) {
            }

            public void checkServerTrusted(X509Certificate[] var1, String var2) {
            }

            public X509Certificate[] getAcceptedIssuers() {
               return new X509Certificate[0];
            }
         };
         SSLContext var3 = SSLContext.getInstance("TLS");
         SecureRandom var2 = new SecureRandom();
         var3.init((KeyManager[])null, new TrustManager[]{var6}, var2);
         SSLSocketFactory var7 = var3.getSocketFactory();
         return var7;
      } catch (NoSuchAlgorithmException var4) {
         var1 = var4;
      } catch (KeyManagementException var5) {
         var1 = var5;
      }

      throw new RuntimeException("Failed to create SSLSocketFactory", (Throwable)var1);
   }

   private X509TrustManager createTrustManager() {
      return new X509TrustManager(this) {
         final TlsSniSocketFactory this$0;

         {
            this.this$0 = var1;
         }

         public void checkClientTrusted(X509Certificate[] var1, String var2) {
         }

         public void checkServerTrusted(X509Certificate[] var1, String var2) {
         }

         public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
         }
      };
   }

   public Socket createSocket(String var1, int var2) throws IOException {
      return this.delegate.createSocket(var1, var2);
   }

   public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException {
      return this.delegate.createSocket(var1, var2, var3, var4);
   }

   public Socket createSocket(InetAddress var1, int var2) throws IOException {
      return this.delegate.createSocket(var1, var2);
   }

   public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
      return this.delegate.createSocket(var1, var2, var3, var4);
   }

   public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
      return this.delegate.createSocket(var1, var2, var3, var4);
   }

   public String[] getDefaultCipherSuites() {
      return this.delegate.getDefaultCipherSuites();
   }

   public String[] getSupportedCipherSuites() {
      return this.delegate.getSupportedCipherSuites();
   }

   public X509TrustManager getTrustManager() {
      return this.trustManager;
   }
}
