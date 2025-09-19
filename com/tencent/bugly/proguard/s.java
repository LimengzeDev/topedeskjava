package com.tencent.bugly.proguard;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Build.VERSION;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.List;

public class s {
   public static boolean a;
   public static r b;
   private static int c;
   private static long d;
   private static long e;
   private static long f;
   private static int g;
   private static long h;
   private static long i;
   private static long j;
   private static Application.ActivityLifecycleCallbacks k;
   private static Class<?> l;
   private static boolean m;

   // $FF: synthetic method
   static String a(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(ap.a());
      var2.append("  ");
      var2.append(var0);
      var2.append("  ");
      var2.append(var1);
      var2.append("\n");
      return var2.toString();
   }

   public static void a() {
      r var0 = b;
      if (var0 != null) {
         var0.a(2, false);
      }

   }

   public static void a(long var0) {
      long var2 = var0;
      if (var0 < 0L) {
         var2 = ac.a().c().p;
      }

      f = var2;
   }

   public static void a(Context var0) {
      if (a && var0 != null) {
         Application var1 = null;
         if (VERSION.SDK_INT >= 14) {
            if (var0.getApplicationContext() instanceof Application) {
               var1 = (Application)var0.getApplicationContext();
            }

            if (var1 != null) {
               label48: {
                  Exception var10000;
                  label46: {
                     boolean var10001;
                     Application.ActivityLifecycleCallbacks var4;
                     try {
                        var4 = k;
                     } catch (Exception var3) {
                        var10000 = var3;
                        var10001 = false;
                        break label46;
                     }

                     if (var4 == null) {
                        break label48;
                     }

                     try {
                        var1.unregisterActivityLifecycleCallbacks(var4);
                        break label48;
                     } catch (Exception var2) {
                        var10000 = var2;
                        var10001 = false;
                     }
                  }

                  Exception var5 = var10000;
                  if (!al.a(var5)) {
                     var5.printStackTrace();
                  }
               }
            }
         }

         a = false;
      }

   }

   public static void a(Context var0, BuglyStrategy var1) {
      if (!a) {
         m = aa.a(var0).f;
         b = new r(var0, m);
         a = true;
         long var2;
         if (var1 != null) {
            l = var1.getUserInfoActivity();
            var2 = var1.getAppReportDelay();
         } else {
            var2 = 0L;
         }

         if (var2 <= 0L) {
            c(var0, var1);
         } else {
            ak.a().a(new Runnable(var0, var1) {
               final Context a;
               final BuglyStrategy b;

               {
                  this.a = var1;
                  this.b = var2;
               }

               public final void run() {
                  s.c(this.a, this.b);
               }
            }, var2);
         }
      }
   }

   public static void a(StrategyBean var0, boolean var1) {
      r var2 = b;
      if (var2 != null && !var1) {
         var2.b();
      }

      if (var0 != null) {
         if (var0.p > 0L) {
            e = var0.p;
         }

         if (var0.u > 0) {
            c = var0.u;
         }

         if (var0.v > 0L) {
            d = var0.v;
         }

      }
   }

   private static void c(Context var0, BuglyStrategy var1) {
      boolean var3;
      boolean var4;
      if (var1 != null) {
         var4 = var1.recordUserInfoOnceADay();
         var3 = var1.isEnableUserInfo();
      } else {
         var3 = true;
         var4 = false;
      }

      aa var11;
      if (var4) {
         boolean var13;
         label78: {
            var11 = aa.a(var0);
            List var7 = r.a(var11.d);
            if (var7 != null) {
               for(int var2 = 0; var2 < var7.size(); ++var2) {
                  UserInfoBean var8 = (UserInfoBean)var7.get(var2);
                  if (var8.n.equals(var11.o) && var8.b == 1) {
                     long var5 = ap.b();
                     if (var5 <= 0L) {
                        break;
                     }

                     if (var8.e >= var5) {
                        if (var8.f <= 0L) {
                           b.b();
                        }

                        var13 = false;
                        break label78;
                     }
                  }
               }
            }

            var13 = true;
         }

         if (!var13) {
            return;
         }

         var3 = false;
      }

      var11 = aa.b();
      if (var11 != null && z.a()) {
         var11.a(0, true);
      }

      if (var3) {
         Application var12 = null;
         if (VERSION.SDK_INT >= 14) {
            if (var0.getApplicationContext() instanceof Application) {
               var12 = (Application)var0.getApplicationContext();
            }

            if (var12 != null) {
               try {
                  if (k == null) {
                     a var10 = new a();
                     k = var10;
                  }

                  var12.registerActivityLifecycleCallbacks(k);
               } catch (Exception var9) {
                  if (!al.a(var9)) {
                     var9.printStackTrace();
                  }
               }
            }
         }
      }

      if (m) {
         i = System.currentTimeMillis();
         b.a(1, false);
         al.a("[session] launch app, new start");
         b.a();
         b.a(21600000L);
      }

   }

   // $FF: synthetic method
   static int g() {
      int var0 = g++;
      return var0;
   }

   static final class a implements Application.ActivityLifecycleCallbacks {
      public final void onActivityCreated(Activity var1, Bundle var2) {
         String var3 = var1.getClass().getName();
         if (s.l == null || s.l.getName().equals(var3)) {
            al.c(">>> %s onCreated <<<", var3);
            aa var4 = aa.b();
            if (var4 != null) {
               var4.L.add(s.a(var3, "onCreated"));
            }

         }
      }

      public final void onActivityDestroyed(Activity var1) {
         String var3 = var1.getClass().getName();
         if (s.l == null || s.l.getName().equals(var3)) {
            al.c(">>> %s onDestroyed <<<", var3);
            aa var2 = aa.b();
            if (var2 != null) {
               var2.L.add(s.a(var3, "onDestroyed"));
            }

         }
      }

      public final void onActivityPaused(Activity var1) {
         String var2 = var1.getClass().getName();
         if (s.l == null || s.l.getName().equals(var2)) {
            al.c(">>> %s onPaused <<<", var2);
            aa var3 = aa.b();
            if (var3 != null) {
               var3.L.add(s.a(var2, "onPaused"));
               var3.A = System.currentTimeMillis();
               var3.B = var3.A - var3.z;
               s.h = var3.A;
               if (var3.B < 0L) {
                  var3.B = 0L;
               }

               var3.y = "background";
            }
         }
      }

      public final void onActivityResumed(Activity var1) {
         String var6 = var1.getClass().getName();
         if (s.l == null || s.l.getName().equals(var6)) {
            al.c(">>> %s onResumed <<<", var6);
            aa var7 = aa.b();
            if (var7 != null) {
               var7.L.add(s.a(var6, "onResumed"));
               var7.y = var6;
               var7.z = System.currentTimeMillis();
               var7.C = var7.z - s.i;
               long var4 = var7.z - s.h;
               long var2;
               if (s.f > 0L) {
                  var2 = s.f;
               } else {
                  var2 = s.e;
               }

               if (var4 > var2) {
                  var7.c();
                  s.g();
                  al.a("[session] launch app one times (app in background %d seconds and over %d seconds)", var4 / 1000L, s.e / 1000L);
                  if (s.g % s.c == 0) {
                     s.b.a(4, s.m);
                     return;
                  }

                  s.b.a(4, false);
                  var2 = System.currentTimeMillis();
                  if (var2 - s.j > s.d) {
                     s.j = var2;
                     al.a("add a timer to upload hot start user info");
                     if (s.m) {
                        r var8 = s.b;
                        var2 = s.d;
                        ak.a().a(var8.new a((UserInfoBean)null, true), var2);
                     }
                  }
               }

            }
         }
      }

      public final void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      }

      public final void onActivityStarted(Activity var1) {
         al.c(">>> %s onStart <<<", var1.getClass().getName());
         aa.b().a(var1.hashCode(), true);
      }

      public final void onActivityStopped(Activity var1) {
         al.c(">>> %s onStop <<<", var1.getClass().getName());
         aa.b().a(var1.hashCode(), false);
      }
   }
}
