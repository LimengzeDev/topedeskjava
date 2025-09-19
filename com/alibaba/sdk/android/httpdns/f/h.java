package com.alibaba.sdk.android.httpdns.f;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

public class h {
   private long a = 0L;
   private String a;

   public h(String var1) {
      this.a = var1;
   }

   public HashMap<String, String> a(String var1) {
      String var3 = this.a;
      Object var2 = null;
      if (var3 == null) {
         return null;
      } else {
         var3 = Long.toString(System.currentTimeMillis() / 1000L + 600L + this.a);
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("-");
         var4.append(this.a);
         var4.append("-");
         var4.append(var3);

         HashMap var6;
         String var7;
         try {
            var7 = CommonUtil.getMD5String(var4.toString());
         } catch (NoSuchAlgorithmException var5) {
            var6 = (HashMap)var2;
            return var6;
         }

         var6 = new HashMap();
         var6.put("t", var3);
         var6.put("s", var7);
         return var6;
      }
   }

   public void a(long var1) {
      this.a = var1 - System.currentTimeMillis() / 1000L;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public boolean a() {
      boolean var1;
      if (this.a != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
