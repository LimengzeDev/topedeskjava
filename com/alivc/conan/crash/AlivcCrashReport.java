package com.alivc.conan.crash;

import android.os.AsyncTask;
import android.os.Process;
import android.text.TextUtils;
import com.alivc.conan.AlivcConan;
import com.alivc.conan.a;
import com.alivc.conan.event.AlivcEventReporter;
import com.alivc.conan.log.AlivcLog;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

final class AlivcCrashReport extends AlivcConan {
   private AlivcEventReporter a;
   private AlivcLog b;
   private AlivcCrashConfig c;
   private List<String> d;
   private String e;
   private List<String> f;

   public AlivcCrashReport(AlivcCrashConfig var1) {
      try {
         this.c = var1;
         ArrayList var2 = new ArrayList();
         this.d = Collections.synchronizedList(var2);
         var2 = new ArrayList();
         this.f = Collections.synchronizedList(var2);
         if (!TextUtils.isEmpty(var1.getCrashFilter())) {
            this.d.add(var1.getCrashFilter());
         }

         this.b = AlivcLog.getLogInstanceById(var1.getAlivcLogId());
         this.a = AlivcEventReporter.getEventReporterById(var1.getEventReportId());
         File var5 = new File(com.alivc.conan.a.a, "crash");
         this.e = var5.getAbsolutePath();
         this.a();
      } finally {
         return;
      }

   }

   private String a(String var1) {
      boolean var3 = TextUtils.isEmpty(var1);
      Object var5 = null;
      if (var3) {
         return null;
      } else {
         File var6 = com.alivc.conan.a.a;
         boolean var2;
         if (!var6.exists() && !var6.mkdir()) {
            var2 = false;
         } else {
            var2 = true;
         }

         String var4 = (String)var5;
         if (var2) {
            var6 = new File(var6, "crash");
            if (!var6.exists() && !var6.mkdir()) {
               var2 = false;
            } else {
               var2 = true;
            }

            var4 = (String)var5;
            if (var2) {
               File var8 = new File(var6, String.format("Crash_%s_Android.txt", var1));
               var8.deleteOnExit();

               try {
                  var8.createNewFile();
               } catch (IOException var7) {
               }

               var4 = var8.getAbsolutePath();
            }
         }

         return var4;
      }
   }

   private String a(String var1, long var2, String var4, String var5) {
      StringBuilder var6 = new StringBuilder();
      var6.append(this.b());
      var6.append("\n");
      var6.append("Application Specific Information:\n");
      var6.append("*** Terminating app due to uncaught exception, reason:\n");
      var6.append(var1);
      var6.append("\n");
      var6.append("Last Exception Backtrace:\n");
      var6.append(var5);
      var6.append("\n");
      var6.append("Binary Images:\n");
      var6.append("ThreadID: ");
      var6.append(var2);
      var6.append("\n");
      var6.append("ThreadName: ");
      var6.append(var4);
      var6.append("\n");
      var6.append("CPU Info: ");
      var6.append(com.alivc.conan.a.h());
      var6.append("\n");
      var6.append("CPU Processor: ");
      var6.append(com.alivc.conan.a.i());
      var6.append("\n");
      var6.append("GPU Info: ");
      var6.append(com.alivc.conan.a.j());
      var6.append("\n");
      Iterator var7 = this.f.iterator();

      while(var7.hasNext()) {
         var1 = (String)var7.next();
         if (!TextUtils.isEmpty(var1)) {
            var6.append(var1);
            var6.append("\n");
         }
      }

      return var6.toString();
   }

   private void a() {
      (new AsyncTask<Void, Integer, Void>(this) {
         final AlivcCrashReport a;

         {
            this.a = var1;
         }

         protected Void a(Void... var1) {
            if (this.a.b != null && !TextUtils.isEmpty(this.a.e)) {
               this.a.b.uploadFile(this.a.e, (String)null);
            }

            return null;
         }

         // $FF: synthetic method
         protected Object doInBackground(Object[] var1) {
            return this.a((Void[])var1);
         }
      }).execute(new Void[0]);
   }

   private String b() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TraceId: ");
      var1.append(this.c.getCrashTraceId());
      var1.append("\n");
      var1.append("Process: ");
      var1.append(Process.myPid());
      var1.append("\n");
      var1.append("Path: ");
      var1.append(this.e);
      var1.append("\n");
      var1.append("SDK Version: ");
      var1.append("2.0");
      var1.append("\n");
      var1.append("Harware Model: ");
      var1.append(com.alivc.conan.a.n());
      var1.append("\n");
      var1.append("OS Version: ");
      var1.append(com.alivc.conan.a.o());
      var1.append("\n");
      var1.append("Date/Time: ");
      var1.append(com.alivc.conan.a.p());
      var1.append("\n");
      return var1.toString();
   }

   public void addCrashFilter(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.d.add(var1);
      }

   }

   public void addCrashInfo(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.f.add(var1);
      }

   }

   public void removeCrashFilter(String var1) {
      if (!TextUtils.isEmpty(var1) && this.d.contains(var1)) {
         this.d.remove(var1);
      }

   }

   public void reportCrashWithException(String var1, String var2, long var3, String var5, String var6) {
      String var10 = var6;
      if (TextUtils.isEmpty(var6)) {
         var10 = com.alivc.conan.a.p();
      }

      boolean var8 = false;

      int var9;
      boolean var10001;
      try {
         var9 = this.d.size();
      } catch (Throwable var67) {
         var10001 = false;
         return;
      }

      boolean var7 = true;
      if (var9 > 0) {
         label623: {
            Iterator var70;
            try {
               var70 = this.d.iterator();
            } catch (Throwable var65) {
               var10001 = false;
               return;
            }

            while(true) {
               var7 = var8;

               try {
                  if (!var70.hasNext()) {
                     break label623;
                  }

                  String var11 = (String)var70.next();
                  if (var1.contains(var11) || var2.contains(var11)) {
                     break;
                  }
               } catch (Throwable var66) {
                  var10001 = false;
                  return;
               }
            }

            var7 = true;
         }
      }

      if (var7) {
         try {
            var6 = this.a(var10);
            var2 = this.a(var1, var3, var5, var2);
            if (this.a != null) {
               HashMap var69 = new HashMap();
               var69.put("cr", var1);
               var69.put("lf", var6);
               this.a.flushEvent(6005, var69);
            }
         } catch (Throwable var64) {
            var10001 = false;
            return;
         }

         AlivcLog var68;
         try {
            var68 = this.b;
         } catch (Throwable var63) {
            var10001 = false;
            return;
         }

         if (var68 != null) {
            try {
               var68.saveCrashInfoToLog(var6, var2);
               this.b.uploadFile(this.e, (String)null);
            } catch (Throwable var62) {
               var10001 = false;
               return;
            }
         }

         try {
            Thread.sleep(300L);
         } catch (Throwable var61) {
            var10001 = false;
            return;
         }

      }
   }

   public void updateTraceId(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         AlivcCrashConfig var2 = this.c;
         if (var2 != null) {
            var2.setCrashTraceId(var1);
         }
      }

   }
}
