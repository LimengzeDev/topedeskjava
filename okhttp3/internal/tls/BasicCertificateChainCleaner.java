package okhttp3.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lokhttp3/internal/tls/BasicCertificateChainCleaner;", "Lokhttp3/internal/tls/CertificateChainCleaner;", "trustRootIndex", "Lokhttp3/internal/tls/TrustRootIndex;", "(Lokhttp3/internal/tls/TrustRootIndex;)V", "clean", "", "Ljava/security/cert/Certificate;", "chain", "hostname", "", "equals", "", "other", "", "hashCode", "", "verifySignature", "toVerify", "Ljava/security/cert/X509Certificate;", "signingCert", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int MAX_SIGNERS = 9;
   private final TrustRootIndex trustRootIndex;

   public BasicCertificateChainCleaner(TrustRootIndex var1) {
      Intrinsics.checkNotNullParameter(var1, "trustRootIndex");
      super();
      this.trustRootIndex = var1;
   }

   private final boolean verifySignature(X509Certificate var1, X509Certificate var2) {
      boolean var4 = Intrinsics.areEqual(var1.getIssuerDN(), var2.getSubjectDN());
      boolean var3 = false;
      if (!var4) {
         return false;
      } else {
         try {
            var1.verify(var2.getPublicKey());
         } catch (GeneralSecurityException var5) {
            return var3;
         }

         var3 = true;
         return var3;
      }
   }

   public List<Certificate> clean(List<? extends Certificate> var1, String var2) throws SSLPeerUnverifiedException {
      Intrinsics.checkNotNullParameter(var1, "chain");
      Intrinsics.checkNotNullParameter(var2, "hostname");
      Deque var8 = (Deque)(new ArrayDeque((Collection)var1));
      List var9 = (List)(new ArrayList());
      Object var5 = var8.removeFirst();
      Intrinsics.checkNotNullExpressionValue(var5, "queue.removeFirst()");
      var9.add(var5);
      int var4 = 0;
      boolean var3 = false;

      while(true) {
         while(var4 < 9) {
            ++var4;
            X509Certificate var10 = (X509Certificate)var9.get(var9.size() - 1);
            X509Certificate var6 = this.trustRootIndex.findByIssuerAndSignature(var10);
            if (var6 != null) {
               if (var9.size() > 1 || !Intrinsics.areEqual(var10, var6)) {
                  var9.add(var6);
               }

               if (this.verifySignature(var6, var6)) {
                  return var9;
               }

               var3 = true;
            } else {
               Iterator var11 = var8.iterator();
               Intrinsics.checkNotNullExpressionValue(var11, "queue.iterator()");

               X509Certificate var12;
               do {
                  if (!var11.hasNext()) {
                     if (var3) {
                        return var9;
                     }

                     throw new SSLPeerUnverifiedException(Intrinsics.stringPlus("Failed to find a trusted cert that signed ", var10));
                  }

                  Object var7 = var11.next();
                  Objects.requireNonNull(var7, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                  var12 = (X509Certificate)var7;
               } while(!this.verifySignature(var10, var12));

               var11.remove();
               var9.add(var12);
            }
         }

         throw new SSLPeerUnverifiedException(Intrinsics.stringPlus("Certificate chain too long: ", var9));
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 != this && (!(var1 instanceof BasicCertificateChainCleaner) || !Intrinsics.areEqual(((BasicCertificateChainCleaner)var1).trustRootIndex, this.trustRootIndex))) {
         var2 = false;
      }

      return var2;
   }

   public int hashCode() {
      return this.trustRootIndex.hashCode();
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lokhttp3/internal/tls/BasicCertificateChainCleaner$Companion;", "", "()V", "MAX_SIGNERS", "", "okhttp"},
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
