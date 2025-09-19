package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import java.math.BigInteger;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;

public final class PemX509Certificate extends X509Certificate implements PemEncoded {
   private static final byte[] BEGIN_CERT;
   private static final byte[] END_CERT;
   private final ByteBuf content;

   static {
      BEGIN_CERT = "-----BEGIN CERTIFICATE-----\n".getBytes(CharsetUtil.US_ASCII);
      END_CERT = "\n-----END CERTIFICATE-----\n".getBytes(CharsetUtil.US_ASCII);
   }

   private PemX509Certificate(ByteBuf var1) {
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var1, "content");
   }

   private static ByteBuf append(ByteBufAllocator var0, boolean var1, PemEncoded var2, int var3, ByteBuf var4) {
      ByteBuf var5 = var2.content();
      ByteBuf var6 = var4;
      if (var4 == null) {
         var6 = newBuffer(var0, var1, var5.readableBytes() * var3);
      }

      var6.writeBytes(var5.slice());
      return var6;
   }

   private static ByteBuf append(ByteBufAllocator var0, boolean var1, X509Certificate var2, int var3, ByteBuf var4) throws CertificateEncodingException {
      ByteBuf var5 = Unpooled.wrappedBuffer(var2.getEncoded());

      ByteBuf var38;
      label259: {
         Throwable var37;
         Throwable var10000;
         label263: {
            ByteBuf var6;
            boolean var10001;
            try {
               var6 = SslUtils.toBase64(var0, var5);
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label263;
            }

            label264: {
               label253: {
                  var38 = var4;
                  if (var4 == null) {
                     try {
                        var38 = newBuffer(var0, var1, (BEGIN_CERT.length + var6.readableBytes() + END_CERT.length) * var3);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label253;
                     }
                  }

                  label249:
                  try {
                     var38.writeBytes(BEGIN_CERT);
                     var38.writeBytes(var6);
                     var38.writeBytes(END_CERT);
                     break label264;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label249;
                  }
               }

               var37 = var10000;

               try {
                  var6.release();
                  throw var37;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label263;
               }
            }

            label245:
            try {
               var6.release();
               break label259;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label245;
            }
         }

         var37 = var10000;
         var5.release();
         throw var37;
      }

      var5.release();
      return var38;
   }

   private static ByteBuf newBuffer(ByteBufAllocator var0, boolean var1, int var2) {
      ByteBuf var3;
      if (var1) {
         var3 = var0.directBuffer(var2);
      } else {
         var3 = var0.buffer(var2);
      }

      return var3;
   }

   static PemEncoded toPEM(ByteBufAllocator var0, boolean var1, X509Certificate... var2) throws CertificateEncodingException {
      if (var2 != null && var2.length != 0) {
         if (var2.length == 1) {
            X509Certificate var5 = var2[0];
            if (var5 instanceof PemEncoded) {
               return ((PemEncoded)var5).retain();
            }
         }

         ByteBuf var6 = null;
         ByteBuf var167 = null;

         Throwable var10000;
         label1598: {
            int var4;
            boolean var10001;
            try {
               var4 = var2.length;
            } catch (Throwable var163) {
               var10000 = var163;
               var10001 = false;
               break label1598;
            }

            int var3 = 0;

            while(true) {
               if (var3 >= var4) {
                  var6 = var167;

                  try {
                     PemValue var166 = new PemValue(var167, false);
                     return var166;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break;
                  }
               }

               X509Certificate var7 = var2[var3];
               if (var7 == null) {
                  var6 = var167;

                  IllegalArgumentException var168;
                  try {
                     var168 = new IllegalArgumentException;
                  } catch (Throwable var158) {
                     var10000 = var158;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  StringBuilder var164;
                  try {
                     var164 = new StringBuilder;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  try {
                     var164.<init>();
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  try {
                     var164.append("Null element in chain: ");
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  try {
                     var164.append(Arrays.toString(var2));
                  } catch (Throwable var154) {
                     var10000 = var154;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  try {
                     var168.<init>(var164.toString());
                  } catch (Throwable var153) {
                     var10000 = var153;
                     var10001 = false;
                     break;
                  }

                  var6 = var167;

                  try {
                     throw var168;
                  } catch (Throwable var152) {
                     var10000 = var152;
                     var10001 = false;
                     break;
                  }
               }

               var6 = var167;

               label1600: {
                  label1601: {
                     try {
                        if (!(var7 instanceof PemEncoded)) {
                           break label1601;
                        }
                     } catch (Throwable var162) {
                        var10000 = var162;
                        var10001 = false;
                        break;
                     }

                     var6 = var167;

                     try {
                        var167 = append(var0, var1, (PemEncoded)var7, var2.length, var167);
                        break label1600;
                     } catch (Throwable var161) {
                        var10000 = var161;
                        var10001 = false;
                        break;
                     }
                  }

                  var6 = var167;

                  try {
                     var167 = append(var0, var1, var7, var2.length, var167);
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break;
                  }
               }

               ++var3;
            }
         }

         Throwable var165 = var10000;
         if (var6 != null) {
            var6.release();
         }

         throw var165;
      } else {
         throw new IllegalArgumentException("X.509 certificate chain can't be null or empty");
      }
   }

   public static PemX509Certificate valueOf(ByteBuf var0) {
      return new PemX509Certificate(var0);
   }

   public static PemX509Certificate valueOf(byte[] var0) {
      return valueOf(Unpooled.wrappedBuffer(var0));
   }

   public void checkValidity() {
      throw new UnsupportedOperationException();
   }

   public void checkValidity(Date var1) {
      throw new UnsupportedOperationException();
   }

   public ByteBuf content() {
      int var1 = this.refCnt();
      if (var1 > 0) {
         return this.content;
      } else {
         throw new IllegalReferenceCountException(var1);
      }
   }

   public PemX509Certificate copy() {
      return this.replace(this.content.copy());
   }

   public PemX509Certificate duplicate() {
      return this.replace(this.content.duplicate());
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof PemX509Certificate)) {
         return false;
      } else {
         PemX509Certificate var2 = (PemX509Certificate)var1;
         return this.content.equals(var2.content);
      }
   }

   public int getBasicConstraints() {
      throw new UnsupportedOperationException();
   }

   public Set<String> getCriticalExtensionOIDs() {
      throw new UnsupportedOperationException();
   }

   public byte[] getEncoded() {
      throw new UnsupportedOperationException();
   }

   public byte[] getExtensionValue(String var1) {
      throw new UnsupportedOperationException();
   }

   public Principal getIssuerDN() {
      throw new UnsupportedOperationException();
   }

   public boolean[] getIssuerUniqueID() {
      throw new UnsupportedOperationException();
   }

   public boolean[] getKeyUsage() {
      throw new UnsupportedOperationException();
   }

   public Set<String> getNonCriticalExtensionOIDs() {
      throw new UnsupportedOperationException();
   }

   public Date getNotAfter() {
      throw new UnsupportedOperationException();
   }

   public Date getNotBefore() {
      throw new UnsupportedOperationException();
   }

   public PublicKey getPublicKey() {
      throw new UnsupportedOperationException();
   }

   public BigInteger getSerialNumber() {
      throw new UnsupportedOperationException();
   }

   public String getSigAlgName() {
      throw new UnsupportedOperationException();
   }

   public String getSigAlgOID() {
      throw new UnsupportedOperationException();
   }

   public byte[] getSigAlgParams() {
      throw new UnsupportedOperationException();
   }

   public byte[] getSignature() {
      throw new UnsupportedOperationException();
   }

   public Principal getSubjectDN() {
      throw new UnsupportedOperationException();
   }

   public boolean[] getSubjectUniqueID() {
      throw new UnsupportedOperationException();
   }

   public byte[] getTBSCertificate() {
      throw new UnsupportedOperationException();
   }

   public int getVersion() {
      throw new UnsupportedOperationException();
   }

   public boolean hasUnsupportedCriticalExtension() {
      throw new UnsupportedOperationException();
   }

   public int hashCode() {
      return this.content.hashCode();
   }

   public boolean isSensitive() {
      return false;
   }

   public int refCnt() {
      return this.content.refCnt();
   }

   public boolean release() {
      return this.content.release();
   }

   public boolean release(int var1) {
      return this.content.release(var1);
   }

   public PemX509Certificate replace(ByteBuf var1) {
      return new PemX509Certificate(var1);
   }

   public PemX509Certificate retain() {
      this.content.retain();
      return this;
   }

   public PemX509Certificate retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public PemX509Certificate retainedDuplicate() {
      return this.replace(this.content.retainedDuplicate());
   }

   public String toString() {
      return this.content.toString(CharsetUtil.UTF_8);
   }

   public PemX509Certificate touch() {
      this.content.touch();
      return this;
   }

   public PemX509Certificate touch(Object var1) {
      this.content.touch(var1);
      return this;
   }

   public void verify(PublicKey var1) {
      throw new UnsupportedOperationException();
   }

   public void verify(PublicKey var1, String var2) {
      throw new UnsupportedOperationException();
   }
}
