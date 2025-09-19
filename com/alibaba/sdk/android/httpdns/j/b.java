package com.alibaba.sdk.android.httpdns.j;

import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;

public class b {
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private c.a a = new c.a(this) {
      final b a;

      {
         this.a = var1;
      }

      public Socket a() {
         return new Socket();
      }
   };
   private List<IPRankingBean> a;
   private final ConcurrentSkipListSet<String> a = new ConcurrentSkipListSet();

   public b(com.alibaba.sdk.android.httpdns.f.b var1) {
      this.a = var1;
   }

   private IPRankingBean a(String var1) {
      List var2 = this.a;
      if (var2 != null && var2.size() > 0) {
         Iterator var4 = (new ArrayList(this.a)).iterator();

         while(var4.hasNext()) {
            IPRankingBean var3 = (IPRankingBean)var4.next();
            if (var1.equals(var3.getHostName())) {
               return var3;
            }
         }
      }

      return null;
   }

   public void a(String var1, String[] var2, a var3) {
      if (!this.a.d()) {
         IPRankingBean var6 = this.a(var1);
         if (var6 != null && var2 != null && var2.length > 1) {
            if (this.a.contains(var1)) {
               return;
            }

            this.a.add(var1);

            try {
               ExecutorService var8 = this.a.c();
               c.a var5 = this.a;
               a var4 = new a(this, var3) {
                  final a a;
                  final b a;

                  {
                     this.a = var1;
                     this.a = var2;
                  }

                  public void a(String var1, String[] var2) {
                     this.a.a.remove(var1);
                     a var3 = this.a;
                     if (var3 != null) {
                        var3.a(var1, var2);
                     }

                  }
               };
               c var7 = new c(var5, var1, var2, var6, var4);
               var8.execute(var7);
            } catch (Exception var9) {
               this.a.remove(var1);
            }
         }

      }
   }

   public void a(List<IPRankingBean> var1) {
      this.a = var1;
   }
}
