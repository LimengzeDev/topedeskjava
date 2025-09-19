package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.Utf8;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\f\u0010\u0017\u001a\u00020\b*\u00020\bH\u0002J\f\u0010\u0018\u001a\u00020\u000e*\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lokhttp3/internal/tls/OkHostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "()V", "ALT_DNS_NAME", "", "ALT_IPA_NAME", "allSubjectAltNames", "", "", "certificate", "Ljava/security/cert/X509Certificate;", "getSubjectAltNames", "type", "verify", "", "host", "session", "Ljavax/net/ssl/SSLSession;", "verifyHostname", "hostname", "pattern", "verifyIpAddress", "ipAddress", "asciiToLowercase", "isAscii", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class OkHostnameVerifier implements HostnameVerifier {
   private static final int ALT_DNS_NAME = 2;
   private static final int ALT_IPA_NAME = 7;
   public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

   private OkHostnameVerifier() {
   }

   private final String asciiToLowercase(String var1) {
      String var2 = var1;
      if (this.isAscii(var1)) {
         Locale var3 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var3, "US");
         var2 = var1.toLowerCase(var3);
         Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).toLowerCase(locale)");
      }

      return var2;
   }

   private final List<String> getSubjectAltNames(X509Certificate var1, int var2) {
      boolean var10001;
      Collection var3;
      try {
         var3 = var1.getSubjectAlternativeNames();
      } catch (CertificateParsingException var12) {
         var10001 = false;
         return CollectionsKt.emptyList();
      }

      if (var3 == null) {
         try {
            return CollectionsKt.emptyList();
         } catch (CertificateParsingException var5) {
            var10001 = false;
         }
      } else {
         List var14;
         Iterator var15;
         try {
            ArrayList var13 = new ArrayList();
            var14 = (List)var13;
            var15 = var3.iterator();
         } catch (CertificateParsingException var11) {
            var10001 = false;
            return CollectionsKt.emptyList();
         }

         while(true) {
            List var4;
            try {
               if (!var15.hasNext()) {
                  return var14;
               }

               var4 = (List)var15.next();
            } catch (CertificateParsingException var8) {
               var10001 = false;
               break;
            }

            if (var4 != null) {
               try {
                  if (var4.size() < 2) {
                     continue;
                  }
               } catch (CertificateParsingException var10) {
                  var10001 = false;
                  break;
               }

               label58:
               try {
                  if (Intrinsics.areEqual(var4.get(0), var2)) {
                     break label58;
                  }
                  continue;
               } catch (CertificateParsingException var9) {
                  var10001 = false;
                  break;
               }

               Object var16;
               try {
                  var16 = var4.get(1);
               } catch (CertificateParsingException var7) {
                  var10001 = false;
                  break;
               }

               if (var16 != null) {
                  try {
                     var14.add((String)var16);
                  } catch (CertificateParsingException var6) {
                     var10001 = false;
                     break;
                  }
               }
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private final boolean isAscii(String var1) {
      int var2 = var1.length();
      boolean var3 = false;
      if (var2 == (int)Utf8.size$default(var1, 0, 0, 3, (Object)null)) {
         var3 = true;
      }

      return var3;
   }

   private final boolean verifyHostname(String var1, String var2) {
      CharSequence var4 = (CharSequence)var1;
      boolean var3;
      if (var4 != null && var4.length() != 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (!var3 && !StringsKt.startsWith$default(var1, ".", false, 2, (Object)null) && !StringsKt.endsWith$default(var1, "..", false, 2, (Object)null)) {
         var4 = (CharSequence)var2;
         if (var4 != null && var4.length() != 0) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3 && !StringsKt.startsWith$default(var2, ".", false, 2, (Object)null) && !StringsKt.endsWith$default(var2, "..", false, 2, (Object)null)) {
            String var6 = var1;
            if (!StringsKt.endsWith$default(var1, ".", false, 2, (Object)null)) {
               var6 = Intrinsics.stringPlus(var1, ".");
            }

            var1 = var2;
            if (!StringsKt.endsWith$default(var2, ".", false, 2, (Object)null)) {
               var1 = Intrinsics.stringPlus(var2, ".");
            }

            var1 = this.asciiToLowercase(var1);
            CharSequence var5 = (CharSequence)var1;
            if (!StringsKt.contains$default(var5, (CharSequence)"*", false, 2, (Object)null)) {
               return Intrinsics.areEqual(var6, var1);
            }

            if (StringsKt.startsWith$default(var1, "*.", false, 2, (Object)null) && StringsKt.indexOf$default(var5, '*', 1, false, 4, (Object)null) == -1) {
               if (var6.length() < var1.length()) {
                  return false;
               }

               if (Intrinsics.areEqual("*.", var1)) {
                  return false;
               }

               var1 = var1.substring(1);
               Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
               if (!StringsKt.endsWith$default(var6, var1, false, 2, (Object)null)) {
                  return false;
               }

               int var7 = var6.length() - var1.length();
               if (var7 > 0 && StringsKt.lastIndexOf$default((CharSequence)var6, '.', var7 - 1, false, 4, (Object)null) != -1) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
   }

   private final boolean verifyHostname(String var1, X509Certificate var2) {
      var1 = this.asciiToLowercase(var1);
      Iterable var6 = (Iterable)this.getSubjectAltNames(var2, 2);
      boolean var3 = var6 instanceof Collection;
      boolean var4 = false;
      if (var3 && ((Collection)var6).isEmpty()) {
         var3 = var4;
      } else {
         Iterator var5 = var6.iterator();

         while(true) {
            var3 = var4;
            if (!var5.hasNext()) {
               break;
            }

            String var7 = (String)var5.next();
            if (INSTANCE.verifyHostname(var1, var7)) {
               var3 = true;
               break;
            }
         }
      }

      return var3;
   }

   private final boolean verifyIpAddress(String var1, X509Certificate var2) {
      var1 = HostnamesKt.toCanonicalHost(var1);
      Iterable var5 = (Iterable)this.getSubjectAltNames(var2, 7);
      boolean var3 = var5 instanceof Collection;
      boolean var4 = false;
      if (var3 && ((Collection)var5).isEmpty()) {
         var3 = var4;
      } else {
         Iterator var6 = var5.iterator();

         while(true) {
            var3 = var4;
            if (!var6.hasNext()) {
               break;
            }

            if (Intrinsics.areEqual(var1, HostnamesKt.toCanonicalHost((String)var6.next()))) {
               var3 = true;
               break;
            }
         }
      }

      return var3;
   }

   public final List<String> allSubjectAltNames(X509Certificate var1) {
      Intrinsics.checkNotNullParameter(var1, "certificate");
      List var2 = this.getSubjectAltNames(var1, 7);
      List var3 = this.getSubjectAltNames(var1, 2);
      return CollectionsKt.plus((Collection)var2, (Iterable)var3);
   }

   public final boolean verify(String var1, X509Certificate var2) {
      Intrinsics.checkNotNullParameter(var1, "host");
      Intrinsics.checkNotNullParameter(var2, "certificate");
      boolean var3;
      if (Util.canParseAsIpAddress(var1)) {
         var3 = this.verifyIpAddress(var1, var2);
      } else {
         var3 = this.verifyHostname(var1, var2);
      }

      return var3;
   }

   public boolean verify(String var1, SSLSession var2) {
      Intrinsics.checkNotNullParameter(var1, "host");
      Intrinsics.checkNotNullParameter(var2, "session");
      boolean var4 = this.isAscii(var1);
      boolean var3 = false;
      if (var4) {
         boolean var10001;
         Certificate var9;
         try {
            var9 = var2.getPeerCertificates()[0];
         } catch (SSLException var7) {
            var10001 = false;
            return var3;
         }

         if (var9 != null) {
            try {
               var4 = this.verify(var1, (X509Certificate)var9);
            } catch (SSLException var6) {
               var10001 = false;
               return var3;
            }

            var3 = var4;
         } else {
            try {
               NullPointerException var8 = new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
               throw var8;
            } catch (SSLException var5) {
               var10001 = false;
            }
         }
      }

      return var3;
   }
}
