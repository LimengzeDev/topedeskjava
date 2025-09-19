package io.sentry.android.core;

import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class NdkIntegration implements Integration, Closeable {
   public static final String SENTRY_NDK_CLASS_NAME = "io.sentry.android.ndk.SentryNdk";
   private SentryAndroidOptions options;
   private final Class<?> sentryNdkClass;

   public NdkIntegration(Class<?> var1) {
      this.sentryNdkClass = var1;
   }

   private void disableNdkIntegration(SentryOptions var1) {
      var1.setEnableNdk(false);
      var1.setEnableScopeSync(false);
   }

   public void close() throws IOException {
      SentryAndroidOptions var1 = this.options;
      if (var1 != null && var1.isEnableNdk()) {
         Class var18 = this.sentryNdkClass;
         if (var18 != null) {
            label159: {
               Throwable var10000;
               Throwable var19;
               label158: {
                  boolean var10001;
                  NoSuchMethodException var20;
                  try {
                     try {
                        var18.getMethod("close").invoke((Object)null);
                        this.options.getLogger().log(SentryLevel.DEBUG, "NdkIntegration removed.");
                        break label159;
                     } catch (NoSuchMethodException var16) {
                        var20 = var16;
                     }
                  } catch (Throwable var17) {
                     var19 = var17;

                     try {
                        this.options.getLogger().log(SentryLevel.ERROR, "Failed to close SentryNdk.", var19);
                        break label159;
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label158;
                     }
                  }

                  label150:
                  try {
                     this.options.getLogger().log(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", (Throwable)var20);
                     break label159;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label150;
                  }
               }

               var19 = var10000;
               this.disableNdkIntegration(this.options);
               throw var19;
            }

            this.disableNdkIntegration(this.options);
         }
      }

   }

   Class<?> getSentryNdkClass() {
      return this.sentryNdkClass;
   }

   public final void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var8;
      if (var2 instanceof SentryAndroidOptions) {
         var8 = (SentryAndroidOptions)var2;
      } else {
         var8 = null;
      }

      var8 = (SentryAndroidOptions)Objects.requireNonNull(var8, "SentryAndroidOptions is required");
      this.options = var8;
      boolean var3 = var8.isEnableNdk();
      this.options.getLogger().log(SentryLevel.DEBUG, "NdkIntegration enabled: %s", var3);
      if (var3 && this.sentryNdkClass != null) {
         if (this.options.getCacheDirPath() == null) {
            this.options.getLogger().log(SentryLevel.ERROR, "No cache dir path is defined in options.");
            this.disableNdkIntegration(this.options);
            return;
         }

         NoSuchMethodException var9;
         try {
            try {
               this.sentryNdkClass.getMethod("init", SentryAndroidOptions.class).invoke((Object)null, this.options);
               this.options.getLogger().log(SentryLevel.DEBUG, "NdkIntegration installed.");
               return;
            } catch (NoSuchMethodException var6) {
               var9 = var6;
            }
         } catch (Throwable var7) {
            this.disableNdkIntegration(this.options);
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to initialize SentryNdk.", var7);
            return;
         }

         this.disableNdkIntegration(this.options);
         this.options.getLogger().log(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", (Throwable)var9);
      } else {
         this.disableNdkIntegration(this.options);
      }

   }
}
