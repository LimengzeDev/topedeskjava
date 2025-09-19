package okhttp3.internal.platform;

import android.os.Build.VERSION;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.Android10SocketAdapter;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.tls.CertificateChainCleaner;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lokhttp3/internal/platform/Android10Platform;", "Lokhttp3/internal/platform/Platform;", "()V", "socketAdapters", "", "Lokhttp3/internal/platform/android/SocketAdapter;", "buildCertificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "Lokhttp3/Protocol;", "getSelectedProtocol", "isCleartextTrafficPermitted", "", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Android10Platform extends Platform {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final boolean isSupported;
   private final List<SocketAdapter> socketAdapters;

   static {
      boolean var0;
      if (Platform.Companion.isAndroid() && VERSION.SDK_INT >= 29) {
         var0 = true;
      } else {
         var0 = false;
      }

      isSupported = var0;
   }

   public Android10Platform() {
      Iterable var2 = (Iterable)CollectionsKt.listOfNotNull(new SocketAdapter[]{Android10SocketAdapter.Companion.buildIfSupported(), (SocketAdapter)(new DeferredSocketAdapter(AndroidSocketAdapter.Companion.getPlayProviderFactory())), (SocketAdapter)(new DeferredSocketAdapter(ConscryptSocketAdapter.Companion.getFactory())), (SocketAdapter)(new DeferredSocketAdapter(BouncyCastleSocketAdapter.Companion.getFactory()))});
      Collection var1 = (Collection)(new ArrayList());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         Object var4 = var3.next();
         if (((SocketAdapter)var4).isSupported()) {
            var1.add(var4);
         }
      }

      this.socketAdapters = (List)var1;
   }

   public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager var1) {
      Intrinsics.checkNotNullParameter(var1, "trustManager");
      AndroidCertificateChainCleaner var2 = AndroidCertificateChainCleaner.Companion.buildIfSupported(var1);
      CertificateChainCleaner var3;
      if (var2 == null) {
         var3 = super.buildCertificateChainCleaner(var1);
      } else {
         var3 = (CertificateChainCleaner)var2;
      }

      return var3;
   }

   public void configureTlsExtensions(SSLSocket var1, String var2, List<? extends Protocol> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Intrinsics.checkNotNullParameter(var3, "protocols");
      Iterator var5 = ((Iterable)this.socketAdapters).iterator();

      Object var4;
      do {
         if (!var5.hasNext()) {
            var4 = null;
            break;
         }

         var4 = var5.next();
      } while(!((SocketAdapter)var4).matchesSocket(var1));

      SocketAdapter var6 = (SocketAdapter)var4;
      if (var6 != null) {
         var6.configureTlsExtensions(var1, var2, var3);
      }

   }

   public String getSelectedProtocol(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Iterator var5 = ((Iterable)this.socketAdapters).iterator();

      Object var3;
      Object var4;
      do {
         boolean var2 = var5.hasNext();
         var4 = null;
         if (!var2) {
            var3 = null;
            break;
         }

         var3 = var5.next();
      } while(!((SocketAdapter)var3).matchesSocket(var1));

      SocketAdapter var7 = (SocketAdapter)var3;
      String var6;
      if (var7 == null) {
         var6 = (String)var4;
      } else {
         var6 = var7.getSelectedProtocol(var1);
      }

      return var6;
   }

   public boolean isCleartextTrafficPermitted(String var1) {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(var1);
   }

   public X509TrustManager trustManager(SSLSocketFactory var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
      Iterator var5 = ((Iterable)this.socketAdapters).iterator();

      Object var3;
      Object var4;
      do {
         boolean var2 = var5.hasNext();
         var4 = null;
         if (!var2) {
            var3 = null;
            break;
         }

         var3 = var5.next();
      } while(!((SocketAdapter)var3).matchesSocketFactory(var1));

      SocketAdapter var7 = (SocketAdapter)var3;
      X509TrustManager var6;
      if (var7 == null) {
         var6 = (X509TrustManager)var4;
      } else {
         var6 = var7.trustManager(var1);
      }

      return var6;
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"},
      d2 = {"Lokhttp3/internal/platform/Android10Platform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lokhttp3/internal/platform/Platform;", "okhttp"},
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

      public final Platform buildIfSupported() {
         Platform var1;
         if (this.isSupported()) {
            var1 = (Platform)(new Android10Platform());
         } else {
            var1 = null;
         }

         return var1;
      }

      public final boolean isSupported() {
         return Android10Platform.isSupported;
      }
   }
}
