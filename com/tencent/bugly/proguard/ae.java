package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ae {
   public static bq a(Context param0, int param1, byte[] param2) {
      // $FF: Couldn't be decompiled
   }

   public static br a(byte[] var0) {
      Object var1 = null;
      if (var0 != null) {
         Throwable var10000;
         label86: {
            boolean var10001;
            br var9;
            Object var11;
            try {
               e var2 = new e();
               var2.b();
               var2.a("utf-8");
               var2.a(var0);
               var9 = new br();
               var11 = var2.b("detail", var9);
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label86;
            }

            var9 = (br)var1;

            label77:
            try {
               if (br.class.isInstance(var11)) {
                  var9 = (br)br.class.cast(var11);
               }

               return var9;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label77;
            }
         }

         Throwable var10 = var10000;
         if (!al.b(var10)) {
            var10.printStackTrace();
         }
      }

      return null;
   }

   public static bu a(UserInfoBean var0) {
      if (var0 == null) {
         return null;
      } else {
         bu var3 = new bu();
         var3.a = var0.e;
         var3.e = var0.j;
         var3.d = var0.c;
         var3.c = var0.d;
         boolean var2;
         if (var0.o == 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3.h = var2;
         int var1 = var0.b;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 8) {
                        if (var0.b < 10 || var0.b >= 20) {
                           al.e("unknown uinfo type %d ", var0.b);
                           return null;
                        }

                        var3.b = (byte)var0.b;
                     } else {
                        var3.b = 8;
                     }
                  } else {
                     var3.b = 3;
                  }
               } else {
                  var3.b = 2;
               }
            } else {
               var3.b = 4;
            }
         } else {
            var3.b = 1;
         }

         var3.f = new HashMap();
         StringBuilder var4;
         Map var5;
         if (var0.p >= 0) {
            var5 = var3.f;
            var4 = new StringBuilder();
            var4.append(var0.p);
            var5.put("C01", var4.toString());
         }

         if (var0.q >= 0) {
            var5 = var3.f;
            var4 = new StringBuilder();
            var4.append(var0.q);
            var5.put("C02", var4.toString());
         }

         Map var6;
         StringBuilder var7;
         Iterator var8;
         Map.Entry var10;
         if (var0.r != null && var0.r.size() > 0) {
            var8 = var0.r.entrySet().iterator();

            while(var8.hasNext()) {
               var10 = (Map.Entry)var8.next();
               var6 = var3.f;
               var7 = new StringBuilder("C03_");
               var7.append((String)var10.getKey());
               var6.put(var7.toString(), var10.getValue());
            }
         }

         if (var0.s != null && var0.s.size() > 0) {
            var8 = var0.s.entrySet().iterator();

            while(var8.hasNext()) {
               var10 = (Map.Entry)var8.next();
               var6 = var3.f;
               var7 = new StringBuilder("C04_");
               var7.append((String)var10.getKey());
               var6.put(var7.toString(), var10.getValue());
            }
         }

         var5 = var3.f;
         var4 = new StringBuilder();
         var4.append(var0.l ^ true);
         var5.put("A36", var4.toString());
         Map var9 = var3.f;
         StringBuilder var11 = new StringBuilder();
         var11.append(var0.g);
         var9.put("F02", var11.toString());
         var5 = var3.f;
         var4 = new StringBuilder();
         var4.append(var0.h);
         var5.put("F03", var4.toString());
         var9 = var3.f;
         var11 = new StringBuilder();
         var11.append(var0.j);
         var9.put("F04", var11.toString());
         var5 = var3.f;
         var4 = new StringBuilder();
         var4.append(var0.i);
         var5.put("F05", var4.toString());
         var9 = var3.f;
         var11 = new StringBuilder();
         var11.append(var0.m);
         var9.put("F06", var11.toString());
         var5 = var3.f;
         var4 = new StringBuilder();
         var4.append(var0.k);
         var5.put("F10", var4.toString());
         al.c("summary type %d vm:%d", var3.b, var3.f.size());
         return var3;
      }
   }

   public static <T extends m> T a(byte[] var0, Class<T> var1) {
      if (var0 != null && var0.length > 0) {
         label35:
         try {
            m var2 = (m)var1.newInstance();
            k var5 = new k(var0);
            var5.a("utf-8");
            var2.a(var5);
            return var2;
         } catch (Throwable var4) {
            if (!al.b(var4)) {
               var4.printStackTrace();
            }
            break label35;
         }
      }

      return null;
   }

   public static byte[] a(m var0) {
      try {
         l var1 = new l();
         var1.a("utf-8");
         var0.a(var1);
         byte[] var4 = new byte[var1.a.position()];
         System.arraycopy(var1.a.array(), 0, var4, 0, var1.a.position());
         return var4;
      } catch (Throwable var3) {
         if (!al.b(var3)) {
            var3.printStackTrace();
         }

         return null;
      }
   }

   public static byte[] a(Object var0) {
      try {
         e var1 = new e();
         var1.b();
         var1.a("utf-8");
         var1.c();
         var1.b("RqdServer");
         var1.c("sync");
         var1.a("detail", var0);
         byte[] var4 = var1.a();
         return var4;
      } catch (Throwable var3) {
         if (!al.b(var3)) {
            var3.printStackTrace();
         }

         return null;
      }
   }
}
