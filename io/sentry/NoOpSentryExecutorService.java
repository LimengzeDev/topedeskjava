package io.sentry;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

final class NoOpSentryExecutorService implements ISentryExecutorService {
   private static final NoOpSentryExecutorService instance = new NoOpSentryExecutorService();

   private NoOpSentryExecutorService() {
   }

   public static ISentryExecutorService getInstance() {
      return instance;
   }

   // $FF: synthetic method
   static Object lambda$schedule$1() throws Exception {
      return null;
   }

   // $FF: synthetic method
   static Object lambda$submit$0() throws Exception {
      return null;
   }

   public void close(long var1) {
   }

   public Future<?> schedule(Runnable var1, long var2) {
      return new FutureTask(NoOpSentryExecutorService$$ExternalSyntheticLambda0.INSTANCE);
   }

   public Future<?> submit(Runnable var1) {
      return new FutureTask(NoOpSentryExecutorService$$ExternalSyntheticLambda1.INSTANCE);
   }
}
