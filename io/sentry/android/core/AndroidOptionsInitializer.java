package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import io.sentry.ILogger;
import io.sentry.SendFireAndForgetEnvelopeSender;
import io.sentry.SendFireAndForgetOutboxSender;
import io.sentry.SentryLevel;
import io.sentry.android.core.cache.AndroidEnvelopeCache;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

final class AndroidOptionsInitializer {
   private AndroidOptionsInitializer() {
   }

   private static String getProguardUUID(Context var0, ILogger var1) {
      AssetManager var2 = var0.getAssets();

      label196: {
         IOException var52;
         label197: {
            RuntimeException var10000;
            label187: {
               BufferedInputStream var45;
               boolean var10001;
               try {
                  var45 = new BufferedInputStream(var2.open("sentry-debug-meta.properties"));
               } catch (FileNotFoundException var42) {
                  var10001 = false;
                  break label196;
               } catch (IOException var43) {
                  var52 = var43;
                  var10001 = false;
                  break label197;
               } catch (RuntimeException var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label187;
               }

               String var51;
               try {
                  Properties var50 = new Properties();
                  var50.load(var45);
                  var51 = var50.getProperty("io.sentry.ProguardUuids");
                  var1.log(SentryLevel.DEBUG, "Proguard UUID found: %s", var51);
               } catch (Throwable var41) {
                  Throwable var49 = var41;

                  try {
                     var45.close();
                  } catch (Throwable var37) {
                     Throwable var46 = var37;

                     label167:
                     try {
                        var49.addSuppressed(var46);
                        break label167;
                     } catch (FileNotFoundException var34) {
                        var10001 = false;
                        break label196;
                     } catch (IOException var35) {
                        var52 = var35;
                        var10001 = false;
                        break label197;
                     } catch (RuntimeException var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label187;
                     }
                  }

                  try {
                     throw var49;
                  } catch (FileNotFoundException var31) {
                     var10001 = false;
                     break label196;
                  } catch (IOException var32) {
                     var52 = var32;
                     var10001 = false;
                     break label197;
                  } catch (RuntimeException var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label187;
                  }
               }

               try {
                  var45.close();
                  return var51;
               } catch (FileNotFoundException var38) {
                  var10001 = false;
                  break label196;
               } catch (IOException var39) {
                  var52 = var39;
                  var10001 = false;
                  break label197;
               } catch (RuntimeException var40) {
                  var10000 = var40;
                  var10001 = false;
               }
            }

            RuntimeException var47 = var10000;
            var1.log(SentryLevel.ERROR, "sentry-debug-meta.properties file is malformed.", (Throwable)var47);
            return null;
         }

         IOException var48 = var52;
         var1.log(SentryLevel.ERROR, "Error getting Proguard UUIDs.", (Throwable)var48);
         return null;
      }

      var1.log(SentryLevel.INFO, "sentry-debug-meta.properties file was not found.");
      return null;
   }

   private static String getSentryReleaseVersion(PackageInfo var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.packageName);
      var2.append("@");
      var2.append(var0.versionName);
      var2.append("+");
      var2.append(var1);
      return var2.toString();
   }

   static void init(SentryAndroidOptions var0, Context var1) {
      Objects.requireNonNull(var1, "The application context is required.");
      Objects.requireNonNull(var0, "The options object is required.");
      init(var0, var1, new AndroidLogger(), false, false);
   }

   static void init(SentryAndroidOptions var0, Context var1, ILogger var2, BuildInfoProvider var3, LoadClass var4, boolean var5, boolean var6) {
      Objects.requireNonNull(var1, "The context is required.");
      Context var7 = var1;
      if (var1.getApplicationContext() != null) {
         var7 = var1.getApplicationContext();
      }

      Objects.requireNonNull(var0, "The options object is required.");
      Objects.requireNonNull(var2, "The ILogger object is required.");
      var0.setLogger(var2);
      ManifestMetadataReader.applyMetadata(var7, var0, var3);
      initializeCacheDirs(var7, var0);
      var0.setEnvelopeDiskCache(new AndroidEnvelopeCache(var0));
      ActivityFramesTracker var8 = new ActivityFramesTracker(var4, var0);
      installDefaultIntegrations(var7, var0, var3, var4, var8, var5, var6);
      readDefaultOptionValues(var0, var7, var3);
      var0.addEventProcessor(new DefaultAndroidEventProcessor(var7, var3, var0));
      var0.addEventProcessor(new PerformanceAndroidEventProcessor(var0, var8));
      var0.setTransportGate(new AndroidTransportGate(var7, var0.getLogger()));
      var0.setTransactionProfiler(new AndroidTransactionProfiler(var7, var0, var3));
   }

   static void init(SentryAndroidOptions var0, Context var1, ILogger var2, BuildInfoProvider var3, boolean var4, boolean var5) {
      init(var0, var1, var2, var3, new LoadClass(), var4, var5);
   }

   static void init(SentryAndroidOptions var0, Context var1, ILogger var2, boolean var3, boolean var4) {
      init(var0, var1, var2, new BuildInfoProvider(var2), var3, var4);
   }

   private static void initializeCacheDirs(Context var0, SentryAndroidOptions var1) {
      var1.setCacheDirPath((new File(var0.getCacheDir(), "sentry")).getAbsolutePath());
   }

   private static void installDefaultIntegrations(Context var0, SentryAndroidOptions var1, BuildInfoProvider var2, LoadClass var3, ActivityFramesTracker var4, boolean var5, boolean var6) {
      boolean var7 = AndroidEnvelopeCache.hasStartupCrashMarker(var1);
      var1.addIntegration(new SendCachedEnvelopeIntegration(new SendFireAndForgetEnvelopeSender(new AndroidOptionsInitializer$$ExternalSyntheticLambda0(var1)), var7));
      Class var8;
      if (isNdkAvailable(var2)) {
         var8 = var3.loadClass("io.sentry.android.ndk.SentryNdk", var1.getLogger());
      } else {
         var8 = null;
      }

      var1.addIntegration(new NdkIntegration(var8));
      var1.addIntegration(EnvelopeFileObserverIntegration.getOutboxFileObserver());
      var1.addIntegration(new SendCachedEnvelopeIntegration(new SendFireAndForgetOutboxSender(new AndroidOptionsInitializer$$ExternalSyntheticLambda1(var1)), var7));
      var1.addIntegration(new AnrIntegration(var0));
      var1.addIntegration(new AppLifecycleIntegration());
      if (var0 instanceof Application) {
         Application var9 = (Application)var0;
         var1.addIntegration(new ActivityLifecycleIntegration(var9, var2, var4));
         var1.addIntegration(new UserInteractionIntegration(var9, var3));
         if (var5) {
            var1.addIntegration(new FragmentLifecycleIntegration(var9, true, true));
         }

         var1.addEventProcessor(new ScreenshotEventProcessor(var9, var1, var2));
      } else {
         var1.getLogger().log(SentryLevel.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.");
      }

      if (var6) {
         var1.addIntegration(new SentryTimberIntegration());
      }

      var1.addIntegration(new AppComponentsBreadcrumbsIntegration(var0));
      var1.addIntegration(new SystemEventsBreadcrumbsIntegration(var0));
      var1.addIntegration(new TempSensorBreadcrumbsIntegration(var0));
      var1.addIntegration(new PhoneStateBreadcrumbsIntegration(var0));
   }

   private static boolean isNdkAvailable(BuildInfoProvider var0) {
      boolean var1;
      if (var0.getSdkInfoVersion() >= 16) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   static String lambda$installDefaultIntegrations$0(SentryAndroidOptions var0) {
      return var0.getCacheDirPath();
   }

   // $FF: synthetic method
   static String lambda$installDefaultIntegrations$1(SentryAndroidOptions var0) {
      return var0.getOutboxPath();
   }

   private static void readDefaultOptionValues(SentryAndroidOptions var0, Context var1, BuildInfoProvider var2) {
      PackageInfo var3 = ContextUtils.getPackageInfo(var1, var0.getLogger(), var2);
      if (var3 != null) {
         if (var0.getRelease() == null) {
            var0.setRelease(getSentryReleaseVersion(var3, ContextUtils.getVersionCode(var3, var2)));
         }

         String var5 = var3.packageName;
         if (var5 != null && !var5.startsWith("android.")) {
            var0.addInAppInclude(var5);
         }
      }

      if (var0.getDistinctId() == null) {
         try {
            var0.setDistinctId(Installation.id(var1));
         } catch (RuntimeException var4) {
            var0.getLogger().log(SentryLevel.ERROR, "Could not generate distinct Id.", (Throwable)var4);
         }
      }

      if (var0.getProguardUuid() == null) {
         var0.setProguardUuid(getProguardUUID(var1, var0.getLogger()));
      }

   }
}
