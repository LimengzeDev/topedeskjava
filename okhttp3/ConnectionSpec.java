package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0002#$B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0002\b\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0015J\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b J\u0015\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bH\u0007¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u0007H\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\rR\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006%"},
   d2 = {"Lokhttp3/ConnectionSpec;", "", "isTls", "", "supportsTlsExtensions", "cipherSuitesAsString", "", "", "tlsVersionsAsString", "(ZZ[Ljava/lang/String;[Ljava/lang/String;)V", "cipherSuites", "", "Lokhttp3/CipherSuite;", "()Ljava/util/List;", "[Ljava/lang/String;", "()Z", "tlsVersions", "Lokhttp3/TlsVersion;", "apply", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "isFallback", "apply$okhttp", "-deprecated_cipherSuites", "equals", "other", "hashCode", "", "isCompatible", "socket", "supportedSpec", "-deprecated_supportsTlsExtensions", "-deprecated_tlsVersions", "toString", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ConnectionSpec {
   private static final CipherSuite[] APPROVED_CIPHER_SUITES;
   public static final ConnectionSpec CLEARTEXT;
   public static final ConnectionSpec COMPATIBLE_TLS;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final ConnectionSpec MODERN_TLS;
   private static final CipherSuite[] RESTRICTED_CIPHER_SUITES;
   public static final ConnectionSpec RESTRICTED_TLS;
   private final String[] cipherSuitesAsString;
   private final boolean isTls;
   private final boolean supportsTlsExtensions;
   private final String[] tlsVersionsAsString;

   static {
      CipherSuite[] var1 = new CipherSuite[]{CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256};
      RESTRICTED_CIPHER_SUITES = var1;
      CipherSuite[] var0 = new CipherSuite[]{CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
      APPROVED_CIPHER_SUITES = var0;
      RESTRICTED_TLS = (new Builder(true)).cipherSuites((CipherSuite[])Arrays.copyOf(var1, var1.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).supportsTlsExtensions(true).build();
      MODERN_TLS = (new Builder(true)).cipherSuites((CipherSuite[])Arrays.copyOf(var0, var0.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).supportsTlsExtensions(true).build();
      COMPATIBLE_TLS = (new Builder(true)).cipherSuites((CipherSuite[])Arrays.copyOf(var0, var0.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).supportsTlsExtensions(true).build();
      CLEARTEXT = (new Builder(false)).build();
   }

   public ConnectionSpec(boolean var1, boolean var2, String[] var3, String[] var4) {
      this.isTls = var1;
      this.supportsTlsExtensions = var2;
      this.cipherSuitesAsString = var3;
      this.tlsVersionsAsString = var4;
   }

   private final ConnectionSpec supportedSpec(SSLSocket var1, boolean var2) {
      String[] var4;
      if (this.cipherSuitesAsString != null) {
         var4 = var1.getEnabledCipherSuites();
         Intrinsics.checkNotNullExpressionValue(var4, "sslSocket.enabledCipherSuites");
         var4 = Util.intersect(var4, this.cipherSuitesAsString, CipherSuite.Companion.getORDER_BY_NAME$okhttp());
      } else {
         var4 = var1.getEnabledCipherSuites();
      }

      String[] var5;
      if (this.tlsVersionsAsString != null) {
         var5 = var1.getEnabledProtocols();
         Intrinsics.checkNotNullExpressionValue(var5, "sslSocket.enabledProtocols");
         var5 = Util.intersect(var5, this.tlsVersionsAsString, ComparisonsKt.naturalOrder());
      } else {
         var5 = var1.getEnabledProtocols();
      }

      String[] var6 = var1.getSupportedCipherSuites();
      Intrinsics.checkNotNullExpressionValue(var6, "supportedCipherSuites");
      int var3 = Util.indexOf(var6, "TLS_FALLBACK_SCSV", CipherSuite.Companion.getORDER_BY_NAME$okhttp());
      String[] var7 = var4;
      if (var2) {
         var7 = var4;
         if (var3 != -1) {
            Intrinsics.checkNotNullExpressionValue(var4, "cipherSuitesIntersection");
            String var8 = var6[var3];
            Intrinsics.checkNotNullExpressionValue(var8, "supportedCipherSuites[indexOfFallbackScsv]");
            var7 = Util.concat(var4, var8);
         }
      }

      Builder var10 = new Builder(this);
      Intrinsics.checkNotNullExpressionValue(var7, "cipherSuitesIntersection");
      Builder var9 = var10.cipherSuites((String[])Arrays.copyOf(var7, var7.length));
      Intrinsics.checkNotNullExpressionValue(var5, "tlsVersionsIntersection");
      return var9.tlsVersions((String[])Arrays.copyOf(var5, var5.length)).build();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "cipherSuites",
   imports = {}
)
   )
   public final List<CipherSuite> _deprecated_cipherSuites/* $FF was: -deprecated_cipherSuites*/() {
      return this.cipherSuites();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "supportsTlsExtensions",
   imports = {}
)
   )
   public final boolean _deprecated_supportsTlsExtensions/* $FF was: -deprecated_supportsTlsExtensions*/() {
      return this.supportsTlsExtensions;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "tlsVersions",
   imports = {}
)
   )
   public final List<TlsVersion> _deprecated_tlsVersions/* $FF was: -deprecated_tlsVersions*/() {
      return this.tlsVersions();
   }

   public final void apply$okhttp(SSLSocket var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      ConnectionSpec var3 = this.supportedSpec(var1, var2);
      if (var3.tlsVersions() != null) {
         var1.setEnabledProtocols(var3.tlsVersionsAsString);
      }

      if (var3.cipherSuites() != null) {
         var1.setEnabledCipherSuites(var3.cipherSuitesAsString);
      }

   }

   public final List<CipherSuite> cipherSuites() {
      String[] var5 = this.cipherSuitesAsString;
      List var3;
      if (var5 == null) {
         var3 = null;
      } else {
         Collection var4 = (Collection)(new ArrayList(var5.length));
         int var1 = 0;

         for(int var2 = var5.length; var1 < var2; ++var1) {
            String var6 = var5[var1];
            var4.add(CipherSuite.Companion.forJavaName(var6));
         }

         var3 = CollectionsKt.toList((Iterable)((List)var4));
      }

      return var3;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof ConnectionSpec)) {
         return false;
      } else if (var1 == this) {
         return true;
      } else {
         boolean var2 = this.isTls;
         ConnectionSpec var3 = (ConnectionSpec)var1;
         if (var2 != var3.isTls) {
            return false;
         } else {
            if (var2) {
               if (!Arrays.equals(this.cipherSuitesAsString, var3.cipherSuitesAsString)) {
                  return false;
               }

               if (!Arrays.equals(this.tlsVersionsAsString, var3.tlsVersionsAsString)) {
                  return false;
               }

               if (this.supportsTlsExtensions != var3.supportsTlsExtensions) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int hashCode() {
      int var1;
      if (this.isTls) {
         String[] var3 = this.cipherSuitesAsString;
         int var2 = 0;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = Arrays.hashCode(var3);
         }

         var3 = this.tlsVersionsAsString;
         if (var3 != null) {
            var2 = Arrays.hashCode(var3);
         }

         var1 = ((527 + var1) * 31 + var2) * 31 + (this.supportsTlsExtensions ^ 1);
      } else {
         var1 = 17;
      }

      return var1;
   }

   public final boolean isCompatible(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "socket");
      if (!this.isTls) {
         return false;
      } else {
         String[] var2 = this.tlsVersionsAsString;
         if (var2 != null && !Util.hasIntersection(var2, var1.getEnabledProtocols(), ComparisonsKt.naturalOrder())) {
            return false;
         } else {
            var2 = this.cipherSuitesAsString;
            return var2 == null || Util.hasIntersection(var2, var1.getEnabledCipherSuites(), CipherSuite.Companion.getORDER_BY_NAME$okhttp());
         }
      }
   }

   public final boolean isTls() {
      return this.isTls;
   }

   public final boolean supportsTlsExtensions() {
      return this.supportsTlsExtensions;
   }

   public final List<TlsVersion> tlsVersions() {
      String[] var4 = this.tlsVersionsAsString;
      List var3;
      if (var4 == null) {
         var3 = null;
      } else {
         Collection var5 = (Collection)(new ArrayList(var4.length));
         int var1 = 0;

         for(int var2 = var4.length; var1 < var2; ++var1) {
            String var6 = var4[var1];
            var5.add(TlsVersion.Companion.forJavaName(var6));
         }

         var3 = CollectionsKt.toList((Iterable)((List)var5));
      }

      return var3;
   }

   public String toString() {
      if (!this.isTls) {
         return "ConnectionSpec()";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("ConnectionSpec(cipherSuites=");
         var1.append(Objects.toString(this.cipherSuites(), "[all enabled]"));
         var1.append(", tlsVersions=");
         var1.append(Objects.toString(this.tlsVersions(), "[all enabled]"));
         var1.append(", supportsTlsExtensions=");
         var1.append(this.supportsTlsExtensions);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0019\u001a\u00020\u0000J\u0006\u0010\u001a\u001a\u00020\u0000J\u0006\u0010\u001b\u001a\u00020\u0006J\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0002\u0010\u001cJ\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\t\"\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0007J\u001f\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\t\"\u00020\u001f¢\u0006\u0002\u0010 R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0012\"\u0004\b\u0015\u0010\u0004R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006!"},
      d2 = {"Lokhttp3/ConnectionSpec$Builder;", "", "tls", "", "(Z)V", "connectionSpec", "Lokhttp3/ConnectionSpec;", "(Lokhttp3/ConnectionSpec;)V", "cipherSuites", "", "", "getCipherSuites$okhttp", "()[Ljava/lang/String;", "setCipherSuites$okhttp", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "supportsTlsExtensions", "getSupportsTlsExtensions$okhttp", "()Z", "setSupportsTlsExtensions$okhttp", "getTls$okhttp", "setTls$okhttp", "tlsVersions", "getTlsVersions$okhttp", "setTlsVersions$okhttp", "allEnabledCipherSuites", "allEnabledTlsVersions", "build", "([Ljava/lang/String;)Lokhttp3/ConnectionSpec$Builder;", "Lokhttp3/CipherSuite;", "([Lokhttp3/CipherSuite;)Lokhttp3/ConnectionSpec$Builder;", "Lokhttp3/TlsVersion;", "([Lokhttp3/TlsVersion;)Lokhttp3/ConnectionSpec$Builder;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private String[] cipherSuites;
      private boolean supportsTlsExtensions;
      private boolean tls;
      private String[] tlsVersions;

      public Builder(ConnectionSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "connectionSpec");
         super();
         this.tls = var1.isTls();
         this.cipherSuites = var1.cipherSuitesAsString;
         this.tlsVersions = var1.tlsVersionsAsString;
         this.supportsTlsExtensions = var1.supportsTlsExtensions();
      }

      public Builder(boolean var1) {
         this.tls = var1;
      }

      public final Builder allEnabledCipherSuites() {
         Builder var1 = (Builder)this;
         if (this.getTls$okhttp()) {
            this.setCipherSuites$okhttp((String[])null);
            return this;
         } else {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
         }
      }

      public final Builder allEnabledTlsVersions() {
         Builder var1 = (Builder)this;
         if (this.getTls$okhttp()) {
            this.setTlsVersions$okhttp((String[])null);
            return this;
         } else {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
         }
      }

      public final ConnectionSpec build() {
         return new ConnectionSpec(this.tls, this.supportsTlsExtensions, this.cipherSuites, this.tlsVersions);
      }

      public final Builder cipherSuites(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "cipherSuites");
         Builder var3 = (Builder)this;
         if (this.getTls$okhttp()) {
            boolean var2;
            if (var1.length == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2 ^ true) {
               this.setCipherSuites$okhttp((String[])var1.clone());
               return this;
            } else {
               throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
         } else {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
         }
      }

      public final Builder cipherSuites(CipherSuite... var1) {
         Intrinsics.checkNotNullParameter(var1, "cipherSuites");
         Builder var4 = (Builder)this;
         if (!this.getTls$okhttp()) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
         } else {
            Collection var7 = (Collection)(new ArrayList(var1.length));
            int var3 = var1.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var7.add(var1[var2].javaName());
            }

            Object[] var5 = ((Collection)((List)var7)).toArray(new String[0]);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] var6 = (String[])var5;
            return this.cipherSuites((String[])Arrays.copyOf(var6, var6.length));
         }
      }

      public final String[] getCipherSuites$okhttp() {
         return this.cipherSuites;
      }

      public final boolean getSupportsTlsExtensions$okhttp() {
         return this.supportsTlsExtensions;
      }

      public final boolean getTls$okhttp() {
         return this.tls;
      }

      public final String[] getTlsVersions$okhttp() {
         return this.tlsVersions;
      }

      public final void setCipherSuites$okhttp(String[] var1) {
         this.cipherSuites = var1;
      }

      public final void setSupportsTlsExtensions$okhttp(boolean var1) {
         this.supportsTlsExtensions = var1;
      }

      public final void setTls$okhttp(boolean var1) {
         this.tls = var1;
      }

      public final void setTlsVersions$okhttp(String[] var1) {
         this.tlsVersions = var1;
      }

      @Deprecated(
         message = "since OkHttp 3.13 all TLS-connections are expected to support TLS extensions.\nIn a future release setting this to true will be unnecessary and setting it to false\nwill have no effect."
      )
      public final Builder supportsTlsExtensions(boolean var1) {
         Builder var2 = (Builder)this;
         if (this.getTls$okhttp()) {
            this.setSupportsTlsExtensions$okhttp(var1);
            return this;
         } else {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
         }
      }

      public final Builder tlsVersions(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "tlsVersions");
         Builder var3 = (Builder)this;
         if (this.getTls$okhttp()) {
            boolean var2;
            if (var1.length == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2 ^ true) {
               this.setTlsVersions$okhttp((String[])var1.clone());
               return this;
            } else {
               throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
         } else {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
         }
      }

      public final Builder tlsVersions(TlsVersion... var1) {
         Intrinsics.checkNotNullParameter(var1, "tlsVersions");
         Builder var4 = (Builder)this;
         if (!this.getTls$okhttp()) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
         } else {
            Collection var7 = (Collection)(new ArrayList(var1.length));
            int var3 = var1.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var7.add(var1[var2].javaName());
            }

            Object[] var5 = ((Collection)((List)var7)).toArray(new String[0]);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] var6 = (String[])var5;
            return this.tlsVersions((String[])Arrays.copyOf(var6, var6.length));
         }
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokhttp3/ConnectionSpec$Companion;", "", "()V", "APPROVED_CIPHER_SUITES", "", "Lokhttp3/CipherSuite;", "[Lokhttp3/CipherSuite;", "CLEARTEXT", "Lokhttp3/ConnectionSpec;", "COMPATIBLE_TLS", "MODERN_TLS", "RESTRICTED_CIPHER_SUITES", "RESTRICTED_TLS", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
