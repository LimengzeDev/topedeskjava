package com.alibaba.sdk.android.httpdns.log;

import android.util.Log;
import com.alibaba.sdk.android.httpdns.ILogger;
import java.util.HashSet;
import java.util.Iterator;

public class HttpDnsLog {
   private static final HashSet<ILogger> a = new HashSet();
   private static boolean a;

   public static void a(String var0) {
      if (a) {
         Log.d("httpdns", var0);
      }

      HashSet var1 = a;
      if (var1.size() > 0) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            ILogger var2 = (ILogger)var4.next();
            StringBuilder var3 = new StringBuilder();
            var3.append("[D]");
            var3.append(var0);
            var2.log(var3.toString());
         }
      }

   }

   public static void a(String var0, Throwable var1) {
      if (a) {
         Log.e("httpdns", var0, var1);
      }

      HashSet var2 = a;
      if (var2.size() > 0) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ILogger var4 = (ILogger)var3.next();
            StringBuilder var5 = new StringBuilder();
            var5.append("[E]");
            var5.append(var0);
            var4.log(var5.toString());
         }

         a(var1);
      }

   }

   private static void a(Throwable var0) {
      HashSet var1 = a;
      if (var1.size() > 0) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            ((ILogger)var2.next()).log(Log.getStackTraceString(var0));
         }
      }

   }

   public static boolean a() {
      return a;
   }

   public static void b(String var0) {
      if (a) {
         Log.e("httpdns", var0);
      }

      HashSet var1 = a;
      if (var1.size() > 0) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            ILogger var2 = (ILogger)var4.next();
            StringBuilder var3 = new StringBuilder();
            var3.append("[E]");
            var3.append(var0);
            var2.log(var3.toString());
         }
      }

   }

   public static void b(String var0, Throwable var1) {
      if (a) {
         Log.e("httpdns", var0, var1);
      }

      HashSet var2 = a;
      if (var2.size() > 0) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ILogger var5 = (ILogger)var3.next();
            StringBuilder var4 = new StringBuilder();
            var4.append("[W]");
            var4.append(var0);
            var5.log(var4.toString());
         }

         a(var1);
      }

   }

   public static void c(String var0) {
      if (a) {
         Log.i("httpdns", var0);
      }

      HashSet var1 = a;
      if (var1.size() > 0) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            ILogger var3 = (ILogger)var4.next();
            StringBuilder var2 = new StringBuilder();
            var2.append("[I]");
            var2.append(var0);
            var3.log(var2.toString());
         }
      }

   }

   public static void d(String var0) {
      if (a) {
         Log.w("httpdns", var0);
      }

      HashSet var1 = a;
      if (var1.size() > 0) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            ILogger var3 = (ILogger)var4.next();
            StringBuilder var2 = new StringBuilder();
            var2.append("[W]");
            var2.append(var0);
            var3.log(var2.toString());
         }
      }

   }

   public static void enable(boolean var0) {
      a = var0;
   }

   public static void removeLogger(ILogger var0) {
      if (var0 != null) {
         a.remove(var0);
      }

   }

   public static void setLogger(ILogger var0) {
      if (var0 != null) {
         a.add(var0);
      }

   }
}
