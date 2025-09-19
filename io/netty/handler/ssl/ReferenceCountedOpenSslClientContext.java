package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateRequestedCallback;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

public final class ReferenceCountedOpenSslClientContext extends ReferenceCountedOpenSslContext {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ReferenceCountedOpenSslClientContext.class);
   private final OpenSslSessionContext sessionContext;

   ReferenceCountedOpenSslClientContext(X509Certificate[] var1, TrustManagerFactory var2, X509Certificate[] var3, PrivateKey var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, String[] var10, long var11, long var13, boolean var15) throws SSLException {
      super(var7, var8, (ApplicationProtocolConfig)var9, var11, var13, 0, var3, ClientAuth.NONE, var10, false, var15, true);

      try {
         this.sessionContext = newSessionContext(this, this.ctx, this.engineMap, var1, var2, var3, var4, var5, var6);
      } finally {
         this.release();
      }
   }

   static OpenSslSessionContext newSessionContext(ReferenceCountedOpenSslContext var0, long var1, OpenSslEngineMap var3, X509Certificate[] var4, TrustManagerFactory var5, X509Certificate[] var6, PrivateKey var7, String var8, KeyManagerFactory var9) throws SSLException {
      if (var7 == null && var6 != null || var7 != null && var6 == null) {
         throw new IllegalArgumentException("Either both keyCertChain and key needs to be null or none of them");
      } else {
         Exception var10000;
         Exception var23;
         label141: {
            boolean var10001;
            label129: {
               label127: {
                  try {
                     if (OpenSsl.useKeyManagerFactory()) {
                        break label127;
                     }
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label141;
                  }

                  if (var9 != null) {
                     try {
                        IllegalArgumentException var22 = new IllegalArgumentException("KeyManagerFactory not supported");
                        throw var22;
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label141;
                     }
                  }

                  if (var6 != null) {
                     try {
                        setKeyMaterial(var1, var6, var7, var8);
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label141;
                     }
                  }
                  break label129;
               }

               KeyManagerFactory var10 = var9;
               if (var9 == null) {
                  var10 = var9;
                  if (var6 != null) {
                     try {
                        var10 = buildKeyManagerFactory(var6, var7, var8, var9);
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label141;
                     }
                  }
               }

               if (var10 != null) {
                  Object var29;
                  label101: {
                     X509KeyManager var30;
                     try {
                        var30 = chooseX509KeyManager(var10.getKeyManagers());
                        if (useExtendedKeyManager(var30)) {
                           var29 = new OpenSslExtendedKeyMaterialManager((X509ExtendedKeyManager)var30, var8);
                           break label101;
                        }
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label141;
                     }

                     try {
                        var29 = new OpenSslKeyMaterialManager(var30, var8);
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label141;
                     }
                  }

                  try {
                     OpenSslCertificateRequestedCallback var31 = new OpenSslCertificateRequestedCallback(var3, (OpenSslKeyMaterialManager)var29);
                     SSLContext.setCertRequestedCallback(var1, var31);
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label141;
                  }
               }
            }

            label128: {
               SSLContext.setVerify(var1, 0, 10);
               TrustManagerFactory var24;
               if (var4 != null) {
                  try {
                     var24 = buildTrustManagerFactory(var4, var5);
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label128;
                  }
               } else {
                  var24 = var5;
                  if (var5 == null) {
                     try {
                        var24 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        KeyStore var25 = (KeyStore)null;
                        var24.init((KeyStore)null);
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label128;
                     }
                  }
               }

               X509TrustManager var26;
               try {
                  var26 = chooseTrustManager(var24.getTrustManagers());
                  if (useExtendedTrustManager(var26)) {
                     ExtendedTrustManagerVerifyCallback var28 = new ExtendedTrustManagerVerifyCallback(var3, (X509ExtendedTrustManager)var26);
                     SSLContext.setCertVerifyCallback(var1, var28);
                     return new OpenSslClientSessionContext(var0);
                  }
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label128;
               }

               try {
                  TrustManagerVerifyCallback var27 = new TrustManagerVerifyCallback(var3, var26);
                  SSLContext.setCertVerifyCallback(var1, var27);
                  return new OpenSslClientSessionContext(var0);
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }

            var23 = var10000;
            throw new SSLException("unable to setup trustmanager", var23);
         }

         var23 = var10000;
         throw new SSLException("failed to set certificate and key", var23);
      }
   }

   OpenSslKeyMaterialManager keyMaterialManager() {
      return null;
   }

   public OpenSslSessionContext sessionContext() {
      return this.sessionContext;
   }

   private static final class ExtendedTrustManagerVerifyCallback extends ReferenceCountedOpenSslContext.AbstractCertificateVerifier {
      private final X509ExtendedTrustManager manager;

      ExtendedTrustManagerVerifyCallback(OpenSslEngineMap var1, X509ExtendedTrustManager var2) {
         super(var1);
         this.manager = var2;
      }

      void verify(ReferenceCountedOpenSslEngine var1, X509Certificate[] var2, String var3) throws Exception {
         this.manager.checkServerTrusted(var2, var3, var1);
      }
   }

   private static final class OpenSslCertificateRequestedCallback implements CertificateRequestedCallback {
      private final OpenSslEngineMap engineMap;
      private final OpenSslKeyMaterialManager keyManagerHolder;

      OpenSslCertificateRequestedCallback(OpenSslEngineMap var1, OpenSslKeyMaterialManager var2) {
         this.engineMap = var1;
         this.keyManagerHolder = var2;
      }

      private static String clientKeyType(byte var0) {
         if (var0 != 1) {
            if (var0 != 3) {
               switch (var0) {
                  case 64:
                     return "EC";
                  case 65:
                     return "EC_RSA";
                  case 66:
                     return "EC_EC";
                  default:
                     return null;
               }
            } else {
               return "DH_RSA";
            }
         } else {
            return "RSA";
         }
      }

      private static Set<String> supportedClientKeyTypes(byte[] var0) {
         HashSet var4 = new HashSet(var0.length);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            String var3 = clientKeyType(var0[var1]);
            if (var3 != null) {
               var4.add(var3);
            }
         }

         return var4;
      }

      public CertificateRequestedCallback.KeyMaterial requested(long var1, byte[] var3, byte[][] var4) {
         ReferenceCountedOpenSslEngine var7 = this.engineMap.get(var1);

         Throwable var10000;
         label224: {
            String[] var8;
            boolean var10001;
            try {
               Set var29 = supportedClientKeyTypes(var3);
               var8 = (String[])var29.toArray(new String[var29.size()]);
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               break label224;
            }

            X500Principal[] var30;
            if (var4 == null) {
               var30 = null;
            } else {
               X500Principal[] var6;
               try {
                  var6 = new X500Principal[var4.length];
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label224;
               }

               int var5 = 0;

               while(true) {
                  var30 = var6;

                  try {
                     if (var5 >= var4.length) {
                        break;
                     }

                     var6[var5] = new X500Principal(var4[var5]);
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label224;
                  }

                  ++var5;
               }
            }

            label204:
            try {
               CertificateRequestedCallback.KeyMaterial var33 = this.keyManagerHolder.keyMaterial(var7, var8, var30);
               return var33;
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label204;
            }
         }

         Throwable var31 = var10000;
         ReferenceCountedOpenSslClientContext.logger.debug("request of key failed", var31);
         SSLHandshakeException var32 = new SSLHandshakeException("General OpenSslEngine problem");
         var32.initCause(var31);
         var7.handshakeException = var32;
         return null;
      }
   }

   static final class OpenSslClientSessionContext extends OpenSslSessionContext {
      OpenSslClientSessionContext(ReferenceCountedOpenSslContext var1) {
         super(var1);
      }

      public int getSessionCacheSize() {
         return 0;
      }

      public int getSessionTimeout() {
         return 0;
      }

      public boolean isSessionCacheEnabled() {
         return false;
      }

      public void setSessionCacheEnabled(boolean var1) {
      }

      public void setSessionCacheSize(int var1) {
         if (var1 < 0) {
            throw new IllegalArgumentException();
         }
      }

      public void setSessionTimeout(int var1) {
         if (var1 < 0) {
            throw new IllegalArgumentException();
         }
      }
   }

   private static final class TrustManagerVerifyCallback extends ReferenceCountedOpenSslContext.AbstractCertificateVerifier {
      private final X509TrustManager manager;

      TrustManagerVerifyCallback(OpenSslEngineMap var1, X509TrustManager var2) {
         super(var1);
         this.manager = var2;
      }

      void verify(ReferenceCountedOpenSslEngine var1, X509Certificate[] var2, String var3) throws Exception {
         this.manager.checkServerTrusted(var2, var3);
      }
   }
}
