package com.bumptech.glide.integration.okhttp3.dns;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Dns;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/bumptech/glide/integration/okhttp3/dns/OkHttpDns;", "Lokhttp3/Dns;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "HTTP_DNS_APP_ID", "", "SECRET_KEY", "httpDnsService", "Lcom/alibaba/sdk/android/httpdns/HttpDnsService;", "buildInitConfig", "Lcom/alibaba/sdk/android/httpdns/InitConfig;", "getHttpDnsIP", "url", "Ljava/net/URL;", "count", "", "lookup", "", "Ljava/net/InetAddress;", "hostname", "resolveDomain", "Companion", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class OkHttpDns implements Dns {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static volatile OkHttpDns instance;
   private final String HTTP_DNS_APP_ID;
   private final String SECRET_KEY;
   private HttpDnsService httpDnsService;

   // $FF: synthetic method
   public static int $r8$lambda$X58S98pYEAZxOACatnD1sjmIF0g(String var0, RequestIpType var1, int var2) {
      return buildInitConfig$lambda-0(var0, var1, var2);
   }

   private OkHttpDns(Context var1) {
      this.HTTP_DNS_APP_ID = "127873";
      this.SECRET_KEY = "a8747283c2a9116d716d3667f9a9658d";
      HttpDns.init("127873", this.buildInitConfig());
      this.httpDnsService = HttpDns.getService(var1, "127873", "a8747283c2a9116d716d3667f9a9658d");
      HttpDnsLog.enable(true);
   }

   // $FF: synthetic method
   public OkHttpDns(Context var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private final InitConfig buildInitConfig() {
      InitConfig var1 = (new InitConfig.Builder()).setEnableHttps(true).setTimeout(2000).setEnableCacheIp(true).setEnableExpiredIp(true).configCacheTtlChanger(OkHttpDns$$ExternalSyntheticLambda0.INSTANCE).build();
      Intrinsics.checkNotNullExpressionValue(var1, "Builder()\n              …\n                .build()");
      return var1;
   }

   private static final int buildInitConfig$lambda_0/* $FF was: buildInitConfig$lambda-0*/(String var0, RequestIpType var1, int var2) {
      CharSequence var3 = (CharSequence)var0;
      if (!TextUtils.equals(var3, (CharSequence)"gateway.tope365.com") && !TextUtils.equals(var3, (CharSequence)"chin-gw.tope365.com") && !TextUtils.equals(var3, (CharSequence)"game.tope365.com") && !TextUtils.equals(var3, (CharSequence)"platform-gateway.tope365.com") && !TextUtils.equals(var3, (CharSequence)"prod-parent-personalcover.tope365.com") && !TextUtils.equals(var3, (CharSequence)"prod-new-student.tope365.com") && !TextUtils.equals(var3, (CharSequence)"prod-application-market.tope365.com")) {
         Intrinsics.checkNotNullExpressionValue(var0, "host");
         if (!StringsKt.startsWith$default(var0, "qa", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "dev", false, 2, (Object)null)) {
            var2 = var2 * 60 * 23;
         } else {
            var2 = var2 * 60 * 24;
         }
      } else {
         var2 = var2 * 60 * 12;
      }

      return var2;
   }

   public final String getHttpDnsIP(URL var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      if (HttpDnsCacheManager.getInstance().getCachedIp(var1.getHost()) != null) {
         return HttpDnsCacheManager.getInstance().getCachedIp(var1.getHost());
      } else {
         HttpDnsService var4 = this.httpDnsService;
         HttpDnsService var6 = null;
         HTTPDNSResult var5;
         if (var4 != null) {
            var5 = var4.getHttpDnsResultForHostSync(var1.getHost(), RequestIpType.auto);
         } else {
            var5 = null;
         }

         String var7 = var6;
         if (var5 != null) {
            var7 = var6;
            if (var5.getIps() != null) {
               String[] var8 = var5.getIps();
               Intrinsics.checkNotNullExpressionValue(var8, "httpdnsResult.ips");
               boolean var3;
               if (((Object[])var8).length == 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var7 = var6;
               if (var3 ^ true) {
                  var7 = var5.getIps()[0];
               }
            }
         }

         if (var7 != null) {
            HttpDnsCacheManager.getInstance().cacheHttpDnsIp(var1.getHost(), var7);
         }

         List var9 = (List)(new ArrayList((Collection)Arrays.asList(var1.getHost())));
         var6 = this.httpDnsService;
         if (var6 != null) {
            Intrinsics.checkNotNull(var6);
            var6.setPreResolveHosts(var9);
         }

         String var10 = var7;
         if (var7 == null) {
            var10 = var7;
            if (var2 < 3) {
               var10 = this.getHttpDnsIP(var1, var2 + 1);
            }
         }

         return var10;
      }
   }

   public List<InetAddress> lookup(String var1) {
      Intrinsics.checkNotNullParameter(var1, "hostname");

      List var2;
      List var4;
      try {
         var2 = this.resolveDomain(var1);
      } catch (Exception var3) {
         var4 = Dns.SYSTEM.lookup(var1);
         return var4;
      }

      var4 = var2;
      return var4;
   }

   public final List<InetAddress> resolveDomain(String var1) {
      Intrinsics.checkNotNullParameter(var1, "hostname");
      List var6 = (List)(new ArrayList());
      HttpDnsService var5 = this.httpDnsService;
      HTTPDNSResult var15;
      if (var5 != null) {
         var15 = var5.getHttpDnsResultForHostSync(var1, RequestIpType.auto);
      } else {
         var15 = null;
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("解析结果:httpDnsResult = ");
      var7.append(var15);
      Log.e("tp-glide", var7.toString());
      if (var15 != null) {
         label71: {
            label76: {
               boolean var10001;
               String[] var18;
               try {
                  var18 = var15.getIps();
               } catch (Exception var14) {
                  var10001 = false;
                  break label76;
               }

               byte var3 = 0;
               int var2;
               int var4;
               StringBuilder var8;
               if (var18 != null) {
                  try {
                     var18 = var15.getIps();
                     Intrinsics.checkNotNullExpressionValue(var18, "httpDnsResult.ips");
                     var4 = var18.length;
                  } catch (Exception var13) {
                     var10001 = false;
                     break label76;
                  }

                  for(var2 = 0; var2 < var4; ++var2) {
                     String var9 = var18[var2];

                     try {
                        var8 = new StringBuilder();
                        var8.append("解析结果:ipv4 = ");
                        var8.append(var9);
                        Log.e("tp-glide", var8.toString());
                        InetAddress var20 = InetAddress.getByName(var9);
                        Intrinsics.checkNotNullExpressionValue(var20, "address");
                        var6.add(var20);
                     } catch (Exception var12) {
                        var10001 = false;
                        break label76;
                     }
                  }
               }

               String[] var16;
               try {
                  if (var15.getIpv6s() == null) {
                     break label71;
                  }

                  var16 = var15.getIpv6s();
                  Intrinsics.checkNotNullExpressionValue(var16, "httpDnsResult.ipv6s");
                  var4 = var16.length;
               } catch (Exception var11) {
                  var10001 = false;
                  break label76;
               }

               var2 = var3;

               while(true) {
                  if (var2 >= var4) {
                     break label71;
                  }

                  String var19 = var16[var2];

                  try {
                     var8 = new StringBuilder();
                     var8.append("解析结果:ipv6 = ");
                     var8.append(var19);
                     Log.e("tp-glide", var8.toString());
                     InetAddress var21 = InetAddress.getByName(var19);
                     Intrinsics.checkNotNullExpressionValue(var21, "address");
                     var6.add(var21);
                  } catch (Exception var10) {
                     var10001 = false;
                     break;
                  }

                  ++var2;
               }
            }

            Log.d("tp-glide", "处理HttpDns结果出现异常");
         }
      }

      StringBuilder var17 = new StringBuilder();
      var17.append("inetAddresses=");
      var17.append(var6);
      Log.d("tp-glide", var17.toString());
      if (((Collection)var6).isEmpty() ^ true) {
         return var6;
      } else {
         Log.d("tp-glide", "阿里HttpDns服务解析未获取到有效IP，走本地解析");
         return Dns.SYSTEM.lookup(var1);
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/bumptech/glide/integration/okhttp3/dns/OkHttpDns$Companion;", "", "()V", "instance", "Lcom/bumptech/glide/integration/okhttp3/dns/OkHttpDns;", "getInstance", "context", "Landroid/content/Context;", "glide_release"},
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

      public final OkHttpDns getInstance(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         OkHttpDns var3 = OkHttpDns.instance;
         OkHttpDns var2 = var3;
         if (var3 == null) {
            synchronized(this){}

            Throwable var10000;
            label96: {
               boolean var10001;
               try {
                  var3 = OkHttpDns.instance;
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label96;
               }

               var2 = var3;
               if (var3 != null) {
                  return var2;
               }

               label85:
               try {
                  var2 = new OkHttpDns(var1, (DefaultConstructorMarker)null);
                  Companion var11 = OkHttpDns.Companion;
                  OkHttpDns.instance = var2;
                  return var2;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label85;
               }
            }

            Throwable var10 = var10000;
            throw var10;
         } else {
            return var2;
         }
      }
   }
}
