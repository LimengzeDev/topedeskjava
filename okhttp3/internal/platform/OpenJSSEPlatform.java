package okhttp3.internal.platform;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.openjsse.net.ssl.OpenJSSE;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lokhttp3/internal/platform/OpenJSSEPlatform;", "Lokhttp3/internal/platform/Platform;", "()V", "provider", "Ljava/security/Provider;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "getSelectedProtocol", "newSSLContext", "Ljavax/net/ssl/SSLContext;", "platformTrustManager", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class OpenJSSEPlatform extends Platform {
   public static final Companion Companion;
   private static final boolean isSupported;
   private final Provider provider;

   static {
      Companion var1 = new Companion((DefaultConstructorMarker)null);
      Companion = var1;
      boolean var0 = false;

      label13: {
         try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, var1.getClass().getClassLoader());
         } catch (ClassNotFoundException var2) {
            break label13;
         }

         var0 = true;
      }

      isSupported = var0;
   }

   private OpenJSSEPlatform() {
      this.provider = (Provider)(new OpenJSSE());
   }

   // $FF: synthetic method
   public OpenJSSEPlatform(DefaultConstructorMarker var1) {
      this();
   }

   public void configureTlsExtensions(SSLSocket var1, String var2, List<Protocol> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Intrinsics.checkNotNullParameter(var3, "protocols");
      if (var1 instanceof org.openjsse.javax.net.ssl.SSLSocket) {
         org.openjsse.javax.net.ssl.SSLSocket var6 = (org.openjsse.javax.net.ssl.SSLSocket)var1;
         SSLParameters var5 = var6.getSSLParameters();
         if (var5 instanceof org.openjsse.javax.net.ssl.SSLParameters) {
            List var4 = Platform.Companion.alpnProtocolNames(var3);
            org.openjsse.javax.net.ssl.SSLParameters var7 = (org.openjsse.javax.net.ssl.SSLParameters)var5;
            Object[] var8 = ((Collection)var4).toArray(new String[0]);
            Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            var7.setApplicationProtocols((String[])var8);
            var6.setSSLParameters(var5);
         }
      } else {
         super.configureTlsExtensions(var1, var2, var3);
      }

   }

   public String getSelectedProtocol(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      String var3;
      if (var1 instanceof org.openjsse.javax.net.ssl.SSLSocket) {
         var3 = ((org.openjsse.javax.net.ssl.SSLSocket)var1).getApplicationProtocol();
         boolean var2;
         if (var3 == null) {
            var2 = true;
         } else {
            var2 = Intrinsics.areEqual(var3, "");
         }

         if (var2) {
            var3 = null;
         }
      } else {
         var3 = super.getSelectedProtocol(var1);
      }

      return var3;
   }

   public SSLContext newSSLContext() {
      SSLContext var1 = SSLContext.getInstance("TLSv1.3", this.provider);
      Intrinsics.checkNotNullExpressionValue(var1, "getInstance(\"TLSv1.3\", provider)");
      return var1;
   }

   public X509TrustManager platformTrustManager() {
      TrustManagerFactory var4 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.provider);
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
         return (X509TrustManager)var7;
      } else {
         String var6 = Arrays.toString(var5);
         Intrinsics.checkNotNullExpressionValue(var6, "toString(this)");
         throw new IllegalStateException(Intrinsics.stringPlus("Unexpected default trust managers: ", var6).toString());
      }
   }

   public X509TrustManager trustManager(SSLSocketFactory var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
      throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with OpenJSSE");
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"},
      d2 = {"Lokhttp3/internal/platform/OpenJSSEPlatform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lokhttp3/internal/platform/OpenJSSEPlatform;", "okhttp"},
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

      public final OpenJSSEPlatform buildIfSupported() {
         boolean var1 = this.isSupported();
         OpenJSSEPlatform var2 = null;
         if (var1) {
            var2 = new OpenJSSEPlatform((DefaultConstructorMarker)null);
         }

         return var2;
      }

      public final boolean isSupported() {
         return OpenJSSEPlatform.isSupported;
      }
   }
}
