package io.netty.handler.ssl;

import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Set;

final class OpenSslX509Certificate extends X509Certificate {
   private final byte[] bytes;
   private X509Certificate wrapped;

   public OpenSslX509Certificate(byte[] var1) {
      this.bytes = var1;
   }

   private X509Certificate unwrap() {
      X509Certificate var2 = this.wrapped;
      X509Certificate var1 = var2;
      if (var2 == null) {
         try {
            CertificateFactory var5 = SslContext.X509_CERT_FACTORY;
            ByteArrayInputStream var4 = new ByteArrayInputStream(this.bytes);
            var1 = (X509Certificate)var5.generateCertificate(var4);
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

   public int getBasicConstraints() {
      return this.unwrap().getBasicConstraints();
   }

   public Set<String> getCriticalExtensionOIDs() {
      return this.unwrap().getCriticalExtensionOIDs();
   }

   public byte[] getEncoded() {
      return (byte[])this.bytes.clone();
   }

   public byte[] getExtensionValue(String var1) {
      return this.unwrap().getExtensionValue(var1);
   }

   public Principal getIssuerDN() {
      return this.unwrap().getIssuerDN();
   }

   public boolean[] getIssuerUniqueID() {
      return this.unwrap().getIssuerUniqueID();
   }

   public boolean[] getKeyUsage() {
      return this.unwrap().getKeyUsage();
   }

   public Set<String> getNonCriticalExtensionOIDs() {
      return this.unwrap().getNonCriticalExtensionOIDs();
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

   public byte[] getSignature() {
      return this.unwrap().getSignature();
   }

   public Principal getSubjectDN() {
      return this.unwrap().getSubjectDN();
   }

   public boolean[] getSubjectUniqueID() {
      return this.unwrap().getSubjectUniqueID();
   }

   public byte[] getTBSCertificate() throws CertificateEncodingException {
      return this.unwrap().getTBSCertificate();
   }

   public int getVersion() {
      return this.unwrap().getVersion();
   }

   public boolean hasUnsupportedCriticalExtension() {
      return this.unwrap().hasUnsupportedCriticalExtension();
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
