package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;

public class e implements ILogger {
   private static final ILogger a = new d();
   private ILogger b;
   private ArrayList<ILogger> c;
   private b d;

   public e(b var1) {
      this.b = a;
      this.c = new ArrayList();
      this.d = var1;
   }

   private boolean a(ILogger param1, LogLevel param2) {
      // $FF: Couldn't be decompiled
   }

   public void a(ILogger var1) {
      ILogger var2 = var1;
      if (var1 == null) {
         var2 = a;
      }

      this.b = var2;
   }

   public boolean a(LogLevel var1) {
      if (this.a(this.b, var1)) {
         return true;
      } else {
         boolean var10001;
         Iterator var3;
         try {
            var3 = this.c.iterator();
         } catch (Throwable var9) {
            var10001 = false;
            return false;
         }

         while(true) {
            boolean var2;
            try {
               if (!var3.hasNext()) {
                  break;
               }

               var2 = this.a((ILogger)var3.next(), var1);
            } catch (Throwable var8) {
               var10001 = false;
               break;
            }

            if (var2) {
               return true;
            }
         }

         return false;
      }
   }

   public void b(ILogger var1) {
      if (var1 != null) {
         this.c.add(var1);
      }

   }

   public void c(ILogger var1) {
      if (var1 != null) {
         this.c.remove(var1);
      }

   }

   public void print(LogLevel var1, String var2, String var3) {
      if (this.a(this.b, var1)) {
         label187:
         try {
            this.b.print(var1, var2, var3);
         } finally {
            break label187;
         }
      }

      boolean var10001;
      Iterator var5;
      try {
         var5 = this.c.iterator();
      } catch (Throwable var25) {
         var10001 = false;
         return;
      }

      while(true) {
         boolean var4;
         ILogger var6;
         try {
            if (!var5.hasNext()) {
               break;
            }

            var6 = (ILogger)var5.next();
            var4 = this.a(var6, var1);
         } catch (Throwable var24) {
            var10001 = false;
            break;
         }

         if (var4) {
            try {
               var6.print(var1, var2, var3);
            } finally {
               continue;
            }
         }
      }

   }
}
