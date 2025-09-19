package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class PemReader {
   private static final Pattern CERT_PATTERN = Pattern.compile("-+BEGIN\\s+.*CERTIFICATE[^-]*-+(?:\\s|\\r|\\n)+([a-z0-9+/=\\r\\n]+)-+END\\s+.*CERTIFICATE[^-]*-+", 2);
   private static final Pattern KEY_PATTERN = Pattern.compile("-+BEGIN\\s+.*PRIVATE\\s+KEY[^-]*-+(?:\\s|\\r|\\n)+([a-z0-9+/=\\r\\n]+)-+END\\s+.*PRIVATE\\s+KEY[^-]*-+", 2);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(PemReader.class);

   private PemReader() {
   }

   static ByteBuf[] readCertificates(File var0) throws CertificateException {
      label51: {
         FileInputStream var1;
         boolean var10001;
         try {
            var1 = new FileInputStream(var0);
         } catch (FileNotFoundException var9) {
            var10001 = false;
            break label51;
         }

         try {
            ByteBuf[] var2 = readCertificates((InputStream)var1);
            return var2;
         } finally {
            label45:
            try {
               safeClose((InputStream)var1);
            } catch (FileNotFoundException var7) {
               var10001 = false;
               break label45;
            }
         }
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("could not find certificate file: ");
      var10.append(var0);
      throw new CertificateException(var10.toString());
   }

   static ByteBuf[] readCertificates(InputStream var0) throws CertificateException {
      String var2;
      try {
         var2 = readContent(var0);
      } catch (IOException var5) {
         throw new CertificateException("failed to read certificate input stream", var5);
      }

      ArrayList var6 = new ArrayList();
      Matcher var3 = CERT_PATTERN.matcher(var2);

      for(int var1 = 0; var3.find(var1); var1 = var3.end()) {
         ByteBuf var7 = Unpooled.copiedBuffer((CharSequence)var3.group(1), CharsetUtil.US_ASCII);
         ByteBuf var4 = Base64.decode(var7);
         var7.release();
         var6.add(var4);
      }

      if (!var6.isEmpty()) {
         return (ByteBuf[])var6.toArray(new ByteBuf[var6.size()]);
      } else {
         throw new CertificateException("found no certificates in input stream");
      }
   }

   private static String readContent(InputStream var0) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      String var25;
      label171: {
         Throwable var10000;
         label170: {
            boolean var10001;
            byte[] var3;
            try {
               var3 = new byte[8192];
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label170;
            }

            while(true) {
               int var1;
               try {
                  var1 = var0.read(var3);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }

               if (var1 < 0) {
                  try {
                     var25 = var2.toString(CharsetUtil.US_ASCII.name());
                     break label171;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var2.write(var3, 0, var1);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var24 = var10000;
         safeClose((OutputStream)var2);
         throw var24;
      }

      safeClose((OutputStream)var2);
      return var25;
   }

   static ByteBuf readPrivateKey(File var0) throws KeyException {
      label51: {
         FileInputStream var1;
         boolean var10001;
         try {
            var1 = new FileInputStream(var0);
         } catch (FileNotFoundException var9) {
            var10001 = false;
            break label51;
         }

         try {
            ByteBuf var2 = readPrivateKey((InputStream)var1);
            return var2;
         } finally {
            label45:
            try {
               safeClose((InputStream)var1);
            } catch (FileNotFoundException var7) {
               var10001 = false;
               break label45;
            }
         }
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("could not find key file: ");
      var10.append(var0);
      throw new KeyException(var10.toString());
   }

   static ByteBuf readPrivateKey(InputStream var0) throws KeyException {
      String var3;
      try {
         var3 = readContent(var0);
      } catch (IOException var2) {
         throw new KeyException("failed to read key input stream", var2);
      }

      Matcher var4 = KEY_PATTERN.matcher(var3);
      if (var4.find()) {
         ByteBuf var5 = Unpooled.copiedBuffer((CharSequence)var4.group(1), CharsetUtil.US_ASCII);
         ByteBuf var1 = Base64.decode(var5);
         var5.release();
         return var1;
      } else {
         throw new KeyException("could not find a PKCS #8 private key in input stream (see http://netty.io/wiki/sslcontextbuilder-and-private-key.html for more information)");
      }
   }

   private static void safeClose(InputStream var0) {
      try {
         var0.close();
      } catch (IOException var1) {
         logger.warn("Failed to close a stream.", (Throwable)var1);
      }

   }

   private static void safeClose(OutputStream var0) {
      try {
         var0.close();
      } catch (IOException var1) {
         logger.warn("Failed to close a stream.", (Throwable)var1);
      }

   }
}
