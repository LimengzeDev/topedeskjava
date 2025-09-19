package com.alivc.conan.event;

import com.alivc.conan.AlivcConan;
import com.alivc.conan.AlivcSDKEnvironment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class a {
   private Map<String, String> a;
   private Map<String, String> b;

   private a() {
   }

   // $FF: synthetic method
   a(Object var1) {
      this();
   }

   public static com.alivc.conan.event.a a() {
      return com.alivc.conan.event.a.a.a;
   }

   private void a(Map<String, String> var1, Map<String, String> var2) {
      if (var1 != null && var2 != null) {
         boolean var10001;
         Iterator var3;
         try {
            var3 = var1.entrySet().iterator();
         } catch (Throwable var9) {
            var10001 = false;
            return;
         }

         while(true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               Map.Entry var10 = (Map.Entry)var3.next();
               var2.put(var10.getKey(), var10.getValue());
            } catch (Throwable var8) {
               var10001 = false;
               break;
            }
         }
      }

   }

   private void e() {
      if (this.a == null) {
         this.a = new HashMap();
      }

      if (com.alivc.conan.a.a() != null) {
         this.a.put("gl_v", com.alivc.conan.a.k());
      }

      this.a.put("db", com.alivc.conan.a.l());
      this.a.put("dma", com.alivc.conan.a.m());
      this.a.put("cp", com.alivc.conan.a.i());
      this.a.put("ci", com.alivc.conan.a.h());
      this.a.put("gi", com.alivc.conan.a.j());
   }

   private void f() {
      if (this.b == null) {
         this.b = new HashMap();
      }

      this.b.put("lv", "2.0");
      this.b.put("conan_version", AlivcConan.getSDKVersion());
      if (com.alivc.conan.a.a() != null) {
         this.b.put("tt", com.alivc.conan.a.c());
      }

      this.b.put("dm", com.alivc.conan.a.n());
      this.b.put("os", "android");
      this.b.put("ov", com.alivc.conan.a.o());
      this.b.put("uuid", com.alivc.conan.a.b());
      if (com.alivc.conan.a.a() != null) {
         this.b.put("app_id", com.alivc.conan.a.a().getPackageName());
      }

      this.b.put("bi", "");
   }

   public void a(AlivcSDKEnvironment var1) {
      if (this.b == null) {
         this.f();
      }

      Map var2 = this.b;
      StringBuilder var3 = new StringBuilder();
      if (var1 == null) {
         var1 = AlivcSDKEnvironment.EN_ONLINE;
      }

      var3.append(var1.getSDKEnv());
      var3.append("");
      var2.put("se", var3.toString());
   }

   public void a(String var1) {
      if (this.b == null) {
         this.f();
      }

      this.b.put("app_v", var1);
   }

   public Map<String, String> b() {
      HashMap var1 = new HashMap();
      var1.put("cpu", com.alivc.conan.a.e());
      var1.put("mem", com.alivc.conan.a.f());
      var1.put("ele", com.alivc.conan.a.g());
      return var1;
   }

   public void b(String var1) {
      if (this.b == null) {
         this.f();
      }

      this.b.put("app_n", var1);
   }

   public Map<String, String> c() {
      if (this.b == null) {
         this.f();
      }

      HashMap var1 = new HashMap();
      this.a(this.b, var1);
      return var1;
   }

   public Map<String, String> d() {
      if (this.a == null) {
         this.e();
      }

      HashMap var1 = new HashMap();
      this.a(this.a, var1);
      return var1;
   }

   private static class a {
      private static com.alivc.conan.event.a a = new com.alivc.conan.event.a();
   }
}
