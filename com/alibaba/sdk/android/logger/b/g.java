package com.alibaba.sdk.android.logger.b;

public class g {
   private String a;

   public g(String var1) {
      this.a = var1;
      if (var1 == null) {
         this.a = "default";
      }

   }

   public String a(Object var1) {
      StringBuilder var2;
      String var3;
      if (var1 == null) {
         var3 = "";
      } else if (var1 instanceof Class) {
         var3 = ((Class)var1).getSimpleName();
      } else if (var1 instanceof String) {
         var3 = (String)var1;
      } else {
         var2 = new StringBuilder();
         var2.append(var1.getClass().getSimpleName());
         var2.append("@");
         var2.append(var1.hashCode());
         var3 = var2.toString();
      }

      var2 = new StringBuilder();
      var2.append(this.a);
      var2.append("_");
      var2.append(var3);
      return var2.toString();
   }
}
