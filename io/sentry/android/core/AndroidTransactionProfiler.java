package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.HubAdapter;
import io.sentry.IHub;
import io.sentry.ISentryExecutorService;
import io.sentry.ITransaction;
import io.sentry.ITransactionProfiler;
import io.sentry.ProfilingTransactionData;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.CpuInfoUtils;
import io.sentry.util.Objects;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

final class AndroidTransactionProfiler implements ITransactionProfiler {
   private static final int BUFFER_SIZE_BYTES = 3000000;
   private static final int PROFILING_TIMEOUT_MILLIS = 30000;
   private final BuildInfoProvider buildInfoProvider;
   private final Context context;
   private final IHub hub;
   private int intervalUs;
   private boolean isInitialized;
   private final SentryAndroidOptions options;
   private final PackageInfo packageInfo;
   private long profileStartCpuMillis;
   private Future<?> scheduledFinish;
   private File traceFile;
   private File traceFilesDir;
   private final Map<String, ProfilingTransactionData> transactionMap;
   private long transactionStartNanos;
   private int transactionsCounter;

   public AndroidTransactionProfiler(Context var1, SentryAndroidOptions var2, BuildInfoProvider var3) {
      this(var1, var2, var3, HubAdapter.getInstance());
   }

   public AndroidTransactionProfiler(Context var1, SentryAndroidOptions var2, BuildInfoProvider var3, IHub var4) {
      this.traceFile = null;
      this.traceFilesDir = null;
      this.scheduledFinish = null;
      this.transactionStartNanos = 0L;
      this.profileStartCpuMillis = 0L;
      this.isInitialized = false;
      this.transactionsCounter = 0;
      this.transactionMap = new HashMap();
      this.context = (Context)Objects.requireNonNull(var1, "The application context is required");
      var2 = (SentryAndroidOptions)Objects.requireNonNull(var2, "SentryAndroidOptions is required");
      this.options = var2;
      this.hub = (IHub)Objects.requireNonNull(var4, "Hub is required");
      this.buildInfoProvider = (BuildInfoProvider)Objects.requireNonNull(var3, "The BuildInfoProvider is required.");
      this.packageInfo = ContextUtils.getPackageInfo(var1, var2.getLogger(), var3);
   }

   private ActivityManager.MemoryInfo getMemInfo() {
      Throwable var10000;
      label85: {
         ActivityManager.MemoryInfo var1;
         boolean var10001;
         ActivityManager var2;
         try {
            var2 = (ActivityManager)this.context.getSystemService("activity");
            var1 = new ActivityManager.MemoryInfo();
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label85;
         }

         if (var2 != null) {
            label79:
            try {
               var2.getMemoryInfo(var1);
               return var1;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label79;
            }
         } else {
            label81:
            try {
               this.options.getLogger().log(SentryLevel.INFO, "Error getting MemoryInfo.");
               return null;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label81;
            }
         }
      }

      Throwable var15 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Error getting MemoryInfo.", var15);
      return null;
   }

   private void init() {
      if (!this.isInitialized) {
         this.isInitialized = true;
         String var2 = this.options.getProfilingTracesDirPath();
         if (!this.options.isProfilingEnabled()) {
            this.options.getLogger().log(SentryLevel.INFO, "Profiling is disabled in options.");
         } else if (var2 == null) {
            this.options.getLogger().log(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.");
         } else {
            int var1 = this.options.getProfilingTracesHz();
            if (var1 <= 0) {
               this.options.getLogger().log(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", var1);
            } else {
               this.intervalUs = (int)TimeUnit.SECONDS.toMicros(1L) / var1;
               this.traceFilesDir = new File(var2);
            }
         }
      }
   }

   // $FF: synthetic method
   static List lambda$onTransactionFinish$1() throws Exception {
      return CpuInfoUtils.getInstance().readMaxFrequencies();
   }

   private void onTransactionFinish(ITransaction param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   public void lambda$onTransactionStart$0$io_sentry_android_core_AndroidTransactionProfiler/* $FF was: lambda$onTransactionStart$0$io-sentry-android-core-AndroidTransactionProfiler*/(ITransaction var1) {
      this.onTransactionFinish(var1, true);
   }

   public void onTransactionFinish(ITransaction var1) {
      synchronized(this){}

      try {
         this.onTransactionFinish(var1, false);
      } finally {
         ;
      }

   }

   public void onTransactionStart(ITransaction var1) {
      synchronized(this){}

      Throwable var10000;
      label696: {
         int var2;
         boolean var10001;
         try {
            var2 = this.buildInfoProvider.getSdkInfoVersion();
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label696;
         }

         if (var2 < 21) {
            return;
         }

         File var3;
         try {
            this.init();
            var3 = this.traceFilesDir;
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label696;
         }

         if (var3 == null) {
            return;
         }

         try {
            if (this.intervalUs == 0 || !var3.exists()) {
               return;
            }
         } catch (Throwable var74) {
            var10000 = var74;
            var10001 = false;
            break label696;
         }

         try {
            var2 = this.transactionsCounter + 1;
            this.transactionsCounter = var2;
         } catch (Throwable var73) {
            var10000 = var73;
            var10001 = false;
            break label696;
         }

         ProfilingTransactionData var80;
         if (var2 != 1) {
            try {
               var80 = new ProfilingTransactionData(var1, SystemClock.elapsedRealtimeNanos(), Process.getElapsedCpuTime());
               this.transactionMap.put(var1.getEventId().toString(), var80);
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label696;
            }
         } else {
            try {
               File var4 = this.traceFilesDir;
               StringBuilder var5 = new StringBuilder();
               var5.append(UUID.randomUUID());
               var5.append(".trace");
               var3 = new File(var4, var5.toString());
               this.traceFile = var3;
               if (var3.exists()) {
                  this.options.getLogger().log(SentryLevel.DEBUG, "Trace file already exists: %s", this.traceFile.getPath());
                  --this.transactionsCounter;
                  return;
               }
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label696;
            }

            try {
               ISentryExecutorService var79 = this.options.getExecutorService();
               AndroidTransactionProfiler$$ExternalSyntheticLambda0 var81 = new AndroidTransactionProfiler$$ExternalSyntheticLambda0(this, var1);
               this.scheduledFinish = var79.schedule(var81, 30000L);
               this.transactionStartNanos = SystemClock.elapsedRealtimeNanos();
               this.profileStartCpuMillis = Process.getElapsedCpuTime();
               var80 = new ProfilingTransactionData(var1, this.transactionStartNanos, this.profileStartCpuMillis);
               this.transactionMap.put(var1.getEventId().toString(), var80);
               Debug.startMethodTracingSampling(this.traceFile.getPath(), 3000000, this.intervalUs);
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label696;
            }
         }

         try {
            this.options.getLogger().log(SentryLevel.DEBUG, "Transaction %s (%s) started. Transactions being profiled: %d", var1.getName(), var1.getSpanContext().getTraceId().toString(), this.transactionsCounter);
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            break label696;
         }

         return;
      }

      Throwable var78 = var10000;
      throw var78;
   }
}
