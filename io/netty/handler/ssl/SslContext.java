package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.EmptyArrays;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.EncryptedPrivateKeyInfo;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.TrustManagerFactory;

public abstract class SslContext {
   static final CertificateFactory X509_CERT_FACTORY;
   private final boolean startTls;

   static {
      try {
         X509_CERT_FACTORY = CertificateFactory.getInstance("X.509");
      } catch (CertificateException var1) {
         throw new IllegalStateException("unable to instance X.509 CertificateFactory", var1);
      }
   }

   protected SslContext() {
      this(false);
   }

   protected SslContext(boolean var1) {
      this.startTls = var1;
   }

   static KeyManagerFactory buildKeyManagerFactory(X509Certificate[] var0, String var1, PrivateKey var2, String var3, KeyManagerFactory var4) throws KeyStoreException, NoSuchAlgorithmException, IOException, CertificateException, UnrecoverableKeyException {
      char[] var7;
      if (var3 == null) {
         var7 = EmptyArrays.EMPTY_CHARS;
      } else {
         var7 = var3.toCharArray();
      }

      KeyStore var6 = buildKeyStore(var0, var2, var7);
      KeyManagerFactory var5 = var4;
      if (var4 == null) {
         var5 = KeyManagerFactory.getInstance(var1);
      }

      var5.init(var6, var7);
      return var5;
   }

   static KeyManagerFactory buildKeyManagerFactory(X509Certificate[] var0, PrivateKey var1, String var2, KeyManagerFactory var3) throws UnrecoverableKeyException, KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
      return buildKeyManagerFactory(var0, KeyManagerFactory.getDefaultAlgorithm(), var1, var2, var3);
   }

   static KeyStore buildKeyStore(X509Certificate[] var0, PrivateKey var1, char[] var2) throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
      KeyStore var3 = KeyStore.getInstance(KeyStore.getDefaultType());
      var3.load((InputStream)null, (char[])null);
      var3.setKeyEntry("key", var1, var2, var0);
      return var3;
   }

   @Deprecated
   protected static TrustManagerFactory buildTrustManagerFactory(File var0, TrustManagerFactory var1) throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException {
      return buildTrustManagerFactory(toX509Certificates(var0), var1);
   }

   static TrustManagerFactory buildTrustManagerFactory(X509Certificate[] var0, TrustManagerFactory var1) throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException {
      KeyStore var5 = KeyStore.getInstance(KeyStore.getDefaultType());
      var5.load((InputStream)null, (char[])null);
      int var4 = var0.length;
      int var2 = 0;

      for(int var3 = 1; var2 < var4; ++var2) {
         X509Certificate var6 = var0[var2];
         var5.setCertificateEntry(Integer.toString(var3), var6);
         ++var3;
      }

      TrustManagerFactory var7 = var1;
      if (var1 == null) {
         var7 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
      }

      var7.init(var5);
      return var7;
   }

   public static SslProvider defaultClientProvider() {
      return defaultProvider();
   }

   private static SslProvider defaultProvider() {
      return OpenSsl.isAvailable() ? SslProvider.OPENSSL : SslProvider.JDK;
   }

   public static SslProvider defaultServerProvider() {
      return defaultProvider();
   }

   protected static PKCS8EncodedKeySpec generateKeySpec(char[] var0, byte[] var1) throws IOException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidKeyException, InvalidAlgorithmParameterException {
      if (var0 == null) {
         return new PKCS8EncodedKeySpec(var1);
      } else {
         EncryptedPrivateKeyInfo var4 = new EncryptedPrivateKeyInfo(var1);
         SecretKey var3 = SecretKeyFactory.getInstance(var4.getAlgName()).generateSecret(new PBEKeySpec(var0));
         Cipher var2 = Cipher.getInstance(var4.getAlgName());
         var2.init(2, var3, var4.getAlgParameters());
         return var4.getKeySpec(var2);
      }
   }

   private static X509Certificate[] getCertificatesFromBuffers(ByteBuf[] param0) throws CertificateException {
      // $FF: Couldn't be decompiled
   }

   private static PrivateKey getPrivateKeyFromByteBuffer(ByteBuf var0, String var1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, KeyException, IOException {
      byte[] var2 = new byte[var0.readableBytes()];
      var0.readBytes(var2).release();
      char[] var6;
      if (var1 == null) {
         var6 = null;
      } else {
         var6 = var1.toCharArray();
      }

      PKCS8EncodedKeySpec var7 = generateKeySpec(var6, var2);

      PrivateKey var8;
      try {
         var8 = KeyFactory.getInstance("RSA").generatePrivate(var7);
         return var8;
      } catch (InvalidKeySpecException var5) {
         try {
            var8 = KeyFactory.getInstance("DSA").generatePrivate(var7);
            return var8;
         } catch (InvalidKeySpecException var4) {
            try {
               PrivateKey var9 = KeyFactory.getInstance("EC").generatePrivate(var7);
               return var9;
            } catch (InvalidKeySpecException var3) {
               throw new InvalidKeySpecException("Neither RSA, DSA nor EC worked", var3);
            }
         }
      }
   }

   @Deprecated
   public static SslContext newClientContext() throws SSLException {
      return newClientContext((SslProvider)null, (File)null, (TrustManagerFactory)null);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0) throws SSLException {
      return newClientContext(var0, (File)null, (TrustManagerFactory)null);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, File var1) throws SSLException {
      return newClientContext(var0, var1, (TrustManagerFactory)null);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, File var1, TrustManagerFactory var2) throws SSLException {
      return newClientContext(var0, var1, var2, (Iterable)null, IdentityCipherSuiteFilter.INSTANCE, (ApplicationProtocolConfig)null, 0L, 0L);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, long var10, long var12) throws SSLException {
      try {
         SslContext var15 = newClientContextInternal(var0, (Provider)null, toX509Certificates(var1), var2, toX509Certificates(var3), toPrivateKey(var4, var5), var5, var6, var7, var8, var9, (String[])null, var10, var12, false);
         return var15;
      } catch (Exception var14) {
         if (var14 instanceof SSLException) {
            throw (SSLException)var14;
         } else {
            throw new SSLException("failed to initialize the client-side SSL context", var14);
         }
      }
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, File var1, TrustManagerFactory var2, Iterable<String> var3, CipherSuiteFilter var4, ApplicationProtocolConfig var5, long var6, long var8) throws SSLException {
      return newClientContext(var0, var1, var2, (File)null, (File)null, (String)null, (KeyManagerFactory)null, var3, var4, var5, var6, var8);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, File var1, TrustManagerFactory var2, Iterable<String> var3, Iterable<String> var4, long var5, long var7) throws SSLException {
      return newClientContext(var0, var1, var2, (File)null, (File)null, (String)null, (KeyManagerFactory)null, var3, IdentityCipherSuiteFilter.INSTANCE, toApplicationProtocolConfig(var4), var5, var7);
   }

   @Deprecated
   public static SslContext newClientContext(SslProvider var0, TrustManagerFactory var1) throws SSLException {
      return newClientContext(var0, (File)null, var1);
   }

   @Deprecated
   public static SslContext newClientContext(File var0) throws SSLException {
      return newClientContext((SslProvider)null, (File)var0);
   }

   @Deprecated
   public static SslContext newClientContext(File var0, TrustManagerFactory var1) throws SSLException {
      return newClientContext((SslProvider)null, var0, var1);
   }

   @Deprecated
   public static SslContext newClientContext(File var0, TrustManagerFactory var1, Iterable<String> var2, CipherSuiteFilter var3, ApplicationProtocolConfig var4, long var5, long var7) throws SSLException {
      return newClientContext((SslProvider)null, var0, var1, var2, var3, var4, var5, var7);
   }

   @Deprecated
   public static SslContext newClientContext(File var0, TrustManagerFactory var1, Iterable<String> var2, Iterable<String> var3, long var4, long var6) throws SSLException {
      return newClientContext((SslProvider)null, (File)var0, (TrustManagerFactory)var1, (Iterable)var2, (Iterable)var3, var4, var6);
   }

   @Deprecated
   public static SslContext newClientContext(TrustManagerFactory var0) throws SSLException {
      return newClientContext((SslProvider)null, (File)null, var0);
   }

   static SslContext newClientContextInternal(SslProvider var0, Provider var1, X509Certificate[] var2, TrustManagerFactory var3, X509Certificate[] var4, PrivateKey var5, String var6, KeyManagerFactory var7, Iterable<String> var8, CipherSuiteFilter var9, ApplicationProtocolConfig var10, String[] var11, long var12, long var14, boolean var16) throws SSLException {
      if (var0 == null) {
         var0 = defaultClientProvider();
      }

      int var17 = null.$SwitchMap$io$netty$handler$ssl$SslProvider[var0.ordinal()];
      if (var17 != 1) {
         if (var17 != 2) {
            if (var17 == 3) {
               verifyNullSslContextProvider(var0, var1);
               return new ReferenceCountedOpenSslClientContext(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var14, var16);
            } else {
               throw new Error(var0.toString());
            }
         } else {
            verifyNullSslContextProvider(var0, var1);
            return new OpenSslClientContext(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var14, var16);
         }
      } else if (!var16) {
         return new JdkSslClientContext(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var14);
      } else {
         StringBuilder var18 = new StringBuilder();
         var18.append("OCSP is not supported with this SslProvider: ");
         var18.append(var0);
         throw new IllegalArgumentException(var18.toString());
      }
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, File var2) throws SSLException {
      return newServerContext(var0, var1, var2, (String)null);
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, File var2, String var3) throws SSLException {
      return newServerContext(var0, var1, var2, var3, (Iterable)null, (CipherSuiteFilter)IdentityCipherSuiteFilter.INSTANCE, (ApplicationProtocolConfig)null, 0L, 0L);
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, File var2, String var3, Iterable<String> var4, CipherSuiteFilter var5, ApplicationProtocolConfig var6, long var7, long var9) throws SSLException {
      return newServerContext(var0, (File)null, (TrustManagerFactory)null, var1, var2, var3, (KeyManagerFactory)null, var4, var5, var6, var7, var9);
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, File var2, String var3, Iterable<String> var4, Iterable<String> var5, long var6, long var8) throws SSLException {
      return newServerContext(var0, var1, var2, var3, (Iterable)var4, (CipherSuiteFilter)IdentityCipherSuiteFilter.INSTANCE, (ApplicationProtocolConfig)toApplicationProtocolConfig(var5), var6, var8);
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, File var2, String var3, TrustManagerFactory var4, Iterable<String> var5, Iterable<String> var6, long var7, long var9) throws SSLException {
      return newServerContext(var0, (File)null, var4, var1, var2, var3, (KeyManagerFactory)null, var5, IdentityCipherSuiteFilter.INSTANCE, toApplicationProtocolConfig(var6), var7, var9);
   }

   @Deprecated
   public static SslContext newServerContext(SslProvider var0, File var1, TrustManagerFactory var2, File var3, File var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, long var10, long var12) throws SSLException {
      try {
         SslContext var15 = newServerContextInternal(var0, (Provider)null, toX509Certificates(var1), var2, toX509Certificates(var3), toPrivateKey(var4, var5), var5, var6, var7, var8, var9, var10, var12, ClientAuth.NONE, (String[])null, false, false);
         return var15;
      } catch (Exception var14) {
         if (var14 instanceof SSLException) {
            throw (SSLException)var14;
         } else {
            throw new SSLException("failed to initialize the server-side SSL context", var14);
         }
      }
   }

   @Deprecated
   public static SslContext newServerContext(File var0, File var1) throws SSLException {
      return newServerContext((File)var0, var1, (String)null);
   }

   @Deprecated
   public static SslContext newServerContext(File var0, File var1, String var2) throws SSLException {
      return newServerContext((SslProvider)null, var0, var1, var2);
   }

   @Deprecated
   public static SslContext newServerContext(File var0, File var1, String var2, Iterable<String> var3, CipherSuiteFilter var4, ApplicationProtocolConfig var5, long var6, long var8) throws SSLException {
      return newServerContext((SslProvider)null, var0, var1, var2, (Iterable)var3, (CipherSuiteFilter)var4, (ApplicationProtocolConfig)var5, var6, var8);
   }

   @Deprecated
   public static SslContext newServerContext(File var0, File var1, String var2, Iterable<String> var3, Iterable<String> var4, long var5, long var7) throws SSLException {
      return newServerContext((SslProvider)null, var0, (File)var1, (String)var2, (Iterable)var3, (Iterable)var4, var5, var7);
   }

   static SslContext newServerContextInternal(SslProvider var0, Provider var1, X509Certificate[] var2, TrustManagerFactory var3, X509Certificate[] var4, PrivateKey var5, String var6, KeyManagerFactory var7, Iterable<String> var8, CipherSuiteFilter var9, ApplicationProtocolConfig var10, long var11, long var13, ClientAuth var15, String[] var16, boolean var17, boolean var18) throws SSLException {
      if (var0 == null) {
         var0 = defaultServerProvider();
      }

      int var19 = null.$SwitchMap$io$netty$handler$ssl$SslProvider[var0.ordinal()];
      if (var19 != 1) {
         if (var19 != 2) {
            if (var19 == 3) {
               verifyNullSslContextProvider(var0, var1);
               return new ReferenceCountedOpenSslServerContext(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13, var15, var16, var17, var18);
            } else {
               throw new Error(var0.toString());
            }
         } else {
            verifyNullSslContextProvider(var0, var1);
            return new OpenSslServerContext(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13, var15, var16, var17, var18);
         }
      } else if (!var18) {
         return new JdkSslServerContext(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13, var15, var16, var17);
      } else {
         StringBuilder var20 = new StringBuilder();
         var20.append("OCSP is not supported with this SslProvider: ");
         var20.append(var0);
         throw new IllegalArgumentException(var20.toString());
      }
   }

   static ApplicationProtocolConfig toApplicationProtocolConfig(Iterable<String> var0) {
      ApplicationProtocolConfig var1;
      if (var0 == null) {
         var1 = ApplicationProtocolConfig.DISABLED;
      } else {
         var1 = new ApplicationProtocolConfig(ApplicationProtocolConfig.Protocol.NPN_AND_ALPN, ApplicationProtocolConfig.SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL, ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT, var0);
      }

      return var1;
   }

   static PrivateKey toPrivateKey(File var0, String var1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, KeyException, IOException {
      return var0 == null ? null : getPrivateKeyFromByteBuffer(PemReader.readPrivateKey(var0), var1);
   }

   static PrivateKey toPrivateKey(InputStream var0, String var1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException, InvalidAlgorithmParameterException, KeyException, IOException {
      return var0 == null ? null : getPrivateKeyFromByteBuffer(PemReader.readPrivateKey(var0), var1);
   }

   static PrivateKey toPrivateKeyInternal(File var0, String var1) throws SSLException {
      try {
         PrivateKey var3 = toPrivateKey(var0, var1);
         return var3;
      } catch (Exception var2) {
         throw new SSLException(var2);
      }
   }

   static X509Certificate[] toX509Certificates(File var0) throws CertificateException {
      return var0 == null ? null : getCertificatesFromBuffers(PemReader.readCertificates(var0));
   }

   static X509Certificate[] toX509Certificates(InputStream var0) throws CertificateException {
      return var0 == null ? null : getCertificatesFromBuffers(PemReader.readCertificates(var0));
   }

   static X509Certificate[] toX509CertificatesInternal(File var0) throws SSLException {
      try {
         X509Certificate[] var2 = toX509Certificates(var0);
         return var2;
      } catch (CertificateException var1) {
         throw new SSLException(var1);
      }
   }

   private static void verifyNullSslContextProvider(SslProvider var0, Provider var1) {
      if (var1 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Java Security Provider unsupported for SslProvider: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public abstract ApplicationProtocolNegotiator applicationProtocolNegotiator();

   public abstract List<String> cipherSuites();

   public abstract boolean isClient();

   public final boolean isServer() {
      return this.isClient() ^ true;
   }

   public abstract SSLEngine newEngine(ByteBufAllocator var1);

   public abstract SSLEngine newEngine(ByteBufAllocator var1, String var2, int var3);

   public final SslHandler newHandler(ByteBufAllocator var1) {
      return this.newHandler(var1, this.startTls);
   }

   public final SslHandler newHandler(ByteBufAllocator var1, String var2, int var3) {
      return this.newHandler(var1, var2, var3, this.startTls);
   }

   protected SslHandler newHandler(ByteBufAllocator var1, String var2, int var3, boolean var4) {
      return new SslHandler(this.newEngine(var1, var2, var3), var4);
   }

   protected SslHandler newHandler(ByteBufAllocator var1, boolean var2) {
      return new SslHandler(this.newEngine(var1), var2);
   }

   @Deprecated
   public final List<String> nextProtocols() {
      return this.applicationProtocolNegotiator().protocols();
   }

   public abstract long sessionCacheSize();

   public abstract SSLSessionContext sessionContext();

   public abstract long sessionTimeout();
}
