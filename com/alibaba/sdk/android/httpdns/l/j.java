package com.alibaba.sdk.android.httpdns.l;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class j {
   public static com.alibaba.sdk.android.httpdns.k.e a(com.alibaba.sdk.android.httpdns.f.b var0, String var1, RequestIpType var2, Map<String, String> var3, String var4, Map<String, String> var5, com.alibaba.sdk.android.httpdns.f.h var6) {
      HashMap var9;
      if (var4 != null) {
         HashMap var7 = new HashMap();
         if (var5 != null) {
            var7.putAll(var5);
         }

         var9 = var7;
         if (var3 != null) {
            var7.putAll(var3);
            var9 = var7;
         }
      } else {
         var9 = null;
      }

      var1 = a(var0, var1, var2, var9, var6.a(var1));
      com.alibaba.sdk.android.httpdns.k.e var8;
      if (var0.a() != null && var0.a().getNetType(var0.a()) == NetType.v6) {
         var8 = new com.alibaba.sdk.android.httpdns.k.e(var0.e(), var0.a().c(), var0.a().b(), var1, var0.a(), RequestIpType.v6, var6.a());
      } else {
         var8 = new com.alibaba.sdk.android.httpdns.k.e(var0.e(), var0.a().b(), var0.a().a(), var1, var0.a(), RequestIpType.v4, var6.a());
      }

      var8.c(var0.f());
      return var8;
   }

   public static com.alibaba.sdk.android.httpdns.k.e a(com.alibaba.sdk.android.httpdns.f.b var0, ArrayList<String> var1, RequestIpType var2, com.alibaba.sdk.android.httpdns.f.h var3) {
      String var9 = a(var2);
      StringBuilder var5 = new StringBuilder();

      for(int var4 = 0; var4 < var1.size(); ++var4) {
         if (var4 != 0) {
            var5.append(",");
         }

         var5.append((String)var1.get(var4));
      }

      String var11 = var5.toString();
      HashMap var6 = var3.a(var11);
      String var8;
      if (var6 != null && var6.containsKey("s")) {
         var8 = "sign_resolve";
      } else {
         var8 = "resolve";
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("/");
      var7.append(var0.b());
      var7.append("/");
      var7.append(var8);
      var7.append("?host=");
      var7.append(var11);
      var7.append("&sdk=android_");
      var7.append("2.5.0");
      var7.append(var9);
      var7.append(a(var0));
      var7.append(a());
      var7.append(a(var6));
      var8 = var7.toString();
      com.alibaba.sdk.android.httpdns.k.e var10;
      if (var0.a() != null && var0.a().getNetType(var0.a()) == NetType.v6) {
         var10 = new com.alibaba.sdk.android.httpdns.k.e(var0.e(), var0.a().c(), var0.a().b(), var8, var0.a(), RequestIpType.v6, var3.a());
      } else {
         var10 = new com.alibaba.sdk.android.httpdns.k.e(var0.e(), var0.a().b(), var0.a().a(), var8, var0.a(), RequestIpType.v4, var3.a());
      }

      var10.c(var0.f());
      return var10;
   }

   public static String a() {
      String var0 = com.alibaba.sdk.android.httpdns.o.a.a().a();
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("&sid=");
         var1.append(var0);
         return var1.toString();
      }
   }

   private static String a(RequestIpType var0) {
      int var1 = null.a[var0.ordinal()];
      String var2;
      if (var1 != 1) {
         if (var1 != 2) {
            var2 = "";
         } else {
            var2 = "&query=4,6";
         }
      } else {
         var2 = "&query=6";
      }

      return var2;
   }

   public static String a(com.alibaba.sdk.android.httpdns.f.b var0) {
      if (TextUtils.isEmpty(var0.c())) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("&tags=");
         var1.append(var0.c());
         return var1.toString();
      }
   }

   public static String a(com.alibaba.sdk.android.httpdns.f.b var0, String var1, RequestIpType var2, Map<String, String> var3, HashMap<String, String> var4) {
      String var5 = a(var2);

      String var8;
      try {
         var8 = a(var3);
      } catch (UnsupportedEncodingException var7) {
         var7.printStackTrace();
         var8 = null;
      }

      String var6 = a(var4);
      String var9;
      if (var4 != null && var4.containsKey("s")) {
         var9 = "sign_d";
      } else {
         var9 = "d";
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("/");
      var10.append(var0.b());
      var10.append("/");
      var10.append(var9);
      var10.append("?host=");
      var10.append(var1);
      var10.append("&sdk=android_");
      var10.append("2.5.0");
      var10.append(var5);
      var10.append(a(var0));
      var10.append(a());
      var10.append(var8);
      var10.append(var6);
      return var10.toString();
   }

   private static String a(HashMap<String, String> var0) {
      if (var0 != null && var0.size() != 0) {
         StringBuilder var1 = new StringBuilder();
         Iterator var3 = var0.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            var1.append("&");
            var1.append((String)var2.getKey());
            var1.append("=");
            var1.append((String)var2.getValue());
         }

         return var1.toString();
      } else {
         return "";
      }
   }

   private static String a(Map<String, String> var0) {
      StringBuilder var4 = new StringBuilder();
      if (var0 != null) {
         Iterator var5 = var0.entrySet().iterator();

         boolean var1;
         boolean var2;
         while(true) {
            boolean var3 = var5.hasNext();
            var1 = false;
            var2 = true;
            if (!var3) {
               var1 = true;
               break;
            }

            Map.Entry var6 = (Map.Entry)var5.next();
            var4.append("&sdns-");
            var4.append((String)var6.getKey());
            var4.append("=");
            var4.append(URLEncoder.encode((String)var6.getValue(), "UTF-8"));
            StringBuilder var8;
            if (!a((String)var6.getKey())) {
               var8 = new StringBuilder();
               var8.append("设置自定义参数失败，自定义key不合法：");
               var8.append((String)var6.getKey());
               HttpDnsLog.b(var8.toString());
               break;
            }

            if (!b((String)var6.getValue())) {
               var8 = new StringBuilder();
               var8.append("设置自定义参数失败，自定义value不合法：");
               var8.append((String)var6.getValue());
               HttpDnsLog.b(var8.toString());
               var1 = true;
               var2 = false;
               break;
            }
         }

         if (var1 && var2) {
            String var7 = var4.toString();
            if (var7.getBytes("UTF-8").length <= 1000) {
               return var7;
            }

            HttpDnsLog.b("设置自定义参数失败，自定义参数过长");
         }
      }

      return "";
   }

   private static boolean a(String var0) {
      return var0.matches("[a-zA-Z0-9\\-_]+");
   }

   private static boolean b(String var0) {
      return var0.matches("[a-zA-Z0-9\\-_=]+");
   }
}
