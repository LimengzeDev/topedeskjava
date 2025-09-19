package com.tpln.netty.net;

import android.os.Build.VERSION;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class MySSLSocketFactory extends SSLSocketFactory {
   static String[] cipherSuites;
   static String[] protocols;
   private SSLSocketFactory defaultFactory;

   static {
      label51: {
         IOException var10000;
         label53: {
            SSLSocket var2;
            boolean var10001;
            try {
               var2 = (SSLSocket)SSLSocketFactory.getDefault().createSocket();
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
               break label53;
            }

            if (var2 == null) {
               break label51;
            }

            int var1;
            LinkedList var3;
            String[] var5;
            try {
               var3 = new LinkedList();
               var5 = var2.getSupportedProtocols();
               var1 = var5.length;
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label53;
            }

            for(int var0 = 0; var0 < var1; ++var0) {
               String var4 = var5[var0];

               try {
                  if (!var4.toUpperCase().contains("SSL")) {
                     var3.add(var4);
                  }
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label53;
               }
            }

            try {
               protocols = (String[])var3.toArray(new String[var3.size()]);
               if (VERSION.SDK_INT < 21) {
                  List var12 = Arrays.asList("TLS_RSA_WITH_AES_256_GCM_SHA384", "TLS_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", "TLS_ECHDE_RSA_WITH_AES_128_GCM_SHA256", "TLS_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_RSA_WITH_AES_128_CBC_SHA", "TLS_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
                  List var14 = Arrays.asList(var2.getSupportedCipherSuites());
                  HashSet var11 = new HashSet(var12);
                  var11.retainAll(var14);
                  HashSet var13 = new HashSet(Arrays.asList(var2.getEnabledCipherSuites()));
                  var11.addAll(var13);
                  cipherSuites = (String[])var11.toArray(new String[var11.size()]);
               }
               break label51;
            } catch (IOException var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         IOException var10 = var10000;
         throw new RuntimeException(var10);
      }

   }

   public MySSLSocketFactory(X509TrustManager var1) {
      boolean var10001;
      SSLContext var3;
      try {
         var3 = SSLContext.getInstance("TLS");
      } catch (GeneralSecurityException var6) {
         var10001 = false;
         throw new AssertionError();
      }

      X509TrustManager[] var7;
      if (var1 != null) {
         X509TrustManager[] var2;
         try {
            var2 = new X509TrustManager[1];
         } catch (GeneralSecurityException var5) {
            var10001 = false;
            throw new AssertionError();
         }

         var2[0] = var1;
         var7 = var2;
      } else {
         var7 = null;
      }

      try {
         var3.init((KeyManager[])null, var7, (SecureRandom)null);
         this.defaultFactory = var3.getSocketFactory();
      } catch (GeneralSecurityException var4) {
         var10001 = false;
         throw new AssertionError();
      }
   }

   private void upgradeTLS(SSLSocket var1) {
      String[] var2 = protocols;
      if (var2 != null) {
         var1.setEnabledProtocols(var2);
      }

      if (VERSION.SDK_INT < 21) {
         var2 = cipherSuites;
         if (var2 != null) {
            var1.setEnabledCipherSuites(var2);
         }
      }

   }

   public Socket createSocket(String var1, int var2) throws IOException, UnknownHostException {
      Socket var3 = this.defaultFactory.createSocket(var1, var2);
      if (var3 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var3);
      }

      return var3;
   }

   public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException, UnknownHostException {
      Socket var5 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var5 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var5);
      }

      return var5;
   }

   public Socket createSocket(InetAddress var1, int var2) throws IOException {
      Socket var3 = this.defaultFactory.createSocket(var1, var2);
      if (var3 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var3);
      }

      return var3;
   }

   public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
      Socket var5 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var5 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var5);
      }

      return var5;
   }

   public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
      var1 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var1 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var1);
      }

      return var1;
   }

   public String[] getDefaultCipherSuites() {
      return cipherSuites;
   }

   public String[] getSupportedCipherSuites() {
      return cipherSuites;
   }
}
