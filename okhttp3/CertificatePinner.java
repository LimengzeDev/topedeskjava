package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0003!\"#B!\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0000¢\u0006\u0002\b\u0014J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006$"},
   d2 = {"Lokhttp3/CertificatePinner;", "", "pins", "", "Lokhttp3/CertificatePinner$Pin;", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "(Ljava/util/Set;Lokhttp3/internal/tls/CertificateChainCleaner;)V", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "getPins", "()Ljava/util/Set;", "check", "", "hostname", "", "cleanedPeerCertificatesFn", "Lkotlin/Function0;", "", "Ljava/security/cert/X509Certificate;", "check$okhttp", "peerCertificates", "", "Ljava/security/cert/Certificate;", "(Ljava/lang/String;[Ljava/security/cert/Certificate;)V", "equals", "", "other", "findMatchingPins", "hashCode", "", "withCertificateChainCleaner", "withCertificateChainCleaner$okhttp", "Builder", "Companion", "Pin", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CertificatePinner {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final CertificatePinner DEFAULT = (new Builder()).build();
   private final CertificateChainCleaner certificateChainCleaner;
   private final Set<Pin> pins;

   public CertificatePinner(Set<Pin> var1, CertificateChainCleaner var2) {
      Intrinsics.checkNotNullParameter(var1, "pins");
      super();
      this.pins = var1;
      this.certificateChainCleaner = var2;
   }

   // $FF: synthetic method
   public CertificatePinner(Set var1, CertificateChainCleaner var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   @JvmStatic
   public static final String pin(Certificate var0) {
      return Companion.pin(var0);
   }

   @JvmStatic
   public static final ByteString sha1Hash(X509Certificate var0) {
      return Companion.sha1Hash(var0);
   }

   @JvmStatic
   public static final ByteString sha256Hash(X509Certificate var0) {
      return Companion.sha256Hash(var0);
   }

   public final void check(String var1, List<? extends Certificate> var2) throws SSLPeerUnverifiedException {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      Intrinsics.checkNotNullParameter(var2, "peerCertificates");
      this.check$okhttp(var1, (Function0)(new Function0<List<? extends X509Certificate>>(this, var2, var1) {
         final String $hostname;
         final List<Certificate> $peerCertificates;
         final CertificatePinner this$0;

         {
            this.this$0 = var1;
            this.$peerCertificates = var2;
            this.$hostname = var3;
         }

         public final List<X509Certificate> invoke() {
            CertificateChainCleaner var1 = this.this$0.getCertificateChainCleaner$okhttp();
            List var3;
            if (var1 == null) {
               var3 = null;
            } else {
               var3 = var1.clean(this.$peerCertificates, this.$hostname);
            }

            List var2 = var3;
            if (var3 == null) {
               var2 = this.$peerCertificates;
            }

            Iterable var5 = (Iterable)var2;
            Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
            Iterator var6 = var5.iterator();

            while(var6.hasNext()) {
               var4.add((X509Certificate)((Certificate)var6.next()));
            }

            return (List)var4;
         }
      }));
   }

   @Deprecated(
      message = "replaced with {@link #check(String, List)}.",
      replaceWith = @ReplaceWith(
   expression = "check(hostname, peerCertificates.toList())",
   imports = {}
)
   )
   public final void check(String var1, Certificate... var2) throws SSLPeerUnverifiedException {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      Intrinsics.checkNotNullParameter(var2, "peerCertificates");
      this.check(var1, ArraysKt.toList(var2));
   }

   public final void check$okhttp(String var1, Function0<? extends List<? extends X509Certificate>> var2) {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      Intrinsics.checkNotNullParameter(var2, "cleanedPeerCertificatesFn");
      List var5 = this.findMatchingPins(var1);
      if (!var5.isEmpty()) {
         List var6 = (List)var2.invoke();
         Iterator var9 = var6.iterator();

         while(var9.hasNext()) {
            X509Certificate var8 = (X509Certificate)var9.next();
            Iterator var7 = var5.iterator();
            ByteString var3 = null;
            ByteString var12 = null;

            while(var7.hasNext()) {
               Pin var10 = (Pin)var7.next();
               String var4 = var10.getHashAlgorithm();
               ByteString var16;
               if (Intrinsics.areEqual(var4, "sha256")) {
                  var16 = var3;
                  if (var3 == null) {
                     var16 = Companion.sha256Hash(var8);
                  }

                  var3 = var16;
                  if (Intrinsics.areEqual(var10.getHash(), var16)) {
                     return;
                  }
               } else {
                  if (!Intrinsics.areEqual(var4, "sha1")) {
                     throw new AssertionError(Intrinsics.stringPlus("unsupported hashAlgorithm: ", var10.getHashAlgorithm()));
                  }

                  var16 = var12;
                  if (var12 == null) {
                     var16 = Companion.sha1Hash(var8);
                  }

                  var12 = var16;
                  if (Intrinsics.areEqual(var10.getHash(), var16)) {
                     return;
                  }
               }
            }
         }

         StringBuilder var13 = new StringBuilder();
         var13.append("Certificate pinning failure!");
         var13.append("\n  Peer certificate chain:");
         Iterator var17 = var6.iterator();

         while(var17.hasNext()) {
            X509Certificate var14 = (X509Certificate)var17.next();
            var13.append("\n    ");
            var13.append(Companion.pin((Certificate)var14));
            var13.append(": ");
            var13.append(var14.getSubjectDN().getName());
         }

         var13.append("\n  Pinned certificates for ");
         var13.append(var1);
         var13.append(":");
         Iterator var15 = var5.iterator();

         while(var15.hasNext()) {
            Pin var11 = (Pin)var15.next();
            var13.append("\n    ");
            var13.append(var11);
         }

         var1 = var13.toString();
         Intrinsics.checkNotNullExpressionValue(var1, "StringBuilder().apply(builderAction).toString()");
         throw new SSLPeerUnverifiedException(var1);
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof CertificatePinner) {
         CertificatePinner var3 = (CertificatePinner)var1;
         if (Intrinsics.areEqual(var3.pins, this.pins) && Intrinsics.areEqual(var3.certificateChainCleaner, this.certificateChainCleaner)) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   public final List<Pin> findMatchingPins(String var1) {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      Iterable var3 = (Iterable)this.pins;
      List var2 = CollectionsKt.emptyList();
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var5 = var4.next();
         if (((Pin)var5).matchesHostname(var1)) {
            List var6 = var2;
            if (var2.isEmpty()) {
               var6 = (List)(new ArrayList());
            }

            TypeIntrinsics.asMutableList(var6).add(var5);
            var2 = var6;
         }
      }

      return var2;
   }

   public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
      return this.certificateChainCleaner;
   }

   public final Set<Pin> getPins() {
      return this.pins;
   }

   public int hashCode() {
      int var2 = this.pins.hashCode();
      CertificateChainCleaner var3 = this.certificateChainCleaner;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return (1517 + var2) * 41 + var1;
   }

   public final CertificatePinner withCertificateChainCleaner$okhttp(CertificateChainCleaner var1) {
      Intrinsics.checkNotNullParameter(var1, "certificateChainCleaner");
      CertificatePinner var2;
      if (Intrinsics.areEqual(this.certificateChainCleaner, var1)) {
         var2 = this;
      } else {
         var2 = new CertificatePinner(this.pins, var1);
      }

      return var2;
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000b\"\u00020\n¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"},
      d2 = {"Lokhttp3/CertificatePinner$Builder;", "", "()V", "pins", "", "Lokhttp3/CertificatePinner$Pin;", "getPins", "()Ljava/util/List;", "add", "pattern", "", "", "(Ljava/lang/String;[Ljava/lang/String;)Lokhttp3/CertificatePinner$Builder;", "build", "Lokhttp3/CertificatePinner;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private final List<Pin> pins = (List)(new ArrayList());

      public final Builder add(String var1, String... var2) {
         Intrinsics.checkNotNullParameter(var1, "pattern");
         Intrinsics.checkNotNullParameter(var2, "pins");
         Builder var5 = (Builder)this;
         int var4 = var2.length;
         int var3 = 0;

         while(var3 < var4) {
            String var6 = var2[var3];
            ++var3;
            this.getPins().add(new Pin(var1, var6));
         }

         return this;
      }

      public final CertificatePinner build() {
         return new CertificatePinner(CollectionsKt.toSet((Iterable)this.pins), (CertificateChainCleaner)null, 2, (DefaultConstructorMarker)null);
      }

      public final List<Pin> getPins() {
         return this.pins;
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0007J\f\u0010\f\u001a\u00020\n*\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokhttp3/CertificatePinner$Companion;", "", "()V", "DEFAULT", "Lokhttp3/CertificatePinner;", "pin", "", "certificate", "Ljava/security/cert/Certificate;", "sha1Hash", "Lokio/ByteString;", "Ljava/security/cert/X509Certificate;", "sha256Hash", "okhttp"},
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

      @JvmStatic
      public final String pin(Certificate var1) {
         Intrinsics.checkNotNullParameter(var1, "certificate");
         if (var1 instanceof X509Certificate) {
            return Intrinsics.stringPlus("sha256/", this.sha256Hash((X509Certificate)var1).base64());
         } else {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
         }
      }

      @JvmStatic
      public final ByteString sha1Hash(X509Certificate var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         ByteString.Companion var2 = ByteString.Companion;
         byte[] var3 = var1.getPublicKey().getEncoded();
         Intrinsics.checkNotNullExpressionValue(var3, "publicKey.encoded");
         return ByteString.Companion.of$default(var2, var3, 0, 0, 3, (Object)null).sha1();
      }

      @JvmStatic
      public final ByteString sha256Hash(X509Certificate var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         ByteString.Companion var2 = ByteString.Companion;
         byte[] var3 = var1.getPublicKey().getEncoded();
         Intrinsics.checkNotNullExpressionValue(var3, "publicKey.encoded");
         return ByteString.Companion.of$default(var2, var3, 0, 0, 3, (Object)null).sha256();
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"},
      d2 = {"Lokhttp3/CertificatePinner$Pin;", "", "pattern", "", "pin", "(Ljava/lang/String;Ljava/lang/String;)V", "hash", "Lokio/ByteString;", "getHash", "()Lokio/ByteString;", "hashAlgorithm", "getHashAlgorithm", "()Ljava/lang/String;", "getPattern", "equals", "", "other", "hashCode", "", "matchesCertificate", "certificate", "Ljava/security/cert/X509Certificate;", "matchesHostname", "hostname", "toString", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Pin {
      private final ByteString hash;
      private final String hashAlgorithm;
      private final String pattern;

      public Pin(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "pattern");
         Intrinsics.checkNotNullParameter(var2, "pin");
         super();
         boolean var3;
         if ((!StringsKt.startsWith$default(var1, "*.", false, 2, (Object)null) || StringsKt.indexOf$default((CharSequence)var1, "*", 1, false, 4, (Object)null) != -1) && (!StringsKt.startsWith$default(var1, "**.", false, 2, (Object)null) || StringsKt.indexOf$default((CharSequence)var1, "*", 2, false, 4, (Object)null) != -1) && StringsKt.indexOf$default((CharSequence)var1, "*", 0, false, 6, (Object)null) != -1) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (var3) {
            String var4 = HostnamesKt.toCanonicalHost(var1);
            if (var4 != null) {
               this.pattern = var4;
               ByteString var6;
               if (StringsKt.startsWith$default(var2, "sha1/", false, 2, (Object)null)) {
                  this.hashAlgorithm = "sha1";
                  ByteString.Companion var5 = ByteString.Companion;
                  var4 = var2.substring(5);
                  Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).substring(startIndex)");
                  var6 = var5.decodeBase64(var4);
                  if (var6 == null) {
                     throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pin hash: ", var2));
                  }

                  this.hash = var6;
               } else {
                  if (!StringsKt.startsWith$default(var2, "sha256/", false, 2, (Object)null)) {
                     throw new IllegalArgumentException(Intrinsics.stringPlus("pins must start with 'sha256/' or 'sha1/': ", var2));
                  }

                  this.hashAlgorithm = "sha256";
                  ByteString.Companion var7 = ByteString.Companion;
                  var1 = var2.substring(7);
                  Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
                  var6 = var7.decodeBase64(var1);
                  if (var6 == null) {
                     throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pin hash: ", var2));
                  }

                  this.hash = var6;
               }

            } else {
               throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid pattern: ", var1));
            }
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected pattern: ", var1).toString());
         }
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Pin)) {
            return false;
         } else {
            String var2 = this.pattern;
            Pin var3 = (Pin)var1;
            if (!Intrinsics.areEqual(var2, var3.pattern)) {
               return false;
            } else if (!Intrinsics.areEqual(this.hashAlgorithm, var3.hashAlgorithm)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.hash, var3.hash);
            }
         }
      }

      public final ByteString getHash() {
         return this.hash;
      }

      public final String getHashAlgorithm() {
         return this.hashAlgorithm;
      }

      public final String getPattern() {
         return this.pattern;
      }

      public int hashCode() {
         return (this.pattern.hashCode() * 31 + this.hashAlgorithm.hashCode()) * 31 + this.hash.hashCode();
      }

      public final boolean matchesCertificate(X509Certificate var1) {
         Intrinsics.checkNotNullParameter(var1, "certificate");
         String var3 = this.hashAlgorithm;
         boolean var2;
         if (Intrinsics.areEqual(var3, "sha256")) {
            var2 = Intrinsics.areEqual(this.hash, CertificatePinner.Companion.sha256Hash(var1));
         } else if (Intrinsics.areEqual(var3, "sha1")) {
            var2 = Intrinsics.areEqual(this.hash, CertificatePinner.Companion.sha1Hash(var1));
         } else {
            var2 = false;
         }

         return var2;
      }

      public final boolean matchesHostname(String var1) {
         Intrinsics.checkNotNullParameter(var1, "hostname");
         String var6 = this.pattern;
         boolean var5 = false;
         int var2;
         int var3;
         boolean var4;
         if (StringsKt.startsWith$default(var6, "**.", false, 2, (Object)null)) {
            var3 = this.pattern.length() - 3;
            var2 = var1.length() - var3;
            var4 = var5;
            if (!StringsKt.regionMatches$default(var1, var1.length() - var3, this.pattern, 3, var3, false, 16, (Object)null)) {
               return var4;
            }

            if (var2 != 0) {
               var4 = var5;
               if (var1.charAt(var2 - 1) != '.') {
                  return var4;
               }
            }
         } else {
            if (!StringsKt.startsWith$default(this.pattern, "*.", false, 2, (Object)null)) {
               var4 = Intrinsics.areEqual(var1, this.pattern);
               return var4;
            }

            var2 = this.pattern.length() - 1;
            var3 = var1.length();
            var4 = var5;
            if (!StringsKt.regionMatches$default(var1, var1.length() - var2, this.pattern, 1, var2, false, 16, (Object)null)) {
               return var4;
            }

            var4 = var5;
            if (StringsKt.lastIndexOf$default((CharSequence)var1, '.', var3 - var2 - 1, false, 4, (Object)null) != -1) {
               return var4;
            }
         }

         var4 = true;
         return var4;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.hashAlgorithm);
         var1.append('/');
         var1.append(this.hash.base64());
         return var1.toString();
      }
   }
}
