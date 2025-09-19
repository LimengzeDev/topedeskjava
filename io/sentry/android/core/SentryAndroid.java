package io.sentry.android.core;

import android.content.Context;
import android.os.SystemClock;
import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.OptionsContainer;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.cache.AndroidEnvelopeCache;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.transport.NoOpEnvelopeCache;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

public final class SentryAndroid {
   private static final String FRAGMENT_CLASS_NAME = "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks";
   static final String SENTRY_FRAGMENT_INTEGRATION_CLASS_NAME = "io.sentry.android.fragment.FragmentLifecycleIntegration";
   static final String SENTRY_TIMBER_INTEGRATION_CLASS_NAME = "io.sentry.android.timber.SentryTimberIntegration";
   private static final String TIMBER_CLASS_NAME = "timber.log.Timber";
   private static final long appStart = SystemClock.uptimeMillis();
   private static final Date appStartTime = DateUtils.getCurrentDateTime();

   private SentryAndroid() {
   }

   private static void deduplicateIntegrations(SentryOptions var0, boolean var1, boolean var2) {
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      Iterator var7 = var0.getIntegrations().iterator();

      while(var7.hasNext()) {
         Integration var8 = (Integration)var7.next();
         if (var1 && var8 instanceof FragmentLifecycleIntegration) {
            var6.add(var8);
         }

         if (var2 && var8 instanceof SentryTimberIntegration) {
            var5.add(var8);
         }
      }

      int var3 = var6.size();
      byte var4 = 0;
      if (var3 > 1) {
         for(var3 = 0; var3 < var6.size() - 1; ++var3) {
            Integration var10 = (Integration)var6.get(var3);
            var0.getIntegrations().remove(var10);
         }
      }

      if (var5.size() > 1) {
         for(var3 = var4; var3 < var5.size() - 1; ++var3) {
            Integration var9 = (Integration)var5.get(var3);
            var0.getIntegrations().remove(var9);
         }
      }

   }

   public static void init(Context var0) {
      init(var0, (ILogger)(new AndroidLogger()));
   }

   public static void init(Context var0, ILogger var1) {
      init(var0, var1, SentryAndroid$$ExternalSyntheticLambda1.INSTANCE);
   }

   public static void init(Context var0, ILogger var1, Sentry.OptionsConfiguration<SentryAndroidOptions> var2) {
      Class var3 = SentryAndroid.class;
      synchronized(var3){}

      try {
         AppStartState.getInstance().setAppStartTime(appStart, appStartTime);

         RuntimeException var16;
         try {
            OptionsContainer var5 = OptionsContainer.create(SentryAndroidOptions.class);
            SentryAndroid$$ExternalSyntheticLambda0 var4 = new SentryAndroid$$ExternalSyntheticLambda0(var0, var1, var2);
            Sentry.init(var5, var4, true);
         } catch (IllegalAccessException var11) {
            var1.log(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", (Throwable)var11);
            var16 = new RuntimeException("Failed to initialize Sentry's SDK", var11);
            throw var16;
         } catch (InstantiationException var12) {
            var1.log(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", (Throwable)var12);
            var16 = new RuntimeException("Failed to initialize Sentry's SDK", var12);
            throw var16;
         } catch (NoSuchMethodException var13) {
            var1.log(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", (Throwable)var13);
            var16 = new RuntimeException("Failed to initialize Sentry's SDK", var13);
            throw var16;
         } catch (InvocationTargetException var14) {
            var1.log(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", (Throwable)var14);
            var16 = new RuntimeException("Failed to initialize Sentry's SDK", var14);
            throw var16;
         }
      } finally {
         ;
      }

   }

   public static void init(Context var0, Sentry.OptionsConfiguration<SentryAndroidOptions> var1) {
      init(var0, new AndroidLogger(), var1);
   }

   // $FF: synthetic method
   static void lambda$init$0(SentryAndroidOptions var0) {
   }

   // $FF: synthetic method
   static void lambda$init$1(Context var0, ILogger var1, Sentry.OptionsConfiguration var2, SentryAndroidOptions var3) {
      LoadClass var7 = new LoadClass();
      boolean var6 = var7.isClassAvailable("timber.log.Timber", (SentryOptions)var3);
      boolean var4 = var7.isClassAvailable("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", (SentryOptions)var3);
      boolean var5 = true;
      if (var4 && var7.isClassAvailable("io.sentry.android.fragment.FragmentLifecycleIntegration", (SentryOptions)var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var6 || !var7.isClassAvailable("io.sentry.android.timber.SentryTimberIntegration", (SentryOptions)var3)) {
         var5 = false;
      }

      AndroidOptionsInitializer.init(var3, var0, var1, var4, var5);
      var2.configure(var3);
      deduplicateIntegrations(var3, var4, var5);
      resetEnvelopeCacheIfNeeded(var3);
   }

   private static void resetEnvelopeCacheIfNeeded(SentryAndroidOptions var0) {
      if (var0.getCacheDirPath() == null && var0.getEnvelopeDiskCache() instanceof AndroidEnvelopeCache) {
         var0.setEnvelopeDiskCache(NoOpEnvelopeCache.getInstance());
      }

   }
}
