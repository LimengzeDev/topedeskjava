package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

public final class LoadClass {
   public boolean isClassAvailable(String var1, ILogger var2) {
      boolean var3;
      if (this.loadClass(var1, var2) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isClassAvailable(String var1, SentryOptions var2) {
      ILogger var3;
      if (var2 != null) {
         var3 = var2.getLogger();
      } else {
         var3 = null;
      }

      return this.isClassAvailable(var1, var3);
   }

   public Class<?> loadClass(String var1, ILogger var2) {
      ClassNotFoundException var12;
      label65: {
         SentryLevel var4;
         UnsatisfiedLinkError var15;
         try {
            try {
               Class var13 = Class.forName(var1);
               return var13;
            } catch (ClassNotFoundException var9) {
               var12 = var9;
               break label65;
            } catch (UnsatisfiedLinkError var10) {
               var15 = var10;
            }
         } catch (Throwable var11) {
            if (var2 != null) {
               var4 = SentryLevel.ERROR;
               StringBuilder var5 = new StringBuilder();
               var5.append("Failed to initialize ");
               var5.append(var1);
               var2.log(var4, var5.toString(), var11);
            }

            return null;
         }

         if (var2 != null) {
            var4 = SentryLevel.ERROR;
            StringBuilder var3 = new StringBuilder();
            var3.append("Failed to load (UnsatisfiedLinkError) ");
            var3.append(var1);
            var2.log(var4, var3.toString(), (Throwable)var15);
         }

         return null;
      }

      if (var2 != null) {
         SentryLevel var16 = SentryLevel.DEBUG;
         StringBuilder var14 = new StringBuilder();
         var14.append("Class not available:");
         var14.append(var1);
         var2.log(var16, var14.toString(), (Throwable)var12);
      }

      return null;
   }
}
