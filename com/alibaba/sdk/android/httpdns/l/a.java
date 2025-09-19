package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
   private String a;
   private final ArrayList<com.alibaba.sdk.android.httpdns.l.a.a> a;

   public a(ArrayList<com.alibaba.sdk.android.httpdns.l.a.a> var1, String var2) {
      this.a = var1;
      this.a = var2;
   }

   public static com.alibaba.sdk.android.httpdns.l.a a(String var0, String var1) {
      JSONObject var12 = new JSONObject(var1);
      if (!var12.has("dns")) {
         return null;
      } else {
         JSONArray var8 = var12.getJSONArray("dns");
         ArrayList var9 = new ArrayList();

         for(int var2 = 0; var2 < var8.length(); ++var2) {
            var12 = var8.getJSONObject(var2);
            String var10 = var12.getString("host");
            int var6 = var12.getInt("type");
            int var5 = var12.getInt("ttl");
            String[] var13;
            if (var12.has("ips")) {
               JSONArray var11 = var12.getJSONArray("ips");
               int var4 = var11.length();
               String[] var7 = new String[var4];
               int var3 = 0;

               while(true) {
                  var13 = var7;
                  if (var3 >= var4) {
                     break;
                  }

                  var7[var3] = var11.getString(var3);
                  ++var3;
               }
            } else {
               var13 = null;
            }

            com.alibaba.sdk.android.httpdns.l.a.a var14;
            if (var6 == 1) {
               var14 = new com.alibaba.sdk.android.httpdns.l.a.a(var10, RequestIpType.v4, var13, var5);
            } else if (var6 == 28) {
               var14 = new com.alibaba.sdk.android.httpdns.l.a.a(var10, RequestIpType.v6, var13, var5);
            } else {
               var14 = null;
            }

            if (var14 != null) {
               var9.add(var14);
            }
         }

         return new com.alibaba.sdk.android.httpdns.l.a(var9, var0);
      }
   }

   public static com.alibaba.sdk.android.httpdns.l.a a(List<String> var0, RequestIpType var1, int var2) {
      ArrayList var3 = new ArrayList();
      Iterator var6 = var0.iterator();

      while(true) {
         String var4;
         RequestIpType var5;
         do {
            if (!var6.hasNext()) {
               return new com.alibaba.sdk.android.httpdns.l.a(var3, "");
            }

            var4 = (String)var6.next();
            var5 = RequestIpType.v4;
            if (var1 == var5 || var1 == RequestIpType.both) {
               var3.add(new com.alibaba.sdk.android.httpdns.l.a.a(var4, var5, (String[])null, var2));
            }

            var5 = RequestIpType.v6;
         } while(var1 != var5 && var1 != RequestIpType.both);

         var3.add(new com.alibaba.sdk.android.httpdns.l.a.a(var4, var5, (String[])null, var2));
      }
   }

   public String a() {
      return this.a;
   }

   public List<com.alibaba.sdk.android.httpdns.l.a.a> a() {
      return this.a;
   }

   public static class a {
      private final int a;
      private final RequestIpType a;
      private final String a;
      private final String[] a;

      public a(String var1, RequestIpType var2, String[] var3, int var4) {
         this.a = var1;
         this.a = var2;
         this.a = var3;
         if (var4 <= 0) {
            this.a = 60;
         } else {
            this.a = var4;
         }

      }

      public int a() {
         return this.a;
      }

      public RequestIpType a() {
         return this.a;
      }

      public String a() {
         return this.a;
      }

      public String[] a() {
         return this.a;
      }
   }
}
