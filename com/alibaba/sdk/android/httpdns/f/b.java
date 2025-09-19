package com.alibaba.sdk.android.httpdns.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Build.VERSION;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

public class b implements com.alibaba.sdk.android.httpdns.c.d {
   private float a;
   private int a = 2000;
   private final Context a;
   private HttpDnsSettings.NetworkDetector a = null;
   private final com.alibaba.sdk.android.httpdns.c.a a;
   private com.alibaba.sdk.android.httpdns.c.b a;
   private final com.alibaba.sdk.android.httpdns.c.c a;
   private com.alibaba.sdk.android.httpdns.h.a a;
   private com.alibaba.sdk.android.httpdns.h.c a;
   private final String a;
   protected ExecutorService a = com.alibaba.sdk.android.httpdns.p.c.b();
   private boolean a = true;
   private com.alibaba.sdk.android.httpdns.c.b b;
   private String b = "http://";
   protected ExecutorService b = com.alibaba.sdk.android.httpdns.p.c.e();
   private boolean b;
   private String c;
   protected ExecutorService c = com.alibaba.sdk.android.httpdns.p.c.a();
   private boolean c = false;
   private String d;
   private boolean d = false;
   private String e;
   private boolean e = false;

   public b(Context var1, String var2, String var3) {
      this.a = var1;
      this.a = var2;
      this.e = this.a();
      var2 = this.a(var2);
      this.c = var2;
      this.a = com.alibaba.sdk.android.httpdns.d.f.a(var2);
      this.b = com.alibaba.sdk.android.httpdns.d.f.b(this.c);
      this.a = new com.alibaba.sdk.android.httpdns.c.c(this, this.a.b(), this.a.b(), this.a.a(), this.a.a());
      this.a = new com.alibaba.sdk.android.httpdns.h.a();
      com.alibaba.sdk.android.httpdns.c.a var4 = new com.alibaba.sdk.android.httpdns.c.a();
      var4.a(var1, this);
      this.a = var4;
      this.a = new com.alibaba.sdk.android.httpdns.h.c(this, var3);
   }

   private String a() {
      String var1;
      try {
         var1 = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionName;
      } catch (PackageManager.NameNotFoundException var3) {
         var1 = "unknown";
      }

      StringBuilder var2 = new StringBuilder();
      var2.append(Build.BRAND);
      var2.append("/");
      var2.append(Build.MODEL);
      var2.append(";Android/");
      var2.append(VERSION.RELEASE);
      var2.append(";");
      var2.append(this.a.getPackageName());
      var2.append("/");
      var2.append(var1);
      var2.append(";HTTPDNS/");
      var2.append("2.5.0");
      return var2.toString();
   }

   private String a(String var1) {
      InitConfig var2 = InitConfig.getInitConfig(var1);
      return var2 == null ? "" : CommonUtil.fixRegion(var2.getRegion());
   }

   public float a() {
      return this.a;
   }

   public int a() {
      return this.a;
   }

   public Context a() {
      return this.a;
   }

   public HttpDnsSettings.NetworkDetector a() {
      return this.a;
   }

   public com.alibaba.sdk.android.httpdns.c.b a() {
      return this.b;
   }

   public com.alibaba.sdk.android.httpdns.c.c a() {
      return this.a;
   }

   public com.alibaba.sdk.android.httpdns.h.a a() {
      return this.a;
   }

   public com.alibaba.sdk.android.httpdns.h.c a() {
      return this.a;
   }

   public ExecutorService a() {
      return this.c;
   }

   public void a() {
      com.alibaba.sdk.android.httpdns.c.a var1 = this.a;
      if (var1 != null) {
         var1.b(this.a, this);
      }

   }

   public void a(float var1) {
      if (this.a != var1) {
         this.a = var1;
         this.a();
      }

   }

   public void a(int var1) {
      if (this.a != var1) {
         this.a = var1;
         this.a();
      }

   }

   public void a(SharedPreferences.Editor var1) {
      var1.putBoolean("enable", this.a);
      var1.putFloat("observable_bench_marks", this.a);
   }

   public void a(SharedPreferences var1) {
      this.a = var1.getBoolean("enable", true);
      this.a = var1.getFloat("observable_bench_marks", -1.0F);
   }

   public void a(HttpDnsSettings.NetworkDetector var1) {
      this.a = var1;
   }

   public void a(String var1) {
      this.d = var1;
   }

   public void a(boolean var1) {
      this.b = var1;
   }

   public boolean a() {
      return this.a.a(this.a);
   }

   public boolean a(String var1) {
      if (!this.c.equals(var1)) {
         this.c = var1;
         this.a = com.alibaba.sdk.android.httpdns.d.f.a(var1);
         this.b = com.alibaba.sdk.android.httpdns.d.f.b(this.c);
         this.a.b(this.c, this.a.b(), this.a.b(), this.a.a(), this.a.a());
         return true;
      } else {
         return false;
      }
   }

   public boolean a(boolean var1) {
      String var3 = this.b;
      String var2;
      if (var1) {
         var2 = "https://";
      } else {
         var2 = "http://";
      }

      this.b = var2;
      if (!this.b.equals(var3)) {
         this.a();
      }

      return this.b.equals(var3) ^ true;
   }

   public com.alibaba.sdk.android.httpdns.c.d[] a() {
      return new com.alibaba.sdk.android.httpdns.c.d[]{this, this.a, this.a};
   }

   public com.alibaba.sdk.android.httpdns.c.b b() {
      return this.a;
   }

   public String b() {
      return this.a;
   }

   public ExecutorService b() {
      return this.b;
   }

   public void b(boolean var1) {
      this.e = var1;
   }

   public boolean b() {
      return this.e;
   }

   public String c() {
      return this.d;
   }

   public ExecutorService c() {
      return this.a;
   }

   public void c(boolean var1) {
      if (this.a != var1) {
         this.a = var1;
         this.a();
      }

   }

   public boolean c() {
      boolean var1;
      if (this.a && !this.b && !this.c) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String d() {
      return this.c;
   }

   public boolean d() {
      return this.d;
   }

   public String e() {
      return this.b;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         b var3 = (b)var1;
         if (this.a != var3.a || this.a != var3.a || this.b != var3.b || this.c != var3.c || this.d != var3.d || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.b, var3.b) || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.b, var3.b) || !CommonUtil.equals(this.c, var3.c) || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.a, var3.a) || !CommonUtil.equals(this.b, var3.b) || !CommonUtil.equals(this.c, var3.c)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public String f() {
      return this.e;
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.a, this.a, this.a, this.b, this.a, this.a, this.b, this.c, this.a, this.b, this.c, this.d, this.a, this.a, this.b, this.c});
   }
}
