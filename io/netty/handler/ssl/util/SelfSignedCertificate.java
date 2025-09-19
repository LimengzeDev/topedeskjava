package io.netty.handler.ssl.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Date;

public final class SelfSignedCertificate {
   private static final Date DEFAULT_NOT_AFTER = new Date(SystemPropertyUtil.getLong("io.netty.selfSignedCertificate.defaultNotAfter", 253402300799000L));
   private static final Date DEFAULT_NOT_BEFORE = new Date(SystemPropertyUtil.getLong("io.netty.selfSignedCertificate.defaultNotBefore", System.currentTimeMillis() - 31536000000L));
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(SelfSignedCertificate.class);
   private final X509Certificate cert;
   private final File certificate;
   private final PrivateKey key;
   private final File privateKey;

   public SelfSignedCertificate() throws CertificateException {
      this(DEFAULT_NOT_BEFORE, DEFAULT_NOT_AFTER);
   }

   public SelfSignedCertificate(String var1) throws CertificateException {
      this(var1, DEFAULT_NOT_BEFORE, DEFAULT_NOT_AFTER);
   }

   public SelfSignedCertificate(String var1, SecureRandom var2, int var3) throws CertificateException {
      this(var1, var2, var3, DEFAULT_NOT_BEFORE, DEFAULT_NOT_AFTER);
   }

   public SelfSignedCertificate(String var1, SecureRandom var2, int var3, Date var4, Date var5) throws CertificateException {
      KeyPair var7;
      try {
         KeyPairGenerator var6 = KeyPairGenerator.getInstance("RSA");
         var6.initialize(var3, var2);
         var7 = var6.generateKeyPair();
      } catch (NoSuchAlgorithmException var95) {
         throw new Error(var95);
      }

      String[] var104;
      label676: {
         String[] var114;
         try {
            var114 = OpenJdkSelfSignedCertGenerator.generate(var1, var7, var2, var4, var5);
         } catch (Throwable var103) {
            logger.debug("Failed to generate a self-signed X.509 certificate using sun.security.x509:", var103);

            try {
               var104 = BouncyCastleSelfSignedCertGenerator.generate(var1, var7, var2, var4, var5);
               break label676;
            } catch (Throwable var94) {
               logger.debug("Failed to generate a self-signed X.509 certificate using Bouncy Castle:", var94);
               throw new CertificateException("No provider succeeded to generate a self-signed certificate. See debug log for the root cause.", var94);
            }
         }

         var104 = var114;
      }

      File var109 = new File(var104[0]);
      this.certificate = var109;
      this.privateKey = new File(var104[1]);
      this.key = var7.getPrivate();

      FileInputStream var105;
      InternalLogger var107;
      label680: {
         Throwable var10000;
         FileInputStream var106;
         label681: {
            boolean var10001;
            Exception var110;
            label682: {
               label668: {
                  try {
                     var105 = new FileInputStream(var109);
                     break label668;
                  } catch (Exception var101) {
                     var110 = var101;
                  } finally {
                     ;
                  }

                  var105 = null;
                  break label682;
               }

               var106 = var105;

               try {
                  try {
                     this.cert = (X509Certificate)CertificateFactory.getInstance("X509").generateCertificate(var105);
                     break label680;
                  } catch (Exception var99) {
                     var110 = var99;
                  }
               } catch (Throwable var100) {
                  var10000 = var100;
                  var10001 = false;
                  break label681;
               }
            }

            var106 = var105;

            CertificateEncodingException var111;
            try {
               var111 = new CertificateEncodingException;
            } catch (Throwable var98) {
               var10000 = var98;
               var10001 = false;
               break label681;
            }

            var106 = var105;

            try {
               var111.<init>(var110);
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label681;
            }

            var106 = var105;

            label648:
            try {
               throw var111;
            } catch (Throwable var96) {
               var10000 = var96;
               var10001 = false;
               break label648;
            }
         }

         Throwable var112 = var10000;
         var105 = var106;
         if (var106 != null) {
            try {
               var105.close();
            } catch (IOException var92) {
               var107 = logger;
               StringBuilder var113 = new StringBuilder();
               var113.append("Failed to close a file: ");
               var113.append(this.certificate);
               var107.warn(var113.toString(), (Throwable)var92);
            }
         }

         throw var112;
      }

      try {
         var105.close();
      } catch (IOException var93) {
         var107 = logger;
         StringBuilder var108 = new StringBuilder();
         var108.append("Failed to close a file: ");
         var108.append(this.certificate);
         var107.warn(var108.toString(), (Throwable)var93);
      }

   }

   public SelfSignedCertificate(String var1, Date var2, Date var3) throws CertificateException {
      this(var1, ThreadLocalInsecureRandom.current(), 1024, var2, var3);
   }

   public SelfSignedCertificate(Date var1, Date var2) throws CertificateException {
      this("example.com", var1, var2);
   }

   static String[] newSelfSignedCertificate(String var0, PrivateKey var1, X509Certificate var2) throws IOException, CertificateEncodingException {
      ByteBuf var110 = Unpooled.wrappedBuffer(var1.getEncoded());

      StringBuilder var3;
      ByteBuf var4;
      Throwable var108;
      Throwable var10000;
      boolean var10001;
      String var115;
      label713: {
         label712: {
            try {
               var4 = Base64.encode(var110, true);
            } catch (Throwable var107) {
               var10000 = var107;
               var10001 = false;
               break label712;
            }

            try {
               var3 = new StringBuilder();
               var3.append("-----BEGIN PRIVATE KEY-----\n");
               var3.append(var4.toString(CharsetUtil.US_ASCII));
               var3.append("\n-----END PRIVATE KEY-----\n");
               var115 = var3.toString();
               break label713;
            } finally {
               label706:
               try {
                  var4.release();
               } catch (Throwable var105) {
                  var10000 = var105;
                  var10001 = false;
                  break label706;
               }
            }
         }

         var108 = var10000;
         var110.release();
         throw var108;
      }

      var110.release();
      StringBuilder var111 = new StringBuilder();
      var111.append("keyutil_");
      var111.append(var0);
      var111.append('_');
      File var112 = File.createTempFile(var111.toString(), ".key");
      var112.deleteOnExit();
      FileOutputStream var117 = new FileOutputStream(var112);
      boolean var64 = false;

      try {
         var64 = true;
         var117.write(var115.getBytes(CharsetUtil.US_ASCII));
         var117.close();
         var64 = false;
      } finally {
         if (var64) {
            safeClose(var112, var117);
            safeDelete(var112);
         }
      }

      ByteBuf var116 = Unpooled.wrappedBuffer(var2.getEncoded());

      String var114;
      label701: {
         label700: {
            try {
               var4 = Base64.encode(var116, true);
            } catch (Throwable var104) {
               var10000 = var104;
               var10001 = false;
               break label700;
            }

            try {
               StringBuilder var113 = new StringBuilder();
               var113.append("-----BEGIN CERTIFICATE-----\n");
               var113.append(var4.toString(CharsetUtil.US_ASCII));
               var113.append("\n-----END CERTIFICATE-----\n");
               var114 = var113.toString();
               break label701;
            } finally {
               label694:
               try {
                  var4.release();
               } catch (Throwable var102) {
                  var10000 = var102;
                  var10001 = false;
                  break label694;
               }
            }
         }

         var108 = var10000;
         var116.release();
         throw var108;
      }

      var116.release();
      var3 = new StringBuilder();
      var3.append("keyutil_");
      var3.append(var0);
      var3.append('_');
      File var109 = File.createTempFile(var3.toString(), ".crt");
      var109.deleteOnExit();
      FileOutputStream var118 = new FileOutputStream(var109);
      boolean var15 = false;

      try {
         var15 = true;
         var118.write(var114.getBytes(CharsetUtil.US_ASCII));
         var118.close();
         var15 = false;
      } finally {
         if (var15) {
            safeClose(var109, var118);
            safeDelete(var109);
            safeDelete(var112);
         }
      }

      return new String[]{var109.getPath(), var112.getPath()};
   }

   private static void safeClose(File var0, OutputStream var1) {
      try {
         var1.close();
      } catch (IOException var4) {
         InternalLogger var2 = logger;
         StringBuilder var5 = new StringBuilder();
         var5.append("Failed to close a file: ");
         var5.append(var0);
         var2.warn(var5.toString(), (Throwable)var4);
      }

   }

   private static void safeDelete(File var0) {
      if (!var0.delete()) {
         InternalLogger var2 = logger;
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to delete a file: ");
         var1.append(var0);
         var2.warn(var1.toString());
      }

   }

   public X509Certificate cert() {
      return this.cert;
   }

   public File certificate() {
      return this.certificate;
   }

   public void delete() {
      safeDelete(this.certificate);
      safeDelete(this.privateKey);
   }

   public PrivateKey key() {
      return this.key;
   }

   public File privateKey() {
      return this.privateKey;
   }
}
