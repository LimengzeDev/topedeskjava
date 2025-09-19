package com.alibaba.sdk.android.httpdns;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.f.d;
import com.alibaba.sdk.android.httpdns.f.f;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

public class HttpDns {
   private static final d holder = new d(new f());

   public static HttpDnsService getService(Context var0) {
      Class var1 = HttpDns.class;
      synchronized(var1){}

      HttpDnsService var4;
      try {
         var4 = holder.a(var0, CommonUtil.getAccountId(var0), CommonUtil.getSecretKey(var0));
      } finally {
         ;
      }

      return var4;
   }

   public static HttpDnsService getService(Context var0, String var1) {
      Class var2 = HttpDns.class;
      synchronized(var2){}

      HttpDnsService var5;
      try {
         var5 = holder.a(var0, var1, (String)null);
      } finally {
         ;
      }

      return var5;
   }

   public static HttpDnsService getService(Context var0, String var1, String var2) {
      Class var3 = HttpDns.class;
      synchronized(var3){}

      HttpDnsService var6;
      try {
         var6 = holder.a(var0, var1, var2);
      } finally {
         ;
      }

      return var6;
   }

   public static void init(String var0, InitConfig var1) {
      InitConfig.addConfig(var0, var1);
   }

   @Deprecated
   public static void switchDnsService(boolean var0) {
      Class var1 = HttpDns.class;
      synchronized(var1){}
   }
}
