package io.netty.handler.ssl;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.SignatureException;
import java.util.Date;
import javax.security.cert.CertificateException;
import javax.security.cert.CertificateExpiredException;
import javax.security.cert.CertificateNotYetValidException;
import javax.security.cert.X509Certificate;

final class OpenSslJavaxX509Certificate extends X509Certificate {
   private final byte[] bytes;
   private X509Certificate wrapped;

   public OpenSslJavaxX509Certificate(byte[] var1) {
      this.bytes = var1;
   }

   private X509Certificate unwrap() {
      X509Certificate var2 = this.wrapped;
      X509Certificate var1 = var2;
      if (var2 == null) {
         try {
            var1 = X509Certificate.getInstance(this.bytes);
            this.wrapped = var1;
         } catch (CertificateException var3) {
            throw new IllegalStateException(var3);
         }
      }

      return var1;
   }

   public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
      this.unwrap().checkValidity();
   }

   public void checkValidity(Date var1) throws CertificateExpiredException, CertificateNotYetValidException {
      this.unwrap().checkValidity(var1);
   }

   public byte[] getEncoded() {
      return (byte[])this.bytes.clone();
   }

   public Principal getIssuerDN() {
      return this.unwrap().getIssuerDN();
   }

   public Date getNotAfter() {
      return this.unwrap().getNotAfter();
   }

   public Date getNotBefore() {
      return this.unwrap().getNotBefore();
   }

   public PublicKey getPublicKey() {
      return this.unwrap().getPublicKey();
   }

   public BigInteger getSerialNumber() {
      return this.unwrap().getSerialNumber();
   }

   public String getSigAlgName() {
      return this.unwrap().getSigAlgName();
   }

   public String getSigAlgOID() {
      return this.unwrap().getSigAlgOID();
   }

   public byte[] getSigAlgParams() {
      return this.unwrap().getSigAlgParams();
   }

   public Principal getSubjectDN() {
      return this.unwrap().getSubjectDN();
   }

   public int getVersion() {
      return this.unwrap().getVersion();
   }

   public String toString() {
      return this.unwrap().toString();
   }

   public void verify(PublicKey var1) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.unwrap().verify(var1);
   }

   public void verify(PublicKey var1, String var2) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.unwrap().verify(var1, var2);
   }
}
