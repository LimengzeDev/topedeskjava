package io.netty.handler.ssl.util;

import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.StringUtil;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public final class FingerprintTrustManagerFactory extends SimpleTrustManagerFactory {
   private static final Pattern FINGERPRINT_PATTERN = Pattern.compile("^[0-9a-fA-F:]+$");
   private static final Pattern FINGERPRINT_STRIP_PATTERN = Pattern.compile(":");
   private static final int SHA1_BYTE_LEN = 20;
   private static final int SHA1_HEX_LEN = 40;
   private static final FastThreadLocal<MessageDigest> tlmd = new FastThreadLocal<MessageDigest>() {
      protected MessageDigest initialValue() {
         try {
            MessageDigest var1 = MessageDigest.getInstance("SHA1");
            return var1;
         } catch (NoSuchAlgorithmException var2) {
            throw new Error(var2);
         }
      }
   };
   private final byte[][] fingerprints;
   private final TrustManager tm;

   public FingerprintTrustManagerFactory(Iterable<String> var1) {
      this(toFingerprintArray(var1));
   }

   public FingerprintTrustManagerFactory(String... var1) {
      this(toFingerprintArray(Arrays.asList(var1)));
   }

   public FingerprintTrustManagerFactory(byte[]... var1) {
      this.tm = new X509TrustManager(this) {
         final FingerprintTrustManagerFactory this$0;

         {
            this.this$0 = var1;
         }

         private void checkTrusted(String var1, X509Certificate[] var2) throws CertificateException {
            boolean var5 = false;
            X509Certificate var9 = var2[0];
            byte[] var8 = this.fingerprint(var9);
            byte[][] var7 = this.this$0.fingerprints;
            int var6 = var7.length;
            int var3 = 0;

            boolean var4;
            while(true) {
               var4 = var5;
               if (var3 >= var6) {
                  break;
               }

               if (Arrays.equals(var8, var7[var3])) {
                  var4 = true;
                  break;
               }

               ++var3;
            }

            if (!var4) {
               StringBuilder var10 = new StringBuilder();
               var10.append(var1);
               var10.append(" certificate with unknown fingerprint: ");
               var10.append(var9.getSubjectDN());
               throw new CertificateException(var10.toString());
            }
         }

         private byte[] fingerprint(X509Certificate var1) throws CertificateEncodingException {
            MessageDigest var2 = (MessageDigest)FingerprintTrustManagerFactory.tlmd.get();
            var2.reset();
            return var2.digest(var1.getEncoded());
         }

         public void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            this.checkTrusted("client", var1);
         }

         public void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException {
            this.checkTrusted("server", var1);
         }

         public X509Certificate[] getAcceptedIssuers() {
            return EmptyArrays.EMPTY_X509_CERTIFICATES;
         }
      };
      Objects.requireNonNull(var1, "fingerprints");
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         byte[] var4 = var1[var2];
         if (var4 == null) {
            break;
         }

         if (var4.length != 20) {
            StringBuilder var6 = new StringBuilder();
            var6.append("malformed fingerprint: ");
            var6.append(ByteBufUtil.hexDump(Unpooled.wrappedBuffer(var4)));
            var6.append(" (expected: SHA1)");
            throw new IllegalArgumentException(var6.toString());
         }

         var5.add(var4.clone());
      }

      this.fingerprints = (byte[][])var5.toArray(new byte[var5.size()][]);
   }

   private static byte[][] toFingerprintArray(Iterable<String> var0) {
      Objects.requireNonNull(var0, "fingerprints");
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         String var3 = (String)var2.next();
         if (var3 == null) {
            break;
         }

         StringBuilder var4;
         if (!FINGERPRINT_PATTERN.matcher(var3).matches()) {
            var4 = new StringBuilder();
            var4.append("malformed fingerprint: ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }

         var3 = FINGERPRINT_STRIP_PATTERN.matcher(var3).replaceAll("");
         if (var3.length() != 40) {
            var4 = new StringBuilder();
            var4.append("malformed fingerprint: ");
            var4.append(var3);
            var4.append(" (expected: SHA1)");
            throw new IllegalArgumentException(var4.toString());
         }

         var1.add(StringUtil.decodeHexDump(var3));
      }

      return (byte[][])var1.toArray(new byte[var1.size()][]);
   }

   protected TrustManager[] engineGetTrustManagers() {
      return new TrustManager[]{this.tm};
   }

   protected void engineInit(KeyStore var1) throws Exception {
   }

   protected void engineInit(ManagerFactoryParameters var1) throws Exception {
   }
}
