package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.InputStream;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManagerFactory;

public final class SslContextBuilder {
   private ApplicationProtocolConfig apn;
   private CipherSuiteFilter cipherFilter;
   private Iterable<String> ciphers;
   private ClientAuth clientAuth;
   private boolean enableOcsp;
   private final boolean forServer;
   private PrivateKey key;
   private X509Certificate[] keyCertChain;
   private KeyManagerFactory keyManagerFactory;
   private String keyPassword;
   private String[] protocols;
   private SslProvider provider;
   private long sessionCacheSize;
   private long sessionTimeout;
   private Provider sslContextProvider;
   private boolean startTls;
   private X509Certificate[] trustCertCollection;
   private TrustManagerFactory trustManagerFactory;

   private SslContextBuilder(boolean var1) {
      this.cipherFilter = IdentityCipherSuiteFilter.INSTANCE;
      this.clientAuth = ClientAuth.NONE;
      this.forServer = var1;
   }

   public static SslContextBuilder forClient() {
      return new SslContextBuilder(false);
   }

   public static SslContextBuilder forServer(File var0, File var1) {
      return (new SslContextBuilder(true)).keyManager(var0, var1);
   }

   public static SslContextBuilder forServer(File var0, File var1, String var2) {
      return (new SslContextBuilder(true)).keyManager(var0, var1, var2);
   }

   public static SslContextBuilder forServer(InputStream var0, InputStream var1) {
      return (new SslContextBuilder(true)).keyManager(var0, var1);
   }

   public static SslContextBuilder forServer(InputStream var0, InputStream var1, String var2) {
      return (new SslContextBuilder(true)).keyManager(var0, var1, var2);
   }

   public static SslContextBuilder forServer(PrivateKey var0, String var1, X509Certificate... var2) {
      return (new SslContextBuilder(true)).keyManager(var0, var1, var2);
   }

   public static SslContextBuilder forServer(PrivateKey var0, X509Certificate... var1) {
      return (new SslContextBuilder(true)).keyManager(var0, var1);
   }

   public static SslContextBuilder forServer(KeyManagerFactory var0) {
      return (new SslContextBuilder(true)).keyManager(var0);
   }

   public SslContextBuilder applicationProtocolConfig(ApplicationProtocolConfig var1) {
      this.apn = var1;
      return this;
   }

   public SslContext build() throws SSLException {
      return this.forServer ? SslContext.newServerContextInternal(this.provider, this.sslContextProvider, this.trustCertCollection, this.trustManagerFactory, this.keyCertChain, this.key, this.keyPassword, this.keyManagerFactory, this.ciphers, this.cipherFilter, this.apn, this.sessionCacheSize, this.sessionTimeout, this.clientAuth, this.protocols, this.startTls, this.enableOcsp) : SslContext.newClientContextInternal(this.provider, this.sslContextProvider, this.trustCertCollection, this.trustManagerFactory, this.keyCertChain, this.key, this.keyPassword, this.keyManagerFactory, this.ciphers, this.cipherFilter, this.apn, this.protocols, this.sessionCacheSize, this.sessionTimeout, this.enableOcsp);
   }

   public SslContextBuilder ciphers(Iterable<String> var1) {
      return this.ciphers(var1, IdentityCipherSuiteFilter.INSTANCE);
   }

   public SslContextBuilder ciphers(Iterable<String> var1, CipherSuiteFilter var2) {
      ObjectUtil.checkNotNull(var2, "cipherFilter");
      this.ciphers = var1;
      this.cipherFilter = var2;
      return this;
   }

   public SslContextBuilder clientAuth(ClientAuth var1) {
      this.clientAuth = (ClientAuth)ObjectUtil.checkNotNull(var1, "clientAuth");
      return this;
   }

   public SslContextBuilder enableOcsp(boolean var1) {
      this.enableOcsp = var1;
      return this;
   }

   public SslContextBuilder keyManager(File var1, File var2) {
      return this.keyManager((File)var1, (File)var2, (String)null);
   }

   public SslContextBuilder keyManager(File var1, File var2, String var3) {
      X509Certificate[] var4;
      StringBuilder var8;
      try {
         var4 = SslContext.toX509Certificates(var1);
      } catch (Exception var6) {
         var8 = new StringBuilder();
         var8.append("File does not contain valid certificates: ");
         var8.append(var1);
         throw new IllegalArgumentException(var8.toString(), var6);
      }

      PrivateKey var7;
      try {
         var7 = SslContext.toPrivateKey(var2, var3);
      } catch (Exception var5) {
         var8 = new StringBuilder();
         var8.append("File does not contain valid private key: ");
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString(), var5);
      }

      return this.keyManager(var7, var3, var4);
   }

   public SslContextBuilder keyManager(InputStream var1, InputStream var2) {
      return this.keyManager((InputStream)var1, (InputStream)var2, (String)null);
   }

   public SslContextBuilder keyManager(InputStream var1, InputStream var2, String var3) {
      X509Certificate[] var6;
      try {
         var6 = SslContext.toX509Certificates(var1);
      } catch (Exception var5) {
         throw new IllegalArgumentException("Input stream not contain valid certificates.", var5);
      }

      PrivateKey var7;
      try {
         var7 = SslContext.toPrivateKey(var2, var3);
      } catch (Exception var4) {
         throw new IllegalArgumentException("Input stream does not contain valid private key.", var4);
      }

      return this.keyManager(var7, var3, var6);
   }

   public SslContextBuilder keyManager(PrivateKey var1, String var2, X509Certificate... var3) {
      if (this.forServer) {
         ObjectUtil.checkNotNull(var3, "keyCertChain required for servers");
         if (var3.length == 0) {
            throw new IllegalArgumentException("keyCertChain must be non-empty");
         }

         ObjectUtil.checkNotNull(var1, "key required for servers");
      }

      if (var3 != null && var3.length != 0) {
         int var5 = var3.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            if (var3[var4] == null) {
               throw new IllegalArgumentException("keyCertChain contains null entry");
            }
         }

         this.keyCertChain = (X509Certificate[])var3.clone();
      } else {
         this.keyCertChain = null;
      }

      this.key = var1;
      this.keyPassword = var2;
      this.keyManagerFactory = null;
      return this;
   }

   public SslContextBuilder keyManager(PrivateKey var1, X509Certificate... var2) {
      return this.keyManager((PrivateKey)var1, (String)null, (X509Certificate[])var2);
   }

   public SslContextBuilder keyManager(KeyManagerFactory var1) {
      if (this.forServer) {
         ObjectUtil.checkNotNull(var1, "keyManagerFactory required for servers");
      }

      this.keyCertChain = null;
      this.key = null;
      this.keyPassword = null;
      this.keyManagerFactory = var1;
      return this;
   }

   public SslContextBuilder protocols(String... var1) {
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = (String[])var1.clone();
      }

      this.protocols = var1;
      return this;
   }

   public SslContextBuilder sessionCacheSize(long var1) {
      this.sessionCacheSize = var1;
      return this;
   }

   public SslContextBuilder sessionTimeout(long var1) {
      this.sessionTimeout = var1;
      return this;
   }

   public SslContextBuilder sslContextProvider(Provider var1) {
      this.sslContextProvider = var1;
      return this;
   }

   public SslContextBuilder sslProvider(SslProvider var1) {
      this.provider = var1;
      return this;
   }

   public SslContextBuilder startTls(boolean var1) {
      this.startTls = var1;
      return this;
   }

   public SslContextBuilder trustManager(File var1) {
      try {
         SslContextBuilder var5 = this.trustManager(SslContext.toX509Certificates(var1));
         return var5;
      } catch (Exception var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("File does not contain valid certificates: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString(), var4);
      }
   }

   public SslContextBuilder trustManager(InputStream var1) {
      try {
         SslContextBuilder var3 = this.trustManager(SslContext.toX509Certificates(var1));
         return var3;
      } catch (Exception var2) {
         throw new IllegalArgumentException("Input stream does not contain valid certificates.", var2);
      }
   }

   public SslContextBuilder trustManager(TrustManagerFactory var1) {
      this.trustCertCollection = null;
      this.trustManagerFactory = var1;
      return this;
   }

   public SslContextBuilder trustManager(X509Certificate... var1) {
      if (var1 != null) {
         var1 = (X509Certificate[])var1.clone();
      } else {
         var1 = null;
      }

      this.trustCertCollection = var1;
      this.trustManagerFactory = null;
      return this;
   }
}
