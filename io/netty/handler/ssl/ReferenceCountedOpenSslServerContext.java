package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLContext;
import io.netty.internal.tcnative.SniHostNameMatcher;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

public final class ReferenceCountedOpenSslServerContext extends ReferenceCountedOpenSslContext {
   private static final byte[] ID = new byte[]{110, 101, 116, 116, 121};
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ReferenceCountedOpenSslServerContext.class);
   private final OpenSslKeyMaterialManager keyMaterialManager;
   private final OpenSslServerSessionContext sessionContext;

   ReferenceCountedOpenSslServerContext(X509Certificate[] var1, TrustManagerFactory var2, X509Certificate[] var3, PrivateKey var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, ApplicationProtocolConfig var9, long var10, long var12, ClientAuth var14, String[] var15, boolean var16, boolean var17) throws SSLException {
      this(var1, var2, var3, var4, var5, var6, var7, var8, toNegotiator(var9), var10, var12, var14, var15, var16, var17);
   }

   private ReferenceCountedOpenSslServerContext(X509Certificate[] var1, TrustManagerFactory var2, X509Certificate[] var3, PrivateKey var4, String var5, KeyManagerFactory var6, Iterable<String> var7, CipherSuiteFilter var8, OpenSslApplicationProtocolNegotiator var9, long var10, long var12, ClientAuth var14, String[] var15, boolean var16, boolean var17) throws SSLException {
      super(var7, var8, (OpenSslApplicationProtocolNegotiator)var9, var10, var12, 1, var3, var14, var15, var16, var17, true);

      try {
         ServerContext var20 = newSessionContext(this, this.ctx, this.engineMap, var1, var2, var3, var4, var5, var6);
         this.sessionContext = var20.sessionContext;
         this.keyMaterialManager = var20.keyMaterialManager;
      } finally {
         this.release();
      }
   }

   static ServerContext newSessionContext(ReferenceCountedOpenSslContext var0, long var1, OpenSslEngineMap var3, X509Certificate[] var4, TrustManagerFactory var5, X509Certificate[] var6, PrivateKey var7, String var8, KeyManagerFactory var9) throws SSLException {
      ServerContext var17 = new ServerContext();

      Exception var10000;
      Exception var359;
      label2116: {
         boolean var10001;
         label2117: {
            label2118: {
               try {
                  SSLContext.setVerify(var1, 0, 10);
                  if (OpenSsl.useKeyManagerFactory()) {
                     break label2118;
                  }
               } catch (Exception var357) {
                  var10000 = var357;
                  var10001 = false;
                  break label2116;
               }

               if (var9 != null) {
                  try {
                     IllegalArgumentException var358 = new IllegalArgumentException("KeyManagerFactory not supported");
                     throw var358;
                  } catch (Exception var351) {
                     var10000 = var351;
                     var10001 = false;
                     break label2116;
                  }
               }

               try {
                  ObjectUtil.checkNotNull(var6, "keyCertChain");
                  setKeyMaterial(var1, var6, var7, var8);
                  break label2117;
               } catch (Exception var355) {
                  var10000 = var355;
                  var10001 = false;
                  break label2116;
               }
            }

            KeyManagerFactory var16 = var9;
            if (var9 == null) {
               try {
                  var16 = buildKeyManagerFactory(var6, var7, var8, var9);
               } catch (Exception var354) {
                  var10000 = var354;
                  var10001 = false;
                  break label2116;
               }
            }

            Object var369;
            label2122: {
               X509KeyManager var371;
               try {
                  var371 = chooseX509KeyManager(var16.getKeyManagers());
                  if (useExtendedKeyManager(var371)) {
                     var369 = new OpenSslExtendedKeyMaterialManager((X509ExtendedKeyManager)var371, var8);
                     break label2122;
                  }
               } catch (Exception var356) {
                  var10000 = var356;
                  var10001 = false;
                  break label2116;
               }

               try {
                  var369 = new OpenSslKeyMaterialManager(var371, var8);
               } catch (Exception var353) {
                  var10000 = var353;
                  var10001 = false;
                  break label2116;
               }
            }

            try {
               var17.keyMaterialManager = (OpenSslKeyMaterialManager)var369;
            } catch (Exception var352) {
               var10000 = var352;
               var10001 = false;
               break label2116;
            }
         }

         label2083: {
            SSLException var360;
            SSLException var372;
            label2082: {
               label2119: {
                  TrustManagerFactory var363;
                  if (var4 != null) {
                     try {
                        var363 = buildTrustManagerFactory(var4, var5);
                     } catch (SSLException var349) {
                        var372 = var349;
                        var10001 = false;
                        break label2082;
                     } catch (Exception var350) {
                        var10000 = var350;
                        var10001 = false;
                        break label2119;
                     }
                  } else {
                     var363 = var5;
                     if (var5 == null) {
                        try {
                           var363 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                           KeyStore var364 = (KeyStore)null;
                           var363.init((KeyStore)null);
                        } catch (SSLException var347) {
                           var372 = var347;
                           var10001 = false;
                           break label2082;
                        } catch (Exception var348) {
                           var10000 = var348;
                           var10001 = false;
                           break label2119;
                        }
                     }
                  }

                  X509TrustManager var365;
                  label2123: {
                     try {
                        var365 = chooseTrustManager(var363.getTrustManagers());
                        if (useExtendedTrustManager(var365)) {
                           ExtendedTrustManagerVerifyCallback var366 = new ExtendedTrustManagerVerifyCallback(var3, (X509ExtendedTrustManager)var365);
                           SSLContext.setCertVerifyCallback(var1, var366);
                           break label2123;
                        }
                     } catch (SSLException var345) {
                        var372 = var345;
                        var10001 = false;
                        break label2082;
                     } catch (Exception var346) {
                        var10000 = var346;
                        var10001 = false;
                        break label2119;
                     }

                     try {
                        TrustManagerVerifyCallback var367 = new TrustManagerVerifyCallback(var3, var365);
                        SSLContext.setCertVerifyCallback(var1, var367);
                     } catch (SSLException var343) {
                        var372 = var343;
                        var10001 = false;
                        break label2082;
                     } catch (Exception var344) {
                        var10000 = var344;
                        var10001 = false;
                        break label2119;
                     }
                  }

                  X509Certificate[] var370;
                  try {
                     var370 = var365.getAcceptedIssuers();
                  } catch (SSLException var341) {
                     var372 = var341;
                     var10001 = false;
                     break label2082;
                  } catch (Exception var342) {
                     var10000 = var342;
                     var10001 = false;
                     break label2119;
                  }

                  long var11;
                  Throwable var373;
                  label2060: {
                     if (var370 != null) {
                        int var10;
                        try {
                           var10 = var370.length;
                        } catch (SSLException var331) {
                           var372 = var331;
                           var10001 = false;
                           break label2082;
                        } catch (Exception var332) {
                           var10000 = var332;
                           var10001 = false;
                           break label2119;
                        }

                        if (var10 > 0) {
                           var11 = 0L;

                           long var13;
                           try {
                              var13 = toBIO(var370);
                           } catch (Throwable var340) {
                              var373 = var340;
                              var10001 = false;
                              break label2060;
                           }

                           var11 = var13;

                           boolean var15;
                           try {
                              var15 = SSLContext.setCACertificateBio(var1, var13);
                           } catch (Throwable var339) {
                              var373 = var339;
                              var10001 = false;
                              break label2060;
                           }

                           if (!var15) {
                              var11 = var13;

                              try {
                                 var360 = new SSLException;
                              } catch (Throwable var338) {
                                 var373 = var338;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              StringBuilder var362;
                              try {
                                 var362 = new StringBuilder;
                              } catch (Throwable var337) {
                                 var373 = var337;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              try {
                                 var362.<init>();
                              } catch (Throwable var336) {
                                 var373 = var336;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              try {
                                 var362.append("unable to setup accepted issuers for trustmanager ");
                              } catch (Throwable var335) {
                                 var373 = var335;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              try {
                                 var362.append(var365);
                              } catch (Throwable var334) {
                                 var373 = var334;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              try {
                                 var360.<init>(var362.toString());
                              } catch (Throwable var333) {
                                 var373 = var333;
                                 var10001 = false;
                                 break label2060;
                              }

                              var11 = var13;

                              try {
                                 throw var360;
                              } catch (Throwable var324) {
                                 var373 = var324;
                                 var10001 = false;
                                 break label2060;
                              }
                           }

                           try {
                              freeBio(var13);
                           } catch (SSLException var329) {
                              var372 = var329;
                              var10001 = false;
                              break label2082;
                           } catch (Exception var330) {
                              var10000 = var330;
                              var10001 = false;
                              break label2119;
                           }
                        }
                     }

                     try {
                        if (PlatformDependent.javaVersion() >= 8) {
                           OpenSslSniHostnameMatcher var368 = new OpenSslSniHostnameMatcher(var3);
                           SSLContext.setSniHostnameMatcher(var1, var368);
                        }
                        break label2083;
                     } catch (SSLException var327) {
                        var372 = var327;
                        var10001 = false;
                        break label2082;
                     } catch (Exception var328) {
                        var10000 = var328;
                        var10001 = false;
                        break label2119;
                     }
                  }

                  Throwable var361 = var373;

                  try {
                     freeBio(var11);
                     throw var361;
                  } catch (SSLException var325) {
                     var372 = var325;
                     var10001 = false;
                     break label2082;
                  } catch (Exception var326) {
                     var10000 = var326;
                     var10001 = false;
                  }
               }

               var359 = var10000;
               throw new SSLException("unable to setup trustmanager", var359);
            }

            var360 = var372;
            throw var360;
         }

         var17.sessionContext = new OpenSslServerSessionContext(var0);
         var17.sessionContext.setSessionIdContext(ID);
         return var17;
      }

      var359 = var10000;
      throw new SSLException("failed to set certificate and key", var359);
   }

   OpenSslKeyMaterialManager keyMaterialManager() {
      return this.keyMaterialManager;
   }

   public OpenSslServerSessionContext sessionContext() {
      return this.sessionContext;
   }

   private static final class ExtendedTrustManagerVerifyCallback extends ReferenceCountedOpenSslContext.AbstractCertificateVerifier {
      private final X509ExtendedTrustManager manager;

      ExtendedTrustManagerVerifyCallback(OpenSslEngineMap var1, X509ExtendedTrustManager var2) {
         super(var1);
         this.manager = var2;
      }

      void verify(ReferenceCountedOpenSslEngine var1, X509Certificate[] var2, String var3) throws Exception {
         this.manager.checkClientTrusted(var2, var3, var1);
      }
   }

   private static final class OpenSslSniHostnameMatcher implements SniHostNameMatcher {
      private final OpenSslEngineMap engineMap;

      OpenSslSniHostnameMatcher(OpenSslEngineMap var1) {
         this.engineMap = var1;
      }

      public boolean match(long var1, String var3) {
         ReferenceCountedOpenSslEngine var4 = this.engineMap.get(var1);
         if (var4 != null) {
            return var4.checkSniHostnameMatch(var3);
         } else {
            ReferenceCountedOpenSslServerContext.logger.warn("No ReferenceCountedOpenSslEngine found for SSL pointer: {}", (Object)var1);
            return false;
         }
      }
   }

   static final class ServerContext {
      OpenSslKeyMaterialManager keyMaterialManager;
      OpenSslServerSessionContext sessionContext;
   }

   private static final class TrustManagerVerifyCallback extends ReferenceCountedOpenSslContext.AbstractCertificateVerifier {
      private final X509TrustManager manager;

      TrustManagerVerifyCallback(OpenSslEngineMap var1, X509TrustManager var2) {
         super(var1);
         this.manager = var2;
      }

      void verify(ReferenceCountedOpenSslEngine var1, X509Certificate[] var2, String var3) throws Exception {
         this.manager.checkClientTrusted(var2, var3);
      }
   }
}
