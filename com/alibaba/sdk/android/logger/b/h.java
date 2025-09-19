package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;

public class h implements com.alibaba.sdk.android.logger.interceptor.d {
   private static final String[] a = new String[]{"null"};
   private static final String[] b = new String[]{"[]"};
   private com.alibaba.sdk.android.logger.a.a c;

   public h(com.alibaba.sdk.android.logger.a.a var1) {
      this.c = var1;
   }

   private String[] a(Object[] var1) {
      if (var1 == null) {
         return a;
      } else if (var1.length == 0) {
         return b;
      } else {
         String[] var3 = new String[var1.length];

         for(int var2 = 0; var2 < var1.length; ++var2) {
            var3[var2] = this.c.a(var1[var2]);
         }

         return var3;
      }
   }

   private String[] a(String[] var1) {
      ArrayList var9 = new ArrayList();
      StringBuilder var6 = new StringBuilder();
      int var4 = 0;

      boolean var3;
      for(boolean var2 = true; var4 < var1.length; var2 = var3) {
         String var7 = var1[var4];
         String var8 = var7;
         if (var7 == null) {
            var8 = "";
         }

         if (!var2) {
            var6.append(" ");
         } else {
            var2 = false;
         }

         StringBuilder var11;
         if (var8.contains("\n")) {
            String[] var10 = var8.split("\n");
            int var5 = 0;

            while(true) {
               var11 = var6;
               var3 = var2;
               if (var5 >= var10.length) {
                  break;
               }

               var6.append(var10[var5]);
               if (var5 < var10.length - 1) {
                  var9.add(var6.toString());
                  var11 = new StringBuilder();
                  var3 = var2;
               } else {
                  var11 = var6;
                  var3 = var2;
                  if (var5 == var10.length - 1) {
                     var11 = var6;
                     var3 = var2;
                     if (var8.endsWith("\n")) {
                        var9.add(var6.toString());
                        var11 = new StringBuilder();
                        var3 = true;
                     }
                  }
               }

               ++var5;
               var6 = var11;
               var2 = var3;
            }
         } else {
            var6.append(var8);
            var3 = var2;
            var11 = var6;
         }

         ++var4;
         var6 = var11;
      }

      var9.add(var6.toString());
      return (String[])var9.toArray(new String[0]);
   }

   public void a(LogLevel var1, String var2, Object[] var3, ILogger var4) {
      String[] var6 = this.a(this.a(var3));

      for(int var5 = 0; var5 < var6.length; ++var5) {
         var4.print(var1, var2, var6[var5]);
      }

   }
}
