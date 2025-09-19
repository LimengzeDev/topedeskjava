package okhttp3.internal.authenticator;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.Authenticator.RequestorType;
import java.net.Proxy.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lokhttp3/internal/authenticator/JavaNetAuthenticator;", "Lokhttp3/Authenticator;", "defaultDns", "Lokhttp3/Dns;", "(Lokhttp3/Dns;)V", "authenticate", "Lokhttp3/Request;", "route", "Lokhttp3/Route;", "response", "Lokhttp3/Response;", "connectToInetAddress", "Ljava/net/InetAddress;", "Ljava/net/Proxy;", "url", "Lokhttp3/HttpUrl;", "dns", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class JavaNetAuthenticator implements Authenticator {
   private final Dns defaultDns;

   public JavaNetAuthenticator() {
      this((Dns)null, 1, (DefaultConstructorMarker)null);
   }

   public JavaNetAuthenticator(Dns var1) {
      Intrinsics.checkNotNullParameter(var1, "defaultDns");
      super();
      this.defaultDns = var1;
   }

   // $FF: synthetic method
   public JavaNetAuthenticator(Dns var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = Dns.SYSTEM;
      }

      this(var1);
   }

   private final InetAddress connectToInetAddress(Proxy var1, HttpUrl var2, Dns var3) throws IOException {
      Proxy.Type var5 = var1.type();
      int var4;
      if (var5 == null) {
         var4 = -1;
      } else {
         var4 = JavaNetAuthenticator.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
      }

      InetAddress var6;
      if (var4 == 1) {
         var6 = (InetAddress)CollectionsKt.first(var3.lookup(var2.host()));
      } else {
         SocketAddress var7 = var1.address();
         Objects.requireNonNull(var7, "null cannot be cast to non-null type java.net.InetSocketAddress");
         var6 = ((InetSocketAddress)var7).getAddress();
         Intrinsics.checkNotNullExpressionValue(var6, "address() as InetSocketAddress).address");
      }

      return var6;
   }

   public Request authenticate(Route var1, Response var2) throws IOException {
      Intrinsics.checkNotNullParameter(var2, "response");
      List var5 = var2.challenges();
      Request var6 = var2.request();
      HttpUrl var7 = var6.url();
      boolean var3;
      if (var2.code() == 407) {
         var3 = true;
      } else {
         var3 = false;
      }

      Proxy var12;
      if (var1 == null) {
         var12 = null;
      } else {
         var12 = var1.proxy();
      }

      Proxy var4 = var12;
      if (var12 == null) {
         var4 = Proxy.NO_PROXY;
      }

      Iterator var9 = var5.iterator();

      Challenge var8;
      PasswordAuthentication var18;
      String var20;
      do {
         do {
            if (!var9.hasNext()) {
               return null;
            }

            var8 = (Challenge)var9.next();
         } while(!StringsKt.equals("Basic", var8.scheme(), true));

         Dns var14;
         label53: {
            if (var1 != null) {
               Address var13 = var1.address();
               if (var13 != null) {
                  var14 = var13.dns();
                  break label53;
               }
            }

            var14 = null;
         }

         Dns var17 = var14;
         if (var14 == null) {
            var17 = this.defaultDns;
         }

         if (var3) {
            SocketAddress var15 = var4.address();
            Objects.requireNonNull(var15, "null cannot be cast to non-null type java.net.InetSocketAddress");
            InetSocketAddress var16 = (InetSocketAddress)var15;
            String var10 = var16.getHostName();
            Intrinsics.checkNotNullExpressionValue(var4, "proxy");
            var18 = java.net.Authenticator.requestPasswordAuthentication(var10, this.connectToInetAddress(var4, var7, var17), var16.getPort(), var7.scheme(), var8.realm(), var8.scheme(), var7.url(), RequestorType.PROXY);
         } else {
            var20 = var7.host();
            Intrinsics.checkNotNullExpressionValue(var4, "proxy");
            var18 = java.net.Authenticator.requestPasswordAuthentication(var20, this.connectToInetAddress(var4, var7, var17), var7.port(), var7.scheme(), var8.realm(), var8.scheme(), var7.url(), RequestorType.SERVER);
         }
      } while(var18 == null);

      String var11;
      if (var3) {
         var11 = "Proxy-Authorization";
      } else {
         var11 = "Authorization";
      }

      String var19 = var18.getUserName();
      Intrinsics.checkNotNullExpressionValue(var19, "auth.userName");
      char[] var21 = var18.getPassword();
      Intrinsics.checkNotNullExpressionValue(var21, "auth.password");
      var20 = Credentials.basic(var19, new String(var21), var8.charset());
      return var6.newBuilder().header(var11, var20).build();
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Type.values().length];
         var0[Type.DIRECT.ordinal()] = 1;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
