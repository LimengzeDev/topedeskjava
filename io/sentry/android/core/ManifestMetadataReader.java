package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.protocol.SdkVersion;
import io.sentry.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class ManifestMetadataReader {
   static final String ANR_ENABLE = "io.sentry.anr.enable";
   static final String ANR_REPORT_DEBUG = "io.sentry.anr.report-debug";
   static final String ANR_TIMEOUT_INTERVAL_MILLIS = "io.sentry.anr.timeout-interval-millis";
   static final String ATTACH_SCREENSHOT = "io.sentry.attach-screenshot";
   static final String ATTACH_THREADS = "io.sentry.attach-threads";
   static final String AUTO_INIT = "io.sentry.auto-init";
   static final String AUTO_SESSION_TRACKING_ENABLE = "io.sentry.auto-session-tracking.enable";
   static final String BREADCRUMBS_ACTIVITY_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.activity-lifecycle";
   static final String BREADCRUMBS_APP_COMPONENTS_ENABLE = "io.sentry.breadcrumbs.app-components";
   static final String BREADCRUMBS_APP_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.app-lifecycle";
   static final String BREADCRUMBS_SYSTEM_EVENTS_ENABLE = "io.sentry.breadcrumbs.system-events";
   static final String BREADCRUMBS_USER_INTERACTION_ENABLE = "io.sentry.breadcrumbs.user-interaction";
   static final String CLIENT_REPORTS_ENABLE = "io.sentry.send-client-reports";
   static final String COLLECT_ADDITIONAL_CONTEXT = "io.sentry.additional-context";
   static final String DEBUG = "io.sentry.debug";
   static final String DEBUG_LEVEL = "io.sentry.debug.level";
   static final String DSN = "io.sentry.dsn";
   static final String ENVIRONMENT = "io.sentry.environment";
   static final String IDLE_TIMEOUT = "io.sentry.traces.idle-timeout";
   static final String NDK_ENABLE = "io.sentry.ndk.enable";
   static final String NDK_SCOPE_SYNC_ENABLE = "io.sentry.ndk.scope-sync.enable";
   static final String PERFORM_FRAMES_TRACKING = "io.sentry.traces.frames-tracking";
   static final String PROFILES_SAMPLE_RATE = "io.sentry.traces.profiling.sample-rate";
   static final String PROGUARD_UUID = "io.sentry.proguard-uuid";
   static final String RELEASE = "io.sentry.release";
   static final String SAMPLE_RATE = "io.sentry.sample-rate";
   static final String SDK_NAME = "io.sentry.sdk.name";
   static final String SDK_VERSION = "io.sentry.sdk.version";
   static final String SEND_DEFAULT_PII = "io.sentry.send-default-pii";
   static final String SESSION_TRACKING_ENABLE = "io.sentry.session-tracking.enable";
   static final String SESSION_TRACKING_TIMEOUT_INTERVAL_MILLIS = "io.sentry.session-tracking.timeout-interval-millis";
   static final String TRACES_ACTIVITY_AUTO_FINISH_ENABLE = "io.sentry.traces.activity.auto-finish.enable";
   static final String TRACES_ACTIVITY_ENABLE = "io.sentry.traces.activity.enable";
   static final String TRACES_PROFILING_ENABLE = "io.sentry.traces.profiling.enable";
   static final String TRACES_SAMPLE_RATE = "io.sentry.traces.sample-rate";
   static final String TRACES_UI_ENABLE = "io.sentry.traces.user-interaction.enable";
   static final String TRACE_PROPAGATION_TARGETS = "io.sentry.traces.trace-propagation-targets";
   static final String TRACE_SAMPLING = "io.sentry.traces.trace-sampling";
   @Deprecated
   static final String TRACING_ORIGINS = "io.sentry.traces.tracing-origins";
   static final String UNCAUGHT_EXCEPTION_HANDLER_ENABLE = "io.sentry.uncaught-exception-handler.enable";

   private ManifestMetadataReader() {
   }

   static void applyMetadata(Context var0, SentryAndroidOptions var1, BuildInfoProvider var2) {
      Objects.requireNonNull(var0, "The application context is required.");
      Objects.requireNonNull(var1, "The options object is required.");

      Throwable var10000;
      label3431: {
         ILogger var6;
         Bundle var7;
         boolean var10001;
         try {
            var7 = getMetadata(var0, var1.getLogger(), var2);
            var6 = var1.getLogger();
         } catch (Throwable var469) {
            var10000 = var469;
            var10001 = false;
            break label3431;
         }

         if (var7 != null) {
            String var470;
            label3420: {
               try {
                  var1.setDebug(readBool(var7, var6, "io.sentry.debug", var1.isDebug()));
                  if (!var1.isDebug()) {
                     break label3420;
                  }

                  var470 = readString(var7, var6, "io.sentry.debug.level", var1.getDiagnosticLevel().name().toLowerCase(Locale.ROOT));
               } catch (Throwable var468) {
                  var10000 = var468;
                  var10001 = false;
                  break label3431;
               }

               if (var470 != null) {
                  try {
                     var1.setDiagnosticLevel(SentryLevel.valueOf(var470.toUpperCase(Locale.ROOT)));
                  } catch (Throwable var463) {
                     var10000 = var463;
                     var10001 = false;
                     break label3431;
                  }
               }
            }

            Double var471;
            try {
               var1.setAnrEnabled(readBool(var7, var6, "io.sentry.anr.enable", var1.isAnrEnabled()));
               var1.setEnableAutoSessionTracking(readBool(var7, var6, "io.sentry.auto-session-tracking.enable", readBool(var7, var6, "io.sentry.session-tracking.enable", var1.isEnableAutoSessionTracking())));
               if (var1.getSampleRate() == null) {
                  var471 = readDouble(var7, var6, "io.sentry.sample-rate");
                  if (var471 != -1.0) {
                     var1.setSampleRate(var471);
                  }
               }
            } catch (Throwable var467) {
               var10000 = var467;
               var10001 = false;
               break label3431;
            }

            try {
               var1.setAnrReportInDebug(readBool(var7, var6, "io.sentry.anr.report-debug", var1.isAnrReportInDebug()));
               var1.setAnrTimeoutIntervalMillis(readLong(var7, var6, "io.sentry.anr.timeout-interval-millis", var1.getAnrTimeoutIntervalMillis()));
               var470 = readString(var7, var6, "io.sentry.dsn", var1.getDsn());
            } catch (Throwable var462) {
               var10000 = var462;
               var10001 = false;
               break label3431;
            }

            if (var470 == null) {
               try {
                  var1.getLogger().log(SentryLevel.FATAL, "DSN is required. Use empty string to disable SDK.");
               } catch (Throwable var461) {
                  var10000 = var461;
                  var10001 = false;
                  break label3431;
               }
            } else {
               try {
                  if (var470.isEmpty()) {
                     var1.getLogger().log(SentryLevel.DEBUG, "DSN is empty, disabling sentry-android");
                  }
               } catch (Throwable var460) {
                  var10000 = var460;
                  var10001 = false;
                  break label3431;
               }
            }

            try {
               var1.setDsn(var470);
               var1.setEnableNdk(readBool(var7, var6, "io.sentry.ndk.enable", var1.isEnableNdk()));
               var1.setEnableScopeSync(readBool(var7, var6, "io.sentry.ndk.scope-sync.enable", var1.isEnableScopeSync()));
               var1.setRelease(readString(var7, var6, "io.sentry.release", var1.getRelease()));
               var1.setEnvironment(readString(var7, var6, "io.sentry.environment", var1.getEnvironment()));
               var1.setSessionTrackingIntervalMillis(readLong(var7, var6, "io.sentry.session-tracking.timeout-interval-millis", var1.getSessionTrackingIntervalMillis()));
               var1.setEnableActivityLifecycleBreadcrumbs(readBool(var7, var6, "io.sentry.breadcrumbs.activity-lifecycle", var1.isEnableActivityLifecycleBreadcrumbs()));
               var1.setEnableAppLifecycleBreadcrumbs(readBool(var7, var6, "io.sentry.breadcrumbs.app-lifecycle", var1.isEnableAppComponentBreadcrumbs()));
               var1.setEnableSystemEventBreadcrumbs(readBool(var7, var6, "io.sentry.breadcrumbs.system-events", var1.isEnableSystemEventBreadcrumbs()));
               var1.setEnableAppComponentBreadcrumbs(readBool(var7, var6, "io.sentry.breadcrumbs.app-components", var1.isEnableAppComponentBreadcrumbs()));
               var1.setEnableUserInteractionBreadcrumbs(readBool(var7, var6, "io.sentry.breadcrumbs.user-interaction", var1.isEnableUserInteractionBreadcrumbs()));
               var1.setEnableUncaughtExceptionHandler(readBool(var7, var6, "io.sentry.uncaught-exception-handler.enable", var1.isEnableUncaughtExceptionHandler()));
               var1.setAttachThreads(readBool(var7, var6, "io.sentry.attach-threads", var1.isAttachThreads()));
               var1.setAttachScreenshot(readBool(var7, var6, "io.sentry.attach-screenshot", var1.isAttachScreenshot()));
               var1.setSendClientReports(readBool(var7, var6, "io.sentry.send-client-reports", var1.isSendClientReports()));
               var1.setCollectAdditionalContext(readBool(var7, var6, "io.sentry.additional-context", var1.isCollectAdditionalContext()));
               if (var1.getTracesSampleRate() == null) {
                  var471 = readDouble(var7, var6, "io.sentry.traces.sample-rate");
                  if (var471 != -1.0) {
                     var1.setTracesSampleRate(var471);
                  }
               }
            } catch (Throwable var459) {
               var10000 = var459;
               var10001 = false;
               break label3431;
            }

            try {
               var1.setTraceSampling(readBool(var7, var6, "io.sentry.traces.trace-sampling", var1.isTraceSampling()));
               var1.setEnableAutoActivityLifecycleTracing(readBool(var7, var6, "io.sentry.traces.activity.enable", var1.isEnableAutoActivityLifecycleTracing()));
               var1.setEnableActivityLifecycleTracingAutoFinish(readBool(var7, var6, "io.sentry.traces.activity.auto-finish.enable", var1.isEnableActivityLifecycleTracingAutoFinish()));
               var1.setProfilingEnabled(readBool(var7, var6, "io.sentry.traces.profiling.enable", var1.isProfilingEnabled()));
               if (var1.getProfilesSampleRate() == null) {
                  var471 = readDouble(var7, var6, "io.sentry.traces.profiling.sample-rate");
                  if (var471 != -1.0) {
                     var1.setProfilesSampleRate(var471);
                  }
               }
            } catch (Throwable var466) {
               var10000 = var466;
               var10001 = false;
               break label3431;
            }

            long var3;
            try {
               var1.setEnableUserInteractionTracing(readBool(var7, var6, "io.sentry.traces.user-interaction.enable", var1.isEnableUserInteractionTracing()));
               var3 = readLong(var7, var6, "io.sentry.traces.idle-timeout", -1L);
            } catch (Throwable var458) {
               var10000 = var458;
               var10001 = false;
               break label3431;
            }

            if (var3 != -1L) {
               try {
                  var1.setIdleTimeout(var3);
               } catch (Throwable var457) {
                  var10000 = var457;
                  var10001 = false;
                  break label3431;
               }
            }

            boolean var5;
            List var473;
            try {
               var473 = readList(var7, var6, "io.sentry.traces.trace-propagation-targets");
               var5 = var7.containsKey("io.sentry.traces.trace-propagation-targets");
            } catch (Throwable var456) {
               var10000 = var456;
               var10001 = false;
               break label3431;
            }

            List var472 = var473;
            if (!var5) {
               label3434: {
                  if (var473 != null) {
                     var472 = var473;

                     try {
                        if (!var473.isEmpty()) {
                           break label3434;
                        }
                     } catch (Throwable var465) {
                        var10000 = var465;
                        var10001 = false;
                        break label3431;
                     }
                  }

                  try {
                     var472 = readList(var7, var6, "io.sentry.traces.tracing-origins");
                  } catch (Throwable var455) {
                     var10000 = var455;
                     var10001 = false;
                     break label3431;
                  }
               }
            }

            label3390: {
               label3389: {
                  try {
                     if (!var7.containsKey("io.sentry.traces.trace-propagation-targets") && !var7.containsKey("io.sentry.traces.tracing-origins")) {
                        break label3389;
                     }
                  } catch (Throwable var464) {
                     var10000 = var464;
                     var10001 = false;
                     break label3431;
                  }

                  if (var472 == null) {
                     try {
                        var1.setTracePropagationTargets(Collections.emptyList());
                        break label3390;
                     } catch (Throwable var454) {
                        var10000 = var454;
                        var10001 = false;
                        break label3431;
                     }
                  }
               }

               if (var472 != null) {
                  try {
                     var1.setTracePropagationTargets(var472);
                  } catch (Throwable var453) {
                     var10000 = var453;
                     var10001 = false;
                     break label3431;
                  }
               }
            }

            SdkVersion var474;
            try {
               var1.setEnableFramesTracking(readBool(var7, var6, "io.sentry.traces.frames-tracking", true));
               var1.setProguardUuid(readString(var7, var6, "io.sentry.proguard-uuid", var1.getProguardUuid()));
               var474 = var1.getSdkVersion();
            } catch (Throwable var452) {
               var10000 = var452;
               var10001 = false;
               break label3431;
            }

            SdkVersion var475 = var474;
            if (var474 == null) {
               try {
                  var475 = new SdkVersion("", "");
               } catch (Throwable var451) {
                  var10000 = var451;
                  var10001 = false;
                  break label3431;
               }
            }

            try {
               var475.setName(readStringNotNull(var7, var6, "io.sentry.sdk.name", var475.getName()));
               var475.setVersion(readStringNotNull(var7, var6, "io.sentry.sdk.version", var475.getVersion()));
               var1.setSdkVersion(var475);
               var1.setSendDefaultPii(readBool(var7, var6, "io.sentry.send-default-pii", var1.isSendDefaultPii()));
            } catch (Throwable var450) {
               var10000 = var450;
               var10001 = false;
               break label3431;
            }
         }

         label3355:
         try {
            var1.getLogger().log(SentryLevel.INFO, "Retrieving configuration from AndroidManifest.xml");
            return;
         } catch (Throwable var449) {
            var10000 = var449;
            var10001 = false;
            break label3355;
         }
      }

      Throwable var476 = var10000;
      var1.getLogger().log(SentryLevel.ERROR, "Failed to read configuration from android manifest metadata.", var476);
   }

   private static Bundle getMetadata(Context var0, ILogger var1, BuildInfoProvider var2) throws PackageManager.NameNotFoundException {
      if (var2 == null) {
         var2 = new BuildInfoProvider(var1);
      }

      return ContextUtils.getApplicationInfo(var0, 128L, var2).metaData;
   }

   static boolean isAutoInit(Context var0, ILogger var1) {
      Objects.requireNonNull(var0, "The application context is required.");
      boolean var4 = true;
      boolean var2 = true;
      boolean var3 = var4;

      Throwable var10000;
      label133: {
         Bundle var17;
         boolean var10001;
         try {
            var17 = getMetadata(var0, var1, (BuildInfoProvider)null);
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label133;
         }

         if (var17 != null) {
            var3 = var4;

            try {
               var2 = readBool(var17, var1, "io.sentry.auto-init", true);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label133;
            }
         }

         var3 = var2;

         label119:
         try {
            var1.log(SentryLevel.INFO, "Retrieving auto-init from AndroidManifest.xml");
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      Throwable var18 = var10000;
      var1.log(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", var18);
      var2 = var3;
      return var2;
   }

   private static boolean readBool(Bundle var0, ILogger var1, String var2, boolean var3) {
      var3 = var0.getBoolean(var2, var3);
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var3);
      return var3;
   }

   private static Double readDouble(Bundle var0, ILogger var1, String var2) {
      Double var3 = Float.valueOf(var0.getFloat(var2, -1.0F)).doubleValue();
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var3);
      return var3;
   }

   private static List<String> readList(Bundle var0, ILogger var1, String var2) {
      String var3 = var0.getString(var2);
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var3);
      return var3 != null ? Arrays.asList(var3.split(",", -1)) : null;
   }

   private static long readLong(Bundle var0, ILogger var1, String var2, long var3) {
      var3 = (long)var0.getInt(var2, (int)var3);
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var3);
      return var3;
   }

   private static String readString(Bundle var0, ILogger var1, String var2, String var3) {
      String var4 = var0.getString(var2, var3);
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var4);
      return var4;
   }

   private static String readStringNotNull(Bundle var0, ILogger var1, String var2, String var3) {
      String var4 = var0.getString(var2, var3);
      var1.log(SentryLevel.DEBUG, "%s read: %s", var2, var4);
      return var4;
   }
}
