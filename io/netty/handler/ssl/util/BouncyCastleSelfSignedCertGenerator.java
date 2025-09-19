package io.netty.handler.ssl.util;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

final class BouncyCastleSelfSignedCertGenerator {
   private static final Provider PROVIDER = new BouncyCastleProvider();

   private BouncyCastleSelfSignedCertGenerator() {
   }

   static String[] generate(String var0, KeyPair var1, SecureRandom var2, Date var3, Date var4) throws Exception {
      PrivateKey var5 = var1.getPrivate();
      StringBuilder var6 = new StringBuilder();
      var6.append("CN=");
      var6.append(var0);
      X500Name var7 = new X500Name(var6.toString());
      X509CertificateHolder var8 = (new JcaX509v3CertificateBuilder(var7, new BigInteger(64, var2), var3, var4, var7, var1.getPublic())).build((new JcaContentSignerBuilder("SHA256WithRSAEncryption")).build(var5));
      X509Certificate var9 = (new JcaX509CertificateConverter()).setProvider(PROVIDER).getCertificate(var8);
      var9.verify(var1.getPublic());
      return SelfSignedCertificate.newSelfSignedCertificate(var0, var5, var9);
   }
}
