package okhttp3.internal.platform.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Protocol;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0004H\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lokhttp3/internal/platform/android/AndroidSocketAdapter;", "Lokhttp3/internal/platform/android/SocketAdapter;", "sslSocketClass", "Ljava/lang/Class;", "Ljavax/net/ssl/SSLSocket;", "(Ljava/lang/Class;)V", "getAlpnSelectedProtocol", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "setAlpnProtocols", "setHostname", "setUseSessionTickets", "configureTlsExtensions", "", "sslSocket", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "getSelectedProtocol", "isSupported", "", "matchesSocket", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class AndroidSocketAdapter implements SocketAdapter {
   public static final Companion Companion;
   private static final DeferredSocketAdapter.Factory playProviderFactory;
   private final Method getAlpnSelectedProtocol;
   private final Method setAlpnProtocols;
   private final Method setHostname;
   private final Method setUseSessionTickets;
   private final Class<? super SSLSocket> sslSocketClass;

   static {
      Companion var0 = new Companion((DefaultConstructorMarker)null);
      Companion = var0;
      playProviderFactory = var0.factory("com.google.android.gms.org.conscrypt");
   }

   public AndroidSocketAdapter(Class<? super SSLSocket> var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocketClass");
      super();
      this.sslSocketClass = var1;
      Method var2 = var1.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
      Intrinsics.checkNotNullExpressionValue(var2, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
      this.setUseSessionTickets = var2;
      this.setHostname = var1.getMethod("setHostname", String.class);
      this.getAlpnSelectedProtocol = var1.getMethod("getAlpnSelectedProtocol");
      this.setAlpnProtocols = var1.getMethod("setAlpnProtocols", byte[].class);
   }

   public void configureTlsExtensions(SSLSocket var1, String var2, List<? extends Protocol> var3) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      Intrinsics.checkNotNullParameter(var3, "protocols");
      if (this.matchesSocket(var1)) {
         InvocationTargetException var10000;
         label39: {
            IllegalAccessException var12;
            label44: {
               boolean var10001;
               try {
                  this.setUseSessionTickets.invoke(var1, true);
               } catch (IllegalAccessException var8) {
                  var12 = var8;
                  var10001 = false;
                  break label44;
               } catch (InvocationTargetException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label39;
               }

               if (var2 != null) {
                  try {
                     this.setHostname.invoke(var1, var2);
                  } catch (IllegalAccessException var6) {
                     var12 = var6;
                     var10001 = false;
                     break label44;
                  } catch (InvocationTargetException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label39;
                  }
               }

               try {
                  this.setAlpnProtocols.invoke(var1, Platform.Companion.concatLengthPrefixed(var3));
                  return;
               } catch (IllegalAccessException var4) {
                  var12 = var4;
                  var10001 = false;
               } catch (InvocationTargetException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label39;
               }
            }

            IllegalAccessException var11 = var12;
            throw new AssertionError(var11);
         }

         InvocationTargetException var10 = var10000;
         throw new AssertionError(var10);
      }
   }

   public String getSelectedProtocol(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      boolean var2 = this.matchesSocket(var1);
      Object var3 = null;
      if (!var2) {
         return null;
      } else {
         IllegalAccessException var13;
         label46: {
            String var10;
            InvocationTargetException var10000;
            label49: {
               byte[] var4;
               boolean var10001;
               try {
                  var4 = (byte[])this.getAlpnSelectedProtocol.invoke(var1);
               } catch (IllegalAccessException var7) {
                  var13 = var7;
                  var10001 = false;
                  break label46;
               } catch (InvocationTargetException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label49;
               }

               if (var4 == null) {
                  var10 = (String)var3;
                  return var10;
               }

               try {
                  var10 = new String(var4, Charsets.UTF_8);
                  return var10;
               } catch (IllegalAccessException var5) {
                  var13 = var5;
                  var10001 = false;
                  break label46;
               } catch (InvocationTargetException var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }

            InvocationTargetException var9 = var10000;
            Throwable var12 = var9.getCause();
            if (var12 instanceof NullPointerException && Intrinsics.areEqual(((NullPointerException)var12).getMessage(), "ssl == null")) {
               var10 = (String)null;
               var10 = (String)var3;
               return var10;
            }

            throw new AssertionError(var9);
         }

         IllegalAccessException var11 = var13;
         throw new AssertionError(var11);
      }
   }

   public boolean isSupported() {
      return AndroidPlatform.Companion.isSupported();
   }

   public boolean matchesSocket(SSLSocket var1) {
      Intrinsics.checkNotNullParameter(var1, "sslSocket");
      return this.sslSocketClass.isInstance(var1);
   }

   public boolean matchesSocketFactory(SSLSocketFactory var1) {
      return SocketAdapter.DefaultImpls.matchesSocketFactory((SocketAdapter)this, var1);
   }

   public X509TrustManager trustManager(SSLSocketFactory var1) {
      return SocketAdapter.DefaultImpls.trustManager((SocketAdapter)this, var1);
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u000b0\nH\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"},
      d2 = {"Lokhttp3/internal/platform/android/AndroidSocketAdapter$Companion;", "", "()V", "playProviderFactory", "Lokhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "getPlayProviderFactory", "()Lokhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "build", "Lokhttp3/internal/platform/android/AndroidSocketAdapter;", "actualSSLSocketClass", "Ljava/lang/Class;", "Ljavax/net/ssl/SSLSocket;", "factory", "packageName", "", "okhttp"},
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

      private final AndroidSocketAdapter build(Class<? super SSLSocket> var1) {
         Class var2 = var1;

         while(var2 != null && !Intrinsics.areEqual(var2.getSimpleName(), "OpenSSLSocketImpl")) {
            var2 = var2.getSuperclass();
            if (var2 == null) {
               throw new AssertionError(Intrinsics.stringPlus("No OpenSSLSocketImpl superclass of socket of type ", var1));
            }
         }

         Intrinsics.checkNotNull(var2);
         return new AndroidSocketAdapter(var2);
      }

      public final DeferredSocketAdapter.Factory factory(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         return (DeferredSocketAdapter.Factory)(new DeferredSocketAdapter.Factory(var1) {
            final String $packageName;

            {
               this.$packageName = var1;
            }

            public SocketAdapter create(SSLSocket var1) {
               Intrinsics.checkNotNullParameter(var1, "sslSocket");
               return (SocketAdapter)AndroidSocketAdapter.Companion.build(var1.getClass());
            }

            public boolean matchesSocket(SSLSocket var1) {
               Intrinsics.checkNotNullParameter(var1, "sslSocket");
               String var2 = var1.getClass().getName();
               Intrinsics.checkNotNullExpressionValue(var2, "sslSocket.javaClass.name");
               return StringsKt.startsWith$default(var2, Intrinsics.stringPlus(this.$packageName, "."), false, 2, (Object)null);
            }
         });
      }

      public final DeferredSocketAdapter.Factory getPlayProviderFactory() {
         return AndroidSocketAdapter.playProviderFactory;
      }
   }
}
