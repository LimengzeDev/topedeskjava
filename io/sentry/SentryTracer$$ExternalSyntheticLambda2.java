package io.sentry;

import java.util.concurrent.atomic.AtomicReference;

// $FF: synthetic class
public final class SentryTracer$$ExternalSyntheticLambda2 implements ScopeCallback {
   public final AtomicReference f$0;

   // $FF: synthetic method
   public SentryTracer$$ExternalSyntheticLambda2(AtomicReference var1) {
      this.f$0 = var1;
   }

   public final void run(Scope var1) {
      SentryTracer.lambda$updateBaggageValues$3(this.f$0, var1);
   }
}
