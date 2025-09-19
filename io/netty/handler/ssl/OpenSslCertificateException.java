package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateVerifier;
import java.security.cert.CertificateException;

public final class OpenSslCertificateException extends CertificateException {
   private static final long serialVersionUID = 5542675253797129798L;
   private final int errorCode;

   public OpenSslCertificateException(int var1) {
      String var2 = (String)null;
      this((String)null, var1);
   }

   public OpenSslCertificateException(String var1, int var2) {
      super(var1);
      this.errorCode = checkErrorCode(var2);
   }

   public OpenSslCertificateException(String var1, Throwable var2, int var3) {
      super(var1, var2);
      this.errorCode = checkErrorCode(var3);
   }

   public OpenSslCertificateException(Throwable var1, int var2) {
      this((String)null, var1, var2);
   }

   private static int checkErrorCode(int var0) {
      if (CertificateVerifier.isValid(var0)) {
         return var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("errorCode '");
         var1.append(var0);
         var1.append("' invalid, see https://www.openssl.org/docs/man1.0.2/apps/verify.html.");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public int errorCode() {
      return this.errorCode;
   }
}
