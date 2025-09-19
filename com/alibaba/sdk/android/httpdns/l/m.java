package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.CacheTtlChanger;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class m {
   private CacheTtlChanger a;
   private final com.alibaba.sdk.android.httpdns.b.b a;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private final com.alibaba.sdk.android.httpdns.j.b a;
   private final h a;
   private final ArrayList<String> a = new ArrayList();
   private boolean a = false;

   public m(com.alibaba.sdk.android.httpdns.f.b var1, com.alibaba.sdk.android.httpdns.j.b var2, com.alibaba.sdk.android.httpdns.b.b var3, h var4) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
      this.a = var4;
   }

   private com.alibaba.sdk.android.httpdns.b.a a(String var1, String var2, RequestIpType var3, String var4, String var5, String[] var6, int var7, String var8) {
      CacheTtlChanger var9 = this.a;
      if (var9 != null) {
         var7 = var9.changeCacheTtl(var2, var3, var7);
      }

      if (HttpDnsLog.a()) {
         StringBuilder var10 = new StringBuilder();
         var10.append("save host ");
         var10.append(var2);
         var10.append(" for type ");
         var10.append(var3.name());
         var10.append(" ttl is ");
         var10.append(var7);
         HttpDnsLog.a(var10.toString());
      }

      return this.a.a(var5).a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void a(long var1) {
      String var3 = this.a.d();
      List var4 = this.a.a(var3);

      com.alibaba.sdk.android.httpdns.b.a var5;
      for(Iterator var6 = var4.iterator(); var6.hasNext(); this.a.a(var5.a()).a(var5)) {
         var5 = (com.alibaba.sdk.android.httpdns.b.a)var6.next();
         if (var5.a() == null || var5.a().length == 0) {
            var5.a(false);
         }

         if (this.a.contains(var5.c())) {
            var5.a(false);
         }
      }

      if (HttpDnsLog.a()) {
         HttpDnsLog.a("cache ready");
      }

      ArrayList var11 = new ArrayList();
      Iterator var10 = var4.iterator();

      while(var10.hasNext()) {
         com.alibaba.sdk.android.httpdns.b.a var7 = (com.alibaba.sdk.android.httpdns.b.a)var10.next();
         if (System.currentTimeMillis() > var7.b() + (long)var7.a() * 1000L + var1) {
            var11.add(var7);
         }
      }

      this.a.a((List)var11);
      if (!this.a.d().equals(var3)) {
         this.a.a();
      } else {
         Iterator var9 = var4.iterator();

         while(var9.hasNext()) {
            var5 = (com.alibaba.sdk.android.httpdns.b.a)var9.next();
            RequestIpType var8 = RequestIpType.values()[var5.b()];
            if (!var5.a() && var8 == RequestIpType.v4) {
               this.a.a(var5.c(), var5.a(), new com.alibaba.sdk.android.httpdns.j.a(this, var5) {
                  final com.alibaba.sdk.android.httpdns.b.a a;
                  final m a;

                  {
                     this.a = var1;
                     this.a = var2;
                  }

                  public void a(String var1, String[] var2) {
                     this.a.a(var1, RequestIpType.v4, this.a.a(), var2);
                  }
               });
            }
         }
      }

   }

   private void b(String var1, RequestIpType var2, String var3, String[] var4) {
      com.alibaba.sdk.android.httpdns.b.a var7 = this.a.a(var3).a(var1, var2, var4);
      if (this.a || this.a.contains(var1)) {
         ArrayList var6 = new ArrayList();
         var6.add(var7);

         try {
            ExecutorService var9 = this.a.a();
            Runnable var8 = new Runnable(this, var6) {
               final m a;
               final ArrayList a;

               {
                  this.a = var1;
                  this.a = var2;
               }

               public void run() {
                  this.a.a.b(this.a);
               }
            };
            var9.execute(var8);
         } catch (Exception var5) {
         }
      }

   }

   public com.alibaba.sdk.android.httpdns.a.a a(String var1, RequestIpType var2, String var3) {
      return this.a.a(var3).a(var1, var2);
   }

   public HashMap<String, RequestIpType> a() {
      HashMap var2 = this.a.a((String)null).a();
      Iterator var1 = this.a.iterator();

      while(var1.hasNext()) {
         var2.remove((String)var1.next());
      }

      return var2;
   }

   public void a() {
      List var3 = this.a.a();
      if (this.a && var3.size() > 0) {
         try {
            ExecutorService var2 = this.a.a();
            Runnable var1 = new Runnable(this, var3) {
               final m a;
               final List a;

               {
                  this.a = var1;
                  this.a = var2;
               }

               public void run() {
                  this.a.a.a(this.a);
               }
            };
            var2.execute(var1);
         } catch (Exception var4) {
         }
      }

   }

   public void a(CacheTtlChanger var1) {
      this.a = var1;
   }

   public void a(String var1, RequestIpType var2, a var3) {
      ArrayList var9 = new ArrayList();
      Iterator var6 = var3.a().iterator();

      while(true) {
         com.alibaba.sdk.android.httpdns.b.a var4;
         a.a var5;
         do {
            if (!var6.hasNext()) {
               if (var9.size() > 0) {
                  try {
                     ExecutorService var8 = this.a.a();
                     Runnable var10 = new Runnable(this, var9) {
                        final m a;
                        final ArrayList a;

                        {
                           this.a = var1;
                           this.a = var2;
                        }

                        public void run() {
                           this.a.a.b(this.a);
                        }
                     };
                     var8.execute(var10);
                  } catch (Exception var7) {
                  }
               }

               return;
            }

            var5 = (a.a)var6.next();
            var4 = this.a(var1, var5.a(), var5.a(), (String)null, (String)null, var5.a(), var5.a(), var3.a());
         } while(!this.a && !this.a.contains(var5.a()) && var5.a() != null && var5.a().length != 0);

         var9.add(var4);
      }
   }

   public void a(String var1, RequestIpType var2, String var3, String[] var4) {
      int var5 = null.a[var2.ordinal()];
      if (var5 != 1) {
         if (var5 != 2) {
            StringBuilder var6 = new StringBuilder();
            var6.append("update both is impossible for ");
            var6.append(var1);
            HttpDnsLog.b(var6.toString());
            return;
         }

         var2 = RequestIpType.v6;
      } else {
         var2 = RequestIpType.v4;
      }

      this.b(var1, var2, var3, var4);
   }

   public void a(String var1, String var2, RequestIpType var3, String var4, String var5, l var6) {
      ArrayList var8;
      label83: {
         com.alibaba.sdk.android.httpdns.b.a var13;
         label93: {
            var8 = new ArrayList();
            int var7 = null.a[var3.ordinal()];
            com.alibaba.sdk.android.httpdns.b.a var10;
            com.alibaba.sdk.android.httpdns.b.a var12;
            if (var7 == 1) {
               var12 = this.a(var1, var2, RequestIpType.v4, var4, var5, var6.a(), var6.a(), var6.b());
               var10 = var12;
               if (!this.a) {
                  var10 = var12;
                  if (!this.a.contains(var2)) {
                     var10 = var12;
                     if (var6.a() != null) {
                        if (var6.a().length != 0) {
                           break label83;
                        }

                        var10 = var12;
                     }
                  }
               }
            } else if (var7 != 2) {
               if (var7 != 3) {
                  break label83;
               }

               var12 = this.a(var1, var2, RequestIpType.v4, var4, var5, var6.a(), var6.a(), var6.b());
               var13 = this.a(var1, var2, RequestIpType.v6, var4, var5, var6.b(), var6.a(), var6.b());
               if (this.a || this.a.contains(var2) || (var6.a() == null || var6.a().length == 0) && (var6.b() == null || var6.b().length == 0)) {
                  var8.add(var12);
                  break label93;
               }

               var10 = var12;
               if (var6.a() != null) {
                  if (var6.a().length != 0) {
                     if (var6.b() != null && var6.b().length != 0) {
                        break label83;
                     }
                     break label93;
                  }

                  var10 = var12;
               }
            } else {
               var12 = this.a(var1, var2, RequestIpType.v6, var4, var5, var6.b(), var6.a(), var6.b());
               var10 = var12;
               if (!this.a) {
                  var10 = var12;
                  if (!this.a.contains(var2)) {
                     var10 = var12;
                     if (var6.b() != null) {
                        if (var6.b().length != 0) {
                           break label83;
                        }

                        var10 = var12;
                     }
                  }
               }
            }

            var8.add(var10);
            break label83;
         }

         var8.add(var13);
      }

      if (var8.size() > 0) {
         try {
            ExecutorService var14 = this.a.a();
            Runnable var11 = new Runnable(this, var8) {
               final m a;
               final ArrayList a;

               {
                  this.a = var1;
                  this.a = var2;
               }

               public void run() {
                  this.a.a.b(this.a);
               }
            };
            var14.execute(var11);
         } catch (Exception var9) {
         }
      }

   }

   public void a(ArrayList<String> var1) {
      if (var1 != null && var1.size() != 0) {
         List var2 = this.a.a((List)var1);
         if (var2.size() > 0 && this.a) {
            try {
               ExecutorService var3 = this.a.a();
               Runnable var5 = new Runnable(this, var2) {
                  final m a;
                  final List a;

                  {
                     this.a = var1;
                     this.a = var2;
                  }

                  public void run() {
                     this.a.a.a(this.a);
                  }
               };
               var3.execute(var5);
            } catch (Exception var4) {
            }
         }

      } else {
         this.a();
      }
   }

   public void a(List<String> var1) {
      this.a.clear();
      if (var1 != null) {
         this.a.addAll(var1);
      }

   }

   public void a(boolean var1, long var2) {
      this.a = var1;

      try {
         ExecutorService var5 = this.a.a();
         Runnable var4 = new Runnable(this, var2) {
            final long a;
            final m a;

            {
               this.a = var1;
               this.a = var2;
            }

            public void run() {
               this.a.a(this.a);
            }
         };
         var5.execute(var4);
      } finally {
         return;
      }

   }

   public void b() {
      this.a.a();
   }

   public void c() {
      this.a.a((List)(new ArrayList(this.a().keySet())));
   }
}
