package io.sentry.android.core.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.AppStartState;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.cache.EnvelopeCache;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.File;

public final class AndroidEnvelopeCache extends EnvelopeCache {
   private final ICurrentDateProvider currentDateProvider;

   public AndroidEnvelopeCache(SentryAndroidOptions var1) {
      this(var1, AndroidCurrentDateProvider.getInstance());
   }

   AndroidEnvelopeCache(SentryAndroidOptions var1, ICurrentDateProvider var2) {
      super(var1, (String)Objects.requireNonNull(var1.getCacheDirPath(), "cacheDirPath must not be null"), var1.getMaxCacheItems());
      this.currentDateProvider = var2;
   }

   public static boolean hasStartupCrashMarker(SentryOptions var0) {
      if (var0.getOutboxPath() == null) {
         var0.getLogger().log(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist");
         return false;
      } else {
         File var2 = new File(var0.getOutboxPath(), "startup_crash");

         Throwable var10000;
         label93: {
            boolean var1;
            boolean var10001;
            try {
               var1 = var2.exists();
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label93;
            }

            if (!var1) {
               return var1;
            }

            label82:
            try {
               if (!var2.delete()) {
                  var0.getLogger().log(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", var2.getAbsolutePath());
               }

               return var1;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label82;
            }
         }

         Throwable var9 = var10000;
         var0.getLogger().log(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", var9);
         return false;
      }
   }

   private void writeStartupCrashMarkerFile() {
      if (this.options.getOutboxPath() == null) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file will not be written");
      } else {
         File var1 = new File(this.options.getOutboxPath(), "startup_crash");

         try {
            var1.createNewFile();
         } catch (Throwable var3) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", var3);
            return;
         }

      }
   }

   public void store(SentryEnvelope var1, Hint var2) {
      super.store(var1, var2);
      SentryAndroidOptions var5 = (SentryAndroidOptions)this.options;
      Long var6 = AppStartState.getInstance().getAppStartMillis();
      if (HintUtils.hasType(var2, DiskFlushNotification.class) && var6 != null) {
         long var3 = this.currentDateProvider.getCurrentTimeMillis() - var6;
         if (var3 <= var5.getStartupCrashDurationThresholdMillis()) {
            var5.getLogger().log(SentryLevel.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", var3);
            this.writeStartupCrashMarkerFile();
         }
      }

   }
}
