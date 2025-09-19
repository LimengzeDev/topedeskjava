package io.sentry.android.core;

import android.content.Context;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Mechanism;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class AnrIntegration implements Integration, Closeable {
   private static ANRWatchDog anrWatchDog;
   private static final Object watchDogLock = new Object();
   private final Context context;
   private SentryOptions options;

   public AnrIntegration(Context var1) {
      this.context = var1;
   }

   private void register(IHub var1, SentryAndroidOptions var2) {
      var2.getLogger().log(SentryLevel.DEBUG, "AnrIntegration enabled: %s", var2.isAnrEnabled());
      if (var2.isAnrEnabled()) {
         Object var6 = watchDogLock;
         synchronized(var6){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (anrWatchDog == null) {
                  var2.getLogger().log(SentryLevel.DEBUG, "ANR timeout in milliseconds: %d", var2.getAnrTimeoutIntervalMillis());
                  long var3 = var2.getAnrTimeoutIntervalMillis();
                  boolean var5 = var2.isAnrReportInDebug();
                  AnrIntegration$$ExternalSyntheticLambda0 var7 = new AnrIntegration$$ExternalSyntheticLambda0(this, var1, var2);
                  ANRWatchDog var8 = new ANRWatchDog(var3, var5, var7, var2.getLogger(), this.context);
                  anrWatchDog = var8;
                  var8.start();
                  var2.getLogger().log(SentryLevel.DEBUG, "AnrIntegration installed.");
               }
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var21 = var10000;

            try {
               throw var21;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void close() throws IOException {
      Object var1 = watchDogLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label247: {
         ANRWatchDog var2;
         try {
            var2 = anrWatchDog;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label247;
         }

         if (var2 != null) {
            SentryOptions var33;
            try {
               var2.interrupt();
               anrWatchDog = null;
               var33 = this.options;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label247;
            }

            if (var33 != null) {
               try {
                  var33.getLogger().log(SentryLevel.DEBUG, "AnrIntegration removed.");
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label247;
               }
            }
         }

         label233:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label233;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   ANRWatchDog getANRWatchDog() {
      return anrWatchDog;
   }

   // $FF: synthetic method
   public void lambda$register$0$io_sentry_android_core_AnrIntegration/* $FF was: lambda$register$0$io-sentry-android-core-AnrIntegration*/(IHub var1, SentryAndroidOptions var2, ApplicationNotResponding var3) {
      this.reportANR(var1, var2.getLogger(), var3);
   }

   public final void register(IHub var1, SentryOptions var2) {
      this.options = (SentryOptions)Objects.requireNonNull(var2, "SentryOptions is required");
      this.register(var1, (SentryAndroidOptions)var2);
   }

   void reportANR(IHub var1, ILogger var2, ApplicationNotResponding var3) {
      var2.log(SentryLevel.INFO, "ANR triggered with message: %s", var3.getMessage());
      Mechanism var4 = new Mechanism();
      var4.setType("ANR");
      var1.captureException(new ExceptionMechanismException(var4, var3, var3.getThread(), true));
   }
}
