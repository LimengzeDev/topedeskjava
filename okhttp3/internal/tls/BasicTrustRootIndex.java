package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lokhttp3/internal/tls/BasicTrustRootIndex;", "Lokhttp3/internal/tls/TrustRootIndex;", "caCerts", "", "Ljava/security/cert/X509Certificate;", "([Ljava/security/cert/X509Certificate;)V", "subjectToCaCerts", "", "Ljavax/security/auth/x500/X500Principal;", "", "equals", "", "other", "", "findByIssuerAndSignature", "cert", "hashCode", "", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BasicTrustRootIndex implements TrustRootIndex {
   private final Map<X500Principal, Set<X509Certificate>> subjectToCaCerts;

   public BasicTrustRootIndex(X509Certificate... var1) {
      Intrinsics.checkNotNullParameter(var1, "caCerts");
      super();
      Map var6 = (Map)(new LinkedHashMap());
      int var3 = var1.length;

      Object var4;
      X509Certificate var8;
      for(int var2 = 0; var2 < var3; ((Set)var4).add(var8)) {
         var8 = var1[var2];
         ++var2;
         X500Principal var7 = var8.getSubjectX500Principal();
         Intrinsics.checkNotNullExpressionValue(var7, "caCert.subjectX500Principal");
         Object var5 = var6.get(var7);
         var4 = var5;
         if (var5 == null) {
            var4 = (Set)(new LinkedHashSet());
            var6.put(var7, var4);
         }
      }

      this.subjectToCaCerts = var6;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 == this || var1 instanceof BasicTrustRootIndex && Intrinsics.areEqual(((BasicTrustRootIndex)var1).subjectToCaCerts, this.subjectToCaCerts)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public X509Certificate findByIssuerAndSignature(X509Certificate var1) {
      Intrinsics.checkNotNullParameter(var1, "cert");
      X500Principal var3 = var1.getIssuerX500Principal();
      Set var8 = (Set)this.subjectToCaCerts.get(var3);
      Object var4 = null;
      if (var8 == null) {
         return null;
      } else {
         Iterator var5 = ((Iterable)var8).iterator();

         boolean var2;
         Object var9;
         do {
            var9 = var4;
            if (!var5.hasNext()) {
               break;
            }

            var9 = var5.next();
            X509Certificate var6 = (X509Certificate)var9;

            try {
               var1.verify(var6.getPublicKey());
            } catch (Exception var7) {
               var2 = false;
               continue;
            }

            var2 = true;
         } while(!var2);

         return (X509Certificate)var9;
      }
   }

   public int hashCode() {
      return this.subjectToCaCerts.hashCode();
   }
}
