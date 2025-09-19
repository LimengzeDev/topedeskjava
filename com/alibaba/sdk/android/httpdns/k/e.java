package com.alibaba.sdk.android.httpdns.k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;

public class e {
   private int a;
   private RequestIpType a;
   private String a = "http://";
   private boolean a;
   private int b = 2000;
   private RequestIpType b;
   private String b;
   private boolean b;
   private String c;
   private String d;
   private String e;

   public e(String var1, String var2, int var3, String var4, int var5, RequestIpType var6) {
      RequestIpType var7 = RequestIpType.v4;
      this.d = "";
      this.a = false;
      this.b = false;
      this.a = var1;
      this.b = var2;
      this.a = var3;
      this.c = var4;
      this.b = var5;
      this.a = var6;
   }

   public e(String var1, String var2, int var3, String var4, int var5, RequestIpType var6, boolean var7) {
      RequestIpType var8 = RequestIpType.v4;
      this.d = "";
      this.a = false;
      this.a = var1;
      this.b = var2;
      this.a = var3;
      this.c = var4;
      this.b = var5;
      this.a = var6;
      this.b = var7;
   }

   public int a() {
      return this.a;
   }

   public RequestIpType a() {
      return this.a;
   }

   public String a() {
      return this.b;
   }

   public void a() {
      this.a = true;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public void a(RequestIpType var1) {
      this.b = var1;
   }

   public void a(String var1) {
      this.b = var1;
   }

   public boolean a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public RequestIpType b() {
      return this.b;
   }

   public String b() {
      return this.e;
   }

   public void b(String var1) {
      this.e = var1;
   }

   public boolean b() {
      return this.b;
   }

   public String c() {
      return this.a;
   }

   public void c(String var1) {
      this.d = var1;
   }

   public String d() {
      return this.d;
   }

   public String e() {
      StringBuilder var1;
      label21: {
         if (this.a == RequestIpType.v6) {
            if (TextUtils.isEmpty(this.b) || !this.b.contains(".")) {
               var1 = new StringBuilder();
               var1.append(this.a);
               var1.append("[");
               var1.append(this.b);
               var1.append("]:");
               break label21;
            }

            var1 = new StringBuilder();
         } else {
            var1 = new StringBuilder();
         }

         var1.append(this.a);
         var1.append(this.b);
         var1.append(":");
      }

      var1.append(this.a);
      var1.append(this.c);
      return var1.toString();
   }
}
