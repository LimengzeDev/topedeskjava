package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.CertificateVerifier;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.security.PrivateKey;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateRevokedException;
import java.security.cert.X509Certificate;
import java.security.cert.CertPathValidatorException.BasicReason;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

public abstract class ReferenceCountedOpenSslContext extends SslContext implements ReferenceCounted {
   private static final int DEFAULT_BIO_NON_APPLICATION_BUFFER_SIZE;
   private static final Integer DH_KEY_LENGTH;
   static final OpenSslApplicationProtocolNegotiator NONE_PROTOCOL_NEGOTIATOR;
   protected static final int VERIFY_DEPTH = 10;
   private static final ResourceLeakDetector<ReferenceCountedOpenSslContext> leakDetector;
   private static final InternalLogger logger;
   private final OpenSslApplicationProtocolNegotiator apn;
   private volatile int bioNonApplicationBufferSize;
   final ClientAuth clientAuth;
   protected long ctx;
   final ReadWriteLock ctxLock;
   final boolean enableOcsp;
   final OpenSslEngineMap engineMap;
   final Certificate[] keyCertChain;
   private final ResourceLeakTracker<ReferenceCountedOpenSslContext> leak;
   private final int mode;
   final String[] protocols;
   private final AbstractReferenceCounted refCnt;
   private final long sessionCacheSize;
   private final long sessionTimeout;
   private final List<String> unmodifiableCiphers;

   static {
      // $FF: Couldn't be decompiled
   }

   ReferenceCountedOpenSslContext(Iterable<String> var1, CipherSuiteFilter var2, ApplicationProtocolConfig var3, long var4, long var6, int var8, Certificate[] var9, ClientAuth var10, String[] var11, boolean var12, boolean var13, boolean var14) throws SSLException {
      this(var1, var2, toNegotiator(var3), var4, var6, var8, var9, var10, var11, var12, var13, var14);
   }

   ReferenceCountedOpenSslContext(Iterable<String> param1, CipherSuiteFilter param2, OpenSslApplicationProtocolNegotiator param3, long param4, long param6, int param8, Certificate[] param9, ClientAuth param10, String[] param11, boolean param12, boolean param13, boolean param14) throws SSLException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static ResourceLeakTracker access$000(ReferenceCountedOpenSslContext var0) {
      return var0.leak;
   }

   // $FF: synthetic method
   static void access$100(ReferenceCountedOpenSslContext var0) {
      var0.destroy();
   }

   protected static X509Certificate[] certificates(byte[][] var0) {
      int var2 = var0.length;
      X509Certificate[] var3 = new X509Certificate[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = new OpenSslX509Certificate(var0[var1]);
      }

      return var3;
   }

   protected static X509TrustManager chooseTrustManager(TrustManager[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         TrustManager var3 = var0[var1];
         if (var3 instanceof X509TrustManager) {
            return (X509TrustManager)var3;
         }
      }

      throw new IllegalStateException("no X509TrustManager found");
   }

   protected static X509KeyManager chooseX509KeyManager(KeyManager[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         KeyManager var3 = var0[var1];
         if (var3 instanceof X509KeyManager) {
            return (X509KeyManager)var3;
         }
      }

      throw new IllegalStateException("no X509KeyManager found");
   }

   private void destroy() {
      Lock var4 = this.ctxLock.writeLock();
      var4.lock();

      label132: {
         Throwable var10000;
         label136: {
            long var1;
            boolean var10001;
            try {
               var1 = this.ctx;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label136;
            }

            if (var1 == 0L) {
               break label132;
            }

            try {
               if (this.enableOcsp) {
                  SSLContext.disableOcsp(var1);
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label136;
            }

            label124:
            try {
               SSLContext.free(this.ctx);
               this.ctx = 0L;
               break label132;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label124;
            }
         }

         Throwable var3 = var10000;
         var4.unlock();
         throw var3;
      }

      var4.unlock();
   }

   static void freeBio(long var0) {
      if (var0 != 0L) {
         SSL.freeBIO(var0);
      }

   }

   private static long newBIO(ByteBuf param0) throws Exception {
      // $FF: Couldn't be decompiled
   }

   private static int opensslSelectorFailureBehavior(ApplicationProtocolConfig.SelectorFailureBehavior var0) {
      int var1 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[var0.ordinal()];
      if (var1 != 1) {
         if (var1 == 2) {
            return 1;
         } else {
            throw new Error();
         }
      } else {
         return 0;
      }
   }

   static void setKeyMaterial(long param0, X509Certificate[] param2, PrivateKey param3, String param4) throws SSLException {
      // $FF: Couldn't be decompiled
   }

   static long toBIO(ByteBufAllocator var0, PemEncoded var1) throws Exception {
      long var2;
      label598: {
         Throwable var10000;
         label600: {
            boolean var10001;
            ByteBuf var4;
            try {
               var4 = var1.content();
               if (var4.isDirect()) {
                  var2 = newBIO(var4.retainedSlice());
                  break label598;
               }
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label600;
            }

            ByteBuf var78;
            try {
               var78 = var0.directBuffer(var4.readableBytes());
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label600;
            }

            try {
               var78.writeBytes(var4, var4.readerIndex(), var4.readableBytes());
               var2 = newBIO(var78.retainedSlice());
            } finally {
               try {
                  if (var1.isSensitive()) {
                     SslUtils.zeroout(var78);
                  }
               } finally {
                  try {
                     var78.release();
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label600;
                  }
               }

            }

            var1.release();
            return var2;
         }

         Throwable var79 = var10000;
         var1.release();
         throw var79;
      }

      var1.release();
      return var2;
   }

   static long toBIO(PrivateKey var0) throws Exception {
      if (var0 == null) {
         return 0L;
      } else {
         ByteBufAllocator var3 = ByteBufAllocator.DEFAULT;
         PemEncoded var6 = PemPrivateKey.toPEM(var3, true, var0);

         long var1;
         try {
            var1 = toBIO(var3, var6.retain());
         } finally {
            var6.release();
         }

         return var1;
      }
   }

   static long toBIO(X509Certificate... var0) throws Exception {
      if (var0 == null) {
         return 0L;
      } else if (var0.length != 0) {
         ByteBufAllocator var3 = ByteBufAllocator.DEFAULT;
         PemEncoded var6 = PemX509Certificate.toPEM(var3, true, var0);

         long var1;
         try {
            var1 = toBIO(var3, var6.retain());
         } finally {
            var6.release();
         }

         return var1;
      } else {
         throw new IllegalArgumentException("certChain can't be empty");
      }
   }

   static OpenSslApplicationProtocolNegotiator toNegotiator(ApplicationProtocolConfig var0) {
      if (var0 == null) {
         return NONE_PROTOCOL_NEGOTIATOR;
      } else {
         int var1 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[var0.protocol().ordinal()];
         if (var1 != 1 && var1 != 2 && var1 != 3) {
            if (var1 == 4) {
               return NONE_PROTOCOL_NEGOTIATOR;
            } else {
               throw new Error();
            }
         } else {
            var1 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior[var0.selectedListenerFailureBehavior().ordinal()];
            StringBuilder var2;
            if (var1 != 1 && var1 != 2) {
               var2 = new StringBuilder("OpenSSL provider does not support ");
               var2.append(var0.selectedListenerFailureBehavior());
               var2.append(" behavior");
               throw new UnsupportedOperationException(var2.toString());
            } else {
               var1 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior[var0.selectorFailureBehavior().ordinal()];
               if (var1 != 1 && var1 != 2) {
                  var2 = new StringBuilder("OpenSSL provider does not support ");
                  var2.append(var0.selectorFailureBehavior());
                  var2.append(" behavior");
                  throw new UnsupportedOperationException(var2.toString());
               } else {
                  return new OpenSslDefaultApplicationProtocolNegotiator(var0);
               }
            }
         }
      }
   }

   static boolean useExtendedKeyManager(X509KeyManager var0) {
      boolean var1;
      if (PlatformDependent.javaVersion() >= 7 && var0 instanceof X509ExtendedKeyManager) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean useExtendedTrustManager(X509TrustManager var0) {
      boolean var1;
      if (PlatformDependent.javaVersion() >= 7 && var0 instanceof X509ExtendedTrustManager) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public ApplicationProtocolNegotiator applicationProtocolNegotiator() {
      return this.apn;
   }

   public final List<String> cipherSuites() {
      return this.unmodifiableCiphers;
   }

   @Deprecated
   public final long context() {
      Lock var3 = this.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = this.ctx;
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public int getBioNonApplicationBufferSize() {
      return this.bioNonApplicationBufferSize;
   }

   @Deprecated
   public boolean getRejectRemoteInitiatedRenegotiation() {
      return true;
   }

   public final boolean isClient() {
      boolean var1;
      if (this.mode == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   abstract OpenSslKeyMaterialManager keyMaterialManager();

   public final SSLEngine newEngine(ByteBufAllocator var1) {
      return this.newEngine(var1, (String)null, -1);
   }

   public final SSLEngine newEngine(ByteBufAllocator var1, String var2, int var3) {
      return this.newEngine0(var1, var2, var3, true);
   }

   SSLEngine newEngine0(ByteBufAllocator var1, String var2, int var3, boolean var4) {
      return new ReferenceCountedOpenSslEngine(this, var1, var2, var3, var4, true);
   }

   protected final SslHandler newHandler(ByteBufAllocator var1, String var2, int var3, boolean var4) {
      return new SslHandler(this.newEngine0(var1, var2, var3, false), var4);
   }

   protected final SslHandler newHandler(ByteBufAllocator var1, boolean var2) {
      return new SslHandler(this.newEngine0(var1, (String)null, -1, false), var2);
   }

   public final int refCnt() {
      return this.refCnt.refCnt();
   }

   public final boolean release() {
      return this.refCnt.release();
   }

   public final boolean release(int var1) {
      return this.refCnt.release(var1);
   }

   public final ReferenceCounted retain() {
      this.refCnt.retain();
      return this;
   }

   public final ReferenceCounted retain(int var1) {
      this.refCnt.retain(var1);
      return this;
   }

   public final long sessionCacheSize() {
      return this.sessionCacheSize;
   }

   public abstract OpenSslSessionContext sessionContext();

   public final long sessionTimeout() {
      return this.sessionTimeout;
   }

   public void setBioNonApplicationBufferSize(int var1) {
      this.bioNonApplicationBufferSize = ObjectUtil.checkPositiveOrZero(var1, "bioNonApplicationBufferSize");
   }

   @Deprecated
   public void setRejectRemoteInitiatedRenegotiation(boolean var1) {
      if (!var1) {
         throw new UnsupportedOperationException("Renegotiation is not supported");
      }
   }

   @Deprecated
   public final void setTicketKeys(byte[] var1) {
      this.sessionContext().setTicketKeys(var1);
   }

   @Deprecated
   public final long sslCtxPointer() {
      Lock var4 = this.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = this.ctx;
      } finally {
         var4.unlock();
      }

      return var1;
   }

   @Deprecated
   public final OpenSslSessionStats stats() {
      return this.sessionContext().stats();
   }

   public final ReferenceCounted touch() {
      this.refCnt.touch();
      return this;
   }

   public final ReferenceCounted touch(Object var1) {
      this.refCnt.touch(var1);
      return this;
   }

   abstract static class AbstractCertificateVerifier extends CertificateVerifier {
      private final OpenSslEngineMap engineMap;

      AbstractCertificateVerifier(OpenSslEngineMap var1) {
         this.engineMap = var1;
      }

      public final int verify(long var1, byte[][] var3, String var4) {
         X509Certificate[] var6 = ReferenceCountedOpenSslContext.certificates(var3);
         ReferenceCountedOpenSslEngine var9 = this.engineMap.get(var1);

         try {
            this.verify(var9, var6, var4);
            int var5 = CertificateVerifier.X509_V_OK;
            return var5;
         } catch (Throwable var8) {
            ReferenceCountedOpenSslContext.logger.debug("verification of certificate failed", var8);
            SSLHandshakeException var11 = new SSLHandshakeException("General OpenSslEngine problem");
            var11.initCause(var8);
            var9.handshakeException = var11;
            if (var8 instanceof OpenSslCertificateException) {
               return ((OpenSslCertificateException)var8).errorCode();
            } else if (var8 instanceof CertificateExpiredException) {
               return CertificateVerifier.X509_V_ERR_CERT_HAS_EXPIRED;
            } else if (var8 instanceof CertificateNotYetValidException) {
               return CertificateVerifier.X509_V_ERR_CERT_NOT_YET_VALID;
            } else {
               if (PlatformDependent.javaVersion() >= 7) {
                  if (var8 instanceof CertificateRevokedException) {
                     return CertificateVerifier.X509_V_ERR_CERT_REVOKED;
                  }

                  for(Throwable var10 = var8.getCause(); var10 != null; var10 = var10.getCause()) {
                     if (var10 instanceof CertPathValidatorException) {
                        CertPathValidatorException.Reason var12 = ((CertPathValidatorException)var10).getReason();
                        if (var12 == BasicReason.EXPIRED) {
                           return CertificateVerifier.X509_V_ERR_CERT_HAS_EXPIRED;
                        }

                        if (var12 == BasicReason.NOT_YET_VALID) {
                           return CertificateVerifier.X509_V_ERR_CERT_NOT_YET_VALID;
                        }

                        if (var12 == BasicReason.REVOKED) {
                           return CertificateVerifier.X509_V_ERR_CERT_REVOKED;
                        }
                     }
                  }
               }

               return CertificateVerifier.X509_V_ERR_UNSPECIFIED;
            }
         }
      }

      abstract void verify(ReferenceCountedOpenSslEngine var1, X509Certificate[] var2, String var3) throws Exception;
   }

   private static final class DefaultOpenSslEngineMap implements OpenSslEngineMap {
      private final Map<Long, ReferenceCountedOpenSslEngine> engines;

      private DefaultOpenSslEngineMap() {
         this.engines = PlatformDependent.newConcurrentHashMap();
      }

      // $FF: synthetic method
      DefaultOpenSslEngineMap(Object var1) {
         this();
      }

      public void add(ReferenceCountedOpenSslEngine var1) {
         this.engines.put(var1.sslPointer(), var1);
      }

      public ReferenceCountedOpenSslEngine get(long var1) {
         return (ReferenceCountedOpenSslEngine)this.engines.get(var1);
      }

      public ReferenceCountedOpenSslEngine remove(long var1) {
         return (ReferenceCountedOpenSslEngine)this.engines.remove(var1);
      }
   }
}
