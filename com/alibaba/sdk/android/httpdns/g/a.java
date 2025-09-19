package com.alibaba.sdk.android.httpdns.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

public class a {
   private Context a;
   private String a;
   private final ArrayList<c> a;
   private final ExecutorService a;

   private a() {
      this.a = "None_Network";
      this.a = new ArrayList();
      this.a = com.alibaba.sdk.android.httpdns.p.c.a("network");
   }

   // $FF: synthetic method
   a(Object var1) {
      this();
   }

   private static int a(Context var0, String var1) {
      return var0.checkPermission(var1, Process.myPid(), Process.myUid());
   }

   public static a a() {
      return a.b.a;
   }

   private String a() {
      String var2 = "None_Network";

      String var7;
      label48: {
         Exception var10000;
         label42: {
            boolean var10001;
            NetworkInfo var4;
            try {
               var4 = ((ConnectivityManager)this.a.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label42;
            }

            if (var4 == null) {
               return "None_Network";
            }

            try {
               if (var4.isAvailable() && var4.isConnected()) {
                  var7 = var4.getTypeName();
                  if (HttpDnsLog.a()) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("[detectCurrentNetwork] - Network name:");
                     var3.append(var7);
                     var3.append(" subType name: ");
                     var3.append(var4.getSubtypeName());
                     HttpDnsLog.a(var3.toString());
                  }
                  break label48;
               }

               return "None_Network";
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var1 = var10000;
         var1.printStackTrace();
         return "None_Network";
      }

      if (var7 == null) {
         var7 = var2;
      }

      return var7;
   }

   // $FF: synthetic method
   static String a(a var0) {
      return var0.a();
   }

   // $FF: synthetic method
   static String a(a var0, String var1) {
      var0.a = var1;
      return var1;
   }

   // $FF: synthetic method
   static ArrayList a(a var0) {
      return var0.a;
   }

   // $FF: synthetic method
   static boolean a(Context var0) {
      return b(var0);
   }

   // $FF: synthetic method
   static String b(a var0) {
      return var0.a;
   }

   private static boolean b(Context var0) {
      boolean var2 = false;

      int var1;
      try {
         var1 = a(var0, "android.permission.ACCESS_NETWORK_STATE");
      } catch (Throwable var4) {
         HttpDnsLog.b("check network info permission fail", var4);
         return false;
      }

      if (var1 == 0) {
         var2 = true;
      }

      return var2;
   }

   public void a(Context var1) {
      if (var1 != null) {
         if (this.a == null) {
            this.a = var1.getApplicationContext();
            BroadcastReceiver var2 = new BroadcastReceiver(this) {
               final a a;

               {
                  this.a = var1;
               }

               public void onReceive(Context var1, Intent var2) {
                  try {
                     ExecutorService var4 = this.a.a;
                     Runnable var3 = new Runnable(this, var2, var1) {
                        final Context a;
                        final Intent a;
                        final <undefinedtype> a;

                        {
                           this.a = var1;
                           this.a = var2;
                           this.a = var3;
                        }

                        public void run() {
                           // $FF: Couldn't be decompiled
                        }
                     };
                     var4.execute(var3);
                  } catch (Exception var5) {
                  }

               }
            };

            try {
               if (b(this.a)) {
                  IntentFilter var4 = new IntentFilter();
                  var4.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                  this.a.registerReceiver(var2, var4);
               }
            } catch (Exception var3) {
               var3.printStackTrace();
            }

         }
      } else {
         throw new IllegalStateException("Context can't be null");
      }
   }

   public void a(c var1) {
      this.a.add(var1);
   }

   private static class b {
      private static final a a = new a();
   }

   public interface c {
      void a(String var1);
   }
}
