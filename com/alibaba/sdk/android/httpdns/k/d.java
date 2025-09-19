package com.alibaba.sdk.android.httpdns.k;

import java.io.BufferedReader;

public class d<T> {
   private e a;
   private j<T> a;

   protected d() {
   }

   public d(e var1, j<T> var2) {
      this.a = var1;
      this.a = var2;
   }

   public static StringBuilder a(BufferedReader var0) {
      StringBuilder var1 = new StringBuilder();

      while(true) {
         String var2 = var0.readLine();
         if (var2 == null) {
            return var1;
         }

         var1.append(var2);
      }
   }

   public e a() {
      return this.a;
   }

   public T a() {
      // $FF: Couldn't be decompiled
   }
}
