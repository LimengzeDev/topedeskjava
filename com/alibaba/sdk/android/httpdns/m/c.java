package com.alibaba.sdk.android.httpdns.m;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.HashMap;

public class c {
   private int a = 300000;
   private final HashMap<String, b> a = new HashMap();

   public void a(String var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      var1 = CommonUtil.fixRegion(var1);
      b var6 = new b(var1, var2, var3, var4, var5);
      this.a.put(var1, var6);
   }

   public int[] a(String var1) {
      var1 = CommonUtil.fixRegion(var1);
      b var2 = (b)this.a.get(var1);
      return var2 != null && var2.a() + (long)this.a >= System.currentTimeMillis() ? var2.a() : null;
   }

   public String[] a(String var1) {
      var1 = CommonUtil.fixRegion(var1);
      b var2 = (b)this.a.get(var1);
      return var2 != null && var2.a() + (long)this.a >= System.currentTimeMillis() ? var2.a() : null;
   }

   public int[] b(String var1) {
      var1 = CommonUtil.fixRegion(var1);
      b var2 = (b)this.a.get(var1);
      return var2 != null && var2.a() + (long)this.a >= System.currentTimeMillis() ? var2.b() : null;
   }

   public String[] b(String var1) {
      var1 = CommonUtil.fixRegion(var1);
      b var2 = (b)this.a.get(var1);
      return var2 != null && var2.a() + (long)this.a >= System.currentTimeMillis() ? var2.b() : null;
   }
}
