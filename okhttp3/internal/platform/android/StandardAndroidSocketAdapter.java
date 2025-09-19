package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00060\u0003\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u0012\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lokhttp3/internal/platform/android/StandardAndroidSocketAdapter;", "Lokhttp3/internal/platform/android/AndroidSocketAdapter;", "sslSocketClass", "Ljava/lang/Class;", "Ljavax/net/ssl/SSLSocket;", "sslSocketFactoryClass", "Ljavax/net/ssl/SSLSocketFactory;", "paramClass", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V", "matchesSocketFactory", "", "sslSocketFactory", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class StandardAndroidSocketAdapter extends AndroidSocketAdapter {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Class<?> paramClass;
   private final Class<? super SSLSocketFactory> sslSocketFactoryClass;

   public StandardAndroidSocketAdapter(Class<? super SSLSocket> var1, Class<? super SSLSocketFactory> var2, Class<?> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketClass");
      Intrinsics.checkNotNullParameter(var2, "sslSocketFactoryClass");
      Intrinsics.checkNotNullParameter(var3, "paramClass");
      super(var1);
      this.sslSocketFactoryClass = var2;
      this.paramClass = var3;
   }

   public boolean matchesSocketFactory(SSLSocketFactory var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
      return this.sslSocketFactoryClass.isInstance(var1);
   }

   public X509TrustManager trustManager(SSLSocketFactory var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketFactory");
      Object var3 = Util.readFieldOrNull(var1, this.paramClass, "sslParameters");
      Intrinsics.checkNotNull(var3);
      X509TrustManager var2 = (X509TrustManager)Util.readFieldOrNull(var3, X509TrustManager.class, "x509TrustManager");
      X509TrustManager var4 = var2;
      if (var2 == null) {
         var4 = (X509TrustManager)Util.readFieldOrNull(var3, X509TrustManager.class, "trustManager");
      }

      return var4;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
      d2 = {"Lokhttp3/internal/platform/android/StandardAndroidSocketAdapter$Companion;", "", "()V", "buildIfSupported", "Lokhttp3/internal/platform/android/SocketAdapter;", "packageName", "", "okhttp"},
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
      public static SocketAdapter buildIfSupported$default(Companion var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = "com.android.org.conscrypt";
         }

         return var0.buildIfSupported(var1);
      }

      public final SocketAdapter buildIfSupported(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");

         SocketAdapter var11;
         Exception var10000;
         label41: {
            Class var2;
            boolean var10001;
            try {
               var2 = Class.forName(Intrinsics.stringPlus(var1, ".OpenSSLSocketImpl"));
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label41;
            }

            NullPointerException var12;
            if (var2 != null) {
               label37: {
                  Class var3;
                  try {
                     var3 = Class.forName(Intrinsics.stringPlus(var1, ".OpenSSLSocketFactoryImpl"));
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label37;
                  }

                  if (var3 != null) {
                     try {
                        Class var10 = Class.forName(Intrinsics.stringPlus(var1, ".SSLParametersImpl"));
                        Intrinsics.checkNotNullExpressionValue(var10, "paramsClass");
                        StandardAndroidSocketAdapter var4 = new StandardAndroidSocketAdapter(var2, var3, var10);
                        var11 = (SocketAdapter)var4;
                        return var11;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  } else {
                     try {
                        var12 = new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                        throw var12;
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                     }
                  }
               }
            } else {
               try {
                  var12 = new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                  throw var12;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }
         }

         Exception var13 = var10000;
         Platform.Companion.get().log("unable to load android socket classes", 5, (Throwable)var13);
         var11 = null;
         SocketAdapter var14 = (SocketAdapter)null;
         return var11;
      }
   }
}
