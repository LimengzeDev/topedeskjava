package com.alibaba.sdk.android.httpdns.m;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

public class g {
   private com.alibaba.sdk.android.httpdns.h.a a;
   private final boolean a;
   private int[] a;
   private String[] a;
   private int[] b;
   private String[] b;

   public g(boolean var1, String[] var2, String[] var3, int[] var4, int[] var5, com.alibaba.sdk.android.httpdns.h.a var6) {
      this.a = var1;
      this.a = var2;
      this.b = var3;
      this.a = var4;
      this.b = var5;
      this.a = var6;
   }

   public static g a(String var0) {
      JSONObject var10 = new JSONObject(var0);
      boolean var4;
      if (var10.has("service_status")) {
         var4 = true ^ var10.optString("service_status").equals("disable");
      } else {
         var4 = true;
      }

      boolean var5 = var10.has("service_ip");
      byte var2 = 0;
      int var1;
      int var3;
      String[] var6;
      String[] var12;
      if (var5) {
         JSONArray var7 = var10.getJSONArray("service_ip");
         var3 = var7.length();
         var6 = new String[var3];
         var1 = 0;

         while(true) {
            var12 = var6;
            if (var1 >= var3) {
               break;
            }

            var6[var1] = var7.getString(var1);
            ++var1;
         }
      } else {
         var12 = null;
      }

      if (var10.has("service_ipv6")) {
         JSONArray var8 = var10.getJSONArray("service_ipv6");
         var3 = var8.length();
         String[] var13 = new String[var3];
         var1 = 0;

         while(true) {
            var6 = var13;
            if (var1 >= var3) {
               break;
            }

            var13[var1] = var8.getString(var1);
            ++var1;
         }
      } else {
         var6 = null;
      }

      int[] var14;
      int[] var15;
      if (var10.has("service_ip_port")) {
         JSONArray var9 = var10.getJSONArray("service_ip_port");
         var3 = var9.length();
         var15 = new int[var3];
         var1 = 0;

         while(true) {
            var14 = var15;
            if (var1 >= var3) {
               break;
            }

            var15[var1] = var9.optInt(var1);
            ++var1;
         }
      } else {
         var14 = null;
      }

      if (var10.has("service_ipv6_port")) {
         JSONArray var11 = var10.getJSONArray("service_ipv6_port");
         var3 = var11.length();
         int[] var16 = new int[var3];
         var1 = var2;

         while(true) {
            var15 = var16;
            if (var1 >= var3) {
               break;
            }

            var16[var1] = var11.optInt(var1);
            ++var1;
         }
      } else {
         var15 = null;
      }

      com.alibaba.sdk.android.httpdns.h.a var17;
      if (var10.has("statistics")) {
         var17 = com.alibaba.sdk.android.httpdns.h.a.a(var10.optJSONObject("statistics"));
      } else {
         var17 = null;
      }

      return new g(var4, var12, var6, var14, var15, var17);
   }

   public com.alibaba.sdk.android.httpdns.h.a a() {
      return this.a;
   }

   public boolean a() {
      return this.a;
   }

   public int[] a() {
      return this.b;
   }

   public String[] a() {
      return this.a;
   }

   public int[] b() {
      return this.a;
   }

   public String[] b() {
      return this.b;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         g var3 = (g)var1;
         if (this.a != var3.a || !Arrays.equals(this.a, var3.a) || !Arrays.equals(this.b, var3.b) || !Arrays.equals(this.a, var3.a) || !Arrays.equals(this.b, var3.b)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return (((Arrays.hashCode(new Object[]{this.a}) * 31 + Arrays.hashCode(this.a)) * 31 + Arrays.hashCode(this.b)) * 31 + Arrays.hashCode(this.a)) * 31 + Arrays.hashCode(this.b);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UpdateServerResponse{enable=");
      var1.append(this.a);
      var1.append(", serverIps=");
      var1.append(Arrays.toString(this.a));
      var1.append(", serverIpv6s=");
      var1.append(Arrays.toString(this.b));
      var1.append(", serverPorts=");
      var1.append(Arrays.toString(this.a));
      var1.append(", serverIpv6Ports=");
      var1.append(Arrays.toString(this.b));
      var1.append('}');
      return var1.toString();
   }
}
