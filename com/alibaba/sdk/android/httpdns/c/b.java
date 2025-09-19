package com.alibaba.sdk.android.httpdns.c;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

public class b {
   private String a;
   private int[] a;
   private String[] a;
   private int[] b;
   private String[] b;

   public b(String[] var1, int[] var2, String[] var3, int[] var4, String var5) {
      String[] var6 = var1;
      if (var1 == null) {
         var6 = new String[0];
      }

      this.a = var6;
      this.a = var2;
      this.a = var5;
      var1 = var3;
      if (var3 == null) {
         var1 = new String[0];
      }

      this.b = var1;
      this.b = var4;
   }

   public String a() {
      return this.a;
   }

   public boolean a(b var1) {
      boolean var2;
      if (Arrays.equals(this.a, var1.a) && Arrays.equals(this.a, var1.a) && Arrays.equals(this.b, var1.b) && Arrays.equals(this.b, var1.b) && CommonUtil.equals(this.a, var1.a)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean a(String var1, String[] var2, int[] var3) {
      if (CommonUtil.isSameServer(this.a, this.a, var2, var3) && var1.equals(this.a)) {
         return false;
      } else {
         this.a = var1;
         this.a = var2;
         this.a = var3;
         return true;
      }
   }

   public boolean a(String var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      boolean var7 = CommonUtil.isSameServer(this.a, this.a, var2, var3);
      boolean var6 = CommonUtil.isSameServer(this.b, this.b, var4, var5);
      if (var7 && var6 && var1.equals(this.a)) {
         return false;
      } else {
         this.a = var1;
         this.a = var2;
         this.a = var3;
         this.b = var4;
         this.b = var5;
         return true;
      }
   }

   public boolean a(String[] var1, int[] var2) {
      if (CommonUtil.isSameServer(this.b, this.b, var1, var2)) {
         return false;
      } else {
         this.b = var1;
         this.b = var2;
         return true;
      }
   }

   public int[] a() {
      return this.b;
   }

   public String[] a() {
      return this.b;
   }

   public int[] b() {
      return this.a;
   }

   public String[] b() {
      return this.a;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         b var3 = (b)var1;
         if (!Arrays.equals(this.a, var3.a) || !Arrays.equals(this.a, var3.a) || !Arrays.equals(this.b, var3.b) || !Arrays.equals(this.b, var3.b) || !CommonUtil.equals(this.a, var3.a)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return (((Arrays.hashCode(new Object[]{this.a}) * 31 + Arrays.hashCode(this.a)) * 31 + Arrays.hashCode(this.a)) * 31 + Arrays.hashCode(this.b)) * 31 + Arrays.hashCode(this.b);
   }
}
