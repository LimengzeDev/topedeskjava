package io.sentry.instrumentation.file;

import java.util.concurrent.atomic.AtomicInteger;

// $FF: synthetic class
public final class SentryFileInputStream$$ExternalSyntheticLambda1 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileInputStream f$0;
   public final AtomicInteger f$1;

   // $FF: synthetic method
   public SentryFileInputStream$$ExternalSyntheticLambda1(SentryFileInputStream var1, AtomicInteger var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return this.f$0.lambda$read$0$io-sentry-instrumentation-file-SentryFileInputStream(this.f$1);
   }
}
