package androidx.work;

import android.os.Build.VERSION;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public final class PeriodicWorkRequest extends WorkRequest {
   public static final long MIN_PERIODIC_FLEX_MILLIS = 300000L;
   public static final long MIN_PERIODIC_INTERVAL_MILLIS = 900000L;

   PeriodicWorkRequest(Builder var1) {
      super(var1.mId, var1.mWorkSpec, var1.mTags);
   }

   public static final class Builder extends WorkRequest.Builder<Builder, PeriodicWorkRequest> {
      public Builder(Class<? extends ListenableWorker> var1, long var2, TimeUnit var4) {
         super(var1);
         this.mWorkSpec.setPeriodic(var4.toMillis(var2));
      }

      public Builder(Class<? extends ListenableWorker> var1, long var2, TimeUnit var4, long var5, TimeUnit var7) {
         super(var1);
         this.mWorkSpec.setPeriodic(var4.toMillis(var2), var7.toMillis(var5));
      }

      public Builder(Class<? extends ListenableWorker> var1, Duration var2) {
         super(var1);
         this.mWorkSpec.setPeriodic(var2.toMillis());
      }

      public Builder(Class<? extends ListenableWorker> var1, Duration var2, Duration var3) {
         super(var1);
         this.mWorkSpec.setPeriodic(var2.toMillis(), var3.toMillis());
      }

      PeriodicWorkRequest buildInternal() {
         if (this.mBackoffCriteriaSet && VERSION.SDK_INT >= 23 && this.mWorkSpec.constraints.requiresDeviceIdle()) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
         } else if (this.mWorkSpec.runInForeground && VERSION.SDK_INT >= 23 && this.mWorkSpec.constraints.requiresDeviceIdle()) {
            throw new IllegalArgumentException("Cannot run in foreground with an idle mode constraint");
         } else {
            return new PeriodicWorkRequest(this);
         }
      }

      Builder getThis() {
         return this;
      }
   }
}
