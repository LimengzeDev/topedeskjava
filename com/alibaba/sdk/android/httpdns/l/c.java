package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class c {
   private final com.alibaba.sdk.android.httpdns.f.a a;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final com.alibaba.sdk.android.httpdns.j.b a;
   private final e a;
   private final k a;
   private final m a;

   public c(com.alibaba.sdk.android.httpdns.f.b var1, m var2, k var3, com.alibaba.sdk.android.httpdns.j.b var4, e var5, com.alibaba.sdk.android.httpdns.f.a var6) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
      this.a = var4;
      this.a = var5;
      this.a = var6;
   }

   private void a(ArrayList<String> var1, RequestIpType var2) {
      if (var1 != null && var1.size() != 0) {
         ArrayList var5 = new ArrayList(var1);
         int var4 = (var1.size() + 5 - 1) / 5;

         for(int var3 = 0; var3 < var4; ++var3) {
            var1 = new ArrayList();

            String var6;
            while(var1.size() < 5 && var5.size() > 0) {
               var6 = (String)var5.remove(0);
               if (this.a.a(var6, var2, (String)null)) {
                  var1.add(var6);
               } else if (HttpDnsLog.a()) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("resolve ignore host as already interpret ");
                  var7.append(var6);
                  HttpDnsLog.a(var7.toString());
               }
            }

            if (var1.size() > 0) {
               if (HttpDnsLog.a()) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("resolve host ");
                  var8.append(var1.toString());
                  var8.append(" ");
                  var8.append(var2);
                  HttpDnsLog.c(var8.toString());
               }

               var6 = this.a.d();
               this.a.a(var1, var2, new com.alibaba.sdk.android.httpdns.k.i<a>(this, var1, var2, var6) {
                  final RequestIpType a;
                  final c a;
                  final String a;
                  final ArrayList a;

                  {
                     this.a = var1;
                     this.a = var2;
                     this.a = var3;
                     this.a = var4;
                  }

                  public void a(a var1) {
                     if (HttpDnsLog.a()) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("resolve hosts for ");
                        var2.append(this.a.toString());
                        var2.append(" ");
                        var2.append(this.a);
                        var2.append(" return ");
                        var2.append(var1.toString());
                        HttpDnsLog.a(var2.toString());
                     }

                     this.a.a.a(this.a, this.a, var1);
                     RequestIpType var5 = this.a;
                     Iterator var6;
                     if (var5 == RequestIpType.v4 || var5 == RequestIpType.both) {
                        var6 = var1.a().iterator();

                        while(var6.hasNext()) {
                           a.a var3 = (a.a)var6.next();
                           if (var3.a() == RequestIpType.v4) {
                              this.a.a.a(var3.a(), var3.a(), new com.alibaba.sdk.android.httpdns.j.a(this, var3) {
                                 final a.a a;
                                 final <undefinedtype> a;

                                 {
                                    this.a = var1;
                                    this.a = var2;
                                 }

                                 public void a(String var1, String[] var2) {
                                    this.a.a.a.a(this.a.a(), this.a.a(), (String)null, var2);
                                 }
                              });
                           }
                        }
                     }

                     var6 = this.a.iterator();

                     while(var6.hasNext()) {
                        String var4 = (String)var6.next();
                        this.a.a.a(var4, this.a, (String)null);
                     }

                  }

                  public void a(Throwable var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("resolve hosts for ");
                     var2.append(this.a.toString());
                     var2.append(" fail");
                     HttpDnsLog.b(var2.toString(), var1);
                     if (var1 instanceof com.alibaba.sdk.android.httpdns.k.c && ((com.alibaba.sdk.android.httpdns.k.c)var1).a()) {
                        a var3 = com.alibaba.sdk.android.httpdns.l.a.a(this.a, this.a, 3600);
                        this.a.a.a(this.a, this.a, var3);
                     }

                     Iterator var5 = this.a.iterator();

                     while(var5.hasNext()) {
                        String var4 = (String)var5.next();
                        this.a.a.a(var4, this.a, (String)null);
                     }

                  }
               });
            }
         }
      }

   }

   public void a(List<String> var1, RequestIpType var2) {
      if (HttpDnsLog.a()) {
         StringBuilder var3 = new StringBuilder();
         var3.append("batch resolve host ");
         var3.append(var1.toString());
         var3.append(" ");
         var3.append(var2);
         HttpDnsLog.a(var3.toString());
      }

      ArrayList var10 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var4 = new ArrayList();
      Iterator var6 = var1.iterator();

      while(true) {
         String var9;
         label75:
         while(true) {
            while(var6.hasNext()) {
               var9 = (String)var6.next();
               if (CommonUtil.isAHost(var9) && !CommonUtil.isAnIP(var9) && !this.a.a(var9)) {
                  RequestIpType var11 = RequestIpType.v4;
                  com.alibaba.sdk.android.httpdns.a.a var12;
                  if (var2 == var11) {
                     var12 = this.a.a(var9, var2, (String)null);
                     if (var12 != null && !var12.a()) {
                        continue;
                     }
                  } else {
                     RequestIpType var8 = RequestIpType.v6;
                     if (var2 == var8) {
                        var12 = this.a.a(var9, var2, (String)null);
                        if (var12 == null || var12.a()) {
                           break label75;
                        }
                        continue;
                     }

                     var12 = this.a.a(var9, var11, (String)null);
                     com.alibaba.sdk.android.httpdns.a.a var13 = this.a.a(var9, var8, (String)null);
                     if ((var12 == null || var12.a()) && (var13 == null || var13.a())) {
                        var4.add(var9);
                        continue;
                     }

                     if (var12 != null && !var12.a()) {
                        if (var13 == null || var13.a()) {
                           break label75;
                        }
                        continue;
                     }
                  }

                  var10.add(var9);
               } else if (HttpDnsLog.a()) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("resolve ignore host as not invalid ");
                  var7.append(var9);
                  HttpDnsLog.a(var7.toString());
               }
            }

            this.a(var10, RequestIpType.v4);
            this.a(var5, RequestIpType.v6);
            this.a(var4, RequestIpType.both);
            return;
         }

         var5.add(var9);
      }
   }
}
