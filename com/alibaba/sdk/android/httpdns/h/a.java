package com.alibaba.sdk.android.httpdns.h;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.c.d;
import org.json.JSONException;
import org.json.JSONObject;

public class a implements d {
   public double a = 1.0;
   public int a = 50;
   public String a = "";
   public JSONObject a = null;
   public boolean a = false;
   public int b = 60;
   public int c = 4;

   public static a a(JSONObject var0) {
      if (var0 == null) {
         return null;
      } else {
         a var2 = new a();
         if (var0.has("enable")) {
            var2.a = var0.optBoolean("enable");
         }

         if (var0.has("sample_ratio")) {
            var2.a = var0.optDouble("sample_ratio");
         }

         String var3 = var0.optString("endpoint");
         if (!TextUtils.isEmpty(var3)) {
            var2.a = var3;
         }

         int var1 = var0.optInt("batch_report_max_size", 50);
         var2.a = var1;
         if (var1 <= 0) {
            var2.a = 50;
         }

         var1 = var0.optInt("batch_report_interval_time", 60);
         var2.b = var1;
         if (var1 <= 0) {
            var2.b = 60;
         }

         var1 = var0.optInt("max_reports_per_minute", 4);
         var2.c = var1;
         if (var1 <= 0) {
            var2.c = 4;
         }

         var2.a = var0;
         return var2;
      }
   }

   private boolean a(a var1) {
      boolean var2;
      if (this.a == var1.a && this.a == var1.a && TextUtils.equals(this.a, var1.a) && this.a == var1.a && this.b == var1.b && this.c == var1.c) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void a(SharedPreferences.Editor var1) {
      JSONObject var2 = this.a;
      if (var2 != null) {
         var1.putString("observable_config", var2.toString());
      } else {
         var1.remove("observable_config");
      }

   }

   public void a(SharedPreferences var1) {
      String var2 = var1.getString("observable_config", (String)null);
      if (!TextUtils.isEmpty(var2)) {
         try {
            JSONObject var4 = new JSONObject(var2);
            a var5 = a(var4);
            this.a = var5.a;
            this.a = var5.a;
            this.a = var5.a;
            this.a = var5.a;
            this.b = var5.b;
            this.c = var5.c;
            this.a = var5.a;
         } catch (JSONException var3) {
         }
      }

   }

   public boolean b(a var1) {
      JSONObject var2;
      if (var1 == null) {
         if (!this.a) {
            return false;
         }

         this.a = false;
         var2 = null;
      } else {
         if (this.a(var1)) {
            return false;
         }

         this.a = var1.a;
         this.a = var1.a;
         this.a = var1.a;
         this.a = var1.a;
         this.b = var1.b;
         this.c = var1.c;
         var2 = var1.a;
      }

      this.a = var2;
      return true;
   }
}
