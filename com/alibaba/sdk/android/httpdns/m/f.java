package com.alibaba.sdk.android.httpdns.m;

import java.util.HashMap;

public class f {
   private final int a = 300000;
   private final Object a = new Object();
   private final HashMap<String, Long> a = new HashMap();

   public void a(String var1) {
      this.a.remove(var1);
   }

   public boolean a(String var1) {
      Long var2 = (Long)this.a.get(var1);
      if (var2 != null) {
         if (System.currentTimeMillis() - var2 > (long)this.a) {
            this.a(var1);
         }

         return false;
      } else {
         Object var16 = this.a;
         synchronized(var16){}

         Throwable var10000;
         boolean var10001;
         label153: {
            try {
               if ((Long)this.a.get(var1) != null) {
                  return false;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label153;
            }

            label147:
            try {
               this.a.put(var1, System.currentTimeMillis());
               return true;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label147;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
