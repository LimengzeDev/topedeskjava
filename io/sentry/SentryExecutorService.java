package io.sentry;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

final class SentryExecutorService implements ISentryExecutorService {
   private final ScheduledExecutorService executorService;

   SentryExecutorService() {
      this(Executors.newSingleThreadScheduledExecutor());
   }

   SentryExecutorService(ScheduledExecutorService var1) {
      this.executorService = var1;
   }

   public void close(long param1) {
      // $FF: Couldn't be decompiled
   }

   public Future<?> schedule(Runnable var1, long var2) {
      return this.executorService.schedule(var1, var2, TimeUnit.MILLISECONDS);
   }

   public Future<?> submit(Runnable var1) {
      return this.executorService.submit(var1);
   }
}
