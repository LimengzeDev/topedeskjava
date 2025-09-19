package com.tpln.network;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Dns;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/tpln/network/OkHttpDns;", "Lokhttp3/Dns;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "httpDnsService", "Lcom/alibaba/sdk/android/httpdns/HttpDnsService;", "buildInitConfig", "Lcom/alibaba/sdk/android/httpdns/InitConfig;", "getHttpDnsService", "lookup", "", "Ljava/net/InetAddress;", "hostname", "", "resolveDomain", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class OkHttpDns implements Dns {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static volatile OkHttpDns instance;
   private HttpDnsService httpDnsService;

   // $FF: synthetic method
   public static int $r8$lambda$YV8fC__WLIQRJtw0d8Xzcez_iEM/* $FF was: $r8$lambda$YV8fC--WLIQRJtw0d8Xzcez-iEM*/(String var0, RequestIpType var1, int var2) {
      return buildInitConfig$lambda-0(var0, var1, var2);
   }

   private OkHttpDns(Context var1) {
      HttpDns.init("127873", this.buildInitConfig());
      this.httpDnsService = HttpDns.getService(var1, "127873", "a8747283c2a9116d716d3667f9a9658d");
      if (AppManagerKt.getDebugConfig()) {
         HttpDnsLog.enable(true);
      }

   }

   // $FF: synthetic method
   public OkHttpDns(Context var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private final InitConfig buildInitConfig() {
      InitConfig var1 = (new InitConfig.Builder()).setEnableHttps(true).setTimeout(2000).setEnableCacheIp(true).setEnableExpiredIp(true).configCacheTtlChanger(OkHttpDns$$ExternalSyntheticLambda0.INSTANCE).build();
      Intrinsics.checkNotNullExpressionValue(var1, "Builder()\n            //…nt配置\n            .build()");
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

   private final List<InetAddress> resolveDomain(String var1) {
      List var6 = (List)(new ArrayList());
      HttpDnsService var5 = this.httpDnsService;
      HTTPDNSResult var14;
      if (var5 != null) {
         var14 = var5.getHttpDnsResultForHostSync(var1, RequestIpType.auto);
      } else {
         var14 = null;
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("解析结果httpdnsResult=");
      var7.append(var14);
      Log.e("tp-network", var7.toString());
      if (var14 != null) {
         label67: {
            label72: {
               String[] var17;
               boolean var10001;
               try {
                  var17 = var14.getIps();
               } catch (Exception var13) {
                  var10001 = false;
                  break label72;
               }

               byte var3 = 0;
               int var2;
               int var4;
               InetAddress var18;
               if (var17 != null) {
                  String[] var8;
                  try {
                     var8 = var14.getIps();
                     Intrinsics.checkNotNullExpressionValue(var8, "httpdnsResult.ips");
                     var4 = var8.length;
                  } catch (Exception var12) {
                     var10001 = false;
                     break label72;
                  }

                  for(var2 = 0; var2 < var4; ++var2) {
                     try {
                        var18 = InetAddress.getByName(var8[var2]);
                        Intrinsics.checkNotNullExpressionValue(var18, "address");
                        var6.add(var18);
                     } catch (Exception var11) {
                        var10001 = false;
                        break label72;
                     }
                  }
               }

               String[] var15;
               try {
                  if (var14.getIpv6s() == null) {
                     break label67;
                  }

                  var15 = var14.getIpv6s();
                  Intrinsics.checkNotNullExpressionValue(var15, "httpdnsResult.ipv6s");
                  var4 = var15.length;
               } catch (Exception var10) {
                  var10001 = false;
                  break label72;
               }

               var2 = var3;

               while(true) {
                  if (var2 >= var4) {
                     break label67;
                  }

                  try {
                     var18 = InetAddress.getByName(var15[var2]);
                     Intrinsics.checkNotNullExpressionValue(var18, "address");
                     var6.add(var18);
                  } catch (Exception var9) {
                     var10001 = false;
                     break;
                  }

                  ++var2;
               }
            }

            L.dl("tp-network", "处理HttpDns结果出现异常");
         }
      }

      StringBuilder var16 = new StringBuilder();
      var16.append("inetAddresses=");
      var16.append(var6);
      L.dl("tp-network", var16.toString());
      if (((Collection)var6).isEmpty() ^ true) {
         return var6;
      } else {
         L.dl("tp-network", "阿里HttpDns服务解析未获取到有效IP，走本地解析");
         return Dns.SYSTEM.lookup(var1);
      }
   }

   public final HttpDnsService getHttpDnsService() {
      return this.httpDnsService;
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

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/network/OkHttpDns$Companion;", "", "()V", "instance", "Lcom/tpln/network/OkHttpDns;", "getInstance", "context", "Landroid/content/Context;", "network_release"},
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
