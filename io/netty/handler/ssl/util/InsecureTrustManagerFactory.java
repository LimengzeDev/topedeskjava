package io.netty.handler.ssl.util;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

public final class InsecureTrustManagerFactory extends SimpleTrustManagerFactory {
   public static final TrustManagerFactory INSTANCE = new InsecureTrustManagerFactory();
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(InsecureTrustManagerFactory.class);
   private static final TrustManager tm = new X509TrustManager() {
      public void checkClientTrusted(X509Certificate[] var1, String var2) {
         InternalLogger var3 = InsecureTrustManagerFactory.logger;
         StringBuilder var4 = new StringBuilder();
         var4.append("Accepting a client certificate: ");
         var4.append(var1[0].getSubjectDN());
         var3.debug(var4.toString());
      }

      public void checkServerTrusted(X509Certificate[] var1, String var2) {
         InternalLogger var4 = InsecureTrustManagerFactory.logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Accepting a server certificate: ");
         var3.append(var1[0].getSubjectDN());
         var4.debug(var3.toString());
      }

      public X509Certificate[] getAcceptedIssuers() {
         return EmptyArrays.EMPTY_X509_CERTIFICATES;
      }
   };

   private InsecureTrustManagerFactory() {
   }

   protected TrustManager[] engineGetTrustManagers() {
      return new TrustManager[]{tm};
   }

   protected void engineInit(KeyStore var1) throws Exception {
   }

   protected void engineInit(ManagerFactoryParameters var1) throws Exception {
   }
}
