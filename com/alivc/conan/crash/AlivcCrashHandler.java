package com.alivc.conan.crash;

import android.text.TextUtils;
import android.util.Log;
import com.alivc.conan.AlivcConan;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class AlivcCrashHandler extends AlivcConan {
   private Thread.UncaughtExceptionHandler a;
   private Thread.UncaughtExceptionHandler b;
   private Set<Throwable> c;
   private Map<String, AlivcCrashReport> d;
   private int e;

   private AlivcCrashHandler() {
      this.e = 100;
      this.c = new HashSet();
      this.d = Collections.synchronizedMap(new HashMap());
   }

   // $FF: synthetic method
   AlivcCrashHandler(Object var1) {
      this();
   }

   private void a() {
      if (this.a == null) {
         this.a = new Thread.UncaughtExceptionHandler(this) {
            final AlivcCrashHandler a;

            {
               this.a = var1;
            }

            public void uncaughtException(Thread var1, Throwable var2) {
               if (var2 != null) {
                  Iterator var5 = this.a.c.iterator();

                  while(var5.hasNext()) {
                     if ((Throwable)var5.next() == var2) {
                        return;
                     }
                  }

                  this.a.c.add(var2);

                  label310: {
                     boolean var10001;
                     String var6;
                     String var7;
                     try {
                        var6 = var2.getMessage();
                        var7 = Log.getStackTraceString(var2);
                     } catch (Throwable var27) {
                        var10001 = false;
                        break label310;
                     }

                     long var3;
                     if (var1 != null) {
                        try {
                           var3 = var1.getId();
                        } catch (Throwable var26) {
                           var10001 = false;
                           break label310;
                        }
                     } else {
                        var3 = -1L;
                     }

                     try {
                        var5 = this.a.d.entrySet().iterator();
                     } catch (Throwable var25) {
                        var10001 = false;
                        break label310;
                     }

                     while(true) {
                        try {
                           if (!var5.hasNext()) {
                              break;
                           }

                           ((AlivcCrashReport)((Map.Entry)var5.next()).getValue()).reportCrashWithException(var6, var7, var3, var1.getName(), com.alivc.conan.a.p());
                        } catch (Throwable var24) {
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  if (this.a.b != this.a.a) {
                     this.a.b.uncaughtException(var1, var2);
                  }

               }
            }
         };
      }

   }

   private void b() {
      if (Thread.getDefaultUncaughtExceptionHandler() != this.a) {
         this.b = Thread.getDefaultUncaughtExceptionHandler();
         Thread.setDefaultUncaughtExceptionHandler(this.a);
      }

   }

   public static AlivcCrashHandler getInstance() {
      return AlivcCrashHandler.a.a;
   }

   public void addCrashFilter(String var1, String var2) {
      if (!TextUtils.isEmpty(var2)) {
         AlivcCrashReport var3 = (AlivcCrashReport)this.d.get(var1);
         if (var3 != null) {
            var3.addCrashFilter(var2);
         }
      }

   }

   public void addCrashInfo(String var1, String var2) {
      if (!TextUtils.isEmpty(var2)) {
         AlivcCrashReport var3 = (AlivcCrashReport)this.d.get(var1);
         if (var3 != null) {
            var3.addCrashInfo(var2);
         }
      }

   }

   public String createWithCrashConfig(AlivcCrashConfig var1) {
      if (var1 != null) {
         int var2 = this.e + 1;
         this.e = var2;
         String var3 = String.valueOf(var2);
         AlivcCrashReport var4 = new AlivcCrashReport(var1);
         this.d.put(var3, var4);
         return var3;
      } else {
         throw new IllegalArgumentException("Unable to initialize the CrashHandler with illegal configuration!");
      }
   }

   public void registCrashHandler() {
      this.a();
      this.b();
   }

   public void releaseWithCrashId(String var1) {
      this.d.remove(var1);
   }

   public void removeCrashFilter(String var1, String var2) {
      if (!TextUtils.isEmpty(var2)) {
         AlivcCrashReport var3 = (AlivcCrashReport)this.d.get(var1);
         if (var3 != null) {
            var3.removeCrashFilter(var2);
         }
      }

   }

   public void unRegistCrashHandler() {
      if (this.d.isEmpty()) {
         Thread.setDefaultUncaughtExceptionHandler(this.b);
         this.a = null;
         this.d.clear();
         this.c.clear();
      }
   }

   public void updateTraceId(String var1, String var2) {
      if (!TextUtils.isEmpty(var2)) {
         AlivcCrashReport var3 = (AlivcCrashReport)this.d.get(var1);
         if (var3 != null) {
            var3.updateTraceId(var2);
         }
      }

   }

   private static class a {
      private static AlivcCrashHandler a = new AlivcCrashHandler();
   }
}
