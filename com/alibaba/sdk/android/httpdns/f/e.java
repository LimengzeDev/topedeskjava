package com.alibaba.sdk.android.httpdns.f;

import android.content.Context;
import android.os.Looper;
import com.alibaba.sdk.android.crashdefend.CrashDefendApi;
import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.SyncService;
import com.alibaba.sdk.android.httpdns.l.k;
import com.alibaba.sdk.android.httpdns.l.m;
import com.alibaba.sdk.android.httpdns.l.n;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class e implements HttpDnsService, com.alibaba.sdk.android.httpdns.m.d.b, com.alibaba.sdk.android.httpdns.g.a.c, SyncService {
   public static Context a;
   protected b a;
   private h a;
   protected com.alibaba.sdk.android.httpdns.j.b a;
   protected com.alibaba.sdk.android.httpdns.l.c a;
   private com.alibaba.sdk.android.httpdns.l.e a;
   protected k a;
   private m a;
   protected n a;
   protected com.alibaba.sdk.android.httpdns.m.d a;
   protected com.alibaba.sdk.android.httpdns.n.b a;
   private boolean a = true;
   private boolean b = false;

   public e(Context var1, String var2, String var3) {
      try {
         a = var1;
         b var4 = new b(var1, var2, var3);
         this.a = var4;
         com.alibaba.sdk.android.httpdns.l.e var12 = new com.alibaba.sdk.android.httpdns.l.e();
         this.a = var12;
         h var14 = new h(var3);
         this.a = var14;
         com.alibaba.sdk.android.httpdns.j.b var10 = new com.alibaba.sdk.android.httpdns.j.b(this.a);
         this.a = var10;
         com.alibaba.sdk.android.httpdns.n.b var11 = new com.alibaba.sdk.android.httpdns.n.b(this.a);
         this.a = var11;
         var4 = this.a;
         var10 = this.a;
         com.alibaba.sdk.android.httpdns.b.b var5 = new com.alibaba.sdk.android.httpdns.b.b(this.a.a(), this.a.b());
         com.alibaba.sdk.android.httpdns.l.h var6 = new com.alibaba.sdk.android.httpdns.l.h();
         m var7 = new m(var4, var10, var5, var6);
         this.a = var7;
         com.alibaba.sdk.android.httpdns.m.d var13 = new com.alibaba.sdk.android.httpdns.m.d(this.a, this);
         this.a = var13;
         k var16 = new k(this.a, var13, this.a);
         this.a = var16;
         a var15 = new a();
         n var17 = new n(this.a, this.a, this.a, this.a, this.a, var15);
         this.a = var17;
         com.alibaba.sdk.android.httpdns.l.c var18 = new com.alibaba.sdk.android.httpdns.l.c(this.a, this.a, this.a, this.a, this.a, var15);
         this.a = var18;
         this.a.a((HttpDnsSettings.NetworkDetector)HttpDnsNetworkDetector.getInstance());
         this.a();
         this.c(var2);
         if (this.b) {
            this.a(var1, this.a);
         }

         if (!this.a.c()) {
            HttpDnsLog.d("init fail, crash defend");
            return;
         }

         com.alibaba.sdk.android.httpdns.g.a.a().a(var1);
         com.alibaba.sdk.android.httpdns.g.a.a().a((com.alibaba.sdk.android.httpdns.g.a.c)this);
         this.b(var1, var2);
         this.a.a((com.alibaba.sdk.android.httpdns.c.b)this.a.a());
         this.a(var1, var2);
         if (HttpDnsLog.a()) {
            StringBuilder var9 = new StringBuilder();
            var9.append("httpdns service is init ");
            var9.append(var2);
            HttpDnsLog.a(var9.toString());
         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }

   }

   private RequestIpType a(HttpDnsSettings.NetworkDetector var1, RequestIpType var2) {
      if (var2 == RequestIpType.auto) {
         if (var1 != null) {
            return null.a[var1.getNetType(this.a.a()).ordinal()] != 1 ? RequestIpType.both : RequestIpType.v4;
         } else {
            return RequestIpType.both;
         }
      } else {
         return var2;
      }
   }

   private void b(Context var1, String var2) {
      byte var3;
      com.alibaba.sdk.android.httpdns.m.d var6;
      if (this.a.a().a()) {
         var6 = this.a;
         var3 = 3;
      } else {
         InitConfig var4 = InitConfig.getInitConfig(var2);
         String var7;
         if (var4 != null) {
            var7 = CommonUtil.fixRegion(var4.getRegion());
         } else {
            var7 = "";
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("httpdns_config_");
         var5.append(var2);
         if (CommonUtil.regionEquals(var1.getSharedPreferences(var5.toString(), 0).getString("server_region", ""), var7)) {
            return;
         }

         var6 = this.a;
         var3 = 2;
      }

      var6.a(var3);
   }

   private void c(String var1) {
      InitConfig var2 = InitConfig.getInitConfig(var1);
      if (var2 != null) {
         this.a.a(var2.getTimeout());
         this.a.a(var2.isEnableHttps());
         this.a.a(var2.getBizTags());
         this.a.b(var2.isEnableDegradationLocalDns());
         this.a.a(var2.isEnableExpiredIp());
         if (var2.getIPRankingList() != null) {
            this.a.a(var2.getIPRankingList());
         }

         this.a.a(var2.getHostListWithFixedIp());
         this.a.a(var2.isEnableCacheIp(), var2.getExpiredThresholdMillis());
         this.a.a(var2.getCacheTtlChanger());
         this.a = var2.isResolveAfterNetworkChange();
         if (var2.getDegradationFilter() != null) {
            this.a.a(var2.getDegradationFilter());
         }

         if (var2.getNotUseHttpDnsFilter() != null) {
            this.a.a(var2.getNotUseHttpDnsFilter());
         }

         this.a.a().a(var2.isEnableObservable());
         this.b = var2.isEnableCrashDefend();
         this.a.a(var2.getSdnsGlobalParams());
      }

   }

   protected void a() {
   }

   protected void a(Context var1, b var2) {
      CrashDefendApi.registerCrashDefendSdk(var1, "httpdns", "2.5.0", 2, 7, new CrashDefendCallback(this, var2) {
         final b a;
         final e a;

         {
            this.a = var1;
            this.a = var2;
         }

         public void onSdkClosed(int var1) {
            this.a.a(true);
            HttpDnsLog.b("sdk will not run any more");
         }

         public void onSdkStart(int var1, int var2, int var3) {
            this.a.a(false);
         }

         public void onSdkStop(int var1, int var2, int var3, long var4) {
            this.a.a(true);
            HttpDnsLog.d("sdk is not safe to run");
         }
      });
   }

   protected void a(Context var1, String var2) {
   }

   public void a(String var1) {
      if (this.a.c()) {
         try {
            ExecutorService var4 = this.a.c();
            Runnable var2 = new Runnable(this) {
               final e a;

               {
                  this.a = var1;
               }

               public void run() {
                  HashMap var4 = this.a.a.a();
                  if (HttpDnsLog.a()) {
                     HttpDnsLog.a("network change, clean record");
                  }

                  this.a.a.c();
                  if (this.a.a && this.a.a.c()) {
                     ArrayList var1 = new ArrayList();
                     ArrayList var3 = new ArrayList();
                     ArrayList var2 = new ArrayList();
                     Iterator var8 = var4.entrySet().iterator();

                     while(var8.hasNext()) {
                        Map.Entry var7 = (Map.Entry)var8.next();
                        if (var7.getValue() == RequestIpType.v4) {
                           var1.add((String)var7.getKey());
                        } else {
                           Object var5 = var7.getValue();
                           RequestIpType var6 = RequestIpType.v6;
                           String var9 = (String)var7.getKey();
                           if (var5 == var6) {
                              var3.add(var9);
                           } else {
                              var2.add(var9);
                           }
                        }
                     }

                     if (var1.size() > 0) {
                        this.a.a.a((List)var1, RequestIpType.v4);
                     }

                     if (var3.size() > 0) {
                        this.a.a.a((List)var3, RequestIpType.v6);
                     }

                     if (var2.size() > 0) {
                        this.a.a.a((List)var2, RequestIpType.both);
                     }

                     if ((var1.size() > 0 || var3.size() > 0 || var2.size() > 0) && HttpDnsLog.a()) {
                        HttpDnsLog.a("network change, resolve hosts");
                     }
                  }

               }
            };
            var4.execute(var2);
            this.a.a((com.alibaba.sdk.android.httpdns.c.b)this.a.a());
         } catch (Exception var3) {
         }

      }
   }

   public void a(boolean var1) {
      if (this.a.c()) {
         if (var1) {
            this.a.b();
         }

         this.a.a();
         this.a.a((com.alibaba.sdk.android.httpdns.c.b)this.a.a());
      }
   }

   public void b(String var1) {
      if (this.a.c()) {
         if (var1 == null || var1.equals("")) {
            HttpDnsLog.b("set empty secret!?");
         }

         this.a.a(var1);
      }
   }

   public void cleanHostCache(ArrayList<String> var1) {
      com.alibaba.sdk.android.httpdns.i.c var2 = new com.alibaba.sdk.android.httpdns.i.c();
      if (var1 != null && var1.size() != 0) {
         var2.d(2);
         this.a.a(var1);
      } else {
         this.a.a();
         var2.d(1);
      }

      var2.c(200);
      var2.a((int)(System.currentTimeMillis() - var2.a()));
      this.a.a().b((com.alibaba.sdk.android.httpdns.i.f)var2);
   }

   public HTTPDNSResult getAllByHostAsync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            return this.a.b(var1, RequestIpType.both, (Map)null, (String)null);
         }
      }
   }

   public HTTPDNSResult getByHost(String var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var3.append("host is invalid. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var3 = new StringBuilder();
            var3.append("host is ip. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            if (Looper.getMainLooper() == Looper.myLooper()) {
               if (HttpDnsLog.a()) {
                  HttpDnsLog.a("request in main thread, use async request");
               }

               return this.a.b(var1, var2, (Map)null, (String)null);
            } else {
               return this.a.a(var1, var2, (Map)null, (String)null);
            }
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            return this.a.b(var1, RequestIpType.both, (Map)null, (String)null);
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var3.append("host is invalid. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var3 = new StringBuilder();
            var3.append("host is ip. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, (Map)null, (String)null);
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var5;
         if (!CommonUtil.isAHost(var1)) {
            var5 = new StringBuilder();
            var5.append("host is invalid. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var5 = new StringBuilder();
            var5.append("host is ip. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, var3, var4);
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, Map<String, String> var2, String var3) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var4;
         if (!CommonUtil.isAHost(var1)) {
            var4 = new StringBuilder();
            var4.append("host is invalid. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var4 = new StringBuilder();
            var4.append("host is ip. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            return this.a.b(var1, RequestIpType.v4, var2, var3);
         }
      }
   }

   public void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, HttpDnsCallback var3) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         if (var3 != null) {
            var3.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
         }

      } else {
         StringBuilder var4;
         if (!CommonUtil.isAHost(var1)) {
            var4 = new StringBuilder();
            var4.append("host is invalid. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            if (var3 != null) {
               var3.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
            }

         } else if (CommonUtil.isAnIP(var1)) {
            var4 = new StringBuilder();
            var4.append("host is ip. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            if (var3 != null) {
               var3.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
            }

         } else {
            var2 = this.a(this.a.a(), var2);
            this.a.a((String)var1, (RequestIpType)var2, (Map)null, (String)null, (HttpDnsCallback)var3);
         }
      }
   }

   public void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4, HttpDnsCallback var5) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         if (var5 != null) {
            var5.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
         }

      } else {
         StringBuilder var6;
         if (!CommonUtil.isAHost(var1)) {
            var6 = new StringBuilder();
            var6.append("host is invalid. ");
            var6.append(var1);
            HttpDnsLog.c(var6.toString());
            if (var5 != null) {
               var5.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
            }

         } else if (CommonUtil.isAnIP(var1)) {
            var6 = new StringBuilder();
            var6.append("host is ip. ");
            var6.append(var1);
            HttpDnsLog.c(var6.toString());
            if (var5 != null) {
               var5.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
            }

         } else {
            var2 = this.a(this.a.a(), var2);
            this.a.a(var1, var2, var3, var4, var5);
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var3.append("host is invalid. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var3 = new StringBuilder();
            var3.append("host is ip. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            if (Looper.getMainLooper() == Looper.myLooper()) {
               if (HttpDnsLog.a()) {
                  HttpDnsLog.a("request in main thread, use async request");
               }

               return this.a.b(var1, var2, (Map)null, (String)null);
            } else {
               return this.a.a(var1, var2, (Map)null, (String)null);
            }
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var5;
         if (!CommonUtil.isAHost(var1)) {
            var5 = new StringBuilder();
            var5.append("host is invalid. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var5 = new StringBuilder();
            var5.append("host is ip. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            if (Looper.getMainLooper() == Looper.myLooper()) {
               if (HttpDnsLog.a()) {
                  HttpDnsLog.a("request in main thread, use async request");
               }

               return this.a.b(var1, var2, (Map)null, (String)null);
            } else {
               return this.a.a(var1, var2, var3, var4);
            }
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var3.append("host is invalid. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var3 = new StringBuilder();
            var3.append("host is ip. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, (Map)null, (String)null);
         }
      }
   }

   public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var5;
         if (!CommonUtil.isAHost(var1)) {
            var5 = new StringBuilder();
            var5.append("host is invalid. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var5 = new StringBuilder();
            var5.append("host is ip. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, var3, var4);
         }
      }
   }

   public String getIPv4ForHostAsync(String var1) {
      if (!this.a.c()) {
         var1 = "service is disabled";
      } else {
         StringBuilder var2;
         String var3;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var3 = "host is invalid. ";
         } else {
            if (!CommonUtil.isAnIP(var1)) {
               String[] var4 = this.getIPv4ListForHostAsync(var1);
               if (var4 != null && var4.length != 0) {
                  return var4[0];
               }

               return null;
            }

            var2 = new StringBuilder();
            var3 = "host is ip. ";
         }

         var2.append(var3);
         var2.append(var1);
         var1 = var2.toString();
      }

      HttpDnsLog.c(var1);
      return null;
   }

   public String[] getIPv4ListForHostAsync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return new String[0];
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else {
            return this.a.b(var1, RequestIpType.v4, (Map)null, (String)null).getIps();
         }
      }
   }

   public String getIPv6ByHostAsync(String var1) {
      if (!this.a.c()) {
         var1 = "service is disabled";
      } else {
         StringBuilder var2;
         String var3;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var3 = "host is invalid. ";
         } else {
            if (!CommonUtil.isAnIP(var1)) {
               String[] var4 = this.getIPv6sByHostAsync(var1);
               if (var4 != null && var4.length != 0) {
                  return var4[0];
               }

               return null;
            }

            var2 = new StringBuilder();
            var3 = "host is ip. ";
         }

         var2.append(var3);
         var2.append(var1);
         var1 = var2.toString();
      }

      HttpDnsLog.c(var1);
      return null;
   }

   public String getIPv6ForHostAsync(String var1) {
      if (!this.a.c()) {
         var1 = "service is disabled";
      } else {
         StringBuilder var2;
         String var3;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var3 = "host is invalid. ";
         } else {
            if (!CommonUtil.isAnIP(var1)) {
               String[] var4 = this.getIPv6sByHostAsync(var1);
               if (var4 != null && var4.length != 0) {
                  return var4[0];
               }

               return null;
            }

            var2 = new StringBuilder();
            var3 = "host is ip. ";
         }

         var2.append(var3);
         var2.append(var1);
         var1 = var2.toString();
      }

      HttpDnsLog.c(var1);
      return null;
   }

   public String[] getIPv6ListForHostASync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return new String[0];
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else {
            return this.a.b(var1, RequestIpType.v6, (Map)null, (String)null).getIpv6s();
         }
      }
   }

   public String[] getIPv6sByHostAsync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return new String[0];
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else {
            return this.a.b(var1, RequestIpType.v6, (Map)null, (String)null).getIpv6s();
         }
      }
   }

   public String getIpByHostAsync(String var1) {
      if (!this.a.c()) {
         var1 = "service is disabled";
      } else {
         String var2;
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var2 = "host is invalid. ";
         } else {
            if (!CommonUtil.isAnIP(var1)) {
               String[] var4 = this.getIPv4ListForHostAsync(var1);
               if (var4 != null && var4.length != 0) {
                  return var4[0];
               }

               return null;
            }

            var3 = new StringBuilder();
            var2 = "host is ip. ";
         }

         var3.append(var2);
         var3.append(var1);
         var1 = var3.toString();
      }

      HttpDnsLog.c(var1);
      return null;
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var3;
         if (!CommonUtil.isAHost(var1)) {
            var3 = new StringBuilder();
            var3.append("host is invalid. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var3 = new StringBuilder();
            var3.append("host is ip. ");
            var3.append(var1);
            HttpDnsLog.c(var3.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, (Map)null, (String)null);
         }
      }
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var5;
         if (!CommonUtil.isAHost(var1)) {
            var5 = new StringBuilder();
            var5.append("host is invalid. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var5 = new StringBuilder();
            var5.append("host is ip. ");
            var5.append(var1);
            HttpDnsLog.c(var5.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            var2 = this.a(this.a.a(), var2);
            return this.a.b(var1, var2, var3, var4);
         }
      }
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, Map<String, String> var2, String var3) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         StringBuilder var4;
         if (!CommonUtil.isAHost(var1)) {
            var4 = new StringBuilder();
            var4.append("host is invalid. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else if (CommonUtil.isAnIP(var1)) {
            var4 = new StringBuilder();
            var4.append("host is ip. ");
            var4.append(var1);
            HttpDnsLog.c(var4.toString());
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            return this.a.b(var1, RequestIpType.v4, var2, var3);
         }
      }
   }

   public String[] getIpsByHostAsync(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
         return new String[0];
      } else {
         StringBuilder var2;
         if (!CommonUtil.isAHost(var1)) {
            var2 = new StringBuilder();
            var2.append("host is invalid. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else if (CommonUtil.isAnIP(var1)) {
            var2 = new StringBuilder();
            var2.append("host is ip. ");
            var2.append(var1);
            HttpDnsLog.c(var2.toString());
            return new String[0];
         } else {
            return this.a.b(var1, RequestIpType.v4, (Map)null, (String)null).getIps();
         }
      }
   }

   public String getSessionId() {
      return com.alibaba.sdk.android.httpdns.o.a.a().a();
   }

   public void setAuthCurrentTime(long var1) {
      if (this.a.c()) {
         this.a.a(var1);
      }
   }

   public void setPreResolveHosts(List<String> var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
      } else if (var1 != null && var1.size() != 0) {
         this.setPreResolveHosts(var1, RequestIpType.v4);
      } else {
         HttpDnsLog.c("setPreResolveHosts empty list");
      }
   }

   public void setPreResolveHosts(List<String> var1, RequestIpType var2) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
      } else if (var1 != null && var1.size() != 0) {
         var2 = this.a(this.a.a(), var2);
         this.a.a(var1, var2);
      } else {
         HttpDnsLog.c("setPreResolveHosts empty list");
      }
   }

   public void setRegion(Region var1) {
      String var2;
      if (var1 == null) {
         var2 = "";
      } else {
         var2 = var1.getRegion();
      }

      this.setRegion(var2);
   }

   public void setRegion(String var1) {
      if (!this.a.c()) {
         HttpDnsLog.c("service is disabled");
      } else {
         var1 = CommonUtil.fixRegion(var1);
         if (CommonUtil.regionEquals(this.a.d(), var1) && !this.a.a()) {
            if (HttpDnsLog.a()) {
               StringBuilder var2 = new StringBuilder();
               var2.append("region ");
               var2.append(var1);
               var2.append(" is same, do not update serverIps");
               HttpDnsLog.a(var2.toString());
            }

         } else {
            if (this.a.a(var1)) {
               this.a.b();
               this.a.a((com.alibaba.sdk.android.httpdns.c.b)this.a.a());
            }

            this.a.a(var1, 2);
         }
      }
   }
}
