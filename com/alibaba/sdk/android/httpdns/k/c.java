package com.alibaba.sdk.android.httpdns.k;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

public class c extends Exception {
   private final int a;

   private c(int var1, String var2) {
      super(var2);
      this.a = var1;
   }

   public static c a(int var0, String var1) {
      return new c(var0, a(var1));
   }

   private static String a(String var0) {
      String var3;
      try {
         JSONObject var1 = new JSONObject(var0);
         var3 = var1.getString("code");
      } catch (JSONException var2) {
         return var0;
      }

      var0 = var3;
      return var0;
   }

   public int a() {
      return this.a;
   }

   public boolean a() {
      String var2 = this.getMessage();
      boolean var1;
      if (!"UnsignedInterfaceDisabled".equals(var2) && !"InvalidAccount".equals(var2) && !"AccountNotExists".equals(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean b() {
      String var2 = this.getMessage();
      boolean var1;
      if (!"UnsignedInterfaceDisabled".equals(var2) && !"SignatureExpired".equals(var2) && !"InvalidSignature".equals(var2) && !"InvalidAccount".equals(var2) && !"AccountNotExists".equals(var2) && !"InvalidDuration".equals(var2) && !"InvalidHost".equals(var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean c() {
      String var2 = this.getMessage();
      boolean var1;
      if (!"UnsignedInterfaceDisabled".equals(var2) && !"SignatureExpired".equals(var2) && !"InvalidSignature".equals(var2) && !"InvalidAccount".equals(var2) && !"AccountNotExists".equals(var2) && !"InvalidDuration".equals(var2) && !"InvalidHost".equals(var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         c var3 = (c)var1;
         if (this.a != var3.a || !this.getMessage().equals(var3.getMessage())) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.a, this.getMessage()});
   }
}
