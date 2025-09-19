package okhttp3.internal.platform;

import java.security.KeyStore;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lokhttp3/internal/platform/ConscryptPlatform;", "Lokhttp3/internal/platform/Platform;", "()V", "provider", "Ljava/security/Provider;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "getSelectedProtocol", "newSSLContext", "Ljavax/net/ssl/SSLContext;", "newSslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "platformTrustManager", "sslSocketFactory", "Companion", "DisabledHostnameVerifier", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ConscryptPlatform extends Platform {
   public static final Companion Companion;
   private static final boolean isSupported;
   private final Provider provider;

   static {
      Companion var3 = new Companion((DefaultConstructorMarker)null);
      Companion = var3;
      boolean var1 = false;

      boolean var0;
      label30: {
         boolean var2;
         label29: {
            label34: {
               boolean var10001;
               try {
                  Class.forName("org.conscrypt.Conscrypt$Version", false, var3.getClass().getClassLoader());
               } catch (ClassNotFoundException | NoClassDefFoundError var5) {
                  var10001 = false;
                  break label34;
               }

               var0 = var1;

               try {
                  if (!Conscrypt.isAvailable()) {
                     break label30;
                  }

                  var2 = var3.atLeastVersion(2, 1, 0);
                  break label29;
               } catch (ClassNotFoundException | NoClassDefFoundError var4) {
                  var10001 = false;
               }
            }

            var0 = var1;
            break label30;
         }

         var0 = var1;
         if (var2) {
            var0 = true;
         }
      }

      isSupported = var0;
   }

   private ConscryptPlatform() {
      Provider var1 = Conscrypt.newProvider();
      Intrinsics.checkNotNullExpressionValue(var1, "newProvider()");
      this.provider = var1;
   }

   // $FF: synthetic method
   public ConscryptPlatform(DefaultConstructorMarker var1) {
      this();
   }

   public void configureTlsExtensions(SSLSocket var1, String var2, List<Protocol> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Intrinsics.checkNotNullParameter(var3, "protocols");
      if (Conscrypt.isConscrypt(var1)) {
         Conscrypt.setUseSessionTickets(var1, true);
         Object[] var4 = ((Collection)Platform.Companion.alpnProtocolNames(var3)).toArray(new String[0]);
         Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         Conscrypt.setApplicationProtocols(var1, (String[])var4);
      } else {
         super.configureTlsExtensions(var1, var2, var3);
      }

   }

   public String getSelectedProtocol(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      String var2;
      if (Conscrypt.isConscrypt(var1)) {
         var2 = Conscrypt.getApplicationProtocol(var1);
      } else {
         var2 = super.getSelectedProtocol(var1);
      }

      return var2;
   }

   public SSLContext newSSLContext() {
      SSLContext var1 = SSLContext.getInstance("TLS", this.provider);
      Intrinsics.checkNotNullExpressionValue(var1, "getInstance(\"TLS\", provider)");
      return var1;
   }

   public SSLSocketFactory newSslSocketFactory(X509TrustManager var1) {
      Intrinsics.checkNotNullParameter(var1, "trustManager");
      SSLContext var2 = this.newSSLContext();
      var2.init((KeyManager[])null, new TrustManager[]{(TrustManager)var1}, (SecureRandom)null);
      SSLSocketFactory var3 = var2.getSocketFactory();
      Intrinsics.checkNotNullExpressionValue(var3, "newSSLContext().apply {\n…null)\n    }.socketFactory");
      return var3;
   }

   public X509TrustManager platformTrustManager() {
      TrustManagerFactory var4 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
      KeyStore var3 = (KeyStore)null;
      var4.init((KeyStore)null);
      TrustManager[] var5 = var4.getTrustManagers();
      Intrinsics.checkNotNull(var5);
      int var2 = var5.length;
      boolean var1 = true;
      if (var2 != 1 || !(var5[0] instanceof X509TrustManager)) {
         var1 = false;
      }

      if (var1) {
         TrustManager var7 = var5[0];
         Objects.requireNonNull(var7, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
         X509TrustManager var8 = (X509TrustManager)var7;
         Conscrypt.setHostnameVerifier((TrustManager)var8, (ConscryptHostnameVerifier)ConscryptPlatform.DisabledHostnameVerifier.INSTANCE);
         return var8;
      } else {
         String var6 = Arrays.toString(var5);
         Intrinsics.checkNotNullExpressionValue(var6, "toString(this)");
         throw new IllegalStateException(Intrinsics.stringPlus("Unexpected default trust managers: ", var6).toString());
      }
   }

   public X509TrustManager trustManager(SSLSocketFactory var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
      return null;
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\r"},
      d2 = {"Lokhttp3/internal/platform/ConscryptPlatform$Companion;", "", "()V", "isSupported", "", "()Z", "atLeastVersion", "major", "", "minor", "patch", "buildIfSupported", "Lokhttp3/internal/platform/ConscryptPlatform;", "okhttp"},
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

      // $FF: synthetic method
      public static boolean atLeastVersion$default(Companion var0, int var1, int var2, int var3, int var4, Object var5) {
         if ((var4 & 2) != 0) {
            var2 = 0;
         }

         if ((var4 & 4) != 0) {
            var3 = 0;
         }

         return var0.atLeastVersion(var1, var2, var3);
      }

      public final boolean atLeastVersion(int var1, int var2, int var3) {
         Conscrypt.Version var8 = Conscrypt.version();
         int var4 = var8.major();
         boolean var5 = true;
         boolean var7 = true;
         boolean var6 = true;
         if (var4 != var1) {
            if (var8.major() > var1) {
               var5 = var6;
            } else {
               var5 = false;
            }

            return var5;
         } else if (var8.minor() != var2) {
            if (var8.minor() <= var2) {
               var5 = false;
            }

            return var5;
         } else {
            if (var8.patch() >= var3) {
               var5 = var7;
            } else {
               var5 = false;
            }

            return var5;
         }
      }

      public final ConscryptPlatform buildIfSupported() {
         boolean var1 = this.isSupported();
         ConscryptPlatform var2 = null;
         if (var1) {
            var2 = new ConscryptPlatform((DefaultConstructorMarker)null);
         }

         return var2;
      }

      public final boolean isSupported() {
         return ConscryptPlatform.isSupported;
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\r"},
      d2 = {"Lokhttp3/internal/platform/ConscryptPlatform$DisabledHostnameVerifier;", "Lorg/conscrypt/ConscryptHostnameVerifier;", "()V", "verify", "", "certs", "", "Ljava/security/cert/X509Certificate;", "hostname", "", "session", "Ljavax/net/ssl/SSLSession;", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DisabledHostnameVerifier implements ConscryptHostnameVerifier {
      public static final DisabledHostnameVerifier INSTANCE = new DisabledHostnameVerifier();

      private DisabledHostnameVerifier() {
      }

      public final boolean verify(String var1, SSLSession var2) {
         return true;
      }

      public boolean verify(X509Certificate[] var1, String var2, SSLSession var3) {
         return true;
      }
   }
}
