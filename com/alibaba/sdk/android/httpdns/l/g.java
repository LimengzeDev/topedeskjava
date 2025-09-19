package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class g {
   private final ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.b.a> a = new ConcurrentHashMap();
   private final ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.b.a> b = new ConcurrentHashMap();
   private final ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> c = new ConcurrentHashMap();
   private final ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> d = new ConcurrentHashMap();
   private final ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> e = new ConcurrentHashMap();

   private com.alibaba.sdk.android.httpdns.a.a a(String var1, RequestIpType var2, com.alibaba.sdk.android.httpdns.a.a var3) {
      int var4 = null.a[var2.ordinal()];
      com.alibaba.sdk.android.httpdns.b.a var5;
      com.alibaba.sdk.android.httpdns.b.a var6;
      com.alibaba.sdk.android.httpdns.a.a var8;
      if (var4 != 1) {
         if (var4 != 2) {
            var5 = (com.alibaba.sdk.android.httpdns.b.a)this.a.get(var1);
            var6 = (com.alibaba.sdk.android.httpdns.b.a)this.b.get(var1);
            if (var5 != null && var6 != null) {
               var8 = var3;
               if (var3 == null) {
                  var8 = new com.alibaba.sdk.android.httpdns.a.a(var1);
               }

               ArrayList var7 = new ArrayList();
               var7.add(var5);
               var7.add(var6);
               var8.a((List)var7);
               return var8;
            }

            return var3;
         }

         var6 = (com.alibaba.sdk.android.httpdns.b.a)this.a.get(var1);
         var8 = var3;
         if (var6 == null) {
            return var8;
         }

         var5 = var6;
         var8 = var3;
         if (var3 == null) {
            var8 = new com.alibaba.sdk.android.httpdns.a.a(var1);
            var5 = var6;
         }
      } else {
         var6 = (com.alibaba.sdk.android.httpdns.b.a)this.b.get(var1);
         var8 = var3;
         if (var6 == null) {
            return var8;
         }

         var5 = var6;
         var8 = var3;
         if (var3 == null) {
            var8 = new com.alibaba.sdk.android.httpdns.a.a(var1);
            var5 = var6;
         }
      }

      var8.a(var5);
      return var8;
   }

   private void a(String var1, RequestIpType var2, com.alibaba.sdk.android.httpdns.a.a var3) {
      if (var3 != null) {
         int var4 = null.a[var2.ordinal()];
         ConcurrentHashMap var5;
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  return;
               }

               var5 = this.e;
            } else {
               var5 = this.c;
            }
         } else {
            var5 = this.d;
         }

         var5.put(var1, var3);
      }

   }

   private com.alibaba.sdk.android.httpdns.a.a b(String var1, RequestIpType var2) {
      int var3 = null.a[var2.ordinal()];
      com.alibaba.sdk.android.httpdns.a.a var4;
      ConcurrentHashMap var5;
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               var4 = null;
               return var4;
            }

            var5 = this.e;
         } else {
            var5 = this.c;
         }
      } else {
         var5 = this.d;
      }

      var4 = (com.alibaba.sdk.android.httpdns.a.a)var5.get(var1);
      return var4;
   }

   public com.alibaba.sdk.android.httpdns.a.a a(String var1, RequestIpType var2) {
      com.alibaba.sdk.android.httpdns.a.a var3 = this.a(var1, var2, this.b(var1, var2));
      this.a(var1, var2, var3);
      return var3;
   }

   public com.alibaba.sdk.android.httpdns.b.a a(String var1, RequestIpType var2, String[] var3) {
      int var4 = null.a[var2.ordinal()];
      com.alibaba.sdk.android.httpdns.b.a var5;
      com.alibaba.sdk.android.httpdns.b.a var6;
      if (var4 != 1) {
         if (var4 != 2) {
            throw new IllegalStateException("type should be v4 or b6");
         }

         var6 = (com.alibaba.sdk.android.httpdns.b.a)this.a.get(var1);
         var5 = var6;
         if (var6 == null) {
            return null;
         }
      } else {
         var6 = (com.alibaba.sdk.android.httpdns.b.a)this.b.get(var1);
         var5 = var6;
         if (var6 == null) {
            return null;
         }
      }

      var5.a(var3);
      return var5;
   }

   public com.alibaba.sdk.android.httpdns.b.a a(String var1, String var2, RequestIpType var3, String var4, String var5, String[] var6, int var7, String var8) {
      com.alibaba.sdk.android.httpdns.b.a var12;
      ConcurrentHashMap var13;
      label28: {
         int var9 = null.a[var3.ordinal()];
         com.alibaba.sdk.android.httpdns.b.a var10;
         com.alibaba.sdk.android.httpdns.b.a var11;
         if (var9 != 1) {
            if (var9 != 2) {
               throw new IllegalStateException("type should be v4 or b6");
            }

            var11 = (com.alibaba.sdk.android.httpdns.b.a)this.a.get(var2);
            var10 = var11;
            if (var11 == null) {
               var12 = com.alibaba.sdk.android.httpdns.b.a.a(var1, var2, var3, var4, var5, var6, var7, var8);
               var13 = this.a;
               break label28;
            }
         } else {
            var11 = (com.alibaba.sdk.android.httpdns.b.a)this.b.get(var2);
            var10 = var11;
            if (var11 == null) {
               var12 = com.alibaba.sdk.android.httpdns.b.a.a(var1, var2, var3, var4, var5, var6, var7, var8);
               var13 = this.b;
               break label28;
            }
         }

         var10.d(var1);
         var10.b(System.currentTimeMillis());
         var10.a(var6);
         var10.a(var7);
         var10.b(var4);
         var10.a(false);
         var10.e(var8);
         var12 = var10;
         return var12;
      }

      var13.put(var2, var12);
      return var12;
   }

   public HashMap<String, RequestIpType> a() {
      HashMap var2 = new HashMap();
      Iterator var1 = this.a.values().iterator();

      while(var1.hasNext()) {
         com.alibaba.sdk.android.httpdns.b.a var3 = (com.alibaba.sdk.android.httpdns.b.a)var1.next();
         if (var3.a() != null && var3.a().length > 0) {
            var2.put(var3.c(), RequestIpType.v4);
         }
      }

      Iterator var6 = this.b.values().iterator();

      while(var6.hasNext()) {
         com.alibaba.sdk.android.httpdns.b.a var4 = (com.alibaba.sdk.android.httpdns.b.a)var6.next();
         if (var4.a() != null && var4.a().length > 0) {
            RequestIpType var5 = (RequestIpType)var2.get(var4.c());
            String var7 = var4.c();
            if (var5 == null) {
               var5 = RequestIpType.v6;
            } else {
               var5 = RequestIpType.both;
            }

            var2.put(var7, var5);
         }
      }

      return var2;
   }

   public List<com.alibaba.sdk.android.httpdns.b.a> a() {
      ArrayList var1 = new ArrayList();
      var1.addAll(this.a.values());
      var1.addAll(this.b.values());
      this.a.clear();
      this.b.clear();
      this.c.clear();
      this.d.clear();
      this.e.clear();
      return var1;
   }

   public List<com.alibaba.sdk.android.httpdns.b.a> a(List<String> var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      String var4;
      com.alibaba.sdk.android.httpdns.b.a var7;
      while(var3.hasNext()) {
         var4 = (String)var3.next();
         var7 = (com.alibaba.sdk.android.httpdns.b.a)this.a.remove(var4);
         if (var7 != null) {
            var2.add(var7);
         }
      }

      var3 = var1.iterator();

      while(var3.hasNext()) {
         var4 = (String)var3.next();
         var7 = (com.alibaba.sdk.android.httpdns.b.a)this.b.remove(var4);
         if (var7 != null) {
            var2.add(var7);
         }
      }

      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         String var6 = (String)var5.next();
         this.c.remove(var6);
         this.d.remove(var6);
         this.e.remove(var6);
      }

      return var2;
   }

   public void a(com.alibaba.sdk.android.httpdns.b.a var1) {
      ConcurrentHashMap var2;
      if (var1.b() == RequestIpType.v4.ordinal()) {
         var2 = this.a;
      } else {
         if (var1.b() != RequestIpType.v6.ordinal()) {
            return;
         }

         var2 = this.b;
      }

      var2.put(var1.c(), var1);
   }
}
