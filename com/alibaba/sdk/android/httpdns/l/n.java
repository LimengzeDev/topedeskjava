package com.alibaba.sdk.android.httpdns.l;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class n {
   private final com.alibaba.sdk.android.httpdns.f.a a;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final com.alibaba.sdk.android.httpdns.j.b a;
   private final e a;
   private final k a;
   private final m a;
   private boolean a = true;
   private final com.alibaba.sdk.android.httpdns.f.a b;

   public n(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.j.b var2, k var3, m var4, e var5, com.alibaba.sdk.android.httpdns.f.a var6) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
      this.a = var4;
      this.a = var5;
      this.a = var6;
      this.b = new com.alibaba.sdk.android.httpdns.f.a();
   }

   private HTTPDNSResult a(String var1) {
      if (this.a.b()) {
         if (HttpDnsLog.a()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("request host ");
            var4.append(var1);
            var4.append(" via local dns");
            HttpDnsLog.a(var4.toString());
         }

         UnknownHostException var10000;
         StringBuilder var18;
         label86: {
            InetAddress[] var8;
            boolean var10001;
            try {
               var8 = InetAddress.getAllByName(var1);
            } catch (UnknownHostException var14) {
               var10000 = var14;
               var10001 = false;
               break label86;
            }

            if (var8 == null) {
               return com.alibaba.sdk.android.httpdns.p.a.a;
            }

            int var3;
            ArrayList var6;
            ArrayList var7;
            try {
               if (var8.length <= 0) {
                  return com.alibaba.sdk.android.httpdns.p.a.a;
               }

               var6 = new ArrayList();
               var7 = new ArrayList();
               var3 = var8.length;
            } catch (UnknownHostException var13) {
               var10000 = var13;
               var10001 = false;
               break label86;
            }

            for(int var2 = 0; var2 < var3; ++var2) {
               InetAddress var15 = var8[var2];

               String var5;
               ArrayList var16;
               label88: {
                  label65: {
                     try {
                        if (!(var15 instanceof Inet4Address)) {
                           break label65;
                        }

                        var5 = var15.getHostAddress();
                     } catch (UnknownHostException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label86;
                     }

                     var16 = var6;
                     break label88;
                  }

                  try {
                     if (!(var15 instanceof Inet6Address)) {
                        continue;
                     }

                     var5 = var15.getHostAddress();
                  } catch (UnknownHostException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label86;
                  }

                  var16 = var7;
               }

               try {
                  var16.add(var5);
               } catch (UnknownHostException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label86;
               }
            }

            try {
               HTTPDNSResult var19 = new HTTPDNSResult(var1, (String[])var6.toArray(new String[0]), (String[])var7.toArray(new String[0]), (String)null, false, false, true);
               if (HttpDnsLog.a()) {
                  var18 = new StringBuilder();
                  var18.append("request host ");
                  var18.append(var1);
                  var18.append(" via local dns return ");
                  var18.append(var19);
                  HttpDnsLog.c(var18.toString());
               }

               return var19;
            } catch (UnknownHostException var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         UnknownHostException var17 = var10000;
         if (HttpDnsLog.a()) {
            var18 = new StringBuilder();
            var18.append("failed request host ");
            var18.append(var1);
            var18.append(" via local dns");
            HttpDnsLog.a(var18.toString(), var17);
         }
      }

      return com.alibaba.sdk.android.httpdns.p.a.a;
   }

   private com.alibaba.sdk.android.httpdns.i.b a(int var1, String var2, RequestIpType var3, boolean var4, com.alibaba.sdk.android.httpdns.a.a var5, long var6) {
      com.alibaba.sdk.android.httpdns.i.b var8 = new com.alibaba.sdk.android.httpdns.i.b(var6);
      var8.a(var3);
      var8.c(var2);
      var8.e(var1);
      byte var9;
      if (var5 == null) {
         var9 = 0;
      } else if (var4) {
         if (var5.a()) {
            var9 = 48;
         } else {
            var9 = 16;
         }
      } else {
         var9 = 32;
      }

      var8.d(var9);
      return var8;
   }

   private void a(com.alibaba.sdk.android.httpdns.i.b var1, com.alibaba.sdk.android.httpdns.a.a var2) {
      label14: {
         var1.a((int)(System.currentTimeMillis() - var1.a()));
         if (var2 != null) {
            var1.e(var2.a());
            var1.a(var2.a(), var2.b());
            if (!TextUtils.isEmpty(var1.b())) {
               var1.f(64);
               var1.c(200);
               break label14;
            }
         } else {
            var1.a((String[])null, (String[])null);
         }

         var1.c(204);
      }

      this.a.a().b((com.alibaba.sdk.android.httpdns.i.f)var1);
   }

   private void a(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (HttpDnsLog.a()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("async start request for ");
         var5.append(var1);
         var5.append(" ");
         var5.append(var2);
         HttpDnsLog.c(var5.toString());
      }

      if (this.a.a(var1, var2, var4)) {
         String var6 = this.a.d();
         this.a.a(var1, var2, var3, var4, new com.alibaba.sdk.android.httpdns.k.i<l>(this, var1, var2, var6, var4) {
            final RequestIpType a;
            final n a;
            final String a;
            final String b;
            final String c;

            {
               this.a = var1;
               this.a = var2;
               this.a = var3;
               this.b = var4;
               this.c = var5;
            }

            public void a(l var1) {
               if (HttpDnsLog.a()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("ip request for ");
                  var2.append(this.a);
                  var2.append(" ");
                  var2.append(this.a);
                  var2.append(" return ");
                  var2.append(var1.toString());
                  HttpDnsLog.c(var2.toString());
               }

               this.a.a.a(this.b, this.a, this.a, var1.a(), this.c, var1);
               RequestIpType var3 = this.a;
               if (var3 == RequestIpType.v4 || var3 == RequestIpType.both) {
                  this.a.a.a(this.a, var1.a(), new com.alibaba.sdk.android.httpdns.j.a(this) {
                     final <undefinedtype> a;

                     {
                        this.a = var1;
                     }

                     public void a(String var1, String[] var2) {
                        if (HttpDnsLog.a()) {
                           StringBuilder var3 = new StringBuilder();
                           var3.append("ip probe for ");
                           var3.append(var1);
                           var3.append(" ");
                           var3.append(this.a.a);
                           var3.append(" return ");
                           var3.append(CommonUtil.translateStringArray(var2));
                           HttpDnsLog.c(var3.toString());
                        }

                        this.a.a.a.a(var1, RequestIpType.v4, this.a.c, var2);
                     }
                  });
               }

               this.a.a.a(this.a, this.a, this.c);
            }

            public void a(Throwable var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("ip request for ");
               var2.append(this.a);
               var2.append(" fail");
               HttpDnsLog.b(var2.toString(), var1);
               if (var1 instanceof com.alibaba.sdk.android.httpdns.k.c && ((com.alibaba.sdk.android.httpdns.k.c)var1).a()) {
                  l var3 = l.a(this.a, 3600);
                  this.a.a.a(this.b, this.a, this.a, var3.a(), this.c, var3);
               }

               this.a.a.a(this.a, this.a, this.c);
            }
         });
      }

   }

   private void a(String var1, RequestIpType var2, Map<String, String> var3, String var4, HttpDnsCallback var5, com.alibaba.sdk.android.httpdns.i.b var6) {
      this.a.b().execute(new Runnable(this, var1, var2, var3, var4, var6, var5) {
         final HttpDnsCallback a;
         final RequestIpType a;
         final com.alibaba.sdk.android.httpdns.i.b a;
         final n a;
         final String a;
         final Map a;
         final String b;

         {
            this.a = var1;
            this.a = var2;
            this.a = var3;
            this.a = var4;
            this.b = var5;
            this.a = var6;
            this.a = var7;
         }

         public void run() {
            this.a.a(this.a, this.a, this.a, this.b);
            int var1 = this.a.a.a();
            StringBuilder var2;
            if (HttpDnsLog.a()) {
               var2 = new StringBuilder();
               var2.append("the httpDnsConfig timeout is: ");
               var2.append(var1);
               HttpDnsLog.a(var2.toString());
            }

            var1 = Math.min(var1, 5000);
            if (HttpDnsLog.a()) {
               var2 = new StringBuilder();
               var2.append("final timeout is: ");
               var2.append(var1);
               HttpDnsLog.a(var2.toString());
            }

            if (HttpDnsLog.a()) {
               HttpDnsLog.a("wait for request finish");
            }

            try {
               if (!this.a.a.a(this.a, this.a, this.b, (long)var1, TimeUnit.MILLISECONDS) && HttpDnsLog.a()) {
                  HttpDnsLog.a("lock await timeout finished");
               }
            } catch (InterruptedException var4) {
               HttpDnsLog.a(var4.getMessage(), var4);
            }

            com.alibaba.sdk.android.httpdns.a.a var5 = this.a.a.a(this.a, this.a, this.b);
            this.a.a(this.a, var5);
            if (var5 != null && !var5.a()) {
               if (HttpDnsLog.a()) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("request host ");
                  var3.append(this.a);
                  var3.append(" for ");
                  var3.append(this.a);
                  var3.append(" and return ");
                  var3.append(var5.toString());
                  var3.append(" after request");
                  HttpDnsLog.c(var3.toString());
               }

               if (this.a != null) {
                  if ((var5.a() == null || var5.a().length == 0) && (var5.b() == null || var5.b().length == 0) && this.a.a.b()) {
                     this.a.onHttpDnsCompleted(this.a.a(this.a));
                     return;
                  }

                  this.a.onHttpDnsCompleted(var5.a());
               }
            } else {
               if (HttpDnsLog.a()) {
                  var2 = new StringBuilder();
                  var2.append("request host ");
                  var2.append(this.a);
                  var2.append(" and return empty after request");
                  HttpDnsLog.c(var2.toString());
               }

               HttpDnsCallback var6 = this.a;
               if (var6 != null) {
                  var6.onHttpDnsCompleted(this.a.a(this.a));
               }
            }

         }
      });
   }

   private void a(String var1, RequestIpType var2, Map<String, String> var3, String var4, com.alibaba.sdk.android.httpdns.a.a var5) {
      long var7 = System.currentTimeMillis();
      if (HttpDnsLog.a()) {
         StringBuilder var11 = new StringBuilder();
         var11.append("sync start request for ");
         var11.append(var1);
         var11.append(" ");
         var11.append(var2);
         HttpDnsLog.c(var11.toString());
      }

      if (this.b.a(var1, var2, var4)) {
         String var20 = this.a.d();
         this.a.a(var1, var2, var3, var4, new com.alibaba.sdk.android.httpdns.k.i<l>(this, var1, var2, var20, var4) {
            final RequestIpType a;
            final n a;
            final String a;
            final String b;
            final String c;

            {
               this.a = var1;
               this.a = var2;
               this.a = var3;
               this.b = var4;
               this.c = var5;
            }

            public void a(l var1) {
               if (HttpDnsLog.a()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("ip request for ");
                  var2.append(this.a);
                  var2.append(" ");
                  var2.append(this.a);
                  var2.append(" return ");
                  var2.append(var1.toString());
                  HttpDnsLog.c(var2.toString());
               }

               this.a.a.a(this.b, this.a, this.a, var1.a(), this.c, var1);
               RequestIpType var3 = this.a;
               if (var3 == RequestIpType.v4 || var3 == RequestIpType.both) {
                  this.a.a.a(this.a, var1.a(), new com.alibaba.sdk.android.httpdns.j.a(this) {
                     final <undefinedtype> a;

                     {
                        this.a = var1;
                     }

                     public void a(String var1, String[] var2) {
                        if (HttpDnsLog.a()) {
                           StringBuilder var3 = new StringBuilder();
                           var3.append("ip probe for ");
                           var3.append(var1);
                           var3.append(" ");
                           var3.append(this.a.a);
                           var3.append(" return ");
                           var3.append(CommonUtil.translateStringArray(var2));
                           HttpDnsLog.c(var3.toString());
                        }

                        this.a.a.a.a(var1, RequestIpType.v4, this.a.c, var2);
                     }
                  });
               }

               this.a.b.a(this.a, this.a, this.c);
            }

            public void a(Throwable var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("ip request for ");
               var2.append(this.a);
               var2.append(" fail");
               HttpDnsLog.b(var2.toString(), var1);
               if (var1 instanceof com.alibaba.sdk.android.httpdns.k.c && ((com.alibaba.sdk.android.httpdns.k.c)var1).a()) {
                  l var3 = l.a(this.a, 3600);
                  this.a.a.a(this.b, this.a, this.a, var3.a(), this.c, var3);
               }

               this.a.b.a(this.a, this.a, this.c);
            }
         });
      }

      if (var5 == null || !this.a) {
         int var6 = this.a.a();
         StringBuilder var16;
         if (HttpDnsLog.a()) {
            var16 = new StringBuilder();
            var16.append("the httpDnsConfig timeout is: ");
            var16.append(var6);
            HttpDnsLog.a(var16.toString());
         }

         var6 = Math.min(var6, 5000);
         if (HttpDnsLog.a()) {
            var16 = new StringBuilder();
            var16.append("final timeout is: ");
            var16.append(var6);
            HttpDnsLog.a(var16.toString());
         }

         if (HttpDnsLog.a()) {
            HttpDnsLog.a("wait for request finish");
         }

         label53: {
            InterruptedException var17;
            label52: {
               long var9;
               TimeUnit var18;
               com.alibaba.sdk.android.httpdns.f.a var19;
               label51: {
                  InterruptedException var10000;
                  label70: {
                     boolean var10001;
                     try {
                        var19 = this.b;
                     } catch (InterruptedException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label70;
                     }

                     var9 = (long)var6;

                     try {
                        var18 = TimeUnit.MILLISECONDS;
                        break label51;
                     } catch (InterruptedException var13) {
                        var10000 = var13;
                        var10001 = false;
                     }
                  }

                  var17 = var10000;
                  break label52;
               }

               try {
                  if (!var19.a(var1, var2, var4, var9, var18) && HttpDnsLog.a()) {
                     HttpDnsLog.a("lock await timeout finished");
                  }
                  break label53;
               } catch (InterruptedException var12) {
                  var17 = var12;
               }
            }

            var17.printStackTrace();
         }

         this.b.a(var1, var2, var4);
         if (HttpDnsLog.a()) {
            StringBuilder var15 = new StringBuilder();
            var15.append("sync resolve time is: ");
            var15.append(System.currentTimeMillis() - var7);
            HttpDnsLog.a(var15.toString());
         }
      }

   }

   public HTTPDNSResult a(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      StringBuilder var14;
      if (this.a.a(var1)) {
         if (HttpDnsLog.a()) {
            var14 = new StringBuilder();
            var14.append("request host ");
            var14.append(var1);
            var14.append(", which is filtered");
            HttpDnsLog.a(var14.toString());
         }

         return this.a(var1);
      } else {
         long var7 = System.currentTimeMillis();
         StringBuilder var9;
         if (HttpDnsLog.a()) {
            var9 = new StringBuilder();
            var9.append("sync request host ");
            var9.append(var1);
            var9.append(" with type ");
            var9.append(var2);
            var9.append(" extras : ");
            var9.append(CommonUtil.toString(var3));
            var9.append(" cacheKey ");
            var9.append(var4);
            HttpDnsLog.a(var9.toString());
         }

         com.alibaba.sdk.android.httpdns.a.a var11 = this.a.a(var1, var2, var4);
         if (HttpDnsLog.a()) {
            var9 = new StringBuilder();
            var9.append("host ");
            var9.append(var1);
            var9.append(" result in cache is ");
            var9.append(CommonUtil.toString((Object)var11));
            HttpDnsLog.a(var9.toString());
         }

         if (var11 == null || var11.a() && !this.a) {
            if (var11 == null || var11.a()) {
               label169: {
                  RequestIpType var17;
                  label155: {
                     if (var2 == RequestIpType.both) {
                        m var10 = this.a;
                        var17 = RequestIpType.v4;
                        com.alibaba.sdk.android.httpdns.a.a var12 = var10.a(var1, var17, var4);
                        m var13 = this.a;
                        RequestIpType var18 = RequestIpType.v6;
                        com.alibaba.sdk.android.httpdns.a.a var19 = var13.a(var1, var18, var4);
                        boolean var6 = false;
                        boolean var5;
                        if (var12 != null && !var12.a()) {
                           var5 = false;
                        } else {
                           var5 = true;
                        }

                        if (var19 == null || var19.a()) {
                           var6 = true;
                        }

                        if (!var5 || !var6) {
                           if (!var5) {
                              if (!var6) {
                                 break label169;
                              }

                              var17 = var18;
                           }
                           break label155;
                        }
                     }

                     var17 = var2;
                  }

                  this.a(var1, var17, var3, var4, var11);
               }
            }

            com.alibaba.sdk.android.httpdns.i.b var15 = this.a(4, var1, var2, false, var11, var7);
            com.alibaba.sdk.android.httpdns.a.a var16 = this.a.a(var1, var2, var4);
            if (var16 != null && (!var16.a() || this.a)) {
               if (HttpDnsLog.a()) {
                  var9 = new StringBuilder();
                  var9.append("request host ");
                  var9.append(var1);
                  var9.append(" for ");
                  var9.append(var2);
                  var9.append(" and return ");
                  var9.append(var16.toString());
                  var9.append(" after request");
                  HttpDnsLog.c(var9.toString());
               }

               if ((var16.a() == null || var16.a().length == 0) && (var16.b() == null || var16.b().length == 0) && this.a.b()) {
                  return this.a(var1);
               } else {
                  this.a(var15, var16);
                  return var16.a();
               }
            } else {
               if (HttpDnsLog.a()) {
                  var14 = new StringBuilder();
                  var14.append("request host ");
                  var14.append(var1);
                  var14.append(" and return empty after request");
                  HttpDnsLog.c(var14.toString());
               }

               this.a((com.alibaba.sdk.android.httpdns.i.b)var15, (com.alibaba.sdk.android.httpdns.a.a)null);
               return this.a(var1);
            }
         } else {
            if (HttpDnsLog.a()) {
               var9 = new StringBuilder();
               var9.append("request host ");
               var9.append(var1);
               var9.append(" for ");
               var9.append(var2);
               var9.append(" and return ");
               var9.append(var11.toString());
               var9.append(" immediately");
               HttpDnsLog.c(var9.toString());
            }

            if (var11.a()) {
               this.a(var1, var2, var3, var4);
            }

            if ((var11.a() == null || var11.a().length == 0) && (var11.b() == null || var11.b().length == 0) && this.a.b()) {
               return this.a(var1);
            } else {
               this.a(this.a(4, var1, var2, true, var11, var7), var11);
               return var11.a();
            }
         }
      }
   }

   public void a(String var1, RequestIpType var2, Map<String, String> var3, String var4, HttpDnsCallback var5) {
      if (this.a.a(var1)) {
         if (HttpDnsLog.a()) {
            StringBuilder var15 = new StringBuilder();
            var15.append("request host ");
            var15.append(var1);
            var15.append(", which is filtered");
            HttpDnsLog.a(var15.toString());
         }

         if (var5 != null) {
            if (this.a.b()) {
               this.a.b().execute(new Runnable(this, var5, var1) {
                  final HttpDnsCallback a;
                  final n a;
                  final String a;

                  {
                     this.a = var1;
                     this.a = var2;
                     this.a = var3;
                  }

                  public void run() {
                     this.a.onHttpDnsCompleted(this.a.a(this.a));
                  }
               });
            } else {
               var5.onHttpDnsCompleted(com.alibaba.sdk.android.httpdns.p.a.a);
            }
         }

      } else {
         long var8 = System.currentTimeMillis();
         if (HttpDnsLog.a()) {
            StringBuilder var10 = new StringBuilder();
            var10.append("async request host ");
            var10.append(var1);
            var10.append(" with type ");
            var10.append(var2);
            var10.append(" extras : ");
            var10.append(CommonUtil.toString(var3));
            var10.append(" cacheKey ");
            var10.append(var4);
            HttpDnsLog.a(var10.toString());
         }

         com.alibaba.sdk.android.httpdns.a.a var16 = this.a.a(var1, var2, var4);
         StringBuilder var11;
         if (HttpDnsLog.a()) {
            var11 = new StringBuilder();
            var11.append("host ");
            var11.append(var1);
            var11.append(" result in cache is ");
            var11.append(CommonUtil.toString((Object)var16));
            HttpDnsLog.a(var11.toString());
         }

         if (var16 == null || var16.a() && !this.a) {
            com.alibaba.sdk.android.httpdns.i.b var12 = this.a(8, var1, var2, false, var16, var8);
            if (var2 == RequestIpType.both) {
               m var18 = this.a;
               RequestIpType var17 = RequestIpType.v4;
               com.alibaba.sdk.android.httpdns.a.a var13 = var18.a(var1, var17, var4);
               m var14 = this.a;
               RequestIpType var19 = RequestIpType.v6;
               com.alibaba.sdk.android.httpdns.a.a var20 = var14.a(var1, var19, var4);
               boolean var7 = false;
               boolean var6;
               if (var13 != null && !var13.a()) {
                  var6 = false;
               } else {
                  var6 = true;
               }

               if (var20 == null || var20.a()) {
                  var7 = true;
               }

               if (!var6 || !var7) {
                  if (var6) {
                     var2 = var17;
                  } else {
                     if (!var7) {
                        return;
                     }

                     var2 = var19;
                  }
               }
            }

            this.a(var1, var2, var3, var4, var5, var12);
         } else {
            if (HttpDnsLog.a()) {
               var11 = new StringBuilder();
               var11.append("request host ");
               var11.append(var1);
               var11.append(" for ");
               var11.append(var2);
               var11.append(" and return ");
               var11.append(var16.toString());
               var11.append(" immediately");
               HttpDnsLog.c(var11.toString());
            }

            if (var16.a()) {
               this.a(var1, var2, var3, var4);
            }

            if ((var16.a() == null || var16.a().length == 0) && (var16.b() == null || var16.b().length == 0) && this.a.b()) {
               this.a.b().execute(new Runnable(this, var5, var1) {
                  final HttpDnsCallback a;
                  final n a;
                  final String a;

                  {
                     this.a = var1;
                     this.a = var2;
                     this.a = var3;
                  }

                  public void run() {
                     this.a.onHttpDnsCompleted(this.a.a(this.a));
                  }
               });
            } else {
               this.a(this.a(8, var1, var2, true, var16, var8), var16);
               if (var5 != null) {
                  var5.onHttpDnsCompleted(var16.a());
               }

            }
         }
      }
   }

   public void a(boolean var1) {
      this.a = var1;
   }

   public HTTPDNSResult b(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      if (this.a.a(var1)) {
         if (HttpDnsLog.a()) {
            StringBuilder var14 = new StringBuilder();
            var14.append("request host ");
            var14.append(var1);
            var14.append(", which is filtered");
            HttpDnsLog.a(var14.toString());
         }

         return com.alibaba.sdk.android.httpdns.p.a.a;
      } else {
         long var7 = System.currentTimeMillis();
         if (HttpDnsLog.a()) {
            StringBuilder var9 = new StringBuilder();
            var9.append("sync non blocking request host ");
            var9.append(var1);
            var9.append(" with type ");
            var9.append(var2);
            var9.append(" extras : ");
            var9.append(CommonUtil.toString(var3));
            var9.append(" cacheKey ");
            var9.append(var4);
            HttpDnsLog.a(var9.toString());
         }

         com.alibaba.sdk.android.httpdns.a.a var16 = this.a.a(var1, var2, var4);
         if (HttpDnsLog.a()) {
            StringBuilder var10 = new StringBuilder();
            var10.append("host ");
            var10.append(var1);
            var10.append(" result is ");
            var10.append(CommonUtil.toString((Object)var16));
            HttpDnsLog.a(var10.toString());
         }

         if (var16 == null || var16.a()) {
            label92: {
               if (var2 == RequestIpType.both) {
                  m var11 = this.a;
                  RequestIpType var17 = RequestIpType.v4;
                  com.alibaba.sdk.android.httpdns.a.a var18 = var11.a(var1, var17, var4);
                  m var13 = this.a;
                  RequestIpType var12 = RequestIpType.v6;
                  com.alibaba.sdk.android.httpdns.a.a var19 = var13.a(var1, var12, var4);
                  boolean var6 = false;
                  boolean var5;
                  if (var18 != null && !var18.a()) {
                     var5 = false;
                  } else {
                     var5 = true;
                  }

                  if (var19 == null || var19.a()) {
                     var6 = true;
                  }

                  if (!var5 || !var6) {
                     if (var5) {
                        this.a(var1, var17, var3, var4);
                     } else if (var6) {
                        this.a(var1, var12, var3, var4);
                     }
                     break label92;
                  }
               }

               this.a(var1, var2, var3, var4);
            }
         }

         StringBuilder var15;
         if (var16 == null || var16.a() && !this.a) {
            if (HttpDnsLog.a()) {
               var15 = new StringBuilder();
               var15.append("request host ");
               var15.append(var1);
               var15.append(" and return empty immediately");
               HttpDnsLog.c(var15.toString());
            }

            this.a((com.alibaba.sdk.android.httpdns.i.b)this.a(12, var1, var2, false, var16, var7), (com.alibaba.sdk.android.httpdns.a.a)null);
            return com.alibaba.sdk.android.httpdns.p.a.a;
         } else {
            if (HttpDnsLog.a()) {
               var15 = new StringBuilder();
               var15.append("request host ");
               var15.append(var1);
               var15.append(" for ");
               var15.append(var2);
               var15.append(" and return ");
               var15.append(var16.toString());
               var15.append(" immediately");
               HttpDnsLog.c(var15.toString());
            }

            this.a(this.a(12, var1, var2, true, var16, var7), var16);
            return var16.a();
         }
      }
   }
}
