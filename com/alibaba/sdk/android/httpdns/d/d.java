package com.alibaba.sdk.android.httpdns.d;

public class d {
   private static final int[] a;
   private static final String[] a = new String[]{"47.56.234.194", "47.56.119.115"};
   private static final int[] b;
   private static final String[] b = new String[]{"240b:4000:f10::178", "240b:4000:f10::188"};
   private static final String[] c = new String[]{"resolvers-hk.httpdns.aliyuncs.com"};
   private static final String[] d = new String[]{"resolvers-hk.httpdns.aliyuncs.com"};

   public static com.alibaba.sdk.android.httpdns.c.b a() {
      return new com.alibaba.sdk.android.httpdns.c.b(a, a, b, b, "hk");
   }

   public static com.alibaba.sdk.android.httpdns.c.b b() {
      String[] var1 = c;
      int[] var0 = com.alibaba.sdk.android.httpdns.p.a.a;
      return new com.alibaba.sdk.android.httpdns.c.b(var1, var0, d, var0, "hk");
   }
}
